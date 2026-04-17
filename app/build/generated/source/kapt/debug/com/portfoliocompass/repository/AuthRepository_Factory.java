package com.portfoliocompass.repository;

import com.portfoliocompass.network.SupabaseAuthService;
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
public final class AuthRepository_Factory implements Factory<AuthRepository> {
  private final Provider<SupabaseAuthService> authServiceProvider;

  private final Provider<SessionManager> sessionProvider;

  public AuthRepository_Factory(Provider<SupabaseAuthService> authServiceProvider,
      Provider<SessionManager> sessionProvider) {
    this.authServiceProvider = authServiceProvider;
    this.sessionProvider = sessionProvider;
  }

  @Override
  public AuthRepository get() {
    return newInstance(authServiceProvider.get(), sessionProvider.get());
  }

  public static AuthRepository_Factory create(Provider<SupabaseAuthService> authServiceProvider,
      Provider<SessionManager> sessionProvider) {
    return new AuthRepository_Factory(authServiceProvider, sessionProvider);
  }

  public static AuthRepository newInstance(SupabaseAuthService authService,
      SessionManager session) {
    return new AuthRepository(authService, session);
  }
}
