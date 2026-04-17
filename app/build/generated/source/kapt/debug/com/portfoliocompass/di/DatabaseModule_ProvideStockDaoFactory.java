package com.portfoliocompass.di;

import com.portfoliocompass.database.AppDatabase;
import com.portfoliocompass.database.dao.StockDao;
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
public final class DatabaseModule_ProvideStockDaoFactory implements Factory<StockDao> {
  private final Provider<AppDatabase> dbProvider;

  public DatabaseModule_ProvideStockDaoFactory(Provider<AppDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public StockDao get() {
    return provideStockDao(dbProvider.get());
  }

  public static DatabaseModule_ProvideStockDaoFactory create(Provider<AppDatabase> dbProvider) {
    return new DatabaseModule_ProvideStockDaoFactory(dbProvider);
  }

  public static StockDao provideStockDao(AppDatabase db) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideStockDao(db));
  }
}
