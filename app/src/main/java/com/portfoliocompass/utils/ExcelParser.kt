package com.portfoliocompass.utils

import android.content.Context
import android.net.Uri
import com.portfoliocompass.model.*
import org.apache.poi.ss.usermodel.*
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.apache.poi.hssf.usermodel.HSSFWorkbook
import java.io.InputStream
import kotlin.math.roundToInt

// ─── Column alias dictionaries (mirrors the web app's aliases exactly) ───────

private val TICKER_ALIASES    = listOf("symbol","ticker","scrip","stocksymbol","scripname","name","instrumentname")
private val ISIN_ALIASES      = listOf("isin","isinno","isinnumber")
private val SECTOR_ALIASES    = listOf("sector","industry","category")
private val QTY_ALIASES       = listOf("quantityavailable","quantity","qty","units","totalquantity","availableqty","totalqty")
private val AVG_PRICE_ALIASES = listOf("averageprice","avgprice","avgcost","buyprice","purchaseprice","buyavg","averagecost")
private val CUR_PRICE_ALIASES = listOf("previousclosingprice","price","currentprice","ltp","lastprice","closeprice","marketprice")
private val PNL_ALIASES       = listOf("unrealizedpl","unrealisedpl","unrealizedpnl","unrealisedpnl","pnl","pl","profitloss","gainloss")
private val PNL_PCT_ALIASES   = listOf("unrealizedplpct","unrealisedplpct","pnlpct","plpct","returnpct","returns","absolutereturn")
private val QTY_LT_ALIASES    = listOf("quantitylongterm","longtermqty")
private val INSTR_TYPE_ALIASES= listOf("instrumenttype","type","fundtype","schemetype","subcategory")
private val NAV_ALIASES       = listOf("currentnav","nav","latestnav") + CUR_PRICE_ALIASES
private val FUND_NAME_ALIASES = listOf("fundname","schemename","scheme","fund") + TICKER_ALIASES

enum class DetectedBroker { Zerodha, Groww, Custom }

data class ParsedEquity(
    val ticker: String, val isin: String, val sector: String,
    val quantity: Double, val avgPrice: Double, val currentPrice: Double,
    val unrealizedPnl: Double, val gainPct: Double, val quantityLongTerm: Double
)

data class ParsedMF(
    val fundName: String, val isin: String, val instrumentType: String,
    val quantity: Double, val avgPrice: Double, val currentNav: Double,
    val unrealizedPnl: Double, val gainPct: Double
)

data class ParseResult(
    val stocks: List<ParsedEquity>,
    val mutualFunds: List<ParsedMF>,
    val broker: DetectedBroker
)

// ─── Main entry point ────────────────────────────────────────────────────────

fun parsePortfolioExcel(context: Context, uri: Uri): ParseResult {
    val stream: InputStream = context.contentResolver.openInputStream(uri)
        ?: throw IllegalArgumentException("Cannot open file")
    val wb: Workbook = stream.use { inp ->
        val bytes = inp.readBytes()
        try { XSSFWorkbook(bytes.inputStream()) }
        catch (_: Exception) { HSSFWorkbook(bytes.inputStream()) }
    }

    val broker      = detectBroker(wb)
    var stocks      = mutableListOf<ParsedEquity>()
    var mutualFunds = mutableListOf<ParsedMF>()

    val equityRe  = Regex("equity|stock|combined|holding|portfolio", RegexOption.IGNORE_CASE)
    val mfRe      = Regex("mutual.?fund|sip|mf|scheme|fund", RegexOption.IGNORE_CASE)

    val equitySheet = wb.sheetIterator().asSequence().find { equityRe.containsMatchIn(it.sheetName) }
    val mfSheet     = wb.sheetIterator().asSequence().find { mfRe.containsMatchIn(it.sheetName) && it != equitySheet }

    equitySheet?.let { sh ->
        val hdr = findHeaderRow(sh, listOf(TICKER_ALIASES, AVG_PRICE_ALIASES, QTY_ALIASES))
        if (hdr != null) stocks.addAll(parseEquityFromHeader(sh, hdr))
    }
    mfSheet?.let { sh ->
        val hdr = findHeaderRow(sh, listOf(FUND_NAME_ALIASES, QTY_ALIASES))
        if (hdr != null) mutualFunds.addAll(parseMFFromHeader(sh, hdr))
    }

    // Fallback: scan all sheets
    if (stocks.isEmpty() && mutualFunds.isEmpty()) {
        for (i in 0 until wb.numberOfSheets) {
            val sh = wb.getSheetAt(i)
            val hdr = findHeaderRow(sh, listOf(TICKER_ALIASES, QTY_ALIASES)) ?: continue
            val type = detectSheetType(hdr)
            if (type == "mf" && mutualFunds.isEmpty()) mutualFunds.addAll(parseMFFromHeader(sh, hdr))
            else if (stocks.isEmpty())                 stocks.addAll(parseEquityFromHeader(sh, hdr))
        }
    }

    return ParseResult(stocks, mutualFunds, broker)
}

// ─── Helpers ─────────────────────────────────────────────────────────────────

private fun norm(s: String) = s.lowercase().replace(Regex("[^a-z0-9]"), "")

private fun matchCol(cols: Map<String, Int>, aliases: List<String>): Int? {
    for (alias in aliases)
        for ((h, idx) in cols)
            if (norm(h) == alias) return idx
    return null
}

private data class HeaderInfo(val rowIndex: Int, val cols: Map<String, Int>)

private fun findHeaderRow(sheet: Sheet, required: List<List<String>>): HeaderInfo? {
    val lastRow = minOf(sheet.lastRowNum, 30)
    for (r in 0..lastRow) {
        val row = sheet.getRow(r) ?: continue
        val cols = mutableMapOf<String, Int>()
        row.cellIterator().forEach { cell ->
            val v = cell.toString().trim()
            if (v.isNotBlank()) cols[v] = cell.columnIndex
        }
        val matches = required.count { matchCol(cols, it) != null }
        if (matches >= 2) return HeaderInfo(r, cols)
    }
    return null
}

private fun detectSheetType(hdr: HeaderInfo): String {
    val all = hdr.cols.keys.joinToString(" ") { norm(it) }
    return when {
        Regex("nav|schemename|fundname|fundtype").containsMatchIn(all) -> "mf"
        Regex("symbol|ticker|scrip|sector|ltp").containsMatchIn(all)  -> "equity"
        else -> "equity"
    }
}

private fun detectBroker(wb: Workbook): DetectedBroker {
    val names = (0 until wb.numberOfSheets).map { wb.getSheetName(it).lowercase() }.joinToString(" ")
    if (Regex("combined|zerodha").containsMatchIn(names)) return DetectedBroker.Zerodha
    if (Regex("groww|investment").containsMatchIn(names)) return DetectedBroker.Groww
    // Check header patterns
    for (i in 0 until wb.numberOfSheets) {
        val sh = wb.getSheetAt(i)
        for (r in 0..minOf(sh.lastRowNum, 10)) {
            val text = sh.getRow(r)?.cellIterator()?.asSequence()
                ?.map { it.toString().lowercase() }?.joinToString(" ") ?: continue
            if (Regex("previous closing price|quantity available|instrument type").containsMatchIn(text)) return DetectedBroker.Zerodha
            if (Regex("scrip|folio|scheme name|buy avg|invested value").containsMatchIn(text))            return DetectedBroker.Groww
        }
    }
    return DetectedBroker.Custom
}

private fun cellNum(sheet: Sheet, row: Int, col: Int?): Double {
    if (col == null || col < 0) return 0.0
    val cell = sheet.getRow(row)?.getCell(col) ?: return 0.0
    return when (cell.cellType) {
        CellType.NUMERIC -> cell.numericCellValue
        CellType.STRING  -> cell.stringCellValue.trim().replace(",", "").toDoubleOrNull() ?: 0.0
        CellType.FORMULA -> runCatching { cell.numericCellValue }.getOrDefault(0.0)
        else -> 0.0
    }
}

private fun cellStr(sheet: Sheet, row: Int, col: Int?): String {
    if (col == null || col < 0) return ""
    val cell = sheet.getRow(row)?.getCell(col) ?: return ""
    return cell.toString().trim()
}

private fun parseEquityFromHeader(sheet: Sheet, hdr: HeaderInfo): List<ParsedEquity> {
    val cols = hdr.cols
    val tickerCol  = matchCol(cols, TICKER_ALIASES)
    val isinCol    = matchCol(cols, ISIN_ALIASES)
    val sectorCol  = matchCol(cols, SECTOR_ALIASES)
    val qtyCol     = matchCol(cols, QTY_ALIASES)
    val avgCol     = matchCol(cols, AVG_PRICE_ALIASES)
    val curCol     = matchCol(cols, CUR_PRICE_ALIASES)
    val pnlCol     = matchCol(cols, PNL_ALIASES)
    val pnlPctCol  = matchCol(cols, PNL_PCT_ALIASES)
    val qtyLtCol   = matchCol(cols, QTY_LT_ALIASES)

    if (tickerCol == null && isinCol == null) return emptyList()
    val result = mutableListOf<ParsedEquity>()

    for (r in (hdr.rowIndex + 1)..sheet.lastRowNum) {
        val ticker = cellStr(sheet, r, tickerCol ?: isinCol)
        if (ticker.isBlank()) continue
        val avg    = cellNum(sheet, r, avgCol)
        val qty    = cellNum(sheet, r, qtyCol)
        if (qty <= 0 && avg <= 0) continue
        val cur = cellNum(sheet, r, curCol).let { if (it == 0.0) avg else it }
        result.add(ParsedEquity(
            ticker    = ticker,
            isin      = cellStr(sheet, r, isinCol),
            sector    = cellStr(sheet, r, sectorCol).ifBlank { "Unknown" },
            quantity  = qty,
            avgPrice  = avg,
            currentPrice      = cur,
            unrealizedPnl     = cellNum(sheet, r, pnlCol),
            gainPct           = cellNum(sheet, r, pnlPctCol),
            quantityLongTerm  = cellNum(sheet, r, qtyLtCol)
        ))
    }
    return result
}

private fun parseMFFromHeader(sheet: Sheet, hdr: HeaderInfo): List<ParsedMF> {
    val cols = hdr.cols
    val nameCol  = matchCol(cols, FUND_NAME_ALIASES)
    val isinCol  = matchCol(cols, ISIN_ALIASES)
    val qtyCol   = matchCol(cols, QTY_ALIASES)
    val avgCol   = matchCol(cols, AVG_PRICE_ALIASES)
    val navCol   = matchCol(cols, NAV_ALIASES)
    val pnlCol   = matchCol(cols, PNL_ALIASES)
    val pnlPctCol= matchCol(cols, PNL_PCT_ALIASES)
    val typeCol  = matchCol(cols, INSTR_TYPE_ALIASES)

    if (nameCol == null) return emptyList()
    val result = mutableListOf<ParsedMF>()

    for (r in (hdr.rowIndex + 1)..sheet.lastRowNum) {
        val name = cellStr(sheet, r, nameCol)
        if (name.isBlank()) continue
        val avg  = cellNum(sheet, r, avgCol)
        val qty  = cellNum(sheet, r, qtyCol)
        if (qty <= 0 && avg <= 0) continue
        val nav  = cellNum(sheet, r, navCol).let { if (it == 0.0) avg else it }
        val raw  = cellStr(sheet, r, typeCol).replace(Regex("[{}]"), "").replace(Regex("\\s*true\\s*$"), "").trim()
        result.add(ParsedMF(
            fundName       = name,
            isin           = cellStr(sheet, r, isinCol),
            instrumentType = raw.ifBlank { "Unknown" },
            quantity       = qty,
            avgPrice       = avg,
            currentNav     = nav,
            unrealizedPnl  = cellNum(sheet, r, pnlCol),
            gainPct        = cellNum(sheet, r, pnlPctCol)
        ))
    }
    return result
}
