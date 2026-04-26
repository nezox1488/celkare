package com.mojang.brigadier.tree;

// Декомпилировано с демаппингом из: com/mojang/brigadier/tree/ArgumentCommandNode.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ArgumentCommandNode extends com.mojang.brigadier.tree.CommandNode {

    // ========== ПОЛЯ ==========
    private static final java.lang.String USAGE_ARGUMENT_OPEN = "<";
    private static final java.lang.String USAGE_ARGUMENT_CLOSE = ">";
    private final java.lang.String name;
    private final com.mojang.brigadier.arguments.ArgumentType type;
    private final com.mojang.brigadier.suggestion.SuggestionProvider customSuggestions;

    // ========== МЕТОДЫ ==========

    public ArgumentCommandNode(java.lang.String arg0, com.mojang.brigadier.arguments.ArgumentType arg1, com.mojang.brigadier.Command arg2, java.util.function.Predicate arg3, com.mojang.brigadier.tree.CommandNode arg4, com.mojang.brigadier.RedirectModifier arg5, boolean arg6, com.mojang.brigadier.suggestion.SuggestionProvider arg7) {
        // Байткод инструкций: 17
        // Вызовы методов: com.mojang.brigadier.tree.CommandNode.<init>
        // Доступ к полям: com.mojang.brigadier.tree.ArgumentCommandNode.name, com.mojang.brigadier.tree.ArgumentCommandNode.type, com.mojang.brigadier.tree.ArgumentCommandNode.customSuggestions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.mojang.brigadier.arguments.ArgumentType getType() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.brigadier.tree.ArgumentCommandNode.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.brigadier.tree.ArgumentCommandNode.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getUsageText() {
        // Байткод инструкций: 12
        // Строковые константы: "<", ">"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.mojang.brigadier.tree.ArgumentCommandNode.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.brigadier.suggestion.SuggestionProvider getCustomSuggestions() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.brigadier.tree.ArgumentCommandNode.customSuggestions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void parse(com.mojang.brigadier.StringReader arg0, com.mojang.brigadier.context.CommandContextBuilder arg1) throws com.mojang.brigadier.exceptions.CommandSyntaxException {
        // Байткод инструкций: 29
        // Вызовы методов: com.mojang.brigadier.StringReader.getCursor, com.mojang.brigadier.arguments.ArgumentType.parse, com.mojang.brigadier.context.ParsedArgument.<init>, com.mojang.brigadier.context.CommandContextBuilder.withArgument, com.mojang.brigadier.context.ParsedArgument.getRange
        // Доступ к полям: com.mojang.brigadier.tree.ArgumentCommandNode.type, com.mojang.brigadier.tree.ArgumentCommandNode.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.concurrent.CompletableFuture listSuggestions(com.mojang.brigadier.context.CommandContext arg0, com.mojang.brigadier.suggestion.SuggestionsBuilder arg1) throws com.mojang.brigadier.exceptions.CommandSyntaxException {
        // Байткод инструкций: 16
        // Вызовы методов: com.mojang.brigadier.arguments.ArgumentType.listSuggestions, com.mojang.brigadier.suggestion.SuggestionProvider.getSuggestions
        // Доступ к полям: com.mojang.brigadier.tree.ArgumentCommandNode.customSuggestions, com.mojang.brigadier.tree.ArgumentCommandNode.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.brigadier.builder.RequiredArgumentBuilder createBuilder() {
        // Байткод инструкций: 36
        // Вызовы методов: com.mojang.brigadier.builder.RequiredArgumentBuilder.argument, com.mojang.brigadier.tree.ArgumentCommandNode.getRequirement, com.mojang.brigadier.builder.RequiredArgumentBuilder.requires, com.mojang.brigadier.tree.ArgumentCommandNode.getRedirect, com.mojang.brigadier.tree.ArgumentCommandNode.getRedirectModifier
        // Доступ к полям: com.mojang.brigadier.tree.ArgumentCommandNode.name, com.mojang.brigadier.tree.ArgumentCommandNode.type, com.mojang.brigadier.tree.ArgumentCommandNode.customSuggestions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isValidInput(java.lang.String arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: com.mojang.brigadier.StringReader.<init>, com.mojang.brigadier.arguments.ArgumentType.parse, com.mojang.brigadier.StringReader.canRead, com.mojang.brigadier.StringReader.peek
        // Доступ к полям: com.mojang.brigadier.tree.ArgumentCommandNode.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: java.lang.String.equals, java.lang.Object.equals, com.mojang.brigadier.tree.CommandNode.equals
        // Доступ к полям: com.mojang.brigadier.tree.ArgumentCommandNode.name, com.mojang.brigadier.tree.ArgumentCommandNode.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.String.hashCode, java.lang.Object.hashCode
        // Доступ к полям: com.mojang.brigadier.tree.ArgumentCommandNode.name, com.mojang.brigadier.tree.ArgumentCommandNode.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected java.lang.String getSortedKey() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.brigadier.tree.ArgumentCommandNode.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection getExamples() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.brigadier.arguments.ArgumentType.getExamples
        // Доступ к полям: com.mojang.brigadier.tree.ArgumentCommandNode.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 17
        // Строковые константы: "<argument ", ":", ">"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.mojang.brigadier.tree.ArgumentCommandNode.name, com.mojang.brigadier.tree.ArgumentCommandNode.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.brigadier.builder.ArgumentBuilder createBuilder() {
        // Байткод инструкций: 3
        // Вызовы методов: com.mojang.brigadier.tree.ArgumentCommandNode.createBuilder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
