package com.google.gson.internal;

// Декомпилировано с демаппингом из: com/google/gson/internal/Primitives.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class Primitives {

    // ========== ПОЛЯ ==========
    private static final java.util.Map PRIMITIVE_TO_WRAPPER_TYPE;
    private static final java.util.Map WRAPPER_TO_PRIMITIVE_TYPE;

    // ========== МЕТОДЫ ==========

    private Primitives() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void add(java.util.Map arg0, java.util.Map arg1, java.lang.Class arg2, java.lang.Class arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Map.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean isPrimitive(java.lang.reflect.Type arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Map.containsKey
        // Доступ к полям: com.google.gson.internal.Primitives.PRIMITIVE_TO_WRAPPER_TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isWrapperType(java.lang.reflect.Type arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.gson.internal.$Gson$Preconditions.checkNotNull, java.util.Map.containsKey
        // Доступ к полям: com.google.gson.internal.Primitives.WRAPPER_TO_PRIMITIVE_TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.lang.Class wrap(java.lang.Class arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.gson.internal.$Gson$Preconditions.checkNotNull, java.util.Map.get
        // Доступ к полям: com.google.gson.internal.Primitives.PRIMITIVE_TO_WRAPPER_TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Class unwrap(java.lang.Class arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.gson.internal.$Gson$Preconditions.checkNotNull, java.util.Map.get
        // Доступ к полям: com.google.gson.internal.Primitives.WRAPPER_TO_PRIMITIVE_TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
