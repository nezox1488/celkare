package com.viaversion.viaversion.sponge.handlers;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/sponge/handlers/SpongeChannelInitializer.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class SpongeChannelInitializer extends io.netty.channel.ChannelInitializer implements com.viaversion.viaversion.platform.WrappedChannelInitializer {

    // ========== ПОЛЯ ==========
    private static final java.lang.reflect.Method INIT_CHANNEL_METHOD;
    private final io.netty.channel.ChannelInitializer original;

    // ========== МЕТОДЫ ==========

    public SpongeChannelInitializer(io.netty.channel.ChannelInitializer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.ChannelInitializer.<init>
        // Доступ к полям: com.viaversion.viaversion.sponge.handlers.SpongeChannelInitializer.original
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void initChannel(io.netty.channel.Channel arg0) throws java.lang.Exception {
        // Байткод инструкций: 78
        // Строковые константы: "encoder", "decoder", "encoder" и еще 3
        // Вызовы методов: com.viaversion.viaversion.api.Via.getAPI, com.viaversion.viaversion.api.ViaAPI.getServerVersion, com.viaversion.viaversion.api.protocol.version.ServerProtocolVersion.isKnown, com.viaversion.viaversion.connection.UserConnectionImpl.<init>, com.viaversion.viaversion.protocol.ProtocolPipelineImpl.<init> и другие...
        // Доступ к полям: com.viaversion.viaversion.sponge.handlers.SpongeChannelInitializer.INIT_CHANNEL_METHOD, com.viaversion.viaversion.sponge.handlers.SpongeChannelInitializer.original
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.ChannelInitializer getOriginal() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.sponge.handlers.SpongeChannelInitializer.original
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelInitializer original() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.sponge.handlers.SpongeChannelInitializer.original
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
