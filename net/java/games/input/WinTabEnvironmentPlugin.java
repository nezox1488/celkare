package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/WinTabEnvironmentPlugin.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

public class WinTabEnvironmentPlugin extends net.java.games.input.ControllerEnvironment implements net.java.games.util.plugins.Plugin {

    // ========== ПОЛЯ ==========
    private static boolean supported;
    private final net.java.games.input.Controller[] controllers;
    private final java.util.List active_devices;
    private final net.java.games.input.WinTabContext winTabContext;

    // ========== МЕТОДЫ ==========

    static void loadLibrary(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: net.java.games.input.WinTabEnvironmentPlugin$1.<init>, java.security.AccessController.doPrivileged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.lang.String getPrivilegedProperty(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: net.java.games.input.WinTabEnvironmentPlugin$2.<init>, java.security.AccessController.doPrivileged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String getPrivilegedProperty(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: net.java.games.input.WinTabEnvironmentPlugin$3.<init>, java.security.AccessController.doPrivileged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public WinTabEnvironmentPlugin() {
        // Байткод инструкций: 81
        // Строковые константы: "Failed to enumerate devices: "
        // Вызовы методов: net.java.games.input.ControllerEnvironment.<init>, java.util.ArrayList.<init>, net.java.games.input.WinTabEnvironmentPlugin.isSupported, net.java.games.input.DummyWindow.<init>, net.java.games.input.WinTabContext.<init> и другие...
        // Доступ к полям: net.java.games.input.WinTabEnvironmentPlugin.active_devices, net.java.games.input.WinTabEnvironmentPlugin.controllers, net.java.games.input.WinTabEnvironmentPlugin.winTabContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isSupported() {
        // Байткод инструкций: 2
        // Доступ к полям: net.java.games.input.WinTabEnvironmentPlugin.supported
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public net.java.games.input.Controller[] getControllers() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.WinTabEnvironmentPlugin.controllers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$002(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: net.java.games.input.WinTabEnvironmentPlugin.supported
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static java.util.List access$200(net.java.games.input.WinTabEnvironmentPlugin arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.WinTabEnvironmentPlugin.active_devices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static net.java.games.input.WinTabContext access$300(net.java.games.input.WinTabEnvironmentPlugin arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.WinTabEnvironmentPlugin.winTabContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
