package com.ibm.icu.impl.number;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/number/CompactData.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class CompactData implements com.ibm.icu.impl.number.MultiplierProducer {

    // ========== ПОЛЯ ==========
    private static final java.lang.String USE_FALLBACK = "<USE FALLBACK>";
    private final java.lang.String[] patterns;
    private final byte[] multipliers;
    private byte largestMagnitude;
    private boolean isEmpty;
    private static final int COMPACT_MAX_DIGITS = 15;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public CompactData() {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.impl.StandardPlural.COUNT, com.ibm.icu.impl.number.CompactData.patterns, com.ibm.icu.impl.number.CompactData.multipliers, com.ibm.icu.impl.number.CompactData.largestMagnitude, com.ibm.icu.impl.number.CompactData.isEmpty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void populate(com.ibm.icu.util.ULocale arg0, java.lang.String arg1, com.ibm.icu.text.CompactDecimalFormat$CompactStyle arg2, com.ibm.icu.impl.number.CompactData$CompactType arg3) {
        // Байткод инструкций: 114
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b", "latn", "latn" и еще 2
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.impl.number.CompactData$CompactDataSink.<init>, com.ibm.icu.util.UResourceBundle.getBundleInstance, java.lang.String.equals, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: com.ibm.icu.impl.number.CompactData.$assertionsDisabled, com.ibm.icu.impl.number.CompactData.isEmpty, com.ibm.icu.text.CompactDecimalFormat$CompactStyle.SHORT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void getResourceBundleKey(java.lang.String arg0, com.ibm.icu.text.CompactDecimalFormat$CompactStyle arg1, com.ibm.icu.impl.number.CompactData$CompactType arg2, java.lang.StringBuilder arg3) {
        // Байткод инструкций: 34
        // Строковые константы: "NumberElements/", "/patternsShort", "/patternsLong" и еще 2
        // Вызовы методов: java.lang.StringBuilder.setLength, java.lang.StringBuilder.append
        // Доступ к полям: com.ibm.icu.text.CompactDecimalFormat$CompactStyle.SHORT, com.ibm.icu.impl.number.CompactData$CompactType.DECIMAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void populate(java.util.Map arg0) {
        // Байткод инструкций: 94
        // Вызовы методов: java.lang.AssertionError.<init>, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: com.ibm.icu.impl.number.CompactData.$assertionsDisabled, com.ibm.icu.impl.number.CompactData.isEmpty, com.ibm.icu.impl.number.CompactData.patterns, com.ibm.icu.impl.number.CompactData.multipliers, com.ibm.icu.impl.number.CompactData.largestMagnitude
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getMultiplier(int arg0) {
        // Байткод инструкций: 18
        // Доступ к полям: com.ibm.icu.impl.number.CompactData.largestMagnitude, com.ibm.icu.impl.number.CompactData.multipliers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getPattern(int arg0, com.ibm.icu.impl.StandardPlural arg1) {
        // Байткод инструкций: 41
        // Строковые константы: "<USE FALLBACK>"
        // Вызовы методов: com.ibm.icu.impl.number.CompactData.getIndex
        // Доступ к полям: com.ibm.icu.impl.number.CompactData.largestMagnitude, com.ibm.icu.impl.number.CompactData.patterns, com.ibm.icu.impl.StandardPlural.OTHER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void getUniquePatterns(java.util.Set arg0) {
        // Байткод инструкций: 25
        // Строковые константы: "<USE FALLBACK>"
        // Вызовы методов: java.util.Set.isEmpty, java.lang.AssertionError.<init>, java.util.Arrays.asList, java.util.Set.addAll, java.util.Set.remove
        // Доступ к полям: com.ibm.icu.impl.number.CompactData.$assertionsDisabled, com.ibm.icu.impl.number.CompactData.patterns
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final int getIndex(int arg0, com.ibm.icu.impl.StandardPlural arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.StandardPlural.ordinal
        // Доступ к полям: com.ibm.icu.impl.StandardPlural.COUNT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static final int countZeros(java.lang.String arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static byte[] access$000(com.ibm.icu.impl.number.CompactData arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.number.CompactData.multipliers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String[] access$100(com.ibm.icu.impl.number.CompactData arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.number.CompactData.patterns
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$200(int arg0, com.ibm.icu.impl.StandardPlural arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.number.CompactData.getIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$300(java.lang.String arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.number.CompactData.countZeros
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static byte access$400(com.ibm.icu.impl.number.CompactData arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.number.CompactData.largestMagnitude
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static byte access$402(com.ibm.icu.impl.number.CompactData arg0, byte arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.number.CompactData.largestMagnitude
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static boolean access$502(com.ibm.icu.impl.number.CompactData arg0, boolean arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.number.CompactData.isEmpty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
