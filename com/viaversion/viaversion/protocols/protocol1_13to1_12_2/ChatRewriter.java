package com.viaversion.viaversion.protocols.protocol1_13to1_12_2;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_13to1_12_2/ChatRewriter.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class ChatRewriter {

    // ========== ПОЛЯ ==========
    public static final com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.GsonComponentSerializer HOVER_GSON_SERIALIZER;

    // ========== МЕТОДЫ ==========

    public ChatRewriter() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String legacyTextToJsonString(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer.legacySection, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer.deserialize, com.viaversion.viaversion.libs.kyori.adventure.text.Component.text, com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent$Builder.decoration, com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent$Builder.append
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration.ITALIC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String legacyTextToJsonString(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ChatRewriter.legacyTextToJsonString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.gson.JsonElement legacyTextToJson(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ChatRewriter.legacyTextToJsonString, com.viaversion.viaversion.libs.gson.JsonParser.parseString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String jsonToLegacyText(java.lang.String arg0) {
        // Байткод инструкций: 27
        // Строковые константы: "Error converting json text to ...", ""
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.GsonComponentSerializer.deserialize, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer.legacySection, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer.serialize, com.viaversion.viaversion.api.Via.getPlatform, com.viaversion.viaversion.api.platform.ViaPlatform.getLogger
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ChatRewriter.HOVER_GSON_SERIALIZER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void processTranslate(com.viaversion.viaversion.libs.gson.JsonElement arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.api.Via.getManager, com.viaversion.viaversion.api.ViaManager.getProtocolManager, com.viaversion.viaversion.api.protocol.ProtocolManager.getProtocol, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.Protocol1_13To1_12_2.getComponentRewriter, com.viaversion.viaversion.rewriter.ComponentRewriter.processText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
