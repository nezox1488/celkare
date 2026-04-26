package com.mojang.brigadier.exceptions;

// Декомпилировано с демаппингом из: com/mojang/brigadier/exceptions/SimpleCommandExceptionType.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class SimpleCommandExceptionType implements com.mojang.brigadier.exceptions.CommandExceptionType {

    // ========== ПОЛЯ ==========
    private final com.mojang.brigadier.Message message;

    // ========== МЕТОДЫ ==========

    public SimpleCommandExceptionType(com.mojang.brigadier.Message arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.mojang.brigadier.exceptions.SimpleCommandExceptionType.message
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.mojang.brigadier.exceptions.CommandSyntaxException create() {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.brigadier.exceptions.CommandSyntaxException.<init>
        // Доступ к полям: com.mojang.brigadier.exceptions.SimpleCommandExceptionType.message
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.brigadier.exceptions.CommandSyntaxException createWithContext(com.mojang.brigadier.ImmutableStringReader arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.mojang.brigadier.ImmutableStringReader.getString, com.mojang.brigadier.ImmutableStringReader.getCursor, com.mojang.brigadier.exceptions.CommandSyntaxException.<init>
        // Доступ к полям: com.mojang.brigadier.exceptions.SimpleCommandExceptionType.message
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.brigadier.Message.getString
        // Доступ к полям: com.mojang.brigadier.exceptions.SimpleCommandExceptionType.message
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
