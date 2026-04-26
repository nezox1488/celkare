package com.mojang.serialization;

// Декомпилировано с демаппингом из: com/mojang/serialization/RecordBuilder.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface RecordBuilder {

    // ========== МЕТОДЫ ==========

    public abstract com.mojang.serialization.DynamicOps ops();

    public abstract com.mojang.serialization.RecordBuilder add(java.lang.Object arg0, java.lang.Object arg1);

    public abstract com.mojang.serialization.RecordBuilder add(java.lang.Object arg0, com.mojang.serialization.DataResult arg1);

    public abstract com.mojang.serialization.RecordBuilder add(com.mojang.serialization.DataResult arg0, com.mojang.serialization.DataResult arg1);

    public abstract com.mojang.serialization.RecordBuilder withErrorsFrom(com.mojang.serialization.DataResult arg0);

    public abstract com.mojang.serialization.RecordBuilder setLifecycle(com.mojang.serialization.Lifecycle arg0);

    public abstract com.mojang.serialization.RecordBuilder mapError(java.util.function.UnaryOperator arg0);

    public abstract com.mojang.serialization.DataResult build(java.lang.Object arg0);

    public com.mojang.serialization.DataResult build(com.mojang.serialization.DataResult arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.serialization.DataResult.flatMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.RecordBuilder add(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.serialization.RecordBuilder.ops, com.mojang.serialization.DynamicOps.createString, com.mojang.serialization.RecordBuilder.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.RecordBuilder add(java.lang.String arg0, com.mojang.serialization.DataResult arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.serialization.RecordBuilder.ops, com.mojang.serialization.DynamicOps.createString, com.mojang.serialization.RecordBuilder.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.RecordBuilder add(java.lang.String arg0, java.lang.Object arg1, com.mojang.serialization.Encoder arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.serialization.RecordBuilder.ops, com.mojang.serialization.Encoder.encodeStart, com.mojang.serialization.RecordBuilder.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
