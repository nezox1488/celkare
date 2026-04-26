package com.ibm.icu.impl.number;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/number/SimpleModifier.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class SimpleModifier implements com.ibm.icu.impl.number.Modifier {

    // ========== ПОЛЯ ==========
    private final java.lang.String compiledPattern;
    private final java.text.Format$Field field;
    private final boolean strong;
    private final int prefixLength;
    private final int suffixOffset;
    private final int suffixLength;
    private final com.ibm.icu.impl.number.Modifier$Parameters parameters;
    private static final int ARG_NUM_LIMIT = 256;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public SimpleModifier(java.lang.String arg0, java.text.Format$Field arg1, boolean arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.number.SimpleModifier.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SimpleModifier(java.lang.String arg0, java.text.Format$Field arg1, boolean arg2, com.ibm.icu.impl.number.Modifier$Parameters arg3) {
        // Байткод инструкций: 115
        // Вызовы методов: java.lang.Object.<init>, java.lang.AssertionError.<init>, com.ibm.icu.impl.SimpleFormatterImpl.getArgumentLimit, java.lang.String.charAt, java.lang.String.length и другие...
        // Доступ к полям: com.ibm.icu.impl.number.SimpleModifier.$assertionsDisabled, com.ibm.icu.impl.number.SimpleModifier.compiledPattern, com.ibm.icu.impl.number.SimpleModifier.field, com.ibm.icu.impl.number.SimpleModifier.strong, com.ibm.icu.impl.number.SimpleModifier.parameters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int apply(com.ibm.icu.impl.FormattedStringBuilder arg0, int arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.number.SimpleModifier.formatAsPrefixSuffix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getPrefixLength() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.number.SimpleModifier.prefixLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getCodePointCount() {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.Character.codePointCount
        // Доступ к полям: com.ibm.icu.impl.number.SimpleModifier.prefixLength, com.ibm.icu.impl.number.SimpleModifier.compiledPattern, com.ibm.icu.impl.number.SimpleModifier.suffixLength, com.ibm.icu.impl.number.SimpleModifier.suffixOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isStrong() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.number.SimpleModifier.strong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsField(java.text.Format$Field arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.impl.number.SimpleModifier.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.ibm.icu.impl.number.Modifier$Parameters getParameters() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.number.SimpleModifier.parameters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean semanticallyEquivalent(com.ibm.icu.impl.number.Modifier arg0) {
        // Байткод инструкций: 47
        // Вызовы методов: java.lang.String.equals
        // Доступ к полям: com.ibm.icu.impl.number.SimpleModifier.parameters, com.ibm.icu.impl.number.Modifier$Parameters.obj, com.ibm.icu.impl.number.SimpleModifier.compiledPattern, com.ibm.icu.impl.number.SimpleModifier.field, com.ibm.icu.impl.number.SimpleModifier.strong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int formatAsPrefixSuffix(com.ibm.icu.impl.FormattedStringBuilder arg0, int arg1, int arg2) {
        // Байткод инструкций: 68
        // Вызовы методов: com.ibm.icu.impl.FormattedStringBuilder.splice, com.ibm.icu.impl.FormattedStringBuilder.insert и другие...
        // Доступ к полям: com.ibm.icu.impl.number.SimpleModifier.suffixOffset, com.ibm.icu.impl.number.SimpleModifier.compiledPattern, com.ibm.icu.impl.number.SimpleModifier.prefixLength, com.ibm.icu.impl.number.SimpleModifier.field, com.ibm.icu.impl.number.SimpleModifier.suffixLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void formatTwoArgPattern(java.lang.String arg0, com.ibm.icu.impl.FormattedStringBuilder arg1, int arg2, com.ibm.icu.impl.number.range.PrefixInfixSuffixLengthHelper arg3, java.text.Format$Field arg4) {
        // Байткод инструкций: 127
        // Вызовы методов: com.ibm.icu.impl.SimpleFormatterImpl.getArgumentLimit, com.ibm.icu.util.ICUException.<init>, java.lang.String.charAt, com.ibm.icu.impl.FormattedStringBuilder.insert, java.lang.String.length и другие...
        // Доступ к полям: com.ibm.icu.impl.number.range.PrefixInfixSuffixLengthHelper.lengthPrefix, com.ibm.icu.impl.number.range.PrefixInfixSuffixLengthHelper.lengthInfix, com.ibm.icu.impl.number.range.PrefixInfixSuffixLengthHelper.lengthSuffix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
