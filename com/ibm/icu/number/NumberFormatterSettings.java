package com.ibm.icu.number;

// Декомпилировано с демаппингом из: com/ibm/icu/number/NumberFormatterSettings.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class NumberFormatterSettings {

    // ========== ПОЛЯ ==========
    static final int KEY_MACROS = 0;
    static final int KEY_LOCALE = 1;
    static final int KEY_NOTATION = 2;
    static final int KEY_UNIT = 3;
    static final int KEY_PRECISION = 4;
    static final int KEY_ROUNDING_MODE = 5;
    static final int KEY_GROUPING = 6;
    static final int KEY_PADDER = 7;
    static final int KEY_INTEGER = 8;
    static final int KEY_SYMBOLS = 9;
    static final int KEY_UNIT_WIDTH = 10;
    static final int KEY_SIGN = 11;
    static final int KEY_DECIMAL = 12;
    static final int KEY_SCALE = 13;
    static final int KEY_THRESHOLD = 14;
    static final int KEY_PER_UNIT = 15;
    static final int KEY_MAX = 16;
    private final com.ibm.icu.number.NumberFormatterSettings parent;
    private final int key;
    private final java.lang.Object value;
    private volatile com.ibm.icu.impl.number.MacroProps resolvedMacros;

    // ========== МЕТОДЫ ==========

    NumberFormatterSettings(com.ibm.icu.number.NumberFormatterSettings arg0, int arg1, java.lang.Object arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.number.NumberFormatterSettings.parent, com.ibm.icu.number.NumberFormatterSettings.key, com.ibm.icu.number.NumberFormatterSettings.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.number.NumberFormatterSettings notation(com.ibm.icu.number.Notation arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.number.NumberFormatterSettings.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.number.NumberFormatterSettings unit(com.ibm.icu.util.MeasureUnit arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.number.NumberFormatterSettings.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.number.NumberFormatterSettings perUnit(com.ibm.icu.util.MeasureUnit arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.number.NumberFormatterSettings.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.number.NumberFormatterSettings precision(com.ibm.icu.number.Precision arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.number.NumberFormatterSettings.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.number.NumberFormatterSettings roundingMode(java.math.RoundingMode arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.number.NumberFormatterSettings.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.number.NumberFormatterSettings grouping(com.ibm.icu.number.NumberFormatter$GroupingStrategy arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.number.NumberFormatterSettings.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.number.NumberFormatterSettings integerWidth(com.ibm.icu.number.IntegerWidth arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.number.NumberFormatterSettings.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.number.NumberFormatterSettings symbols(com.ibm.icu.text.DecimalFormatSymbols arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.text.DecimalFormatSymbols.clone, com.ibm.icu.number.NumberFormatterSettings.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.number.NumberFormatterSettings symbols(com.ibm.icu.text.NumberingSystem arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.number.NumberFormatterSettings.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.number.NumberFormatterSettings unitWidth(com.ibm.icu.number.NumberFormatter$UnitWidth arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.number.NumberFormatterSettings.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.number.NumberFormatterSettings sign(com.ibm.icu.number.NumberFormatter$SignDisplay arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.number.NumberFormatterSettings.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.number.NumberFormatterSettings decimal(com.ibm.icu.number.NumberFormatter$DecimalSeparatorDisplay arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.number.NumberFormatterSettings.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.number.NumberFormatterSettings scale(com.ibm.icu.number.Scale arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.number.NumberFormatterSettings.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.number.NumberFormatterSettings macros(com.ibm.icu.impl.number.MacroProps arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.number.NumberFormatterSettings.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.number.NumberFormatterSettings padding(com.ibm.icu.impl.number.Padder arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.number.NumberFormatterSettings.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.number.NumberFormatterSettings threshold(java.lang.Long arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.number.NumberFormatterSettings.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toSkeleton() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.number.NumberFormatterSettings.resolve, com.ibm.icu.number.NumberSkeletonImpl.generate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    abstract com.ibm.icu.number.NumberFormatterSettings create(int arg0, java.lang.Object arg1);

    com.ibm.icu.impl.number.MacroProps resolve() {
        // Байткод инструкций: 199
        // Строковые константы: "Unknown key: "
        // Вызовы методов: com.ibm.icu.impl.number.MacroProps.<init>, com.ibm.icu.impl.number.MacroProps.fallback, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.ibm.icu.number.NumberFormatterSettings.resolvedMacros, com.ibm.icu.number.NumberFormatterSettings.key, com.ibm.icu.number.NumberFormatterSettings.value, com.ibm.icu.impl.number.MacroProps.loc, com.ibm.icu.impl.number.MacroProps.notation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.number.NumberFormatterSettings.resolve, com.ibm.icu.impl.number.MacroProps.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: com.ibm.icu.number.NumberFormatterSettings.resolve, com.ibm.icu.impl.number.MacroProps.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
