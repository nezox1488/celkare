package com.viaversion.viaversion.api.protocol.version;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/protocol/version/VersionProvider.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface VersionProvider implements com.viaversion.viaversion.api.platform.providers.Provider {

    // ========== МЕТОДЫ ==========

    public abstract int getClosestServerProtocol(com.viaversion.viaversion.api.connection.UserConnection arg0) throws java.lang.Exception;

}
