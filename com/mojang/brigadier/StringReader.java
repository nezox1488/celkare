package com.mojang.brigadier;

// Декомпилировано с демаппингом из: com/mojang/brigadier/StringReader.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class StringReader implements com.mojang.brigadier.ImmutableStringReader {

    // ========== ПОЛЯ ==========
    private static final char SYNTAX_ESCAPE = 92;
    private static final char SYNTAX_DOUBLE_QUOTE = 34;
    private static final char SYNTAX_SINGLE_QUOTE = 39;
    private final java.lang.String string;
    private int cursor;

    // ========== МЕТОДЫ ==========

    public StringReader(com.mojang.brigadier.StringReader arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.mojang.brigadier.StringReader.string, com.mojang.brigadier.StringReader.cursor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StringReader(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.mojang.brigadier.StringReader.string
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getString() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.brigadier.StringReader.string
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setCursor(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.mojang.brigadier.StringReader.cursor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getRemainingLength() {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.String.length
        // Доступ к полям: com.mojang.brigadier.StringReader.string, com.mojang.brigadier.StringReader.cursor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getTotalLength() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.String.length
        // Доступ к полям: com.mojang.brigadier.StringReader.string
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getCursor() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.brigadier.StringReader.cursor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getRead() {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.String.substring
        // Доступ к полям: com.mojang.brigadier.StringReader.string, com.mojang.brigadier.StringReader.cursor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getRemaining() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.String.substring
        // Доступ к полям: com.mojang.brigadier.StringReader.string, com.mojang.brigadier.StringReader.cursor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean canRead(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.String.length
        // Доступ к полям: com.mojang.brigadier.StringReader.cursor, com.mojang.brigadier.StringReader.string
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean canRead() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.brigadier.StringReader.canRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public char peek() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.String.charAt
        // Доступ к полям: com.mojang.brigadier.StringReader.string, com.mojang.brigadier.StringReader.cursor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char peek(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.String.charAt
        // Доступ к полям: com.mojang.brigadier.StringReader.string, com.mojang.brigadier.StringReader.cursor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char read() {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.String.charAt
        // Доступ к полям: com.mojang.brigadier.StringReader.string, com.mojang.brigadier.StringReader.cursor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public void skip() {
        // Байткод инструкций: 7
        // Доступ к полям: com.mojang.brigadier.StringReader.cursor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean isAllowedNumber(char arg0) {
        // Байткод инструкций: 20
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isQuotedStringStart(char arg0) {
        // Байткод инструкций: 13
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void skipWhitespace() {
        // Байткод инструкций: 13
        // Вызовы методов: com.mojang.brigadier.StringReader.canRead, com.mojang.brigadier.StringReader.peek, java.lang.Character.isWhitespace, com.mojang.brigadier.StringReader.skip
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int readInt() throws com.mojang.brigadier.exceptions.CommandSyntaxException {
        // Байткод инструкций: 46
        // Вызовы методов: com.mojang.brigadier.StringReader.canRead, com.mojang.brigadier.StringReader.peek, com.mojang.brigadier.StringReader.isAllowedNumber, com.mojang.brigadier.StringReader.skip, java.lang.String.substring
        // Доступ к полям: com.mojang.brigadier.StringReader.cursor, com.mojang.brigadier.StringReader.string, com.mojang.brigadier.exceptions.CommandSyntaxException.BUILT_IN_EXCEPTIONS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long readLong() throws com.mojang.brigadier.exceptions.CommandSyntaxException {
        // Байткод инструкций: 46
        // Вызовы методов: com.mojang.brigadier.StringReader.canRead, com.mojang.brigadier.StringReader.peek, com.mojang.brigadier.StringReader.isAllowedNumber, com.mojang.brigadier.StringReader.skip, java.lang.String.substring
        // Доступ к полям: com.mojang.brigadier.StringReader.cursor, com.mojang.brigadier.StringReader.string, com.mojang.brigadier.exceptions.CommandSyntaxException.BUILT_IN_EXCEPTIONS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public double readDouble() throws com.mojang.brigadier.exceptions.CommandSyntaxException {
        // Байткод инструкций: 46
        // Вызовы методов: com.mojang.brigadier.StringReader.canRead, com.mojang.brigadier.StringReader.peek, com.mojang.brigadier.StringReader.isAllowedNumber, com.mojang.brigadier.StringReader.skip, java.lang.String.substring
        // Доступ к полям: com.mojang.brigadier.StringReader.cursor, com.mojang.brigadier.StringReader.string, com.mojang.brigadier.exceptions.CommandSyntaxException.BUILT_IN_EXCEPTIONS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public float readFloat() throws com.mojang.brigadier.exceptions.CommandSyntaxException {
        // Байткод инструкций: 46
        // Вызовы методов: com.mojang.brigadier.StringReader.canRead, com.mojang.brigadier.StringReader.peek, com.mojang.brigadier.StringReader.isAllowedNumber, com.mojang.brigadier.StringReader.skip, java.lang.String.substring
        // Доступ к полям: com.mojang.brigadier.StringReader.cursor, com.mojang.brigadier.StringReader.string, com.mojang.brigadier.exceptions.CommandSyntaxException.BUILT_IN_EXCEPTIONS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static boolean isAllowedInUnquotedString(char arg0) {
        // Байткод инструкций: 40
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String readUnquotedString() {
        // Байткод инструкций: 22
        // Вызовы методов: com.mojang.brigadier.StringReader.canRead, com.mojang.brigadier.StringReader.peek, com.mojang.brigadier.StringReader.isAllowedInUnquotedString, com.mojang.brigadier.StringReader.skip, java.lang.String.substring
        // Доступ к полям: com.mojang.brigadier.StringReader.cursor, com.mojang.brigadier.StringReader.string
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String readQuotedString() throws com.mojang.brigadier.exceptions.CommandSyntaxException {
        // Байткод инструкций: 24
        // Строковые константы: ""
        // Вызовы методов: com.mojang.brigadier.StringReader.canRead, com.mojang.brigadier.StringReader.peek, com.mojang.brigadier.StringReader.isQuotedStringStart, com.mojang.brigadier.exceptions.BuiltInExceptionProvider.readerExpectedStartOfQuote, com.mojang.brigadier.exceptions.SimpleCommandExceptionType.createWithContext
        // Доступ к полям: com.mojang.brigadier.exceptions.CommandSyntaxException.BUILT_IN_EXCEPTIONS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String readStringUntil(char arg0) throws com.mojang.brigadier.exceptions.CommandSyntaxException {
        // Байткод инструкций: 70
        // Вызовы методов: java.lang.StringBuilder.<init>, com.mojang.brigadier.StringReader.canRead, com.mojang.brigadier.StringReader.read, java.lang.StringBuilder.append, com.mojang.brigadier.StringReader.getCursor и другие...
        // Доступ к полям: com.mojang.brigadier.exceptions.CommandSyntaxException.BUILT_IN_EXCEPTIONS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String readString() throws com.mojang.brigadier.exceptions.CommandSyntaxException {
        // Байткод инструкций: 22
        // Строковые константы: ""
        // Вызовы методов: com.mojang.brigadier.StringReader.canRead, com.mojang.brigadier.StringReader.peek, com.mojang.brigadier.StringReader.isQuotedStringStart, com.mojang.brigadier.StringReader.skip, com.mojang.brigadier.StringReader.readStringUntil
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean readBoolean() throws com.mojang.brigadier.exceptions.CommandSyntaxException {
        // Байткод инструкций: 38
        // Строковые константы: "true", "false"
        // Вызовы методов: com.mojang.brigadier.StringReader.readString, java.lang.String.isEmpty, com.mojang.brigadier.exceptions.BuiltInExceptionProvider.readerExpectedBool, com.mojang.brigadier.exceptions.SimpleCommandExceptionType.createWithContext, java.lang.String.equals
        // Доступ к полям: com.mojang.brigadier.StringReader.cursor, com.mojang.brigadier.exceptions.CommandSyntaxException.BUILT_IN_EXCEPTIONS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void expect(char arg0) throws com.mojang.brigadier.exceptions.CommandSyntaxException {
        // Байткод инструкций: 19
        // Вызовы методов: com.mojang.brigadier.StringReader.canRead, com.mojang.brigadier.StringReader.peek, com.mojang.brigadier.exceptions.BuiltInExceptionProvider.readerExpectedSymbol, java.lang.String.valueOf, com.mojang.brigadier.exceptions.DynamicCommandExceptionType.createWithContext
        // Доступ к полям: com.mojang.brigadier.exceptions.CommandSyntaxException.BUILT_IN_EXCEPTIONS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
