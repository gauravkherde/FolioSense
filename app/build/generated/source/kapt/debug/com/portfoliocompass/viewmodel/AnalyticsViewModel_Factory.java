package com.portfoliocompass.viewmodel;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
public final class AnalyticsViewModel_Factory implements Factory<AnalyticsViewModel> {
  @Override
  public AnalyticsViewModel get() {
    return newInstance();
  }

  public static AnalyticsViewModel_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static AnalyticsViewModel newInstance() {
    return new AnalyticsViewModel();
  }

  private static final class InstanceHolder {
    private static final AnalyticsViewModel_Factory INSTANCE = new AnalyticsViewModel_Factory();
  }
}
