package com.mojang.serialization;

// Декомпилировано с демаппингом из: com/mojang/serialization/RecordBuilder$AbstractBuilder.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class RecordBuilder$AbstractBuilder implements com.mojang.serialization.RecordBuilder {

    // ========== ПОЛЯ ==========
    private final com.mojang.serialization.DynamicOps ops;
    protected com.mojang.serialization.DataResult builder;

    // ========== МЕТОДЫ ==========

    protected RecordBuilder$AbstractBuilder(com.mojang.serialization.DynamicOps arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>, com.mojang.serialization.RecordBuilder$AbstractBuilder.initBuilder, com.mojang.serialization.Lifecycle.stable, com.mojang.serialization.DataResult.success
        // Доступ к полям: com.mojang.serialization.RecordBuilder$AbstractBuilder.builder, com.mojang.serialization.RecordBuilder$AbstractBuilder.ops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.mojang.serialization.DynamicOps ops() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.serialization.RecordBuilder$AbstractBuilder.ops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract java.lang.Object initBuilder();

    protected abstract com.mojang.serialization.DataResult build(java.lang.Object arg0, java.lang.Object arg1);

    public com.mojang.serialization.DataResult build(java.lang.Object arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.mojang.serialization.DataResult.flatMap, com.mojang.serialization.RecordBuilder$AbstractBuilder.initBuilder, com.mojang.serialization.Lifecycle.stable, com.mojang.serialization.DataResult.success
        // Доступ к полям: com.mojang.serialization.RecordBuilder$AbstractBuilder.builder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.RecordBuilder withErrorsFrom(com.mojang.serialization.DataResult arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.serialization.DataResult.flatMap
        // Доступ к полям: com.mojang.serialization.RecordBuilder$AbstractBuilder.builder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.RecordBuilder setLifecycle(com.mojang.serialization.Lifecycle arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.serialization.DataResult.setLifecycle
        // Доступ к полям: com.mojang.serialization.RecordBuilder$AbstractBuilder.builder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.RecordBuilder mapError(java.util.function.UnaryOperator arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.serialization.DataResult.mapError
        // Доступ к полям: com.mojang.serialization.RecordBuilder$AbstractBuilder.builder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.serialization.DataResult lambda$withErrorsFrom$2(com.mojang.serialization.DataResult arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.serialization.DataResult.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Object lambda$null$1(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.serialization.DataResult lambda$build$0(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.serialization.RecordBuilder$AbstractBuilder.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
