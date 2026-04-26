package com.mojang.brigadier.arguments;

// Декомпилировано с демаппингом из: com/mojang/brigadier/arguments/BoolArgumentType.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class BoolArgumentType implements com.mojang.brigadier.arguments.ArgumentType {

    // ========== ПОЛЯ ==========
    private static final java.util.Collection EXAMPLES;

    // ========== МЕТОДЫ ==========

    private BoolArgumentType() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.mojang.brigadier.arguments.BoolArgumentType bool() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.brigadier.arguments.BoolArgumentType.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean getBool(com.mojang.brigadier.context.CommandContext arg0, java.lang.String arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.brigadier.context.CommandContext.getArgument, java.lang.Boolean.booleanValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Boolean parse(com.mojang.brigadier.StringReader arg0) throws com.mojang.brigadier.exceptions.CommandSyntaxException {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.brigadier.StringReader.readBoolean, java.lang.Boolean.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.concurrent.CompletableFuture listSuggestions(com.mojang.brigadier.context.CommandContext arg0, com.mojang.brigadier.suggestion.SuggestionsBuilder arg1) {
        // Байткод инструкций: 25
        // Строковые константы: "true", "true", "false" и еще 1
        // Вызовы методов: com.mojang.brigadier.suggestion.SuggestionsBuilder.getRemaining, java.lang.String.toLowerCase, java.lang.String.startsWith, com.mojang.brigadier.suggestion.SuggestionsBuilder.suggest, com.mojang.brigadier.suggestion.SuggestionsBuilder.buildFuture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection getExamples() {
        // Байткод инструкций: 2
        // Доступ к полям: com.mojang.brigadier.arguments.BoolArgumentType.EXAMPLES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object parse(com.mojang.brigadier.StringReader arg0) throws com.mojang.brigadier.exceptions.CommandSyntaxException {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.brigadier.arguments.BoolArgumentType.parse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
