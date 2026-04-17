package com.portfoliocompass.viewmodel;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\r\u00a2\u0006\u0002\u0010\u0011J\t\u0010\u001f\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00100\rH\u00c6\u0003J\t\u0010!\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\"\u001a\u00020\u0003H\u00c6\u0003J\t\u0010#\u001a\u00020\u0003H\u00c6\u0003J\t\u0010$\u001a\u00020\u0003H\u00c6\u0003J\t\u0010%\u001a\u00020\u0003H\u00c6\u0003J\t\u0010&\u001a\u00020\nH\u00c6\u0003J\t\u0010\'\u001a\u00020\nH\u00c6\u0003J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u00c6\u0003Jy\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\rH\u00c6\u0001J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010-\u001a\u00020\nH\u00d6\u0001J\t\u0010.\u001a\u00020/H\u00d6\u0001R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0016\u00a8\u00060"}, d2 = {"Lcom/portfoliocompass/viewmodel/ComparisonResult;", "", "netWorthA", "", "netWorthB", "pnlA", "pnlB", "pnlPctA", "pnlPctB", "divScoreA", "", "divScoreB", "stockDiffs", "", "Lcom/portfoliocompass/viewmodel/StockDiff;", "mfDiffs", "Lcom/portfoliocompass/viewmodel/MFDiff;", "(DDDDDDIILjava/util/List;Ljava/util/List;)V", "getDivScoreA", "()I", "getDivScoreB", "getMfDiffs", "()Ljava/util/List;", "getNetWorthA", "()D", "getNetWorthB", "getPnlA", "getPnlB", "getPnlPctA", "getPnlPctB", "getStockDiffs", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "", "app_debug"})
public final class ComparisonResult {
    private final double netWorthA = 0.0;
    private final double netWorthB = 0.0;
    private final double pnlA = 0.0;
    private final double pnlB = 0.0;
    private final double pnlPctA = 0.0;
    private final double pnlPctB = 0.0;
    private final int divScoreA = 0;
    private final int divScoreB = 0;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.portfoliocompass.viewmodel.StockDiff> stockDiffs = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.portfoliocompass.viewmodel.MFDiff> mfDiffs = null;
    
    public ComparisonResult(double netWorthA, double netWorthB, double pnlA, double pnlB, double pnlPctA, double pnlPctB, int divScoreA, int divScoreB, @org.jetbrains.annotations.NotNull()
    java.util.List<com.portfoliocompass.viewmodel.StockDiff> stockDiffs, @org.jetbrains.annotations.NotNull()
    java.util.List<com.portfoliocompass.viewmodel.MFDiff> mfDiffs) {
        super();
    }
    
    public final double getNetWorthA() {
        return 0.0;
    }
    
    public final double getNetWorthB() {
        return 0.0;
    }
    
    public final double getPnlA() {
        return 0.0;
    }
    
    public final double getPnlB() {
        return 0.0;
    }
    
    public final double getPnlPctA() {
        return 0.0;
    }
    
    public final double getPnlPctB() {
        return 0.0;
    }
    
    public final int getDivScoreA() {
        return 0;
    }
    
    public final int getDivScoreB() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.portfoliocompass.viewmodel.StockDiff> getStockDiffs() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.portfoliocompass.viewmodel.MFDiff> getMfDiffs() {
        return null;
    }
    
    public final double component1() {
        return 0.0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.portfoliocompass.viewmodel.MFDiff> component10() {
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
    
    public final int component7() {
        return 0;
    }
    
    public final int component8() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.portfoliocompass.viewmodel.StockDiff> component9() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.portfoliocompass.viewmodel.ComparisonResult copy(double netWorthA, double netWorthB, double pnlA, double pnlB, double pnlPctA, double pnlPctB, int divScoreA, int divScoreB, @org.jetbrains.annotations.NotNull()
    java.util.List<com.portfoliocompass.viewmodel.StockDiff> stockDiffs, @org.jetbrains.annotations.NotNull()
    java.util.List<com.portfoliocompass.viewmodel.MFDiff> mfDiffs) {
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