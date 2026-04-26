package com.viaversion.viaversion.protocols.protocol1_9to1_8.providers;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_9to1_8/providers/CompressionProvider.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class CompressionProvider implements com.viaversion.viaversion.api.platform.providers.Provider {

    // ========== МЕТОДЫ ==========

    public CompressionProvider() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handlePlayCompression(com.viaversion.viaversion.api.connection.UserConnection arg0, int arg1) {
        // Байткод инструкций: 69
        // Строковые константы: "PLAY state Compression packet ...", "compress", "compress" и еще 6
        // Вызовы методов: com.viaversion.viaversion.api.connection.UserConnection.isClientSide, java.lang.IllegalStateException.<init>, com.viaversion.viaversion.api.connection.UserConnection.getChannel, io.netty.channel.Channel.pipeline, io.netty.channel.ChannelPipeline.get и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected com.viaversion.viaversion.protocols.protocol1_9to1_8.providers.CompressionProvider$CompressionHandler getEncoder(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_9to1_8.providers.CompressionProvider$Compressor.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.viaversion.viaversion.protocols.protocol1_9to1_8.providers.CompressionProvider$CompressionHandler getDecoder(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_9to1_8.providers.CompressionProvider$Decompressor.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
