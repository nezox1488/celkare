package com.google.common.base;

// Декомпилировано с демаппингом из: com/google/common/base/CommonPattern.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class CommonPattern {

    // ========== МЕТОДЫ ==========

    CommonPattern() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract com.google.common.base.CommonMatcher matcher(java.lang.CharSequence arg0);

    abstract java.lang.String pattern();

    abstract int flags();

    public abstract java.lang.String toString();

    public abstract int hashCode();

    public abstract boolean equals(java.lang.Object arg0);

}
