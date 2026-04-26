package com.mojang.serialization.codecs;

// Декомпилировано с демаппингом из: com/mojang/serialization/codecs/RecordCodecBuilder.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class RecordCodecBuilder implements com.mojang.datafixers.kinds.App {

    // ========== ПОЛЯ ==========
    private final java.util.function.Function getter;
    private final java.util.function.Function encoder;
    private final com.mojang.serialization.MapDecoder decoder;

    // ========== МЕТОДЫ ==========

    public static com.mojang.serialization.codecs.RecordCodecBuilder unbox(com.mojang.datafixers.kinds.App arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private RecordCodecBuilder(java.util.function.Function arg0, java.util.function.Function arg1, com.mojang.serialization.MapDecoder arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.mojang.serialization.codecs.RecordCodecBuilder.getter, com.mojang.serialization.codecs.RecordCodecBuilder.encoder, com.mojang.serialization.codecs.RecordCodecBuilder.decoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.mojang.serialization.codecs.RecordCodecBuilder$Instance instance() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.serialization.codecs.RecordCodecBuilder$Instance.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.serialization.codecs.RecordCodecBuilder method7(java.util.function.Function arg0, java.lang.String arg1, com.mojang.serialization.Codec arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.serialization.Codec.fieldOf, com.mojang.serialization.codecs.RecordCodecBuilder.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.serialization.codecs.RecordCodecBuilder method7(java.util.function.Function arg0, com.mojang.serialization.MapCodec arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.serialization.codecs.RecordCodecBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.serialization.codecs.RecordCodecBuilder point(java.lang.Object arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.serialization.Decoder.unit, com.mojang.serialization.codecs.RecordCodecBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.serialization.codecs.RecordCodecBuilder stable(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.serialization.Lifecycle.stable, com.mojang.serialization.codecs.RecordCodecBuilder.point
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.serialization.codecs.RecordCodecBuilder deprecated(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.serialization.Lifecycle.deprecated, com.mojang.serialization.codecs.RecordCodecBuilder.point
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.serialization.codecs.RecordCodecBuilder point(java.lang.Object arg0, com.mojang.serialization.Lifecycle arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.mojang.serialization.Decoder.unit, com.mojang.serialization.MapDecoder.withLifecycle, com.mojang.serialization.codecs.RecordCodecBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.serialization.Codec create(java.util.function.Function arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.serialization.codecs.RecordCodecBuilder.instance, java.util.function.Function.apply, com.mojang.serialization.codecs.RecordCodecBuilder.build, com.mojang.serialization.MapCodec.codec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.serialization.MapCodec mapCodec(java.util.function.Function arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.serialization.codecs.RecordCodecBuilder.instance, java.util.function.Function.apply, com.mojang.serialization.codecs.RecordCodecBuilder.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.serialization.codecs.RecordCodecBuilder dependent(java.util.function.Function arg0, com.mojang.serialization.MapEncoder arg1, java.util.function.Function arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: com.mojang.serialization.codecs.RecordCodecBuilder$1.<init>, com.mojang.serialization.codecs.RecordCodecBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.serialization.MapCodec build(com.mojang.datafixers.kinds.App arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.serialization.codecs.RecordCodecBuilder.unbox, com.mojang.serialization.codecs.RecordCodecBuilder$2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.serialization.MapEncoder lambda$dependent$5(com.mojang.serialization.MapEncoder arg0, java.lang.Object arg1) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.serialization.MapEncoder lambda$point$4(com.mojang.serialization.Lifecycle arg0, java.lang.Object arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.serialization.Encoder.empty, com.mojang.serialization.MapEncoder.withLifecycle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Object lambda$point$3(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.serialization.MapEncoder lambda$point$2(java.lang.Object arg0) {
        // Байткод инструкций: 2
        // Вызовы методов: com.mojang.serialization.Encoder.empty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Object lambda$point$1(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.serialization.MapEncoder lambda$of$0(com.mojang.serialization.MapCodec arg0, java.lang.Object arg1) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.mojang.serialization.MapDecoder access$000(com.mojang.serialization.codecs.RecordCodecBuilder arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.serialization.codecs.RecordCodecBuilder.decoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.function.Function access$100(com.mojang.serialization.codecs.RecordCodecBuilder arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.serialization.codecs.RecordCodecBuilder.encoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    RecordCodecBuilder(java.util.function.Function arg0, java.util.function.Function arg1, com.mojang.serialization.MapDecoder arg2, com.mojang.serialization.codecs.RecordCodecBuilder$1 arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.serialization.codecs.RecordCodecBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.util.function.Function access$300(com.mojang.serialization.codecs.RecordCodecBuilder arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.serialization.codecs.RecordCodecBuilder.getter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
