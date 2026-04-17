package com.portfoliocompass.ui.fragments;

@dagger.hilt.android.AndroidEntryPoint()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J$\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\b\u0010!\u001a\u00020\"H\u0016J\u001a\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u001a2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\u0016\u0010%\u001a\u00020\"2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u00048BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0014\u0010\r\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\'"}, d2 = {"Lcom/portfoliocompass/ui/fragments/ComparisonFragment;", "Landroidx/fragment/app/Fragment;", "()V", "_binding", "Lcom/portfoliocompass/databinding/FragmentComparisonBinding;", "binding", "getBinding", "()Lcom/portfoliocompass/databinding/FragmentComparisonBinding;", "compVm", "Lcom/portfoliocompass/viewmodel/ComparisonViewModel;", "getCompVm", "()Lcom/portfoliocompass/viewmodel/ComparisonViewModel;", "compVm$delegate", "Lkotlin/Lazy;", "diffAdapter", "Lcom/portfoliocompass/ui/adapters/ComparisonDiffAdapter;", "historyVm", "Lcom/portfoliocompass/viewmodel/HistoryViewModel;", "getHistoryVm", "()Lcom/portfoliocompass/viewmodel/HistoryViewModel;", "historyVm$delegate", "uploadListA", "", "Lcom/portfoliocompass/model/UploadSummary;", "uploadListB", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onDestroyView", "", "onViewCreated", "view", "setupSpinners", "list", "app_debug"})
public final class ComparisonFragment extends androidx.fragment.app.Fragment {
    @org.jetbrains.annotations.Nullable()
    private com.portfoliocompass.databinding.FragmentComparisonBinding _binding;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy compVm$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy historyVm$delegate = null;
    private com.portfoliocompass.ui.adapters.ComparisonDiffAdapter diffAdapter;
    @org.jetbrains.annotations.NotNull()
    private java.util.List<com.portfoliocompass.model.UploadSummary> uploadListA;
    @org.jetbrains.annotations.NotNull()
    private java.util.List<com.portfoliocompass.model.UploadSummary> uploadListB;
    
    public ComparisonFragment() {
        super();
    }
    
    private final com.portfoliocompass.databinding.FragmentComparisonBinding getBinding() {
        return null;
    }
    
    private final com.portfoliocompass.viewmodel.ComparisonViewModel getCompVm() {
        return null;
    }
    
    private final com.portfoliocompass.viewmodel.HistoryViewModel getHistoryVm() {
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
    
    private final void setupSpinners(java.util.List<com.portfoliocompass.model.UploadSummary> list) {
    }
    
    @java.lang.Override()
    public void onDestroyView() {
    }
}