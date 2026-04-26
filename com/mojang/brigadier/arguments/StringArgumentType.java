package com.mojang.brigadier.arguments;

// Декомпилировано с демаппингом из: com/mojang/brigadier/arguments/StringArgumentType.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class StringArgumentType implements com.mojang.brigadier.arguments.ArgumentType {

    // ========== ПОЛЯ ==========
    private final com.mojang.brigadier.arguments.StringArgumentType$StringType type;

    // ========== МЕТОДЫ ==========

    private StringArgumentType(com.mojang.brigadier.arguments.StringArgumentType$StringType arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.mojang.brigadier.arguments.StringArgumentType.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.mojang.brigadier.arguments.StringArgumentType word() {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.brigadier.arguments.StringArgumentType.<init>
        // Доступ к полям: com.mojang.brigadier.arguments.StringArgumentType$StringType.SINGLE_WORD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.brigadier.arguments.StringArgumentType string() {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.brigadier.arguments.StringArgumentType.<init>
        // Доступ к полям: com.mojang.brigadier.arguments.StringArgumentType$StringType.QUOTABLE_PHRASE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.brigadier.arguments.StringArgumentType greedyString() {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.brigadier.arguments.StringArgumentType.<init>
        // Доступ к полям: com.mojang.brigadier.arguments.StringArgumentType$StringType.GREEDY_PHRASE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getString(com.mojang.brigadier.context.CommandContext arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.brigadier.context.CommandContext.getArgument
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.brigadier.arguments.StringArgumentType$StringType getType() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.brigadier.arguments.StringArgumentType.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String parse(com.mojang.brigadier.StringReader arg0) throws com.mojang.brigadier.exceptions.CommandSyntaxException {
        // Байткод инструкций: 25
        // Вызовы методов: com.mojang.brigadier.StringReader.getRemaining, com.mojang.brigadier.StringReader.getTotalLength, com.mojang.brigadier.StringReader.setCursor, com.mojang.brigadier.StringReader.readUnquotedString, com.mojang.brigadier.StringReader.readString
        // Доступ к полям: com.mojang.brigadier.arguments.StringArgumentType.type, com.mojang.brigadier.arguments.StringArgumentType$StringType.GREEDY_PHRASE, com.mojang.brigadier.arguments.StringArgumentType$StringType.SINGLE_WORD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "string()"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection getExamples() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.brigadier.arguments.StringArgumentType$StringType.getExamples
        // Доступ к полям: com.mojang.brigadier.arguments.StringArgumentType.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String escapeIfRequired(java.lang.String arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.String.toCharArray, com.mojang.brigadier.StringReader.isAllowedInUnquotedString, com.mojang.brigadier.arguments.StringArgumentType.escape
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String escape(java.lang.String arg0) {
        // Байткод инструкций: 42
        // Строковые константы: """, """
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.String.length, java.lang.String.charAt, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object parse(com.mojang.brigadier.StringReader arg0) throws com.mojang.brigadier.exceptions.CommandSyntaxException {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.brigadier.arguments.StringArgumentType.parse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
