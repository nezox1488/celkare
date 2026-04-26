package com.mojang.brigadier.suggestion;

// Декомпилировано с демаппингом из: com/mojang/brigadier/suggestion/SuggestionProvider.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface SuggestionProvider {

    // ========== МЕТОДЫ ==========

    public abstract java.util.concurrent.CompletableFuture getSuggestions(com.mojang.brigadier.context.CommandContext arg0, com.mojang.brigadier.suggestion.SuggestionsBuilder arg1) throws com.mojang.brigadier.exceptions.CommandSyntaxException;

}
