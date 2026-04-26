package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/PluralRules$FixedDecimalSamples.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class PluralRules$FixedDecimalSamples {

    // ========== ПОЛЯ ==========
    public final com.ibm.icu.text.PluralRules$SampleType sampleType;
    public final java.util.Set samples;
    public final boolean bounded;

    // ========== МЕТОДЫ ==========

    private PluralRules$FixedDecimalSamples(com.ibm.icu.text.PluralRules$SampleType arg0, java.util.Set arg1, boolean arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.text.PluralRules$FixedDecimalSamples.sampleType, com.ibm.icu.text.PluralRules$FixedDecimalSamples.samples, com.ibm.icu.text.PluralRules$FixedDecimalSamples.bounded
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.ibm.icu.text.PluralRules$FixedDecimalSamples parse(java.lang.String arg0) {
        // Байткод инструкций: 164
        // Строковые константы: "integer", "decimal", "Samples must start with 'integ..." и еще 4
        // Вызовы методов: java.util.LinkedHashSet.<init>, java.lang.String.startsWith, java.lang.IllegalArgumentException.<init>, java.lang.String.substring, java.lang.String.trim и другие...
        // Доступ к полям: com.ibm.icu.text.PluralRules$SampleType.INTEGER, com.ibm.icu.text.PluralRules$SampleType.DECIMAL, com.ibm.icu.text.PluralRules.COMMA_SEPARATED, com.ibm.icu.text.PluralRules.TILDE_SEPARATED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void checkDecimal(com.ibm.icu.text.PluralRules$SampleType arg0, com.ibm.icu.text.PluralRules$FixedDecimal arg1) {
        // Байткод инструкций: 31
        // Строковые константы: "Ill-formed number range: "
        // Вызовы методов: com.ibm.icu.text.PluralRules$FixedDecimal.getVisibleDecimalDigitCount, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.ibm.icu.text.PluralRules$SampleType.INTEGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Set addSamples(java.util.Set arg0) {
        // Байткод инструкций: 48
        // Вызовы методов: java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.ibm.icu.text.PluralRules$FixedDecimal.getShiftedValue, com.ibm.icu.text.PluralRules$FixedDecimal.access$100
        // Доступ к полям: com.ibm.icu.text.PluralRules$FixedDecimalSamples.samples, com.ibm.icu.text.PluralRules$FixedDecimalRange.start, com.ibm.icu.text.PluralRules$FixedDecimalRange.end
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 55
        // Строковые константы: "@", ",", ", …"
        // Вызовы методов: java.lang.StringBuilder.<init>, com.ibm.icu.text.PluralRules$SampleType.toString, java.lang.String.toLowerCase, java.lang.StringBuilder.append, java.util.Set.iterator и другие...
        // Доступ к полям: com.ibm.icu.text.PluralRules$FixedDecimalSamples.sampleType, java.util.Locale.ENGLISH, com.ibm.icu.text.PluralRules$FixedDecimalSamples.samples, com.ibm.icu.text.PluralRules$FixedDecimalSamples.bounded
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set getSamples() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.PluralRules$FixedDecimalSamples.samples
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void getStartEndSamples(java.util.Set arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Set.add
        // Доступ к полям: com.ibm.icu.text.PluralRules$FixedDecimalSamples.samples, com.ibm.icu.text.PluralRules$FixedDecimalRange.start, com.ibm.icu.text.PluralRules$FixedDecimalRange.end
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
