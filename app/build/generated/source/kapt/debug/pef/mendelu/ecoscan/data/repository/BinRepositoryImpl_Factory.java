package pef.mendelu.ecoscan.data.repository;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import pef.mendelu.ecoscan.data.remote.BinApi;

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
    "cast",
    "deprecation",
    "nullness:initialization.field.uninitialized"
})
public final class BinRepositoryImpl_Factory implements Factory<BinRepositoryImpl> {
  private final Provider<BinApi> binApiProvider;

  private BinRepositoryImpl_Factory(Provider<BinApi> binApiProvider) {
    this.binApiProvider = binApiProvider;
  }

  @Override
  public BinRepositoryImpl get() {
    return newInstance(binApiProvider.get());
  }

  public static BinRepositoryImpl_Factory create(Provider<BinApi> binApiProvider) {
    return new BinRepositoryImpl_Factory(binApiProvider);
  }

  public static BinRepositoryImpl newInstance(BinApi binApi) {
    return new BinRepositoryImpl(binApi);
  }
}
