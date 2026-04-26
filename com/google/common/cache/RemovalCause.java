package com.google.common.cache;

// Декомпилировано с демаппингом из: com/google/common/cache/RemovalCause.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract enum RemovalCause extends java.lang.Enum {

    // ========== ПОЛЯ ==========
    public static final com.google.common.cache.RemovalCause EXPLICIT;
    public static final com.google.common.cache.RemovalCause REPLACED;
    public static final com.google.common.cache.RemovalCause COLLECTED;
    public static final com.google.common.cache.RemovalCause EXPIRED;
    public static final com.google.common.cache.RemovalCause SIZE;
    private static final com.google.common.cache.RemovalCause[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static com.google.common.cache.RemovalCause[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lcom.google.common.cache.RemovalCause;.clone
        // Доступ к полям: com.google.common.cache.RemovalCause.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.cache.RemovalCause valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private RemovalCause(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract boolean wasEvicted();

    RemovalCause(java.lang.String arg0, int arg1, com.google.common.cache.RemovalCause$1 arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.cache.RemovalCause.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
