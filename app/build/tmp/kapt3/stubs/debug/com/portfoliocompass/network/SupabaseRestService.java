package com.portfoliocompass.network;

/**
 * Supabase PostgREST API (database operations).
 * Base URL: https://<project>.supabase.co/rest/v1/
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u0006H\u00a7@\u00a2\u0006\u0002\u0010\bJ8\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\f\u001a\u00020\u00062\b\b\u0003\u0010\r\u001a\u00020\u0006H\u00a7@\u00a2\u0006\u0002\u0010\u000eJ8\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\n0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\f\u001a\u00020\u00062\b\b\u0003\u0010\r\u001a\u00020\u0006H\u00a7@\u00a2\u0006\u0002\u0010\u000eJ8\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\n0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u00062\b\b\u0003\u0010\r\u001a\u00020\u0006H\u00a7@\u00a2\u0006\u0002\u0010\u000eJB\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\n0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0003\u0010\u0014\u001a\u00020\u00062\b\b\u0003\u0010\u0015\u001a\u00020\u00162\b\b\u0003\u0010\r\u001a\u00020\u0006H\u00a7@\u00a2\u0006\u0002\u0010\u0017J.\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\u000e\b\u0001\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\nH\u00a7@\u00a2\u0006\u0002\u0010\u001bJ.\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\u000e\b\u0001\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\nH\u00a7@\u00a2\u0006\u0002\u0010\u001bJ.\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\n0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010 \u001a\u00020!H\u00a7@\u00a2\u0006\u0002\u0010\"\u00a8\u0006#"}, d2 = {"Lcom/portfoliocompass/network/SupabaseRestService;", "", "deleteUpload", "Lretrofit2/Response;", "", "bearerToken", "", "idFilter", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMFsForUpload", "", "Lcom/portfoliocompass/network/model/PortfolioMFRow;", "uploadIdFilter", "select", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getStocksForUpload", "Lcom/portfoliocompass/network/model/PortfolioStockRow;", "getUploadById", "Lcom/portfoliocompass/network/model/PortfolioUploadRow;", "getUploadHistory", "order", "limit", "", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertMFs", "mfs", "Lcom/portfoliocompass/network/model/PortfolioMFInsert;", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertStocks", "stocks", "Lcom/portfoliocompass/network/model/PortfolioStockInsert;", "insertUpload", "upload", "Lcom/portfoliocompass/network/model/PortfolioUploadInsert;", "(Ljava/lang/String;Lcom/portfoliocompass/network/model/PortfolioUploadInsert;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public abstract interface SupabaseRestService {
    
    @retrofit2.http.GET(value = "portfolio_uploads")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getUploadHistory(@retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String bearerToken, @retrofit2.http.Query(value = "order")
    @org.jetbrains.annotations.NotNull()
    java.lang.String order, @retrofit2.http.Query(value = "limit")
    int limit, @retrofit2.http.Query(value = "select")
    @org.jetbrains.annotations.NotNull()
    java.lang.String select, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<java.util.List<com.portfoliocompass.network.model.PortfolioUploadRow>>> $completion);
    
    @retrofit2.http.GET(value = "portfolio_uploads")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getUploadById(@retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String bearerToken, @retrofit2.http.Query(value = "id")
    @org.jetbrains.annotations.NotNull()
    java.lang.String idFilter, @retrofit2.http.Query(value = "select")
    @org.jetbrains.annotations.NotNull()
    java.lang.String select, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<java.util.List<com.portfoliocompass.network.model.PortfolioUploadRow>>> $completion);
    
    @retrofit2.http.POST(value = "portfolio_uploads")
    @retrofit2.http.Headers(value = {"Prefer: return=representation"})
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertUpload(@retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String bearerToken, @retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.portfoliocompass.network.model.PortfolioUploadInsert upload, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<java.util.List<com.portfoliocompass.network.model.PortfolioUploadRow>>> $completion);
    
    @retrofit2.http.DELETE(value = "portfolio_uploads")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteUpload(@retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String bearerToken, @retrofit2.http.Query(value = "id")
    @org.jetbrains.annotations.NotNull()
    java.lang.String idFilter, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<kotlin.Unit>> $completion);
    
    @retrofit2.http.GET(value = "portfolio_stocks")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getStocksForUpload(@retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String bearerToken, @retrofit2.http.Query(value = "upload_id")
    @org.jetbrains.annotations.NotNull()
    java.lang.String uploadIdFilter, @retrofit2.http.Query(value = "select")
    @org.jetbrains.annotations.NotNull()
    java.lang.String select, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<java.util.List<com.portfoliocompass.network.model.PortfolioStockRow>>> $completion);
    
    @retrofit2.http.POST(value = "portfolio_stocks")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertStocks(@retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String bearerToken, @retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    java.util.List<com.portfoliocompass.network.model.PortfolioStockInsert> stocks, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<kotlin.Unit>> $completion);
    
    @retrofit2.http.GET(value = "portfolio_mf")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getMFsForUpload(@retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String bearerToken, @retrofit2.http.Query(value = "upload_id")
    @org.jetbrains.annotations.NotNull()
    java.lang.String uploadIdFilter, @retrofit2.http.Query(value = "select")
    @org.jetbrains.annotations.NotNull()
    java.lang.String select, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<java.util.List<com.portfoliocompass.network.model.PortfolioMFRow>>> $completion);
    
    @retrofit2.http.POST(value = "portfolio_mf")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertMFs(@retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String bearerToken, @retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    java.util.List<com.portfoliocompass.network.model.PortfolioMFInsert> mfs, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<kotlin.Unit>> $completion);
    
    /**
     * Supabase PostgREST API (database operations).
     * Base URL: https://<project>.supabase.co/rest/v1/
     */
    @kotlin.Metadata(mv = {1, 9, 0}, k = 3, xi = 48)
    public static final class DefaultImpls {
    }
}