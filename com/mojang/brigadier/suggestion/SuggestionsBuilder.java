package com.mojang.brigadier.suggestion;

// Декомпилировано с демаппингом из: com/mojang/brigadier/suggestion/SuggestionsBuilder.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class SuggestionsBuilder {

    // ========== ПОЛЯ ==========
    private final java.lang.String input;
    private final int start;
    private final java.lang.String remaining;
    private final java.util.List result;

    // ========== МЕТОДЫ ==========

    public SuggestionsBuilder(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.Object.<init>, java.util.ArrayList.<init>, java.lang.String.substring
        // Доступ к полям: com.mojang.brigadier.suggestion.SuggestionsBuilder.result, com.mojang.brigadier.suggestion.SuggestionsBuilder.input, com.mojang.brigadier.suggestion.SuggestionsBuilder.start, com.mojang.brigadier.suggestion.SuggestionsBuilder.remaining
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getInput() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.brigadier.suggestion.SuggestionsBuilder.input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getStart() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.brigadier.suggestion.SuggestionsBuilder.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getRemaining() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.brigadier.suggestion.SuggestionsBuilder.remaining
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.brigadier.suggestion.Suggestions build() {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.brigadier.suggestion.Suggestions.create
        // Доступ к полям: com.mojang.brigadier.suggestion.SuggestionsBuilder.input, com.mojang.brigadier.suggestion.SuggestionsBuilder.result
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.concurrent.CompletableFuture buildFuture() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.brigadier.suggestion.SuggestionsBuilder.build, java.util.concurrent.CompletableFuture.completedFuture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.brigadier.suggestion.SuggestionsBuilder suggest(java.lang.String arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.String.equals, java.lang.String.length, com.mojang.brigadier.context.StringRange.between, com.mojang.brigadier.suggestion.Suggestion.<init>, java.util.List.add
        // Доступ к полям: com.mojang.brigadier.suggestion.SuggestionsBuilder.remaining, com.mojang.brigadier.suggestion.SuggestionsBuilder.result, com.mojang.brigadier.suggestion.SuggestionsBuilder.start, com.mojang.brigadier.suggestion.SuggestionsBuilder.input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.brigadier.suggestion.SuggestionsBuilder suggest(java.lang.String arg0, com.mojang.brigadier.Message arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.String.equals, java.lang.String.length, com.mojang.brigadier.context.StringRange.between, com.mojang.brigadier.suggestion.Suggestion.<init>, java.util.List.add
        // Доступ к полям: com.mojang.brigadier.suggestion.SuggestionsBuilder.remaining, com.mojang.brigadier.suggestion.SuggestionsBuilder.result, com.mojang.brigadier.suggestion.SuggestionsBuilder.start, com.mojang.brigadier.suggestion.SuggestionsBuilder.input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.brigadier.suggestion.SuggestionsBuilder suggest(int arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.String.length, com.mojang.brigadier.context.StringRange.between, com.mojang.brigadier.suggestion.IntegerSuggestion.<init>, java.util.List.add
        // Доступ к полям: com.mojang.brigadier.suggestion.SuggestionsBuilder.result, com.mojang.brigadier.suggestion.SuggestionsBuilder.start, com.mojang.brigadier.suggestion.SuggestionsBuilder.input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.brigadier.suggestion.SuggestionsBuilder suggest(int arg0, com.mojang.brigadier.Message arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.String.length, com.mojang.brigadier.context.StringRange.between, com.mojang.brigadier.suggestion.IntegerSuggestion.<init>, java.util.List.add
        // Доступ к полям: com.mojang.brigadier.suggestion.SuggestionsBuilder.result, com.mojang.brigadier.suggestion.SuggestionsBuilder.start, com.mojang.brigadier.suggestion.SuggestionsBuilder.input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.brigadier.suggestion.SuggestionsBuilder add(com.mojang.brigadier.suggestion.SuggestionsBuilder arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.List.addAll
        // Доступ к полям: com.mojang.brigadier.suggestion.SuggestionsBuilder.result
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.brigadier.suggestion.SuggestionsBuilder createOffset(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.brigadier.suggestion.SuggestionsBuilder.<init>
        // Доступ к полям: com.mojang.brigadier.suggestion.SuggestionsBuilder.input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.brigadier.suggestion.SuggestionsBuilder restart() {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.brigadier.suggestion.SuggestionsBuilder.<init>
        // Доступ к полям: com.mojang.brigadier.suggestion.SuggestionsBuilder.input, com.mojang.brigadier.suggestion.SuggestionsBuilder.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
