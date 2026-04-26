package lombok.launch;

// Декомпилировано с демаппингом из: lombok/launch/PatchFixesHider$Util.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class PatchFixesHider$Util {

    // ========== ПОЛЯ ==========
    private static java.lang.ClassLoader shadowLoader;

    // ========== МЕТОДЫ ==========

    public PatchFixesHider$Util() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.ClassLoader getShadowLoader() {
        // Байткод инструкций: 18
        // Строковые константы: "lombok.core.LombokNode"
        // Вызовы методов: java.lang.Class.forName, java.lang.Class.getClassLoader, lombok.launch.Main.getShadowClassLoader
        // Доступ к полям: lombok.launch.PatchFixesHider$Util.shadowLoader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Class shadowLoadClass(java.lang.String arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: lombok.launch.PatchFixesHider$Util.getShadowLoader, java.lang.Class.forName, lombok.launch.PatchFixesHider$Util.sneakyThrow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.reflect.Method findMethod(java.lang.Class arg0, java.lang.String arg1, java.lang.Class[] arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Class.getDeclaredMethod, lombok.launch.PatchFixesHider$Util.sneakyThrow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.reflect.Method findMethod(java.lang.Class arg0, java.lang.String arg1, java.lang.String[] arg2) {
        // Байткод инструкций: 48
        // Строковые константы: "::"
        // Вызовы методов: java.lang.Class.getDeclaredMethods, java.lang.reflect.Method.getName, java.lang.String.equals, java.lang.reflect.Method.getParameterTypes, lombok.launch.PatchFixesHider$Util.sameTypes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.reflect.Method findMethodAnyArgs(java.lang.Class arg0, java.lang.String arg1) {
        // Байткод инструкций: 43
        // Строковые константы: "::"
        // Вызовы методов: java.lang.Class.getDeclaredMethods, java.lang.reflect.Method.getName, java.lang.String.equals, java.lang.Class.getName, java.lang.String.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object invokeMethod(java.lang.reflect.Method arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.reflect.Method.invoke, lombok.launch.PatchFixesHider$Util.sneakyThrow, java.lang.reflect.InvocationTargetException.getCause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.RuntimeException sneakyThrow(java.lang.Throwable arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "t"
        // Вызовы методов: java.lang.NullPointerException.<init>, lombok.launch.PatchFixesHider$Util.sneakyThrow0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void sneakyThrow0(java.lang.Throwable arg0) throws java.lang.Throwable {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean sameTypes(java.lang.Class[] arg0, java.lang.String[] arg1) {
        // Байткод инструкций: 32
        // Вызовы методов: java.lang.Class.getName, java.lang.String.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
