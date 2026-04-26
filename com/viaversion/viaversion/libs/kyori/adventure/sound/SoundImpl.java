package com.viaversion.viaversion.libs.kyori.adventure.sound;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/sound/SoundImpl.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class SoundImpl implements com.viaversion.viaversion.libs.kyori.adventure.sound.Sound {

    // ========== ПОЛЯ ==========
    static final com.viaversion.viaversion.libs.kyori.adventure.sound.Sound$Emitter EMITTER_SELF;
    private final com.viaversion.viaversion.libs.kyori.adventure.sound.Sound$Source source;
    private final float volume;
    private final float pitch;
    private final java.util.OptionalLong seed;
    private com.viaversion.viaversion.libs.kyori.adventure.sound.SoundStop stop;

    // ========== МЕТОДЫ ==========

    SoundImpl(com.viaversion.viaversion.libs.kyori.adventure.sound.Sound$Source arg0, float arg1, float arg2, java.util.OptionalLong arg3) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.sound.SoundImpl.source, com.viaversion.viaversion.libs.kyori.adventure.sound.SoundImpl.volume, com.viaversion.viaversion.libs.kyori.adventure.sound.SoundImpl.pitch, com.viaversion.viaversion.libs.kyori.adventure.sound.SoundImpl.seed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.kyori.adventure.sound.Sound$Source source() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.sound.SoundImpl.source
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public float volume() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.sound.SoundImpl.volume
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float pitch() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.sound.SoundImpl.pitch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public java.util.OptionalLong seed() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.sound.SoundImpl.seed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.sound.SoundStop asStop() {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.sound.SoundImpl.name, com.viaversion.viaversion.libs.kyori.adventure.sound.SoundImpl.source, com.viaversion.viaversion.libs.kyori.adventure.sound.SoundStop.namedOnSource
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.sound.SoundImpl.stop
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 50
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.sound.SoundImpl.name, java.lang.Object.equals, com.viaversion.viaversion.libs.kyori.adventure.util.ShadyPines.equals, java.util.OptionalLong.equals
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.sound.SoundImpl.source, com.viaversion.viaversion.libs.kyori.adventure.sound.SoundImpl.volume, com.viaversion.viaversion.libs.kyori.adventure.sound.SoundImpl.pitch, com.viaversion.viaversion.libs.kyori.adventure.sound.SoundImpl.seed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 38
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.sound.SoundImpl.name, java.lang.Object.hashCode, com.viaversion.viaversion.libs.kyori.adventure.sound.Sound$Source.hashCode, java.lang.Float.hashCode, java.util.OptionalLong.hashCode
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.sound.SoundImpl.source, com.viaversion.viaversion.libs.kyori.adventure.sound.SoundImpl.volume, com.viaversion.viaversion.libs.kyori.adventure.sound.SoundImpl.pitch, com.viaversion.viaversion.libs.kyori.adventure.sound.SoundImpl.seed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.stream.Stream examinableProperties() {
        // Байткод инструкций: 39
        // Строковые константы: "name", "source", "volume" и еще 2
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.sound.SoundImpl.name, com.viaversion.viaversion.libs.kyori.examination.ExaminableProperty.of, java.util.stream.Stream.of
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.sound.SoundImpl.source, com.viaversion.viaversion.libs.kyori.adventure.sound.SoundImpl.volume, com.viaversion.viaversion.libs.kyori.adventure.sound.SoundImpl.pitch, com.viaversion.viaversion.libs.kyori.adventure.sound.SoundImpl.seed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.internal.Internals.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
