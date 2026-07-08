package pef.mendelu.ecoscan.ui.profile;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import pef.mendelu.ecoscan.data.auth.AuthRepository;
import pef.mendelu.ecoscan.data.local.ScanHistoryDao;
import pef.mendelu.ecoscan.data.local.SettingsDataStore;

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
    "cast",
    "deprecation",
    "nullness:initialization.field.uninitialized"
})
public final class ProfileViewModel_Factory implements Factory<ProfileViewModel> {
  private final Provider<AuthRepository> authRepositoryProvider;

  private final Provider<ScanHistoryDao> scanHistoryDaoProvider;

  private final Provider<SettingsDataStore> settingsDataStoreProvider;

  private ProfileViewModel_Factory(Provider<AuthRepository> authRepositoryProvider,
      Provider<ScanHistoryDao> scanHistoryDaoProvider,
      Provider<SettingsDataStore> settingsDataStoreProvider) {
    this.authRepositoryProvider = authRepositoryProvider;
    this.scanHistoryDaoProvider = scanHistoryDaoProvider;
    this.settingsDataStoreProvider = settingsDataStoreProvider;
  }

  @Override
  public ProfileViewModel get() {
    return newInstance(authRepositoryProvider.get(), scanHistoryDaoProvider.get(), settingsDataStoreProvider.get());
  }

  public static ProfileViewModel_Factory create(Provider<AuthRepository> authRepositoryProvider,
      Provider<ScanHistoryDao> scanHistoryDaoProvider,
      Provider<SettingsDataStore> settingsDataStoreProvider) {
    return new ProfileViewModel_Factory(authRepositoryProvider, scanHistoryDaoProvider, settingsDataStoreProvider);
  }

  public static ProfileViewModel newInstance(AuthRepository authRepository,
      ScanHistoryDao scanHistoryDao, SettingsDataStore settingsDataStore) {
    return new ProfileViewModel(authRepository, scanHistoryDao, settingsDataStore);
  }
}
