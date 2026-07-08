package pef.mendelu.ecoscan.ui.main;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B+\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0001\u0010\b\u001a\u00020\t\u00a2\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0007J\u0014\u0010&\u001a\u00020\'2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\'0)J\u0014\u0010*\u001a\u00020+*\u00020+2\u0006\u0010,\u001a\u00020-H\u0002J\u0016\u0010.\u001a\u00020#2\u0006\u0010/\u001a\u00020\u0013H\u0082@\u00a2\u0006\u0002\u00100J\u0006\u00101\u001a\u00020#J\u0018\u00102\u001a\u00020\u00132\u0006\u00103\u001a\u00020\'2\b\u00104\u001a\u0004\u0018\u000105R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0011R\u0016\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u001b\u0010\u0017\u001a\u00020\u00188BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010\u001d\u001a\u00020\u001e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b\u001f\u0010 \u00a8\u00066"}, d2 = {"Lpef/mendelu/ecoscan/ui/main/ScanViewModel;", "Landroidx/lifecycle/ViewModel;", "binRepository", "Lpef/mendelu/ecoscan/data/repository/BinRepository;", "scanHistoryDao", "Lpef/mendelu/ecoscan/data/local/ScanHistoryDao;", "settingsDataStore", "Lpef/mendelu/ecoscan/data/local/SettingsDataStore;", "context", "Landroid/content/Context;", "<init>", "(Lpef/mendelu/ecoscan/data/repository/BinRepository;Lpef/mendelu/ecoscan/data/local/ScanHistoryDao;Lpef/mendelu/ecoscan/data/local/SettingsDataStore;Landroid/content/Context;)V", "_isAnalyzing", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "isAnalyzing", "Lkotlinx/coroutines/flow/StateFlow;", "()Lkotlinx/coroutines/flow/StateFlow;", "_scanResult", "Lpef/mendelu/ecoscan/ui/main/ScanResult;", "scanResult", "getScanResult", "isDarkMode", "labeler", "Lcom/google/mlkit/vision/label/ImageLabeler;", "getLabeler", "()Lcom/google/mlkit/vision/label/ImageLabeler;", "labeler$delegate", "Lkotlin/Lazy;", "fusedLocationClient", "Lcom/google/android/gms/location/FusedLocationProviderClient;", "getFusedLocationClient", "()Lcom/google/android/gms/location/FusedLocationProviderClient;", "fusedLocationClient$delegate", "onImageCaptured", "", "imageProxy", "Landroidx/camera/core/ImageProxy;", "findBestRecyclingLabel", "", "labels", "", "rotate", "Landroid/graphics/Bitmap;", "degrees", "", "saveToHistory", "result", "(Lpef/mendelu/ecoscan/ui/main/ScanResult;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dismissResult", "mapLabelToInitialResult", "label", "userLocation", "Lcom/google/android/gms/maps/model/LatLng;", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class ScanViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final pef.mendelu.ecoscan.data.repository.BinRepository binRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final pef.mendelu.ecoscan.data.local.ScanHistoryDao scanHistoryDao = null;
    @org.jetbrains.annotations.NotNull()
    private final pef.mendelu.ecoscan.data.local.SettingsDataStore settingsDataStore = null;
    @org.jetbrains.annotations.NotNull()
    private final android.content.Context context = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Boolean> _isAnalyzing = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> isAnalyzing = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<pef.mendelu.ecoscan.ui.main.ScanResult> _scanResult = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<pef.mendelu.ecoscan.ui.main.ScanResult> scanResult = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> isDarkMode = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy labeler$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy fusedLocationClient$delegate = null;
    
    @javax.inject.Inject()
    public ScanViewModel(@org.jetbrains.annotations.NotNull()
    pef.mendelu.ecoscan.data.repository.BinRepository binRepository, @org.jetbrains.annotations.NotNull()
    pef.mendelu.ecoscan.data.local.ScanHistoryDao scanHistoryDao, @org.jetbrains.annotations.NotNull()
    pef.mendelu.ecoscan.data.local.SettingsDataStore settingsDataStore, @dagger.hilt.android.qualifiers.ApplicationContext()
    @org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> isAnalyzing() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<pef.mendelu.ecoscan.ui.main.ScanResult> getScanResult() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> isDarkMode() {
        return null;
    }
    
    private final com.google.mlkit.vision.label.ImageLabeler getLabeler() {
        return null;
    }
    
    private final com.google.android.gms.location.FusedLocationProviderClient getFusedLocationClient() {
        return null;
    }
    
    @android.annotation.SuppressLint(value = {"MissingPermission"})
    public final void onImageCaptured(@org.jetbrains.annotations.NotNull()
    androidx.camera.core.ImageProxy imageProxy) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String findBestRecyclingLabel(@org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> labels) {
        return null;
    }
    
    private final android.graphics.Bitmap rotate(android.graphics.Bitmap $this$rotate, float degrees) {
        return null;
    }
    
    private final java.lang.Object saveToHistory(pef.mendelu.ecoscan.ui.main.ScanResult result, kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    public final void dismissResult() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final pef.mendelu.ecoscan.ui.main.ScanResult mapLabelToInitialResult(@org.jetbrains.annotations.NotNull()
    java.lang.String label, @org.jetbrains.annotations.Nullable()
    com.google.android.gms.maps.model.LatLng userLocation) {
        return null;
    }
}