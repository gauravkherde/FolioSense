package com.portfoliocompass.repository;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ.\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b0\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000fH\u0086@\u00a2\u0006\u0002\u0010\u0010J\f\u0010\u0011\u001a\u00020\r*\u00020\u0012H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"}, d2 = {"Lcom/portfoliocompass/repository/PriceRepository;", "", "edgeService", "Lcom/portfoliocompass/network/SupabaseEdgeFunctionService;", "priceCacheDao", "Lcom/portfoliocompass/database/dao/PriceCacheDao;", "session", "Lcom/portfoliocompass/utils/SessionManager;", "(Lcom/portfoliocompass/network/SupabaseEdgeFunctionService;Lcom/portfoliocompass/database/dao/PriceCacheDao;Lcom/portfoliocompass/utils/SessionManager;)V", "fetchPrices", "Lcom/portfoliocompass/utils/Result;", "", "", "Lcom/portfoliocompass/model/LivePrice;", "symbols", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toLivePrice", "Lcom/portfoliocompass/database/entity/PriceCacheEntity;", "app_debug"})
public final class PriceRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.portfoliocompass.network.SupabaseEdgeFunctionService edgeService = null;
    @org.jetbrains.annotations.NotNull()
    private final com.portfoliocompass.database.dao.PriceCacheDao priceCacheDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.portfoliocompass.utils.SessionManager session = null;
    
    @javax.inject.Inject()
    public PriceRepository(@org.jetbrains.annotations.NotNull()
    com.portfoliocompass.network.SupabaseEdgeFunctionService edgeService, @org.jetbrains.annotations.NotNull()
    com.portfoliocompass.database.dao.PriceCacheDao priceCacheDao, @org.jetbrains.annotations.NotNull()
    com.portfoliocompass.utils.SessionManager session) {
        super();
    }
    
    /**
     * Fetch live prices for a list of stock symbols.
     * Checks local Room cache first; only fetches stale/missing from edge function.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object fetchPrices(@org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> symbols, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.portfoliocompass.utils.Result<? extends java.util.Map<java.lang.String, com.portfoliocompass.model.LivePrice>>> $completion) {
        return null;
    }
    
    private final com.portfoliocompass.model.LivePrice toLivePrice(com.portfoliocompass.database.entity.PriceCacheEntity $this$toLivePrice) {
        return null;
    }
}