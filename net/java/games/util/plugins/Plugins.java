package net.java.games.util.plugins;

// Декомпилировано с демаппингом из: net/java/games/util/plugins/Plugins.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

public class Plugins {

    // ========== ПОЛЯ ==========
    static final boolean DEBUG = 1;
    java.util.List pluginList;

    // ========== МЕТОДЫ ==========

    public Plugins(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Object.<init>, java.util.ArrayList.<init>, net.java.games.util.plugins.Plugins.scanPlugins
        // Доступ к полям: net.java.games.util.plugins.Plugins.pluginList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void scanPlugins(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 53
        // Строковые константы: "Plugin directory ", " not found.", ".jar"
        // Вызовы методов: java.io.File.listFiles, java.lang.StringBuffer.<init>, java.lang.StringBuffer.append, java.io.File.getName, java.lang.StringBuffer.toString и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void processJar(java.io.File arg0) {
        // Байткод инструкций: 110
        // Строковые константы: "Scanning jar: ", "Examining file : ", "Plugin.class" и еще 2
        // Вызовы методов: java.lang.StringBuffer.<init>, java.lang.StringBuffer.append, java.io.File.getName, java.lang.StringBuffer.toString, java.io.PrintStream.println и другие...
        // Доступ к полям: java.lang.System.out, net.java.games.util.plugins.Plugins.pluginList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Class[] get() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.List.size, java.util.List.toArray
        // Доступ к полям: net.java.games.util.plugins.Plugins.pluginList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Class[] getImplementsAny(java.lang.Class[] arg0) {
        // Байткод инструкций: 61
        // Вызовы методов: java.util.List.size, java.util.ArrayList.<init>, java.util.HashSet.<init>, java.util.Set.add, java.util.List.iterator и другие...
        // Доступ к полям: net.java.games.util.plugins.Plugins.pluginList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean classImplementsAny(java.lang.Class arg0, java.util.Set arg1) {
        // Байткод инструкций: 53
        // Вызовы методов: java.lang.Class.getInterfaces, java.util.Set.contains, net.java.games.util.plugins.Plugins.classImplementsAny, java.lang.Class.getSuperclass и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Class[] getImplementsAll(java.lang.Class[] arg0) {
        // Байткод инструкций: 61
        // Вызовы методов: java.util.List.size, java.util.ArrayList.<init>, java.util.HashSet.<init>, java.util.Set.add, java.util.List.iterator и другие...
        // Доступ к полям: net.java.games.util.plugins.Plugins.pluginList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean classImplementsAll(java.lang.Class arg0, java.util.Set arg1) {
        // Байткод инструкций: 62
        // Вызовы методов: java.lang.Class.getInterfaces, java.util.Set.contains, java.util.Set.remove, java.util.Set.size, net.java.games.util.plugins.Plugins.classImplementsAll и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Class[] getExtends(java.lang.Class arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: java.util.List.size, java.util.ArrayList.<init>, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: net.java.games.util.plugins.Plugins.pluginList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean classExtends(java.lang.Class arg0, java.lang.Class arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Class.getSuperclass, net.java.games.util.plugins.Plugins.classExtends
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
