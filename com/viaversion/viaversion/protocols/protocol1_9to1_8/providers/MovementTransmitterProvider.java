package com.viaversion.viaversion.protocols.protocol1_9to1_8.providers;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_9to1_8/providers/MovementTransmitterProvider.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class MovementTransmitterProvider implements com.viaversion.viaversion.api.platform.providers.Provider {

    // ========== МЕТОДЫ ==========

    public MovementTransmitterProvider() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract java.lang.Object getFlyingPacket();

    public abstract java.lang.Object getGroundPacket();

    public void sendPlayer(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 34
        // Строковые константы: "decoder"
        // Вызовы методов: com.viaversion.viaversion.api.connection.UserConnection.getChannel, io.netty.channel.Channel.pipeline, com.viaversion.viaversion.util.PipelineUtil.getContextBefore, com.viaversion.viaversion.api.connection.UserConnection.get, com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.MovementTracker.isGround
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
