package com.google.common.cache;

// Декомпилировано с демаппингом из: com/google/common/cache/RemovalNotification.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class RemovalNotification extends java.util.AbstractMap$SimpleImmutableEntry {

    // ========== ПОЛЯ ==========
    private final com.google.common.cache.RemovalCause cause;
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    public static com.google.common.cache.RemovalNotification create(java.lang.Object arg0, java.lang.Object arg1, com.google.common.cache.RemovalCause arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.cache.RemovalNotification.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private RemovalNotification(java.lang.Object arg0, java.lang.Object arg1, com.google.common.cache.RemovalCause arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.AbstractMap$SimpleImmutableEntry.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.cache.RemovalNotification.cause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.cache.RemovalCause getCause() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.cache.RemovalNotification.cause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean wasEvicted() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.cache.RemovalCause.wasEvicted
        // Доступ к полям: com.google.common.cache.RemovalNotification.cause
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
