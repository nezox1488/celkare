package com.viaversion.viaversion.bukkit.platform;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/bukkit/platform/PaperViaInjector.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class PaperViaInjector {

    // ========== ПОЛЯ ==========
    public static final boolean PAPER_INJECTION_METHOD;
    public static final boolean PAPER_PROTOCOL_METHOD;
    public static final boolean PAPER_PACKET_LIMITER;

    // ========== МЕТОДЫ ==========

    private PaperViaInjector() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void setPaperChannelInitializeListener() throws java.lang.ReflectiveOperationException {
        // Байткод инструкций: 48
        // Строковые константы: "io.papermc.paper.network.Chann...", "io.papermc.paper.network.Chann...", "addListener" и еще 2
        // Вызовы методов: java.lang.Class.forName, java.lang.Class.getClassLoader, java.lang.reflect.Proxy.newProxyInstance, java.lang.Class.getDeclaredMethod, net.kyori.adventure.key.Key.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void removePaperChannelInitializeListener() throws java.lang.ReflectiveOperationException {
        // Байткод инструкций: 26
        // Строковые константы: "io.papermc.paper.network.Chann...", "removeListener", "viaversion" и еще 1
        // Вызовы методов: java.lang.Class.forName, java.lang.Class.getDeclaredMethod, net.kyori.adventure.key.Key.key, java.lang.reflect.Method.invoke
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean hasServerProtocolMethod() {
        // Байткод инструкций: 15
        // Строковые константы: "org.bukkit.UnsafeValues", "getProtocolVersion"
        // Вызовы методов: java.lang.Class.forName, java.lang.Class.getDeclaredMethod
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean hasPaperInjectionMethod() {
        // Байткод инструкций: 3
        // Строковые константы: "io.papermc.paper.network.Chann..."
        // Вызовы методов: com.viaversion.viaversion.bukkit.platform.PaperViaInjector.hasClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean hasPacketLimiter() {
        // Байткод инструкций: 13
        // Строковые константы: "com.destroystokyo.paper.PaperC...", "io.papermc.paper.configuration..."
        // Вызовы методов: com.viaversion.viaversion.bukkit.platform.PaperViaInjector.hasClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean hasClass(java.lang.String arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Class.forName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static java.lang.Object lambda$setPaperChannelInitializeListener$0(java.lang.Object arg0, java.lang.reflect.Method arg1, java.lang.Object[] arg2) throws java.lang.Throwable {
        // Байткод инструкций: 18
        // Строковые константы: "afterInitChannel"
        // Вызовы методов: java.lang.reflect.Method.getName, java.lang.String.equals, com.viaversion.viaversion.bukkit.handlers.BukkitChannelInitializer.afterChannelInitialize, java.lang.reflect.Method.invoke
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
