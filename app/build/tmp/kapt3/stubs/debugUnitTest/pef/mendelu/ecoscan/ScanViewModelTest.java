package pef.mendelu.ecoscan;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\f\u001a\u00020\rH\u0007J\b\u0010\u000e\u001a\u00020\rH\u0007J\b\u0010\u000f\u001a\u00020\rH\u0007J\b\u0010\u0010\u001a\u00020\rH\u0007J\b\u0010\u0011\u001a\u00020\rH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2 = {"Lpef/mendelu/ecoscan/ScanViewModelTest;", "", "<init>", "()V", "binRepository", "Lpef/mendelu/ecoscan/data/repository/BinRepository;", "scanHistoryDao", "Lpef/mendelu/ecoscan/data/local/ScanHistoryDao;", "settingsDataStore", "Lpef/mendelu/ecoscan/data/local/SettingsDataStore;", "viewModel", "Lpef/mendelu/ecoscan/ui/main/ScanViewModel;", "setup", "", "findBestRecyclingLabel should prioritize Bottle over Room", "findBestRecyclingLabel should prioritize Glass over Tableware", "mapLabelToInitialResult should map Bottle to Plastic bin", "mapLabelToInitialResult should map Newspaper to Paper bin", "app_debugUnitTest"})
public final class ScanViewModelTest {
    private pef.mendelu.ecoscan.data.repository.BinRepository binRepository;
    private pef.mendelu.ecoscan.data.local.ScanHistoryDao scanHistoryDao;
    private pef.mendelu.ecoscan.data.local.SettingsDataStore settingsDataStore;
    private pef.mendelu.ecoscan.ui.main.ScanViewModel viewModel;
    
    public ScanViewModelTest() {
        super();
    }
    
    @org.junit.Before()
    public final void setup() {
    }
}