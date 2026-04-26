package com.viaversion.viaversion.protocols.protocol1_19_1to1_19;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_19_1to1_19/Protocol1_19_1To1_19.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Protocol1_19_1To1_19 extends com.viaversion.viaversion.api.protocol.AbstractProtocol {

    // ========== ПОЛЯ ==========
    private static final java.lang.String CHAT_REGISTRY_SNBT = "{
  "minecraft:chat_type": {
    "type": "minecraft:chat_type",
    "value": [
         {
            "name":"minecraft:chat",
            "id":1,
            "element":{
               "chat":{
                  "translation_key":"chat.type.text",
                  "parameters":[
                     "sender",
                     "content"
                  ]
               },
               "narration":{
                  "translation_key":"chat.type.text.narrate",
                  "parameters":[
                     "sender",
                     "content"
                  ]
               }
            }
         }    ]
  }
}";
    private static final com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag CHAT_REGISTRY;

    // ========== МЕТОДЫ ==========

    public Protocol1_19_1To1_19() {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.api.protocol.AbstractProtocol.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void registerPackets() {
        // Байткод инструкций: 91
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_19_1to1_19.Protocol1_19_1To1_19$1.<init>, com.viaversion.viaversion.protocols.protocol1_19_1to1_19.Protocol1_19_1To1_19.registerClientbound, com.viaversion.viaversion.protocols.protocol1_19_1to1_19.Protocol1_19_1To1_19$2.<init>, com.viaversion.viaversion.protocols.protocol1_19_1to1_19.Protocol1_19_1To1_19$3.<init>, com.viaversion.viaversion.protocols.protocol1_19_1to1_19.Protocol1_19_1To1_19.registerServerbound и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19.SYSTEM_CHAT, com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19.PLAYER_CHAT, com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1.SYSTEM_CHAT, com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ServerboundPackets1_19_1.CHAT_MESSAGE, com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ServerboundPackets1_19_1.CHAT_COMMAND
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void init(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_19_1to1_19.storage.ChatTypeStorage.<init>, com.viaversion.viaversion.api.connection.UserConnection.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ChatDecorationResult decorateChatMessage(com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg0, int arg1, com.viaversion.viaversion.libs.gson.JsonElement arg2, com.viaversion.viaversion.libs.gson.JsonElement arg3, com.viaversion.viaversion.libs.gson.JsonElement arg4) {
        // Байткод инструкций: 263
        // Строковые константы: "Chat message has unknown chat ...", ". Message: ", "element" и еще 13
        // Вызовы методов: com.viaversion.viaversion.api.Via.getPlatform, com.viaversion.viaversion.api.platform.ViaPlatform.getLogger, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.format.NamedTextColor.NAMES, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration.NAMES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag access$000() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_19_1to1_19.Protocol1_19_1To1_19.CHAT_REGISTRY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
