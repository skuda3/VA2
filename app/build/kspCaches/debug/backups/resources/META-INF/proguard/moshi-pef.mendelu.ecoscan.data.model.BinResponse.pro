-keepnames class pef.mendelu.ecoscan.data.model.BinResponse
-if class pef.mendelu.ecoscan.data.model.BinResponse
-keep class pef.mendelu.ecoscan.data.model.BinResponseJsonAdapter {
    public <init>(com.squareup.moshi.Moshi);
}
