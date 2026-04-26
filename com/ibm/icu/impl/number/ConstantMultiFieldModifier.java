package com.ibm.icu.impl.number;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/number/ConstantMultiFieldModifier.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class ConstantMultiFieldModifier implements com.ibm.icu.impl.number.Modifier {

    // ========== ПОЛЯ ==========
    protected final char[] prefixChars;
    protected final char[] suffixChars;
    protected final java.text.Format$Field[] prefixFields;
    protected final java.text.Format$Field[] suffixFields;
    private final boolean overwrite;
    private final boolean strong;
    private final com.ibm.icu.impl.number.Modifier$Parameters parameters;

    // ========== МЕТОДЫ ==========

    public ConstantMultiFieldModifier(com.ibm.icu.impl.FormattedStringBuilder arg0, com.ibm.icu.impl.FormattedStringBuilder arg1, boolean arg2, boolean arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.impl.number.ConstantMultiFieldModifier.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ConstantMultiFieldModifier(com.ibm.icu.impl.FormattedStringBuilder arg0, com.ibm.icu.impl.FormattedStringBuilder arg1, boolean arg2, boolean arg3, com.ibm.icu.impl.number.Modifier$Parameters arg4) {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.impl.FormattedStringBuilder.toCharArray, com.ibm.icu.impl.FormattedStringBuilder.toFieldArray
        // Доступ к полям: com.ibm.icu.impl.number.ConstantMultiFieldModifier.prefixChars, com.ibm.icu.impl.number.ConstantMultiFieldModifier.suffixChars, com.ibm.icu.impl.number.ConstantMultiFieldModifier.prefixFields, com.ibm.icu.impl.number.ConstantMultiFieldModifier.suffixFields, com.ibm.icu.impl.number.ConstantMultiFieldModifier.overwrite
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int apply(com.ibm.icu.impl.FormattedStringBuilder arg0, int arg1, int arg2) {
        // Байткод инструкций: 41
        // Строковые константы: ""
        // Вызовы методов: com.ibm.icu.impl.FormattedStringBuilder.insert, com.ibm.icu.impl.FormattedStringBuilder.splice
        // Доступ к полям: com.ibm.icu.impl.number.ConstantMultiFieldModifier.prefixChars, com.ibm.icu.impl.number.ConstantMultiFieldModifier.prefixFields, com.ibm.icu.impl.number.ConstantMultiFieldModifier.overwrite, com.ibm.icu.impl.number.ConstantMultiFieldModifier.suffixChars, com.ibm.icu.impl.number.ConstantMultiFieldModifier.suffixFields
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getPrefixLength() {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.impl.number.ConstantMultiFieldModifier.prefixChars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getCodePointCount() {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Character.codePointCount
        // Доступ к полям: com.ibm.icu.impl.number.ConstantMultiFieldModifier.prefixChars, com.ibm.icu.impl.number.ConstantMultiFieldModifier.suffixChars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isStrong() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.number.ConstantMultiFieldModifier.strong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsField(java.text.Format$Field arg0) {
        // Байткод инструкций: 42
        // Доступ к полям: com.ibm.icu.impl.number.ConstantMultiFieldModifier.prefixFields, com.ibm.icu.impl.number.ConstantMultiFieldModifier.suffixFields
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.ibm.icu.impl.number.Modifier$Parameters getParameters() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.number.ConstantMultiFieldModifier.parameters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean semanticallyEquivalent(com.ibm.icu.impl.number.Modifier arg0) {
        // Байткод инструкций: 65
        // Вызовы методов: java.util.Arrays.equals и другие...
        // Доступ к полям: com.ibm.icu.impl.number.ConstantMultiFieldModifier.parameters, com.ibm.icu.impl.number.Modifier$Parameters.obj, com.ibm.icu.impl.number.ConstantMultiFieldModifier.prefixChars, com.ibm.icu.impl.number.ConstantMultiFieldModifier.prefixFields, com.ibm.icu.impl.number.ConstantMultiFieldModifier.suffixChars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 33
        // Строковые константы: "<ConstantMultiFieldModifier pr..."
        // Вызовы методов: com.ibm.icu.impl.FormattedStringBuilder.<init>, com.ibm.icu.impl.number.ConstantMultiFieldModifier.apply, com.ibm.icu.impl.number.ConstantMultiFieldModifier.getPrefixLength, com.ibm.icu.impl.FormattedStringBuilder.subSequence, com.ibm.icu.impl.FormattedStringBuilder.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
