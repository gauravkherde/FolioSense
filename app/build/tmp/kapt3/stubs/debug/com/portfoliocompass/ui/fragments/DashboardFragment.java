package com.portfoliocompass.ui.fragments;

@dagger.hilt.android.AndroidEntryPoint()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0012\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J$\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\b\u0010\u001f\u001a\u00020\u0016H\u0016J\u001a\u0010 \u001a\u00020\u00162\u0006\u0010!\u001a\u00020\u001a2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\b\u0010\"\u001a\u00020\u0016H\u0002J\b\u0010#\u001a\u00020\u0016H\u0002J\b\u0010$\u001a\u00020\u0016H\u0002J\b\u0010%\u001a\u00020\u0016H\u0002J\u0010\u0010&\u001a\u00020\u00162\u0006\u0010\'\u001a\u00020(H\u0002J\u0010\u0010)\u001a\u00020\u00162\u0006\u0010\'\u001a\u00020(H\u0002J$\u0010*\u001a\u00020\u00162\f\u0010+\u001a\b\u0012\u0004\u0012\u00020-0,2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020-0,H\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u00048BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012\u00a8\u0006/"}, d2 = {"Lcom/portfoliocompass/ui/fragments/DashboardFragment;", "Landroidx/fragment/app/Fragment;", "()V", "_binding", "Lcom/portfoliocompass/databinding/FragmentDashboardBinding;", "binding", "getBinding", "()Lcom/portfoliocompass/databinding/FragmentDashboardBinding;", "filename", "", "mfAdapter", "Lcom/portfoliocompass/ui/adapters/MFAdapter;", "stockAdapter", "Lcom/portfoliocompass/ui/adapters/StockAdapter;", "uploadId", "viewModel", "Lcom/portfoliocompass/viewmodel/DashboardViewModel;", "getViewModel", "()Lcom/portfoliocompass/viewmodel/DashboardViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onDestroyView", "onViewCreated", "view", "setupAdapters", "setupObservers", "setupProjectionChart", "setupSwipeRefresh", "updateAllocationChart", "portfolio", "Lcom/portfoliocompass/model/Portfolio;", "updateProjectionChart", "updateTopMovers", "gainers", "", "Lcom/portfoliocompass/model/Stock;", "losers", "app_debug"})
public final class DashboardFragment extends androidx.fragment.app.Fragment {
    @org.jetbrains.annotations.Nullable()
    private com.portfoliocompass.databinding.FragmentDashboardBinding _binding;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy viewModel$delegate = null;
    private com.portfoliocompass.ui.adapters.StockAdapter stockAdapter;
    private com.portfoliocompass.ui.adapters.MFAdapter mfAdapter;
    @org.jetbrains.annotations.Nullable()
    private java.lang.String uploadId;
    @org.jetbrains.annotations.NotNull()
    private java.lang.String filename = "";
    
    public DashboardFragment() {
        super();
    }
    
    private final com.portfoliocompass.databinding.FragmentDashboardBinding getBinding() {
        return null;
    }
    
    private final com.portfoliocompass.viewmodel.DashboardViewModel getViewModel() {
        return null;
    }
    
    @java.lang.Override()
    public void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public android.view.View onCreateView(@org.jetbrains.annotations.NotNull()
    android.view.LayoutInflater inflater, @org.jetbrains.annotations.Nullable()
    android.view.ViewGroup container, @org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
        return null;
    }
    
    @java.lang.Override()
    public void onViewCreated(@org.jetbrains.annotations.NotNull()
    android.view.View view, @org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    private final void setupAdapters() {
    }
    
    private final void setupObservers() {
    }
    
    private final void setupSwipeRefresh() {
    }
    
    private final void setupProjectionChart() {
    }
    
    private final void updateAllocationChart(com.portfoliocompass.model.Portfolio portfolio) {
    }
    
    private final void updateProjectionChart(com.portfoliocompass.model.Portfolio portfolio) {
    }
    
    private final void updateTopMovers(java.util.List<com.portfoliocompass.model.Stock> gainers, java.util.List<com.portfoliocompass.model.Stock> losers) {
    }
    
    @java.lang.Override()
    public void onDestroyView() {
    }
}