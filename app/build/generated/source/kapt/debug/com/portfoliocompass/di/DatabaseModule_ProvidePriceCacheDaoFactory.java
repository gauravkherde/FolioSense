package com.portfoliocompass.di;

import com.portfoliocompass.database.AppDatabase;
import com.portfoliocompass.database.dao.PriceCacheDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class DatabaseModule_ProvidePriceCacheDaoFactory implements Factory<PriceCacheDao> {
  private final Provider<AppDatabase> dbProvider;

  public DatabaseModule_ProvidePriceCacheDaoFactory(Provider<AppDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public PriceCacheDao get() {
    return providePriceCacheDao(dbProvider.get());
  }

  public static DatabaseModule_ProvidePriceCacheDaoFactory create(
      Provider<AppDatabase> dbProvider) {
    return new DatabaseModule_ProvidePriceCacheDaoFactory(dbProvider);
  }

  public static PriceCacheDao providePriceCacheDao(AppDatabase db) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.providePriceCacheDao(db));
  }
}
