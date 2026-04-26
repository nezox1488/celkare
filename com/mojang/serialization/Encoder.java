package com.mojang.serialization;

// Декомпилировано с демаппингом из: com/mojang/serialization/Encoder.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface Encoder {

    // ========== МЕТОДЫ ==========

    public abstract com.mojang.serialization.DataResult encode(java.lang.Object arg0, com.mojang.serialization.DynamicOps arg1, java.lang.Object arg2);

    public com.mojang.serialization.DataResult encodeStart(com.mojang.serialization.DynamicOps arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.serialization.DynamicOps.empty, com.mojang.serialization.Encoder.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.MapEncoder fieldOf(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.serialization.codecs.FieldEncoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.Encoder comap(java.util.function.Function arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.serialization.Encoder$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.Encoder flatComap(java.util.function.Function arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.serialization.Encoder$2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.Encoder withLifecycle(com.mojang.serialization.Lifecycle arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.serialization.Encoder$3.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.serialization.MapEncoder empty() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.serialization.Encoder$4.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.serialization.Encoder error(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.serialization.Encoder$5.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
