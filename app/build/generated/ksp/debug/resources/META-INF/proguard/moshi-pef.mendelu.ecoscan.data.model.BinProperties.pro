-keepnames class pef.mendelu.ecoscan.data.model.BinProperties
-if class pef.mendelu.ecoscan.data.model.BinProperties
-keep class pef.mendelu.ecoscan.data.model.BinPropertiesJsonAdapter {
    public <init>(com.squareup.moshi.Moshi);
}
