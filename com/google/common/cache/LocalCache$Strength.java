package com.google.common.cache;

// Декомпилировано с демаппингом из: com/google/common/cache/LocalCache$Strength.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract enum LocalCache$Strength extends java.lang.Enum {

    // ========== ПОЛЯ ==========
    public static final com.google.common.cache.LocalCache$Strength STRONG;
    public static final com.google.common.cache.LocalCache$Strength SOFT;
    public static final com.google.common.cache.LocalCache$Strength WEAK;
    private static final com.google.common.cache.LocalCache$Strength[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static com.google.common.cache.LocalCache$Strength[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lcom.google.common.cache.LocalCache$Strength;.clone
        // Доступ к полям: com.google.common.cache.LocalCache$Strength.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.cache.LocalCache$Strength valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private LocalCache$Strength(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract com.google.common.cache.LocalCache$ValueReference referenceValue(com.google.common.cache.LocalCache$Segment arg0, com.google.common.cache.LocalCache$ReferenceEntry arg1, java.lang.Object arg2, int arg3);

    abstract com.google.common.base.Equivalence defaultEquivalence();

    LocalCache$Strength(java.lang.String arg0, int arg1, com.google.common.cache.LocalCache$1 arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.cache.LocalCache$Strength.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
