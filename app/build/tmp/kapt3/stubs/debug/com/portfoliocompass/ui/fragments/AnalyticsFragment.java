package com.portfoliocompass.ui.fragments;

@dagger.hilt.android.AndroidEntryPoint()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J$\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\u001a\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u00142\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\b\u0010\u001f\u001a\u00020\u001cH\u0002J\b\u0010 \u001a\u00020\u001cH\u0002J\b\u0010!\u001a\u00020\u001cH\u0002J0\u0010\"\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020$2\u0006\u0010\'\u001a\u00020$2\u0006\u0010(\u001a\u00020$H\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00048BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\f\u0010\rR\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\n\u001a\u0004\b\u0010\u0010\u0011\u00a8\u0006)"}, d2 = {"Lcom/portfoliocompass/ui/fragments/AnalyticsFragment;", "Landroidx/fragment/app/Fragment;", "()V", "_binding", "Lcom/portfoliocompass/databinding/FragmentAnalyticsBinding;", "analyticsVm", "Lcom/portfoliocompass/viewmodel/AnalyticsViewModel;", "getAnalyticsVm", "()Lcom/portfoliocompass/viewmodel/AnalyticsViewModel;", "analyticsVm$delegate", "Lkotlin/Lazy;", "binding", "getBinding", "()Lcom/portfoliocompass/databinding/FragmentAnalyticsBinding;", "dashboardVm", "Lcom/portfoliocompass/viewmodel/DashboardViewModel;", "getDashboardVm", "()Lcom/portfoliocompass/viewmodel/DashboardViewModel;", "dashboardVm$delegate", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onDestroyView", "", "onViewCreated", "view", "setupCharts", "setupObservers", "updateNiftyBarChart", "updateRadarChart", "cagr", "", "volatility", "maxDD", "sharpe", "alpha", "app_debug"})
public final class AnalyticsFragment extends androidx.fragment.app.Fragment {
    @org.jetbrains.annotations.Nullable()
    private com.portfoliocompass.databinding.FragmentAnalyticsBinding _binding;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy dashboardVm$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy analyticsVm$delegate = null;
    
    public AnalyticsFragment() {
        super();
    }
    
    private final com.portfoliocompass.databinding.FragmentAnalyticsBinding getBinding() {
        return null;
    }
    
    private final com.portfoliocompass.viewmodel.DashboardViewModel getDashboardVm() {
        return null;
    }
    
    private final com.portfoliocompass.viewmodel.AnalyticsViewModel getAnalyticsVm() {
        return null;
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
    
    private final void setupObservers() {
    }
    
    private final void setupCharts() {
    }
    
    private final void updateNiftyBarChart() {
    }
    
    private final void updateRadarChart(double cagr, double volatility, double maxDD, double sharpe, double alpha) {
    }
    
    @java.lang.Override()
    public void onDestroyView() {
    }
}