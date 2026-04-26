package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/DefaultControllerEnvironment.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

class DefaultControllerEnvironment extends net.java.games.input.ControllerEnvironment {

    // ========== ПОЛЯ ==========
    static java.lang.String libPath;
    private static java.util.logging.Logger log;
    private java.util.ArrayList controllers;
    private java.util.Collection loadedPlugins;
    static java.lang.Class class$net$java$games$input$DefaultControllerEnvironment;
    static java.lang.Class class$net$java$games$input$ControllerEnvironment;

    // ========== МЕТОДЫ ==========

    static void loadLibrary(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: net.java.games.input.DefaultControllerEnvironment$1.<init>, java.security.AccessController.doPrivileged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.lang.String getPrivilegedProperty(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: net.java.games.input.DefaultControllerEnvironment$2.<init>, java.security.AccessController.doPrivileged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String getPrivilegedProperty(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: net.java.games.input.DefaultControllerEnvironment$3.<init>, java.security.AccessController.doPrivileged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public DefaultControllerEnvironment() {
        // Байткод инструкций: 8
        // Вызовы методов: net.java.games.input.ControllerEnvironment.<init>, java.util.ArrayList.<init>
        // Доступ к полям: net.java.games.input.DefaultControllerEnvironment.loadedPlugins
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public net.java.games.input.Controller[] getControllers() {
        // Байткод инструкций: 262
        // Строковые константы: "jinput.plugins", "", " " и еще 30
        // Вызовы методов: java.util.ArrayList.<init>, net.java.games.input.DefaultControllerEnvironment$4.<init>, java.security.AccessController.doPrivileged, java.lang.StringBuffer.<init>, net.java.games.input.DefaultControllerEnvironment.getPrivilegedProperty и другие...
        // Доступ к полям: net.java.games.input.DefaultControllerEnvironment.controllers, net.java.games.input.DefaultControllerEnvironment.log, net.java.games.input.DefaultControllerEnvironment.loadedPlugins
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void scanControllers() {
        // Байткод инструкций: 39
        // Строковые константы: "jinput.controllerPluginPath", "controller", "java.home" и еще 2
        // Вызовы методов: net.java.games.input.DefaultControllerEnvironment.getPrivilegedProperty, java.lang.StringBuffer.<init>, java.lang.StringBuffer.append, java.lang.StringBuffer.toString, net.java.games.input.DefaultControllerEnvironment.scanControllersAt
        // Доступ к полям: java.io.File.separator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void scanControllersAt(java.lang.String arg0) {
        // Байткод инструкций: 106
        // Строковые константы: "net.java.games.input.Controlle...", "ControllerEnvironment ", " loaded by " и еще 1
        // Вызовы методов: java.io.File.<init>, java.io.File.exists, net.java.games.util.plugins.Plugins.<init>, net.java.games.input.DefaultControllerEnvironment.class$, net.java.games.util.plugins.Plugins.getExtends и другие...
        // Доступ к полям: net.java.games.input.DefaultControllerEnvironment.class$net$java$games$input$ControllerEnvironment, net.java.games.input.DefaultControllerEnvironment.loadedPlugins
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void addControllers(net.java.games.input.Controller[] arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.util.ArrayList.add
        // Доступ к полям: net.java.games.input.DefaultControllerEnvironment.controllers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isSupported() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static java.lang.Class class$(java.lang.String arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Class.forName, java.lang.NoClassDefFoundError.<init>, java.lang.NoClassDefFoundError.initCause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$000(net.java.games.input.DefaultControllerEnvironment arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: net.java.games.input.DefaultControllerEnvironment.scanControllers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
