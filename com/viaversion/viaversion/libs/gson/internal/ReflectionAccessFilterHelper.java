package com.viaversion.viaversion.libs.gson.internal;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/gson/internal/ReflectionAccessFilterHelper.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class ReflectionAccessFilterHelper {

    // ========== МЕТОДЫ ==========

    private ReflectionAccessFilterHelper() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean isJavaType(java.lang.Class arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Class.getName, com.viaversion.viaversion.libs.gson.internal.ReflectionAccessFilterHelper.isJavaType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isJavaType(java.lang.String arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "java.", "javax."
        // Вызовы методов: java.lang.String.startsWith
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isAndroidType(java.lang.Class arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Class.getName, com.viaversion.viaversion.libs.gson.internal.ReflectionAccessFilterHelper.isAndroidType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isAndroidType(java.lang.String arg0) {
        // Байткод инструкций: 18
        // Строковые константы: "android.", "androidx."
        // Вызовы методов: java.lang.String.startsWith, com.viaversion.viaversion.libs.gson.internal.ReflectionAccessFilterHelper.isJavaType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isAnyPlatformType(java.lang.Class arg0) {
        // Байткод инструкций: 25
        // Строковые константы: "kotlin.", "kotlinx.", "scala."
        // Вызовы методов: java.lang.Class.getName, com.viaversion.viaversion.libs.gson.internal.ReflectionAccessFilterHelper.isAndroidType, java.lang.String.startsWith
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static com.viaversion.viaversion.libs.gson.ReflectionAccessFilter$FilterResult getFilterResult(java.util.List arg0, java.lang.Class arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.viaversion.viaversion.libs.gson.ReflectionAccessFilter.check
        // Доступ к полям: com.viaversion.viaversion.libs.gson.ReflectionAccessFilter$FilterResult.INDECISIVE, com.viaversion.viaversion.libs.gson.ReflectionAccessFilter$FilterResult.ALLOW
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean canAccess(java.lang.reflect.AccessibleObject arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.ReflectionAccessFilterHelper$AccessChecker.canAccess
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.ReflectionAccessFilterHelper$AccessChecker.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
