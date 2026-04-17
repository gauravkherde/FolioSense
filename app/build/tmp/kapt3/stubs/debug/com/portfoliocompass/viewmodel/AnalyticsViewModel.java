package com.portfoliocompass.viewmodel;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u001c\u0010\u0013\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u00052\u0006\u0010\u0011\u001a\u00020\u0012R\u001a\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f\u00a8\u0006\u0016"}, d2 = {"Lcom/portfoliocompass/viewmodel/AnalyticsViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "_insights", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/portfoliocompass/model/Insight;", "_metrics", "Lcom/portfoliocompass/model/AdvancedMetrics;", "insights", "Landroidx/lifecycle/LiveData;", "getInsights", "()Landroidx/lifecycle/LiveData;", "metrics", "getMetrics", "compute", "", "portfolio", "Lcom/portfoliocompass/model/Portfolio;", "computeWithLiveStocks", "liveStocks", "Lcom/portfoliocompass/model/Stock;", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class AnalyticsViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.portfoliocompass.model.AdvancedMetrics> _metrics = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.portfoliocompass.model.AdvancedMetrics> metrics = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<java.util.List<com.portfoliocompass.model.Insight>> _insights = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<com.portfoliocompass.model.Insight>> insights = null;
    
    @javax.inject.Inject()
    public AnalyticsViewModel() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.portfoliocompass.model.AdvancedMetrics> getMetrics() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.portfoliocompass.model.Insight>> getInsights() {
        return null;
    }
    
    public final void compute(@org.jetbrains.annotations.NotNull()
    com.portfoliocompass.model.Portfolio portfolio) {
    }
    
    public final void computeWithLiveStocks(@org.jetbrains.annotations.NotNull()
    java.util.List<com.portfoliocompass.model.Stock> liveStocks, @org.jetbrains.annotations.NotNull()
    com.portfoliocompass.model.Portfolio portfolio) {
    }
}