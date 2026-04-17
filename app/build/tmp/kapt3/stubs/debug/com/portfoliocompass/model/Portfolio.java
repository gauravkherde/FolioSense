package com.portfoliocompass.model;

/**
 * Full portfolio combining stocks, mutual funds, and summary.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0002\u0010\tJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\bH\u00c6\u0003J3\u0010\u0012\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bH\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001J\t\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u001a"}, d2 = {"Lcom/portfoliocompass/model/Portfolio;", "", "stocks", "", "Lcom/portfoliocompass/model/Stock;", "mutualFunds", "Lcom/portfoliocompass/model/MutualFund;", "summary", "Lcom/portfoliocompass/model/Summary;", "(Ljava/util/List;Ljava/util/List;Lcom/portfoliocompass/model/Summary;)V", "getMutualFunds", "()Ljava/util/List;", "getStocks", "getSummary", "()Lcom/portfoliocompass/model/Summary;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_debug"})
public final class Portfolio {
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.portfoliocompass.model.Stock> stocks = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.portfoliocompass.model.MutualFund> mutualFunds = null;
    @org.jetbrains.annotations.NotNull()
    private final com.portfoliocompass.model.Summary summary = null;
    
    public Portfolio(@org.jetbrains.annotations.NotNull()
    java.util.List<com.portfoliocompass.model.Stock> stocks, @org.jetbrains.annotations.NotNull()
    java.util.List<com.portfoliocompass.model.MutualFund> mutualFunds, @org.jetbrains.annotations.NotNull()
    com.portfoliocompass.model.Summary summary) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.portfoliocompass.model.Stock> getStocks() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.portfoliocompass.model.MutualFund> getMutualFunds() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.portfoliocompass.model.Summary getSummary() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.portfoliocompass.model.Stock> component1() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.portfoliocompass.model.MutualFund> component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.portfoliocompass.model.Summary component3() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.portfoliocompass.model.Portfolio copy(@org.jetbrains.annotations.NotNull()
    java.util.List<com.portfoliocompass.model.Stock> stocks, @org.jetbrains.annotations.NotNull()
    java.util.List<com.portfoliocompass.model.MutualFund> mutualFunds, @org.jetbrains.annotations.NotNull()
    com.portfoliocompass.model.Summary summary) {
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