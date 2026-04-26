package com.mojang.brigadier.arguments;

// Декомпилировано с демаппингом из: com/mojang/brigadier/arguments/ArgumentType.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface ArgumentType {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.Object parse(com.mojang.brigadier.StringReader arg0) throws com.mojang.brigadier.exceptions.CommandSyntaxException;

    public java.util.concurrent.CompletableFuture listSuggestions(com.mojang.brigadier.context.CommandContext arg0, com.mojang.brigadier.suggestion.SuggestionsBuilder arg1) {
        // Байткод инструкций: 2
        // Вызовы методов: com.mojang.brigadier.suggestion.Suggestions.empty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection getExamples() {
        // Байткод инструкций: 2
        // Вызовы методов: java.util.Collections.emptyList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
