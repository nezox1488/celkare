package com.viaversion.viaversion.velocity.providers;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/velocity/providers/VelocityVersionProvider.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class VelocityVersionProvider extends com.viaversion.viaversion.protocols.base.BaseVersionProvider {

    // ========== ПОЛЯ ==========
    private static java.lang.reflect.Method getAssociation;

    // ========== МЕТОДЫ ==========

    public VelocityVersionProvider() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.base.BaseVersionProvider.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getClosestServerProtocol(com.viaversion.viaversion.api.connection.UserConnection arg0) throws java.lang.Exception {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viaversion.api.connection.UserConnection.isClientSide, com.viaversion.viaversion.velocity.providers.VelocityVersionProvider.getBackProtocol, com.viaversion.viaversion.velocity.providers.VelocityVersionProvider.getFrontProtocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int getBackProtocol(com.viaversion.viaversion.api.connection.UserConnection arg0) throws java.lang.Exception {
        // Байткод инструкций: 18
        // Строковые константы: "handler"
        // Вызовы методов: com.viaversion.viaversion.api.connection.UserConnection.getChannel, io.netty.channel.Channel.pipeline, io.netty.channel.ChannelPipeline.get, com.viaversion.viaversion.api.Via.proxyPlatform, com.viaversion.viaversion.api.platform.ViaServerProxyPlatform.protocolDetectorService
        // Доступ к полям: com.viaversion.viaversion.velocity.providers.VelocityVersionProvider.getAssociation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int getFrontProtocol(com.viaversion.viaversion.api.connection.UserConnection arg0) throws java.lang.Exception {
        // Байткод инструкций: 84
        // Строковые константы: "MODERN", "Panic, no protocol id found fo..."
        // Вызовы методов: com.viaversion.viaversion.api.connection.UserConnection.getProtocolInfo, com.viaversion.viaversion.api.connection.ProtocolInfo.getProtocolVersion, java.util.Set.stream, java.util.stream.Stream.mapToInt, com.velocitypowered.api.proxy.ProxyServer.getConfiguration и другие...
        // Доступ к полям: com.velocitypowered.api.network.ProtocolVersion.SUPPORTED_VERSIONS, com.viaversion.viaversion.velocity.platform.VelocityViaInjector.getPlayerInfoForwardingMode, com.viaversion.viaversion.VelocityPlugin.PROXY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static boolean lambda$getFrontProtocol$0(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viaversion.api.protocol.version.ProtocolVersion.getVersion
        // Доступ к полям: com.viaversion.viaversion.api.protocol.version.ProtocolVersion.v1_13
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
