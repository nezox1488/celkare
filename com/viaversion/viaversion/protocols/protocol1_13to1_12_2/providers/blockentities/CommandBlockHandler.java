package com.viaversion.viaversion.protocols.protocol1_13to1_12_2.providers.blockentities;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_13to1_12_2/providers/blockentities/CommandBlockHandler.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class CommandBlockHandler implements com.viaversion.viaversion.protocols.protocol1_13to1_12_2.providers.BlockEntityProvider$BlockEntityHandler {

    // ========== ПОЛЯ ==========
    private final com.viaversion.viaversion.protocols.protocol1_13to1_12_2.Protocol1_13To1_12_2 protocol;

    // ========== МЕТОДЫ ==========

    public CommandBlockHandler() {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Object.<init>, com.viaversion.viaversion.api.Via.getManager, com.viaversion.viaversion.api.ViaManager.getProtocolManager, com.viaversion.viaversion.api.protocol.ProtocolManager.getProtocol
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.providers.blockentities.CommandBlockHandler.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int transform(com.viaversion.viaversion.api.connection.UserConnection arg0, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg1) {
        // Байткод инструкций: 40
        // Строковые константы: "CustomName", "LastOutput"
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.get, com.viaversion.viaversion.libs.opennbt.tag.builtin.StringTag.getValue, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.ChatRewriter.legacyTextToJsonString, com.viaversion.viaversion.libs.opennbt.tag.builtin.StringTag.setValue, com.viaversion.viaversion.libs.gson.JsonParser.parseString
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.providers.blockentities.CommandBlockHandler.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
