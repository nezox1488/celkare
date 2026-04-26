package com.viaversion.viaversion.api.protocol.packet;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/protocol/packet/PacketType.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface PacketType {

    // ========== МЕТОДЫ ==========

    public abstract int getId();

    public abstract java.lang.String getName();

    public abstract com.viaversion.viaversion.api.protocol.packet.Direction direction();

    public com.viaversion.viaversion.api.protocol.packet.State state() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.api.protocol.packet.State.PLAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
