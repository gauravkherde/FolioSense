package com.portfoliocompass.repository;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0004-./0B7\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u00a2\u0006\u0002\u0010\u000eJ\u001c\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0018\u001a\u00020\u0019H\u0086@\u00a2\u0006\u0002\u0010\u001aJ\u001c\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00162\u0006\u0010\u0018\u001a\u00020\u0019H\u0086@\u00a2\u0006\u0002\u0010\u001aJ\u001c\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00162\u0006\u0010\u0018\u001a\u00020\u0019H\u0082@\u00a2\u0006\u0002\u0010\u001aJ\u0014\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001H\u0002J$\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00190\u00162\u0006\u0010\"\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020\u0019H\u0086@\u00a2\u0006\u0002\u0010$J\u001a\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u0016H\u0086@\u00a2\u0006\u0002\u0010&J\u001e\u0010\'\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u00010(2\u0006\u0010)\u001a\u00020*H\u0002J\u001e\u0010+\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u00010(2\u0006\u0010,\u001a\u00020\u001fH\u0002R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014\u00a8\u00061"}, d2 = {"Lcom/portfoliocompass/repository/PortfolioRepository;", "", "restService", "Lcom/portfoliocompass/network/SupabaseRestService;", "uploadDao", "Lcom/portfoliocompass/database/dao/PortfolioUploadDao;", "stockDao", "Lcom/portfoliocompass/database/dao/StockDao;", "mfDao", "Lcom/portfoliocompass/database/dao/MutualFundDao;", "session", "Lcom/portfoliocompass/utils/SessionManager;", "gson", "Lcom/google/gson/Gson;", "(Lcom/portfoliocompass/network/SupabaseRestService;Lcom/portfoliocompass/database/dao/PortfolioUploadDao;Lcom/portfoliocompass/database/dao/StockDao;Lcom/portfoliocompass/database/dao/MutualFundDao;Lcom/portfoliocompass/utils/SessionManager;Lcom/google/gson/Gson;)V", "uploadHistoryFlow", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/portfoliocompass/model/UploadSummary;", "getUploadHistoryFlow", "()Lkotlinx/coroutines/flow/Flow;", "deleteUpload", "Lcom/portfoliocompass/utils/Result;", "", "uploadId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadPortfolio", "Lcom/portfoliocompass/model/Portfolio;", "loadPortfolioFromCache", "parseSummary", "Lcom/portfoliocompass/model/Summary;", "rawSummary", "savePortfolio", "portfolio", "filename", "(Lcom/portfoliocompass/model/Portfolio;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "syncUploadHistory", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toStockPayload", "", "stock", "Lcom/portfoliocompass/model/Stock;", "toSummaryPayload", "summary", "ConcentrationRiskDto", "ProjectionDto", "ProjectionPointDto", "SummaryDto", "app_debug"})
public final class PortfolioRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.portfoliocompass.network.SupabaseRestService restService = null;
    @org.jetbrains.annotations.NotNull()
    private final com.portfoliocompass.database.dao.PortfolioUploadDao uploadDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.portfoliocompass.database.dao.StockDao stockDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.portfoliocompass.database.dao.MutualFundDao mfDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.portfoliocompass.utils.SessionManager session = null;
    @org.jetbrains.annotations.NotNull()
    private final com.google.gson.Gson gson = null;
    
    /**
     * Observe local upload history (Room) — always-fresh LiveData source.
     */
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.Flow<java.util.List<com.portfoliocompass.model.UploadSummary>> uploadHistoryFlow = null;
    
    @javax.inject.Inject()
    public PortfolioRepository(@org.jetbrains.annotations.NotNull()
    com.portfoliocompass.network.SupabaseRestService restService, @org.jetbrains.annotations.NotNull()
    com.portfoliocompass.database.dao.PortfolioUploadDao uploadDao, @org.jetbrains.annotations.NotNull()
    com.portfoliocompass.database.dao.StockDao stockDao, @org.jetbrains.annotations.NotNull()
    com.portfoliocompass.database.dao.MutualFundDao mfDao, @org.jetbrains.annotations.NotNull()
    com.portfoliocompass.utils.SessionManager session, @org.jetbrains.annotations.NotNull()
    com.google.gson.Gson gson) {
        super();
    }
    
    /**
     * Observe local upload history (Room) — always-fresh LiveData source.
     */
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.portfoliocompass.model.UploadSummary>> getUploadHistoryFlow() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object syncUploadHistory(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.portfoliocompass.utils.Result<? extends java.util.List<com.portfoliocompass.model.UploadSummary>>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object loadPortfolio(@org.jetbrains.annotations.NotNull()
    java.lang.String uploadId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.portfoliocompass.utils.Result<com.portfoliocompass.model.Portfolio>> $completion) {
        return null;
    }
    
    private final java.lang.Object loadPortfolioFromCache(java.lang.String uploadId, kotlin.coroutines.Continuation<? super com.portfoliocompass.utils.Result<com.portfoliocompass.model.Portfolio>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object savePortfolio(@org.jetbrains.annotations.NotNull()
    com.portfoliocompass.model.Portfolio portfolio, @org.jetbrains.annotations.NotNull()
    java.lang.String filename, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.portfoliocompass.utils.Result<java.lang.String>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object deleteUpload(@org.jetbrains.annotations.NotNull()
    java.lang.String uploadId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.portfoliocompass.utils.Result<kotlin.Unit>> $completion) {
        return null;
    }
    
    private final com.portfoliocompass.model.Summary parseSummary(java.lang.Object rawSummary) {
        return null;
    }
    
    private final java.util.Map<java.lang.String, java.lang.Object> toSummaryPayload(com.portfoliocompass.model.Summary summary) {
        return null;
    }
    
    private final java.util.Map<java.lang.String, java.lang.Object> toStockPayload(com.portfoliocompass.model.Stock stock) {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J1\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001J\t\u0010\u0019\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n\u00a8\u0006\u001a"}, d2 = {"Lcom/portfoliocompass/repository/PortfolioRepository$ConcentrationRiskDto;", "", "type", "", "name", "pct", "", "level", "(Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;)V", "getLevel", "()Ljava/lang/String;", "getName", "getPct", "()D", "getType", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"})
    static final class ConcentrationRiskDto {
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String type = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String name = null;
        private final double pct = 0.0;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String level = null;
        
        public ConcentrationRiskDto(@org.jetbrains.annotations.NotNull()
        java.lang.String type, @org.jetbrains.annotations.NotNull()
        java.lang.String name, double pct, @org.jetbrains.annotations.NotNull()
        java.lang.String level) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getType() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getName() {
            return null;
        }
        
        public final double getPct() {
            return 0.0;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getLevel() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component2() {
            return null;
        }
        
        public final double component3() {
            return 0.0;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component4() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.portfoliocompass.repository.PortfolioRepository.ConcentrationRiskDto copy(@org.jetbrains.annotations.NotNull()
        java.lang.String type, @org.jetbrains.annotations.NotNull()
        java.lang.String name, double pct, @org.jetbrains.annotations.NotNull()
        java.lang.String level) {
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
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u00c6\u0003J-\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u00c6\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001J\t\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u00a8\u0006\u0019"}, d2 = {"Lcom/portfoliocompass/repository/PortfolioRepository$ProjectionDto;", "", "cagrPct", "", "benchmarkCagrPct", "data", "", "Lcom/portfoliocompass/repository/PortfolioRepository$ProjectionPointDto;", "(DDLjava/util/List;)V", "getBenchmarkCagrPct", "()D", "getCagrPct", "getData", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_debug"})
    static final class ProjectionDto {
        @com.google.gson.annotations.SerializedName(value = "cagr_pct")
        private final double cagrPct = 0.0;
        @com.google.gson.annotations.SerializedName(value = "benchmark_cagr_pct")
        private final double benchmarkCagrPct = 0.0;
        @org.jetbrains.annotations.NotNull()
        private final java.util.List<com.portfoliocompass.repository.PortfolioRepository.ProjectionPointDto> data = null;
        
        public ProjectionDto(double cagrPct, double benchmarkCagrPct, @org.jetbrains.annotations.NotNull()
        java.util.List<com.portfoliocompass.repository.PortfolioRepository.ProjectionPointDto> data) {
            super();
        }
        
        public final double getCagrPct() {
            return 0.0;
        }
        
        public final double getBenchmarkCagrPct() {
            return 0.0;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<com.portfoliocompass.repository.PortfolioRepository.ProjectionPointDto> getData() {
            return null;
        }
        
        public final double component1() {
            return 0.0;
        }
        
        public final double component2() {
            return 0.0;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<com.portfoliocompass.repository.PortfolioRepository.ProjectionPointDto> component3() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.portfoliocompass.repository.PortfolioRepository.ProjectionDto copy(double cagrPct, double benchmarkCagrPct, @org.jetbrains.annotations.NotNull()
        java.util.List<com.portfoliocompass.repository.PortfolioRepository.ProjectionPointDto> data) {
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
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0005H\u00c6\u0003J\'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001R\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017"}, d2 = {"Lcom/portfoliocompass/repository/PortfolioRepository$ProjectionPointDto;", "", "year", "", "portfolio", "", "benchmark", "(IJJ)V", "getBenchmark", "()J", "getPortfolio", "getYear", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "app_debug"})
    static final class ProjectionPointDto {
        private final int year = 0;
        private final long portfolio = 0L;
        private final long benchmark = 0L;
        
        public ProjectionPointDto(int year, long portfolio, long benchmark) {
            super();
        }
        
        public final int getYear() {
            return 0;
        }
        
        public final long getPortfolio() {
            return 0L;
        }
        
        public final long getBenchmark() {
            return 0L;
        }
        
        public final int component1() {
            return 0;
        }
        
        public final long component2() {
            return 0L;
        }
        
        public final long component3() {
            return 0L;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.portfoliocompass.repository.PortfolioRepository.ProjectionPointDto copy(int year, long portfolio, long benchmark) {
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
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001Bw\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\n\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\n\u00a2\u0006\u0002\u0010\u0015J\t\u0010\'\u001a\u00020\u0003H\u00c6\u0003J\t\u0010(\u001a\u00020\u0011H\u00c6\u0003J\u000f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00130\nH\u00c6\u0003J\u000f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00130\nH\u00c6\u0003J\t\u0010+\u001a\u00020\u0003H\u00c6\u0003J\t\u0010,\u001a\u00020\u0003H\u00c6\u0003J\t\u0010-\u001a\u00020\u0003H\u00c6\u0003J\t\u0010.\u001a\u00020\u0003H\u00c6\u0003J\t\u0010/\u001a\u00020\u0003H\u00c6\u0003J\u000f\u00100\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u00c6\u0003J\t\u00101\u001a\u00020\rH\u00c6\u0003J\t\u00102\u001a\u00020\u000fH\u00c6\u0003J\u0093\u0001\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\n2\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\nH\u00c6\u0001J\u0013\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u00107\u001a\u00020\rH\u00d6\u0001J\t\u00108\u001a\u00020\u0011H\u00d6\u0001R\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\f\u001a\u00020\r8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\u000e\u001a\u00020\u000f8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0010\u001a\u00020\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\n8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017R\u001c\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\n8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0017R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001bR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001bR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001bR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001bR\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001b\u00a8\u00069"}, d2 = {"Lcom/portfoliocompass/repository/PortfolioRepository$SummaryDto;", "", "netWorth", "", "totalEquity", "totalMfValue", "totalInvested", "totalUnrealizedPnl", "totalUnrealizedPnlPct", "concentrationRisks", "", "Lcom/portfoliocompass/repository/PortfolioRepository$ConcentrationRiskDto;", "diversificationScore", "", "projection10yr", "Lcom/portfoliocompass/repository/PortfolioRepository$ProjectionDto;", "timestamp", "", "topGainers", "Lcom/portfoliocompass/network/model/PortfolioStockRow;", "topLosers", "(DDDDDDLjava/util/List;ILcom/portfoliocompass/repository/PortfolioRepository$ProjectionDto;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getConcentrationRisks", "()Ljava/util/List;", "getDiversificationScore", "()I", "getNetWorth", "()D", "getProjection10yr", "()Lcom/portfoliocompass/repository/PortfolioRepository$ProjectionDto;", "getTimestamp", "()Ljava/lang/String;", "getTopGainers", "getTopLosers", "getTotalEquity", "getTotalInvested", "getTotalMfValue", "getTotalUnrealizedPnl", "getTotalUnrealizedPnlPct", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"})
    static final class SummaryDto {
        @com.google.gson.annotations.SerializedName(value = "net_worth")
        private final double netWorth = 0.0;
        @com.google.gson.annotations.SerializedName(value = "total_equity")
        private final double totalEquity = 0.0;
        @com.google.gson.annotations.SerializedName(value = "total_mf_value")
        private final double totalMfValue = 0.0;
        @com.google.gson.annotations.SerializedName(value = "total_invested")
        private final double totalInvested = 0.0;
        @com.google.gson.annotations.SerializedName(value = "total_unrealized_pnl")
        private final double totalUnrealizedPnl = 0.0;
        @com.google.gson.annotations.SerializedName(value = "total_unrealized_pnl_pct")
        private final double totalUnrealizedPnlPct = 0.0;
        @com.google.gson.annotations.SerializedName(value = "concentration_risks")
        @org.jetbrains.annotations.NotNull()
        private final java.util.List<com.portfoliocompass.repository.PortfolioRepository.ConcentrationRiskDto> concentrationRisks = null;
        @com.google.gson.annotations.SerializedName(value = "diversification_score")
        private final int diversificationScore = 0;
        @com.google.gson.annotations.SerializedName(value = "projection_10yr")
        @org.jetbrains.annotations.NotNull()
        private final com.portfoliocompass.repository.PortfolioRepository.ProjectionDto projection10yr = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String timestamp = null;
        @com.google.gson.annotations.SerializedName(value = "top_gainers")
        @org.jetbrains.annotations.NotNull()
        private final java.util.List<com.portfoliocompass.network.model.PortfolioStockRow> topGainers = null;
        @com.google.gson.annotations.SerializedName(value = "top_losers")
        @org.jetbrains.annotations.NotNull()
        private final java.util.List<com.portfoliocompass.network.model.PortfolioStockRow> topLosers = null;
        
        public SummaryDto(double netWorth, double totalEquity, double totalMfValue, double totalInvested, double totalUnrealizedPnl, double totalUnrealizedPnlPct, @org.jetbrains.annotations.NotNull()
        java.util.List<com.portfoliocompass.repository.PortfolioRepository.ConcentrationRiskDto> concentrationRisks, int diversificationScore, @org.jetbrains.annotations.NotNull()
        com.portfoliocompass.repository.PortfolioRepository.ProjectionDto projection10yr, @org.jetbrains.annotations.NotNull()
        java.lang.String timestamp, @org.jetbrains.annotations.NotNull()
        java.util.List<com.portfoliocompass.network.model.PortfolioStockRow> topGainers, @org.jetbrains.annotations.NotNull()
        java.util.List<com.portfoliocompass.network.model.PortfolioStockRow> topLosers) {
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
        public final java.util.List<com.portfoliocompass.repository.PortfolioRepository.ConcentrationRiskDto> getConcentrationRisks() {
            return null;
        }
        
        public final int getDiversificationScore() {
            return 0;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.portfoliocompass.repository.PortfolioRepository.ProjectionDto getProjection10yr() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getTimestamp() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<com.portfoliocompass.network.model.PortfolioStockRow> getTopGainers() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<com.portfoliocompass.network.model.PortfolioStockRow> getTopLosers() {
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
        public final java.util.List<com.portfoliocompass.network.model.PortfolioStockRow> component11() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<com.portfoliocompass.network.model.PortfolioStockRow> component12() {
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
        public final java.util.List<com.portfoliocompass.repository.PortfolioRepository.ConcentrationRiskDto> component7() {
            return null;
        }
        
        public final int component8() {
            return 0;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.portfoliocompass.repository.PortfolioRepository.ProjectionDto component9() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.portfoliocompass.repository.PortfolioRepository.SummaryDto copy(double netWorth, double totalEquity, double totalMfValue, double totalInvested, double totalUnrealizedPnl, double totalUnrealizedPnlPct, @org.jetbrains.annotations.NotNull()
        java.util.List<com.portfoliocompass.repository.PortfolioRepository.ConcentrationRiskDto> concentrationRisks, int diversificationScore, @org.jetbrains.annotations.NotNull()
        com.portfoliocompass.repository.PortfolioRepository.ProjectionDto projection10yr, @org.jetbrains.annotations.NotNull()
        java.lang.String timestamp, @org.jetbrains.annotations.NotNull()
        java.util.List<com.portfoliocompass.network.model.PortfolioStockRow> topGainers, @org.jetbrains.annotations.NotNull()
        java.util.List<com.portfoliocompass.network.model.PortfolioStockRow> topLosers) {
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
}