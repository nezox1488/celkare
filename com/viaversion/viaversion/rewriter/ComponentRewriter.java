package com.viaversion.viaversion.rewriter;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/rewriter/ComponentRewriter.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ComponentRewriter {

    // ========== ПОЛЯ ==========
    protected final com.viaversion.viaversion.api.protocol.Protocol protocol;

    // ========== МЕТОДЫ ==========

    public ComponentRewriter(com.viaversion.viaversion.api.protocol.Protocol arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.rewriter.ComponentRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ComponentRewriter() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.rewriter.ComponentRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerComponentPacket(com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.rewriter.ComponentRewriter$1.<init>, com.viaversion.viaversion.api.protocol.Protocol.registerClientbound
        // Доступ к полям: com.viaversion.viaversion.rewriter.ComponentRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerChatMessage(com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.rewriter.ComponentRewriter.registerComponentPacket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerBossBar(com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.rewriter.ComponentRewriter$2.<init>, com.viaversion.viaversion.api.protocol.Protocol.registerClientbound
        // Доступ к полям: com.viaversion.viaversion.rewriter.ComponentRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerCombatEvent(com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.rewriter.ComponentRewriter$3.<init>, com.viaversion.viaversion.api.protocol.Protocol.registerClientbound
        // Доступ к полям: com.viaversion.viaversion.rewriter.ComponentRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerTitle(com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.rewriter.ComponentRewriter$4.<init>, com.viaversion.viaversion.api.protocol.Protocol.registerClientbound
        // Доступ к полям: com.viaversion.viaversion.rewriter.ComponentRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.gson.JsonElement processText(java.lang.String arg0) {
        // Байткод инструкций: 34
        // Строковые константы: "Error when trying to parse jso..."
        // Вызовы методов: com.viaversion.viaversion.libs.gson.JsonParser.parseString, com.viaversion.viaversion.rewriter.ComponentRewriter.processText, com.viaversion.viaversion.api.Via.getManager, com.viaversion.viaversion.api.ViaManager.isDebug, com.viaversion.viaversion.api.Via.getPlatform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void processText(com.viaversion.viaversion.libs.gson.JsonElement arg0) {
        // Байткод инструкций: 80
        // Строковые константы: "text", "translate", "with" и еще 2
        // Вызовы методов: com.viaversion.viaversion.libs.gson.JsonElement.isJsonNull, com.viaversion.viaversion.libs.gson.JsonElement.isJsonArray, com.viaversion.viaversion.rewriter.ComponentRewriter.processAsArray, com.viaversion.viaversion.libs.gson.JsonElement.isJsonPrimitive, com.viaversion.viaversion.libs.gson.JsonElement.getAsJsonPrimitive и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void handleText(com.viaversion.viaversion.libs.gson.JsonPrimitive arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void handleTranslate(com.viaversion.viaversion.libs.gson.JsonObject arg0, java.lang.String arg1) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void handleHoverEvent(com.viaversion.viaversion.libs.gson.JsonObject arg0) {
        // Байткод инструкций: 43
        // Строковые константы: "action", "show_text", "value" и еще 4
        // Вызовы методов: com.viaversion.viaversion.libs.gson.JsonObject.getAsJsonPrimitive, com.viaversion.viaversion.libs.gson.JsonPrimitive.getAsString, java.lang.String.equals, com.viaversion.viaversion.libs.gson.JsonObject.get, com.viaversion.viaversion.rewriter.ComponentRewriter.processText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void processAsArray(com.viaversion.viaversion.libs.gson.JsonElement arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.viaversion.viaversion.libs.gson.JsonElement.getAsJsonArray, com.viaversion.viaversion.libs.gson.JsonArray.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.viaversion.viaversion.rewriter.ComponentRewriter.processText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.protocol.Protocol getProtocol() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.rewriter.ComponentRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
