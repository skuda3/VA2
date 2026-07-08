package pef.mendelu.ecoscan.ui.map;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import pef.mendelu.ecoscan.data.local.SettingsDataStore;
import pef.mendelu.ecoscan.data.repository.BinRepository;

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
public final class MapViewModel_Factory implements Factory<MapViewModel> {
  private final Provider<BinRepository> binRepositoryProvider;

  private final Provider<SettingsDataStore> settingsDataStoreProvider;

  private MapViewModel_Factory(Provider<BinRepository> binRepositoryProvider,
      Provider<SettingsDataStore> settingsDataStoreProvider) {
    this.binRepositoryProvider = binRepositoryProvider;
    this.settingsDataStoreProvider = settingsDataStoreProvider;
  }

  @Override
  public MapViewModel get() {
    return newInstance(binRepositoryProvider.get(), settingsDataStoreProvider.get());
  }

  public static MapViewModel_Factory create(Provider<BinRepository> binRepositoryProvider,
      Provider<SettingsDataStore> settingsDataStoreProvider) {
    return new MapViewModel_Factory(binRepositoryProvider, settingsDataStoreProvider);
  }

  public static MapViewModel newInstance(BinRepository binRepository,
      SettingsDataStore settingsDataStore) {
    return new MapViewModel(binRepository, settingsDataStore);
  }
}
