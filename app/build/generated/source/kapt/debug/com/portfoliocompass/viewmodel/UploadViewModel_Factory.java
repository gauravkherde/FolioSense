package com.portfoliocompass.viewmodel;

import android.content.Context;
import com.portfoliocompass.repository.PortfolioRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class UploadViewModel_Factory implements Factory<UploadViewModel> {
  private final Provider<Context> contextProvider;

  private final Provider<PortfolioRepository> portfolioRepoProvider;

  public UploadViewModel_Factory(Provider<Context> contextProvider,
      Provider<PortfolioRepository> portfolioRepoProvider) {
    this.contextProvider = contextProvider;
    this.portfolioRepoProvider = portfolioRepoProvider;
  }

  @Override
  public UploadViewModel get() {
    return newInstance(contextProvider.get(), portfolioRepoProvider.get());
  }

  public static UploadViewModel_Factory create(Provider<Context> contextProvider,
      Provider<PortfolioRepository> portfolioRepoProvider) {
    return new UploadViewModel_Factory(contextProvider, portfolioRepoProvider);
  }

  public static UploadViewModel newInstance(Context context, PortfolioRepository portfolioRepo) {
    return new UploadViewModel(context, portfolioRepo);
  }
}
