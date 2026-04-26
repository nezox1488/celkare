package com.ibm.icu.impl.number;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/number/ConstantAffixModifier.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class ConstantAffixModifier implements com.ibm.icu.impl.number.Modifier {

    // ========== ПОЛЯ ==========
    public static final com.ibm.icu.impl.number.ConstantAffixModifier EMPTY;
    private final java.lang.String prefix;
    private final java.lang.String suffix;
    private final java.text.Format$Field field;
    private final boolean strong;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public ConstantAffixModifier(java.lang.String arg0, java.lang.String arg1, java.text.Format$Field arg2, boolean arg3) {
        // Байткод инструкций: 27
        // Строковые константы: "", ""
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.impl.number.ConstantAffixModifier.prefix, com.ibm.icu.impl.number.ConstantAffixModifier.suffix, com.ibm.icu.impl.number.ConstantAffixModifier.field, com.ibm.icu.impl.number.ConstantAffixModifier.strong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ConstantAffixModifier() {
        // Байткод инструкций: 15
        // Строковые константы: "", ""
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.impl.number.ConstantAffixModifier.prefix, com.ibm.icu.impl.number.ConstantAffixModifier.suffix, com.ibm.icu.impl.number.ConstantAffixModifier.field, com.ibm.icu.impl.number.ConstantAffixModifier.strong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int apply(com.ibm.icu.impl.FormattedStringBuilder arg0, int arg1, int arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: com.ibm.icu.impl.FormattedStringBuilder.insert
        // Доступ к полям: com.ibm.icu.impl.number.ConstantAffixModifier.suffix, com.ibm.icu.impl.number.ConstantAffixModifier.field, com.ibm.icu.impl.number.ConstantAffixModifier.prefix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getPrefixLength() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.String.length
        // Доступ к полям: com.ibm.icu.impl.number.ConstantAffixModifier.prefix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getCodePointCount() {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.String.length, java.lang.String.codePointCount
        // Доступ к полям: com.ibm.icu.impl.number.ConstantAffixModifier.prefix, com.ibm.icu.impl.number.ConstantAffixModifier.suffix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isStrong() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.number.ConstantAffixModifier.strong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsField(java.text.Format$Field arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.impl.number.ConstantAffixModifier.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.ibm.icu.impl.number.Modifier$Parameters getParameters() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean semanticallyEquivalent(com.ibm.icu.impl.number.Modifier arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: java.lang.String.equals
        // Доступ к полям: com.ibm.icu.impl.number.ConstantAffixModifier.prefix, com.ibm.icu.impl.number.ConstantAffixModifier.suffix, com.ibm.icu.impl.number.ConstantAffixModifier.field, com.ibm.icu.impl.number.ConstantAffixModifier.strong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 15
        // Строковые константы: "<ConstantAffixModifier prefix:..."
        // Вызовы методов: java.lang.String.format
        // Доступ к полям: com.ibm.icu.impl.number.ConstantAffixModifier.prefix, com.ibm.icu.impl.number.ConstantAffixModifier.suffix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
