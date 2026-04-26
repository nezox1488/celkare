package com.ibm.icu.impl.number;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/number/MutablePatternModifier.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class MutablePatternModifier implements com.ibm.icu.impl.number.Modifier, com.ibm.icu.impl.number.AffixUtils$SymbolProvider, com.ibm.icu.impl.number.MicroPropsGenerator {

    // ========== ПОЛЯ ==========
    final boolean isStrong;
    com.ibm.icu.impl.number.AffixPatternProvider patternInfo;
    com.ibm.icu.text.NumberFormat$Field field;
    com.ibm.icu.number.NumberFormatter$SignDisplay signDisplay;
    boolean perMilleReplacesPercent;
    com.ibm.icu.text.DecimalFormatSymbols symbols;
    com.ibm.icu.number.NumberFormatter$UnitWidth unitWidth;
    com.ibm.icu.util.Currency currency;
    com.ibm.icu.text.PluralRules rules;
    int signum;
    com.ibm.icu.impl.StandardPlural plural;
    com.ibm.icu.impl.number.MicroPropsGenerator parent;
    java.lang.StringBuilder currentAffix;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public MutablePatternModifier(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.impl.number.MutablePatternModifier.isStrong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setPatternInfo(com.ibm.icu.impl.number.AffixPatternProvider arg0, com.ibm.icu.text.NumberFormat$Field arg1) {
        // Байткод инструкций: 7
        // Доступ к полям: com.ibm.icu.impl.number.MutablePatternModifier.patternInfo, com.ibm.icu.impl.number.MutablePatternModifier.field
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setPatternAttributes(com.ibm.icu.number.NumberFormatter$SignDisplay arg0, boolean arg1) {
        // Байткод инструкций: 7
        // Доступ к полям: com.ibm.icu.impl.number.MutablePatternModifier.signDisplay, com.ibm.icu.impl.number.MutablePatternModifier.perMilleReplacesPercent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setSymbols(com.ibm.icu.text.DecimalFormatSymbols arg0, com.ibm.icu.util.Currency arg1, com.ibm.icu.number.NumberFormatter$UnitWidth arg2, com.ibm.icu.text.PluralRules arg3) {
        // Байткод инструкций: 30
        // Вызовы методов: com.ibm.icu.impl.number.MutablePatternModifier.needsPlurals, java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.impl.number.MutablePatternModifier.$assertionsDisabled, com.ibm.icu.impl.number.MutablePatternModifier.symbols, com.ibm.icu.impl.number.MutablePatternModifier.currency, com.ibm.icu.impl.number.MutablePatternModifier.unitWidth, com.ibm.icu.impl.number.MutablePatternModifier.rules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setNumberProperties(int arg0, com.ibm.icu.impl.StandardPlural arg1) {
        // Байткод инструкций: 24
        // Вызовы методов: com.ibm.icu.impl.number.MutablePatternModifier.needsPlurals, java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.impl.number.MutablePatternModifier.$assertionsDisabled, com.ibm.icu.impl.number.MutablePatternModifier.signum, com.ibm.icu.impl.number.MutablePatternModifier.plural
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean needsPlurals() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.number.AffixPatternProvider.containsSymbolType
        // Доступ к полям: com.ibm.icu.impl.number.MutablePatternModifier.patternInfo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.ibm.icu.impl.number.MutablePatternModifier$ImmutablePatternModifier createImmutable() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.number.MutablePatternModifier.createImmutableAndChain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.number.MutablePatternModifier$ImmutablePatternModifier createImmutableAndChain(com.ibm.icu.impl.number.MicroPropsGenerator arg0) {
        // Байткод инструкций: 116
        // Вызовы методов: com.ibm.icu.impl.FormattedStringBuilder.<init>, com.ibm.icu.impl.number.MutablePatternModifier.needsPlurals, com.ibm.icu.impl.number.AdoptingModifierStore.<init>, java.util.List.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: com.ibm.icu.impl.StandardPlural.VALUES, com.ibm.icu.impl.number.MutablePatternModifier.rules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.ibm.icu.impl.number.ConstantMultiFieldModifier createConstantModifier(com.ibm.icu.impl.FormattedStringBuilder arg0, com.ibm.icu.impl.FormattedStringBuilder arg1) {
        // Байткод инструкций: 53
        // Вызовы методов: com.ibm.icu.impl.FormattedStringBuilder.clear, com.ibm.icu.impl.number.MutablePatternModifier.insertPrefix, com.ibm.icu.impl.number.MutablePatternModifier.insertSuffix, com.ibm.icu.impl.number.AffixPatternProvider.hasCurrencySign, com.ibm.icu.impl.number.AffixPatternProvider.hasBody и другие...
        // Доступ к полям: com.ibm.icu.impl.number.MutablePatternModifier.patternInfo, com.ibm.icu.impl.number.MutablePatternModifier.isStrong, com.ibm.icu.impl.number.MutablePatternModifier.symbols
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.number.MicroPropsGenerator addToChain(com.ibm.icu.impl.number.MicroPropsGenerator arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.number.MutablePatternModifier.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.number.MicroProps processQuantity(com.ibm.icu.impl.number.DecimalQuantity arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: com.ibm.icu.impl.number.MicroPropsGenerator.processQuantity, com.ibm.icu.impl.number.MutablePatternModifier.needsPlurals, com.ibm.icu.impl.number.RoundingUtils.getPluralSafe, com.ibm.icu.impl.number.DecimalQuantity.signum, com.ibm.icu.impl.number.MutablePatternModifier.setNumberProperties
        // Доступ к полям: com.ibm.icu.impl.number.MutablePatternModifier.parent, com.ibm.icu.impl.number.MicroProps.rounder, com.ibm.icu.impl.number.MutablePatternModifier.rules, com.ibm.icu.impl.number.MicroProps.modMiddle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int apply(com.ibm.icu.impl.FormattedStringBuilder arg0, int arg1, int arg2) {
        // Байткод инструкций: 51
        // Строковые константы: ""
        // Вызовы методов: com.ibm.icu.impl.number.MutablePatternModifier.insertPrefix, com.ibm.icu.impl.number.MutablePatternModifier.insertSuffix, com.ibm.icu.impl.number.AffixPatternProvider.hasBody, com.ibm.icu.impl.FormattedStringBuilder.splice, com.ibm.icu.impl.number.CurrencySpacingEnabledModifier.applyCurrencySpacing и другие...
        // Доступ к полям: com.ibm.icu.impl.number.MutablePatternModifier.patternInfo, com.ibm.icu.impl.number.MutablePatternModifier.symbols
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getPrefixLength() {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.impl.number.MutablePatternModifier.prepareAffix, com.ibm.icu.impl.number.AffixUtils.unescapedCount
        // Доступ к полям: com.ibm.icu.impl.number.MutablePatternModifier.currentAffix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getCodePointCount() {
        // Байткод инструкций: 22
        // Вызовы методов: com.ibm.icu.impl.number.MutablePatternModifier.prepareAffix, com.ibm.icu.impl.number.AffixUtils.unescapedCount
        // Доступ к полям: com.ibm.icu.impl.number.MutablePatternModifier.currentAffix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isStrong() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.number.MutablePatternModifier.isStrong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsField(java.text.Format$Field arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.impl.number.MutablePatternModifier.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.ibm.icu.impl.number.Modifier$Parameters getParameters() {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.impl.number.MutablePatternModifier.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean semanticallyEquivalent(com.ibm.icu.impl.number.Modifier arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.impl.number.MutablePatternModifier.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private int insertPrefix(com.ibm.icu.impl.FormattedStringBuilder arg0, int arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.impl.number.MutablePatternModifier.prepareAffix, com.ibm.icu.impl.number.AffixUtils.unescape
        // Доступ к полям: com.ibm.icu.impl.number.MutablePatternModifier.currentAffix, com.ibm.icu.impl.number.MutablePatternModifier.field
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int insertSuffix(com.ibm.icu.impl.FormattedStringBuilder arg0, int arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.impl.number.MutablePatternModifier.prepareAffix, com.ibm.icu.impl.number.AffixUtils.unescape
        // Доступ к полям: com.ibm.icu.impl.number.MutablePatternModifier.currentAffix, com.ibm.icu.impl.number.MutablePatternModifier.field
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void prepareAffix(boolean arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.StringBuilder.<init>, com.ibm.icu.impl.number.PatternStringUtils.patternInfoToStringBuilder
        // Доступ к полям: com.ibm.icu.impl.number.MutablePatternModifier.currentAffix, com.ibm.icu.impl.number.MutablePatternModifier.patternInfo, com.ibm.icu.impl.number.MutablePatternModifier.signum, com.ibm.icu.impl.number.MutablePatternModifier.signDisplay, com.ibm.icu.impl.number.MutablePatternModifier.plural
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.CharSequence getSymbol(int arg0) {
        // Байткод инструкций: 104
        // Строковые константы: "", "?"
        // Вызовы методов: com.ibm.icu.text.DecimalFormatSymbols.getMinusSignString, com.ibm.icu.text.DecimalFormatSymbols.getPlusSignString, com.ibm.icu.text.DecimalFormatSymbols.getPercentString, com.ibm.icu.text.DecimalFormatSymbols.getPerMillString, com.ibm.icu.util.Currency.getCurrencyCode и другие...
        // Доступ к полям: com.ibm.icu.impl.number.MutablePatternModifier.symbols, com.ibm.icu.impl.number.MutablePatternModifier.unitWidth, com.ibm.icu.number.NumberFormatter$UnitWidth.ISO_CODE, com.ibm.icu.impl.number.MutablePatternModifier.currency, com.ibm.icu.number.NumberFormatter$UnitWidth.HIDDEN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
