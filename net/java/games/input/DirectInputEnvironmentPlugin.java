package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/DirectInputEnvironmentPlugin.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

public final class DirectInputEnvironmentPlugin extends net.java.games.input.ControllerEnvironment implements net.java.games.util.plugins.Plugin {

    // ========== ПОЛЯ ==========
    private static boolean supported;
    private final net.java.games.input.Controller[] controllers;
    private final java.util.List active_devices;
    private final net.java.games.input.DummyWindow window;

    // ========== МЕТОДЫ ==========

    static void loadLibrary(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: net.java.games.input.DirectInputEnvironmentPlugin$1.<init>, java.security.AccessController.doPrivileged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.lang.String getPrivilegedProperty(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: net.java.games.input.DirectInputEnvironmentPlugin$2.<init>, java.security.AccessController.doPrivileged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String getPrivilegedProperty(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: net.java.games.input.DirectInputEnvironmentPlugin$3.<init>, java.security.AccessController.doPrivileged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public DirectInputEnvironmentPlugin() {
        // Байткод инструкций: 70
        // Строковые константы: "Failed to enumerate devices: "
        // Вызовы методов: net.java.games.input.ControllerEnvironment.<init>, java.util.ArrayList.<init>, net.java.games.input.DirectInputEnvironmentPlugin.isSupported, net.java.games.input.DummyWindow.<init>, net.java.games.input.DirectInputEnvironmentPlugin.enumControllers и другие...
        // Доступ к полям: net.java.games.input.DirectInputEnvironmentPlugin.active_devices, net.java.games.input.DirectInputEnvironmentPlugin.window, net.java.games.input.DirectInputEnvironmentPlugin.controllers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final net.java.games.input.Controller[] getControllers() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.DirectInputEnvironmentPlugin.controllers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final net.java.games.input.Component[] createComponents(net.java.games.input.IDirectInputDevice arg0, boolean arg1) {
        // Байткод инструкций: 64
        // Вызовы методов: net.java.games.input.IDirectInputDevice.getObjects, java.util.ArrayList.<init>, java.util.List.size, java.util.List.get, net.java.games.input.DIDeviceObject.getIdentifier и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final net.java.games.input.Mouse createMouseFromDevice(net.java.games.input.IDirectInputDevice arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: net.java.games.input.DirectInputEnvironmentPlugin.createComponents, net.java.games.input.IDirectInputDevice.getRumblers, net.java.games.input.DIMouse.<init>, net.java.games.input.Mouse.getX, net.java.games.input.Mouse.getY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final net.java.games.input.AbstractController createControllerFromDevice(net.java.games.input.IDirectInputDevice arg0, net.java.games.input.Controller$Type arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: net.java.games.input.DirectInputEnvironmentPlugin.createComponents, net.java.games.input.IDirectInputDevice.getRumblers, net.java.games.input.DIAbstractController.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final net.java.games.input.Keyboard createKeyboardFromDevice(net.java.games.input.IDirectInputDevice arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: net.java.games.input.DirectInputEnvironmentPlugin.createComponents, net.java.games.input.IDirectInputDevice.getRumblers, net.java.games.input.DIKeyboard.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final net.java.games.input.Controller createControllerFromDevice(net.java.games.input.IDirectInputDevice arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: net.java.games.input.IDirectInputDevice.getType, net.java.games.input.DirectInputEnvironmentPlugin.createMouseFromDevice, net.java.games.input.DirectInputEnvironmentPlugin.createKeyboardFromDevice, net.java.games.input.DirectInputEnvironmentPlugin.createControllerFromDevice
        // Доступ к полям: net.java.games.input.Controller$Type.GAMEPAD, net.java.games.input.Controller$Type.WHEEL, net.java.games.input.Controller$Type.STICK, net.java.games.input.Controller$Type.UNKNOWN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final net.java.games.input.Controller[] enumControllers(net.java.games.input.DummyWindow arg0) throws java.io.IOException {
        // Байткод инструкций: 69
        // Вызовы методов: java.util.ArrayList.<init>, net.java.games.input.IDirectInput.<init>, net.java.games.input.IDirectInput.getDevices, java.util.List.size, java.util.List.get и другие...
        // Доступ к полям: net.java.games.input.DirectInputEnvironmentPlugin.active_devices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isSupported() {
        // Байткод инструкций: 2
        // Доступ к полям: net.java.games.input.DirectInputEnvironmentPlugin.supported
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean access$002(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: net.java.games.input.DirectInputEnvironmentPlugin.supported
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static java.util.List access$200(net.java.games.input.DirectInputEnvironmentPlugin arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.DirectInputEnvironmentPlugin.active_devices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
