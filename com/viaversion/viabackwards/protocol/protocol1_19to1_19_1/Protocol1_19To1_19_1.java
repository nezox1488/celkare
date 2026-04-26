package com.viaversion.viabackwards.protocol.protocol1_19to1_19_1;

// Декомпилировано с демаппингом из: com/viaversion/viabackwards/protocol/protocol1_19to1_19_1/Protocol1_19To1_19_1.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Protocol1_19To1_19_1 extends com.viaversion.viabackwards.api.BackwardsProtocol {

    // ========== ПОЛЯ ==========
    public static final int SYSTEM_CHAT_ID = 1;
    public static final int GAME_INFO_ID = 2;
    private static final java.util.UUID ZERO_UUID;
    private static final byte[] EMPTY_BYTES;
    private final com.viaversion.viabackwards.protocol.protocol1_19to1_19_1.packets.EntityPackets1_19_1 entityRewriter;
    private final com.viaversion.viabackwards.api.rewriters.TranslatableRewriter translatableRewriter;

    // ========== МЕТОДЫ ==========

    public Protocol1_19To1_19_1() {
        // Байткод инструкций: 19
        // Вызовы методов: com.viaversion.viabackwards.api.BackwardsProtocol.<init>, com.viaversion.viabackwards.protocol.protocol1_19to1_19_1.packets.EntityPackets1_19_1.<init>, com.viaversion.viabackwards.api.rewriters.TranslatableRewriter.<init>
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_19to1_19_1.Protocol1_19To1_19_1.entityRewriter, com.viaversion.viabackwards.protocol.protocol1_19to1_19_1.Protocol1_19To1_19_1.translatableRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void registerPackets() {
        // Байткод инструкций: 135
        // Вызовы методов: com.viaversion.viabackwards.api.rewriters.TranslatableRewriter.registerComponentPacket, com.viaversion.viabackwards.api.rewriters.TranslatableRewriter.registerBossBar, com.viaversion.viabackwards.api.rewriters.TranslatableRewriter.registerDisconnect, com.viaversion.viabackwards.api.rewriters.TranslatableRewriter.registerTabList, com.viaversion.viabackwards.api.rewriters.TranslatableRewriter.registerOpenWindow и другие...
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_19to1_19_1.Protocol1_19To1_19_1.translatableRewriter, com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1.ACTIONBAR, com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1.TITLE_TEXT, com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1.TITLE_SUBTITLE, com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1.BOSSBAR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void init(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_19to1_19_1.storage.ChatRegistryStorage1_19_1.<init>, com.viaversion.viaversion.api.connection.UserConnection.put, com.viaversion.viabackwards.protocol.protocol1_19to1_19_1.storage.ReceivedMessagesStorage.<init>, com.viaversion.viaversion.data.entity.EntityTrackerBase.<init>, com.viaversion.viabackwards.protocol.protocol1_19to1_19_1.Protocol1_19To1_19_1.addEntityTracker
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.entities.Entity1_19Types.PLAYER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viabackwards.api.rewriters.TranslatableRewriter getTranslatableRewriter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_19to1_19_1.Protocol1_19To1_19_1.translatableRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.rewriter.EntityRewriter getEntityRewriter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_19to1_19_1.Protocol1_19To1_19_1.entityRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.gson.JsonElement decorateChatMessage(com.viaversion.viabackwards.protocol.protocol1_19to1_19_1.storage.ChatRegistryStorage arg0, int arg1, com.viaversion.viaversion.libs.gson.JsonElement arg2, com.viaversion.viaversion.libs.gson.JsonElement arg3, com.viaversion.viaversion.libs.gson.JsonElement arg4) {
        // Байткод инструкций: 234
        // Строковые константы: "Chat message has unknown chat ...", ". Message: ", "element" и еще 10
        // Вызовы методов: com.viaversion.viabackwards.protocol.protocol1_19to1_19_1.storage.ChatRegistryStorage.chatType, com.viaversion.viabackwards.ViaBackwards.getPlatform, com.viaversion.viabackwards.api.ViaBackwardsPlatform.getLogger, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.format.NamedTextColor.NAMES, com.viaversion.viaversion.libs.kyori.adventure.text.format.TextDecoration.NAMES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.viaversion.viabackwards.protocol.protocol1_19to1_19_1.packets.EntityPackets1_19_1 access$000(com.viaversion.viabackwards.protocol.protocol1_19to1_19_1.Protocol1_19To1_19_1 arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_19to1_19_1.Protocol1_19To1_19_1.entityRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.UUID access$100() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_19to1_19_1.Protocol1_19To1_19_1.ZERO_UUID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.viaversion.viabackwards.api.rewriters.TranslatableRewriter access$200(com.viaversion.viabackwards.protocol.protocol1_19to1_19_1.Protocol1_19To1_19_1 arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_19to1_19_1.Protocol1_19To1_19_1.translatableRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static byte[] access$300() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_19to1_19_1.Protocol1_19To1_19_1.EMPTY_BYTES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
