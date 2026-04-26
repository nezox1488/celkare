package com.viaversion.viaversion.libs.kyori.adventure.text;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/text/BlockNBTComponentImpl$Tokens.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class BlockNBTComponentImpl$Tokens {

    // ========== ПОЛЯ ==========
    static final java.util.regex.Pattern LOCAL_PATTERN;
    static final java.util.regex.Pattern WORLD_PATTERN;
    static final java.lang.String LOCAL_SYMBOL = "^";
    static final java.lang.String RELATIVE_SYMBOL = "~";
    static final java.lang.String ABSOLUTE_SYMBOL = "";

    // ========== МЕТОДЫ ==========

    private BlockNBTComponentImpl$Tokens() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.viaversion.viaversion.libs.kyori.adventure.text.BlockNBTComponent$WorldPos$Coordinate deserializeCoordinate(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 23
        // Строковые константы: "", "~"
        // Вызовы методов: java.lang.Integer.parseInt, java.lang.String.equals, com.viaversion.viaversion.libs.kyori.adventure.text.BlockNBTComponent$WorldPos$Coordinate.absolute, com.viaversion.viaversion.libs.kyori.adventure.text.BlockNBTComponent$WorldPos$Coordinate.relative, java.lang.AssertionError.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String serializeLocal(double arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "^"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String serializeCoordinate(com.viaversion.viaversion.libs.kyori.adventure.text.BlockNBTComponent$WorldPos$Coordinate arg0) {
        // Байткод инструкций: 18
        // Строковые константы: "~", ""
        // Вызовы методов: java.lang.StringBuilder.<init>, com.viaversion.viaversion.libs.kyori.adventure.text.BlockNBTComponent$WorldPos$Coordinate.type, java.lang.StringBuilder.append, com.viaversion.viaversion.libs.kyori.adventure.text.BlockNBTComponent$WorldPos$Coordinate.value, java.lang.StringBuilder.toString
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.BlockNBTComponent$WorldPos$Coordinate$Type.RELATIVE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
