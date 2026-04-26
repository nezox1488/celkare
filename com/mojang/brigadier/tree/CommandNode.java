package com.mojang.brigadier.tree;

// Декомпилировано с демаппингом из: com/mojang/brigadier/tree/CommandNode.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class CommandNode implements java.lang.Comparable {

    // ========== ПОЛЯ ==========
    private java.util.Map children;
    private java.util.Map literals;
    private java.util.Map arguments;
    private final java.util.function.Predicate requirement;
    private final com.mojang.brigadier.tree.CommandNode redirect;
    private final com.mojang.brigadier.RedirectModifier modifier;
    private final boolean forks;
    private com.mojang.brigadier.Command command;

    // ========== МЕТОДЫ ==========

    protected CommandNode(com.mojang.brigadier.Command arg0, java.util.function.Predicate arg1, com.mojang.brigadier.tree.CommandNode arg2, com.mojang.brigadier.RedirectModifier arg3, boolean arg4) {
        // Байткод инструкций: 33
        // Вызовы методов: java.lang.Object.<init>, java.util.LinkedHashMap.<init>
        // Доступ к полям: com.mojang.brigadier.tree.CommandNode.children, com.mojang.brigadier.tree.CommandNode.literals, com.mojang.brigadier.tree.CommandNode.arguments, com.mojang.brigadier.tree.CommandNode.command, com.mojang.brigadier.tree.CommandNode.requirement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.mojang.brigadier.Command getCommand() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.brigadier.tree.CommandNode.command
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection getChildren() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Map.values
        // Доступ к полям: com.mojang.brigadier.tree.CommandNode.children
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.brigadier.tree.CommandNode getChild(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: com.mojang.brigadier.tree.CommandNode.children
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.brigadier.tree.CommandNode getRedirect() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.brigadier.tree.CommandNode.redirect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.brigadier.RedirectModifier getRedirectModifier() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.brigadier.tree.CommandNode.modifier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean canUse(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.function.Predicate.test
        // Доступ к полям: com.mojang.brigadier.tree.CommandNode.requirement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void addChild(com.mojang.brigadier.tree.CommandNode arg0) {
        // Байткод инструкций: 93
        // Строковые константы: "Cannot add a RootCommandNode a..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>, com.mojang.brigadier.tree.CommandNode.getName, java.util.Map.get, com.mojang.brigadier.tree.CommandNode.getCommand, com.mojang.brigadier.tree.CommandNode.getChildren и другие...
        // Доступ к полям: com.mojang.brigadier.tree.CommandNode.children, com.mojang.brigadier.tree.CommandNode.command, com.mojang.brigadier.tree.CommandNode.literals, com.mojang.brigadier.tree.CommandNode.arguments
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void findAmbiguities(com.mojang.brigadier.AmbiguityConsumer arg0) {
        // Байткод инструкций: 80
        // Вызовы методов: java.util.HashSet.<init>, java.util.Map.values, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: com.mojang.brigadier.tree.CommandNode.children
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract boolean isValidInput(java.lang.String arg0);

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: java.util.Map.equals, java.lang.Object.equals
        // Доступ к полям: com.mojang.brigadier.tree.CommandNode.children, com.mojang.brigadier.tree.CommandNode.command
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 17
        // Вызовы методов: java.util.Map.hashCode, java.lang.Object.hashCode
        // Доступ к полям: com.mojang.brigadier.tree.CommandNode.children, com.mojang.brigadier.tree.CommandNode.command
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.function.Predicate getRequirement() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.brigadier.tree.CommandNode.requirement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract java.lang.String getName();

    public abstract java.lang.String getUsageText();

    public abstract void parse(com.mojang.brigadier.StringReader arg0, com.mojang.brigadier.context.CommandContextBuilder arg1) throws com.mojang.brigadier.exceptions.CommandSyntaxException;

    public abstract java.util.concurrent.CompletableFuture listSuggestions(com.mojang.brigadier.context.CommandContext arg0, com.mojang.brigadier.suggestion.SuggestionsBuilder arg1) throws com.mojang.brigadier.exceptions.CommandSyntaxException;

    public abstract com.mojang.brigadier.builder.ArgumentBuilder createBuilder();

    protected abstract java.lang.String getSortedKey();

    public java.util.Collection getRelevantNodes(com.mojang.brigadier.StringReader arg0) {
        // Байткод инструкций: 50
        // Вызовы методов: java.util.Map.size, com.mojang.brigadier.StringReader.getCursor, com.mojang.brigadier.StringReader.canRead, com.mojang.brigadier.StringReader.peek, com.mojang.brigadier.StringReader.skip
        // Доступ к полям: com.mojang.brigadier.tree.CommandNode.literals, com.mojang.brigadier.tree.CommandNode.arguments
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(com.mojang.brigadier.tree.CommandNode arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: com.mojang.brigadier.tree.CommandNode.getSortedKey, java.lang.String.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isFork() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.brigadier.tree.CommandNode.forks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract java.util.Collection getExamples();

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.brigadier.tree.CommandNode.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static com.mojang.brigadier.tree.CommandNode lambda$addChild$0(com.mojang.brigadier.tree.CommandNode arg0, com.mojang.brigadier.tree.CommandNode arg1) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
