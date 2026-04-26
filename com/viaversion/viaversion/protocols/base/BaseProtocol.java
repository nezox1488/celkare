package com.viaversion.viaversion.protocols.base;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/base/BaseProtocol.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class BaseProtocol extends com.viaversion.viaversion.api.protocol.AbstractProtocol {

    // ========== МЕТОДЫ ==========

    public BaseProtocol() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.api.protocol.AbstractProtocol.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void registerPackets() {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.protocols.base.BaseProtocol$1.<init>, com.viaversion.viaversion.protocols.base.BaseProtocol.registerServerbound
        // Доступ к полям: com.viaversion.viaversion.protocols.base.ServerboundHandshakePackets.CLIENT_INTENTION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isBaseProtocol() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void register(com.viaversion.viaversion.api.platform.providers.ViaProviders arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.protocols.base.BaseVersionProvider.<init>, com.viaversion.viaversion.api.platform.providers.ViaProviders.register
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void transform(com.viaversion.viaversion.api.protocol.packet.Direction arg0, com.viaversion.viaversion.api.protocol.packet.State arg1, com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg2) throws java.lang.Exception {
        // Байткод инструкций: 20
        // Вызовы методов: com.viaversion.viaversion.api.protocol.AbstractProtocol.transform, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.getId, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.user, com.viaversion.viaversion.api.connection.UserConnection.setActive
        // Доступ к полям: com.viaversion.viaversion.api.protocol.packet.Direction.SERVERBOUND, com.viaversion.viaversion.api.protocol.packet.State.HANDSHAKE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
