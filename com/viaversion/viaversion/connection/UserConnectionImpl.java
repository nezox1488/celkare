package com.viaversion.viaversion.connection;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/connection/UserConnectionImpl.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class UserConnectionImpl implements com.viaversion.viaversion.api.connection.UserConnection {

    // ========== ПОЛЯ ==========
    private static final java.util.concurrent.atomic.AtomicLong IDS;
    private final long field4;
    private final java.util.Map storedObjects;
    private final java.util.Map entityTrackers;
    private final com.viaversion.viaversion.api.protocol.packet.PacketTracker packetTracker;
    private final java.util.Set passthroughTokens;
    private final com.viaversion.viaversion.api.connection.ProtocolInfo protocolInfo;
    private final io.netty.channel.Channel channel;
    private final boolean clientSide;
    private boolean active;
    private boolean pendingDisconnect;
    private boolean packetLimiterEnabled;

    // ========== МЕТОДЫ ==========

    public UserConnectionImpl(io.netty.channel.Channel arg0, boolean arg1) {
        // Байткод инструкций: 50
        // Числовые константы: 10
        // Вызовы методов: java.lang.Object.<init>, java.util.concurrent.atomic.AtomicLong.incrementAndGet, java.util.concurrent.ConcurrentHashMap.<init>, java.util.HashMap.<init>, com.viaversion.viaversion.api.protocol.packet.PacketTracker.<init>
        // Доступ к полям: com.viaversion.viaversion.connection.UserConnectionImpl.IDS, com.viaversion.viaversion.connection.UserConnectionImpl.id, com.viaversion.viaversion.connection.UserConnectionImpl.storedObjects, com.viaversion.viaversion.connection.UserConnectionImpl.entityTrackers, com.viaversion.viaversion.connection.UserConnectionImpl.packetTracker
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public UserConnectionImpl(io.netty.channel.Channel arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.connection.UserConnectionImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.connection.StorableObject get(java.lang.Class arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: com.viaversion.viaversion.connection.UserConnectionImpl.storedObjects
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean has(java.lang.Class arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Map.containsKey
        // Доступ к полям: com.viaversion.viaversion.connection.UserConnectionImpl.storedObjects
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.viaversion.viaversion.api.connection.StorableObject remove(java.lang.Class arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Map.remove
        // Доступ к полям: com.viaversion.viaversion.connection.UserConnectionImpl.storedObjects
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void put(com.viaversion.viaversion.api.connection.StorableObject arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.getClass, java.util.Map.put
        // Доступ к полям: com.viaversion.viaversion.connection.UserConnectionImpl.storedObjects
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Collection getEntityTrackers() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Map.values
        // Доступ к полям: com.viaversion.viaversion.connection.UserConnectionImpl.entityTrackers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.data.entity.EntityTracker getEntityTracker(java.lang.Class arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: com.viaversion.viaversion.connection.UserConnectionImpl.entityTrackers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void addEntityTracker(java.lang.Class arg0, com.viaversion.viaversion.api.data.entity.EntityTracker arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.Map.containsKey, java.util.Map.put
        // Доступ к полям: com.viaversion.viaversion.connection.UserConnectionImpl.entityTrackers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clearStoredObjects(boolean arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: java.util.Map.values, java.util.Collection.removeIf, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: com.viaversion.viaversion.connection.UserConnectionImpl.storedObjects, com.viaversion.viaversion.connection.UserConnectionImpl.entityTrackers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sendRawPacket(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.connection.UserConnectionImpl.sendRawPacket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void scheduleSendRawPacket(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.connection.UserConnectionImpl.sendRawPacket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void sendRawPacket(io.netty.buffer.ByteBuf arg0, boolean arg1) {
        // Байткод инструкций: 37
        // Вызовы методов: java.lang.Runnable.run, io.netty.channel.Channel.eventLoop, io.netty.channel.EventLoop.submit, io.netty.buffer.ByteBuf.release, java.lang.Throwable.printStackTrace
        // Доступ к полям: com.viaversion.viaversion.connection.UserConnectionImpl.clientSide, com.viaversion.viaversion.connection.UserConnectionImpl.channel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.ChannelFuture sendRawPacketFuture(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: com.viaversion.viaversion.connection.UserConnectionImpl.getChannel, io.netty.channel.Channel.pipeline, com.viaversion.viaversion.api.Via.getManager, com.viaversion.viaversion.api.ViaManager.getInjector, com.viaversion.viaversion.api.platform.ViaInjector.getDecoderName
        // Доступ к полям: com.viaversion.viaversion.connection.UserConnectionImpl.clientSide, com.viaversion.viaversion.connection.UserConnectionImpl.channel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.protocol.packet.PacketTracker getPacketTracker() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.connection.UserConnectionImpl.packetTracker
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void disconnect(java.lang.String arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.channel.Channel.isOpen, com.viaversion.viaversion.api.Via.getPlatform, com.viaversion.viaversion.api.platform.ViaPlatform.runSync
        // Доступ к полям: com.viaversion.viaversion.connection.UserConnectionImpl.channel, com.viaversion.viaversion.connection.UserConnectionImpl.pendingDisconnect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sendRawPacketToServer(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.connection.UserConnectionImpl.sendRawPacketToServerClientSide, com.viaversion.viaversion.connection.UserConnectionImpl.sendRawPacketToServerServerSide
        // Доступ к полям: com.viaversion.viaversion.connection.UserConnectionImpl.clientSide
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void scheduleSendRawPacketToServer(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.connection.UserConnectionImpl.sendRawPacketToServerClientSide, com.viaversion.viaversion.connection.UserConnectionImpl.sendRawPacketToServerServerSide
        // Доступ к полям: com.viaversion.viaversion.connection.UserConnectionImpl.clientSide
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void sendRawPacketToServerServerSide(io.netty.buffer.ByteBuf arg0, boolean arg1) {
        // Байткод инструкций: 81
        // Вызовы методов: io.netty.buffer.ByteBuf.alloc, io.netty.buffer.ByteBufAllocator.buffer, com.viaversion.viaversion.api.Via.getManager, com.viaversion.viaversion.api.ViaManager.getInjector, com.viaversion.viaversion.api.platform.ViaInjector.getDecoderName и другие...
        // Доступ к полям: com.viaversion.viaversion.connection.UserConnectionImpl.channel, com.viaversion.viaversion.api.type.Type.VAR_INT, com.viaversion.viaversion.api.type.Type.UUID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void sendRawPacketToServerClientSide(io.netty.buffer.ByteBuf arg0, boolean arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.Runnable.run, com.viaversion.viaversion.connection.UserConnectionImpl.getChannel, io.netty.channel.Channel.eventLoop, io.netty.channel.EventLoop.submit, java.lang.Throwable.printStackTrace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean checkServerboundPacket() {
        // Байткод инструкций: 24
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketTracker.incrementReceived, com.viaversion.viaversion.api.protocol.packet.PacketTracker.exceedsMaxPPS
        // Доступ к полям: com.viaversion.viaversion.connection.UserConnectionImpl.pendingDisconnect, com.viaversion.viaversion.connection.UserConnectionImpl.packetLimiterEnabled, com.viaversion.viaversion.connection.UserConnectionImpl.packetTracker
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean checkClientboundPacket() {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketTracker.incrementSent
        // Доступ к полям: com.viaversion.viaversion.connection.UserConnectionImpl.packetTracker
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean shouldTransformPacket() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.connection.UserConnectionImpl.active
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void transformClientbound(io.netty.buffer.ByteBuf arg0, java.util.function.Function arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.connection.UserConnectionImpl.transform
        // Доступ к полям: com.viaversion.viaversion.api.protocol.packet.Direction.CLIENTBOUND
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void transformServerbound(io.netty.buffer.ByteBuf arg0, java.util.function.Function arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.connection.UserConnectionImpl.transform
        // Доступ к полям: com.viaversion.viaversion.api.protocol.packet.Direction.SERVERBOUND
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void transform(io.netty.buffer.ByteBuf arg0, com.viaversion.viaversion.api.protocol.packet.Direction arg1, java.util.function.Function arg2) throws java.lang.Exception {
        // Байткод инструкций: 82
        // Строковые константы: "Invalid token"
        // Вызовы методов: io.netty.buffer.ByteBuf.isReadable, com.viaversion.viaversion.api.type.types.VarIntType.readPrimitive, com.viaversion.viaversion.api.type.Type.read, java.util.Set.remove, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.VAR_INT, com.viaversion.viaversion.connection.UserConnectionImpl.passthroughTokens, com.viaversion.viaversion.api.type.Type.UUID, com.viaversion.viaversion.connection.UserConnectionImpl.protocolInfo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getId() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.connection.UserConnectionImpl.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public io.netty.channel.Channel getChannel() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.connection.UserConnectionImpl.channel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.connection.ProtocolInfo getProtocolInfo() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.connection.UserConnectionImpl.protocolInfo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map getStoredObjects() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.connection.UserConnectionImpl.storedObjects
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isActive() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.connection.UserConnectionImpl.active
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setActive(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.connection.UserConnectionImpl.active
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isPendingDisconnect() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.connection.UserConnectionImpl.pendingDisconnect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setPendingDisconnect(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.connection.UserConnectionImpl.pendingDisconnect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isClientSide() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.connection.UserConnectionImpl.clientSide
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean shouldApplyBlockProtocol() {
        // Байткод инструкций: 9
        // Доступ к полям: com.viaversion.viaversion.connection.UserConnectionImpl.clientSide
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isPacketLimiterEnabled() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.connection.UserConnectionImpl.packetLimiterEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setPacketLimiterEnabled(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.connection.UserConnectionImpl.packetLimiterEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.UUID generatePassthroughToken() {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.UUID.randomUUID, java.util.Set.add
        // Доступ к полям: com.viaversion.viaversion.connection.UserConnectionImpl.passthroughTokens
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: java.lang.Object.getClass
        // Доступ к полям: com.viaversion.viaversion.connection.UserConnectionImpl.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Long.hashCode
        // Доступ к полям: com.viaversion.viaversion.connection.UserConnectionImpl.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void lambda$sendRawPacketToServerClientSide$4(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.viaversion.viaversion.connection.UserConnectionImpl.getChannel, io.netty.channel.Channel.pipeline, com.viaversion.viaversion.api.Via.getManager, com.viaversion.viaversion.api.ViaManager.getInjector, com.viaversion.viaversion.api.platform.ViaInjector.getEncoderName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$sendRawPacketToServerServerSide$3(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.fireChannelRead, io.netty.channel.Channel.pipeline, io.netty.channel.ChannelPipeline.fireChannelRead
        // Доступ к полям: com.viaversion.viaversion.connection.UserConnectionImpl.channel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$disconnect$2(java.lang.String arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.viaversion.viaversion.api.Via.getPlatform, com.viaversion.viaversion.util.ChatColorUtil.translateAlternateColorCodes, com.viaversion.viaversion.api.platform.ViaPlatform.disconnect, io.netty.channel.Channel.close
        // Доступ к полям: com.viaversion.viaversion.connection.UserConnectionImpl.channel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$sendRawPacket$1(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.channel.Channel.pipeline, com.viaversion.viaversion.api.Via.getManager, com.viaversion.viaversion.api.ViaManager.getInjector, com.viaversion.viaversion.api.platform.ViaInjector.getEncoderName, io.netty.channel.ChannelPipeline.context
        // Доступ к полям: com.viaversion.viaversion.connection.UserConnectionImpl.channel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$sendRawPacket$0(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.viaversion.viaversion.connection.UserConnectionImpl.getChannel, io.netty.channel.Channel.pipeline, com.viaversion.viaversion.api.Via.getManager, com.viaversion.viaversion.api.ViaManager.getInjector, com.viaversion.viaversion.api.platform.ViaInjector.getDecoderName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
