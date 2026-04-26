package com.viaversion.viaversion.api.protocol;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/protocol/AbstractProtocol$ProtocolPacket.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class AbstractProtocol$ProtocolPacket {

    // ========== ПОЛЯ ==========
    private final com.viaversion.viaversion.api.protocol.packet.State state;
    private final int oldId;
    private final int newId;
    private final com.viaversion.viaversion.api.protocol.packet.PacketType unmappedPacketType;
    private final com.viaversion.viaversion.api.protocol.packet.PacketType mappedPacketType;
    private final com.viaversion.viaversion.api.protocol.remapper.PacketRemapper remapper;

    // ========== МЕТОДЫ ==========

    public AbstractProtocol$ProtocolPacket(com.viaversion.viaversion.api.protocol.packet.State arg0, int arg1, int arg2, com.viaversion.viaversion.api.protocol.remapper.PacketRemapper arg3) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.api.protocol.AbstractProtocol$ProtocolPacket.state, com.viaversion.viaversion.api.protocol.AbstractProtocol$ProtocolPacket.oldId, com.viaversion.viaversion.api.protocol.AbstractProtocol$ProtocolPacket.newId, com.viaversion.viaversion.api.protocol.AbstractProtocol$ProtocolPacket.remapper, com.viaversion.viaversion.api.protocol.AbstractProtocol$ProtocolPacket.unmappedPacketType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public AbstractProtocol$ProtocolPacket(com.viaversion.viaversion.api.protocol.packet.State arg0, com.viaversion.viaversion.api.protocol.packet.PacketType arg1, com.viaversion.viaversion.api.protocol.packet.PacketType arg2, com.viaversion.viaversion.api.protocol.remapper.PacketRemapper arg3) {
        // Байткод инструкций: 50
        // Вызовы методов: java.lang.Object.<init>, com.viaversion.viaversion.api.protocol.packet.PacketType.direction, com.viaversion.viaversion.api.protocol.packet.PacketType.getId
        // Доступ к полям: com.viaversion.viaversion.api.protocol.AbstractProtocol$ProtocolPacket.state, com.viaversion.viaversion.api.protocol.AbstractProtocol$ProtocolPacket.unmappedPacketType, com.viaversion.viaversion.api.protocol.packet.Direction.CLIENTBOUND, com.viaversion.viaversion.api.protocol.AbstractProtocol$ProtocolPacket.oldId, com.viaversion.viaversion.api.protocol.AbstractProtocol$ProtocolPacket.newId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.protocol.packet.State getState() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.api.protocol.AbstractProtocol$ProtocolPacket.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getOldId() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.api.protocol.AbstractProtocol$ProtocolPacket.oldId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getNewId() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.api.protocol.AbstractProtocol$ProtocolPacket.newId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.viaversion.viaversion.api.protocol.packet.PacketType getUnmappedPacketType() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.api.protocol.AbstractProtocol$ProtocolPacket.unmappedPacketType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.protocol.packet.PacketType getMappedPacketType() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.api.protocol.AbstractProtocol$ProtocolPacket.mappedPacketType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isMappedOverTypes() {
        // Байткод инструкций: 9
        // Доступ к полям: com.viaversion.viaversion.api.protocol.AbstractProtocol$ProtocolPacket.unmappedPacketType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.viaversion.viaversion.api.protocol.remapper.PacketRemapper getRemapper() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.api.protocol.AbstractProtocol$ProtocolPacket.remapper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
