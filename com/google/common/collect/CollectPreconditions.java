package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/CollectPreconditions.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class CollectPreconditions {

    // ========== МЕТОДЫ ==========

    CollectPreconditions() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void checkEntryNotNull(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 33
        // Строковые константы: "null key in entry: null=", "null value in entry: ", "=null"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.NullPointerException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static int checkNonnegative(int arg0, java.lang.String arg1) {
        // Байткод инструкций: 19
        // Строковые константы: " cannot be negative but was: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static long checkNonnegative(long arg0, java.lang.String arg1) {
        // Байткод инструкций: 21
        // Строковые константы: " cannot be negative but was: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static void checkPositive(int arg0, java.lang.String arg1) {
        // Байткод инструкций: 18
        // Строковые константы: " must be positive but was: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void checkRemove(boolean arg0) {
        // Байткод инструкций: 4
        // Строковые константы: "no calls to next() since the l..."
        // Вызовы методов: com.google.common.base.Preconditions.checkState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
