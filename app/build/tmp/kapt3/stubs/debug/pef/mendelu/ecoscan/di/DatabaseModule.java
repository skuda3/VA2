package pef.mendelu.ecoscan.di;

@dagger.Module()
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0007\u00a8\u0006\u000b"}, d2 = {"Lpef/mendelu/ecoscan/di/DatabaseModule;", "", "<init>", "()V", "provideDatabase", "Lpef/mendelu/ecoscan/data/local/EcoScanDatabase;", "context", "Landroid/content/Context;", "provideScanHistoryDao", "Lpef/mendelu/ecoscan/data/local/ScanHistoryDao;", "database", "app_debug"})
@dagger.hilt.InstallIn(value = {dagger.hilt.components.SingletonComponent.class})
public final class DatabaseModule {
    @org.jetbrains.annotations.NotNull()
    public static final pef.mendelu.ecoscan.di.DatabaseModule INSTANCE = null;
    
    private DatabaseModule() {
        super();
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final pef.mendelu.ecoscan.data.local.EcoScanDatabase provideDatabase(@dagger.hilt.android.qualifiers.ApplicationContext()
    @org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return null;
    }
    
    @dagger.Provides()
    @org.jetbrains.annotations.NotNull()
    public final pef.mendelu.ecoscan.data.local.ScanHistoryDao provideScanHistoryDao(@org.jetbrains.annotations.NotNull()
    pef.mendelu.ecoscan.data.local.EcoScanDatabase database) {
        return null;
    }
}