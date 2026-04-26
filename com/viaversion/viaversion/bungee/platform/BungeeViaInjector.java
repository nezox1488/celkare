package com.viaversion.viaversion.bungee.platform;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/bungee/platform/BungeeViaInjector.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class BungeeViaInjector implements com.viaversion.viaversion.api.platform.ViaInjector {

    // ========== ПОЛЯ ==========
    private static final java.lang.reflect.Field LISTENERS_FIELD;
    private final java.util.List injectedChannels;

    // ========== МЕТОДЫ ==========

    public BungeeViaInjector() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, java.util.ArrayList.<init>
        // Доступ к полям: com.viaversion.viaversion.bungee.platform.BungeeViaInjector.injectedChannels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void inject() throws java.lang.ReflectiveOperationException {
        // Байткод инструкций: 33
        // Вызовы методов: net.md_5.bungee.api.ProxyServer.getInstance, java.lang.reflect.Field.get, com.viaversion.viaversion.util.SetWrapper.<init>, java.lang.reflect.Field.set, java.util.Set.iterator
        // Доступ к полям: com.viaversion.viaversion.bungee.platform.BungeeViaInjector.LISTENERS_FIELD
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

    private void injectChannel(io.netty.channel.Channel arg0) throws java.lang.ReflectiveOperationException {
        // Байткод инструкций: 92
        // Строковые константы: "childHandler", "net.md_5.bungee.query.QueryHan...", "childHandler" и еще 2
        // Вызовы методов: io.netty.channel.Channel.pipeline, io.netty.channel.ChannelPipeline.names, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: com.viaversion.viaversion.bungee.platform.BungeeViaInjector.injectedChannels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getServerProtocolVersion() throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.bungee.platform.BungeeViaInjector.getBungeeSupportedVersions, java.util.List.get, java.lang.Integer.intValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.viaversion.viaversion.libs.fastutil.ints.IntSortedSet getServerProtocolVersions() throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.bungee.platform.BungeeViaInjector.getBungeeSupportedVersions, com.viaversion.viaversion.libs.fastutil.ints.IntLinkedOpenHashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.List getBungeeSupportedVersions() throws java.lang.Exception {
        // Байткод инструкций: 7
        // Строковые константы: "net.md_5.bungee.protocol.Proto...", "SUPPORTED_VERSION_IDS"
        // Вызовы методов: java.lang.Class.forName, com.viaversion.viaversion.util.ReflectionUtil.getStatic
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.gson.JsonObject getDump() {
        // Байткод инструкций: 149
        // Строковые константы: "channelClass", "name", "status" и еще 9
        // Вызовы методов: com.viaversion.viaversion.libs.gson.JsonObject.<init>, com.viaversion.viaversion.libs.gson.JsonArray.<init>, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: com.viaversion.viaversion.bungee.platform.BungeeViaInjector.injectedChannels, com.viaversion.viaversion.bungee.platform.BungeeViaInjector.LISTENERS_FIELD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$inject$0(io.netty.channel.Channel arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.bungee.platform.BungeeViaInjector.injectChannel, java.lang.RuntimeException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
