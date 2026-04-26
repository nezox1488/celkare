package org.apache.commons.lang3.text;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/text/CompositeFormat.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class CompositeFormat extends java.text.Format {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -4329119827877627683;
    private final java.text.Format parser;
    private final java.text.Format formatter;

    // ========== МЕТОДЫ ==========

    public CompositeFormat(java.text.Format arg0, java.text.Format arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.text.Format.<init>
        // Доступ к полям: org.apache.commons.lang3.text.CompositeFormat.parser, org.apache.commons.lang3.text.CompositeFormat.formatter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.StringBuffer format(java.lang.Object arg0, java.lang.StringBuffer arg1, java.text.FieldPosition arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: java.text.Format.format
        // Доступ к полям: org.apache.commons.lang3.text.CompositeFormat.formatter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object parseObject(java.lang.String arg0, java.text.ParsePosition arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.text.Format.parseObject
        // Доступ к полям: org.apache.commons.lang3.text.CompositeFormat.parser
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.text.Format getParser() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.text.CompositeFormat.parser
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.text.Format getFormatter() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.text.CompositeFormat.formatter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String reformat(java.lang.String arg0) throws java.text.ParseException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.lang3.text.CompositeFormat.parseObject, org.apache.commons.lang3.text.CompositeFormat.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
