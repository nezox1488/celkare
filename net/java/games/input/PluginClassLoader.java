package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/PluginClassLoader.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

class PluginClassLoader extends java.lang.ClassLoader {

    // ========== ПОЛЯ ==========
    private static java.lang.String pluginDirectory;
    private static final java.io.FileFilter JAR_FILTER;
    static final boolean $assertionsDisabled;
    static java.lang.Class class$net$java$games$input$PluginClassLoader;

    // ========== МЕТОДЫ ==========

    public PluginClassLoader() {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Thread.currentThread, java.lang.Thread.getContextClassLoader, java.lang.ClassLoader.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.Class findClass(java.lang.String arg0) throws java.lang.ClassNotFoundException {
        // Байткод инструкций: 12
        // Вызовы методов: net.java.games.input.PluginClassLoader.loadClassData, net.java.games.input.PluginClassLoader.defineClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private byte[] loadClassData(java.lang.String arg0) throws java.lang.ClassNotFoundException {
        // Байткод инструкций: 35
        // Строковые константы: "controller"
        // Вызовы методов: java.lang.StringBuffer.<init>, java.lang.StringBuffer.append, java.lang.StringBuffer.toString, net.java.games.input.PluginClassLoader.loadClassFromDirectory, net.java.games.input.PluginClassLoader.loadClassFromJAR
        // Доступ к полям: net.java.games.input.PluginClassLoader.pluginDirectory, net.java.games.input.DefaultControllerEnvironment.libPath, java.io.File.separator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private byte[] loadClassFromDirectory(java.lang.String arg0) throws java.lang.ClassNotFoundException, java.io.IOException {
        // Байткод инструкций: 85
        // Строковые константы: ".", ".class"
        // Числовые константы: 2147483647
        // Вызовы методов: java.util.StringTokenizer.<init>, java.lang.StringBuffer.<init>, java.util.StringTokenizer.hasMoreTokens, java.lang.StringBuffer.append, java.util.StringTokenizer.nextToken и другие...
        // Доступ к полям: net.java.games.input.PluginClassLoader.pluginDirectory, java.io.File.separator, net.java.games.input.PluginClassLoader.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private byte[] loadClassFromJAR(java.lang.String arg0) throws java.lang.ClassNotFoundException, java.io.IOException {
        // Байткод инструкций: 108
        // Строковые константы: "Could not find class ", ".class"
        // Числовые константы: 2147483647
        // Вызовы методов: java.io.File.<init>, java.io.File.listFiles, java.lang.StringBuffer.<init>, java.lang.StringBuffer.append, java.lang.StringBuffer.toString и другие...
        // Доступ к полям: net.java.games.input.PluginClassLoader.pluginDirectory, net.java.games.input.PluginClassLoader.JAR_FILTER, net.java.games.input.PluginClassLoader.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Class class$(java.lang.String arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Class.forName, java.lang.NoClassDefFoundError.<init>, java.lang.NoClassDefFoundError.initCause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
