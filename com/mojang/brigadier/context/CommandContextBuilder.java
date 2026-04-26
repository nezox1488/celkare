package com.mojang.brigadier.context;

// Декомпилировано с демаппингом из: com/mojang/brigadier/context/CommandContextBuilder.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class CommandContextBuilder {

    // ========== ПОЛЯ ==========
    private final java.util.Map arguments;
    private final com.mojang.brigadier.tree.CommandNode rootNode;
    private final java.util.List nodes;
    private final com.mojang.brigadier.CommandDispatcher dispatcher;
    private java.lang.Object source;
    private com.mojang.brigadier.Command command;
    private com.mojang.brigadier.context.CommandContextBuilder child;
    private com.mojang.brigadier.context.StringRange range;
    private com.mojang.brigadier.RedirectModifier modifier;
    private boolean forks;

    // ========== МЕТОДЫ ==========

    public CommandContextBuilder(com.mojang.brigadier.CommandDispatcher arg0, java.lang.Object arg1, com.mojang.brigadier.tree.CommandNode arg2, int arg3) {
        // Байткод инструкций: 29
        // Вызовы методов: java.lang.Object.<init>, java.util.LinkedHashMap.<init>, java.util.ArrayList.<init>, com.mojang.brigadier.context.StringRange.at
        // Доступ к полям: com.mojang.brigadier.context.CommandContextBuilder.arguments, com.mojang.brigadier.context.CommandContextBuilder.nodes, com.mojang.brigadier.context.CommandContextBuilder.modifier, com.mojang.brigadier.context.CommandContextBuilder.rootNode, com.mojang.brigadier.context.CommandContextBuilder.dispatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.mojang.brigadier.context.CommandContextBuilder withSource(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.mojang.brigadier.context.CommandContextBuilder.source
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getSource() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.brigadier.context.CommandContextBuilder.source
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.brigadier.tree.CommandNode getRootNode() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.brigadier.context.CommandContextBuilder.rootNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.brigadier.context.CommandContextBuilder withArgument(java.lang.String arg0, com.mojang.brigadier.context.ParsedArgument arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.Map.put
        // Доступ к полям: com.mojang.brigadier.context.CommandContextBuilder.arguments
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map getArguments() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.brigadier.context.CommandContextBuilder.arguments
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.brigadier.context.CommandContextBuilder withCommand(com.mojang.brigadier.Command arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.mojang.brigadier.context.CommandContextBuilder.command
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.brigadier.context.CommandContextBuilder withNode(com.mojang.brigadier.tree.CommandNode arg0, com.mojang.brigadier.context.StringRange arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: com.mojang.brigadier.context.ParsedCommandNode.<init>, java.util.List.add, com.mojang.brigadier.context.StringRange.encompassing, com.mojang.brigadier.tree.CommandNode.getRedirectModifier, com.mojang.brigadier.tree.CommandNode.isFork
        // Доступ к полям: com.mojang.brigadier.context.CommandContextBuilder.nodes, com.mojang.brigadier.context.CommandContextBuilder.range, com.mojang.brigadier.context.CommandContextBuilder.modifier, com.mojang.brigadier.context.CommandContextBuilder.forks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.brigadier.context.CommandContextBuilder copy() {
        // Байткод инструкций: 42
        // Вызовы методов: com.mojang.brigadier.context.StringRange.getStart, com.mojang.brigadier.context.CommandContextBuilder.<init>, java.util.Map.putAll, java.util.List.addAll
        // Доступ к полям: com.mojang.brigadier.context.CommandContextBuilder.dispatcher, com.mojang.brigadier.context.CommandContextBuilder.source, com.mojang.brigadier.context.CommandContextBuilder.rootNode, com.mojang.brigadier.context.CommandContextBuilder.range, com.mojang.brigadier.context.CommandContextBuilder.command
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.brigadier.context.CommandContextBuilder withChild(com.mojang.brigadier.context.CommandContextBuilder arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.mojang.brigadier.context.CommandContextBuilder.child
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.brigadier.context.CommandContextBuilder getChild() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.brigadier.context.CommandContextBuilder.child
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.brigadier.context.CommandContextBuilder getLastChild() {
        // Байткод инструкций: 13
        // Вызовы методов: com.mojang.brigadier.context.CommandContextBuilder.getChild
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.brigadier.Command getCommand() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.brigadier.context.CommandContextBuilder.command
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getNodes() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.brigadier.context.CommandContextBuilder.nodes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.brigadier.context.CommandContext build(java.lang.String arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: com.mojang.brigadier.context.CommandContextBuilder.build, com.mojang.brigadier.context.CommandContext.<init>
        // Доступ к полям: com.mojang.brigadier.context.CommandContextBuilder.source, com.mojang.brigadier.context.CommandContextBuilder.arguments, com.mojang.brigadier.context.CommandContextBuilder.command, com.mojang.brigadier.context.CommandContextBuilder.rootNode, com.mojang.brigadier.context.CommandContextBuilder.nodes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.brigadier.CommandDispatcher getDispatcher() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.brigadier.context.CommandContextBuilder.dispatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.brigadier.context.StringRange getRange() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.brigadier.context.CommandContextBuilder.range
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.brigadier.context.SuggestionContext findSuggestionContext(int arg0) {
        // Байткод инструкций: 116
        // Строковые константы: "Can't find node before cursor", "Can't find node before cursor"
        // Вызовы методов: com.mojang.brigadier.context.StringRange.getStart, com.mojang.brigadier.context.StringRange.getEnd, com.mojang.brigadier.context.CommandContextBuilder.findSuggestionContext, java.util.List.isEmpty, java.util.List.size и другие...
        // Доступ к полям: com.mojang.brigadier.context.CommandContextBuilder.range, com.mojang.brigadier.context.CommandContextBuilder.child, com.mojang.brigadier.context.CommandContextBuilder.nodes, com.mojang.brigadier.context.CommandContextBuilder.rootNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
