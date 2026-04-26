package com.mojang.brigadier;

// Декомпилировано с демаппингом из: com/mojang/brigadier/CommandDispatcher.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class CommandDispatcher {

    // ========== ПОЛЯ ==========
    public static final java.lang.String ARGUMENT_SEPARATOR = " ";
    public static final char ARGUMENT_SEPARATOR_CHAR = 32;
    private static final java.lang.String USAGE_OPTIONAL_OPEN = "[";
    private static final java.lang.String USAGE_OPTIONAL_CLOSE = "]";
    private static final java.lang.String USAGE_REQUIRED_OPEN = "(";
    private static final java.lang.String USAGE_REQUIRED_CLOSE = ")";
    private static final java.lang.String USAGE_OR = "|";
    private final com.mojang.brigadier.tree.RootCommandNode root;
    private final java.util.function.Predicate hasCommand;
    private com.mojang.brigadier.ResultConsumer consumer;

    // ========== МЕТОДЫ ==========

    public CommandDispatcher(com.mojang.brigadier.tree.RootCommandNode arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>, com.mojang.brigadier.CommandDispatcher$1.<init>
        // Доступ к полям: com.mojang.brigadier.CommandDispatcher.hasCommand, com.mojang.brigadier.CommandDispatcher.consumer, com.mojang.brigadier.CommandDispatcher.root
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CommandDispatcher() {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.brigadier.tree.RootCommandNode.<init>, com.mojang.brigadier.CommandDispatcher.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.mojang.brigadier.tree.LiteralCommandNode register(com.mojang.brigadier.builder.LiteralArgumentBuilder arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.brigadier.builder.LiteralArgumentBuilder.build, com.mojang.brigadier.tree.RootCommandNode.addChild
        // Доступ к полям: com.mojang.brigadier.CommandDispatcher.root
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setConsumer(com.mojang.brigadier.ResultConsumer arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.mojang.brigadier.CommandDispatcher.consumer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int execute(java.lang.String arg0, java.lang.Object arg1) throws com.mojang.brigadier.exceptions.CommandSyntaxException {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.brigadier.StringReader.<init>, com.mojang.brigadier.CommandDispatcher.execute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int execute(com.mojang.brigadier.StringReader arg0, java.lang.Object arg1) throws com.mojang.brigadier.exceptions.CommandSyntaxException {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.brigadier.CommandDispatcher.parse, com.mojang.brigadier.CommandDispatcher.execute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int execute(com.mojang.brigadier.ParseResults arg0) throws com.mojang.brigadier.exceptions.CommandSyntaxException {
        // Байткод инструкций: 231
        // Вызовы методов: com.mojang.brigadier.ParseResults.getReader, com.mojang.brigadier.ImmutableStringReader.canRead, com.mojang.brigadier.ParseResults.getExceptions, java.util.Map.size, java.util.Map.values и другие...
        // Доступ к полям: com.mojang.brigadier.exceptions.CommandSyntaxException.BUILT_IN_EXCEPTIONS, com.mojang.brigadier.CommandDispatcher.consumer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.mojang.brigadier.ParseResults parse(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.brigadier.StringReader.<init>, com.mojang.brigadier.CommandDispatcher.parse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.brigadier.ParseResults parse(com.mojang.brigadier.StringReader arg0, java.lang.Object arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: com.mojang.brigadier.StringReader.getCursor, com.mojang.brigadier.context.CommandContextBuilder.<init>, com.mojang.brigadier.CommandDispatcher.parseNodes
        // Доступ к полям: com.mojang.brigadier.CommandDispatcher.root
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.brigadier.ParseResults parseNodes(com.mojang.brigadier.tree.CommandNode arg0, com.mojang.brigadier.StringReader arg1, com.mojang.brigadier.context.CommandContextBuilder arg2) {
        // Байткод инструкций: 209
        // Вызовы методов: com.mojang.brigadier.context.CommandContextBuilder.getSource, com.mojang.brigadier.StringReader.getCursor, com.mojang.brigadier.tree.CommandNode.getRelevantNodes, java.util.Collection.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: com.mojang.brigadier.exceptions.CommandSyntaxException.BUILT_IN_EXCEPTIONS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String[] getAllUsage(com.mojang.brigadier.tree.CommandNode arg0, java.lang.Object arg1, boolean arg2) {
        // Байткод инструкций: 18
        // Строковые константы: ""
        // Вызовы методов: java.util.ArrayList.<init>, com.mojang.brigadier.CommandDispatcher.getAllUsage, java.util.ArrayList.size, java.util.ArrayList.toArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void getAllUsage(com.mojang.brigadier.tree.CommandNode arg0, java.lang.Object arg1, java.util.ArrayList arg2, java.lang.String arg3, boolean arg4) {
        // Байткод инструкций: 115
        // Строковые константы: "...", "-> ", " " и еще 2
        // Вызовы методов: com.mojang.brigadier.tree.CommandNode.canUse, com.mojang.brigadier.tree.CommandNode.getCommand, java.util.ArrayList.add, com.mojang.brigadier.tree.CommandNode.getRedirect, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: com.mojang.brigadier.CommandDispatcher.root
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Map getSmartUsage(com.mojang.brigadier.tree.CommandNode arg0, java.lang.Object arg1) {
        // Байткод инструкций: 44
        // Вызовы методов: java.util.LinkedHashMap.<init>, com.mojang.brigadier.tree.CommandNode.getCommand, com.mojang.brigadier.tree.CommandNode.getChildren, java.util.Collection.iterator, java.util.Iterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String getSmartUsage(com.mojang.brigadier.tree.CommandNode arg0, java.lang.Object arg1, boolean arg2, boolean arg3) {
        // Байткод инструкций: 257
        // Строковые константы: "[", "]", "[" и еще 12
        // Вызовы методов: com.mojang.brigadier.tree.CommandNode.canUse, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.mojang.brigadier.tree.CommandNode.getUsageText, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.mojang.brigadier.CommandDispatcher.root
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.concurrent.CompletableFuture getCompletionSuggestions(com.mojang.brigadier.ParseResults arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.brigadier.ParseResults.getReader, com.mojang.brigadier.ImmutableStringReader.getTotalLength, com.mojang.brigadier.CommandDispatcher.getCompletionSuggestions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.concurrent.CompletableFuture getCompletionSuggestions(com.mojang.brigadier.ParseResults arg0, int arg1) {
        // Байткод инструкций: 83
        // Вызовы методов: com.mojang.brigadier.ParseResults.getContext, com.mojang.brigadier.context.CommandContextBuilder.findSuggestionContext, java.lang.Math.min, com.mojang.brigadier.ParseResults.getReader, com.mojang.brigadier.ImmutableStringReader.getString и другие...
        // Доступ к полям: com.mojang.brigadier.context.SuggestionContext.parent, com.mojang.brigadier.context.SuggestionContext.startPos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.brigadier.tree.RootCommandNode getRoot() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.brigadier.CommandDispatcher.root
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection getPath(com.mojang.brigadier.tree.CommandNode arg0) {
        // Байткод инструкций: 67
        // Вызовы методов: java.util.ArrayList.<init>, com.mojang.brigadier.CommandDispatcher.addPaths, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: com.mojang.brigadier.CommandDispatcher.root
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.brigadier.tree.CommandNode findNode(java.util.Collection arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.mojang.brigadier.tree.CommandNode.getChild
        // Доступ к полям: com.mojang.brigadier.CommandDispatcher.root
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void findAmbiguities(com.mojang.brigadier.AmbiguityConsumer arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.brigadier.tree.RootCommandNode.findAmbiguities
        // Доступ к полям: com.mojang.brigadier.CommandDispatcher.root
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void addPaths(com.mojang.brigadier.tree.CommandNode arg0, java.util.List arg1, java.util.List arg2) {
        // Байткод инструкций: 33
        // Вызовы методов: java.util.ArrayList.<init>, java.util.List.add, com.mojang.brigadier.tree.CommandNode.getChildren, java.util.Collection.iterator, java.util.Iterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$getCompletionSuggestions$3(java.util.concurrent.CompletableFuture[] arg0, java.util.concurrent.CompletableFuture arg1, java.lang.String arg2) {
        // Байткод инструкций: 34
        // Вызовы методов: java.util.ArrayList.<init>, java.util.concurrent.CompletableFuture.join, java.util.List.add, com.mojang.brigadier.suggestion.Suggestions.merge, java.util.concurrent.CompletableFuture.complete
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean lambda$getSmartUsage$2(java.lang.Object arg0, com.mojang.brigadier.tree.CommandNode arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.brigadier.tree.CommandNode.canUse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static int lambda$parseNodes$1(com.mojang.brigadier.ParseResults arg0, com.mojang.brigadier.ParseResults arg1) {
        // Байткод инструкций: 46
        // Вызовы методов: com.mojang.brigadier.ParseResults.getReader, com.mojang.brigadier.ImmutableStringReader.canRead, com.mojang.brigadier.ParseResults.getExceptions, java.util.Map.isEmpty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static void lambda$new$0(com.mojang.brigadier.context.CommandContext arg0, boolean arg1, int arg2) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.util.function.Predicate access$000(com.mojang.brigadier.CommandDispatcher arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.brigadier.CommandDispatcher.hasCommand
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
