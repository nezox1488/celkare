package de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.provider;

// Декомпилировано с демаппингом из: de/gerrygames/viarewind/protocol/protocol1_7_6_10to1_8/provider/CompressionHandlerProvider.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class CompressionHandlerProvider implements com.viaversion.viaversion.api.platform.providers.Provider {

    // ========== МЕТОДЫ ==========

    public CompressionHandlerProvider() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handleSetCompression(com.viaversion.viaversion.api.connection.UserConnection arg0, int arg1) {
        // Байткод инструкций: 39
        // Строковые константы: "compress", "decompress"
        // Вызовы методов: com.viaversion.viaversion.api.connection.UserConnection.getChannel, io.netty.channel.Channel.pipeline, com.viaversion.viaversion.api.connection.UserConnection.isClientSide, com.viaversion.viaversion.api.Via.getManager, com.viaversion.viaversion.api.ViaManager.getInjector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handleTransform(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 66
        // Строковые константы: "compress", "compress", "decompress" и еще 4
        // Вызовы методов: com.viaversion.viaversion.api.connection.UserConnection.get, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.CompressionSendStorage.isRemoveCompression, com.viaversion.viaversion.api.connection.UserConnection.getChannel, io.netty.channel.Channel.pipeline, io.netty.channel.ChannelPipeline.get и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected io.netty.channel.ChannelHandler getEncoder(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.provider.CompressionHandlerProvider$Compressor.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.channel.ChannelHandler getDecoder(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.provider.CompressionHandlerProvider$Decompressor.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
