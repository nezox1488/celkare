package com.viaversion.viaversion.libs.kyori.adventure.sound;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/sound/SoundImpl$BuilderImpl.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class SoundImpl$BuilderImpl implements com.viaversion.viaversion.libs.kyori.adventure.sound.Sound$Builder {

    // ========== ПОЛЯ ==========
    private static final float DEFAULT_VOLUME = 1.0;
    private static final float DEFAULT_PITCH = 1.0;
    private com.viaversion.viaversion.libs.kyori.adventure.key.Key eagerType;
    private java.util.function.Supplier lazyType;
    private com.viaversion.viaversion.libs.kyori.adventure.sound.Sound$Source source;
    private float volume;
    private float pitch;
    private java.util.OptionalLong seed;

    // ========== МЕТОДЫ ==========

    SoundImpl$BuilderImpl() {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>, java.util.OptionalLong.empty
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.sound.Sound$Source.MASTER, com.viaversion.viaversion.libs.kyori.adventure.sound.SoundImpl$BuilderImpl.source, com.viaversion.viaversion.libs.kyori.adventure.sound.SoundImpl$BuilderImpl.volume, com.viaversion.viaversion.libs.kyori.adventure.sound.SoundImpl$BuilderImpl.pitch, com.viaversion.viaversion.libs.kyori.adventure.sound.SoundImpl$BuilderImpl.seed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    SoundImpl$BuilderImpl(com.viaversion.viaversion.libs.kyori.adventure.sound.Sound arg0) {
        // Байткод инструкций: 66
        // Строковые константы: "Unknown sound type ", ", must be Eager or Lazy"
        // Вызовы методов: java.lang.Object.<init>, java.util.OptionalLong.empty, com.viaversion.viaversion.libs.kyori.adventure.sound.SoundImpl$BuilderImpl.type, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.sound.Sound$Source.MASTER, com.viaversion.viaversion.libs.kyori.adventure.sound.SoundImpl$BuilderImpl.source, com.viaversion.viaversion.libs.kyori.adventure.sound.SoundImpl$BuilderImpl.volume, com.viaversion.viaversion.libs.kyori.adventure.sound.SoundImpl$BuilderImpl.pitch, com.viaversion.viaversion.libs.kyori.adventure.sound.SoundImpl$BuilderImpl.seed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.kyori.adventure.sound.Sound$Builder type(com.viaversion.viaversion.libs.kyori.adventure.key.Key arg0) {
        // Байткод инструкций: 11
        // Строковые константы: "type"
        // Вызовы методов: java.util.Objects.requireNonNull
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.sound.SoundImpl$BuilderImpl.eagerType, com.viaversion.viaversion.libs.kyori.adventure.sound.SoundImpl$BuilderImpl.lazyType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.sound.Sound$Builder type(com.viaversion.viaversion.libs.kyori.adventure.sound.Sound$Type arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "type", "type.key()"
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.kyori.adventure.sound.Sound$Type.key
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.sound.SoundImpl$BuilderImpl.eagerType, com.viaversion.viaversion.libs.kyori.adventure.sound.SoundImpl$BuilderImpl.lazyType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.sound.Sound$Builder type(java.util.function.Supplier arg0) {
        // Байткод инструкций: 11
        // Строковые константы: "typeSupplier"
        // Вызовы методов: java.util.Objects.requireNonNull
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.sound.SoundImpl$BuilderImpl.lazyType, com.viaversion.viaversion.libs.kyori.adventure.sound.SoundImpl$BuilderImpl.eagerType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.sound.Sound$Builder source(com.viaversion.viaversion.libs.kyori.adventure.sound.Sound$Source arg0) {
        // Байткод инструкций: 8
        // Строковые константы: "source"
        // Вызовы методов: java.util.Objects.requireNonNull
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.sound.SoundImpl$BuilderImpl.source
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.sound.Sound$Builder source(com.viaversion.viaversion.libs.kyori.adventure.sound.Sound$Source$Provider arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.sound.Sound$Source$Provider.soundSource, com.viaversion.viaversion.libs.kyori.adventure.sound.SoundImpl$BuilderImpl.source
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.sound.Sound$Builder volume(float arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.sound.SoundImpl$BuilderImpl.volume
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.sound.Sound$Builder pitch(float arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.sound.SoundImpl$BuilderImpl.pitch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.sound.Sound$Builder seed(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.OptionalLong.of
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.sound.SoundImpl$BuilderImpl.seed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.sound.Sound$Builder seed(java.util.OptionalLong arg0) {
        // Байткод инструкций: 8
        // Строковые константы: "seed"
        // Вызовы методов: java.util.Objects.requireNonNull
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.sound.SoundImpl$BuilderImpl.seed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.sound.Sound build() {
        // Байткод инструкций: 41
        // Строковые константы: "A sound type must be provided ..."
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.sound.SoundImpl$Eager.<init>, com.viaversion.viaversion.libs.kyori.adventure.sound.SoundImpl$Lazy.<init>, java.lang.IllegalStateException.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.sound.SoundImpl$BuilderImpl.eagerType, com.viaversion.viaversion.libs.kyori.adventure.sound.SoundImpl$BuilderImpl.source, com.viaversion.viaversion.libs.kyori.adventure.sound.SoundImpl$BuilderImpl.volume, com.viaversion.viaversion.libs.kyori.adventure.sound.SoundImpl$BuilderImpl.pitch, com.viaversion.viaversion.libs.kyori.adventure.sound.SoundImpl$BuilderImpl.seed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object build() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.sound.SoundImpl$BuilderImpl.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
