package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/DirectAndRawInputEnvironmentPlugin.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

public class DirectAndRawInputEnvironmentPlugin extends net.java.games.input.ControllerEnvironment {

    // ========== ПОЛЯ ==========
    private net.java.games.input.RawInputEnvironmentPlugin rawPlugin;
    private net.java.games.input.DirectInputEnvironmentPlugin dinputPlugin;
    private net.java.games.input.Controller[] controllers;

    // ========== МЕТОДЫ ==========

    public DirectAndRawInputEnvironmentPlugin() {
        // Байткод инструкций: 16
        // Вызовы методов: net.java.games.input.ControllerEnvironment.<init>, net.java.games.input.DirectInputEnvironmentPlugin.<init>, net.java.games.input.RawInputEnvironmentPlugin.<init>
        // Доступ к полям: net.java.games.input.DirectAndRawInputEnvironmentPlugin.controllers, net.java.games.input.DirectAndRawInputEnvironmentPlugin.dinputPlugin, net.java.games.input.DirectAndRawInputEnvironmentPlugin.rawPlugin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public net.java.games.input.Controller[] getControllers() {
        // Байткод инструкций: 115
        // Вызовы методов: java.util.ArrayList.<init>, net.java.games.input.DirectInputEnvironmentPlugin.getControllers, net.java.games.input.RawInputEnvironmentPlugin.getControllers, java.util.List.add, net.java.games.input.Controller.getType и другие...
        // Доступ к полям: net.java.games.input.DirectAndRawInputEnvironmentPlugin.controllers, net.java.games.input.DirectAndRawInputEnvironmentPlugin.dinputPlugin, net.java.games.input.DirectAndRawInputEnvironmentPlugin.rawPlugin, net.java.games.input.Controller$Type.KEYBOARD, net.java.games.input.Controller$Type.MOUSE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isSupported() {
        // Байткод инструкций: 15
        // Вызовы методов: net.java.games.input.RawInputEnvironmentPlugin.isSupported, net.java.games.input.DirectInputEnvironmentPlugin.isSupported
        // Доступ к полям: net.java.games.input.DirectAndRawInputEnvironmentPlugin.rawPlugin, net.java.games.input.DirectAndRawInputEnvironmentPlugin.dinputPlugin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
