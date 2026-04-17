package com.portfoliocompass.database.dao;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\b\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nH\u00a7@\u00a2\u0006\u0002\u0010\u000bJ\"\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\rH\u00a7@\u00a2\u0006\u0002\u0010\u000fJ\u0016\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\bH\u00a7@\u00a2\u0006\u0002\u0010\u0012J\u001c\u0010\u0013\u001a\u00020\u00032\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\rH\u00a7@\u00a2\u0006\u0002\u0010\u000f\u00a8\u0006\u0015"}, d2 = {"Lcom/portfoliocompass/database/dao/PriceCacheDao;", "", "deleteStale", "", "cutoff", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPrice", "Lcom/portfoliocompass/database/entity/PriceCacheEntity;", "symbol", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPrices", "", "symbols", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "upsertPrice", "price", "(Lcom/portfoliocompass/database/entity/PriceCacheEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "upsertPrices", "prices", "app_debug"})
@androidx.room.Dao()
public abstract interface PriceCacheDao {
    
    @androidx.room.Query(value = "SELECT * FROM price_cache WHERE symbol = :symbol")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getPrice(@org.jetbrains.annotations.NotNull()
    java.lang.String symbol, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.portfoliocompass.database.entity.PriceCacheEntity> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM price_cache WHERE symbol IN (:symbols)")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getPrices(@org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> symbols, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.portfoliocompass.database.entity.PriceCacheEntity>> $completion);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object upsertPrice(@org.jetbrains.annotations.NotNull()
    com.portfoliocompass.database.entity.PriceCacheEntity price, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object upsertPrices(@org.jetbrains.annotations.NotNull()
    java.util.List<com.portfoliocompass.database.entity.PriceCacheEntity> prices, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "DELETE FROM price_cache WHERE updatedAt < :cutoff")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteStale(long cutoff, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
}