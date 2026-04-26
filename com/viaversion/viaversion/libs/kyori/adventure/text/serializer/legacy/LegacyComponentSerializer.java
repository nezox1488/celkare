package com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/text/serializer/legacy/LegacyComponentSerializer.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface LegacyComponentSerializer implements com.viaversion.viaversion.libs.kyori.adventure.text.serializer.ComponentSerializer, com.viaversion.viaversion.libs.kyori.adventure.util.Buildable {

    // ========== ПОЛЯ ==========
    public static final char SECTION_CHAR = 167;
    public static final char AMPERSAND_CHAR = 38;
    public static final char HEX_CHAR = 35;

    // ========== МЕТОДЫ ==========

    public static com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer legacySection() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl$Instances.SECTION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer legacyAmpersand() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl$Instances.AMPERSAND
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer legacy(char arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer.legacySection, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer.legacyAmpersand, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer.builder, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer$Builder.character, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer$Builder.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyFormat parseChar(char arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl.legacyFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer$Builder builder() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl$BuilderImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent deserialize(java.lang.String arg0);

    public abstract java.lang.String serialize(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0);

    public java.lang.Object serialize(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer.serialize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.Component deserialize(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer.deserialize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
