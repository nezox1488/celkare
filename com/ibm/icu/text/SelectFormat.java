package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/SelectFormat.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class SelectFormat extends java.text.Format {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 2993154333257524984;
    private java.lang.String pattern;
    private transient com.ibm.icu.text.MessagePattern msgPattern;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public SelectFormat(java.lang.String arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.text.Format.<init>, com.ibm.icu.text.SelectFormat.applyPattern
        // Доступ к полям: com.ibm.icu.text.SelectFormat.pattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void reset() {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.text.MessagePattern.clear
        // Доступ к полям: com.ibm.icu.text.SelectFormat.pattern, com.ibm.icu.text.SelectFormat.msgPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void applyPattern(java.lang.String arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: com.ibm.icu.text.MessagePattern.<init>, com.ibm.icu.text.MessagePattern.parseSelectStyle, com.ibm.icu.text.SelectFormat.reset
        // Доступ к полям: com.ibm.icu.text.SelectFormat.pattern, com.ibm.icu.text.SelectFormat.msgPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toPattern() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.SelectFormat.pattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int findSubMessage(com.ibm.icu.text.MessagePattern arg0, int arg1, java.lang.String arg2) {
        // Байткод инструкций: 58
        // Строковые константы: "other"
        // Вызовы методов: com.ibm.icu.text.MessagePattern.countParts, com.ibm.icu.text.MessagePattern.getPart, com.ibm.icu.text.MessagePattern$Part.getType, java.lang.AssertionError.<init>, com.ibm.icu.text.MessagePattern.partSubstringMatches и другие...
        // Доступ к полям: com.ibm.icu.text.MessagePattern$Part$Type.ARG_LIMIT, com.ibm.icu.text.SelectFormat.$assertionsDisabled, com.ibm.icu.text.MessagePattern$Part$Type.ARG_SELECTOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final java.lang.String format(java.lang.String arg0) {
        // Байткод инструкций: 159
        // Строковые константы: "Invalid formatting argument.", "Invalid format error."
        // Вызовы методов: com.ibm.icu.impl.PatternProps.isIdentifier, java.lang.IllegalArgumentException.<init>, com.ibm.icu.text.MessagePattern.countParts, java.lang.IllegalStateException.<init>, com.ibm.icu.text.SelectFormat.findSubMessage и другие...
        // Доступ к полям: com.ibm.icu.text.SelectFormat.msgPattern, com.ibm.icu.text.MessagePattern$Part$Type.MSG_LIMIT, com.ibm.icu.text.SelectFormat.pattern, com.ibm.icu.text.MessagePattern$Part$Type.SKIP_SYNTAX, com.ibm.icu.text.MessagePattern$Part$Type.ARG_START
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.StringBuffer format(java.lang.Object arg0, java.lang.StringBuffer arg1, java.text.FieldPosition arg2) {
        // Байткод инструкций: 29
        // Строковые константы: "'", "' is not a String"
        // Вызовы методов: com.ibm.icu.text.SelectFormat.format, java.lang.StringBuffer.append, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object parseObject(java.lang.String arg0, java.text.ParsePosition arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: java.lang.Object.getClass, com.ibm.icu.text.MessagePattern.equals
        // Доступ к полям: com.ibm.icu.text.SelectFormat.msgPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.String.hashCode
        // Доступ к полям: com.ibm.icu.text.SelectFormat.pattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 12
        // Строковые константы: "pattern='", "'"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.ibm.icu.text.SelectFormat.pattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 11
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, com.ibm.icu.text.SelectFormat.applyPattern
        // Доступ к полям: com.ibm.icu.text.SelectFormat.pattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
