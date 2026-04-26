package com.viaversion.viaversion.protocols.protocol1_9to1_8;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_9to1_8/Protocol1_9To1_8.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Protocol1_9To1_8 extends com.viaversion.viaversion.api.protocol.AbstractProtocol {

    // ========== ПОЛЯ ==========
    public static final com.viaversion.viaversion.api.protocol.remapper.ValueTransformer FIX_JSON;
    private final com.viaversion.viaversion.api.rewriter.EntityRewriter metadataRewriter;

    // ========== МЕТОДЫ ==========

    public Protocol1_9To1_8() {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viaversion.api.protocol.AbstractProtocol.<init>, com.viaversion.viaversion.protocols.protocol1_9to1_8.metadata.MetadataRewriter1_9To1_8.<init>
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.Protocol1_9To1_8.metadataRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.viaversion.viaversion.libs.gson.JsonElement fixJson(java.lang.String arg0) {
        // Байткод инструкций: 91
        // Строковые константы: "null", "{"text":""}", """ и еще 10
        // Вызовы методов: java.lang.String.equalsIgnoreCase, java.lang.String.startsWith, java.lang.String.endsWith, com.viaversion.viaversion.protocols.protocol1_9to1_8.Protocol1_9To1_8.constructJson, java.lang.StringBuilder.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.viaversion.viaversion.libs.gson.JsonElement constructJson(java.lang.String arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "text"
        // Вызовы методов: com.viaversion.viaversion.libs.gson.JsonObject.<init>, com.viaversion.viaversion.libs.gson.JsonObject.addProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.api.minecraft.item.Item getHandItem(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.api.Via.getManager, com.viaversion.viaversion.api.ViaManager.getProviders, com.viaversion.viaversion.api.platform.providers.ViaProviders.get, com.viaversion.viaversion.protocols.protocol1_9to1_8.providers.HandItemProvider.getHandItem
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean isSword(int arg0) {
        // Байткод инструкций: 32
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void registerPackets() {
        // Байткод инструкций: 23
        // Вызовы методов: com.viaversion.viaversion.api.rewriter.EntityRewriter.register, com.viaversion.viaversion.protocols.protocol1_9to1_8.Protocol1_9To1_8$2.<init>, com.viaversion.viaversion.protocols.protocol1_9to1_8.Protocol1_9To1_8.registerClientbound, com.viaversion.viaversion.protocols.protocol1_9to1_8.packets.SpawnPackets.register, com.viaversion.viaversion.protocols.protocol1_9to1_8.packets.InventoryPackets.register
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.Protocol1_9To1_8.metadataRewriter, com.viaversion.viaversion.api.protocol.packet.State.LOGIN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void register(com.viaversion.viaversion.api.platform.providers.ViaProviders arg0) {
        // Байткод инструкций: 40
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_9to1_8.providers.HandItemProvider.<init>, com.viaversion.viaversion.api.platform.providers.ViaProviders.register, com.viaversion.viaversion.protocols.protocol1_9to1_8.providers.CommandBlockProvider.<init>, com.viaversion.viaversion.protocols.protocol1_9to1_8.providers.EntityIdProvider.<init>, com.viaversion.viaversion.protocols.protocol1_9to1_8.providers.BossBarProvider.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void init(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: java.lang.Object.getClass, com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.EntityTracker1_9.<init>, com.viaversion.viaversion.api.connection.UserConnection.addEntityTracker, com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.ClientChunks.<init>, com.viaversion.viaversion.api.connection.UserConnection.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.rewriter.EntityRewriter getEntityRewriter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.Protocol1_9To1_8.metadataRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
