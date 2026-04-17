package com.portfoliocompass.model;

/**
 * Portfolio summary — mirrors the web app's Summary interface.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bw\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\n\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\n\u00a2\u0006\u0002\u0010\u0015J\t\u0010\'\u001a\u00020\u0003H\u00c6\u0003J\t\u0010(\u001a\u00020\u0011H\u00c6\u0003J\u000f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00130\nH\u00c6\u0003J\u000f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00130\nH\u00c6\u0003J\t\u0010+\u001a\u00020\u0003H\u00c6\u0003J\t\u0010,\u001a\u00020\u0003H\u00c6\u0003J\t\u0010-\u001a\u00020\u0003H\u00c6\u0003J\t\u0010.\u001a\u00020\u0003H\u00c6\u0003J\t\u0010/\u001a\u00020\u0003H\u00c6\u0003J\u000f\u00100\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u00c6\u0003J\t\u00101\u001a\u00020\rH\u00c6\u0003J\t\u00102\u001a\u00020\u000fH\u00c6\u0003J\u0093\u0001\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\n2\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\nH\u00c6\u0001J\t\u00104\u001a\u00020\rH\u00d6\u0001J\u0013\u00105\u001a\u0002062\b\u00107\u001a\u0004\u0018\u000108H\u00d6\u0003J\t\u00109\u001a\u00020\rH\u00d6\u0001J\t\u0010:\u001a\u00020\u0011H\u00d6\u0001J\u0019\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020\rH\u00d6\u0001R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\f\u001a\u00020\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0010\u001a\u00020\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\n\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\n\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001bR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001bR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001bR\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001bR\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001b\u00a8\u0006@"}, d2 = {"Lcom/portfoliocompass/model/Summary;", "Landroid/os/Parcelable;", "netWorth", "", "totalEquity", "totalMfValue", "totalInvested", "totalUnrealizedPnl", "totalUnrealizedPnlPct", "concentrationRisks", "", "Lcom/portfoliocompass/model/ConcentrationRisk;", "diversificationScore", "", "projection10yr", "Lcom/portfoliocompass/model/Projection;", "timestamp", "", "topGainers", "Lcom/portfoliocompass/model/Stock;", "topLosers", "(DDDDDDLjava/util/List;ILcom/portfoliocompass/model/Projection;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getConcentrationRisks", "()Ljava/util/List;", "getDiversificationScore", "()I", "getNetWorth", "()D", "getProjection10yr", "()Lcom/portfoliocompass/model/Projection;", "getTimestamp", "()Ljava/lang/String;", "getTopGainers", "getTopLosers", "getTotalEquity", "getTotalInvested", "getTotalMfValue", "getTotalUnrealizedPnl", "getTotalUnrealizedPnlPct", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "app_debug"})
@kotlinx.parcelize.Parcelize()
public final class Summary implements android.os.Parcelable {
    private final double netWorth = 0.0;
    private final double totalEquity = 0.0;
    private final double totalMfValue = 0.0;
    private final double totalInvested = 0.0;
    private final double totalUnrealizedPnl = 0.0;
    private final double totalUnrealizedPnlPct = 0.0;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.portfoliocompass.model.ConcentrationRisk> concentrationRisks = null;
    private final int diversificationScore = 0;
    @org.jetbrains.annotations.NotNull()
    private final com.portfoliocompass.model.Projection projection10yr = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String timestamp = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.portfoliocompass.model.Stock> topGainers = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.portfoliocompass.model.Stock> topLosers = null;
    
    public Summary(double netWorth, double totalEquity, double totalMfValue, double totalInvested, double totalUnrealizedPnl, double totalUnrealizedPnlPct, @org.jetbrains.annotations.NotNull()
    java.util.List<com.portfoliocompass.model.ConcentrationRisk> concentrationRisks, int diversificationScore, @org.jetbrains.annotations.NotNull()
    com.portfoliocompass.model.Projection projection10yr, @org.jetbrains.annotations.NotNull()
    java.lang.String timestamp, @org.jetbrains.annotations.NotNull()
    java.util.List<com.portfoliocompass.model.Stock> topGainers, @org.jetbrains.annotations.NotNull()
    java.util.List<com.portfoliocompass.model.Stock> topLosers) {
        super();
    }
    
    public final double getNetWorth() {
        return 0.0;
    }
    
    public final double getTotalEquity() {
        return 0.0;
    }
    
    public final double getTotalMfValue() {
        return 0.0;
    }
    
    public final double getTotalInvested() {
        return 0.0;
    }
    
    public final double getTotalUnrealizedPnl() {
        return 0.0;
    }
    
    public final double getTotalUnrealizedPnlPct() {
        return 0.0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.portfoliocompass.model.ConcentrationRisk> getConcentrationRisks() {
        return null;
    }
    
    public final int getDiversificationScore() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.portfoliocompass.model.Projection getProjection10yr() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getTimestamp() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.portfoliocompass.model.Stock> getTopGainers() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.portfoliocompass.model.Stock> getTopLosers() {
        return null;
    }
    
    public final double component1() {
        return 0.0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component10() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.portfoliocompass.model.Stock> component11() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.portfoliocompass.model.Stock> component12() {
        return null;
    }
    
    public final double component2() {
        return 0.0;
    }
    
    public final double component3() {
        return 0.0;
    }
    
    public final double component4() {
        return 0.0;
    }
    
    public final double component5() {
        return 0.0;
    }
    
    public final double component6() {
        return 0.0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.portfoliocompass.model.ConcentrationRisk> component7() {
        return null;
    }
    
    public final int component8() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.portfoliocompass.model.Projection component9() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.portfoliocompass.model.Summary copy(double netWorth, double totalEquity, double totalMfValue, double totalInvested, double totalUnrealizedPnl, double totalUnrealizedPnlPct, @org.jetbrains.annotations.NotNull()
    java.util.List<com.portfoliocompass.model.ConcentrationRisk> concentrationRisks, int diversificationScore, @org.jetbrains.annotations.NotNull()
    com.portfoliocompass.model.Projection projection10yr, @org.jetbrains.annotations.NotNull()
    java.lang.String timestamp, @org.jetbrains.annotations.NotNull()
    java.util.List<com.portfoliocompass.model.Stock> topGainers, @org.jetbrains.annotations.NotNull()
    java.util.List<com.portfoliocompass.model.Stock> topLosers) {
        return null;
    }
    
    @java.lang.Override()
    public int describeContents() {
        return 0;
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
    
    @java.lang.Override()
    public void writeToParcel(@org.jetbrains.annotations.NotNull()
    android.os.Parcel parcel, int flags) {
    }
}