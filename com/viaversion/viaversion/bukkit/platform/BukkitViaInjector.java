package com.viaversion.viaversion.bukkit.platform;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/bukkit/platform/BukkitViaInjector.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class BukkitViaInjector extends com.viaversion.viaversion.platform.LegacyViaInjector {

    // ========== МЕТОДЫ ==========

    public BukkitViaInjector() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.platform.LegacyViaInjector.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void inject() throws java.lang.ReflectiveOperationException {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.bukkit.platform.PaperViaInjector.setPaperChannelInitializeListener, com.viaversion.viaversion.platform.LegacyViaInjector.inject
        // Доступ к полям: com.viaversion.viaversion.bukkit.platform.PaperViaInjector.PAPER_INJECTION_METHOD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void uninject() throws java.lang.ReflectiveOperationException {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.bukkit.platform.PaperViaInjector.removePaperChannelInitializeListener, com.viaversion.viaversion.platform.LegacyViaInjector.uninject
        // Доступ к полям: com.viaversion.viaversion.bukkit.platform.PaperViaInjector.PAPER_INJECTION_METHOD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getServerProtocolVersion() throws java.lang.ReflectiveOperationException {
        // Байткод инструкций: 135
        // Строковые константы: "MinecraftServer", "net.minecraft.server.Minecraft...", "getServer" и еще 5
        // Вызовы методов: org.bukkit.Bukkit.getUnsafe, org.bukkit.UnsafeValues.getProtocolVersion, com.viaversion.viaversion.bukkit.util.NMSUtil.nms, com.viaversion.viaversion.util.ReflectionUtil.invokeStatic, java.lang.Class.getDeclaredFields и другие...
        // Доступ к полям: com.viaversion.viaversion.bukkit.platform.PaperViaInjector.PAPER_PROTOCOL_METHOD, java.lang.Integer.TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected java.lang.Object getServerConnection() throws java.lang.ReflectiveOperationException {
        // Байткод инструкций: 54
        // Строковые константы: "MinecraftServer", "net.minecraft.server.Minecraft...", "ServerConnection" и еще 2
        // Вызовы методов: com.viaversion.viaversion.bukkit.util.NMSUtil.nms, com.viaversion.viaversion.util.ReflectionUtil.invokeStatic, java.lang.Class.getDeclaredMethods, java.lang.reflect.Method.getReturnType, java.lang.reflect.Method.getParameterTypes и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.viaversion.viaversion.platform.WrappedChannelInitializer createChannelInitializer(io.netty.channel.ChannelInitializer arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.bukkit.handlers.BukkitChannelInitializer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void blame(io.netty.channel.ChannelHandler arg0) throws java.lang.ReflectiveOperationException {
        // Байткод инструкций: 52
        // Строковые константы: "org.bukkit.plugin.java.PluginC...", "description", "Unable to inject, due to " и еще 3
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.getClassLoader, java.lang.Class.getName, java.lang.String.equals, com.viaversion.viaversion.util.ReflectionUtil.get и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isBinded() {
        // Байткод инструкций: 88
        // Вызовы методов: com.viaversion.viaversion.bukkit.platform.BukkitViaInjector.getServerConnection, java.lang.Object.getClass, java.lang.Class.getDeclaredFields, java.lang.reflect.Field.getType, java.lang.Class.isAssignableFrom и другие...
        // Доступ к полям: com.viaversion.viaversion.bukkit.platform.PaperViaInjector.PAPER_INJECTION_METHOD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
