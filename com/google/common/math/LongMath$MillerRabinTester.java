package com.google.common.math;

// Декомпилировано с демаппингом из: com/google/common/math/LongMath$MillerRabinTester.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract enum LongMath$MillerRabinTester extends java.lang.Enum {

    // ========== ПОЛЯ ==========
    public static final com.google.common.math.LongMath$MillerRabinTester SMALL;
    public static final com.google.common.math.LongMath$MillerRabinTester LARGE;
    private static final com.google.common.math.LongMath$MillerRabinTester[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static com.google.common.math.LongMath$MillerRabinTester[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lcom.google.common.math.LongMath$MillerRabinTester;.clone
        // Доступ к полям: com.google.common.math.LongMath$MillerRabinTester.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.math.LongMath$MillerRabinTester valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private LongMath$MillerRabinTester(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean test(long arg0, long arg1) {
        // Байткод инструкций: 13
        // Числовые константы: 3037000499
        // Вызовы методов: com.google.common.math.LongMath$MillerRabinTester.testWitness
        // Доступ к полям: com.google.common.math.LongMath$MillerRabinTester.SMALL, com.google.common.math.LongMath$MillerRabinTester.LARGE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    abstract long mulMod(long arg0, long arg1, long arg2);

    abstract long squareMod(long arg0, long arg1);

    private long powMod(long arg0, long arg1, long arg2) {
        // Байткод инструкций: 33
        // Вызовы методов: com.google.common.math.LongMath$MillerRabinTester.mulMod, com.google.common.math.LongMath$MillerRabinTester.squareMod
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private boolean testWitness(long arg0, long arg1) {
        // Байткод инструкций: 60
        // Вызовы методов: java.lang.Long.numberOfTrailingZeros, com.google.common.math.LongMath$MillerRabinTester.powMod, com.google.common.math.LongMath$MillerRabinTester.squareMod и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    LongMath$MillerRabinTester(java.lang.String arg0, int arg1, com.google.common.math.LongMath$1 arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.math.LongMath$MillerRabinTester.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
