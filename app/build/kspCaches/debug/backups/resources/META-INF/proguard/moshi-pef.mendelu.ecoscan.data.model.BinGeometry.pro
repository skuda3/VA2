-keepnames class pef.mendelu.ecoscan.data.model.BinGeometry
-if class pef.mendelu.ecoscan.data.model.BinGeometry
-keep class pef.mendelu.ecoscan.data.model.BinGeometryJsonAdapter {
    public <init>(com.squareup.moshi.Moshi);
}
