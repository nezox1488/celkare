package com.viaversion.viaversion.protocols.protocol1_9to1_8.storage;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_9to1_8/storage/EntityTracker1_9.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class EntityTracker1_9 extends com.viaversion.viaversion.data.entity.EntityTrackerBase {

    // ========== ПОЛЯ ==========
    public static final java.lang.String WITHER_TRANSLATABLE = "{"translate":"entity.WitherBoss.name"}";
    public static final java.lang.String DRAGON_TRANSLATABLE = "{"translate":"entity.EnderDragon.name"}";
    private final com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap uuidMap;
    private final com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap metadataBuffer;
    private final com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap vehicleMap;
    private final com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap bossBarMap;
    private final com.viaversion.viaversion.libs.fastutil.ints.IntSet validBlocking;
    private final java.util.Set knownHolograms;
    private final java.util.Set blockInteractions;
    private boolean blocking;
    private boolean autoTeam;
    private com.viaversion.viaversion.api.minecraft.Position currentlyDigging;
    private boolean teamExists;
    private com.viaversion.viaversion.protocols.protocol1_9to1_8.chat.GameMode gameMode;
    private java.lang.String currentTeam;
    private int heldItemSlot;
    private com.viaversion.viaversion.api.minecraft.item.Item itemInSecondHand;

    // ========== МЕТОДЫ ==========

    public EntityTracker1_9(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 49
        // Числовые константы: 1000, 250
        // Вызовы методов: com.viaversion.viaversion.data.entity.EntityTrackerBase.<init>, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMap.hashmap, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMap.hashset, com.google.common.cache.CacheBuilder.newBuilder, com.google.common.cache.CacheBuilder.maximumSize
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.entities.Entity1_10Types$EntityType.PLAYER, com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.EntityTracker1_9.uuidMap, com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.EntityTracker1_9.metadataBuffer, com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.EntityTracker1_9.vehicleMap, com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.EntityTracker1_9.bossBarMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.UUID getEntityUUID(int arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.get, java.util.UUID.randomUUID, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.put
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.EntityTracker1_9.uuidMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setSecondHand(com.viaversion.viaversion.api.minecraft.item.Item arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.EntityTracker1_9.clientEntityId, com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.EntityTracker1_9.setSecondHand
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setSecondHand(int arg0, com.viaversion.viaversion.api.minecraft.item.Item arg1) {
        // Байткод инструкций: 35
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.EntityTracker1_9.user, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.create, java.lang.Integer.valueOf, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.write, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.scheduleSend
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9.ENTITY_EQUIPMENT, com.viaversion.viaversion.api.type.Type.VAR_INT, com.viaversion.viaversion.api.type.Type.ITEM, com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.EntityTracker1_9.itemInSecondHand
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.minecraft.item.Item getItemInSecondHand() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.EntityTracker1_9.itemInSecondHand
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void syncShieldWithSword() {
        // Байткод инструкций: 26
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.EntityTracker1_9.hasSwordInHand, com.viaversion.viaversion.api.minecraft.item.DataItem.<init>, com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.EntityTracker1_9.setSecondHand
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.EntityTracker1_9.itemInSecondHand
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasSwordInHand() {
        // Байткод инструкций: 20
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.EntityTracker1_9.user, com.viaversion.viaversion.api.connection.UserConnection.get, com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.InventoryTracker.getItemId, com.viaversion.viaversion.protocols.protocol1_9to1_8.Protocol1_9To1_8.isSword
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.EntityTracker1_9.heldItemSlot
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void removeEntity(int arg0) {
        // Байткод инструкций: 52
        // Вызовы методов: com.viaversion.viaversion.data.entity.EntityTrackerBase.removeEntity, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.remove, com.viaversion.viaversion.libs.fastutil.ints.IntSet.remove, java.lang.Integer.valueOf, java.util.Set.remove и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.EntityTracker1_9.vehicleMap, com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.EntityTracker1_9.uuidMap, com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.EntityTracker1_9.validBlocking, com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.EntityTracker1_9.knownHolograms, com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.EntityTracker1_9.metadataBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean interactedBlockRecently(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.Position.<init>, java.util.Set.contains
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.EntityTracker1_9.blockInteractions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void addBlockInteraction(com.viaversion.viaversion.api.minecraft.Position arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Set.add
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.EntityTracker1_9.blockInteractions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handleMetadata(int arg0, java.util.List arg1) {
        // Байткод инструкций: 453
        // Строковые константы: "{"translate":"entity.EnderDrag...", "{"translate":"entity.WitherBos...", "{"translate":"entity.EnderDrag..." и еще 1
        // Числовые константы: -2147483648, 128.0, 32.0, 200.0, 300.0
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.EntityTracker1_9.entityType, java.util.ArrayList.<init>, java.util.ArrayList.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.entities.Entity1_10Types$EntityType.WITHER, com.viaversion.viaversion.api.minecraft.entities.Entity1_10Types$EntityType.ENDER_DRAGON, com.viaversion.viaversion.api.minecraft.entities.Entity1_10Types$EntityType.SKELETON, com.viaversion.viaversion.api.minecraft.metadata.types.MetaType1_9.Boolean, com.viaversion.viaversion.api.minecraft.entities.Entity1_10Types$EntityType.HORSE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.minecraft.metadata.Metadata getMetaByIndex(java.util.List arg0, int arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.viaversion.viaversion.api.minecraft.metadata.Metadata.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void sendTeamPacket(boolean arg0, boolean arg1) {
        // Байткод инструкций: 100
        // Строковые константы: "viaversion", "viaversion", "§f" и еще 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.EntityTracker1_9.user, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.create, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.write, java.lang.Byte.valueOf, com.viaversion.viaversion.api.connection.UserConnection.getProtocolInfo и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9.TEAMS, com.viaversion.viaversion.api.type.Type.STRING, com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.EntityTracker1_9.teamExists, com.viaversion.viaversion.api.type.Type.BYTE, com.viaversion.viaversion.api.type.Type.STRING_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addMetadataToBuffer(int arg0, java.util.List arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.get, java.util.List.addAll, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.put
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.EntityTracker1_9.metadataBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sendMetadataBuffer(int arg0) {
        // Байткод инструкций: 61
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.get, com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.EntityTracker1_9.user, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.create, java.lang.Integer.valueOf, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.write и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.EntityTracker1_9.metadataBuffer, com.viaversion.viaversion.protocols.protocol1_9to1_8.ClientboundPackets1_9.ENTITY_METADATA, com.viaversion.viaversion.api.type.Type.VAR_INT, com.viaversion.viaversion.api.type.types.version.Types1_9.METADATA_LIST
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getProvidedEntityId() {
        // Байткод инструкций: 16
        // Вызовы методов: com.viaversion.viaversion.api.Via.getManager, com.viaversion.viaversion.api.ViaManager.getProviders, com.viaversion.viaversion.api.platform.providers.ViaProviders.get, com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.EntityTracker1_9.user, com.viaversion.viaversion.protocols.protocol1_9to1_8.providers.EntityIdProvider.getEntityId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.Map getUuidMap() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.EntityTracker1_9.uuidMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map getMetadataBuffer() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.EntityTracker1_9.metadataBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map getVehicleMap() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.EntityTracker1_9.vehicleMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map getBossBarMap() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.EntityTracker1_9.bossBarMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set getValidBlocking() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.EntityTracker1_9.validBlocking
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set getKnownHolograms() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.EntityTracker1_9.knownHolograms
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set getBlockInteractions() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.EntityTracker1_9.blockInteractions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isBlocking() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.EntityTracker1_9.blocking
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setBlocking(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.EntityTracker1_9.blocking
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isAutoTeam() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.EntityTracker1_9.autoTeam
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setAutoTeam(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.EntityTracker1_9.autoTeam
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.minecraft.Position getCurrentlyDigging() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.EntityTracker1_9.currentlyDigging
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setCurrentlyDigging(com.viaversion.viaversion.api.minecraft.Position arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.EntityTracker1_9.currentlyDigging
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isTeamExists() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.EntityTracker1_9.teamExists
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.viaversion.viaversion.protocols.protocol1_9to1_8.chat.GameMode getGameMode() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.EntityTracker1_9.gameMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setGameMode(com.viaversion.viaversion.protocols.protocol1_9to1_8.chat.GameMode arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.EntityTracker1_9.gameMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getCurrentTeam() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.EntityTracker1_9.currentTeam
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setCurrentTeam(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.EntityTracker1_9.currentTeam
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setHeldItemSlot(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.EntityTracker1_9.heldItemSlot
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
