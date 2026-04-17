package com.portfoliocompass.ui.activities;

import com.portfoliocompass.repository.AuthRepository;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class SplashActivity_MembersInjector implements MembersInjector<SplashActivity> {
  private final Provider<AuthRepository> authRepoProvider;

  public SplashActivity_MembersInjector(Provider<AuthRepository> authRepoProvider) {
    this.authRepoProvider = authRepoProvider;
  }

  public static MembersInjector<SplashActivity> create(Provider<AuthRepository> authRepoProvider) {
    return new SplashActivity_MembersInjector(authRepoProvider);
  }

  @Override
  public void injectMembers(SplashActivity instance) {
    injectAuthRepo(instance, authRepoProvider.get());
  }

  @InjectedFieldSignature("com.portfoliocompass.ui.activities.SplashActivity.authRepo")
  public static void injectAuthRepo(SplashActivity instance, AuthRepository authRepo) {
    instance.authRepo = authRepo;
  }
}
