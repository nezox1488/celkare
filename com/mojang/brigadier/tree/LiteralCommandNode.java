package com.mojang.brigadier.tree;

// Декомпилировано с демаппингом из: com/mojang/brigadier/tree/LiteralCommandNode.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class LiteralCommandNode extends com.mojang.brigadier.tree.CommandNode {

    // ========== ПОЛЯ ==========
    private final java.lang.String literal;

    // ========== МЕТОДЫ ==========

    public LiteralCommandNode(java.lang.String arg0, com.mojang.brigadier.Command arg1, java.util.function.Predicate arg2, com.mojang.brigadier.tree.CommandNode arg3, com.mojang.brigadier.RedirectModifier arg4, boolean arg5) {
        // Байткод инструкций: 11
        // Вызовы методов: com.mojang.brigadier.tree.CommandNode.<init>
        // Доступ к полям: com.mojang.brigadier.tree.LiteralCommandNode.literal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getLiteral() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.brigadier.tree.LiteralCommandNode.literal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.brigadier.tree.LiteralCommandNode.literal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void parse(com.mojang.brigadier.StringReader arg0, com.mojang.brigadier.context.CommandContextBuilder arg1) throws com.mojang.brigadier.exceptions.CommandSyntaxException {
        // Байткод инструкций: 26
        // Вызовы методов: com.mojang.brigadier.StringReader.getCursor, com.mojang.brigadier.tree.LiteralCommandNode.parse, com.mojang.brigadier.context.StringRange.between, com.mojang.brigadier.context.CommandContextBuilder.withNode, com.mojang.brigadier.exceptions.BuiltInExceptionProvider.literalIncorrect
        // Доступ к полям: com.mojang.brigadier.exceptions.CommandSyntaxException.BUILT_IN_EXCEPTIONS, com.mojang.brigadier.tree.LiteralCommandNode.literal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int parse(com.mojang.brigadier.StringReader arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: com.mojang.brigadier.StringReader.getCursor, java.lang.String.length, com.mojang.brigadier.StringReader.canRead, com.mojang.brigadier.StringReader.getString, java.lang.String.substring
        // Доступ к полям: com.mojang.brigadier.tree.LiteralCommandNode.literal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.concurrent.CompletableFuture listSuggestions(com.mojang.brigadier.context.CommandContext arg0, com.mojang.brigadier.suggestion.SuggestionsBuilder arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.String.toLowerCase, com.mojang.brigadier.suggestion.SuggestionsBuilder.getRemaining, java.lang.String.startsWith, com.mojang.brigadier.suggestion.SuggestionsBuilder.suggest, com.mojang.brigadier.suggestion.SuggestionsBuilder.buildFuture
        // Доступ к полям: com.mojang.brigadier.tree.LiteralCommandNode.literal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isValidInput(java.lang.String arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.mojang.brigadier.StringReader.<init>, com.mojang.brigadier.tree.LiteralCommandNode.parse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.String.equals, com.mojang.brigadier.tree.CommandNode.equals
        // Доступ к полям: com.mojang.brigadier.tree.LiteralCommandNode.literal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String getUsageText() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.brigadier.tree.LiteralCommandNode.literal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.String.hashCode, com.mojang.brigadier.tree.CommandNode.hashCode
        // Доступ к полям: com.mojang.brigadier.tree.LiteralCommandNode.literal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.mojang.brigadier.builder.LiteralArgumentBuilder createBuilder() {
        // Байткод инструкций: 29
        // Вызовы методов: com.mojang.brigadier.builder.LiteralArgumentBuilder.literal, com.mojang.brigadier.tree.LiteralCommandNode.getRequirement, com.mojang.brigadier.builder.LiteralArgumentBuilder.requires, com.mojang.brigadier.tree.LiteralCommandNode.getRedirect, com.mojang.brigadier.tree.LiteralCommandNode.getRedirectModifier
        // Доступ к полям: com.mojang.brigadier.tree.LiteralCommandNode.literal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String getSortedKey() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.brigadier.tree.LiteralCommandNode.literal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection getExamples() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Collections.singleton
        // Доступ к полям: com.mojang.brigadier.tree.LiteralCommandNode.literal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 12
        // Строковые константы: "<literal ", ">"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.mojang.brigadier.tree.LiteralCommandNode.literal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.brigadier.builder.ArgumentBuilder createBuilder() {
        // Байткод инструкций: 3
        // Вызовы методов: com.mojang.brigadier.tree.LiteralCommandNode.createBuilder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
