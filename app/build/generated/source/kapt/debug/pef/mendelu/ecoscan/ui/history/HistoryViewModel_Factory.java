package pef.mendelu.ecoscan.ui.history;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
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
public final class HistoryViewModel_Factory implements Factory<HistoryViewModel> {
  private final Provider<ScanHistoryDao> scanHistoryDaoProvider;

  private HistoryViewModel_Factory(Provider<ScanHistoryDao> scanHistoryDaoProvider) {
    this.scanHistoryDaoProvider = scanHistoryDaoProvider;
  }

  @Override
  public HistoryViewModel get() {
    return newInstance(scanHistoryDaoProvider.get());
  }

  public static HistoryViewModel_Factory create(Provider<ScanHistoryDao> scanHistoryDaoProvider) {
    return new HistoryViewModel_Factory(scanHistoryDaoProvider);
  }

  public static HistoryViewModel newInstance(ScanHistoryDao scanHistoryDao) {
    return new HistoryViewModel(scanHistoryDao);
  }
}
