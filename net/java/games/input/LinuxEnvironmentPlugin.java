package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/LinuxEnvironmentPlugin.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

public final class LinuxEnvironmentPlugin extends net.java.games.input.ControllerEnvironment implements net.java.games.util.plugins.Plugin {

    // ========== ПОЛЯ ==========
    private static final java.lang.String LIBNAME = "jinput-linux";
    private static final java.lang.String POSTFIX64BIT = "64";
    private static boolean supported;
    private final net.java.games.input.Controller[] controllers;
    private final java.util.List devices;
    private static final net.java.games.input.LinuxDeviceThread device_thread;

    // ========== МЕТОДЫ ==========

    static void loadLibrary(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: net.java.games.input.LinuxEnvironmentPlugin$1.<init>, java.security.AccessController.doPrivileged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.lang.String getPrivilegedProperty(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: net.java.games.input.LinuxEnvironmentPlugin$2.<init>, java.security.AccessController.doPrivileged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String getPrivilegedProperty(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: net.java.games.input.LinuxEnvironmentPlugin$3.<init>, java.security.AccessController.doPrivileged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final java.lang.Object execute(net.java.games.input.LinuxDeviceTask arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: net.java.games.input.LinuxDeviceThread.execute
        // Доступ к полям: net.java.games.input.LinuxEnvironmentPlugin.device_thread
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public LinuxEnvironmentPlugin() {
        // Байткод инструкций: 41
        // Строковые константы: "Linux plugin claims to have fo...", " controllers"
        // Вызовы методов: net.java.games.input.ControllerEnvironment.<init>, java.util.ArrayList.<init>, net.java.games.input.LinuxEnvironmentPlugin.isSupported, net.java.games.input.LinuxEnvironmentPlugin.enumerateControllers, java.lang.StringBuffer.<init>
        // Доступ к полям: net.java.games.input.LinuxEnvironmentPlugin.devices, net.java.games.input.LinuxEnvironmentPlugin.controllers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final net.java.games.input.Controller[] getControllers() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.LinuxEnvironmentPlugin.controllers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static final net.java.games.input.Component[] createComponents(java.util.List arg0, net.java.games.input.LinuxEventDevice arg1) {
        // Байткод инструкций: 186
        // Строковые константы: "Unknown POV instance: "
        // Вызовы методов: java.util.ArrayList.<init>, java.util.List.size, java.util.List.get, net.java.games.input.LinuxEventComponent.getIdentifier, net.java.games.input.LinuxEventComponent.getDescriptor и другие...
        // Доступ к полям: net.java.games.input.Component$Identifier$Axis.POV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static final net.java.games.input.Mouse createMouseFromDevice(net.java.games.input.LinuxEventDevice arg0, net.java.games.input.Component[] arg1) throws java.io.IOException {
        // Байткод инструкций: 24
        // Вызовы методов: net.java.games.input.LinuxEventDevice.getRumblers, net.java.games.input.LinuxMouse.<init>, net.java.games.input.Mouse.getX, net.java.games.input.Mouse.getY, net.java.games.input.Mouse.getPrimaryButton
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static final net.java.games.input.Keyboard createKeyboardFromDevice(net.java.games.input.LinuxEventDevice arg0, net.java.games.input.Component[] arg1) throws java.io.IOException {
        // Байткод инструкций: 12
        // Вызовы методов: net.java.games.input.LinuxEventDevice.getRumblers, net.java.games.input.LinuxKeyboard.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static final net.java.games.input.Controller createJoystickFromDevice(net.java.games.input.LinuxEventDevice arg0, net.java.games.input.Component[] arg1, net.java.games.input.Controller$Type arg2) throws java.io.IOException {
        // Байткод инструкций: 13
        // Вызовы методов: net.java.games.input.LinuxEventDevice.getRumblers, net.java.games.input.LinuxAbstractController.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static final net.java.games.input.Controller createControllerFromDevice(net.java.games.input.LinuxEventDevice arg0) throws java.io.IOException {
        // Байткод инструкций: 41
        // Вызовы методов: net.java.games.input.LinuxEventDevice.getComponents, net.java.games.input.LinuxEnvironmentPlugin.createComponents, net.java.games.input.LinuxEventDevice.getType, net.java.games.input.LinuxEnvironmentPlugin.createMouseFromDevice, net.java.games.input.LinuxEnvironmentPlugin.createKeyboardFromDevice
        // Доступ к полям: net.java.games.input.Controller$Type.MOUSE, net.java.games.input.Controller$Type.KEYBOARD, net.java.games.input.Controller$Type.STICK, net.java.games.input.Controller$Type.GAMEPAD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final net.java.games.input.Controller[] enumerateControllers() {
        // Байткод инструкций: 127
        // Вызовы методов: java.util.ArrayList.<init>, net.java.games.input.LinuxEnvironmentPlugin.enumerateEventControllers, net.java.games.input.LinuxEnvironmentPlugin.enumerateJoystickControllers, java.util.List.size, java.util.List.get и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static final net.java.games.input.Component$Identifier$Button getButtonIdentifier(int arg0) {
        // Байткод инструкций: 101
        // Доступ к полям: net.java.games.input.Component$Identifier$Button._0, net.java.games.input.Component$Identifier$Button._1, net.java.games.input.Component$Identifier$Button._2, net.java.games.input.Component$Identifier$Button._3, net.java.games.input.Component$Identifier$Button._4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static final net.java.games.input.Controller createJoystickFromJoystickDevice(net.java.games.input.LinuxJoystickDevice arg0) {
        // Байткод инструкций: 212
        // Вызовы методов: java.util.ArrayList.<init>, net.java.games.input.LinuxJoystickDevice.getAxisMap, net.java.games.input.LinuxJoystickDevice.getButtonMap, net.java.games.input.LinuxJoystickDevice.getNumButtons, net.java.games.input.LinuxNativeTypesMap.getButtonID и другие...
        // Доступ к полям: net.java.games.input.Component$Identifier$Axis.POV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final void enumerateJoystickControllers(java.util.List arg0) {
        // Байткод инструкций: 77
        // Строковые константы: "/dev/input", "/dev", "Failed to open device (" и еще 1
        // Вызовы методов: net.java.games.input.LinuxEnvironmentPlugin.enumerateJoystickDeviceFiles, net.java.games.input.LinuxEnvironmentPlugin.getAbsolutePathPrivileged, net.java.games.input.LinuxJoystickDevice.<init>, net.java.games.input.LinuxEnvironmentPlugin.createJoystickFromJoystickDevice, java.util.List.add и другие...
        // Доступ к полям: net.java.games.input.LinuxEnvironmentPlugin.devices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final java.io.File[] enumerateJoystickDeviceFiles(java.lang.String arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.io.File.<init>, net.java.games.input.LinuxEnvironmentPlugin$5.<init>, net.java.games.input.LinuxEnvironmentPlugin.listFilesPrivileged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String getAbsolutePathPrivileged(java.io.File arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: net.java.games.input.LinuxEnvironmentPlugin$6.<init>, java.security.AccessController.doPrivileged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.io.File[] listFilesPrivileged(java.io.File arg0, java.io.FilenameFilter arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: net.java.games.input.LinuxEnvironmentPlugin$7.<init>, java.security.AccessController.doPrivileged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final void enumerateEventControllers(java.util.List arg0) {
        // Байткод инструкций: 94
        // Строковые константы: "/dev/input", "Failed to create Controller: ", "Failed to open device (" и еще 1
        // Вызовы методов: java.io.File.<init>, net.java.games.input.LinuxEnvironmentPlugin$8.<init>, net.java.games.input.LinuxEnvironmentPlugin.listFilesPrivileged, net.java.games.input.LinuxEnvironmentPlugin.getAbsolutePathPrivileged, net.java.games.input.LinuxEventDevice.<init> и другие...
        // Доступ к полям: net.java.games.input.LinuxEnvironmentPlugin.devices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isSupported() {
        // Байткод инструкций: 2
        // Доступ к полям: net.java.games.input.LinuxEnvironmentPlugin.supported
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean access$002(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: net.java.games.input.LinuxEnvironmentPlugin.supported
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static java.util.List access$200(net.java.games.input.LinuxEnvironmentPlugin arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.LinuxEnvironmentPlugin.devices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
