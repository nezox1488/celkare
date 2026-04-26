package com.viaversion.viaversion.velocity.platform;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/velocity/platform/VelocityViaInjector.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class VelocityViaInjector implements com.viaversion.viaversion.api.platform.ViaInjector {

    // ========== ПОЛЯ ==========
    public static java.lang.reflect.Method getPlayerInfoForwardingMode;

    // ========== МЕТОДЫ ==========

    public VelocityViaInjector() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private io.netty.channel.ChannelInitializer getInitializer() throws java.lang.Exception {
        // Байткод инструкций: 14
        // Строковые константы: "cm", "getServerChannelInitializer", "get"
        // Вызовы методов: com.viaversion.viaversion.util.ReflectionUtil.get, com.viaversion.viaversion.util.ReflectionUtil.invoke
        // Доступ к полям: com.viaversion.viaversion.VelocityPlugin.PROXY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.channel.ChannelInitializer getBackendInitializer() throws java.lang.Exception {
        // Байткод инструкций: 14
        // Строковые константы: "cm", "getBackendChannelInitializer", "get"
        // Вызовы методов: com.viaversion.viaversion.util.ReflectionUtil.get, com.viaversion.viaversion.util.ReflectionUtil.invoke
        // Доступ к полям: com.viaversion.viaversion.VelocityPlugin.PROXY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void inject() throws java.lang.Exception {
        // Байткод инструкций: 70
        // Строковые константы: "Replacing channel initializers...", "cm", "getServerChannelInitializer" и еще 3
        // Вызовы методов: com.viaversion.viaversion.api.Via.getPlatform, com.viaversion.viaversion.api.platform.ViaPlatform.getLogger, java.util.logging.Logger.info, com.viaversion.viaversion.util.ReflectionUtil.get, com.viaversion.viaversion.util.ReflectionUtil.invoke и другие...
        // Доступ к полям: com.viaversion.viaversion.VelocityPlugin.PROXY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void uninject() {
        // Байткод инструкций: 5
        // Строковые константы: "ViaVersion cannot remove itsel..."
        // Вызовы методов: com.viaversion.viaversion.api.Via.getPlatform, com.viaversion.viaversion.api.platform.ViaPlatform.getLogger, java.util.logging.Logger.severe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getServerProtocolVersion() throws java.lang.Exception {
        // Байткод инструкций: 2
        // Вызовы методов: com.viaversion.viaversion.velocity.platform.VelocityViaInjector.getLowestSupportedProtocolVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.viaversion.viaversion.libs.fastutil.ints.IntSortedSet getServerProtocolVersions() throws java.lang.Exception {
        // Байткод инструкций: 31
        // Вызовы методов: com.viaversion.viaversion.velocity.platform.VelocityViaInjector.getLowestSupportedProtocolVersion, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.<init>, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: com.velocitypowered.api.network.ProtocolVersion.SUPPORTED_VERSIONS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int getLowestSupportedProtocolVersion() {
        // Байткод инструкций: 26
        // Строковые константы: "MODERN"
        // Вызовы методов: com.velocitypowered.api.proxy.ProxyServer.getConfiguration, java.lang.reflect.Method.invoke, java.lang.Enum.name, java.lang.String.equals, com.viaversion.viaversion.api.protocol.version.ProtocolVersion.getVersion
        // Доступ к полям: com.viaversion.viaversion.velocity.platform.VelocityViaInjector.getPlayerInfoForwardingMode, com.viaversion.viaversion.VelocityPlugin.PROXY, com.viaversion.viaversion.api.protocol.version.ProtocolVersion.v1_13, com.velocitypowered.api.network.ProtocolVersion.MINIMUM_VERSION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.viaversion.viaversion.libs.gson.JsonObject getDump() {
        // Байткод инструкций: 19
        // Строковые константы: "currentInitializer"
        // Вызовы методов: com.viaversion.viaversion.libs.gson.JsonObject.<init>, com.viaversion.viaversion.velocity.platform.VelocityViaInjector.getInitializer, java.lang.Object.getClass, java.lang.Class.getName, com.viaversion.viaversion.libs.gson.JsonObject.addProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
