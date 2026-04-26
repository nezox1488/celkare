package com.mojang.brigadier.exceptions;

// Декомпилировано с демаппингом из: com/mojang/brigadier/exceptions/CommandSyntaxException.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class CommandSyntaxException extends java.lang.Exception {

    // ========== ПОЛЯ ==========
    public static final int CONTEXT_AMOUNT = 10;
    public static boolean ENABLE_COMMAND_STACK_TRACES;
    public static com.mojang.brigadier.exceptions.BuiltInExceptionProvider BUILT_IN_EXCEPTIONS;
    private final com.mojang.brigadier.exceptions.CommandExceptionType type;
    private final com.mojang.brigadier.Message message;
    private final java.lang.String input;
    private final int cursor;

    // ========== МЕТОДЫ ==========

    public CommandSyntaxException(com.mojang.brigadier.exceptions.CommandExceptionType arg0, com.mojang.brigadier.Message arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: com.mojang.brigadier.Message.getString, java.lang.Exception.<init>
        // Доступ к полям: com.mojang.brigadier.exceptions.CommandSyntaxException.ENABLE_COMMAND_STACK_TRACES, com.mojang.brigadier.exceptions.CommandSyntaxException.type, com.mojang.brigadier.exceptions.CommandSyntaxException.message, com.mojang.brigadier.exceptions.CommandSyntaxException.input, com.mojang.brigadier.exceptions.CommandSyntaxException.cursor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CommandSyntaxException(com.mojang.brigadier.exceptions.CommandExceptionType arg0, com.mojang.brigadier.Message arg1, java.lang.String arg2, int arg3) {
        // Байткод инструкций: 20
        // Вызовы методов: com.mojang.brigadier.Message.getString, java.lang.Exception.<init>
        // Доступ к полям: com.mojang.brigadier.exceptions.CommandSyntaxException.ENABLE_COMMAND_STACK_TRACES, com.mojang.brigadier.exceptions.CommandSyntaxException.type, com.mojang.brigadier.exceptions.CommandSyntaxException.message, com.mojang.brigadier.exceptions.CommandSyntaxException.input, com.mojang.brigadier.exceptions.CommandSyntaxException.cursor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getMessage() {
        // Байткод инструкций: 28
        // Строковые константы: " at position ", ": "
        // Вызовы методов: com.mojang.brigadier.Message.getString, com.mojang.brigadier.exceptions.CommandSyntaxException.getContext, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.mojang.brigadier.exceptions.CommandSyntaxException.message, com.mojang.brigadier.exceptions.CommandSyntaxException.cursor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.brigadier.Message getRawMessage() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.brigadier.exceptions.CommandSyntaxException.message
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getContext() {
        // Байткод инструкций: 48
        // Строковые константы: "...", "<--[HERE]"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.String.length, java.lang.Math.min, java.lang.StringBuilder.append, java.lang.Math.max
        // Доступ к полям: com.mojang.brigadier.exceptions.CommandSyntaxException.input, com.mojang.brigadier.exceptions.CommandSyntaxException.cursor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.brigadier.exceptions.CommandExceptionType getType() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.brigadier.exceptions.CommandSyntaxException.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getInput() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.brigadier.exceptions.CommandSyntaxException.input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getCursor() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.brigadier.exceptions.CommandSyntaxException.cursor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
