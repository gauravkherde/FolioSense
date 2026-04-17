package com.portfoliocompass.ui.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.portfoliocompass.R
import com.portfoliocompass.databinding.*
import com.portfoliocompass.model.*
import com.portfoliocompass.utils.*
import com.portfoliocompass.viewmodel.StockDiff

// ─── Stock Adapter ────────────────────────────────────────────────────────────

class StockAdapter : ListAdapter<Stock, StockAdapter.VH>(DIFF) {

    inner class VH(val b: ItemStockBinding) : RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        VH(ItemStockBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: VH, position: Int) {
        val s = getItem(position); val ctx = holder.itemView.context
        with(holder.b) {
            tvTicker.text        = s.ticker
            tvSector.text        = s.sector
            tvQty.text           = "Qty: ${"%.2f".format(s.quantity)}"
            tvAvgPrice.text      = "Avg: ${s.avgPrice.toIndianRupee()}"
            tvCurrentPrice.text  = s.currentPrice.toIndianRupee()
            tvCurrentValue.text  = s.currentValue.toIndianRupee()
            tvPnl.text           = "${s.unrealizedPnl.toIndianRupee(showSign = true)} (${s.gainPct.toPercent()})"

            val gainColor = if (s.gainPct >= 0) ContextCompat.getColor(ctx, R.color.gain_color)
                            else ContextCompat.getColor(ctx, R.color.loss_color)
            tvPnl.setTextColor(gainColor)
            tvCurrentPrice.setTextColor(gainColor)

            // Signal chip
            val (sigText, sigColor) = when (s.signal) {
                SignalType.Buy  -> "BUY"  to R.color.gain_color
                SignalType.Sell -> "SELL" to R.color.loss_color
                SignalType.Hold -> "HOLD" to R.color.signal_hold
            }
            chipSignal.text = sigText
            chipSignal.setChipBackgroundColorResource(sigColor)

            // RSI bar
            if (s.rsi != null) {
                tvRsi.visibility = View.VISIBLE
                tvRsi.text       = "RSI: ${"%.1f".format(s.rsi)}"
            } else {
                tvRsi.visibility = View.GONE
            }
        }
    }

    companion object {
        val DIFF = object : DiffUtil.ItemCallback<Stock>() {
            override fun areItemsTheSame(o: Stock, n: Stock) = o.ticker == n.ticker
            override fun areContentsTheSame(o: Stock, n: Stock) = o == n
        }
    }
}

// ─── Mutual Fund Adapter ──────────────────────────────────────────────────────

class MFAdapter : ListAdapter<MutualFund, MFAdapter.VH>(DIFF) {

    inner class VH(val b: ItemMfBinding) : RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        VH(ItemMfBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: VH, position: Int) {
        val m = getItem(position); val ctx = holder.itemView.context
        with(holder.b) {
            tvFundName.text     = m.fundName
            tvType.text         = m.instrumentType
            tvQty.text          = "Units: ${"%.3f".format(m.quantity)}"
            tvNav.text          = "NAV: ${m.currentNav.toIndianRupee()}"
            tvCurrentValue.text = m.currentValue.toIndianRupee()
            tvPnl.text          = "${m.unrealizedPnl.toIndianRupee(showSign = true)} (${m.gainPct.toPercent()})"
            val color = if (m.gainPct >= 0) ContextCompat.getColor(ctx, R.color.gain_color)
                        else ContextCompat.getColor(ctx, R.color.loss_color)
            tvPnl.setTextColor(color)
        }
    }

    companion object {
        val DIFF = object : DiffUtil.ItemCallback<MutualFund>() {
            override fun areItemsTheSame(o: MutualFund, n: MutualFund) = o.fundName == n.fundName
            override fun areContentsTheSame(o: MutualFund, n: MutualFund) = o == n
        }
    }
}

// ─── History Adapter ──────────────────────────────────────────────────────────

class HistoryAdapter(
    private val onItemClick: (UploadSummary) -> Unit,
    private val onDeleteClick: (UploadSummary) -> Unit
) : ListAdapter<UploadSummary, HistoryAdapter.VH>(DIFF) {

    inner class VH(val b: ItemUploadHistoryBinding) : RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        VH(ItemUploadHistoryBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: VH, position: Int) {
        val u = getItem(position); val ctx = holder.itemView.context
        with(holder.b) {
            tvFilename.text   = u.filename
            tvDate.text       = u.uploadedAt.take(10)
            tvNetWorth.text   = u.netWorth.toIndianRupee()
            tvPnl.text        = u.totalPnl.toIndianRupee(showSign = true)
            tvPnlPct.text     = u.totalPnlPct.toPercent()
            tvDivScore.text   = "${"%.0f".format(u.diversificationScore)}/100"
            val color = if (u.totalPnl >= 0) ContextCompat.getColor(ctx, R.color.gain_color)
                        else ContextCompat.getColor(ctx, R.color.loss_color)
            tvPnl.setTextColor(color); tvPnlPct.setTextColor(color)
            root.setOnClickListener { onItemClick(u) }
            btnDelete.setOnClickListener { onDeleteClick(u) }
        }
    }

    companion object {
        val DIFF = object : DiffUtil.ItemCallback<UploadSummary>() {
            override fun areItemsTheSame(o: UploadSummary, n: UploadSummary) = o.id == n.id
            override fun areContentsTheSame(o: UploadSummary, n: UploadSummary) = o == n
        }
    }
}

// ─── Insight Adapter ──────────────────────────────────────────────────────────

class InsightAdapter : ListAdapter<Insight, InsightAdapter.VH>(DIFF) {

    inner class VH(val b: ItemInsightBinding) : RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        VH(ItemInsightBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: VH, position: Int) {
        val ins = getItem(position); val ctx = holder.itemView.context
        with(holder.b) {
            tvTitle.text  = ins.title
            tvDetail.text = ins.detail

            val (iconRes, bgColor, textColor) = when (ins.category) {
                InsightCategory.risk       -> Triple(R.drawable.ic_warning,    R.color.insight_risk_bg,     R.color.insight_risk_text)
                InsightCategory.suggestion -> Triple(R.drawable.ic_lightbulb,  R.color.insight_suggest_bg,  R.color.insight_suggest_text)
                InsightCategory.strength   -> Triple(R.drawable.ic_check,      R.color.insight_strength_bg, R.color.insight_strength_text)
            }
            ivIcon.setImageResource(iconRes)
            cardInsight.setCardBackgroundColor(ContextCompat.getColor(ctx, bgColor))
            tvTitle.setTextColor(ContextCompat.getColor(ctx, textColor))

            val severityText = when (ins.severity) {
                InsightSeverity.high   -> "HIGH"
                InsightSeverity.medium -> "MEDIUM"
                InsightSeverity.low    -> "LOW"
            }
            chipSeverity.text = severityText
            val chipColor = when (ins.severity) {
                InsightSeverity.high   -> R.color.loss_color
                InsightSeverity.medium -> R.color.signal_hold
                InsightSeverity.low    -> R.color.gain_color
            }
            chipSeverity.setChipBackgroundColorResource(chipColor)
        }
    }

    companion object {
        val DIFF = object : DiffUtil.ItemCallback<Insight>() {
            override fun areItemsTheSame(o: Insight, n: Insight) = o.title == n.title
            override fun areContentsTheSame(o: Insight, n: Insight) = o == n
        }
    }
}

// ─── Comparison Diff Adapter ──────────────────────────────────────────────────

class ComparisonDiffAdapter : ListAdapter<StockDiff, ComparisonDiffAdapter.VH>(DIFF) {

    inner class VH(val b: ItemComparisonDiffBinding) : RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        VH(ItemComparisonDiffBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: VH, position: Int) {
        val d = getItem(position); val ctx = holder.itemView.context
        with(holder.b) {
            tvTicker.text  = d.ticker
            tvSector.text  = d.sector
            tvStatus.text  = d.status.uppercase()

            val statusColor = when (d.status) {
                "added"   -> ContextCompat.getColor(ctx, R.color.gain_color)
                "removed" -> ContextCompat.getColor(ctx, R.color.loss_color)
                else      -> ContextCompat.getColor(ctx, R.color.signal_hold)
            }
            tvStatus.setTextColor(statusColor)

            tvOldValue.text = if (d.oldValue > 0) d.oldValue.toIndianRupee() else "—"
            tvNewValue.text = if (d.newValue > 0) d.newValue.toIndianRupee() else "—"
            tvDiff.text     = d.valueDiff.toIndianRupee(showSign = true)
            tvDiff.setTextColor(if (d.valueDiff >= 0) ContextCompat.getColor(ctx, R.color.gain_color)
                                else ContextCompat.getColor(ctx, R.color.loss_color))
        }
    }

    companion object {
        val DIFF = object : DiffUtil.ItemCallback<StockDiff>() {
            override fun areItemsTheSame(o: StockDiff, n: StockDiff) = o.ticker == n.ticker
            override fun areContentsTheSame(o: StockDiff, n: StockDiff) = o == n
        }
    }
}
