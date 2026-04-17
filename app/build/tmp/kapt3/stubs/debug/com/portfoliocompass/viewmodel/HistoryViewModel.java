package com.portfoliocompass.viewmodel;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u0016\u001a\u00020\u0015J\u000e\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0019J\u0006\u0010\u001a\u001a\u00020\u0015R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u001d\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r\u00a8\u0006\u001b"}, d2 = {"Lcom/portfoliocompass/viewmodel/HistoryViewModel;", "Landroidx/lifecycle/ViewModel;", "portfolioRepo", "Lcom/portfoliocompass/repository/PortfolioRepository;", "(Lcom/portfoliocompass/repository/PortfolioRepository;)V", "_deleteState", "Landroidx/lifecycle/MutableLiveData;", "Lcom/portfoliocompass/viewmodel/DeleteState;", "_syncState", "Lcom/portfoliocompass/viewmodel/SyncState;", "deleteState", "Landroidx/lifecycle/LiveData;", "getDeleteState", "()Landroidx/lifecycle/LiveData;", "syncState", "getSyncState", "uploadHistory", "", "Lcom/portfoliocompass/model/UploadSummary;", "getUploadHistory", "clearDeleteState", "", "clearSyncState", "deleteUpload", "uploadId", "", "syncHistory", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class HistoryViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.portfoliocompass.repository.PortfolioRepository portfolioRepo = null;
    
    /**
     * Backed by Room Flow — auto-updates on inserts/deletes.
     */
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<com.portfoliocompass.model.UploadSummary>> uploadHistory = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.portfoliocompass.viewmodel.SyncState> _syncState = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.portfoliocompass.viewmodel.SyncState> syncState = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.portfoliocompass.viewmodel.DeleteState> _deleteState = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.portfoliocompass.viewmodel.DeleteState> deleteState = null;
    
    @javax.inject.Inject()
    public HistoryViewModel(@org.jetbrains.annotations.NotNull()
    com.portfoliocompass.repository.PortfolioRepository portfolioRepo) {
        super();
    }
    
    /**
     * Backed by Room Flow — auto-updates on inserts/deletes.
     */
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.portfoliocompass.model.UploadSummary>> getUploadHistory() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.portfoliocompass.viewmodel.SyncState> getSyncState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.portfoliocompass.viewmodel.DeleteState> getDeleteState() {
        return null;
    }
    
    public final void syncHistory() {
    }
    
    public final void deleteUpload(@org.jetbrains.annotations.NotNull()
    java.lang.String uploadId) {
    }
    
    public final void clearDeleteState() {
    }
    
    public final void clearSyncState() {
    }
}