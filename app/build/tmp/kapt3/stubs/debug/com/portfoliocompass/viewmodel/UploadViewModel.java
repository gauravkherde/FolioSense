package com.portfoliocompass.viewmodel;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0006\u0010\u0016\u001a\u00020\u0017J\u0006\u0010\u0018\u001a\u00020\u0017J\u0016\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0011J\u0006\u0010\u001d\u001a\u00020\u0017R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000f\u00a8\u0006\u001e"}, d2 = {"Lcom/portfoliocompass/viewmodel/UploadViewModel;", "Landroidx/lifecycle/ViewModel;", "context", "Landroid/content/Context;", "portfolioRepo", "Lcom/portfoliocompass/repository/PortfolioRepository;", "(Landroid/content/Context;Lcom/portfoliocompass/repository/PortfolioRepository;)V", "_parseState", "Landroidx/lifecycle/MutableLiveData;", "Lcom/portfoliocompass/viewmodel/ParseUploadState;", "_saveState", "Lcom/portfoliocompass/viewmodel/SaveUploadState;", "parseState", "Landroidx/lifecycle/LiveData;", "getParseState", "()Landroidx/lifecycle/LiveData;", "pendingFilename", "", "pendingPortfolio", "Lcom/portfoliocompass/model/Portfolio;", "saveState", "getSaveState", "clearParseState", "", "clearSaveState", "parseExcel", "uri", "Landroid/net/Uri;", "filename", "savePendingPortfolio", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class UploadViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final android.content.Context context = null;
    @org.jetbrains.annotations.NotNull()
    private final com.portfoliocompass.repository.PortfolioRepository portfolioRepo = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.portfoliocompass.viewmodel.ParseUploadState> _parseState = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.portfoliocompass.viewmodel.ParseUploadState> parseState = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.portfoliocompass.viewmodel.SaveUploadState> _saveState = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.portfoliocompass.viewmodel.SaveUploadState> saveState = null;
    
    /**
     * Holds parsed-but-not-yet-saved portfolio for preview.
     */
    @org.jetbrains.annotations.Nullable()
    private com.portfoliocompass.model.Portfolio pendingPortfolio;
    @org.jetbrains.annotations.NotNull()
    private java.lang.String pendingFilename = "";
    
    @javax.inject.Inject()
    public UploadViewModel(@dagger.hilt.android.qualifiers.ApplicationContext()
    @org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    com.portfoliocompass.repository.PortfolioRepository portfolioRepo) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.portfoliocompass.viewmodel.ParseUploadState> getParseState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.portfoliocompass.viewmodel.SaveUploadState> getSaveState() {
        return null;
    }
    
    public final void parseExcel(@org.jetbrains.annotations.NotNull()
    android.net.Uri uri, @org.jetbrains.annotations.NotNull()
    java.lang.String filename) {
    }
    
    public final void savePendingPortfolio() {
    }
    
    public final void clearParseState() {
    }
    
    public final void clearSaveState() {
    }
}