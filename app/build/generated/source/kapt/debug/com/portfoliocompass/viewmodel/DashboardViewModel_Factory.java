package com.portfoliocompass.viewmodel;

import com.portfoliocompass.repository.PortfolioRepository;
import com.portfoliocompass.repository.PriceRepository;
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
public final class DashboardViewModel_Factory implements Factory<DashboardViewModel> {
  private final Provider<PortfolioRepository> portfolioRepoProvider;

  private final Provider<PriceRepository> priceRepoProvider;

  public DashboardViewModel_Factory(Provider<PortfolioRepository> portfolioRepoProvider,
      Provider<PriceRepository> priceRepoProvider) {
    this.portfolioRepoProvider = portfolioRepoProvider;
    this.priceRepoProvider = priceRepoProvider;
  }

  @Override
  public DashboardViewModel get() {
    return newInstance(portfolioRepoProvider.get(), priceRepoProvider.get());
  }

  public static DashboardViewModel_Factory create(
      Provider<PortfolioRepository> portfolioRepoProvider,
      Provider<PriceRepository> priceRepoProvider) {
    return new DashboardViewModel_Factory(portfolioRepoProvider, priceRepoProvider);
  }

  public static DashboardViewModel newInstance(PortfolioRepository portfolioRepo,
      PriceRepository priceRepo) {
    return new DashboardViewModel(portfolioRepo, priceRepo);
  }
}
