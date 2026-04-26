package com.viaversion.viaversion.protocol.packet;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocol/packet/VersionedPacketTransformerImpl.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class VersionedPacketTransformerImpl implements com.viaversion.viaversion.api.protocol.packet.VersionedPacketTransformer {

    // ========== ПОЛЯ ==========
    private final int inputProtocolVersion;
    private final java.lang.Class clientboundPacketsClass;
    private final java.lang.Class serverboundPacketsClass;

    // ========== МЕТОДЫ ==========

    public VersionedPacketTransformerImpl(com.viaversion.viaversion.api.protocol.version.ProtocolVersion arg0, java.lang.Class arg1, java.lang.Class arg2) {
        // Байткод инструкций: 28
        // Строковые константы: "Either the clientbound or serv..."
        // Вызовы методов: java.lang.Object.<init>, com.google.common.base.Preconditions.checkNotNull, com.google.common.base.Preconditions.checkArgument, com.viaversion.viaversion.api.protocol.version.ProtocolVersion.getVersion
        // Доступ к полям: com.viaversion.viaversion.protocol.packet.VersionedPacketTransformerImpl.inputProtocolVersion, com.viaversion.viaversion.protocol.packet.VersionedPacketTransformerImpl.clientboundPacketsClass, com.viaversion.viaversion.protocol.packet.VersionedPacketTransformerImpl.serverboundPacketsClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean send(com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg0) throws java.lang.Exception {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.protocol.packet.VersionedPacketTransformerImpl.validatePacket, com.viaversion.viaversion.protocol.packet.VersionedPacketTransformerImpl.transformAndSendPacket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean send(com.viaversion.viaversion.api.connection.UserConnection arg0, com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg1, java.util.function.Consumer arg2) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.protocol.packet.VersionedPacketTransformerImpl.createAndSend
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean send(com.viaversion.viaversion.api.connection.UserConnection arg0, com.viaversion.viaversion.api.protocol.packet.ServerboundPacketType arg1, java.util.function.Consumer arg2) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.protocol.packet.VersionedPacketTransformerImpl.createAndSend
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean scheduleSend(com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg0) throws java.lang.Exception {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.protocol.packet.VersionedPacketTransformerImpl.validatePacket, com.viaversion.viaversion.protocol.packet.VersionedPacketTransformerImpl.transformAndSendPacket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean scheduleSend(com.viaversion.viaversion.api.connection.UserConnection arg0, com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg1, java.util.function.Consumer arg2) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.protocol.packet.VersionedPacketTransformerImpl.scheduleCreateAndSend
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean scheduleSend(com.viaversion.viaversion.api.connection.UserConnection arg0, com.viaversion.viaversion.api.protocol.packet.ServerboundPacketType arg1, java.util.function.Consumer arg2) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.protocol.packet.VersionedPacketTransformerImpl.scheduleCreateAndSend
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.viaversion.viaversion.api.protocol.packet.PacketWrapper transform(com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg0) throws java.lang.Exception {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.protocol.packet.VersionedPacketTransformerImpl.validatePacket, com.viaversion.viaversion.protocol.packet.VersionedPacketTransformerImpl.transformPacket, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.isCancelled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.protocol.packet.PacketWrapper transform(com.viaversion.viaversion.api.connection.UserConnection arg0, com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg1, java.util.function.Consumer arg2) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.protocol.packet.VersionedPacketTransformerImpl.createAndTransform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.protocol.packet.PacketWrapper transform(com.viaversion.viaversion.api.connection.UserConnection arg0, com.viaversion.viaversion.api.protocol.packet.ServerboundPacketType arg1, java.util.function.Consumer arg2) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.protocol.packet.VersionedPacketTransformerImpl.createAndTransform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void validatePacket(com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg0) {
        // Байткод инструкций: 43
        // Строковые константы: "PacketWrapper does not have a ...", "PacketWrapper does not have a ...", "PacketWrapper packet type is o..."
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.user, java.lang.IllegalArgumentException.<init>, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.getPacketType, com.viaversion.viaversion.api.protocol.packet.PacketType.direction, java.lang.Object.getClass
        // Доступ к полям: com.viaversion.viaversion.api.protocol.packet.Direction.CLIENTBOUND, com.viaversion.viaversion.protocol.packet.VersionedPacketTransformerImpl.clientboundPacketsClass, com.viaversion.viaversion.protocol.packet.VersionedPacketTransformerImpl.serverboundPacketsClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean transformAndSendPacket(com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg0, boolean arg1) throws java.lang.Exception {
        // Байткод инструкций: 38
        // Вызовы методов: com.viaversion.viaversion.protocol.packet.VersionedPacketTransformerImpl.transformPacket, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.isCancelled, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.getPacketType, com.viaversion.viaversion.api.protocol.packet.PacketType.direction, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.sendRaw
        // Доступ к полям: com.viaversion.viaversion.api.protocol.packet.Direction.CLIENTBOUND
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void transformPacket(com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg0) throws java.lang.Exception {
        // Байткод инструкций: 133
        // Строковые константы: "No protocol path between clien...", " and server version ", "Exception trying to transform ..." и еще 2
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.getPacketType, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.user, com.viaversion.viaversion.api.protocol.packet.PacketType.direction, com.viaversion.viaversion.api.connection.UserConnection.getProtocolInfo, com.viaversion.viaversion.api.connection.ProtocolInfo.getServerProtocolVersion и другие...
        // Доступ к полям: com.viaversion.viaversion.api.protocol.packet.Direction.CLIENTBOUND, com.viaversion.viaversion.protocol.packet.VersionedPacketTransformerImpl.inputProtocolVersion, com.viaversion.viaversion.api.protocol.packet.State.PLAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean createAndSend(com.viaversion.viaversion.api.connection.UserConnection arg0, com.viaversion.viaversion.api.protocol.packet.PacketType arg1, java.util.function.Consumer arg2) throws java.lang.Exception {
        // Байткод инструкций: 11
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.create, java.util.function.Consumer.accept, com.viaversion.viaversion.protocol.packet.VersionedPacketTransformerImpl.send
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean scheduleCreateAndSend(com.viaversion.viaversion.api.connection.UserConnection arg0, com.viaversion.viaversion.api.protocol.packet.PacketType arg1, java.util.function.Consumer arg2) throws java.lang.Exception {
        // Байткод инструкций: 11
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.create, java.util.function.Consumer.accept, com.viaversion.viaversion.protocol.packet.VersionedPacketTransformerImpl.scheduleSend
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private com.viaversion.viaversion.api.protocol.packet.PacketWrapper createAndTransform(com.viaversion.viaversion.api.connection.UserConnection arg0, com.viaversion.viaversion.api.protocol.packet.PacketType arg1, java.util.function.Consumer arg2) throws java.lang.Exception {
        // Байткод инструкций: 11
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.create, java.util.function.Consumer.accept, com.viaversion.viaversion.protocol.packet.VersionedPacketTransformerImpl.transform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
