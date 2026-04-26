package com.viaversion.viaversion.libs.kyori.adventure.text.format;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/text/format/NamedTextColor.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class NamedTextColor implements com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor {

    // ========== ПОЛЯ ==========
    private static final int BLACK_VALUE = 0;
    private static final int DARK_BLUE_VALUE = 170;
    private static final int DARK_GREEN_VALUE = 43520;
    private static final int DARK_AQUA_VALUE = 43690;
    private static final int DARK_RED_VALUE = 11141120;
    private static final int DARK_PURPLE_VALUE = 11141290;
    private static final int GOLD_VALUE = 16755200;
    private static final int GRAY_VALUE = 11184810;
    private static final int DARK_GRAY_VALUE = 5592405;
    private static final int BLUE_VALUE = 5592575;
    private static final int GREEN_VALUE = 5635925;
    private static final int AQUA_VALUE = 5636095;
    private static final int RED_VALUE = 16733525;
    private static final int LIGHT_PURPLE_VALUE = 16733695;
    private static final int YELLOW_VALUE = 16777045;
    private static final int WHITE_VALUE = 16777215;
    public static final com.viaversion.viaversion.libs.kyori.adventure.text.format.NamedTextColor BLACK;
    public static final com.viaversion.viaversion.libs.kyori.adventure.text.format.NamedTextColor DARK_BLUE;
    public static final com.viaversion.viaversion.libs.kyori.adventure.text.format.NamedTextColor DARK_GREEN;
    public static final com.viaversion.viaversion.libs.kyori.adventure.text.format.NamedTextColor DARK_AQUA;
    public static final com.viaversion.viaversion.libs.kyori.adventure.text.format.NamedTextColor DARK_RED;
    public static final com.viaversion.viaversion.libs.kyori.adventure.text.format.NamedTextColor DARK_PURPLE;
    public static final com.viaversion.viaversion.libs.kyori.adventure.text.format.NamedTextColor GOLD;
    public static final com.viaversion.viaversion.libs.kyori.adventure.text.format.NamedTextColor GRAY;
    public static final com.viaversion.viaversion.libs.kyori.adventure.text.format.NamedTextColor DARK_GRAY;
    public static final com.viaversion.viaversion.libs.kyori.adventure.text.format.NamedTextColor BLUE;
    public static final com.viaversion.viaversion.libs.kyori.adventure.text.format.NamedTextColor GREEN;
    public static final com.viaversion.viaversion.libs.kyori.adventure.text.format.NamedTextColor AQUA;
    public static final com.viaversion.viaversion.libs.kyori.adventure.text.format.NamedTextColor RED;
    public static final com.viaversion.viaversion.libs.kyori.adventure.text.format.NamedTextColor LIGHT_PURPLE;
    public static final com.viaversion.viaversion.libs.kyori.adventure.text.format.NamedTextColor YELLOW;
    public static final com.viaversion.viaversion.libs.kyori.adventure.text.format.NamedTextColor WHITE;
    private static final java.util.List VALUES;
    public static final com.viaversion.viaversion.libs.kyori.adventure.util.Index NAMES;
    private final java.lang.String name;
    private final int value;
    private final com.viaversion.viaversion.libs.kyori.adventure.util.HSVLike hsv;

    // ========== МЕТОДЫ ==========

    public static com.viaversion.viaversion.libs.kyori.adventure.text.format.NamedTextColor namedColor(int arg0) {
        // Байткод инструкций: 53
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.format.NamedTextColor.BLACK, com.viaversion.viaversion.libs.kyori.adventure.text.format.NamedTextColor.DARK_BLUE, com.viaversion.viaversion.libs.kyori.adventure.text.format.NamedTextColor.DARK_GREEN, com.viaversion.viaversion.libs.kyori.adventure.text.format.NamedTextColor.DARK_AQUA, com.viaversion.viaversion.libs.kyori.adventure.text.format.NamedTextColor.DARK_RED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.format.NamedTextColor ofExact(int arg0) {
        // Байткод инструкций: 53
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.format.NamedTextColor.BLACK, com.viaversion.viaversion.libs.kyori.adventure.text.format.NamedTextColor.DARK_BLUE, com.viaversion.viaversion.libs.kyori.adventure.text.format.NamedTextColor.DARK_GREEN, com.viaversion.viaversion.libs.kyori.adventure.text.format.NamedTextColor.DARK_AQUA, com.viaversion.viaversion.libs.kyori.adventure.text.format.NamedTextColor.DARK_RED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.format.NamedTextColor nearestTo(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor arg0) {
        // Байткод инструкций: 58
        // Строковые константы: "color"
        // Числовые константы: 3.4028235E38
        // Вызовы методов: java.util.Objects.requireNonNull, java.util.List.get, java.util.List.size, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor.asHSV, com.viaversion.viaversion.libs.kyori.adventure.text.format.NamedTextColor.asHSV и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.format.NamedTextColor.VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static float distance(com.viaversion.viaversion.libs.kyori.adventure.util.HSVLike arg0, com.viaversion.viaversion.libs.kyori.adventure.util.HSVLike arg1) {
        // Байткод инструкций: 42
        // Числовые константы: 3.0
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.util.HSVLike.h, java.lang.Math.abs, java.lang.Math.min, com.viaversion.viaversion.libs.kyori.adventure.util.HSVLike.s, com.viaversion.viaversion.libs.kyori.adventure.util.HSVLike.v
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private NamedTextColor(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.<init>, com.viaversion.viaversion.libs.kyori.adventure.text.format.NamedTextColor.red, com.viaversion.viaversion.libs.kyori.adventure.text.format.NamedTextColor.green, com.viaversion.viaversion.libs.kyori.adventure.text.format.NamedTextColor.blue, com.viaversion.viaversion.libs.kyori.adventure.util.HSVLike.fromRGB
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.format.NamedTextColor.name, com.viaversion.viaversion.libs.kyori.adventure.text.format.NamedTextColor.value, com.viaversion.viaversion.libs.kyori.adventure.text.format.NamedTextColor.hsv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int value() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.format.NamedTextColor.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.util.HSVLike asHSV() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.format.NamedTextColor.hsv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.format.NamedTextColor.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.stream.Stream examinableProperties() {
        // Байткод инструкций: 9
        // Строковые константы: "name"
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.examination.ExaminableProperty.of, java.util.stream.Stream.of, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor.examinableProperties, java.util.stream.Stream.concat
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.format.NamedTextColor.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String lambda$static$0(com.viaversion.viaversion.libs.kyori.adventure.text.format.NamedTextColor arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.format.NamedTextColor.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
