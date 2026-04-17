package com.portfoliocompass.repository;

import com.portfoliocompass.database.dao.PriceCacheDao;
import com.portfoliocompass.network.SupabaseEdgeFunctionService;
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
public final class PriceRepository_Factory implements Factory<PriceRepository> {
  private final Provider<SupabaseEdgeFunctionService> edgeServiceProvider;

  private final Provider<PriceCacheDao> priceCacheDaoProvider;

  private final Provider<SessionManager> sessionProvider;

  public PriceRepository_Factory(Provider<SupabaseEdgeFunctionService> edgeServiceProvider,
      Provider<PriceCacheDao> priceCacheDaoProvider, Provider<SessionManager> sessionProvider) {
    this.edgeServiceProvider = edgeServiceProvider;
    this.priceCacheDaoProvider = priceCacheDaoProvider;
    this.sessionProvider = sessionProvider;
  }

  @Override
  public PriceRepository get() {
    return newInstance(edgeServiceProvider.get(), priceCacheDaoProvider.get(), sessionProvider.get());
  }

  public static PriceRepository_Factory create(
      Provider<SupabaseEdgeFunctionService> edgeServiceProvider,
      Provider<PriceCacheDao> priceCacheDaoProvider, Provider<SessionManager> sessionProvider) {
    return new PriceRepository_Factory(edgeServiceProvider, priceCacheDaoProvider, sessionProvider);
  }

  public static PriceRepository newInstance(SupabaseEdgeFunctionService edgeService,
      PriceCacheDao priceCacheDao, SessionManager session) {
    return new PriceRepository(edgeService, priceCacheDao, session);
  }
}
