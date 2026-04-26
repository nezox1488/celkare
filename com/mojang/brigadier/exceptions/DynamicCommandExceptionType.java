package com.mojang.brigadier.exceptions;

// Декомпилировано с демаппингом из: com/mojang/brigadier/exceptions/DynamicCommandExceptionType.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class DynamicCommandExceptionType implements com.mojang.brigadier.exceptions.CommandExceptionType {

    // ========== ПОЛЯ ==========
    private final java.util.function.Function function;

    // ========== МЕТОДЫ ==========

    public DynamicCommandExceptionType(java.util.function.Function arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.mojang.brigadier.exceptions.DynamicCommandExceptionType.function
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.mojang.brigadier.exceptions.CommandSyntaxException create(java.lang.Object arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.function.Function.apply, com.mojang.brigadier.exceptions.CommandSyntaxException.<init>
        // Доступ к полям: com.mojang.brigadier.exceptions.DynamicCommandExceptionType.function
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.brigadier.exceptions.CommandSyntaxException createWithContext(com.mojang.brigadier.ImmutableStringReader arg0, java.lang.Object arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.function.Function.apply, com.mojang.brigadier.ImmutableStringReader.getString, com.mojang.brigadier.ImmutableStringReader.getCursor, com.mojang.brigadier.exceptions.CommandSyntaxException.<init>
        // Доступ к полям: com.mojang.brigadier.exceptions.DynamicCommandExceptionType.function
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
