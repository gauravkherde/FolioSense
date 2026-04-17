package com.portfoliocompass.repository;

import com.google.gson.Gson;
import com.portfoliocompass.database.dao.MutualFundDao;
import com.portfoliocompass.database.dao.PortfolioUploadDao;
import com.portfoliocompass.database.dao.StockDao;
import com.portfoliocompass.network.SupabaseRestService;
import com.portfoliocompass.utils.SessionManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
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
public final class PortfolioRepository_Factory implements Factory<PortfolioRepository> {
  private final Provider<SupabaseRestService> restServiceProvider;

  private final Provider<PortfolioUploadDao> uploadDaoProvider;

  private final Provider<StockDao> stockDaoProvider;

  private final Provider<MutualFundDao> mfDaoProvider;

  private final Provider<SessionManager> sessionProvider;

  private final Provider<Gson> gsonProvider;

  public PortfolioRepository_Factory(Provider<SupabaseRestService> restServiceProvider,
      Provider<PortfolioUploadDao> uploadDaoProvider, Provider<StockDao> stockDaoProvider,
      Provider<MutualFundDao> mfDaoProvider, Provider<SessionManager> sessionProvider,
      Provider<Gson> gsonProvider) {
    this.restServiceProvider = restServiceProvider;
    this.uploadDaoProvider = uploadDaoProvider;
    this.stockDaoProvider = stockDaoProvider;
    this.mfDaoProvider = mfDaoProvider;
    this.sessionProvider = sessionProvider;
    this.gsonProvider = gsonProvider;
  }

  @Override
  public PortfolioRepository get() {
    return newInstance(restServiceProvider.get(), uploadDaoProvider.get(), stockDaoProvider.get(), mfDaoProvider.get(), sessionProvider.get(), gsonProvider.get());
  }

  public static PortfolioRepository_Factory create(
      Provider<SupabaseRestService> restServiceProvider,
      Provider<PortfolioUploadDao> uploadDaoProvider, Provider<StockDao> stockDaoProvider,
      Provider<MutualFundDao> mfDaoProvider, Provider<SessionManager> sessionProvider,
      Provider<Gson> gsonProvider) {
    return new PortfolioRepository_Factory(restServiceProvider, uploadDaoProvider, stockDaoProvider, mfDaoProvider, sessionProvider, gsonProvider);
  }

  public static PortfolioRepository newInstance(SupabaseRestService restService,
      PortfolioUploadDao uploadDao, StockDao stockDao, MutualFundDao mfDao, SessionManager session,
      Gson gson) {
    return new PortfolioRepository(restService, uploadDao, stockDao, mfDao, session, gson);
  }
}
