package com.mojang.bridge;

// Декомпилировано с демаппингом из: com/mojang/bridge/Bridge.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Bridge {

    // ========== ПОЛЯ ==========
    private static boolean INITIALIZED;
    private static com.mojang.bridge.launcher.Launcher LAUNCHER;

    // ========== МЕТОДЫ ==========

    private Bridge() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.mojang.bridge.launcher.Launcher getLauncher() {
        // Байткод инструкций: 28
        // Вызовы методов: com.mojang.bridge.Bridge.createLauncher
        // Доступ к полям: com.mojang.bridge.Bridge.INITIALIZED, com.mojang.bridge.Bridge.LAUNCHER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.bridge.launcher.Launcher createLauncher() {
        // Байткод инструкций: 24
        // Вызовы методов: java.util.ServiceLoader.load, java.util.ServiceLoader.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.mojang.bridge.launcher.LauncherProvider.createLauncher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
