package pef.mendelu.ecoscan.data.repository;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J6\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u00a6@\u00a2\u0006\u0002\u0010\fJ\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00a6@\u00a2\u0006\u0002\u0010\u000e\u00a8\u0006\u000f\u00c0\u0006\u0003"}, d2 = {"Lpef/mendelu/ecoscan/data/repository/BinRepository;", "", "getNearestStations", "", "Lpef/mendelu/ecoscan/data/model/Station;", "lat", "", "lng", "type", "", "limit", "", "(DDLjava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllStations", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public abstract interface BinRepository {
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getNearestStations(double lat, double lng, @org.jetbrains.annotations.NotNull()
    java.lang.String type, int limit, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<pef.mendelu.ecoscan.data.model.Station>> $completion);
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getAllStations(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<pef.mendelu.ecoscan.data.model.Station>> $completion);
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 3, xi = 48)
    public static final class DefaultImpls {
    }
}