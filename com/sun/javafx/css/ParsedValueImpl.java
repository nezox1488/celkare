package com.sun.javafx.css;

// Декомпилировано с демаппингом из: com/sun/javafx/css/ParsedValueImpl.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class ParsedValueImpl extends javafx.css.ParsedValue {

    // ========== ПОЛЯ ==========
    private final boolean lookup;
    private final boolean containsLookups;
    private static int indent;
    private int hash;
    private static final byte NULL_VALUE = 0;
    private static final byte VALUE = 1;
    private static final byte VALUE_ARRAY = 2;
    private static final byte ARRAY_OF_VALUE_ARRAY = 3;
    private static final byte STRING = 4;
    private static final byte COLOR = 5;
    private static final byte ENUM = 6;
    private static final byte BOOLEAN = 7;
    private static final byte URL = 8;
    private static final byte SIZE = 9;

    // ========== МЕТОДЫ ==========

    public final boolean isLookup() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.css.ParsedValueImpl.lookup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isContainsLookups() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.css.ParsedValueImpl.containsLookups
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean getContainsLookupsFlag(java.lang.Object arg0) {
        // Байткод инструкций: 142
        // Доступ к полям: com.sun.javafx.css.ParsedValueImpl.lookup, com.sun.javafx.css.ParsedValueImpl.containsLookups
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean containsFontRelativeSize(javafx.css.ParsedValue arg0, boolean arg1) {
        // Байткод инструкций: 131
        // Вызовы методов: javafx.css.ParsedValue.getValue, javafx.css.Size.getUnits, javafx.css.Size.isAbsolute, com.sun.javafx.css.ParsedValueImpl.containsFontRelativeSize и другие...
        // Доступ к полям: javafx.css.SizeUnits.PERCENT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public ParsedValueImpl(java.lang.Object arg0, javafx.css.StyleConverter arg1, boolean arg2) {
        // Байткод инструкций: 24
        // Числовые константы: -2147483648
        // Вызовы методов: javafx.css.ParsedValue.<init>, com.sun.javafx.css.ParsedValueImpl.getContainsLookupsFlag
        // Доступ к полям: com.sun.javafx.css.ParsedValueImpl.hash, com.sun.javafx.css.ParsedValueImpl.lookup, com.sun.javafx.css.ParsedValueImpl.containsLookups
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ParsedValueImpl(java.lang.Object arg0, javafx.css.StyleConverter arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.css.ParsedValueImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object convert(javafx.scene.text.Font arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.css.StyleConverter.convert
        // Доступ к полям: com.sun.javafx.css.ParsedValueImpl.converter, com.sun.javafx.css.ParsedValueImpl.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String spaces() {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.String.<init>, java.lang.String.replace
        // Доступ к полям: com.sun.javafx.css.ParsedValueImpl.indent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void indent() {
        // Байткод инструкций: 5
        // Доступ к полям: com.sun.javafx.css.ParsedValueImpl.indent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void outdent() {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Math.max
        // Доступ к полям: com.sun.javafx.css.ParsedValueImpl.indent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 62
        // Строковые константы: "<Value lookup="true">", "<Value>", "value" и еще 5
        // Вызовы методов: java.lang.System.lineSeparator, java.lang.StringBuilder.<init>, com.sun.javafx.css.ParsedValueImpl.spaces, java.lang.StringBuilder.append, com.sun.javafx.css.ParsedValueImpl.indent и другие...
        // Доступ к полям: com.sun.javafx.css.ParsedValueImpl.lookup, com.sun.javafx.css.ParsedValueImpl.value, com.sun.javafx.css.ParsedValueImpl.converter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void appendValue(java.lang.StringBuilder arg0, java.lang.Object arg1, java.lang.String arg2) {
        // Байткод инструкций: 260
        // Строковые константы: " layers="", "">", "<layer>" и еще 10
        // Вызовы методов: java.lang.System.lineSeparator, com.sun.javafx.css.ParsedValueImpl.spaces, java.lang.StringBuilder.append, com.sun.javafx.css.ParsedValueImpl.indent, com.sun.javafx.css.ParsedValueImpl.outdent и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 238
        // Вызовы методов: java.lang.Object.getClass, com.sun.javafx.css.ParsedValueImpl.equals, java.lang.Object.toString, java.lang.String.equalsIgnoreCase, java.lang.Object.equals и другие...
        // Доступ к полям: com.sun.javafx.css.ParsedValueImpl.hash, com.sun.javafx.css.ParsedValueImpl.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 140
        // Числовые константы: -2147483648
        // Вызовы методов: java.lang.Object.hashCode и другие...
        // Доступ к полям: com.sun.javafx.css.ParsedValueImpl.hash, com.sun.javafx.css.ParsedValueImpl.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final void writeBinary(java.io.DataOutputStream arg0, javafx.css.StyleConverter$StringStore arg1) throws java.io.IOException {
        // Байткод инструкций: 417
        // Вызовы методов: java.io.DataOutputStream.writeBoolean, javafx.css.StyleConverter.writeBinary, java.io.DataOutputStream.writeByte, com.sun.javafx.css.ParsedValueImpl.writeBinary, javafx.css.ParsedValue.getValue и другие...
        // Доступ к полям: com.sun.javafx.css.ParsedValueImpl.lookup, com.sun.javafx.css.ParsedValueImpl.converter, com.sun.javafx.css.ParsedValueImpl.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.sun.javafx.css.ParsedValueImpl readBinary(int arg0, java.io.DataInputStream arg1, java.lang.String[] arg2) throws java.io.IOException {
        // Байткод инструкций: 382
        // Вызовы методов: java.io.DataInputStream.readBoolean, javafx.css.StyleConverter.readBinary, java.io.DataInputStream.readByte, com.sun.javafx.css.ParsedValueImpl.readBinary, com.sun.javafx.css.ParsedValueImpl.<init> и другие...
        // Доступ к полям: javafx.css.SizeUnits.PX, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
