-keepnames class pef.mendelu.ecoscan.data.model.BinFeature
-if class pef.mendelu.ecoscan.data.model.BinFeature
-keep class pef.mendelu.ecoscan.data.model.BinFeatureJsonAdapter {
    public <init>(com.squareup.moshi.Moshi);
}
