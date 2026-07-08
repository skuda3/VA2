package pef.mendelu.ecoscan.data.repository;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J4\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0096@\u00a2\u0006\u0002\u0010\u0011J\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0096@\u00a2\u0006\u0002\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000eH\u0002J(\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001b"}, d2 = {"Lpef/mendelu/ecoscan/data/repository/BinRepositoryImpl;", "Lpef/mendelu/ecoscan/data/repository/BinRepository;", "binApi", "Lpef/mendelu/ecoscan/data/remote/BinApi;", "<init>", "(Lpef/mendelu/ecoscan/data/remote/BinApi;)V", "cachedStations", "", "Lpef/mendelu/ecoscan/data/model/Station;", "getNearestStations", "lat", "", "lng", "type", "", "limit", "", "(DDLjava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllStations", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getBinType", "commodity", "calculateDistance", "lat1", "lon1", "lat2", "lon2", "app_debug"})
public final class BinRepositoryImpl implements pef.mendelu.ecoscan.data.repository.BinRepository {
    @org.jetbrains.annotations.NotNull()
    private final pef.mendelu.ecoscan.data.remote.BinApi binApi = null;
    @org.jetbrains.annotations.Nullable()
    private java.util.List<pef.mendelu.ecoscan.data.model.Station> cachedStations;
    
    @javax.inject.Inject()
    public BinRepositoryImpl(@org.jetbrains.annotations.NotNull()
    pef.mendelu.ecoscan.data.remote.BinApi binApi) {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object getNearestStations(double lat, double lng, @org.jetbrains.annotations.NotNull()
    java.lang.String type, int limit, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<pef.mendelu.ecoscan.data.model.Station>> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object getAllStations(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<pef.mendelu.ecoscan.data.model.Station>> $completion) {
        return null;
    }
    
    private final java.lang.String getBinType(java.lang.String commodity) {
        return null;
    }
    
    private final double calculateDistance(double lat1, double lon1, double lat2, double lon2) {
        return 0.0;
    }
}