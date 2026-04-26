package com.viaversion.viaversion.platform;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/platform/LegacyViaInjector.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class LegacyViaInjector implements com.viaversion.viaversion.api.platform.ViaInjector {

    // ========== ПОЛЯ ==========
    protected final java.util.List injectedFutures;
    protected final java.util.List injectedLists;

    // ========== МЕТОДЫ ==========

    public LegacyViaInjector() {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>, java.util.ArrayList.<init>
        // Доступ к полям: com.viaversion.viaversion.platform.LegacyViaInjector.injectedFutures, com.viaversion.viaversion.platform.LegacyViaInjector.injectedLists
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void inject() throws java.lang.ReflectiveOperationException {
        // Байткод инструкций: 108
        // Строковые константы: "Failed to find the core compon..."
        // Вызовы методов: com.viaversion.viaversion.platform.LegacyViaInjector.getServerConnection, java.lang.RuntimeException.<init>, java.lang.Object.getClass, java.lang.Class.getDeclaredFields, java.lang.reflect.Field.getType и другие...
        // Доступ к полям: com.viaversion.viaversion.platform.LegacyViaInjector.injectedLists
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void injectChannelFuture(io.netty.channel.ChannelFuture arg0) throws java.lang.ReflectiveOperationException {
        // Байткод инструкций: 72
        // Строковые константы: "childHandler", "childHandler", "childHandler"
        // Вызовы методов: io.netty.channel.ChannelFuture.channel, io.netty.channel.Channel.pipeline, io.netty.channel.ChannelPipeline.names, java.util.List.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: com.viaversion.viaversion.platform.LegacyViaInjector.injectedFutures
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void uninject() throws java.lang.ReflectiveOperationException {
        // Байткод инструкций: 171
        // Строковые константы: "Empty pipeline, nothing to uni...", "Could not get handler ", "childHandler" и еще 4
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, io.netty.channel.ChannelFuture.channel, io.netty.channel.Channel.pipeline и другие...
        // Доступ к полям: com.viaversion.viaversion.platform.LegacyViaInjector.injectedFutures, com.viaversion.viaversion.platform.LegacyViaInjector.injectedLists
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean lateProtocolVersionSetting() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.viaversion.viaversion.libs.gson.JsonObject getDump() {
        // Байткод инструкций: 196
        // Строковые константы: "injectedChannelInitializers", "futureClass", "channelClass" и еще 10
        // Вызовы методов: com.viaversion.viaversion.libs.gson.JsonObject.<init>, com.viaversion.viaversion.libs.gson.JsonArray.<init>, com.viaversion.viaversion.libs.gson.JsonObject.add, java.util.List.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: com.viaversion.viaversion.platform.LegacyViaInjector.injectedFutures, com.viaversion.viaversion.platform.LegacyViaInjector.injectedLists
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract java.lang.Object getServerConnection() throws java.lang.ReflectiveOperationException;

    protected abstract com.viaversion.viaversion.platform.WrappedChannelInitializer createChannelInitializer(io.netty.channel.ChannelInitializer arg0);

    protected abstract void blame(io.netty.channel.ChannelHandler arg0) throws java.lang.ReflectiveOperationException;

    private void lambda$inject$0(java.lang.Object arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.viaversion.viaversion.platform.LegacyViaInjector.injectChannelFuture, java.lang.RuntimeException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
