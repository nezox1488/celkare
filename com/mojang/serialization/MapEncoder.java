package com.mojang.serialization;

// Декомпилировано с демаппингом из: com/mojang/serialization/MapEncoder.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface MapEncoder implements com.mojang.serialization.Keyable {

    // ========== МЕТОДЫ ==========

    public abstract com.mojang.serialization.RecordBuilder encode(java.lang.Object arg0, com.mojang.serialization.DynamicOps arg1, com.mojang.serialization.RecordBuilder arg2);

    public com.mojang.serialization.RecordBuilder compressedBuilder(com.mojang.serialization.DynamicOps arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.mojang.serialization.DynamicOps.compressMaps, com.mojang.serialization.MapEncoder.compressor, com.mojang.serialization.MapEncoder.makeCompressedBuilder, com.mojang.serialization.DynamicOps.mapBuilder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.mojang.serialization.KeyCompressor compressor(com.mojang.serialization.DynamicOps arg0);

    public com.mojang.serialization.MapEncoder comap(java.util.function.Function arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.serialization.MapEncoder$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.MapEncoder flatComap(java.util.function.Function arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.serialization.MapEncoder$2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.Encoder encoder() {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.serialization.MapEncoder$3.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.MapEncoder withLifecycle(com.mojang.serialization.Lifecycle arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.serialization.MapEncoder$4.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.serialization.RecordBuilder makeCompressedBuilder(com.mojang.serialization.DynamicOps arg0, com.mojang.serialization.KeyCompressor arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.serialization.MapEncoder$1CompressedRecordBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
