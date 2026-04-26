package com.viaversion.viaversion.velocity.handlers;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/velocity/handlers/VelocityChannelInitializer.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class VelocityChannelInitializer extends io.netty.channel.ChannelInitializer {

    // ========== ПОЛЯ ==========
    public static final java.lang.String MINECRAFT_ENCODER = "minecraft-encoder";
    public static final java.lang.String MINECRAFT_DECODER = "minecraft-decoder";
    public static final java.lang.String VIA_ENCODER = "via-encoder";
    public static final java.lang.String VIA_DECODER = "via-decoder";
    public static final java.lang.Object COMPRESSION_ENABLED_EVENT;
    private static final java.lang.reflect.Method INIT_CHANNEL;
    private final io.netty.channel.ChannelInitializer original;
    private final boolean clientSide;

    // ========== МЕТОДЫ ==========

    public VelocityChannelInitializer(io.netty.channel.ChannelInitializer arg0, boolean arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.channel.ChannelInitializer.<init>
        // Доступ к полям: com.viaversion.viaversion.velocity.handlers.VelocityChannelInitializer.original, com.viaversion.viaversion.velocity.handlers.VelocityChannelInitializer.clientSide
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void initChannel(io.netty.channel.Channel arg0) throws java.lang.Exception {
        // Байткод инструкций: 44
        // Строковые константы: "minecraft-encoder", "via-encoder", "minecraft-decoder" и еще 1
        // Вызовы методов: java.lang.reflect.Method.invoke, com.viaversion.viaversion.connection.UserConnectionImpl.<init>, com.viaversion.viaversion.protocol.ProtocolPipelineImpl.<init>, io.netty.channel.Channel.pipeline, com.viaversion.viaversion.velocity.handlers.VelocityEncodeHandler.<init>
        // Доступ к полям: com.viaversion.viaversion.velocity.handlers.VelocityChannelInitializer.INIT_CHANNEL, com.viaversion.viaversion.velocity.handlers.VelocityChannelInitializer.original, com.viaversion.viaversion.velocity.handlers.VelocityChannelInitializer.clientSide
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
