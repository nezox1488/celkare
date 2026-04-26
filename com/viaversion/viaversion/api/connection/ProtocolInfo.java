package com.viaversion.viaversion.api.connection;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/connection/ProtocolInfo.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface ProtocolInfo {

    // ========== МЕТОДЫ ==========

    public abstract com.viaversion.viaversion.api.protocol.packet.State getState();

    public abstract void setState(com.viaversion.viaversion.api.protocol.packet.State arg0);

    public abstract int getProtocolVersion();

    public abstract void setProtocolVersion(int arg0);

    public abstract int getServerProtocolVersion();

    public abstract void setServerProtocolVersion(int arg0);

    public abstract java.lang.String getUsername();

    public abstract void setUsername(java.lang.String arg0);

    public abstract java.util.UUID getUuid();

    public abstract void setUuid(java.util.UUID arg0);

    public abstract com.viaversion.viaversion.api.protocol.ProtocolPipeline getPipeline();

    public abstract void setPipeline(com.viaversion.viaversion.api.protocol.ProtocolPipeline arg0);

    public abstract com.viaversion.viaversion.api.connection.UserConnection getUser();

}
