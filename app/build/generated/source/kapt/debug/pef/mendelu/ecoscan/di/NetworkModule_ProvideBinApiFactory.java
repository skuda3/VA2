package pef.mendelu.ecoscan.di;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import pef.mendelu.ecoscan.data.remote.BinApi;
import retrofit2.Retrofit;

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
public final class NetworkModule_ProvideBinApiFactory implements Factory<BinApi> {
  private final Provider<Retrofit> retrofitProvider;

  private NetworkModule_ProvideBinApiFactory(Provider<Retrofit> retrofitProvider) {
    this.retrofitProvider = retrofitProvider;
  }

  @Override
  public BinApi get() {
    return provideBinApi(retrofitProvider.get());
  }

  public static NetworkModule_ProvideBinApiFactory create(Provider<Retrofit> retrofitProvider) {
    return new NetworkModule_ProvideBinApiFactory(retrofitProvider);
  }

  public static BinApi provideBinApi(Retrofit retrofit) {
    return Preconditions.checkNotNullFromProvides(NetworkModule.INSTANCE.provideBinApi(retrofit));
  }
}
