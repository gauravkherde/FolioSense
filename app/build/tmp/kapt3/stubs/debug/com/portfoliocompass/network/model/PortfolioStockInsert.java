package com.portfoliocompass.network.model;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b-\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B{\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\b\u0012\u0006\u0010\r\u001a\u00020\b\u0012\u0006\u0010\u000e\u001a\u00020\b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\b\u00a2\u0006\u0002\u0010\u0012J\t\u0010%\u001a\u00020\u0003H\u00c6\u0003J\t\u0010&\u001a\u00020\bH\u00c6\u0003J\t\u0010\'\u001a\u00020\bH\u00c6\u0003J\u0010\u0010(\u001a\u0004\u0018\u00010\bH\u00c6\u0003\u00a2\u0006\u0002\u0010\u001eJ\t\u0010)\u001a\u00020\u0003H\u00c6\u0003J\t\u0010*\u001a\u00020\bH\u00c6\u0003J\t\u0010+\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010.\u001a\u00020\bH\u00c6\u0003J\t\u0010/\u001a\u00020\bH\u00c6\u0003J\t\u00100\u001a\u00020\bH\u00c6\u0003J\t\u00101\u001a\u00020\bH\u00c6\u0003J\t\u00102\u001a\u00020\bH\u00c6\u0003J\u00a0\u0001\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\bH\u00c6\u0001\u00a2\u0006\u0002\u00104J\u0013\u00105\u001a\u0002062\b\u00107\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u00108\u001a\u000209H\u00d6\u0001J\t\u0010:\u001a\u00020\u0003H\u00d6\u0001R\u0016\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\n\u001a\u00020\b8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0016\u0010\u000b\u001a\u00020\b8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0016\u0010\r\u001a\u00020\b8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0016\u0010\f\u001a\u00020\b8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0016\u0010\u0011\u001a\u00020\b8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\b\u00a2\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u001aR\u0011\u0010\u0010\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001aR\u0016\u0010\u000e\u001a\u00020\b8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0014R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001a\u00a8\u0006;"}, d2 = {"Lcom/portfoliocompass/network/model/PortfolioStockInsert;", "", "uploadId", "", "ticker", "isin", "sector", "quantity", "", "avgPrice", "currentPrice", "currentValue", "investedValue", "gainPct", "unrealizedPnl", "rsi", "signal", "quantityLongTerm", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DDDDDDDLjava/lang/Double;Ljava/lang/String;D)V", "getAvgPrice", "()D", "getCurrentPrice", "getCurrentValue", "getGainPct", "getInvestedValue", "getIsin", "()Ljava/lang/String;", "getQuantity", "getQuantityLongTerm", "getRsi", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getSector", "getSignal", "getTicker", "getUnrealizedPnl", "getUploadId", "component1", "component10", "component11", "component12", "component13", "component14", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DDDDDDDLjava/lang/Double;Ljava/lang/String;D)Lcom/portfoliocompass/network/model/PortfolioStockInsert;", "equals", "", "other", "hashCode", "", "toString", "app_debug"})
public final class PortfolioStockInsert {
    @com.google.gson.annotations.SerializedName(value = "upload_id")
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String uploadId = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String ticker = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String isin = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String sector = null;
    private final double quantity = 0.0;
    @com.google.gson.annotations.SerializedName(value = "avg_price")
    private final double avgPrice = 0.0;
    @com.google.gson.annotations.SerializedName(value = "current_price")
    private final double currentPrice = 0.0;
    @com.google.gson.annotations.SerializedName(value = "current_value")
    private final double currentValue = 0.0;
    @com.google.gson.annotations.SerializedName(value = "invested_value")
    private final double investedValue = 0.0;
    @com.google.gson.annotations.SerializedName(value = "gain_pct")
    private final double gainPct = 0.0;
    @com.google.gson.annotations.SerializedName(value = "unrealized_pnl")
    private final double unrealizedPnl = 0.0;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Double rsi = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String signal = null;
    @com.google.gson.annotations.SerializedName(value = "quantity_long_term")
    private final double quantityLongTerm = 0.0;
    
    public PortfolioStockInsert(@org.jetbrains.annotations.NotNull()
    java.lang.String uploadId, @org.jetbrains.annotations.NotNull()
    java.lang.String ticker, @org.jetbrains.annotations.Nullable()
    java.lang.String isin, @org.jetbrains.annotations.Nullable()
    java.lang.String sector, double quantity, double avgPrice, double currentPrice, double currentValue, double investedValue, double gainPct, double unrealizedPnl, @org.jetbrains.annotations.Nullable()
    java.lang.Double rsi, @org.jetbrains.annotations.NotNull()
    java.lang.String signal, double quantityLongTerm) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getUploadId() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getTicker() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getIsin() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getSector() {
        return null;
    }
    
    public final double getQuantity() {
        return 0.0;
    }
    
    public final double getAvgPrice() {
        return 0.0;
    }
    
    public final double getCurrentPrice() {
        return 0.0;
    }
    
    public final double getCurrentValue() {
        return 0.0;
    }
    
    public final double getInvestedValue() {
        return 0.0;
    }
    
    public final double getGainPct() {
        return 0.0;
    }
    
    public final double getUnrealizedPnl() {
        return 0.0;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Double getRsi() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getSignal() {
        return null;
    }
    
    public final double getQuantityLongTerm() {
        return 0.0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component1() {
        return null;
    }
    
    public final double component10() {
        return 0.0;
    }
    
    public final double component11() {
        return 0.0;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Double component12() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component13() {
        return null;
    }
    
    public final double component14() {
        return 0.0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component2() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component3() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component4() {
        return null;
    }
    
    public final double component5() {
        return 0.0;
    }
    
    public final double component6() {
        return 0.0;
    }
    
    public final double component7() {
        return 0.0;
    }
    
    public final double component8() {
        return 0.0;
    }
    
    public final double component9() {
        return 0.0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.portfoliocompass.network.model.PortfolioStockInsert copy(@org.jetbrains.annotations.NotNull()
    java.lang.String uploadId, @org.jetbrains.annotations.NotNull()
    java.lang.String ticker, @org.jetbrains.annotations.Nullable()
    java.lang.String isin, @org.jetbrains.annotations.Nullable()
    java.lang.String sector, double quantity, double avgPrice, double currentPrice, double currentValue, double investedValue, double gainPct, double unrealizedPnl, @org.jetbrains.annotations.Nullable()
    java.lang.Double rsi, @org.jetbrains.annotations.NotNull()
    java.lang.String signal, double quantityLongTerm) {
        return null;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
}