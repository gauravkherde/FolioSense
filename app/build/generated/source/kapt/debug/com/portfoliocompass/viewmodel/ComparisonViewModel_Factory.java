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
public final class ComparisonViewModel_Factory implements Factory<ComparisonViewModel> {
  private final Provider<PortfolioRepository> portfolioRepoProvider;

  public ComparisonViewModel_Factory(Provider<PortfolioRepository> portfolioRepoProvider) {
    this.portfolioRepoProvider = portfolioRepoProvider;
  }

  @Override
  public ComparisonViewModel get() {
    return newInstance(portfolioRepoProvider.get());
  }

  public static ComparisonViewModel_Factory create(
      Provider<PortfolioRepository> portfolioRepoProvider) {
    return new ComparisonViewModel_Factory(portfolioRepoProvider);
  }

  public static ComparisonViewModel newInstance(PortfolioRepository portfolioRepo) {
    return new ComparisonViewModel(portfolioRepo);
  }
}
