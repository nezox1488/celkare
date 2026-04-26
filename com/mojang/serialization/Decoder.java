package com.mojang.serialization;

// Декомпилировано с демаппингом из: com/mojang/serialization/Decoder.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface Decoder {

    // ========== МЕТОДЫ ==========

    public abstract com.mojang.serialization.DataResult decode(com.mojang.serialization.DynamicOps arg0, java.lang.Object arg1);

    public com.mojang.serialization.DataResult parse(com.mojang.serialization.DynamicOps arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.serialization.Decoder.decode, com.mojang.serialization.DataResult.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult decode(com.mojang.serialization.Dynamic arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.serialization.Dynamic.getOps, com.mojang.serialization.Dynamic.getValue, com.mojang.serialization.Decoder.decode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.DataResult parse(com.mojang.serialization.Dynamic arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.serialization.Decoder.decode, com.mojang.serialization.DataResult.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.Decoder$Terminal terminal() {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.Decoder$Boxed boxed() {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.Decoder$Simple simple() {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.MapDecoder fieldOf(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.serialization.codecs.FieldDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.Decoder flatMap(java.util.function.Function arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.serialization.Decoder$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.Decoder map(java.util.function.Function arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.serialization.Decoder$2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.Decoder promotePartial(java.util.function.Consumer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.serialization.Decoder$3.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.Decoder withLifecycle(com.mojang.serialization.Lifecycle arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.serialization.Decoder$4.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.serialization.Decoder ofTerminal(com.mojang.serialization.Decoder$Terminal arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.serialization.Decoder$Terminal.decoder, java.util.function.Function.identity, com.mojang.serialization.Decoder.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.serialization.Decoder ofBoxed(com.mojang.serialization.Decoder$Boxed arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.serialization.Decoder$Boxed.decoder, java.util.function.Function.identity, com.mojang.serialization.Decoder.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.serialization.Decoder ofSimple(com.mojang.serialization.Decoder$Simple arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.serialization.Decoder$Simple.decoder, java.util.function.Function.identity, com.mojang.serialization.Decoder.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.serialization.MapDecoder unit(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.serialization.Decoder.unit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.serialization.MapDecoder unit(java.util.function.Supplier arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.serialization.Decoder$5.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.serialization.Decoder error(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.serialization.Decoder$6.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Object lambda$unit$0(java.lang.Object arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
