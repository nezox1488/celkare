package com.ibm.icu.impl.number;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/number/Padder.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class Padder {

    // ========== ПОЛЯ ==========
    public static final java.lang.String FALLBACK_PADDING_STRING = " ";
    public static final com.ibm.icu.impl.number.Padder NONE;
    java.lang.String paddingString;
    int targetWidth;
    com.ibm.icu.impl.number.Padder$PadPosition position;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public Padder(java.lang.String arg0, int arg1, com.ibm.icu.impl.number.Padder$PadPosition arg2) {
        // Байткод инструкций: 24
        // Строковые константы: " "
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.impl.number.Padder.paddingString, com.ibm.icu.impl.number.Padder.targetWidth, com.ibm.icu.impl.number.Padder$PadPosition.BEFORE_PREFIX, com.ibm.icu.impl.number.Padder.position
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.ibm.icu.impl.number.Padder none() {
        // Байткод инструкций: 2
        // Доступ к полям: com.ibm.icu.impl.number.Padder.NONE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.impl.number.Padder codePoints(int arg0, int arg1, com.ibm.icu.impl.number.Padder$PadPosition arg2) {
        // Байткод инструкций: 19
        // Строковые константы: "Padding width must not be nega..."
        // Вызовы методов: java.lang.Character.toChars, java.lang.String.valueOf, com.ibm.icu.impl.number.Padder.<init>, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.impl.number.Padder forProperties(com.ibm.icu.impl.number.DecimalFormatProperties arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.impl.number.DecimalFormatProperties.getPadString, com.ibm.icu.impl.number.DecimalFormatProperties.getFormatWidth, com.ibm.icu.impl.number.DecimalFormatProperties.getPadPosition, com.ibm.icu.impl.number.Padder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isValid() {
        // Байткод инструкций: 9
        // Доступ к полям: com.ibm.icu.impl.number.Padder.targetWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int padAndApply(com.ibm.icu.impl.number.Modifier arg0, com.ibm.icu.impl.number.Modifier arg1, com.ibm.icu.impl.FormattedStringBuilder arg2, int arg3, int arg4) {
        // Байткод инструкций: 137
        // Вызовы методов: com.ibm.icu.impl.number.Modifier.getCodePointCount, com.ibm.icu.impl.FormattedStringBuilder.codePointCount, com.ibm.icu.impl.FormattedStringBuilder.length, java.lang.AssertionError.<init>, com.ibm.icu.impl.number.Modifier.apply и другие...
        // Доступ к полям: com.ibm.icu.impl.number.Padder.targetWidth, com.ibm.icu.impl.number.Padder.$assertionsDisabled, com.ibm.icu.impl.number.Padder.position, com.ibm.icu.impl.number.Padder$PadPosition.AFTER_PREFIX, com.ibm.icu.impl.number.Padder.paddingString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int addPaddingHelper(java.lang.String arg0, int arg1, com.ibm.icu.impl.FormattedStringBuilder arg2, int arg3) {
        // Байткод инструкций: 20
        // Вызовы методов: com.ibm.icu.impl.FormattedStringBuilder.insert, java.lang.String.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
