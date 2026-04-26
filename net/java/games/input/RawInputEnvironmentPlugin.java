package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/RawInputEnvironmentPlugin.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

public final class RawInputEnvironmentPlugin extends net.java.games.input.ControllerEnvironment implements net.java.games.util.plugins.Plugin {

    // ========== ПОЛЯ ==========
    private static boolean supported;
    private final net.java.games.input.Controller[] controllers;

    // ========== МЕТОДЫ ==========

    static void loadLibrary(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: net.java.games.input.RawInputEnvironmentPlugin$1.<init>, java.security.AccessController.doPrivileged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.lang.String getPrivilegedProperty(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: net.java.games.input.RawInputEnvironmentPlugin$2.<init>, java.security.AccessController.doPrivileged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String getPrivilegedProperty(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: net.java.games.input.RawInputEnvironmentPlugin$3.<init>, java.security.AccessController.doPrivileged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public RawInputEnvironmentPlugin() {
        // Байткод инструкций: 36
        // Строковые константы: "Failed to enumerate devices: "
        // Вызовы методов: net.java.games.input.ControllerEnvironment.<init>, net.java.games.input.RawInputEnvironmentPlugin.isSupported, net.java.games.input.RawInputEventQueue.<init>, net.java.games.input.RawInputEnvironmentPlugin.enumControllers, java.lang.StringBuffer.<init>
        // Доступ к полям: net.java.games.input.RawInputEnvironmentPlugin.controllers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final net.java.games.input.Controller[] getControllers() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.RawInputEnvironmentPlugin.controllers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static final net.java.games.input.SetupAPIDevice lookupSetupAPIDevice(java.lang.String arg0, java.util.List arg1) {
        // Байткод инструкций: 33
        // Строковые константы: "#", "\\"
        // Вызовы методов: java.lang.String.replaceAll, java.lang.String.toUpperCase, java.util.List.size, java.util.List.get, net.java.games.input.SetupAPIDevice.getInstanceId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static final void createControllersFromDevices(net.java.games.input.RawInputEventQueue arg0, java.util.List arg1, java.util.List arg2, java.util.List arg3) throws java.io.IOException {
        // Байткод инструкций: 51
        // Вызовы методов: java.util.ArrayList.<init>, java.util.List.size, java.util.List.get, net.java.games.input.RawDevice.getName, net.java.games.input.RawInputEnvironmentPlugin.lookupSetupAPIDevice и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final native void enumerateDevices(net.java.games.input.RawInputEventQueue arg0, java.util.List arg1) throws java.io.IOException;

    private final net.java.games.input.Controller[] enumControllers(net.java.games.input.RawInputEventQueue arg0) throws java.io.IOException {
        // Байткод инструкций: 28
        // Вызовы методов: java.util.ArrayList.<init>, net.java.games.input.RawInputEnvironmentPlugin.enumerateDevices, net.java.games.input.RawInputEnvironmentPlugin.enumSetupAPIDevices, net.java.games.input.RawInputEnvironmentPlugin.createControllersFromDevices, java.util.List.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isSupported() {
        // Байткод инструкций: 2
        // Доступ к полям: net.java.games.input.RawInputEnvironmentPlugin.supported
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static final java.util.List enumSetupAPIDevices() throws java.io.IOException {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.ArrayList.<init>, net.java.games.input.RawInputEnvironmentPlugin.getKeyboardClassGUID, net.java.games.input.RawInputEnvironmentPlugin.nEnumSetupAPIDevices, net.java.games.input.RawInputEnvironmentPlugin.getMouseClassGUID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static final native void nEnumSetupAPIDevices(byte[] arg0, java.util.List arg1) throws java.io.IOException;

    private static final native byte[] getKeyboardClassGUID();

    private static final native byte[] getMouseClassGUID();

    static boolean access$002(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: net.java.games.input.RawInputEnvironmentPlugin.supported
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
