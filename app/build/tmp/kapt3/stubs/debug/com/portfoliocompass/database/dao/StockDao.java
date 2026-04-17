package com.portfoliocompass.database.dao;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u001c\u0010\n\u001a\u00020\u00032\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u00a7@\u00a2\u0006\u0002\u0010\f\u00a8\u0006\r"}, d2 = {"Lcom/portfoliocompass/database/dao/StockDao;", "", "deleteStocksForUpload", "", "uploadId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getStocksForUpload", "", "Lcom/portfoliocompass/database/entity/StockEntity;", "insertStocks", "stocks", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
@androidx.room.Dao()
public abstract interface StockDao {
    
    @androidx.room.Query(value = "SELECT * FROM portfolio_stocks WHERE uploadId = :uploadId")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getStocksForUpload(@org.jetbrains.annotations.NotNull()
    java.lang.String uploadId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.portfoliocompass.database.entity.StockEntity>> $completion);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertStocks(@org.jetbrains.annotations.NotNull()
    java.util.List<com.portfoliocompass.database.entity.StockEntity> stocks, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "DELETE FROM portfolio_stocks WHERE uploadId = :uploadId")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteStocksForUpload(@org.jetbrains.annotations.NotNull()
    java.lang.String uploadId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
}