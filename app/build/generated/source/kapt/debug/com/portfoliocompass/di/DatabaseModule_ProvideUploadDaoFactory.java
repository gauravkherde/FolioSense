package com.portfoliocompass.di;

import com.portfoliocompass.database.AppDatabase;
import com.portfoliocompass.database.dao.PortfolioUploadDao;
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
public final class DatabaseModule_ProvideUploadDaoFactory implements Factory<PortfolioUploadDao> {
  private final Provider<AppDatabase> dbProvider;

  public DatabaseModule_ProvideUploadDaoFactory(Provider<AppDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public PortfolioUploadDao get() {
    return provideUploadDao(dbProvider.get());
  }

  public static DatabaseModule_ProvideUploadDaoFactory create(Provider<AppDatabase> dbProvider) {
    return new DatabaseModule_ProvideUploadDaoFactory(dbProvider);
  }

  public static PortfolioUploadDao provideUploadDao(AppDatabase db) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideUploadDao(db));
  }
}
