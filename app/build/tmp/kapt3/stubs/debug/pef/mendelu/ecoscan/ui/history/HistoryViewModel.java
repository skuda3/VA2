package pef.mendelu.ecoscan.ui.history;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\f"}, d2 = {"Lpef/mendelu/ecoscan/ui/history/HistoryViewModel;", "Landroidx/lifecycle/ViewModel;", "scanHistoryDao", "Lpef/mendelu/ecoscan/data/local/ScanHistoryDao;", "<init>", "(Lpef/mendelu/ecoscan/data/local/ScanHistoryDao;)V", "historyItems", "Lkotlinx/coroutines/flow/StateFlow;", "", "Lpef/mendelu/ecoscan/data/local/ScanHistoryEntity;", "getHistoryItems", "()Lkotlinx/coroutines/flow/StateFlow;", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class HistoryViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final pef.mendelu.ecoscan.data.local.ScanHistoryDao scanHistoryDao = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<pef.mendelu.ecoscan.data.local.ScanHistoryEntity>> historyItems = null;
    
    @javax.inject.Inject()
    public HistoryViewModel(@org.jetbrains.annotations.NotNull()
    pef.mendelu.ecoscan.data.local.ScanHistoryDao scanHistoryDao) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<pef.mendelu.ecoscan.data.local.ScanHistoryEntity>> getHistoryItems() {
        return null;
    }
}