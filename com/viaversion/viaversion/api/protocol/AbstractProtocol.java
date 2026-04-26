package com.viaversion.viaversion.api.protocol;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/protocol/AbstractProtocol.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class AbstractProtocol implements com.viaversion.viaversion.api.protocol.Protocol {

    // ========== ПОЛЯ ==========
    private final java.util.Map serverbound;
    private final java.util.Map clientbound;
    private final java.util.Map storedObjects;
    protected final java.lang.Class oldClientboundPacketEnum;
    protected final java.lang.Class newClientboundPacketEnum;
    protected final java.lang.Class oldServerboundPacketEnum;
    protected final java.lang.Class newServerboundPacketEnum;
    private boolean initialized;

    // ========== МЕТОДЫ ==========

    protected AbstractProtocol() {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.api.protocol.AbstractProtocol.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected AbstractProtocol(java.lang.Class arg0, java.lang.Class arg1, java.lang.Class arg2, java.lang.Class arg3) {
        // Байткод инструкций: 30
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>
        // Доступ к полям: com.viaversion.viaversion.api.protocol.AbstractProtocol.serverbound, com.viaversion.viaversion.api.protocol.AbstractProtocol.clientbound, com.viaversion.viaversion.api.protocol.AbstractProtocol.storedObjects, com.viaversion.viaversion.api.protocol.AbstractProtocol.oldClientboundPacketEnum, com.viaversion.viaversion.api.protocol.AbstractProtocol.newClientboundPacketEnum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void initialize() {
        // Байткод инструкций: 43
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument, com.viaversion.viaversion.api.protocol.AbstractProtocol.registerPackets, com.viaversion.viaversion.api.protocol.AbstractProtocol.registerClientboundChannelIdChanges, com.viaversion.viaversion.api.protocol.AbstractProtocol.registerServerboundChannelIdChanges
        // Доступ к полям: com.viaversion.viaversion.api.protocol.AbstractProtocol.initialized, com.viaversion.viaversion.api.protocol.AbstractProtocol.oldClientboundPacketEnum, com.viaversion.viaversion.api.protocol.AbstractProtocol.newClientboundPacketEnum, com.viaversion.viaversion.api.protocol.AbstractProtocol.oldServerboundPacketEnum, com.viaversion.viaversion.api.protocol.AbstractProtocol.newServerboundPacketEnum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void registerClientboundChannelIdChanges() {
        // Байткод инструкций: 96
        // Строковые константы: "Packet ", " in ", " has no mapping - it needs to ..."
        // Вызовы методов: java.lang.Class.getEnumConstants, java.util.HashMap.<init>, com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType.getName, java.util.Map.put, java.util.Map.get и другие...
        // Доступ к полям: com.viaversion.viaversion.api.protocol.AbstractProtocol.newClientboundPacketEnum, com.viaversion.viaversion.api.protocol.AbstractProtocol.oldClientboundPacketEnum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void registerServerboundChannelIdChanges() {
        // Байткод инструкций: 96
        // Строковые константы: "Packet ", " in ", " has no mapping - it needs to ..."
        // Вызовы методов: java.lang.Class.getEnumConstants, java.util.HashMap.<init>, com.viaversion.viaversion.api.protocol.packet.ServerboundPacketType.getName, java.util.Map.put, java.util.Map.get и другие...
        // Доступ к полям: com.viaversion.viaversion.api.protocol.AbstractProtocol.oldServerboundPacketEnum, com.viaversion.viaversion.api.protocol.AbstractProtocol.newServerboundPacketEnum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void registerPackets() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void loadMappingData() {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.api.protocol.AbstractProtocol.getMappingData, com.viaversion.viaversion.api.data.MappingData.load, com.viaversion.viaversion.api.protocol.AbstractProtocol.onMappingDataLoaded
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void onMappingDataLoaded() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void addEntityTracker(com.viaversion.viaversion.api.connection.UserConnection arg0, com.viaversion.viaversion.api.data.entity.EntityTracker arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.getClass, com.viaversion.viaversion.api.connection.UserConnection.addEntityTracker
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerServerbound(com.viaversion.viaversion.api.protocol.packet.State arg0, int arg1, int arg2, com.viaversion.viaversion.api.protocol.remapper.PacketRemapper arg3, boolean arg4) {
        // Байткод инструкций: 44
        // Строковые константы: " already registered! If this o..."
        // Вызовы методов: com.viaversion.viaversion.api.protocol.AbstractProtocol$ProtocolPacket.<init>, com.viaversion.viaversion.api.protocol.AbstractProtocol$Packet.<init>, java.util.Map.containsKey, com.viaversion.viaversion.api.Via.getPlatform, com.viaversion.viaversion.api.platform.ViaPlatform.getLogger
        // Доступ к полям: com.viaversion.viaversion.api.protocol.AbstractProtocol.serverbound, java.util.logging.Level.WARNING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void cancelServerbound(com.viaversion.viaversion.api.protocol.packet.State arg0, int arg1, int arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viaversion.api.protocol.AbstractProtocol$1.<init>, com.viaversion.viaversion.api.protocol.AbstractProtocol.registerServerbound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void cancelServerbound(com.viaversion.viaversion.api.protocol.packet.State arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.api.protocol.AbstractProtocol.cancelServerbound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void cancelClientbound(com.viaversion.viaversion.api.protocol.packet.State arg0, int arg1, int arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viaversion.api.protocol.AbstractProtocol$2.<init>, com.viaversion.viaversion.api.protocol.AbstractProtocol.registerClientbound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void cancelClientbound(com.viaversion.viaversion.api.protocol.packet.State arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.api.protocol.AbstractProtocol.cancelClientbound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerClientbound(com.viaversion.viaversion.api.protocol.packet.State arg0, int arg1, int arg2, com.viaversion.viaversion.api.protocol.remapper.PacketRemapper arg3, boolean arg4) {
        // Байткод инструкций: 44
        // Строковые константы: " already registered! If overri..."
        // Вызовы методов: com.viaversion.viaversion.api.protocol.AbstractProtocol$ProtocolPacket.<init>, com.viaversion.viaversion.api.protocol.AbstractProtocol$Packet.<init>, java.util.Map.containsKey, com.viaversion.viaversion.api.Via.getPlatform, com.viaversion.viaversion.api.platform.ViaPlatform.getLogger
        // Доступ к полям: com.viaversion.viaversion.api.protocol.AbstractProtocol.clientbound, java.util.logging.Level.WARNING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerClientbound(com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg0, com.viaversion.viaversion.api.protocol.remapper.PacketRemapper arg1) {
        // Байткод инструкций: 63
        // Строковые константы: "Packet type ", " in ", " could not be automatically ma..."
        // Вызовы методов: java.lang.Object.getClass, com.viaversion.viaversion.api.protocol.AbstractProtocol.checkPacketType, java.lang.Class.getEnumConstants, java.util.Arrays.stream, java.util.stream.Stream.filter и другие...
        // Доступ к полям: com.viaversion.viaversion.api.protocol.AbstractProtocol.oldClientboundPacketEnum, com.viaversion.viaversion.api.protocol.AbstractProtocol.newClientboundPacketEnum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerClientbound(com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg0, com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg1, com.viaversion.viaversion.api.protocol.remapper.PacketRemapper arg2, boolean arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viaversion.api.protocol.AbstractProtocol.register
        // Доступ к полям: com.viaversion.viaversion.api.protocol.AbstractProtocol.clientbound, com.viaversion.viaversion.api.protocol.AbstractProtocol.oldClientboundPacketEnum, com.viaversion.viaversion.api.protocol.AbstractProtocol.newClientboundPacketEnum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void cancelClientbound(com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.api.protocol.AbstractProtocol$3.<init>, com.viaversion.viaversion.api.protocol.AbstractProtocol.registerClientbound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerServerbound(com.viaversion.viaversion.api.protocol.packet.ServerboundPacketType arg0, com.viaversion.viaversion.api.protocol.remapper.PacketRemapper arg1) {
        // Байткод инструкций: 63
        // Строковые константы: "Packet type ", " in ", " could not be automatically ma..."
        // Вызовы методов: java.lang.Object.getClass, com.viaversion.viaversion.api.protocol.AbstractProtocol.checkPacketType, java.lang.Class.getEnumConstants, java.util.Arrays.stream, java.util.stream.Stream.filter и другие...
        // Доступ к полям: com.viaversion.viaversion.api.protocol.AbstractProtocol.newServerboundPacketEnum, com.viaversion.viaversion.api.protocol.AbstractProtocol.oldServerboundPacketEnum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerServerbound(com.viaversion.viaversion.api.protocol.packet.ServerboundPacketType arg0, com.viaversion.viaversion.api.protocol.packet.ServerboundPacketType arg1, com.viaversion.viaversion.api.protocol.remapper.PacketRemapper arg2, boolean arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viaversion.api.protocol.AbstractProtocol.register
        // Доступ к полям: com.viaversion.viaversion.api.protocol.AbstractProtocol.serverbound, com.viaversion.viaversion.api.protocol.AbstractProtocol.newServerboundPacketEnum, com.viaversion.viaversion.api.protocol.AbstractProtocol.oldServerboundPacketEnum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void cancelServerbound(com.viaversion.viaversion.api.protocol.packet.ServerboundPacketType arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.api.protocol.AbstractProtocol$4.<init>, com.viaversion.viaversion.api.protocol.AbstractProtocol.registerServerbound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void register(java.util.Map arg0, com.viaversion.viaversion.api.protocol.packet.PacketType arg1, com.viaversion.viaversion.api.protocol.packet.PacketType arg2, java.lang.Class arg3, java.lang.Class arg4, com.viaversion.viaversion.api.protocol.remapper.PacketRemapper arg5, boolean arg6) {
        // Байткод инструкций: 92
        // Строковые константы: "Packet type state does not mat...", " already registered! If overri..."
        // Вызовы методов: java.lang.Object.getClass, com.viaversion.viaversion.api.protocol.AbstractProtocol.checkPacketType, com.viaversion.viaversion.api.protocol.packet.PacketType.state, com.google.common.base.Preconditions.checkArgument, com.viaversion.viaversion.api.protocol.AbstractProtocol$ProtocolPacket.<init> и другие...
        // Доступ к полям: java.util.logging.Level.WARNING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasRegisteredClientbound(com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType.state, com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType.getId, com.viaversion.viaversion.api.protocol.AbstractProtocol.hasRegisteredClientbound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasRegisteredServerbound(com.viaversion.viaversion.api.protocol.packet.ServerboundPacketType arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.ServerboundPacketType.state, com.viaversion.viaversion.api.protocol.packet.ServerboundPacketType.getId, com.viaversion.viaversion.api.protocol.AbstractProtocol.hasRegisteredServerbound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasRegisteredClientbound(com.viaversion.viaversion.api.protocol.packet.State arg0, int arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.viaversion.viaversion.api.protocol.AbstractProtocol$Packet.<init>, java.util.Map.containsKey
        // Доступ к полям: com.viaversion.viaversion.api.protocol.AbstractProtocol.clientbound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasRegisteredServerbound(com.viaversion.viaversion.api.protocol.packet.State arg0, int arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.viaversion.viaversion.api.protocol.AbstractProtocol$Packet.<init>, java.util.Map.containsKey
        // Доступ к полям: com.viaversion.viaversion.api.protocol.AbstractProtocol.serverbound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void transform(com.viaversion.viaversion.api.protocol.packet.Direction arg0, com.viaversion.viaversion.api.protocol.packet.State arg1, com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg2) throws java.lang.Exception {
        // Байткод инструкций: 87
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.getId, com.viaversion.viaversion.api.protocol.AbstractProtocol$Packet.<init>, java.util.Map.get, com.viaversion.viaversion.api.protocol.AbstractProtocol$ProtocolPacket.isMappedOverTypes, com.viaversion.viaversion.api.protocol.AbstractProtocol$ProtocolPacket.getMappedPacketType и другие...
        // Доступ к полям: com.viaversion.viaversion.api.protocol.packet.Direction.CLIENTBOUND, com.viaversion.viaversion.api.protocol.AbstractProtocol.clientbound, com.viaversion.viaversion.api.protocol.AbstractProtocol.serverbound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void throwRemapError(com.viaversion.viaversion.api.protocol.packet.Direction arg0, com.viaversion.viaversion.api.protocol.packet.State arg1, int arg2, int arg3, com.viaversion.viaversion.exception.InformativeException arg4) throws com.viaversion.viaversion.exception.InformativeException {
        // Байткод инструкций: 95
        // Строковые константы: "ERROR IN ", " IN REMAP OF ", " (" и еще 4
        // Вызовы методов: java.lang.Class.getEnumConstants, com.viaversion.viaversion.api.Via.getPlatform, com.viaversion.viaversion.api.platform.ViaPlatform.getLogger, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: com.viaversion.viaversion.api.protocol.packet.State.HANDSHAKE, com.viaversion.viaversion.api.protocol.packet.State.PLAY, com.viaversion.viaversion.api.protocol.packet.Direction.CLIENTBOUND, com.viaversion.viaversion.api.protocol.AbstractProtocol.oldClientboundPacketEnum, com.viaversion.viaversion.api.protocol.AbstractProtocol.newServerboundPacketEnum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String toNiceHex(int arg0) {
        // Байткод инструкций: 21
        // Строковые константы: "0x0", "0x"
        // Вызовы методов: java.lang.Integer.toHexString, java.lang.String.toUpperCase, java.lang.StringBuilder.<init>, java.lang.String.length, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void checkPacketType(com.viaversion.viaversion.api.protocol.packet.PacketType arg0, boolean arg1) {
        // Байткод инструкций: 24
        // Строковые константы: "Packet type ", " in ", " is taken from the wrong enum"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Object.getClass, java.lang.Class.getSimpleName, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object get(java.lang.Class arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: com.viaversion.viaversion.api.protocol.AbstractProtocol.storedObjects
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void put(java.lang.Object arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.getClass, java.util.Map.put
        // Доступ к полям: com.viaversion.viaversion.api.protocol.AbstractProtocol.storedObjects
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasMappingDataToLoad() {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.api.protocol.AbstractProtocol.getMappingData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 11
        // Строковые константы: "Protocol:"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Object.getClass, java.lang.Class.getSimpleName, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean lambda$registerServerbound$1(com.viaversion.viaversion.api.protocol.packet.ServerboundPacketType arg0, com.viaversion.viaversion.api.protocol.packet.ServerboundPacketType arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.ServerboundPacketType.getName, java.lang.String.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$registerClientbound$0(com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg0, com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType.getName, java.lang.String.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
