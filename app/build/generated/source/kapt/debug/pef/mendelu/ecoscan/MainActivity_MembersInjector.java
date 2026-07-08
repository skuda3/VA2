package pef.mendelu.ecoscan;

import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import javax.annotation.processing.Generated;
import pef.mendelu.ecoscan.data.auth.AuthRepository;
import pef.mendelu.ecoscan.data.local.SettingsDataStore;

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
public final class MainActivity_MembersInjector implements MembersInjector<MainActivity> {
  private final Provider<AuthRepository> authRepositoryProvider;

  private final Provider<SettingsDataStore> settingsDataStoreProvider;

  private MainActivity_MembersInjector(Provider<AuthRepository> authRepositoryProvider,
      Provider<SettingsDataStore> settingsDataStoreProvider) {
    this.authRepositoryProvider = authRepositoryProvider;
    this.settingsDataStoreProvider = settingsDataStoreProvider;
  }

  @Override
  public void injectMembers(MainActivity instance) {
    injectAuthRepository(instance, authRepositoryProvider.get());
    injectSettingsDataStore(instance, settingsDataStoreProvider.get());
  }

  public static MembersInjector<MainActivity> create(
      Provider<AuthRepository> authRepositoryProvider,
      Provider<SettingsDataStore> settingsDataStoreProvider) {
    return new MainActivity_MembersInjector(authRepositoryProvider, settingsDataStoreProvider);
  }

  @InjectedFieldSignature("pef.mendelu.ecoscan.MainActivity.authRepository")
  public static void injectAuthRepository(MainActivity instance, AuthRepository authRepository) {
    instance.authRepository = authRepository;
  }

  @InjectedFieldSignature("pef.mendelu.ecoscan.MainActivity.settingsDataStore")
  public static void injectSettingsDataStore(MainActivity instance,
      SettingsDataStore settingsDataStore) {
    instance.settingsDataStore = settingsDataStore;
  }
}
