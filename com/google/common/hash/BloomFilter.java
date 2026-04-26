package com.google.common.hash;

// Декомпилировано с демаппингом из: com/google/common/hash/BloomFilter.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class BloomFilter implements com.google.common.base.Predicate, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private final com.google.common.hash.BloomFilterStrategies$BitArray bits;
    private final int numHashFunctions;
    private final com.google.common.hash.Funnel funnel;
    private final com.google.common.hash.BloomFilter$Strategy strategy;

    // ========== МЕТОДЫ ==========

    private BloomFilter(com.google.common.hash.BloomFilterStrategies$BitArray arg0, int arg1, com.google.common.hash.Funnel arg2, com.google.common.hash.BloomFilter$Strategy arg3) {
        // Байткод инструкций: 42
        // Строковые константы: "numHashFunctions (%s) must be ...", "numHashFunctions (%s) must be ..."
        // Вызовы методов: java.lang.Object.<init>, com.google.common.base.Preconditions.checkArgument, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.hash.BloomFilter.bits, com.google.common.hash.BloomFilter.numHashFunctions, com.google.common.hash.BloomFilter.funnel, com.google.common.hash.BloomFilter.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.hash.BloomFilter copy() {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.hash.BloomFilterStrategies$BitArray.copy, com.google.common.hash.BloomFilter.<init>
        // Доступ к полям: com.google.common.hash.BloomFilter.bits, com.google.common.hash.BloomFilter.numHashFunctions, com.google.common.hash.BloomFilter.funnel, com.google.common.hash.BloomFilter.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean mightContain(java.lang.Object arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.hash.BloomFilter$Strategy.mightContain
        // Доступ к полям: com.google.common.hash.BloomFilter.strategy, com.google.common.hash.BloomFilter.funnel, com.google.common.hash.BloomFilter.numHashFunctions, com.google.common.hash.BloomFilter.bits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean apply(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.hash.BloomFilter.mightContain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean put(java.lang.Object arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.hash.BloomFilter$Strategy.put
        // Доступ к полям: com.google.common.hash.BloomFilter.strategy, com.google.common.hash.BloomFilter.funnel, com.google.common.hash.BloomFilter.numHashFunctions, com.google.common.hash.BloomFilter.bits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public double expectedFpp() {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.hash.BloomFilterStrategies$BitArray.bitCount, com.google.common.hash.BloomFilter.bitSize, java.lang.Math.pow
        // Доступ к полям: com.google.common.hash.BloomFilter.bits, com.google.common.hash.BloomFilter.numHashFunctions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    long bitSize() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.hash.BloomFilterStrategies$BitArray.bitSize
        // Доступ к полям: com.google.common.hash.BloomFilter.bits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean isCompatible(com.google.common.hash.BloomFilter arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.hash.BloomFilter.bitSize, java.lang.Object.equals
        // Доступ к полям: com.google.common.hash.BloomFilter.numHashFunctions, com.google.common.hash.BloomFilter.strategy, com.google.common.hash.BloomFilter.funnel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void putAll(com.google.common.hash.BloomFilter arg0) {
        // Байткод инструкций: 74
        // Строковые константы: "Cannot combine a BloomFilter w...", "BloomFilters must have the sam...", "BloomFilters must have the sam..." и еще 2
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.base.Preconditions.checkArgument, com.google.common.hash.BloomFilter.bitSize, java.lang.Object.equals, com.google.common.hash.BloomFilterStrategies$BitArray.putAll и другие...
        // Доступ к полям: com.google.common.hash.BloomFilter.numHashFunctions, com.google.common.hash.BloomFilter.strategy, com.google.common.hash.BloomFilter.funnel, com.google.common.hash.BloomFilter.bits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: java.lang.Object.equals, com.google.common.hash.BloomFilterStrategies$BitArray.equals
        // Доступ к полям: com.google.common.hash.BloomFilter.numHashFunctions, com.google.common.hash.BloomFilter.funnel, com.google.common.hash.BloomFilter.bits, com.google.common.hash.BloomFilter.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Integer.valueOf, com.google.common.base.Objects.hashCode
        // Доступ к полям: com.google.common.hash.BloomFilter.numHashFunctions, com.google.common.hash.BloomFilter.funnel, com.google.common.hash.BloomFilter.strategy, com.google.common.hash.BloomFilter.bits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static com.google.common.hash.BloomFilter create(com.google.common.hash.Funnel arg0, int arg1, double arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.hash.BloomFilter.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.hash.BloomFilter create(com.google.common.hash.Funnel arg0, long arg1, double arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.hash.BloomFilter.create
        // Доступ к полям: com.google.common.hash.BloomFilterStrategies.MURMUR128_MITZ_64
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.hash.BloomFilter create(com.google.common.hash.Funnel arg0, long arg1, double arg2, com.google.common.hash.BloomFilter$Strategy arg3) {
        // Байткод инструкций: 89
        // Строковые константы: "Expected insertions (%s) must ...", "False positive probability (%s...", "False positive probability (%s..." и еще 2
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.base.Preconditions.checkArgument, java.lang.Double.valueOf, com.google.common.hash.BloomFilter.optimalNumOfBits, com.google.common.hash.BloomFilter.optimalNumOfHashFunctions и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.hash.BloomFilter create(com.google.common.hash.Funnel arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.hash.BloomFilter.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.hash.BloomFilter create(com.google.common.hash.Funnel arg0, long arg1) {
        // Байткод инструкций: 5
        // Числовые константы: 0.03
        // Вызовы методов: com.google.common.hash.BloomFilter.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int optimalNumOfHashFunctions(long arg0, long arg1) {
        // Байткод инструкций: 13
        // Числовые константы: 2.0
        // Вызовы методов: java.lang.Math.log, java.lang.Math.round, java.lang.Math.max
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static long optimalNumOfBits(long arg0, double arg1) {
        // Байткод инструкций: 21
        // Числовые константы: 4.9E-324, 2.0, 2.0
        // Вызовы методов: java.lang.Math.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private java.lang.Object writeReplace() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.hash.BloomFilter$SerialForm.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void writeTo(java.io.OutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 48
        // Вызовы методов: java.io.DataOutputStream.<init>, com.google.common.hash.BloomFilter$Strategy.ordinal, com.google.common.primitives.SignedBytes.checkedCast, java.io.DataOutputStream.writeByte, com.google.common.primitives.UnsignedBytes.checkedCast
        // Доступ к полям: com.google.common.hash.BloomFilter.strategy, com.google.common.hash.BloomFilter.numHashFunctions, com.google.common.hash.BloomFilter.bits, com.google.common.hash.BloomFilterStrategies$BitArray.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.google.common.hash.BloomFilter readFrom(java.io.InputStream arg0, com.google.common.hash.Funnel arg1) throws java.io.IOException {
        // Байткод инструкций: 89
        // Строковые константы: "InputStream", "Funnel", "Unable to deserialize BloomFil..." и еще 2
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.io.DataInputStream.<init>, java.io.DataInputStream.readByte, com.google.common.primitives.UnsignedBytes.toInt, java.io.DataInputStream.readInt и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.hash.BloomFilterStrategies$BitArray access$000(com.google.common.hash.BloomFilter arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.hash.BloomFilter.bits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$100(com.google.common.hash.BloomFilter arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.hash.BloomFilter.numHashFunctions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static com.google.common.hash.Funnel access$200(com.google.common.hash.BloomFilter arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.hash.BloomFilter.funnel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.hash.BloomFilter$Strategy access$300(com.google.common.hash.BloomFilter arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.hash.BloomFilter.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    BloomFilter(com.google.common.hash.BloomFilterStrategies$BitArray arg0, int arg1, com.google.common.hash.Funnel arg2, com.google.common.hash.BloomFilter$Strategy arg3, com.google.common.hash.BloomFilter$1 arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.hash.BloomFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
