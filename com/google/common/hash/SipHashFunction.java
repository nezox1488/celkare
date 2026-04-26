package com.google.common.hash;

// Декомпилировано с демаппингом из: com/google/common/hash/SipHashFunction.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class SipHashFunction extends com.google.common.hash.AbstractStreamingHashFunction implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private final int field10;
    private final int field34;
    private final long field39;
    private final long field40;
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    SipHashFunction(int arg0, int arg1, long arg2, long arg3) {
        // Байткод инструкций: 35
        // Строковые константы: "The number of SipRound iterati...", "The number of SipRound iterati..."
        // Вызовы методов: com.google.common.hash.AbstractStreamingHashFunction.<init>, com.google.common.base.Preconditions.checkArgument
        // Доступ к полям: com.google.common.hash.SipHashFunction.c, com.google.common.hash.SipHashFunction.d, com.google.common.hash.SipHashFunction.k0, com.google.common.hash.SipHashFunction.k1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int bits() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.google.common.hash.Hasher newHasher() {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.hash.SipHashFunction$SipHasher.<init>
        // Доступ к полям: com.google.common.hash.SipHashFunction.c, com.google.common.hash.SipHashFunction.d, com.google.common.hash.SipHashFunction.k0, com.google.common.hash.SipHashFunction.k1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 27
        // Строковые константы: "Hashing.sipHash", "", "(" и еще 2
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.google.common.hash.SipHashFunction.c, com.google.common.hash.SipHashFunction.d, com.google.common.hash.SipHashFunction.k0, com.google.common.hash.SipHashFunction.k1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 37
        // Доступ к полям: com.google.common.hash.SipHashFunction.c, com.google.common.hash.SipHashFunction.d, com.google.common.hash.SipHashFunction.k0, com.google.common.hash.SipHashFunction.k1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.getClass, java.lang.Object.hashCode
        // Доступ к полям: com.google.common.hash.SipHashFunction.c, com.google.common.hash.SipHashFunction.d, com.google.common.hash.SipHashFunction.k0, com.google.common.hash.SipHashFunction.k1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
