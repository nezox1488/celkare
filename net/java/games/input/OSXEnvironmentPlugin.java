package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/OSXEnvironmentPlugin.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

public final class OSXEnvironmentPlugin extends net.java.games.input.ControllerEnvironment implements net.java.games.util.plugins.Plugin {

    // ========== ПОЛЯ ==========
    private static boolean supported;
    private final net.java.games.input.Controller[] controllers;

    // ========== МЕТОДЫ ==========

    static void loadLibrary(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: net.java.games.input.OSXEnvironmentPlugin$1.<init>, java.security.AccessController.doPrivileged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.lang.String getPrivilegedProperty(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: net.java.games.input.OSXEnvironmentPlugin$2.<init>, java.security.AccessController.doPrivileged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String getPrivilegedProperty(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: net.java.games.input.OSXEnvironmentPlugin$3.<init>, java.security.AccessController.doPrivileged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static final boolean isMacOSXEqualsOrBetterThan(int arg0, int arg1) {
        // Байткод инструкций: 54
        // Строковые константы: "os.version", ".", "Exception occurred while tryin..."
        // Вызовы методов: java.lang.System.getProperty, java.util.StringTokenizer.<init>, java.util.StringTokenizer.nextToken, java.lang.Integer.parseInt, java.lang.StringBuffer.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public OSXEnvironmentPlugin() {
        // Байткод инструкций: 16
        // Вызовы методов: net.java.games.input.ControllerEnvironment.<init>, net.java.games.input.OSXEnvironmentPlugin.isSupported, net.java.games.input.OSXEnvironmentPlugin.enumerateControllers
        // Доступ к полям: net.java.games.input.OSXEnvironmentPlugin.controllers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final net.java.games.input.Controller[] getControllers() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.OSXEnvironmentPlugin.controllers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isSupported() {
        // Байткод инструкций: 2
        // Доступ к полям: net.java.games.input.OSXEnvironmentPlugin.supported
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static final void addElements(net.java.games.input.OSXHIDQueue arg0, java.util.List arg1, java.util.List arg2, boolean arg3) throws java.io.IOException {
        // Байткод инструкций: 57
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, net.java.games.input.OSXHIDElement.getIdentifier, net.java.games.input.OSXComponent.<init> и другие...
        // Доступ к полям: net.java.games.input.Component$Identifier$Button._0, net.java.games.input.Component$Identifier$Button.LEFT, net.java.games.input.Component$Identifier$Button._1, net.java.games.input.Component$Identifier$Button.RIGHT, net.java.games.input.Component$Identifier$Button._2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final net.java.games.input.Keyboard createKeyboardFromDevice(net.java.games.input.OSXHIDDevice arg0, java.util.List arg1) throws java.io.IOException {
        // Байткод инструкций: 44
        // Вызовы методов: java.util.ArrayList.<init>, net.java.games.input.OSXHIDDevice.createQueue, net.java.games.input.OSXEnvironmentPlugin.addElements, net.java.games.input.OSXHIDQueue.release, java.util.List.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static final net.java.games.input.Mouse createMouseFromDevice(net.java.games.input.OSXHIDDevice arg0, java.util.List arg1) throws java.io.IOException {
        // Байткод инструкций: 58
        // Вызовы методов: java.util.ArrayList.<init>, net.java.games.input.OSXHIDDevice.createQueue, net.java.games.input.OSXEnvironmentPlugin.addElements, net.java.games.input.OSXHIDQueue.release, java.util.List.size и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static final net.java.games.input.AbstractController createControllerFromDevice(net.java.games.input.OSXHIDDevice arg0, java.util.List arg1, net.java.games.input.Controller$Type arg2) throws java.io.IOException {
        // Байткод инструкций: 45
        // Вызовы методов: java.util.ArrayList.<init>, net.java.games.input.OSXHIDDevice.createQueue, net.java.games.input.OSXEnvironmentPlugin.addElements, net.java.games.input.OSXHIDQueue.release, java.util.List.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static final void createControllersFromDevice(net.java.games.input.OSXHIDDevice arg0, java.util.List arg1) throws java.io.IOException {
        // Байткод инструкций: 127
        // Вызовы методов: net.java.games.input.OSXHIDDevice.getUsagePair, net.java.games.input.OSXHIDDevice.getElements, net.java.games.input.UsagePair.getUsagePage, net.java.games.input.UsagePair.getUsage, net.java.games.input.OSXEnvironmentPlugin.createMouseFromDevice и другие...
        // Доступ к полям: net.java.games.input.UsagePage.GENERIC_DESKTOP, net.java.games.input.GenericDesktopUsage.MOUSE, net.java.games.input.GenericDesktopUsage.POINTER, net.java.games.input.GenericDesktopUsage.KEYBOARD, net.java.games.input.GenericDesktopUsage.KEYPAD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final net.java.games.input.Controller[] enumerateControllers() {
        // Байткод инструкций: 111
        // Строковые константы: "Failed to create controllers f...", "Failed to enumerate device: ", "Failed to enumerate devices: "
        // Вызовы методов: java.util.ArrayList.<init>, net.java.games.input.OSXHIDDeviceIterator.<init>, net.java.games.input.OSXHIDDeviceIterator.next, java.util.List.size, net.java.games.input.OSXEnvironmentPlugin.createControllersFromDevice и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$002(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: net.java.games.input.OSXEnvironmentPlugin.supported
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
