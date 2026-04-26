package com.mojang.serialization;

// Декомпилировано с демаппингом из: com/mojang/serialization/ListBuilder.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface ListBuilder {

    // ========== МЕТОДЫ ==========

    public abstract com.mojang.serialization.DynamicOps ops();

    public abstract com.mojang.serialization.DataResult build(java.lang.Object arg0);

    public abstract com.mojang.serialization.ListBuilder add(java.lang.Object arg0);

    public abstract com.mojang.serialization.ListBuilder add(com.mojang.serialization.DataResult arg0);

    public abstract com.mojang.serialization.ListBuilder withErrorsFrom(com.mojang.serialization.DataResult arg0);

    public abstract com.mojang.serialization.ListBuilder mapError(java.util.function.UnaryOperator arg0);

    public com.mojang.serialization.DataResult build(com.mojang.serialization.DataResult arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.serialization.DataResult.flatMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.ListBuilder add(java.lang.Object arg0, com.mojang.serialization.Encoder arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.serialization.ListBuilder.ops, com.mojang.serialization.Encoder.encodeStart, com.mojang.serialization.ListBuilder.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.ListBuilder addAll(java.lang.Iterable arg0, com.mojang.serialization.Encoder arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Iterable.forEach
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$addAll$0(com.mojang.serialization.Encoder arg0, java.lang.Object arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.mojang.serialization.ListBuilder.ops, com.mojang.serialization.DynamicOps.empty, com.mojang.serialization.Encoder.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
