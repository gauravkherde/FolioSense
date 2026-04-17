package com.portfoliocompass.database;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\'\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H&J\b\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\nH&\u00a8\u0006\u000b"}, d2 = {"Lcom/portfoliocompass/database/AppDatabase;", "Landroidx/room/RoomDatabase;", "()V", "mutualFundDao", "Lcom/portfoliocompass/database/dao/MutualFundDao;", "portfolioUploadDao", "Lcom/portfoliocompass/database/dao/PortfolioUploadDao;", "priceCacheDao", "Lcom/portfoliocompass/database/dao/PriceCacheDao;", "stockDao", "Lcom/portfoliocompass/database/dao/StockDao;", "app_debug"})
@androidx.room.Database(entities = {com.portfoliocompass.database.entity.PortfolioUploadEntity.class, com.portfoliocompass.database.entity.StockEntity.class, com.portfoliocompass.database.entity.MutualFundEntity.class, com.portfoliocompass.database.entity.PriceCacheEntity.class}, version = 1, exportSchema = false)
public abstract class AppDatabase extends androidx.room.RoomDatabase {
    
    public AppDatabase() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.portfoliocompass.database.dao.PortfolioUploadDao portfolioUploadDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.portfoliocompass.database.dao.StockDao stockDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.portfoliocompass.database.dao.MutualFundDao mutualFundDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.portfoliocompass.database.dao.PriceCacheDao priceCacheDao();
}