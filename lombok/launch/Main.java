package lombok.launch;

// Декомпилировано с демаппингом из: lombok/launch/Main.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class Main {

    // ========== ПОЛЯ ==========
    private static lombok.launch.ShadowClassLoader classLoader;

    // ========== МЕТОДЫ ==========

    Main() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static synchronized java.lang.ClassLoader getShadowClassLoader() {
        // Байткод инструкций: 23
        // Строковые константы: "lombok", "lombok.patcher.Symbols"
        // Вызовы методов: java.lang.Class.getClassLoader, java.util.Arrays.asList, lombok.launch.ShadowClassLoader.<init>
        // Доступ к полям: lombok.launch.Main.classLoader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static synchronized void prependClassLoader(java.lang.ClassLoader arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: lombok.launch.Main.getShadowClassLoader, lombok.launch.ShadowClassLoader.prependParent
        // Доступ к полям: lombok.launch.Main.classLoader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void main(java.lang.String[] arg0) throws java.lang.Throwable {
        // Байткод инструкций: 34
        // Строковые константы: "lombok.core.Main", "main"
        // Вызовы методов: lombok.launch.Main.getShadowClassLoader, java.lang.ClassLoader.loadClass, java.lang.Class.getMethod, java.lang.reflect.Method.invoke, java.lang.reflect.InvocationTargetException.getCause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
