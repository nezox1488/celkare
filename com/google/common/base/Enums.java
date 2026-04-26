package com.google.common.base;

// Декомпилировано с демаппингом из: com/google/common/base/Enums.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Enums {

    // ========== ПОЛЯ ==========
    private static final java.util.Map enumConstantCache;

    // ========== МЕТОДЫ ==========

    private Enums() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.reflect.Field getField(java.lang.Enum arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Enum.getDeclaringClass, java.lang.Enum.name, java.lang.Class.getDeclaredField, java.lang.AssertionError.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.Optional getIfPresent(java.lang.Class arg0, java.lang.String arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.base.Platform.getEnumIfPresent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Map populateCache(java.lang.Class arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: java.util.HashMap.<init>, java.util.EnumSet.allOf, java.util.EnumSet.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: com.google.common.base.Enums.enumConstantCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.Map getEnumConstants(java.lang.Class arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: java.util.Map.get, com.google.common.base.Enums.populateCache
        // Доступ к полям: com.google.common.base.Enums.enumConstantCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.Converter stringConverter(java.lang.Class arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.base.Enums$StringConverter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
