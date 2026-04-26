package javafx.css;

// Декомпилировано с демаппингом из: javafx/css/Declaration.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class Declaration {

    // ========== ПОЛЯ ==========
    final java.lang.String property;
    final javafx.css.ParsedValue parsedValue;
    final boolean important;
    javafx.css.Rule rule;

    // ========== МЕТОДЫ ==========

    Declaration(java.lang.String arg0, javafx.css.ParsedValue arg1, boolean arg2) {
        // Байткод инструкций: 28
        // Строковые константы: "propertyName cannot be null", "parsedValue cannot be null"
        // Вызовы методов: java.lang.Object.<init>, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: javafx.css.Declaration.property, javafx.css.Declaration.parsedValue, javafx.css.Declaration.important
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.css.ParsedValue getParsedValue() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.css.Declaration.parsedValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getProperty() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.css.Declaration.property
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.css.Rule getRule() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.css.Declaration.rule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean isImportant() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.css.Declaration.important
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private javafx.css.StyleOrigin getOrigin() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.css.Declaration.getRule, javafx.css.Rule.getOrigin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 76
        // Вызовы методов: java.lang.Object.getClass, javafx.css.Declaration.getOrigin, java.lang.String.equals, java.lang.Object.equals и другие...
        // Доступ к полям: javafx.css.Declaration.important, javafx.css.Declaration.property, javafx.css.Declaration.parsedValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 47
        // Вызовы методов: java.lang.String.hashCode, java.lang.Object.hashCode
        // Доступ к полям: javafx.css.Declaration.property, javafx.css.Declaration.parsedValue, javafx.css.Declaration.important
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 26
        // Строковые константы: ": ", " !important"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: javafx.css.Declaration.property, javafx.css.Declaration.parsedValue, javafx.css.Declaration.important
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void fixUrl(java.lang.String arg0) {
        // Байткод инструкций: 59
        // Вызовы методов: javafx.css.ParsedValue.getConverter, javafx.css.converter.URLConverter.getInstance, javafx.css.ParsedValue.getValue, com.sun.javafx.css.ParsedValueImpl.<init>, javafx.css.converter.URLConverter$SequenceConverter.getInstance и другие...
        // Доступ к полям: javafx.css.Declaration.parsedValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void writeBinary(java.io.DataOutputStream arg0, javafx.css.StyleConverter$StringStore arg1) throws java.io.IOException {
        // Байткод инструкций: 22
        // Вызовы методов: javafx.css.Declaration.getProperty, javafx.css.StyleConverter$StringStore.addString, java.io.DataOutputStream.writeShort, com.sun.javafx.css.ParsedValueImpl.writeBinary, javafx.css.Declaration.isImportant
        // Доступ к полям: javafx.css.Declaration.parsedValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static javafx.css.Declaration readBinary(int arg0, java.io.DataInputStream arg1, java.lang.String[] arg2) throws java.io.IOException {
        // Байткод инструкций: 20
        // Вызовы методов: java.io.DataInputStream.readShort, com.sun.javafx.css.ParsedValueImpl.readBinary, java.io.DataInputStream.readBoolean, javafx.css.Declaration.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
