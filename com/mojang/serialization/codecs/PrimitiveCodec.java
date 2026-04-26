package com.mojang.serialization.codecs;

// Декомпилировано с демаппингом из: com/mojang/serialization/codecs/PrimitiveCodec.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface PrimitiveCodec implements com.mojang.serialization.Codec {

    // ========== МЕТОДЫ ==========

    public abstract com.mojang.serialization.DataResult read(com.mojang.serialization.DynamicOps arg0, java.lang.Object arg1);

    public abstract java.lang.Object write(com.mojang.serialization.DynamicOps arg0, java.lang.Object arg1);

    public com.mojang.serialization.DataResult decode(com.mojang.serialization.DynamicOps arg0, java.lang.Object arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.serialization.codecs.PrimitiveCodec.read, com.mojang.serialization.DataResult.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult encode(java.lang.Object arg0, com.mojang.serialization.DynamicOps arg1, java.lang.Object arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.serialization.codecs.PrimitiveCodec.write, com.mojang.serialization.DynamicOps.mergeToPrimitive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.datafixers.util.Pair lambda$decode$0(com.mojang.serialization.DynamicOps arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.serialization.DynamicOps.empty, com.mojang.datafixers.util.Pair.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
