package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/PluralSamples.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class PluralSamples {

    // ========== ПОЛЯ ==========
    private com.ibm.icu.text.PluralRules pluralRules;
    private final java.util.Map _keySamplesMap;
    public final java.util.Map _keyLimitedMap;
    private final java.util.Map _keyFractionSamplesMap;
    private final java.util.Set _fractionSamples;
    private static final int[] TENS;
    private static final int LIMIT_FRACTION_SAMPLES = 3;

    // ========== МЕТОДЫ ==========

    public PluralSamples(com.ibm.icu.text.PluralRules arg0) {
        // Байткод инструкций: 349
        // Строковые константы: "Failed to find sample for each...", "\n	", "\n	"
        // Числовые константы: 2.0, 1000000.0, 10.0, 2, 0.1 и еще 1
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.text.PluralRules.getKeywords, java.util.HashMap.<init>, java.util.Set.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: com.ibm.icu.text.PluralSamples.pluralRules, com.ibm.icu.text.PluralSamples._keyLimitedMap, java.lang.System.out, com.ibm.icu.text.PluralSamples._keySamplesMap, com.ibm.icu.text.PluralSamples._keyFractionSamplesMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int addSimpleSamples(com.ibm.icu.text.PluralRules arg0, int arg1, java.util.Map arg2, int arg3, double arg4) {
        // Байткод инструкций: 54
        // Вызовы методов: com.ibm.icu.text.PluralRules.select, java.util.Map.get, java.lang.Boolean.booleanValue, java.util.ArrayList.<init>, java.util.Map.put и другие...
        // Доступ к полям: com.ibm.icu.text.PluralSamples._keyLimitedMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void addRelation(java.util.Map arg0, java.lang.String arg1, com.ibm.icu.text.PluralRules$FixedDecimal arg2) {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.Map.get, java.util.HashSet.<init>, java.util.Map.put, java.util.Set.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean addIfNotPresent(double arg0, java.util.Set arg1, java.util.Map arg2) {
        // Байткод инструкций: 44
        // Строковые константы: "other", "other", "other"
        // Вызовы методов: com.ibm.icu.text.PluralRules$FixedDecimal.<init>, com.ibm.icu.text.PluralRules.select, java.util.Map.containsKey, java.lang.String.equals, com.ibm.icu.text.PluralSamples.addRelation
        // Доступ к полям: com.ibm.icu.text.PluralSamples.pluralRules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private java.util.Set fractions(java.util.Set arg0) {
        // Байткод инструкций: 166
        // Строковые константы: "."
        // Вызовы методов: java.util.HashSet.<init>, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.Integer.valueOf и другие...
        // Доступ к полям: com.ibm.icu.text.PluralRules$FixedDecimal.integerValue, com.ibm.icu.text.PluralSamples.pluralRules, com.ibm.icu.text.PluralSamples.TENS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Integer getDifferentCategory(java.util.List arg0, java.lang.String arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: java.util.List.size, java.util.List.get, java.lang.Integer.intValue, com.ibm.icu.text.PluralRules.select, java.lang.String.equals
        // Доступ к полям: com.ibm.icu.text.PluralSamples.pluralRules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.PluralRules$KeywordStatus getStatus(java.lang.String arg0, int arg1, java.util.Set arg2, com.ibm.icu.util.Output arg3) {
        // Байткод инструкций: 108
        // Вызовы методов: com.ibm.icu.text.PluralRules.getKeywords, java.util.Set.contains, com.ibm.icu.text.PluralRules.getAllKeywordValues, java.util.Collection.size, java.util.Collections.emptySet и другие...
        // Доступ к полям: com.ibm.icu.util.Output.value, com.ibm.icu.text.PluralSamples.pluralRules, com.ibm.icu.text.PluralRules$KeywordStatus.INVALID, com.ibm.icu.text.PluralRules$KeywordStatus.UNBOUNDED, com.ibm.icu.text.PluralRules$KeywordStatus.UNIQUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Map getKeySamplesMap() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.PluralSamples._keySamplesMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Map getKeyFractionSamplesMap() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.PluralSamples._keyFractionSamplesMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Set getFractionSamples() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.PluralSamples._fractionSamples
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Collection getAllKeywordValues(java.lang.String arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: com.ibm.icu.text.PluralRules.getKeywords, java.util.Set.contains, java.util.Collections.emptyList, com.ibm.icu.text.PluralSamples.getKeySamplesMap, java.util.Map.get
        // Доступ к полям: com.ibm.icu.text.PluralSamples.pluralRules, com.ibm.icu.text.PluralSamples._keyLimitedMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
