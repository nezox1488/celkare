package net.java.games.util.plugins;

// Декомпилировано с демаппингом из: net/java/games/util/plugins/PluginLoader.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

public class PluginLoader extends java.net.URLClassLoader {

    // ========== ПОЛЯ ==========
    static final boolean DEBUG = 0;
    java.io.File parentDir;
    boolean localDLLs;
    static java.lang.Class class$net$java$games$util$plugins$Plugin;

    // ========== МЕТОДЫ ==========

    public PluginLoader(java.io.File arg0) throws java.net.MalformedURLException {
        // Байткод инструкций: 26
        // Строковые константы: "net.java.games.util.plugins.no..."
        // Вызовы методов: java.io.File.toURL, java.lang.Thread.currentThread, java.lang.Thread.getContextClassLoader, java.net.URLClassLoader.<init>, java.io.File.getParentFile
        // Доступ к полям: net.java.games.util.plugins.PluginLoader.localDLLs, net.java.games.util.plugins.PluginLoader.parentDir
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.String findLibrary(java.lang.String arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.StringBuffer.<init>, java.io.File.getPath, java.lang.StringBuffer.append, java.lang.System.mapLibraryName, java.lang.StringBuffer.toString
        // Доступ к полям: net.java.games.util.plugins.PluginLoader.localDLLs, net.java.games.util.plugins.PluginLoader.parentDir, java.io.File.separator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean attemptPluginDefine(java.lang.Class arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Class.isInterface, net.java.games.util.plugins.PluginLoader.classImplementsPlugin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean classImplementsPlugin(java.lang.Class arg0) {
        // Байткод инструкций: 59
        // Строковые константы: "net.java.games.util.plugins.Pl..."
        // Вызовы методов: java.lang.Class.getInterfaces, net.java.games.util.plugins.PluginLoader.class$, net.java.games.util.plugins.PluginLoader.classImplementsPlugin, java.lang.Class.getSuperclass и другие...
        // Доступ к полям: net.java.games.util.plugins.PluginLoader.class$net$java$games$util$plugins$Plugin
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

}
