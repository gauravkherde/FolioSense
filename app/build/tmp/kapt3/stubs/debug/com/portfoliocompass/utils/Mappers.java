package com.portfoliocompass.utils;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\"\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006J\n\u0010\n\u001a\u00020\t*\u00020\u000bJ\n\u0010\n\u001a\u00020\u0007*\u00020\fJ\n\u0010\n\u001a\u00020\t*\u00020\rJ\n\u0010\n\u001a\u00020\u0007*\u00020\u000eJ\n\u0010\n\u001a\u00020\u0007*\u00020\u000fJ\n\u0010\n\u001a\u00020\t*\u00020\u0010J\u0012\u0010\u0011\u001a\u00020\u000b*\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0013J\u0012\u0010\u0011\u001a\u00020\f*\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0013J\u0012\u0010\u0014\u001a\u00020\u0015*\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0013J\u0012\u0010\u0014\u001a\u00020\u0016*\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0013J\n\u0010\u0017\u001a\u00020\u0018*\u00020\u0019J\n\u0010\u0017\u001a\u00020\u0018*\u00020\u001a\u00a8\u0006\u001b"}, d2 = {"Lcom/portfoliocompass/utils/Mappers;", "", "()V", "buildPortfolio", "Lcom/portfoliocompass/model/Portfolio;", "stocks", "", "Lcom/portfoliocompass/model/Stock;", "mfs", "Lcom/portfoliocompass/model/MutualFund;", "toDomain", "Lcom/portfoliocompass/database/entity/MutualFundEntity;", "Lcom/portfoliocompass/database/entity/StockEntity;", "Lcom/portfoliocompass/network/model/PortfolioMFRow;", "Lcom/portfoliocompass/network/model/PortfolioStockRow;", "Lcom/portfoliocompass/utils/ParsedEquity;", "Lcom/portfoliocompass/utils/ParsedMF;", "toEntity", "uploadId", "", "toInsert", "Lcom/portfoliocompass/network/model/PortfolioMFInsert;", "Lcom/portfoliocompass/network/model/PortfolioStockInsert;", "toUploadSummary", "Lcom/portfoliocompass/model/UploadSummary;", "Lcom/portfoliocompass/database/entity/PortfolioUploadEntity;", "Lcom/portfoliocompass/network/model/PortfolioUploadRow;", "app_debug"})
public final class Mappers {
    @org.jetbrains.annotations.NotNull()
    public static final com.portfoliocompass.utils.Mappers INSTANCE = null;
    
    private Mappers() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.portfoliocompass.model.Stock toDomain(@org.jetbrains.annotations.NotNull()
    com.portfoliocompass.network.model.PortfolioStockRow $this$toDomain) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.portfoliocompass.model.MutualFund toDomain(@org.jetbrains.annotations.NotNull()
    com.portfoliocompass.network.model.PortfolioMFRow $this$toDomain) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.portfoliocompass.model.UploadSummary toUploadSummary(@org.jetbrains.annotations.NotNull()
    com.portfoliocompass.network.model.PortfolioUploadRow $this$toUploadSummary) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.portfoliocompass.model.Stock toDomain(@org.jetbrains.annotations.NotNull()
    com.portfoliocompass.database.entity.StockEntity $this$toDomain) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.portfoliocompass.model.MutualFund toDomain(@org.jetbrains.annotations.NotNull()
    com.portfoliocompass.database.entity.MutualFundEntity $this$toDomain) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.portfoliocompass.model.UploadSummary toUploadSummary(@org.jetbrains.annotations.NotNull()
    com.portfoliocompass.database.entity.PortfolioUploadEntity $this$toUploadSummary) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.portfoliocompass.database.entity.StockEntity toEntity(@org.jetbrains.annotations.NotNull()
    com.portfoliocompass.model.Stock $this$toEntity, @org.jetbrains.annotations.NotNull()
    java.lang.String uploadId) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.portfoliocompass.database.entity.MutualFundEntity toEntity(@org.jetbrains.annotations.NotNull()
    com.portfoliocompass.model.MutualFund $this$toEntity, @org.jetbrains.annotations.NotNull()
    java.lang.String uploadId) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.portfoliocompass.network.model.PortfolioStockInsert toInsert(@org.jetbrains.annotations.NotNull()
    com.portfoliocompass.model.Stock $this$toInsert, @org.jetbrains.annotations.NotNull()
    java.lang.String uploadId) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.portfoliocompass.network.model.PortfolioMFInsert toInsert(@org.jetbrains.annotations.NotNull()
    com.portfoliocompass.model.MutualFund $this$toInsert, @org.jetbrains.annotations.NotNull()
    java.lang.String uploadId) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.portfoliocompass.model.Stock toDomain(@org.jetbrains.annotations.NotNull()
    com.portfoliocompass.utils.ParsedEquity $this$toDomain) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.portfoliocompass.model.MutualFund toDomain(@org.jetbrains.annotations.NotNull()
    com.portfoliocompass.utils.ParsedMF $this$toDomain) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.portfoliocompass.model.Portfolio buildPortfolio(@org.jetbrains.annotations.NotNull()
    java.util.List<com.portfoliocompass.model.Stock> stocks, @org.jetbrains.annotations.NotNull()
    java.util.List<com.portfoliocompass.model.MutualFund> mfs) {
        return null;
    }
}