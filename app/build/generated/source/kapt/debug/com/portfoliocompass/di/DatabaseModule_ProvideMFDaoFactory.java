package com.portfoliocompass.di;

import com.portfoliocompass.database.AppDatabase;
import com.portfoliocompass.database.dao.MutualFundDao;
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
public final class DatabaseModule_ProvideMFDaoFactory implements Factory<MutualFundDao> {
  private final Provider<AppDatabase> dbProvider;

  public DatabaseModule_ProvideMFDaoFactory(Provider<AppDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public MutualFundDao get() {
    return provideMFDao(dbProvider.get());
  }

  public static DatabaseModule_ProvideMFDaoFactory create(Provider<AppDatabase> dbProvider) {
    return new DatabaseModule_ProvideMFDaoFactory(dbProvider);
  }

  public static MutualFundDao provideMFDao(AppDatabase db) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideMFDao(db));
  }
}
