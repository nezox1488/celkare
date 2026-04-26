package com.viaversion.viaversion.protocol.packet;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocol/packet/PacketWrapperImpl.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class PacketWrapperImpl implements com.viaversion.viaversion.api.protocol.packet.PacketWrapper {

    // ========== ПОЛЯ ==========
    private static final com.viaversion.viaversion.api.protocol.Protocol[] PROTOCOL_ARRAY;
    private final io.netty.buffer.ByteBuf inputBuffer;
    private final com.viaversion.viaversion.api.connection.UserConnection userConnection;
    private boolean send;
    private com.viaversion.viaversion.api.protocol.packet.PacketType packetType;
    private int field4;
    private final java.util.Deque readableObjects;
    private final java.util.List packetValues;

    // ========== МЕТОДЫ ==========

    public PacketWrapperImpl(int arg0, io.netty.buffer.ByteBuf arg1, com.viaversion.viaversion.api.connection.UserConnection arg2) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Object.<init>, java.util.ArrayDeque.<init>, java.util.ArrayList.<init>
        // Доступ к полям: com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.send, com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.readableObjects, com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.packetValues, com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.id, com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.inputBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PacketWrapperImpl(com.viaversion.viaversion.api.protocol.packet.PacketType arg0, io.netty.buffer.ByteBuf arg1, com.viaversion.viaversion.api.connection.UserConnection arg2) {
        // Байткод инструкций: 35
        // Вызовы методов: java.lang.Object.<init>, java.util.ArrayDeque.<init>, java.util.ArrayList.<init>, com.viaversion.viaversion.api.protocol.packet.PacketType.getId
        // Доступ к полям: com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.send, com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.readableObjects, com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.packetValues, com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.packetType, com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object get(com.viaversion.viaversion.api.type.Type arg0, int arg1) throws java.lang.Exception {
        // Байткод инструкций: 73
        // Строковые константы: "Could not find type ", " at ", "Type" и еще 4
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.viaversion.viaversion.util.Pair.key, com.viaversion.viaversion.util.Pair.value и другие...
        // Доступ к полям: com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.packetValues, com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.packetType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean method1(com.viaversion.viaversion.api.type.Type arg0, int arg1) {
        // Байткод инструкций: 31
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.viaversion.viaversion.util.Pair.key
        // Доступ к полям: com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.packetValues
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isReadable(com.viaversion.viaversion.api.type.Type arg0, int arg1) {
        // Байткод инструкций: 34
        // Вызовы методов: java.util.Deque.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.viaversion.viaversion.util.Pair.key, com.viaversion.viaversion.api.type.Type.getBaseClass
        // Доступ к полям: com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.readableObjects
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void set(com.viaversion.viaversion.api.type.Type arg0, int arg1, java.lang.Object arg2) throws java.lang.Exception {
        // Байткод инструкций: 73
        // Строковые константы: "Could not find type ", " at ", "Type" и еще 3
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.viaversion.viaversion.util.Pair.key, com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.attemptTransform и другие...
        // Доступ к полям: com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.packetValues, com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.packetType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object read(com.viaversion.viaversion.api.type.Type arg0) throws java.lang.Exception {
        // Байткод инструкций: 124
        // Строковые константы: "This packet does not have an i...", "Type", "Packet ID" и еще 8
        // Вызовы методов: java.util.Deque.isEmpty, com.google.common.base.Preconditions.checkNotNull, com.viaversion.viaversion.api.type.Type.read, com.viaversion.viaversion.exception.InformativeException.<init>, com.viaversion.viaversion.api.type.Type.getTypeName и другие...
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.NOTHING, com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.readableObjects, com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.inputBuffer, com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.packetType, com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.packetValues
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(com.viaversion.viaversion.api.type.Type arg0, java.lang.Object arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.attemptTransform, com.viaversion.viaversion.util.Pair.<init>, java.util.List.add
        // Доступ к полям: com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.packetValues
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.Object attemptTransform(com.viaversion.viaversion.api.type.Type arg0, java.lang.Object arg1) {
        // Байткод инструкций: 38
        // Строковые константы: "Possible type mismatch: ", " -> "
        // Вызовы методов: com.viaversion.viaversion.api.type.Type.getOutputClass, java.lang.Object.getClass, java.lang.Class.isAssignableFrom, com.viaversion.viaversion.api.type.TypeConverter.from, com.viaversion.viaversion.api.Via.getPlatform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object passthrough(com.viaversion.viaversion.api.type.Type arg0) throws java.lang.Exception {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.read, com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void passthroughAll() throws java.lang.Exception {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.List.addAll, java.util.Deque.clear, io.netty.buffer.ByteBuf.isReadable, com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.passthrough
        // Доступ к полям: com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.packetValues, com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.readableObjects, com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.inputBuffer, com.viaversion.viaversion.api.type.Type.REMAINING_BYTES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void writeToBuffer(io.netty.buffer.ByteBuf arg0) throws java.lang.Exception {
        // Байткод инструкций: 86
        // Строковые константы: "Index", "Type", "Packet ID" и еще 2
        // Вызовы методов: com.viaversion.viaversion.api.type.types.VarIntType.writePrimitive, java.util.Deque.isEmpty, java.util.List.addAll, java.util.Deque.clear, java.util.List.iterator и другие...
        // Доступ к полям: com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.id, com.viaversion.viaversion.api.type.Type.VAR_INT, com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.readableObjects, com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.packetValues, com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.packetType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clearInputBuffer() {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.buffer.ByteBuf.clear, java.util.Deque.clear
        // Доступ к полям: com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.inputBuffer, com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.readableObjects
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clearPacket() {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.clearInputBuffer, java.util.List.clear
        // Доступ к полям: com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.packetValues
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeRemaining(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.buffer.ByteBuf.writeBytes
        // Доступ к полям: com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.inputBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void send(java.lang.Class arg0, boolean arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.send0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void scheduleSend(java.lang.Class arg0, boolean arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.send0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void send0(java.lang.Class arg0, boolean arg1, boolean arg2) throws java.lang.Exception {
        // Байткод инструкций: 35
        // Вызовы методов: com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.isCancelled, com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.constructPacket, com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.user, com.viaversion.viaversion.api.connection.UserConnection.sendRawPacket, com.viaversion.viaversion.api.connection.UserConnection.scheduleSendRawPacket
        // Доступ к полям: com.viaversion.viaversion.api.protocol.packet.Direction.CLIENTBOUND
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private io.netty.buffer.ByteBuf constructPacket(java.lang.Class arg0, boolean arg1, com.viaversion.viaversion.api.protocol.packet.Direction arg2) throws java.lang.Exception {
        // Байткод инструкций: 115
        // Вызовы методов: com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.user, com.viaversion.viaversion.api.connection.UserConnection.getProtocolInfo, com.viaversion.viaversion.api.connection.ProtocolInfo.getPipeline, com.viaversion.viaversion.api.protocol.ProtocolPipeline.pipes, java.util.List.toArray и другие...
        // Доступ к полям: com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.PROTOCOL_ARRAY, com.viaversion.viaversion.api.protocol.packet.Direction.CLIENTBOUND, com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.inputBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture sendFuture(java.lang.Class arg0) throws java.lang.Exception {
        // Байткод инструкций: 24
        // Строковые константы: "Cancelled packet"
        // Вызовы методов: com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.isCancelled, com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.constructPacket, com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.user, com.viaversion.viaversion.api.connection.UserConnection.sendRawPacketFuture, com.viaversion.viaversion.api.connection.UserConnection.getChannel
        // Доступ к полям: com.viaversion.viaversion.api.protocol.packet.Direction.CLIENTBOUND
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void sendRaw() throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.sendRaw
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void scheduleSendRaw() throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.sendRaw
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void sendRaw(boolean arg0) throws java.lang.Exception {
        // Байткод инструкций: 53
        // Вызовы методов: com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.isCancelled, com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.user, com.viaversion.viaversion.api.connection.UserConnection.getChannel, io.netty.channel.Channel.alloc, io.netty.buffer.ByteBufAllocator.buffer и другие...
        // Доступ к полям: com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.inputBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.protocol.packet.PacketWrapperImpl create(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.user, com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.protocol.packet.PacketWrapperImpl create(int arg0, com.viaversion.viaversion.api.protocol.remapper.PacketHandler arg1) throws java.lang.Exception {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.create, com.viaversion.viaversion.api.protocol.remapper.PacketHandler.handle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.protocol.packet.PacketWrapperImpl apply(com.viaversion.viaversion.api.protocol.packet.Direction arg0, com.viaversion.viaversion.api.protocol.packet.State arg1, int arg2, java.util.List arg3, boolean arg4) throws java.lang.Exception {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.List.toArray, com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.apply
        // Доступ к полям: com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.PROTOCOL_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.protocol.packet.PacketWrapperImpl apply(com.viaversion.viaversion.api.protocol.packet.Direction arg0, com.viaversion.viaversion.api.protocol.packet.State arg1, int arg2, java.util.List arg3) throws java.lang.Exception {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.List.toArray, com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.apply
        // Доступ к полям: com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.PROTOCOL_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.viaversion.viaversion.protocol.packet.PacketWrapperImpl apply(com.viaversion.viaversion.api.protocol.packet.Direction arg0, com.viaversion.viaversion.api.protocol.packet.State arg1, int arg2, com.viaversion.viaversion.api.protocol.Protocol[] arg3, boolean arg4) throws java.lang.Exception {
        // Байткод инструкций: 42
        // Вызовы методов: com.viaversion.viaversion.api.protocol.Protocol.transform, com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.resetReader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void cancel() {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.send
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isCancelled() {
        // Байткод инструкций: 9
        // Доступ к полям: com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.send
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.viaversion.viaversion.api.connection.UserConnection user() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.userConnection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void resetReader() {
        // Байткод инструкций: 23
        // Вызовы методов: java.util.List.size, java.util.List.get, java.util.Deque.addFirst, java.util.List.clear
        // Доступ к полям: com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.packetValues, com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.readableObjects
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sendToServerRaw() throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.sendToServerRaw
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void scheduleSendToServerRaw() throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.sendToServerRaw
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void sendToServerRaw(boolean arg0) throws java.lang.Exception {
        // Байткод инструкций: 53
        // Вызовы методов: com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.isCancelled, com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.user, com.viaversion.viaversion.api.connection.UserConnection.getChannel, io.netty.channel.Channel.alloc, io.netty.buffer.ByteBufAllocator.buffer и другие...
        // Доступ к полям: com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.inputBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sendToServer(java.lang.Class arg0, boolean arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.sendToServer0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void scheduleSendToServer(java.lang.Class arg0, boolean arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.sendToServer0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void sendToServer0(java.lang.Class arg0, boolean arg1, boolean arg2) throws java.lang.Exception {
        // Байткод инструкций: 35
        // Вызовы методов: com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.isCancelled, com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.constructPacket, com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.user, com.viaversion.viaversion.api.connection.UserConnection.sendRawPacketToServer, com.viaversion.viaversion.api.connection.UserConnection.scheduleSendRawPacketToServer
        // Доступ к полям: com.viaversion.viaversion.api.protocol.packet.Direction.SERVERBOUND
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.protocol.packet.PacketType getPacketType() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.packetType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setPacketType(com.viaversion.viaversion.api.protocol.packet.PacketType arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketType.getId
        // Доступ к полям: com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.packetType, com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getId() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setId(int arg0) {
        // Байткод инструкций: 7
        // Доступ к полям: com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.packetType, com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf getInputBuffer() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.inputBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 27
        // Строковые константы: "PacketWrapper{packetType=", ", id=", ", packetValues=" и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.packetType, com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.id, com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.packetValues, com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.readableObjects
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.protocol.packet.PacketWrapper apply(com.viaversion.viaversion.api.protocol.packet.Direction arg0, com.viaversion.viaversion.api.protocol.packet.State arg1, int arg2, java.util.List arg3) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.apply
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.protocol.packet.PacketWrapper apply(com.viaversion.viaversion.api.protocol.packet.Direction arg0, com.viaversion.viaversion.api.protocol.packet.State arg1, int arg2, java.util.List arg3, boolean arg4) throws java.lang.Exception {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.apply
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.protocol.packet.PacketWrapper create(int arg0, com.viaversion.viaversion.api.protocol.remapper.PacketHandler arg1) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.protocol.packet.PacketWrapper create(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.protocol.packet.PacketWrapperImpl.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
