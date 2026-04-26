package com.mojang.brigadier.builder;

// Декомпилировано с демаппингом из: com/mojang/brigadier/builder/ArgumentBuilder.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class ArgumentBuilder {

    // ========== ПОЛЯ ==========
    private final com.mojang.brigadier.tree.RootCommandNode arguments;
    private com.mojang.brigadier.Command command;
    private java.util.function.Predicate requirement;
    private com.mojang.brigadier.tree.CommandNode target;
    private com.mojang.brigadier.RedirectModifier modifier;
    private boolean forks;

    // ========== МЕТОДЫ ==========

    public ArgumentBuilder() {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Object.<init>, com.mojang.brigadier.tree.RootCommandNode.<init>
        // Доступ к полям: com.mojang.brigadier.builder.ArgumentBuilder.arguments, com.mojang.brigadier.builder.ArgumentBuilder.requirement, com.mojang.brigadier.builder.ArgumentBuilder.modifier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract com.mojang.brigadier.builder.ArgumentBuilder getThis();

    public com.mojang.brigadier.builder.ArgumentBuilder then(com.mojang.brigadier.builder.ArgumentBuilder arg0) {
        // Байткод инструкций: 17
        // Строковые константы: "Cannot add children to a redir..."
        // Вызовы методов: java.lang.IllegalStateException.<init>, com.mojang.brigadier.builder.ArgumentBuilder.build, com.mojang.brigadier.tree.RootCommandNode.addChild, com.mojang.brigadier.builder.ArgumentBuilder.getThis
        // Доступ к полям: com.mojang.brigadier.builder.ArgumentBuilder.target, com.mojang.brigadier.builder.ArgumentBuilder.arguments
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.brigadier.builder.ArgumentBuilder then(com.mojang.brigadier.tree.CommandNode arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "Cannot add children to a redir..."
        // Вызовы методов: java.lang.IllegalStateException.<init>, com.mojang.brigadier.tree.RootCommandNode.addChild, com.mojang.brigadier.builder.ArgumentBuilder.getThis
        // Доступ к полям: com.mojang.brigadier.builder.ArgumentBuilder.target, com.mojang.brigadier.builder.ArgumentBuilder.arguments
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection getArguments() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.brigadier.tree.RootCommandNode.getChildren
        // Доступ к полям: com.mojang.brigadier.builder.ArgumentBuilder.arguments
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.brigadier.builder.ArgumentBuilder executes(com.mojang.brigadier.Command arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.brigadier.builder.ArgumentBuilder.getThis
        // Доступ к полям: com.mojang.brigadier.builder.ArgumentBuilder.command
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.brigadier.Command getCommand() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.brigadier.builder.ArgumentBuilder.command
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.brigadier.builder.ArgumentBuilder requires(java.util.function.Predicate arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.brigadier.builder.ArgumentBuilder.getThis
        // Доступ к полям: com.mojang.brigadier.builder.ArgumentBuilder.requirement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.function.Predicate getRequirement() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.brigadier.builder.ArgumentBuilder.requirement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.brigadier.builder.ArgumentBuilder redirect(com.mojang.brigadier.tree.CommandNode arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.brigadier.builder.ArgumentBuilder.forward
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.brigadier.builder.ArgumentBuilder redirect(com.mojang.brigadier.tree.CommandNode arg0, com.mojang.brigadier.SingleRedirectModifier arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: com.mojang.brigadier.builder.ArgumentBuilder.forward
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.brigadier.builder.ArgumentBuilder fork(com.mojang.brigadier.tree.CommandNode arg0, com.mojang.brigadier.RedirectModifier arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.brigadier.builder.ArgumentBuilder.forward
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.brigadier.builder.ArgumentBuilder forward(com.mojang.brigadier.tree.CommandNode arg0, com.mojang.brigadier.RedirectModifier arg1, boolean arg2) {
        // Байткод инструкций: 23
        // Строковые константы: "Cannot forward a node with chi..."
        // Вызовы методов: com.mojang.brigadier.tree.RootCommandNode.getChildren, java.util.Collection.isEmpty, java.lang.IllegalStateException.<init>, com.mojang.brigadier.builder.ArgumentBuilder.getThis
        // Доступ к полям: com.mojang.brigadier.builder.ArgumentBuilder.arguments, com.mojang.brigadier.builder.ArgumentBuilder.target, com.mojang.brigadier.builder.ArgumentBuilder.modifier, com.mojang.brigadier.builder.ArgumentBuilder.forks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.brigadier.tree.CommandNode getRedirect() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.brigadier.builder.ArgumentBuilder.target
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.brigadier.RedirectModifier getRedirectModifier() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.brigadier.builder.ArgumentBuilder.modifier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isFork() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.brigadier.builder.ArgumentBuilder.forks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract com.mojang.brigadier.tree.CommandNode build();

    private static java.util.Collection lambda$redirect$1(com.mojang.brigadier.SingleRedirectModifier arg0, com.mojang.brigadier.context.CommandContext arg1) throws com.mojang.brigadier.exceptions.CommandSyntaxException {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.brigadier.SingleRedirectModifier.apply, java.util.Collections.singleton
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean lambda$new$0(java.lang.Object arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
