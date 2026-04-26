package com.viaversion.viaversion.bukkit.handlers;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/bukkit/handlers/BukkitChannelInitializer.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class BukkitChannelInitializer extends io.netty.channel.ChannelInitializer implements com.viaversion.viaversion.platform.WrappedChannelInitializer {

    // ========== ПОЛЯ ==========
    public static final java.lang.String VIA_ENCODER = "via-encoder";
    public static final java.lang.String VIA_DECODER = "via-decoder";
    public static final java.lang.String MINECRAFT_ENCODER = "encoder";
    public static final java.lang.String MINECRAFT_DECODER = "decoder";
    public static final java.lang.String MINECRAFT_COMPRESSOR = "compress";
    public static final java.lang.String MINECRAFT_DECOMPRESSOR = "decompress";
    public static final java.lang.Object COMPRESSION_ENABLED_EVENT;
    private static final java.lang.reflect.Method INIT_CHANNEL_METHOD;
    private final io.netty.channel.ChannelInitializer original;

    // ========== МЕТОДЫ ==========

    private static java.lang.Object paperCompressionEnabledEvent() {
        // Байткод инструкций: 15
        // Строковые константы: "io.papermc.paper.network.Conne...", "COMPRESSION_THRESHOLD_SET"
        // Вызовы методов: java.lang.Class.forName, java.lang.Class.getDeclaredField, java.lang.reflect.Field.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public BukkitChannelInitializer(io.netty.channel.ChannelInitializer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.ChannelInitializer.<init>
        // Доступ к полям: com.viaversion.viaversion.bukkit.handlers.BukkitChannelInitializer.original
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.ChannelInitializer getOriginal() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.bukkit.handlers.BukkitChannelInitializer.original
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void initChannel(io.netty.channel.Channel arg0) throws java.lang.Exception {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.reflect.Method.invoke, com.viaversion.viaversion.bukkit.handlers.BukkitChannelInitializer.afterChannelInitialize
        // Доступ к полям: com.viaversion.viaversion.bukkit.handlers.BukkitChannelInitializer.INIT_CHANNEL_METHOD, com.viaversion.viaversion.bukkit.handlers.BukkitChannelInitializer.original
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void afterChannelInitialize(io.netty.channel.Channel arg0) {
        // Байткод инструкций: 38
        // Строковые константы: "encoder", "via-encoder", "decoder" и еще 1
        // Вызовы методов: com.viaversion.viaversion.connection.UserConnectionImpl.<init>, com.viaversion.viaversion.protocol.ProtocolPipelineImpl.<init>, com.viaversion.viaversion.api.connection.UserConnection.setPacketLimiterEnabled, io.netty.channel.Channel.pipeline, com.viaversion.viaversion.bukkit.handlers.BukkitEncodeHandler.<init>
        // Доступ к полям: com.viaversion.viaversion.bukkit.platform.PaperViaInjector.PAPER_PACKET_LIMITER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.ChannelInitializer original() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.bukkit.handlers.BukkitChannelInitializer.original
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
