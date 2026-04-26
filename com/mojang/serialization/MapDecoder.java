package com.mojang.serialization;

// Декомпилировано с демаппингом из: com/mojang/serialization/MapDecoder.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface MapDecoder implements com.mojang.serialization.Keyable {

    // ========== МЕТОДЫ ==========

    public abstract com.mojang.serialization.DataResult decode(com.mojang.serialization.DynamicOps arg0, com.mojang.serialization.MapLike arg1);

    public com.mojang.serialization.DataResult compressedDecode(com.mojang.serialization.DynamicOps arg0, java.lang.Object arg1) {
        // Байткод инструкций: 55
        // Строковые константы: "Input is not a list"
        // Вызовы методов: com.mojang.serialization.DynamicOps.compressMaps, com.mojang.serialization.DynamicOps.getList, com.mojang.serialization.DataResult.result, java.util.Optional.isPresent, com.mojang.serialization.DataResult.error и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.mojang.serialization.KeyCompressor compressor(com.mojang.serialization.DynamicOps arg0);

    public com.mojang.serialization.Decoder decoder() {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.serialization.MapDecoder$2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.MapDecoder flatMap(java.util.function.Function arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.serialization.MapDecoder$3.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.MapDecoder map(java.util.function.Function arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.serialization.MapDecoder$4.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.MapDecoder method11(com.mojang.serialization.MapDecoder arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.serialization.MapDecoder$5.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.MapDecoder withLifecycle(com.mojang.serialization.Lifecycle arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.serialization.MapDecoder$6.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.serialization.DataResult lambda$compressedDecode$0(com.mojang.serialization.DynamicOps arg0, com.mojang.serialization.MapLike arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.serialization.MapDecoder.decode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
