package lombok.launch;

// Декомпилировано с демаппингом из: lombok/launch/PatchFixesHider$Transform.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class PatchFixesHider$Transform {

    // ========== ПОЛЯ ==========
    private static java.lang.reflect.Method TRANSFORM;
    private static java.lang.reflect.Method TRANSFORM_SWAPPED;

    // ========== МЕТОДЫ ==========

    public PatchFixesHider$Transform() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static synchronized void init(java.lang.ClassLoader arg0) {
        // Байткод инструкций: 29
        // Строковые константы: "org.eclipse.jdt.core:", "lombok.eclipse.TransformEclips...", "transform" и еще 1
        // Вызовы методов: lombok.launch.PatchFixesHider$Transform.prependClassLoader, java.lang.Object.toString, java.lang.String.contains, lombok.launch.PatchFixesHider$Transform.findJdtCoreClassLoader, lombok.launch.PatchFixesHider$Util.shadowLoadClass
        // Доступ к полям: lombok.launch.PatchFixesHider$Transform.TRANSFORM, lombok.launch.PatchFixesHider$Transform.TRANSFORM_SWAPPED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void prependClassLoader(java.lang.ClassLoader arg0) {
        // Байткод инструкций: 33
        // Строковые константы: "prependParent"
        // Вызовы методов: lombok.launch.Main.prependClassLoader, java.lang.Class.getClassLoader, java.lang.Object.getClass, lombok.permit.Permit.getMethod, lombok.permit.Permit.invoke
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.ClassLoader findJdtCoreClassLoader(java.lang.ClassLoader arg0) {
        // Байткод инструкций: 96
        // Строковые константы: "getBundle", "getBundleContext", "getBundles" и еще 2
        // Вызовы методов: java.lang.Object.getClass, lombok.permit.Permit.getMethod, lombok.permit.Permit.invoke, java.lang.Object.toString, java.lang.String.startsWith и другие...
        // Доступ к полям: java.lang.Boolean.TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void transform(java.lang.Object arg0, java.lang.Object arg1) throws java.io.IOException {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.getClassLoader, lombok.launch.PatchFixesHider$Transform.init, lombok.launch.PatchFixesHider$Util.invokeMethod
        // Доступ к полям: lombok.launch.PatchFixesHider$Transform.TRANSFORM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void transform_swapped(java.lang.Object arg0, java.lang.Object arg1) throws java.io.IOException {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.getClassLoader, lombok.launch.PatchFixesHider$Transform.init, lombok.launch.PatchFixesHider$Util.invokeMethod
        // Доступ к полям: lombok.launch.PatchFixesHider$Transform.TRANSFORM_SWAPPED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
