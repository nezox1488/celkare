package com.mojang.brigadier;

// Декомпилировано с демаппингом из: com/mojang/brigadier/Command.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface Command {

    // ========== ПОЛЯ ==========
    public static final int SINGLE_SUCCESS = 1;

    // ========== МЕТОДЫ ==========

    public abstract int run(com.mojang.brigadier.context.CommandContext arg0) throws com.mojang.brigadier.exceptions.CommandSyntaxException;

}
