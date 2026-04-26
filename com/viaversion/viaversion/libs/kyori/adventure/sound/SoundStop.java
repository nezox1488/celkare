package com.viaversion.viaversion.libs.kyori.adventure.sound;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/sound/SoundStop.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface SoundStop implements com.viaversion.viaversion.libs.kyori.examination.Examinable {

    // ========== МЕТОДЫ ==========

    public static com.viaversion.viaversion.libs.kyori.adventure.sound.SoundStop all() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.sound.SoundStopImpl.ALL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.sound.SoundStop named(com.viaversion.viaversion.libs.kyori.adventure.key.Key arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "sound"
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.kyori.adventure.sound.SoundStop$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.sound.SoundStop named(com.viaversion.viaversion.libs.kyori.adventure.sound.Sound$Type arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "sound"
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.kyori.adventure.sound.SoundStop$2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.sound.SoundStop named(java.util.function.Supplier arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "sound"
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.kyori.adventure.sound.SoundStop$3.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.sound.SoundStop source(com.viaversion.viaversion.libs.kyori.adventure.sound.Sound$Source arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "source"
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.kyori.adventure.sound.SoundStop$4.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.sound.SoundStop namedOnSource(com.viaversion.viaversion.libs.kyori.adventure.key.Key arg0, com.viaversion.viaversion.libs.kyori.adventure.sound.Sound$Source arg1) {
        // Байткод инструкций: 14
        // Строковые константы: "sound", "source"
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.kyori.adventure.sound.SoundStop$5.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.sound.SoundStop namedOnSource(com.viaversion.viaversion.libs.kyori.adventure.sound.Sound$Type arg0, com.viaversion.viaversion.libs.kyori.adventure.sound.Sound$Source arg1) {
        // Байткод инструкций: 9
        // Строковые константы: "sound"
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.kyori.adventure.sound.Sound$Type.key, com.viaversion.viaversion.libs.kyori.adventure.sound.SoundStop.namedOnSource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.sound.SoundStop namedOnSource(java.util.function.Supplier arg0, com.viaversion.viaversion.libs.kyori.adventure.sound.Sound$Source arg1) {
        // Байткод инструкций: 14
        // Строковые константы: "sound", "source"
        // Вызовы методов: java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.kyori.adventure.sound.SoundStop$6.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.viaversion.viaversion.libs.kyori.adventure.key.Key sound();

    public abstract com.viaversion.viaversion.libs.kyori.adventure.sound.Sound$Source source();

}
