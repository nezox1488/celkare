package com.ibm.icu.number;

// Декомпилировано с демаппингом из: com/ibm/icu/number/NumberSkeletonImpl.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class NumberSkeletonImpl {

    // ========== ПОЛЯ ==========
    static final com.ibm.icu.number.NumberSkeletonImpl$StemEnum[] STEM_ENUM_VALUES;
    static final java.lang.String SERIALIZED_STEM_TRIE;
    private static final com.ibm.icu.impl.CacheBase cache;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    NumberSkeletonImpl() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.lang.String buildStemTrie() {
        // Байткод инструкций: 291
        // Строковые константы: "compact-short", "compact-long", "scientific" и еще 44
        // Вызовы методов: com.ibm.icu.util.CharsTrieBuilder.<init>, com.ibm.icu.number.NumberSkeletonImpl$StemEnum.ordinal, com.ibm.icu.util.CharsTrieBuilder.add, com.ibm.icu.util.CharsTrieBuilder.buildCharSequence, java.lang.CharSequence.toString и другие...
        // Доступ к полям: com.ibm.icu.number.NumberSkeletonImpl$StemEnum.STEM_COMPACT_SHORT, com.ibm.icu.number.NumberSkeletonImpl$StemEnum.STEM_COMPACT_LONG, com.ibm.icu.number.NumberSkeletonImpl$StemEnum.STEM_SCIENTIFIC, com.ibm.icu.number.NumberSkeletonImpl$StemEnum.STEM_ENGINEERING, com.ibm.icu.number.NumberSkeletonImpl$StemEnum.STEM_NOTATION_SIMPLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.number.UnlocalizedNumberFormatter getOrCreate(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.CacheBase.getInstance
        // Доступ к полям: com.ibm.icu.number.NumberSkeletonImpl.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.number.UnlocalizedNumberFormatter create(java.lang.String arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.number.NumberSkeletonImpl.parseSkeleton, com.ibm.icu.number.NumberFormatter.with, com.ibm.icu.number.UnlocalizedNumberFormatter.macros
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String generate(com.ibm.icu.impl.number.MacroProps arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.StringBuilder.<init>, com.ibm.icu.number.NumberSkeletonImpl.generateSkeleton, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.ibm.icu.impl.number.MacroProps parseSkeleton(java.lang.String arg0) {
        // Байткод инструкций: 174
        // Строковые константы: " ", "Unexpected separator character", "Unexpected option separator" и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.ibm.icu.impl.number.MacroProps.<init>, com.ibm.icu.impl.StringSegment.<init> и другие...
        // Доступ к полям: com.ibm.icu.number.NumberSkeletonImpl.SERIALIZED_STEM_TRIE, com.ibm.icu.number.NumberSkeletonImpl$ParseState.STATE_NULL, com.ibm.icu.number.NumberSkeletonImpl$2.$SwitchMap$com$ibm$icu$number$NumberSkeletonImpl$ParseState, com.ibm.icu.number.NumberSkeletonImpl.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.ibm.icu.number.NumberSkeletonImpl$ParseState parseStem(com.ibm.icu.impl.StringSegment arg0, com.ibm.icu.util.CharsTrie arg1, com.ibm.icu.impl.number.MacroProps arg2) {
        // Байткод инструкций: 221
        // Строковые константы: "Unknown stem"
        // Вызовы методов: com.ibm.icu.impl.StringSegment.charAt, com.ibm.icu.number.NumberSkeletonImpl.checkNull, com.ibm.icu.number.NumberSkeletonImpl$BlueprintHelpers.access$000, com.ibm.icu.number.NumberSkeletonImpl$BlueprintHelpers.access$100, com.ibm.icu.util.CharsTrie.current и другие...
        // Доступ к полям: com.ibm.icu.impl.number.MacroProps.precision, com.ibm.icu.number.NumberSkeletonImpl$ParseState.STATE_FRACTION_PRECISION, com.ibm.icu.number.NumberSkeletonImpl$ParseState.STATE_NULL, com.ibm.icu.util.BytesTrie$Result.INTERMEDIATE_VALUE, com.ibm.icu.util.BytesTrie$Result.FINAL_VALUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.ibm.icu.number.NumberSkeletonImpl$ParseState parseOption(com.ibm.icu.number.NumberSkeletonImpl$ParseState arg0, com.ibm.icu.impl.StringSegment arg1, com.ibm.icu.impl.number.MacroProps arg2) {
        // Байткод инструкций: 87
        // Строковые константы: "Invalid option"
        // Вызовы методов: com.ibm.icu.number.NumberSkeletonImpl$ParseState.ordinal, com.ibm.icu.number.NumberSkeletonImpl$BlueprintHelpers.access$1000, com.ibm.icu.number.NumberSkeletonImpl$BlueprintHelpers.access$1100, com.ibm.icu.number.NumberSkeletonImpl$BlueprintHelpers.access$1200, com.ibm.icu.number.NumberSkeletonImpl$BlueprintHelpers.access$1300 и другие...
        // Доступ к полям: com.ibm.icu.number.NumberSkeletonImpl$2.$SwitchMap$com$ibm$icu$number$NumberSkeletonImpl$ParseState, com.ibm.icu.number.NumberSkeletonImpl$ParseState.STATE_NULL, com.ibm.icu.number.NumberSkeletonImpl$ParseState.STATE_SCIENTIFIC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void generateSkeleton(com.ibm.icu.impl.number.MacroProps arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 182
        // Строковые константы: "Cannot generate number skeleto...", "Cannot generate number skeleto...", "Cannot generate number skeleto..."
        // Вызовы методов: com.ibm.icu.number.NumberSkeletonImpl$GeneratorHelpers.access$2000, java.lang.StringBuilder.append, com.ibm.icu.number.NumberSkeletonImpl$GeneratorHelpers.access$2100, com.ibm.icu.number.NumberSkeletonImpl$GeneratorHelpers.access$2200, com.ibm.icu.number.NumberSkeletonImpl$GeneratorHelpers.access$2300 и другие...
        // Доступ к полям: com.ibm.icu.impl.number.MacroProps.notation, com.ibm.icu.impl.number.MacroProps.unit, com.ibm.icu.impl.number.MacroProps.perUnit, com.ibm.icu.impl.number.MacroProps.precision, com.ibm.icu.impl.number.MacroProps.roundingMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void checkNull(java.lang.Object arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 10
        // Строковые константы: "Duplicated setting"
        // Вызовы методов: com.ibm.icu.number.SkeletonSyntaxException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void appendMultiple(java.lang.StringBuilder arg0, int arg1, int arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.StringBuilder.appendCodePoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$3200(java.lang.StringBuilder arg0, int arg1, int arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.number.NumberSkeletonImpl.appendMultiple
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
