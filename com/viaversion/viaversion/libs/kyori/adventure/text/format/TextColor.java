package com.viaversion.viaversion.libs.kyori.adventure.text.format;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/text/format/TextColor.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface TextColor implements java.lang.Comparable, com.viaversion.viaversion.libs.kyori.examination.Examinable, com.viaversion.viaversion.libs.kyori.adventure.util.RGBLike, com.viaversion.viaversion.libs.kyori.adventure.text.format.StyleBuilderApplicable, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextFormat {

    // ========== МЕТОДЫ ==========

    public static com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor color(int arg0) {
        // Байткод инструкций: 18
        // Числовые константы: 16777215
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.NamedTextColor.namedColor, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColorImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor color(com.viaversion.viaversion.libs.kyori.adventure.util.RGBLike arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.util.RGBLike.red, com.viaversion.viaversion.libs.kyori.adventure.util.RGBLike.green, com.viaversion.viaversion.libs.kyori.adventure.util.RGBLike.blue, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor.color
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor color(com.viaversion.viaversion.libs.kyori.adventure.util.HSVLike arg0) {
        // Байткод инструкций: 104
        // Числовые константы: 6.0
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.util.HSVLike.s, com.viaversion.viaversion.libs.kyori.adventure.util.HSVLike.v, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor.color, com.viaversion.viaversion.libs.kyori.adventure.util.HSVLike.h, java.lang.Math.floor и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor color(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor.color
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor color(float arg0, float arg1, float arg2) {
        // Байткод инструкций: 14
        // Числовые константы: 255.0, 255.0, 255.0
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor.color
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor fromHexString(java.lang.String arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "#"
        // Вызовы методов: java.lang.String.startsWith, java.lang.String.substring, java.lang.Integer.parseInt, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor.color
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor fromCSSHexString(java.lang.String arg0) {
        // Байткод инструкций: 78
        // Строковые константы: "#"
        // Вызовы методов: java.lang.String.startsWith, java.lang.String.substring, java.lang.String.length, java.lang.Integer.parseInt, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor.color и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract int value();

    public java.lang.String asHexString() {
        // Байткод инструкций: 11
        // Строковые константы: "#%06x"
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor.value, java.lang.Integer.valueOf, java.lang.String.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int red() {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int green() {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int blue() {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor lerp(float arg0, com.viaversion.viaversion.libs.kyori.adventure.util.RGBLike arg1, com.viaversion.viaversion.libs.kyori.adventure.util.RGBLike arg2) {
        // Байткод инструкций: 56
        // Вызовы методов: java.lang.Math.max, java.lang.Math.min, com.viaversion.viaversion.libs.kyori.adventure.util.RGBLike.red, com.viaversion.viaversion.libs.kyori.adventure.util.RGBLike.green, com.viaversion.viaversion.libs.kyori.adventure.util.RGBLike.blue и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void styleApply(com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Builder arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.Style$Builder.color
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int compareTo(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor.value, java.lang.Integer.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.stream.Stream examinableProperties() {
        // Байткод инструкций: 6
        // Строковые константы: "value"
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor.asHexString, com.viaversion.viaversion.libs.kyori.examination.ExaminableProperty.of, java.util.stream.Stream.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
