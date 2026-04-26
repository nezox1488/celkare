package com.mojang.brigadier.context;

// Декомпилировано с демаппингом из: com/mojang/brigadier/context/CommandContext.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class CommandContext {

    // ========== ПОЛЯ ==========
    private static final java.util.Map PRIMITIVE_TO_WRAPPER;
    private final java.lang.Object source;
    private final java.lang.String input;
    private final com.mojang.brigadier.Command command;
    private final java.util.Map arguments;
    private final com.mojang.brigadier.tree.CommandNode rootNode;
    private final java.util.List nodes;
    private final com.mojang.brigadier.context.StringRange range;
    private final com.mojang.brigadier.context.CommandContext child;
    private final com.mojang.brigadier.RedirectModifier modifier;
    private final boolean forks;

    // ========== МЕТОДЫ ==========

    public CommandContext(java.lang.Object arg0, java.lang.String arg1, java.util.Map arg2, com.mojang.brigadier.Command arg3, com.mojang.brigadier.tree.CommandNode arg4, java.util.List arg5, com.mojang.brigadier.context.StringRange arg6, com.mojang.brigadier.context.CommandContext arg7, com.mojang.brigadier.RedirectModifier arg8, boolean arg9) {
        // Байткод инструкций: 33
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.mojang.brigadier.context.CommandContext.source, com.mojang.brigadier.context.CommandContext.input, com.mojang.brigadier.context.CommandContext.arguments, com.mojang.brigadier.context.CommandContext.command, com.mojang.brigadier.context.CommandContext.rootNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.mojang.brigadier.context.CommandContext copyFor(java.lang.Object arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: com.mojang.brigadier.context.CommandContext.<init>
        // Доступ к полям: com.mojang.brigadier.context.CommandContext.source, com.mojang.brigadier.context.CommandContext.input, com.mojang.brigadier.context.CommandContext.arguments, com.mojang.brigadier.context.CommandContext.command, com.mojang.brigadier.context.CommandContext.rootNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.brigadier.context.CommandContext getChild() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.brigadier.context.CommandContext.child
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.brigadier.context.CommandContext getLastChild() {
        // Байткод инструкций: 13
        // Вызовы методов: com.mojang.brigadier.context.CommandContext.getChild
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.brigadier.Command getCommand() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.brigadier.context.CommandContext.command
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getSource() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.brigadier.context.CommandContext.source
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getArgument(java.lang.String arg0, java.lang.Class arg1) {
        // Байткод инструкций: 60
        // Строковые константы: "No such argument '", "' exists on this command", "Argument '" и еще 2
        // Вызовы методов: java.util.Map.get, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: com.mojang.brigadier.context.CommandContext.arguments, com.mojang.brigadier.context.CommandContext.PRIMITIVE_TO_WRAPPER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 97
        // Вызовы методов: java.util.Map.equals, com.mojang.brigadier.tree.CommandNode.equals, java.util.List.size, java.util.List.equals, java.lang.Object.equals и другие...
        // Доступ к полям: com.mojang.brigadier.context.CommandContext.arguments, com.mojang.brigadier.context.CommandContext.rootNode, com.mojang.brigadier.context.CommandContext.nodes, com.mojang.brigadier.context.CommandContext.command, com.mojang.brigadier.context.CommandContext.source
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 60
        // Вызовы методов: java.lang.Object.hashCode, java.util.Map.hashCode, com.mojang.brigadier.tree.CommandNode.hashCode, java.util.List.hashCode, com.mojang.brigadier.context.CommandContext.hashCode и другие...
        // Доступ к полям: com.mojang.brigadier.context.CommandContext.source, com.mojang.brigadier.context.CommandContext.arguments, com.mojang.brigadier.context.CommandContext.command, com.mojang.brigadier.context.CommandContext.rootNode, com.mojang.brigadier.context.CommandContext.nodes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.mojang.brigadier.RedirectModifier getRedirectModifier() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.brigadier.context.CommandContext.modifier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.brigadier.context.StringRange getRange() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.brigadier.context.CommandContext.range
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getInput() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.brigadier.context.CommandContext.input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.brigadier.tree.CommandNode getRootNode() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.brigadier.context.CommandContext.rootNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getNodes() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.brigadier.context.CommandContext.nodes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hasNodes() {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.List.isEmpty
        // Доступ к полям: com.mojang.brigadier.context.CommandContext.nodes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isForked() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.brigadier.context.CommandContext.forks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
