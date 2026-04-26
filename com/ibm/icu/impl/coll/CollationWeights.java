package com.ibm.icu.impl.coll;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/coll/CollationWeights.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class CollationWeights {

    // ========== ПОЛЯ ==========
    private int middleLength;
    private int[] minBytes;
    private int[] maxBytes;
    private com.ibm.icu.impl.coll.CollationWeights$WeightRange[] ranges;
    private int rangeIndex;
    private int rangeCount;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public CollationWeights() {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.impl.coll.CollationWeights.minBytes, com.ibm.icu.impl.coll.CollationWeights.maxBytes, com.ibm.icu.impl.coll.CollationWeights.ranges
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void initForPrimary(boolean arg0) {
        // Байткод инструкций: 59
        // Доступ к полям: com.ibm.icu.impl.coll.CollationWeights.middleLength, com.ibm.icu.impl.coll.CollationWeights.minBytes, com.ibm.icu.impl.coll.CollationWeights.maxBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void initForSecondary() {
        // Байткод инструкций: 44
        // Доступ к полям: com.ibm.icu.impl.coll.CollationWeights.middleLength, com.ibm.icu.impl.coll.CollationWeights.minBytes, com.ibm.icu.impl.coll.CollationWeights.maxBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void initForTertiary() {
        // Байткод инструкций: 44
        // Доступ к полям: com.ibm.icu.impl.coll.CollationWeights.middleLength, com.ibm.icu.impl.coll.CollationWeights.minBytes, com.ibm.icu.impl.coll.CollationWeights.maxBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean allocWeights(long arg0, long arg1, int arg2) {
        // Байткод инструкций: 77
        // Вызовы методов: com.ibm.icu.impl.coll.CollationWeights.getWeightRanges, com.ibm.icu.impl.coll.CollationWeights.allocWeightsInShortRanges, com.ibm.icu.impl.coll.CollationWeights.allocWeightsInMinLengthRanges, com.ibm.icu.impl.coll.CollationWeights.lengthenRange и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationWeights.ranges, com.ibm.icu.impl.coll.CollationWeights$WeightRange.length, com.ibm.icu.impl.coll.CollationWeights.rangeCount, com.ibm.icu.impl.coll.CollationWeights.rangeIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long nextWeight() {
        // Байткод инструкций: 55
        // Числовые константы: 4294967295
        // Вызовы методов: com.ibm.icu.impl.coll.CollationWeights.incWeight, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationWeights.rangeIndex, com.ibm.icu.impl.coll.CollationWeights.rangeCount, com.ibm.icu.impl.coll.CollationWeights.ranges, com.ibm.icu.impl.coll.CollationWeights$WeightRange.start, com.ibm.icu.impl.coll.CollationWeights$WeightRange.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static int lengthOfWeight(long arg0) {
        // Байткод инструкций: 29
        // Числовые константы: 16777215, 65535, 255
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int getWeightTrail(long arg0, int arg1) {
        // Байткод инструкций: 11
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static long setWeightTrail(long arg0, int arg1, int arg2) {
        // Байткод инструкций: 17
        // Числовые константы: 4294967040
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static int getWeightByte(long arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.coll.CollationWeights.getWeightTrail
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static long setWeightByte(long arg0, int arg1, int arg2) {
        // Байткод инструкций: 35
        // Числовые константы: 4294967295, 4294967040
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static long truncateWeight(long arg0, int arg1) {
        // Байткод инструкций: 10
        // Числовые константы: 4294967295
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static long incWeightTrail(long arg0, int arg1) {
        // Байткод инструкций: 10
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static long decWeightTrail(long arg0, int arg1) {
        // Байткод инструкций: 10
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private int countBytes(int arg0) {
        // Байткод инструкций: 12
        // Доступ к полям: com.ibm.icu.impl.coll.CollationWeights.maxBytes, com.ibm.icu.impl.coll.CollationWeights.minBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private long incWeight(long arg0, int arg1) {
        // Байткод инструкций: 38
        // Вызовы методов: com.ibm.icu.impl.coll.CollationWeights.getWeightByte, com.ibm.icu.impl.coll.CollationWeights.setWeightByte, java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.impl.coll.CollationWeights.maxBytes, com.ibm.icu.impl.coll.CollationWeights.minBytes, com.ibm.icu.impl.coll.CollationWeights.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private long incWeightByOffset(long arg0, int arg1, int arg2) {
        // Байткод инструкций: 55
        // Вызовы методов: com.ibm.icu.impl.coll.CollationWeights.getWeightByte, com.ibm.icu.impl.coll.CollationWeights.setWeightByte, com.ibm.icu.impl.coll.CollationWeights.countBytes, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationWeights.maxBytes, com.ibm.icu.impl.coll.CollationWeights.minBytes, com.ibm.icu.impl.coll.CollationWeights.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private void lengthenRange(com.ibm.icu.impl.coll.CollationWeights$WeightRange arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: com.ibm.icu.impl.coll.CollationWeights.setWeightTrail, com.ibm.icu.impl.coll.CollationWeights.countBytes
        // Доступ к полям: com.ibm.icu.impl.coll.CollationWeights$WeightRange.length, com.ibm.icu.impl.coll.CollationWeights$WeightRange.start, com.ibm.icu.impl.coll.CollationWeights.minBytes, com.ibm.icu.impl.coll.CollationWeights$WeightRange.end, com.ibm.icu.impl.coll.CollationWeights.maxBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean getWeightRanges(long arg0, long arg1) {
        // Байткод инструкций: 506
        // Числовые константы: 4278190080, 4294967295
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.impl.coll.CollationWeights.lengthOfWeight, com.ibm.icu.impl.coll.CollationWeights.truncateWeight, com.ibm.icu.impl.coll.CollationWeights$WeightRange.<init>, com.ibm.icu.impl.coll.CollationWeights.getWeightTrail и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationWeights.$assertionsDisabled, com.ibm.icu.impl.coll.CollationWeights.middleLength, com.ibm.icu.impl.coll.CollationWeights.maxBytes, com.ibm.icu.impl.coll.CollationWeights$WeightRange.start, com.ibm.icu.impl.coll.CollationWeights$WeightRange.end
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean allocWeightsInShortRanges(int arg0, int arg1) {
        // Байткод инструкций: 69
        // Вызовы методов: java.util.Arrays.sort и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationWeights.rangeCount, com.ibm.icu.impl.coll.CollationWeights.ranges, com.ibm.icu.impl.coll.CollationWeights$WeightRange.length, com.ibm.icu.impl.coll.CollationWeights$WeightRange.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean allocWeightsInMinLengthRanges(int arg0, int arg1) {
        // Байткод инструкций: 236
        // Вызовы методов: com.ibm.icu.impl.coll.CollationWeights.countBytes, java.lang.AssertionError.<init>, com.ibm.icu.impl.coll.CollationWeights.lengthenRange, com.ibm.icu.impl.coll.CollationWeights.incWeightByOffset, com.ibm.icu.impl.coll.CollationWeights$WeightRange.<init> и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.CollationWeights.rangeCount, com.ibm.icu.impl.coll.CollationWeights.ranges, com.ibm.icu.impl.coll.CollationWeights$WeightRange.length, com.ibm.icu.impl.coll.CollationWeights$WeightRange.count, com.ibm.icu.impl.coll.CollationWeights$WeightRange.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
