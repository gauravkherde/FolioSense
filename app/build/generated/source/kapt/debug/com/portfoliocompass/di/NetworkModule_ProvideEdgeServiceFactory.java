package com.portfoliocompass.di;

import com.portfoliocompass.network.SupabaseEdgeFunctionService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;
import retrofit2.Retrofit;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata("javax.inject.Named")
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
public final class NetworkModule_ProvideEdgeServiceFactory implements Factory<SupabaseEdgeFunctionService> {
  private final Provider<Retrofit> retrofitProvider;

  public NetworkModule_ProvideEdgeServiceFactory(Provider<Retrofit> retrofitProvider) {
    this.retrofitProvider = retrofitProvider;
  }

  @Override
  public SupabaseEdgeFunctionService get() {
    return provideEdgeService(retrofitProvider.get());
  }

  public static NetworkModule_ProvideEdgeServiceFactory create(
      Provider<Retrofit> retrofitProvider) {
    return new NetworkModule_ProvideEdgeServiceFactory(retrofitProvider);
  }

  public static SupabaseEdgeFunctionService provideEdgeService(Retrofit retrofit) {
    return Preconditions.checkNotNullFromProvides(NetworkModule.INSTANCE.provideEdgeService(retrofit));
  }
}
