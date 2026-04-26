package com.viaversion.viaversion.api.connection;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/connection/UserConnection.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface UserConnection {

    // ========== МЕТОДЫ ==========

    public abstract com.viaversion.viaversion.api.connection.StorableObject get(java.lang.Class arg0);

    public abstract boolean has(java.lang.Class arg0);

    public abstract com.viaversion.viaversion.api.connection.StorableObject remove(java.lang.Class arg0);

    public abstract void put(com.viaversion.viaversion.api.connection.StorableObject arg0);

    public abstract java.util.Collection getEntityTrackers();

    public abstract com.viaversion.viaversion.api.data.entity.EntityTracker getEntityTracker(java.lang.Class arg0);

    public abstract void addEntityTracker(java.lang.Class arg0, com.viaversion.viaversion.api.data.entity.EntityTracker arg1);

    public void clearStoredObjects() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.api.connection.UserConnection.clearStoredObjects
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract void clearStoredObjects(boolean arg0);

    public abstract void sendRawPacket(io.netty.buffer.ByteBuf arg0);

    public abstract void scheduleSendRawPacket(io.netty.buffer.ByteBuf arg0);

    public abstract io.netty.channel.ChannelFuture sendRawPacketFuture(io.netty.buffer.ByteBuf arg0);

    public abstract com.viaversion.viaversion.api.protocol.packet.PacketTracker getPacketTracker();

    public abstract void disconnect(java.lang.String arg0);

    public abstract void sendRawPacketToServer(io.netty.buffer.ByteBuf arg0);

    public abstract void scheduleSendRawPacketToServer(io.netty.buffer.ByteBuf arg0);

    public abstract boolean checkServerboundPacket();

    public abstract boolean checkClientboundPacket();

    public boolean checkIncomingPacket() {
        // Байткод инструкций: 11
        // Вызовы методов: com.viaversion.viaversion.api.connection.UserConnection.isClientSide, com.viaversion.viaversion.api.connection.UserConnection.checkClientboundPacket, com.viaversion.viaversion.api.connection.UserConnection.checkServerboundPacket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean checkOutgoingPacket() {
        // Байткод инструкций: 11
        // Вызовы методов: com.viaversion.viaversion.api.connection.UserConnection.isClientSide, com.viaversion.viaversion.api.connection.UserConnection.checkServerboundPacket, com.viaversion.viaversion.api.connection.UserConnection.checkClientboundPacket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract boolean shouldTransformPacket();

    public abstract void transformClientbound(io.netty.buffer.ByteBuf arg0, java.util.function.Function arg1) throws java.lang.Exception;

    public abstract void transformServerbound(io.netty.buffer.ByteBuf arg0, java.util.function.Function arg1) throws java.lang.Exception;

    public void transformOutgoing(io.netty.buffer.ByteBuf arg0, java.util.function.Function arg1) throws java.lang.Exception {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.api.connection.UserConnection.isClientSide, com.viaversion.viaversion.api.connection.UserConnection.transformServerbound, com.viaversion.viaversion.api.connection.UserConnection.transformClientbound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void transformIncoming(io.netty.buffer.ByteBuf arg0, java.util.function.Function arg1) throws java.lang.Exception {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.api.connection.UserConnection.isClientSide, com.viaversion.viaversion.api.connection.UserConnection.transformClientbound, com.viaversion.viaversion.api.connection.UserConnection.transformServerbound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract long getId();

    public abstract io.netty.channel.Channel getChannel();

    public abstract com.viaversion.viaversion.api.connection.ProtocolInfo getProtocolInfo();

    public abstract java.util.Map getStoredObjects();

    public abstract boolean isActive();

    public abstract void setActive(boolean arg0);

    public abstract boolean isPendingDisconnect();

    public abstract void setPendingDisconnect(boolean arg0);

    public abstract boolean isClientSide();

    public abstract boolean shouldApplyBlockProtocol();

    public abstract boolean isPacketLimiterEnabled();

    public abstract void setPacketLimiterEnabled(boolean arg0);

    public abstract java.util.UUID generatePassthroughToken();

}
