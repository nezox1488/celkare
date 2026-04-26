package com.viaversion.viaversion.api.protocol;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/protocol/ProtocolPipeline.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface ProtocolPipeline implements com.viaversion.viaversion.api.protocol.SimpleProtocol {

    // ========== МЕТОДЫ ==========

    public abstract void add(com.viaversion.viaversion.api.protocol.Protocol arg0);

    public abstract void add(java.util.Collection arg0);

    public abstract boolean contains(java.lang.Class arg0);

    public abstract com.viaversion.viaversion.api.protocol.Protocol getProtocol(java.lang.Class arg0);

    public abstract java.util.List pipes();

    public abstract boolean hasNonBaseProtocols();

    public abstract void cleanPipes();

}
