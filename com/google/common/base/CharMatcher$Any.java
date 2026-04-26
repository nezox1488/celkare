package com.google.common.base;

// Декомпилировано с демаппингом из: com/google/common/base/CharMatcher$Any.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class CharMatcher$Any extends com.google.common.base.CharMatcher$NamedFastMatcher {

    // ========== ПОЛЯ ==========
    static final com.google.common.base.CharMatcher$Any INSTANCE;

    // ========== МЕТОДЫ ==========

    private CharMatcher$Any() {
        // Байткод инструкций: 4
        // Строковые константы: "CharMatcher.any()"
        // Вызовы методов: com.google.common.base.CharMatcher$NamedFastMatcher.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean matches(char arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int indexIn(java.lang.CharSequence arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.CharSequence.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int indexIn(java.lang.CharSequence arg0, int arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.CharSequence.length, com.google.common.base.Preconditions.checkPositionIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int lastIndexIn(java.lang.CharSequence arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.CharSequence.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean matchesAllOf(java.lang.CharSequence arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean matchesNoneOf(java.lang.CharSequence arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.CharSequence.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String removeFrom(java.lang.CharSequence arg0) {
        // Байткод инструкций: 5
        // Строковые константы: ""
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String replaceFrom(java.lang.CharSequence arg0, char arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.CharSequence.length, java.util.Arrays.fill, java.lang.String.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String replaceFrom(java.lang.CharSequence arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.CharSequence.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String collapseFrom(java.lang.CharSequence arg0, char arg1) {
        // Байткод инструкций: 10
        // Строковые константы: ""
        // Вызовы методов: java.lang.CharSequence.length, java.lang.String.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String trimFrom(java.lang.CharSequence arg0) {
        // Байткод инструкций: 5
        // Строковые константы: ""
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int countIn(java.lang.CharSequence arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.CharSequence.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.google.common.base.CharMatcher and(com.google.common.base.CharMatcher arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.base.CharMatcher method4(com.google.common.base.CharMatcher arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.base.CharMatcher negate() {
        // Байткод инструкций: 2
        // Вызовы методов: com.google.common.base.CharMatcher$Any.none
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.function.Predicate negate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.base.CharMatcher$Any.negate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
