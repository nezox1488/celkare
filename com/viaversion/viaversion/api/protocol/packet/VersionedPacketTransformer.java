package com.viaversion.viaversion.api.protocol.packet;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/protocol/packet/VersionedPacketTransformer.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface VersionedPacketTransformer {

    // ========== МЕТОДЫ ==========

    public abstract boolean send(com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg0) throws java.lang.Exception;

    public abstract boolean send(com.viaversion.viaversion.api.connection.UserConnection arg0, com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg1, java.util.function.Consumer arg2) throws java.lang.Exception;

    public abstract boolean send(com.viaversion.viaversion.api.connection.UserConnection arg0, com.viaversion.viaversion.api.protocol.packet.ServerboundPacketType arg1, java.util.function.Consumer arg2) throws java.lang.Exception;

    public abstract boolean scheduleSend(com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg0) throws java.lang.Exception;

    public abstract boolean scheduleSend(com.viaversion.viaversion.api.connection.UserConnection arg0, com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg1, java.util.function.Consumer arg2) throws java.lang.Exception;

    public abstract boolean scheduleSend(com.viaversion.viaversion.api.connection.UserConnection arg0, com.viaversion.viaversion.api.protocol.packet.ServerboundPacketType arg1, java.util.function.Consumer arg2) throws java.lang.Exception;

    public abstract com.viaversion.viaversion.api.protocol.packet.PacketWrapper transform(com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg0) throws java.lang.Exception;

    public abstract com.viaversion.viaversion.api.protocol.packet.PacketWrapper transform(com.viaversion.viaversion.api.connection.UserConnection arg0, com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg1, java.util.function.Consumer arg2) throws java.lang.Exception;

    public abstract com.viaversion.viaversion.api.protocol.packet.PacketWrapper transform(com.viaversion.viaversion.api.connection.UserConnection arg0, com.viaversion.viaversion.api.protocol.packet.ServerboundPacketType arg1, java.util.function.Consumer arg2) throws java.lang.Exception;

}
