package com.viaversion.viaversion.libs.gson.internal.reflect;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/gson/internal/reflect/ReflectionHelper.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class ReflectionHelper {

    // ========== ПОЛЯ ==========
    private static final com.viaversion.viaversion.libs.gson.internal.reflect.ReflectionHelper$RecordHelper RECORD_HELPER;

    // ========== МЕТОДЫ ==========

    private ReflectionHelper() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void makeAccessible(java.lang.reflect.AccessibleObject arg0) throws com.viaversion.viaversion.libs.gson.JsonIOException {
        // Байткод инструкций: 29
        // Строковые константы: "Failed making ", " accessible; either increase i..."
        // Вызовы методов: java.lang.reflect.AccessibleObject.setAccessible, com.viaversion.viaversion.libs.gson.internal.reflect.ReflectionHelper.getAccessibleObjectDescription, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String getAccessibleObjectDescription(java.lang.reflect.AccessibleObject arg0, boolean arg1) {
        // Байткод инструкций: 116
        // Строковые константы: "field '", "#", "'" и еще 6
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.reflect.Field.getDeclaringClass, java.lang.Class.getName, java.lang.reflect.Field.getName и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String constructorToString(java.lang.reflect.Constructor arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.reflect.Constructor.getDeclaringClass, java.lang.Class.getName, java.lang.StringBuilder.<init>, com.viaversion.viaversion.libs.gson.internal.reflect.ReflectionHelper.appendExecutableParameters, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void appendExecutableParameters(java.lang.reflect.AccessibleObject arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 46
        // Строковые константы: ", "
        // Вызовы методов: java.lang.StringBuilder.append, java.lang.reflect.Method.getParameterTypes, java.lang.reflect.Constructor.getParameterTypes, java.lang.Class.getSimpleName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String tryMakeAccessible(java.lang.reflect.Constructor arg0) {
        // Байткод инструкций: 24
        // Строковые константы: "Failed making constructor '", "' accessible; either increase ..."
        // Вызовы методов: java.lang.reflect.Constructor.setAccessible, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.viaversion.viaversion.libs.gson.internal.reflect.ReflectionHelper.constructorToString, java.lang.Exception.getMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean isRecord(java.lang.Class arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.reflect.ReflectionHelper$RecordHelper.isRecord
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.reflect.ReflectionHelper.RECORD_HELPER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.lang.String[] getRecordComponentNames(java.lang.Class arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.reflect.ReflectionHelper$RecordHelper.getRecordComponentNames
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.reflect.ReflectionHelper.RECORD_HELPER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.reflect.Method getAccessor(java.lang.Class arg0, java.lang.reflect.Field arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.reflect.ReflectionHelper$RecordHelper.getAccessor
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.reflect.ReflectionHelper.RECORD_HELPER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.reflect.Constructor getCanonicalRecordConstructor(java.lang.Class arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.reflect.ReflectionHelper$RecordHelper.getCanonicalRecordConstructor
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.reflect.ReflectionHelper.RECORD_HELPER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.RuntimeException createExceptionForUnexpectedIllegalAccess(java.lang.IllegalAccessException arg0) {
        // Байткод инструкций: 6
        // Строковые константы: "Unexpected IllegalAccessExcept..."
        // Вызовы методов: java.lang.RuntimeException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.RuntimeException createExceptionForRecordReflectionException(java.lang.ReflectiveOperationException arg0) {
        // Байткод инструкций: 6
        // Строковые константы: "Unexpected ReflectiveOperation..."
        // Вызовы методов: java.lang.RuntimeException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.RuntimeException access$300(java.lang.ReflectiveOperationException arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.reflect.ReflectionHelper.createExceptionForRecordReflectionException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
