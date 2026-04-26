package com.viaversion.viaversion.api.platform;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/platform/ProtocolDetectorService.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface ProtocolDetectorService {

    // ========== МЕТОДЫ ==========

    public abstract int serverProtocolVersion(java.lang.String arg0);

    public abstract void probeAllServers();

    public abstract void setProtocolVersion(java.lang.String arg0, int arg1);

    public abstract int uncacheProtocolVersion(java.lang.String arg0);

    public abstract com.viaversion.viaversion.libs.fastutil.objects.Object2IntMap detectedProtocolVersions();

}
