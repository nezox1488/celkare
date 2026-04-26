package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/DiscreteDomain$BigIntegerDomain.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class DiscreteDomain$BigIntegerDomain extends com.google.common.collect.DiscreteDomain implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final com.google.common.collect.DiscreteDomain$BigIntegerDomain INSTANCE;
    private static final java.math.BigInteger MIN_LONG;
    private static final java.math.BigInteger MAX_LONG;
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    private DiscreteDomain$BigIntegerDomain() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.DiscreteDomain.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.math.BigInteger next(java.math.BigInteger arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.math.BigInteger.add
        // Доступ к полям: java.math.BigInteger.ONE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.math.BigInteger previous(java.math.BigInteger arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.math.BigInteger.subtract
        // Доступ к полям: java.math.BigInteger.ONE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long distance(java.math.BigInteger arg0, java.math.BigInteger arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.math.BigInteger.subtract, java.math.BigInteger.max, java.math.BigInteger.min, java.math.BigInteger.longValue
        // Доступ к полям: com.google.common.collect.DiscreteDomain$BigIntegerDomain.MIN_LONG, com.google.common.collect.DiscreteDomain$BigIntegerDomain.MAX_LONG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private java.lang.Object readResolve() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.collect.DiscreteDomain$BigIntegerDomain.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "DiscreteDomain.bigIntegers()"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long distance(java.lang.Comparable arg0, java.lang.Comparable arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.DiscreteDomain$BigIntegerDomain.distance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.Comparable previous(java.lang.Comparable arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.DiscreteDomain$BigIntegerDomain.previous
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Comparable next(java.lang.Comparable arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.DiscreteDomain$BigIntegerDomain.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.DiscreteDomain$BigIntegerDomain access$200() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.collect.DiscreteDomain$BigIntegerDomain.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
