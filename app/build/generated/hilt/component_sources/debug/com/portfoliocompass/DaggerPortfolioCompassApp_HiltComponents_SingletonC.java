package com.portfoliocompass;

import android.app.Activity;
import android.app.Service;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.gson.Gson;
import com.portfoliocompass.database.AppDatabase;
import com.portfoliocompass.database.dao.MutualFundDao;
import com.portfoliocompass.database.dao.PortfolioUploadDao;
import com.portfoliocompass.database.dao.PriceCacheDao;
import com.portfoliocompass.database.dao.StockDao;
import com.portfoliocompass.di.DatabaseModule_ProvideDatabaseFactory;
import com.portfoliocompass.di.DatabaseModule_ProvideMFDaoFactory;
import com.portfoliocompass.di.DatabaseModule_ProvidePriceCacheDaoFactory;
import com.portfoliocompass.di.DatabaseModule_ProvideStockDaoFactory;
import com.portfoliocompass.di.DatabaseModule_ProvideUploadDaoFactory;
import com.portfoliocompass.di.NetworkModule_ProvideAuthRetrofitFactory;
import com.portfoliocompass.di.NetworkModule_ProvideAuthServiceFactory;
import com.portfoliocompass.di.NetworkModule_ProvideEdgeRetrofitFactory;
import com.portfoliocompass.di.NetworkModule_ProvideEdgeServiceFactory;
import com.portfoliocompass.di.NetworkModule_ProvideGsonFactory;
import com.portfoliocompass.di.NetworkModule_ProvideOkHttpClientFactory;
import com.portfoliocompass.di.NetworkModule_ProvideRestRetrofitFactory;
import com.portfoliocompass.di.NetworkModule_ProvideRestServiceFactory;
import com.portfoliocompass.network.SupabaseAuthService;
import com.portfoliocompass.network.SupabaseEdgeFunctionService;
import com.portfoliocompass.network.SupabaseRestService;
import com.portfoliocompass.repository.AuthRepository;
import com.portfoliocompass.repository.PortfolioRepository;
import com.portfoliocompass.repository.PriceRepository;
import com.portfoliocompass.ui.activities.AuthActivity;
import com.portfoliocompass.ui.activities.MainActivity;
import com.portfoliocompass.ui.activities.SplashActivity;
import com.portfoliocompass.ui.activities.SplashActivity_MembersInjector;
import com.portfoliocompass.ui.fragments.AnalyticsFragment;
import com.portfoliocompass.ui.fragments.ComparisonFragment;
import com.portfoliocompass.ui.fragments.DashboardFragment;
import com.portfoliocompass.ui.fragments.HistoryFragment;
import com.portfoliocompass.ui.fragments.InsightsFragment;
import com.portfoliocompass.ui.fragments.UploadFragment;
import com.portfoliocompass.utils.SessionManager;
import com.portfoliocompass.viewmodel.AnalyticsViewModel;
import com.portfoliocompass.viewmodel.AnalyticsViewModel_HiltModules;
import com.portfoliocompass.viewmodel.AuthViewModel;
import com.portfoliocompass.viewmodel.AuthViewModel_HiltModules;
import com.portfoliocompass.viewmodel.ComparisonViewModel;
import com.portfoliocompass.viewmodel.ComparisonViewModel_HiltModules;
import com.portfoliocompass.viewmodel.DashboardViewModel;
import com.portfoliocompass.viewmodel.DashboardViewModel_HiltModules;
import com.portfoliocompass.viewmodel.HistoryViewModel;
import com.portfoliocompass.viewmodel.HistoryViewModel_HiltModules;
import com.portfoliocompass.viewmodel.UploadViewModel;
import com.portfoliocompass.viewmodel.UploadViewModel_HiltModules;
import dagger.hilt.android.ActivityRetainedLifecycle;
import dagger.hilt.android.ViewModelLifecycle;
import dagger.hilt.android.internal.builders.ActivityComponentBuilder;
import dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder;
import dagger.hilt.android.internal.builders.FragmentComponentBuilder;
import dagger.hilt.android.internal.builders.ServiceComponentBuilder;
import dagger.hilt.android.internal.builders.ViewComponentBuilder;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories_InternalFactoryFactory_Factory;
import dagger.hilt.android.internal.managers.ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory;
import dagger.hilt.android.internal.managers.SavedStateHandleHolder;
import dagger.hilt.android.internal.modules.ApplicationContextModule;
import dagger.hilt.android.internal.modules.ApplicationContextModule_ProvideContextFactory;
import dagger.internal.DaggerGenerated;
import dagger.internal.DoubleCheck;
import dagger.internal.IdentifierNameString;
import dagger.internal.KeepFieldType;
import dagger.internal.LazyClassKeyMap;
import dagger.internal.MapBuilder;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;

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
public final class DaggerPortfolioCompassApp_HiltComponents_SingletonC {
  private DaggerPortfolioCompassApp_HiltComponents_SingletonC() {
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private ApplicationContextModule applicationContextModule;

    private Builder() {
    }

    public Builder applicationContextModule(ApplicationContextModule applicationContextModule) {
      this.applicationContextModule = Preconditions.checkNotNull(applicationContextModule);
      return this;
    }

    public PortfolioCompassApp_HiltComponents.SingletonC build() {
      Preconditions.checkBuilderRequirement(applicationContextModule, ApplicationContextModule.class);
      return new SingletonCImpl(applicationContextModule);
    }
  }

  private static final class ActivityRetainedCBuilder implements PortfolioCompassApp_HiltComponents.ActivityRetainedC.Builder {
    private final SingletonCImpl singletonCImpl;

    private SavedStateHandleHolder savedStateHandleHolder;

    private ActivityRetainedCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ActivityRetainedCBuilder savedStateHandleHolder(
        SavedStateHandleHolder savedStateHandleHolder) {
      this.savedStateHandleHolder = Preconditions.checkNotNull(savedStateHandleHolder);
      return this;
    }

    @Override
    public PortfolioCompassApp_HiltComponents.ActivityRetainedC build() {
      Preconditions.checkBuilderRequirement(savedStateHandleHolder, SavedStateHandleHolder.class);
      return new ActivityRetainedCImpl(singletonCImpl, savedStateHandleHolder);
    }
  }

  private static final class ActivityCBuilder implements PortfolioCompassApp_HiltComponents.ActivityC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private Activity activity;

    private ActivityCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ActivityCBuilder activity(Activity activity) {
      this.activity = Preconditions.checkNotNull(activity);
      return this;
    }

    @Override
    public PortfolioCompassApp_HiltComponents.ActivityC build() {
      Preconditions.checkBuilderRequirement(activity, Activity.class);
      return new ActivityCImpl(singletonCImpl, activityRetainedCImpl, activity);
    }
  }

  private static final class FragmentCBuilder implements PortfolioCompassApp_HiltComponents.FragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private Fragment fragment;

    private FragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public FragmentCBuilder fragment(Fragment fragment) {
      this.fragment = Preconditions.checkNotNull(fragment);
      return this;
    }

    @Override
    public PortfolioCompassApp_HiltComponents.FragmentC build() {
      Preconditions.checkBuilderRequirement(fragment, Fragment.class);
      return new FragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragment);
    }
  }

  private static final class ViewWithFragmentCBuilder implements PortfolioCompassApp_HiltComponents.ViewWithFragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private View view;

    private ViewWithFragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;
    }

    @Override
    public ViewWithFragmentCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public PortfolioCompassApp_HiltComponents.ViewWithFragmentC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewWithFragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl, view);
    }
  }

  private static final class ViewCBuilder implements PortfolioCompassApp_HiltComponents.ViewC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private View view;

    private ViewCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public ViewCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public PortfolioCompassApp_HiltComponents.ViewC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, view);
    }
  }

  private static final class ViewModelCBuilder implements PortfolioCompassApp_HiltComponents.ViewModelC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private SavedStateHandle savedStateHandle;

    private ViewModelLifecycle viewModelLifecycle;

    private ViewModelCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ViewModelCBuilder savedStateHandle(SavedStateHandle handle) {
      this.savedStateHandle = Preconditions.checkNotNull(handle);
      return this;
    }

    @Override
    public ViewModelCBuilder viewModelLifecycle(ViewModelLifecycle viewModelLifecycle) {
      this.viewModelLifecycle = Preconditions.checkNotNull(viewModelLifecycle);
      return this;
    }

    @Override
    public PortfolioCompassApp_HiltComponents.ViewModelC build() {
      Preconditions.checkBuilderRequirement(savedStateHandle, SavedStateHandle.class);
      Preconditions.checkBuilderRequirement(viewModelLifecycle, ViewModelLifecycle.class);
      return new ViewModelCImpl(singletonCImpl, activityRetainedCImpl, savedStateHandle, viewModelLifecycle);
    }
  }

  private static final class ServiceCBuilder implements PortfolioCompassApp_HiltComponents.ServiceC.Builder {
    private final SingletonCImpl singletonCImpl;

    private Service service;

    private ServiceCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ServiceCBuilder service(Service service) {
      this.service = Preconditions.checkNotNull(service);
      return this;
    }

    @Override
    public PortfolioCompassApp_HiltComponents.ServiceC build() {
      Preconditions.checkBuilderRequirement(service, Service.class);
      return new ServiceCImpl(singletonCImpl, service);
    }
  }

  private static final class ViewWithFragmentCImpl extends PortfolioCompassApp_HiltComponents.ViewWithFragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private final ViewWithFragmentCImpl viewWithFragmentCImpl = this;

    private ViewWithFragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;


    }
  }

  private static final class FragmentCImpl extends PortfolioCompassApp_HiltComponents.FragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl = this;

    private FragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        Fragment fragmentParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }

    @Override
    public void injectAnalyticsFragment(AnalyticsFragment analyticsFragment) {
    }

    @Override
    public void injectComparisonFragment(ComparisonFragment comparisonFragment) {
    }

    @Override
    public void injectDashboardFragment(DashboardFragment dashboardFragment) {
    }

    @Override
    public void injectHistoryFragment(HistoryFragment historyFragment) {
    }

    @Override
    public void injectInsightsFragment(InsightsFragment insightsFragment) {
    }

    @Override
    public void injectUploadFragment(UploadFragment uploadFragment) {
    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return activityCImpl.getHiltInternalFactoryFactory();
    }

    @Override
    public ViewWithFragmentComponentBuilder viewWithFragmentComponentBuilder() {
      return new ViewWithFragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl);
    }
  }

  private static final class ViewCImpl extends PortfolioCompassApp_HiltComponents.ViewC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final ViewCImpl viewCImpl = this;

    private ViewCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }
  }

  private static final class ActivityCImpl extends PortfolioCompassApp_HiltComponents.ActivityC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl = this;

    private ActivityCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, Activity activityParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;


    }

    @Override
    public void injectAuthActivity(AuthActivity authActivity) {
    }

    @Override
    public void injectMainActivity(MainActivity mainActivity) {
    }

    @Override
    public void injectSplashActivity(SplashActivity splashActivity) {
      injectSplashActivity2(splashActivity);
    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return DefaultViewModelFactories_InternalFactoryFactory_Factory.newInstance(getViewModelKeys(), new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl));
    }

    @Override
    public Map<Class<?>, Boolean> getViewModelKeys() {
      return LazyClassKeyMap.<Boolean>of(MapBuilder.<String, Boolean>newMapBuilder(6).put(LazyClassKeyProvider.com_portfoliocompass_viewmodel_AnalyticsViewModel, AnalyticsViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_portfoliocompass_viewmodel_AuthViewModel, AuthViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_portfoliocompass_viewmodel_ComparisonViewModel, ComparisonViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_portfoliocompass_viewmodel_DashboardViewModel, DashboardViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_portfoliocompass_viewmodel_HistoryViewModel, HistoryViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_portfoliocompass_viewmodel_UploadViewModel, UploadViewModel_HiltModules.KeyModule.provide()).build());
    }

    @Override
    public ViewModelComponentBuilder getViewModelComponentBuilder() {
      return new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public FragmentComponentBuilder fragmentComponentBuilder() {
      return new FragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @Override
    public ViewComponentBuilder viewComponentBuilder() {
      return new ViewCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @CanIgnoreReturnValue
    private SplashActivity injectSplashActivity2(SplashActivity instance) {
      SplashActivity_MembersInjector.injectAuthRepo(instance, singletonCImpl.authRepositoryProvider.get());
      return instance;
    }

    @IdentifierNameString
    private static final class LazyClassKeyProvider {
      static String com_portfoliocompass_viewmodel_HistoryViewModel = "com.portfoliocompass.viewmodel.HistoryViewModel";

      static String com_portfoliocompass_viewmodel_AnalyticsViewModel = "com.portfoliocompass.viewmodel.AnalyticsViewModel";

      static String com_portfoliocompass_viewmodel_AuthViewModel = "com.portfoliocompass.viewmodel.AuthViewModel";

      static String com_portfoliocompass_viewmodel_UploadViewModel = "com.portfoliocompass.viewmodel.UploadViewModel";

      static String com_portfoliocompass_viewmodel_ComparisonViewModel = "com.portfoliocompass.viewmodel.ComparisonViewModel";

      static String com_portfoliocompass_viewmodel_DashboardViewModel = "com.portfoliocompass.viewmodel.DashboardViewModel";

      @KeepFieldType
      HistoryViewModel com_portfoliocompass_viewmodel_HistoryViewModel2;

      @KeepFieldType
      AnalyticsViewModel com_portfoliocompass_viewmodel_AnalyticsViewModel2;

      @KeepFieldType
      AuthViewModel com_portfoliocompass_viewmodel_AuthViewModel2;

      @KeepFieldType
      UploadViewModel com_portfoliocompass_viewmodel_UploadViewModel2;

      @KeepFieldType
      ComparisonViewModel com_portfoliocompass_viewmodel_ComparisonViewModel2;

      @KeepFieldType
      DashboardViewModel com_portfoliocompass_viewmodel_DashboardViewModel2;
    }
  }

  private static final class ViewModelCImpl extends PortfolioCompassApp_HiltComponents.ViewModelC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ViewModelCImpl viewModelCImpl = this;

    private Provider<AnalyticsViewModel> analyticsViewModelProvider;

    private Provider<AuthViewModel> authViewModelProvider;

    private Provider<ComparisonViewModel> comparisonViewModelProvider;

    private Provider<DashboardViewModel> dashboardViewModelProvider;

    private Provider<HistoryViewModel> historyViewModelProvider;

    private Provider<UploadViewModel> uploadViewModelProvider;

    private ViewModelCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, SavedStateHandle savedStateHandleParam,
        ViewModelLifecycle viewModelLifecycleParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;

      initialize(savedStateHandleParam, viewModelLifecycleParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandle savedStateHandleParam,
        final ViewModelLifecycle viewModelLifecycleParam) {
      this.analyticsViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 0);
      this.authViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 1);
      this.comparisonViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 2);
      this.dashboardViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 3);
      this.historyViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 4);
      this.uploadViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 5);
    }

    @Override
    public Map<Class<?>, javax.inject.Provider<ViewModel>> getHiltViewModelMap() {
      return LazyClassKeyMap.<javax.inject.Provider<ViewModel>>of(MapBuilder.<String, javax.inject.Provider<ViewModel>>newMapBuilder(6).put(LazyClassKeyProvider.com_portfoliocompass_viewmodel_AnalyticsViewModel, ((Provider) analyticsViewModelProvider)).put(LazyClassKeyProvider.com_portfoliocompass_viewmodel_AuthViewModel, ((Provider) authViewModelProvider)).put(LazyClassKeyProvider.com_portfoliocompass_viewmodel_ComparisonViewModel, ((Provider) comparisonViewModelProvider)).put(LazyClassKeyProvider.com_portfoliocompass_viewmodel_DashboardViewModel, ((Provider) dashboardViewModelProvider)).put(LazyClassKeyProvider.com_portfoliocompass_viewmodel_HistoryViewModel, ((Provider) historyViewModelProvider)).put(LazyClassKeyProvider.com_portfoliocompass_viewmodel_UploadViewModel, ((Provider) uploadViewModelProvider)).build());
    }

    @Override
    public Map<Class<?>, Object> getHiltViewModelAssistedMap() {
      return Collections.<Class<?>, Object>emptyMap();
    }

    @IdentifierNameString
    private static final class LazyClassKeyProvider {
      static String com_portfoliocompass_viewmodel_AnalyticsViewModel = "com.portfoliocompass.viewmodel.AnalyticsViewModel";

      static String com_portfoliocompass_viewmodel_UploadViewModel = "com.portfoliocompass.viewmodel.UploadViewModel";

      static String com_portfoliocompass_viewmodel_HistoryViewModel = "com.portfoliocompass.viewmodel.HistoryViewModel";

      static String com_portfoliocompass_viewmodel_AuthViewModel = "com.portfoliocompass.viewmodel.AuthViewModel";

      static String com_portfoliocompass_viewmodel_DashboardViewModel = "com.portfoliocompass.viewmodel.DashboardViewModel";

      static String com_portfoliocompass_viewmodel_ComparisonViewModel = "com.portfoliocompass.viewmodel.ComparisonViewModel";

      @KeepFieldType
      AnalyticsViewModel com_portfoliocompass_viewmodel_AnalyticsViewModel2;

      @KeepFieldType
      UploadViewModel com_portfoliocompass_viewmodel_UploadViewModel2;

      @KeepFieldType
      HistoryViewModel com_portfoliocompass_viewmodel_HistoryViewModel2;

      @KeepFieldType
      AuthViewModel com_portfoliocompass_viewmodel_AuthViewModel2;

      @KeepFieldType
      DashboardViewModel com_portfoliocompass_viewmodel_DashboardViewModel2;

      @KeepFieldType
      ComparisonViewModel com_portfoliocompass_viewmodel_ComparisonViewModel2;
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final ViewModelCImpl viewModelCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          ViewModelCImpl viewModelCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.viewModelCImpl = viewModelCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.portfoliocompass.viewmodel.AnalyticsViewModel 
          return (T) new AnalyticsViewModel();

          case 1: // com.portfoliocompass.viewmodel.AuthViewModel 
          return (T) new AuthViewModel(singletonCImpl.authRepositoryProvider.get());

          case 2: // com.portfoliocompass.viewmodel.ComparisonViewModel 
          return (T) new ComparisonViewModel(singletonCImpl.portfolioRepositoryProvider.get());

          case 3: // com.portfoliocompass.viewmodel.DashboardViewModel 
          return (T) new DashboardViewModel(singletonCImpl.portfolioRepositoryProvider.get(), singletonCImpl.priceRepositoryProvider.get());

          case 4: // com.portfoliocompass.viewmodel.HistoryViewModel 
          return (T) new HistoryViewModel(singletonCImpl.portfolioRepositoryProvider.get());

          case 5: // com.portfoliocompass.viewmodel.UploadViewModel 
          return (T) new UploadViewModel(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule), singletonCImpl.portfolioRepositoryProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ActivityRetainedCImpl extends PortfolioCompassApp_HiltComponents.ActivityRetainedC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl = this;

    private Provider<ActivityRetainedLifecycle> provideActivityRetainedLifecycleProvider;

    private ActivityRetainedCImpl(SingletonCImpl singletonCImpl,
        SavedStateHandleHolder savedStateHandleHolderParam) {
      this.singletonCImpl = singletonCImpl;

      initialize(savedStateHandleHolderParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandleHolder savedStateHandleHolderParam) {
      this.provideActivityRetainedLifecycleProvider = DoubleCheck.provider(new SwitchingProvider<ActivityRetainedLifecycle>(singletonCImpl, activityRetainedCImpl, 0));
    }

    @Override
    public ActivityComponentBuilder activityComponentBuilder() {
      return new ActivityCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public ActivityRetainedLifecycle getActivityRetainedLifecycle() {
      return provideActivityRetainedLifecycleProvider.get();
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // dagger.hilt.android.ActivityRetainedLifecycle 
          return (T) ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory.provideActivityRetainedLifecycle();

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ServiceCImpl extends PortfolioCompassApp_HiltComponents.ServiceC {
    private final SingletonCImpl singletonCImpl;

    private final ServiceCImpl serviceCImpl = this;

    private ServiceCImpl(SingletonCImpl singletonCImpl, Service serviceParam) {
      this.singletonCImpl = singletonCImpl;


    }
  }

  private static final class SingletonCImpl extends PortfolioCompassApp_HiltComponents.SingletonC {
    private final ApplicationContextModule applicationContextModule;

    private final SingletonCImpl singletonCImpl = this;

    private Provider<OkHttpClient> provideOkHttpClientProvider;

    private Provider<Gson> provideGsonProvider;

    private Provider<Retrofit> provideAuthRetrofitProvider;

    private Provider<SupabaseAuthService> provideAuthServiceProvider;

    private Provider<SessionManager> sessionManagerProvider;

    private Provider<AuthRepository> authRepositoryProvider;

    private Provider<Retrofit> provideRestRetrofitProvider;

    private Provider<SupabaseRestService> provideRestServiceProvider;

    private Provider<AppDatabase> provideDatabaseProvider;

    private Provider<PortfolioRepository> portfolioRepositoryProvider;

    private Provider<Retrofit> provideEdgeRetrofitProvider;

    private Provider<SupabaseEdgeFunctionService> provideEdgeServiceProvider;

    private Provider<PriceRepository> priceRepositoryProvider;

    private SingletonCImpl(ApplicationContextModule applicationContextModuleParam) {
      this.applicationContextModule = applicationContextModuleParam;
      initialize(applicationContextModuleParam);

    }

    private PortfolioUploadDao portfolioUploadDao() {
      return DatabaseModule_ProvideUploadDaoFactory.provideUploadDao(provideDatabaseProvider.get());
    }

    private StockDao stockDao() {
      return DatabaseModule_ProvideStockDaoFactory.provideStockDao(provideDatabaseProvider.get());
    }

    private MutualFundDao mutualFundDao() {
      return DatabaseModule_ProvideMFDaoFactory.provideMFDao(provideDatabaseProvider.get());
    }

    private PriceCacheDao priceCacheDao() {
      return DatabaseModule_ProvidePriceCacheDaoFactory.providePriceCacheDao(provideDatabaseProvider.get());
    }

    @SuppressWarnings("unchecked")
    private void initialize(final ApplicationContextModule applicationContextModuleParam) {
      this.provideOkHttpClientProvider = DoubleCheck.provider(new SwitchingProvider<OkHttpClient>(singletonCImpl, 3));
      this.provideGsonProvider = DoubleCheck.provider(new SwitchingProvider<Gson>(singletonCImpl, 4));
      this.provideAuthRetrofitProvider = DoubleCheck.provider(new SwitchingProvider<Retrofit>(singletonCImpl, 2));
      this.provideAuthServiceProvider = DoubleCheck.provider(new SwitchingProvider<SupabaseAuthService>(singletonCImpl, 1));
      this.sessionManagerProvider = DoubleCheck.provider(new SwitchingProvider<SessionManager>(singletonCImpl, 5));
      this.authRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<AuthRepository>(singletonCImpl, 0));
      this.provideRestRetrofitProvider = DoubleCheck.provider(new SwitchingProvider<Retrofit>(singletonCImpl, 8));
      this.provideRestServiceProvider = DoubleCheck.provider(new SwitchingProvider<SupabaseRestService>(singletonCImpl, 7));
      this.provideDatabaseProvider = DoubleCheck.provider(new SwitchingProvider<AppDatabase>(singletonCImpl, 9));
      this.portfolioRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<PortfolioRepository>(singletonCImpl, 6));
      this.provideEdgeRetrofitProvider = DoubleCheck.provider(new SwitchingProvider<Retrofit>(singletonCImpl, 12));
      this.provideEdgeServiceProvider = DoubleCheck.provider(new SwitchingProvider<SupabaseEdgeFunctionService>(singletonCImpl, 11));
      this.priceRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<PriceRepository>(singletonCImpl, 10));
    }

    @Override
    public void injectPortfolioCompassApp(PortfolioCompassApp portfolioCompassApp) {
    }

    @Override
    public Set<Boolean> getDisableFragmentGetContextFix() {
      return Collections.<Boolean>emptySet();
    }

    @Override
    public ActivityRetainedComponentBuilder retainedComponentBuilder() {
      return new ActivityRetainedCBuilder(singletonCImpl);
    }

    @Override
    public ServiceComponentBuilder serviceComponentBuilder() {
      return new ServiceCBuilder(singletonCImpl);
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.portfoliocompass.repository.AuthRepository 
          return (T) new AuthRepository(singletonCImpl.provideAuthServiceProvider.get(), singletonCImpl.sessionManagerProvider.get());

          case 1: // com.portfoliocompass.network.SupabaseAuthService 
          return (T) NetworkModule_ProvideAuthServiceFactory.provideAuthService(singletonCImpl.provideAuthRetrofitProvider.get());

          case 2: // @javax.inject.Named("auth") retrofit2.Retrofit 
          return (T) NetworkModule_ProvideAuthRetrofitFactory.provideAuthRetrofit(singletonCImpl.provideOkHttpClientProvider.get(), singletonCImpl.provideGsonProvider.get());

          case 3: // okhttp3.OkHttpClient 
          return (T) NetworkModule_ProvideOkHttpClientFactory.provideOkHttpClient();

          case 4: // com.google.gson.Gson 
          return (T) NetworkModule_ProvideGsonFactory.provideGson();

          case 5: // com.portfoliocompass.utils.SessionManager 
          return (T) new SessionManager(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 6: // com.portfoliocompass.repository.PortfolioRepository 
          return (T) new PortfolioRepository(singletonCImpl.provideRestServiceProvider.get(), singletonCImpl.portfolioUploadDao(), singletonCImpl.stockDao(), singletonCImpl.mutualFundDao(), singletonCImpl.sessionManagerProvider.get(), singletonCImpl.provideGsonProvider.get());

          case 7: // com.portfoliocompass.network.SupabaseRestService 
          return (T) NetworkModule_ProvideRestServiceFactory.provideRestService(singletonCImpl.provideRestRetrofitProvider.get());

          case 8: // @javax.inject.Named("rest") retrofit2.Retrofit 
          return (T) NetworkModule_ProvideRestRetrofitFactory.provideRestRetrofit(singletonCImpl.provideOkHttpClientProvider.get(), singletonCImpl.provideGsonProvider.get());

          case 9: // com.portfoliocompass.database.AppDatabase 
          return (T) DatabaseModule_ProvideDatabaseFactory.provideDatabase(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 10: // com.portfoliocompass.repository.PriceRepository 
          return (T) new PriceRepository(singletonCImpl.provideEdgeServiceProvider.get(), singletonCImpl.priceCacheDao(), singletonCImpl.sessionManagerProvider.get());

          case 11: // com.portfoliocompass.network.SupabaseEdgeFunctionService 
          return (T) NetworkModule_ProvideEdgeServiceFactory.provideEdgeService(singletonCImpl.provideEdgeRetrofitProvider.get());

          case 12: // @javax.inject.Named("edge") retrofit2.Retrofit 
          return (T) NetworkModule_ProvideEdgeRetrofitFactory.provideEdgeRetrofit(singletonCImpl.provideOkHttpClientProvider.get(), singletonCImpl.provideGsonProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }
}
