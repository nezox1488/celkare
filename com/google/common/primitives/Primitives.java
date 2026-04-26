package com.google.common.primitives;

// Декомпилировано с демаппингом из: com/google/common/primitives/Primitives.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Primitives {

    // ========== ПОЛЯ ==========
    private static final java.util.Map PRIMITIVE_TO_WRAPPER_TYPE;
    private static final java.util.Map WRAPPER_TO_PRIMITIVE_TYPE;

    // ========== МЕТОДЫ ==========

    private Primitives() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void add(java.util.Map arg0, java.util.Map arg1, java.lang.Class arg2, java.lang.Class arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Map.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.util.Set allPrimitiveTypes() {
        // Байткод инструкций: 3
        // Вызовы методов: java.util.Map.keySet
        // Доступ к полям: com.google.common.primitives.Primitives.PRIMITIVE_TO_WRAPPER_TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Set allWrapperTypes() {
        // Байткод инструкций: 3
        // Вызовы методов: java.util.Map.keySet
        // Доступ к полям: com.google.common.primitives.Primitives.WRAPPER_TO_PRIMITIVE_TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean isWrapperType(java.lang.Class arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.Map.containsKey
        // Доступ к полям: com.google.common.primitives.Primitives.WRAPPER_TO_PRIMITIVE_TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.lang.Class wrap(java.lang.Class arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.Map.get
        // Доступ к полям: com.google.common.primitives.Primitives.PRIMITIVE_TO_WRAPPER_TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Class unwrap(java.lang.Class arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.Map.get
        // Доступ к полям: com.google.common.primitives.Primitives.WRAPPER_TO_PRIMITIVE_TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
