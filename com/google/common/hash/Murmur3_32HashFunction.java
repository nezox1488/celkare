package com.google.common.hash;

// Декомпилировано с демаппингом из: com/google/common/hash/Murmur3_32HashFunction.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Murmur3_32HashFunction extends com.google.common.hash.AbstractStreamingHashFunction implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final int C1 = -862048943;
    private static final int C2 = 461845907;
    private final int seed;
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    Murmur3_32HashFunction(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.hash.AbstractStreamingHashFunction.<init>
        // Доступ к полям: com.google.common.hash.Murmur3_32HashFunction.seed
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
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.hash.Murmur3_32HashFunction$Murmur3_32Hasher.<init>
        // Доступ к полям: com.google.common.hash.Murmur3_32HashFunction.seed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 12
        // Строковые константы: "Hashing.murmur3_32(", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.google.common.hash.Murmur3_32HashFunction.seed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 20
        // Доступ к полям: com.google.common.hash.Murmur3_32HashFunction.seed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Object.getClass, java.lang.Object.hashCode
        // Доступ к полям: com.google.common.hash.Murmur3_32HashFunction.seed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.google.common.hash.HashCode hashInt(int arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.hash.Murmur3_32HashFunction.mixK1, com.google.common.hash.Murmur3_32HashFunction.mixH1, com.google.common.hash.Murmur3_32HashFunction.fmix
        // Доступ к полям: com.google.common.hash.Murmur3_32HashFunction.seed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.hash.HashCode hashLong(long arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: com.google.common.hash.Murmur3_32HashFunction.mixK1, com.google.common.hash.Murmur3_32HashFunction.mixH1, com.google.common.hash.Murmur3_32HashFunction.fmix
        // Доступ к полям: com.google.common.hash.Murmur3_32HashFunction.seed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.hash.HashCode hashUnencodedChars(java.lang.CharSequence arg0) {
        // Байткод инструкций: 60
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.charAt, com.google.common.hash.Murmur3_32HashFunction.mixK1, com.google.common.hash.Murmur3_32HashFunction.mixH1, com.google.common.hash.Murmur3_32HashFunction.fmix и другие...
        // Доступ к полям: com.google.common.hash.Murmur3_32HashFunction.seed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static int mixK1(int arg0) {
        // Байткод инструкций: 14
        // Числовые константы: -862048943, 461845907
        // Вызовы методов: java.lang.Integer.rotateLeft
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int mixH1(int arg0, int arg1) {
        // Байткод инструкций: 16
        // Числовые константы: -430675100
        // Вызовы методов: java.lang.Integer.rotateLeft
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static com.google.common.hash.HashCode fmix(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Числовые константы: -2048144789, -1028477387
        // Вызовы методов: com.google.common.hash.HashCode.fromInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$000(int arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.hash.Murmur3_32HashFunction.mixK1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$100(int arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.hash.Murmur3_32HashFunction.mixH1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static com.google.common.hash.HashCode access$200(int arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.hash.Murmur3_32HashFunction.fmix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
