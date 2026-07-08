package pef.mendelu.ecoscan.di;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import pef.mendelu.ecoscan.data.local.EcoScanDatabase;
import pef.mendelu.ecoscan.data.local.ScanHistoryDao;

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
public final class DatabaseModule_ProvideScanHistoryDaoFactory implements Factory<ScanHistoryDao> {
  private final Provider<EcoScanDatabase> databaseProvider;

  private DatabaseModule_ProvideScanHistoryDaoFactory(Provider<EcoScanDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public ScanHistoryDao get() {
    return provideScanHistoryDao(databaseProvider.get());
  }

  public static DatabaseModule_ProvideScanHistoryDaoFactory create(
      Provider<EcoScanDatabase> databaseProvider) {
    return new DatabaseModule_ProvideScanHistoryDaoFactory(databaseProvider);
  }

  public static ScanHistoryDao provideScanHistoryDao(EcoScanDatabase database) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideScanHistoryDao(database));
  }
}
