package pef.mendelu.ecoscan.ui.main;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import pef.mendelu.ecoscan.data.local.ScanHistoryDao;
import pef.mendelu.ecoscan.data.local.SettingsDataStore;
import pef.mendelu.ecoscan.data.repository.BinRepository;

@ScopeMetadata
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class ScanViewModel_Factory implements Factory<ScanViewModel> {
  private final Provider<BinRepository> binRepositoryProvider;

  private final Provider<ScanHistoryDao> scanHistoryDaoProvider;

  private final Provider<SettingsDataStore> settingsDataStoreProvider;

  private final Provider<Context> contextProvider;

  private ScanViewModel_Factory(Provider<BinRepository> binRepositoryProvider,
      Provider<ScanHistoryDao> scanHistoryDaoProvider,
      Provider<SettingsDataStore> settingsDataStoreProvider, Provider<Context> contextProvider) {
    this.binRepositoryProvider = binRepositoryProvider;
    this.scanHistoryDaoProvider = scanHistoryDaoProvider;
    this.settingsDataStoreProvider = settingsDataStoreProvider;
    this.contextProvider = contextProvider;
  }

  @Override
  public ScanViewModel get() {
    return newInstance(binRepositoryProvider.get(), scanHistoryDaoProvider.get(), settingsDataStoreProvider.get(), contextProvider.get());
  }

  public static ScanViewModel_Factory create(Provider<BinRepository> binRepositoryProvider,
      Provider<ScanHistoryDao> scanHistoryDaoProvider,
      Provider<SettingsDataStore> settingsDataStoreProvider, Provider<Context> contextProvider) {
    return new ScanViewModel_Factory(binRepositoryProvider, scanHistoryDaoProvider, settingsDataStoreProvider, contextProvider);
  }

  public static ScanViewModel newInstance(BinRepository binRepository,
      ScanHistoryDao scanHistoryDao, SettingsDataStore settingsDataStore, Context context) {
    return new ScanViewModel(binRepository, scanHistoryDao, settingsDataStore, context);
  }
}
