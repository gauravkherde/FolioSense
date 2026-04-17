package com.portfoliocompass.viewmodel;

import com.portfoliocompass.repository.PortfolioRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast"
})
public final class HistoryViewModel_Factory implements Factory<HistoryViewModel> {
  private final Provider<PortfolioRepository> portfolioRepoProvider;

  public HistoryViewModel_Factory(Provider<PortfolioRepository> portfolioRepoProvider) {
    this.portfolioRepoProvider = portfolioRepoProvider;
  }

  @Override
  public HistoryViewModel get() {
    return newInstance(portfolioRepoProvider.get());
  }

  public static HistoryViewModel_Factory create(
      Provider<PortfolioRepository> portfolioRepoProvider) {
    return new HistoryViewModel_Factory(portfolioRepoProvider);
  }

  public static HistoryViewModel newInstance(PortfolioRepository portfolioRepo) {
    return new HistoryViewModel(portfolioRepo);
  }
}
