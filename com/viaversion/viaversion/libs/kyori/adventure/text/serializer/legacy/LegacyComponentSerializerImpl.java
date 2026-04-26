package com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/text/serializer/legacy/LegacyComponentSerializerImpl.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class LegacyComponentSerializerImpl implements com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer {

    // ========== ПОЛЯ ==========
    static final java.util.regex.Pattern DEFAULT_URL_PATTERN;
    static final java.util.regex.Pattern URL_SCHEME_PATTERN;
    private static final com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration[] DECORATIONS;
    private static final char LEGACY_BUNGEE_HEX_CHAR = 120;
    private static final java.util.List FORMATS;
    private static final java.lang.String LEGACY_CHARS;
    private static final java.util.Optional SERVICE;
    static final java.util.function.Consumer BUILDER;
    private final char character;
    private final char hexCharacter;
    private final com.viaversion.viaversion.libs.kyori.adventure.text.TextReplacementConfig urlReplacementConfig;
    private final boolean hexColours;
    private final boolean useTerriblyStupidHexFormat;
    private final com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattener flattener;

    // ========== МЕТОДЫ ==========

    LegacyComponentSerializerImpl(char arg0, char arg1, com.viaversion.viaversion.libs.kyori.adventure.text.TextReplacementConfig arg2, boolean arg3, boolean arg4, com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattener arg5) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl.character, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl.hexCharacter, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl.urlReplacementConfig, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl.hexColours, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl.useTerriblyStupidHexFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl$FormatCodeType determineFormatType(char arg0, java.lang.String arg1, int arg2) {
        // Байткод инструкций: 48
        // Вызовы методов: java.lang.String.charAt, java.lang.String.length, java.lang.String.indexOf
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl.character, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl$FormatCodeType.BUNGEECORD_UNUSUAL_HEX, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl.hexCharacter, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl$FormatCodeType.KYORI_HEX, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl.LEGACY_CHARS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyFormat legacyFormat(char arg0) {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.String.indexOf, java.util.List.get, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyFormat.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl.LEGACY_CHARS, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl.FORMATS, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyFormat.RESET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl$DecodedFormat decodeTextFormat(char arg0, java.lang.String arg1, int arg2) {
        // Байткод инструкций: 96
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl.determineFormatType, java.lang.String.substring, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl.tryParseHexColor, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl$DecodedFormat.<init>, java.lang.String.indexOf и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl$FormatCodeType.KYORI_HEX, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl$FormatCodeType.MOJANG_LEGACY, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl.FORMATS, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl.LEGACY_CHARS, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl$FormatCodeType.BUNGEECORD_UNUSUAL_HEX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor tryParseHexColor(java.lang.String arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Integer.parseInt, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor.color
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean isHexTextColor(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextFormat arg0) {
        // Байткод инструкций: 12
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private java.lang.String toLegacyCode(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextFormat arg0) {
        // Байткод инструкций: 78
        // Строковые константы: "%06x"
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl.isHexTextColor, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextColor.value, java.lang.Integer.valueOf, java.lang.String.format, java.lang.String.valueOf и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl.hexColours, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl.useTerriblyStupidHexFormat, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl.character, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl.hexCharacter, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl.FORMATS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent extractUrl(com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent.replaceText, com.viaversion.viaversion.libs.kyori.adventure.text.Component.text, com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent$Builder.append, com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent$Builder.build
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl.urlReplacementConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent deserialize(java.lang.String arg0) {
        // Байткод инструкций: 176
        // Строковые константы: ""
        // Вызовы методов: java.lang.String.length, java.lang.String.lastIndexOf, com.viaversion.viaversion.libs.kyori.adventure.text.Component.text, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl.extractUrl, java.util.ArrayList.<init> и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl.character, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl$DecodedFormat.encodedFormat, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl$FormatCodeType.KYORI_HEX, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl$DecodedFormat.format, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl$FormatCodeType.BUNGEECORD_UNUSUAL_HEX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String serialize(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl$Cereal.<init>, com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattener.flatten, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl$Cereal.toString
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl.flattener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean applyFormat(com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent$Builder arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextFormat arg1) {
        // Байткод инструкций: 42
        // Строковые константы: "unknown format '%s'"
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent$Builder.colorIfAbsent, com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent$Builder.decoration, java.lang.Object.getClass, java.lang.String.format, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration$State.TRUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer$Builder toBuilder() {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl$BuilderImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object serialize(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl.serialize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.text.Component deserialize(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl.deserialize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.util.Buildable$Builder toBuilder() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl.toBuilder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.function.Consumer lambda$static$1() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$static$0(com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer$Builder arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.util.Optional access$000() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl.SERVICE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String access$300(com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl arg0, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextFormat arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl.toLegacyCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static char access$400(com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl.character
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    static com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration[] access$500() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl.DECORATIONS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static char access$800(com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl.hexCharacter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    static com.viaversion.viaversion.libs.kyori.adventure.text.TextReplacementConfig access$900(com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl.urlReplacementConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$1000(com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl.hexColours
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean access$1100(com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl.useTerriblyStupidHexFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static com.viaversion.viaversion.libs.kyori.adventure.text.flattener.ComponentFlattener access$1200(com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl.flattener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
