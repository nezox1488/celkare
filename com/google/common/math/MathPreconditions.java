package com.google.common.math;

// Декомпилировано с демаппингом из: com/google/common/math/MathPreconditions.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class MathPreconditions {

    // ========== МЕТОДЫ ==========

    static int checkPositive(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 21
        // Строковые константы: " (", ") must be > 0"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static long checkPositive(java.lang.String arg0, long arg1) {
        // Байткод инструкций: 23
        // Строковые константы: " (", ") must be > 0"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static java.math.BigInteger checkPositive(java.lang.String arg0, java.math.BigInteger arg1) {
        // Байткод инструкций: 22
        // Строковые константы: " (", ") must be > 0"
        // Вызовы методов: java.math.BigInteger.signum, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int checkNonNegative(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 21
        // Строковые константы: " (", ") must be >= 0"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static long checkNonNegative(java.lang.String arg0, long arg1) {
        // Байткод инструкций: 23
        // Строковые константы: " (", ") must be >= 0"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static java.math.BigInteger checkNonNegative(java.lang.String arg0, java.math.BigInteger arg1) {
        // Байткод инструкций: 22
        // Строковые константы: " (", ") must be >= 0"
        // Вызовы методов: java.math.BigInteger.signum, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static double checkNonNegative(java.lang.String arg0, double arg1) {
        // Байткод инструкций: 23
        // Строковые константы: " (", ") must be >= 0"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    static void checkRoundingUnnecessary(boolean arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "mode was UNNECESSARY, but roun..."
        // Вызовы методов: java.lang.ArithmeticException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void checkInRange(boolean arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "not in range"
        // Вызовы методов: java.lang.ArithmeticException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void checkNoOverflow(boolean arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "overflow"
        // Вызовы методов: java.lang.ArithmeticException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private MathPreconditions() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
