package com.mojang.serialization;

// Декомпилировано с демаппингом из: com/mojang/serialization/JsonOps$ArrayBuilder.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class JsonOps$ArrayBuilder implements com.mojang.serialization.ListBuilder {

    // ========== ПОЛЯ ==========
    private com.mojang.serialization.DataResult builder;

    // ========== МЕТОДЫ ==========

    private JsonOps$ArrayBuilder() {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Object.<init>, com.google.gson.JsonArray.<init>, com.mojang.serialization.Lifecycle.stable, com.mojang.serialization.DataResult.success
        // Доступ к полям: com.mojang.serialization.JsonOps$ArrayBuilder.builder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.mojang.serialization.DynamicOps ops() {
        // Байткод инструкций: 2
        // Доступ к полям: com.mojang.serialization.JsonOps.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.ListBuilder add(com.google.gson.JsonElement arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.serialization.DataResult.map
        // Доступ к полям: com.mojang.serialization.JsonOps$ArrayBuilder.builder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.ListBuilder add(com.mojang.serialization.DataResult arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.serialization.DataResult.apply2stable
        // Доступ к полям: com.mojang.serialization.JsonOps$ArrayBuilder.builder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.ListBuilder withErrorsFrom(com.mojang.serialization.DataResult arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.serialization.DataResult.flatMap
        // Доступ к полям: com.mojang.serialization.JsonOps$ArrayBuilder.builder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.ListBuilder mapError(java.util.function.UnaryOperator arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.serialization.DataResult.mapError
        // Доступ к полям: com.mojang.serialization.JsonOps$ArrayBuilder.builder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult build(com.google.gson.JsonElement arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.mojang.serialization.DataResult.flatMap, com.google.gson.JsonArray.<init>, com.mojang.serialization.Lifecycle.stable, com.mojang.serialization.DataResult.success
        // Доступ к полям: com.mojang.serialization.JsonOps$ArrayBuilder.builder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.ListBuilder add(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.serialization.JsonOps$ArrayBuilder.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult build(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.serialization.JsonOps$ArrayBuilder.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.serialization.DataResult lambda$build$4(com.google.gson.JsonElement arg0, com.google.gson.JsonArray arg1) {
        // Байткод инструкций: 41
        // Строковые константы: "Cannot append a list to not a ..."
        // Вызовы методов: com.mojang.serialization.JsonOps$ArrayBuilder.ops, com.mojang.serialization.DynamicOps.empty, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.serialization.DataResult lambda$withErrorsFrom$3(com.mojang.serialization.DataResult arg0, com.google.gson.JsonArray arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.serialization.DataResult.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.google.gson.JsonArray lambda$null$2(com.google.gson.JsonArray arg0, java.lang.Object arg1) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.google.gson.JsonArray lambda$add$1(com.google.gson.JsonArray arg0, com.google.gson.JsonElement arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.gson.JsonArray.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.google.gson.JsonArray lambda$add$0(com.google.gson.JsonElement arg0, com.google.gson.JsonArray arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.gson.JsonArray.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    JsonOps$ArrayBuilder(com.mojang.serialization.JsonOps$1 arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.mojang.serialization.JsonOps$ArrayBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
