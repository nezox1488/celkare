package de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage;

// Декомпилировано с демаппингом из: de/gerrygames/viarewind/protocol/protocol1_7_6_10to1_8/storage/EntityTracker.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class EntityTracker extends com.viaversion.viaversion.api.connection.StoredObject implements com.viaversion.viaversion.api.data.entity.ClientEntityIdChangeListener {

    // ========== ПОЛЯ ==========
    private final java.util.Map clientEntityTypes;
    private final java.util.Map metadataBuffer;
    private final java.util.Map vehicles;
    private final java.util.Map entityReplacements;
    private final java.util.Map playersByEntityId;
    private final java.util.Map playersByUniqueId;
    private final java.util.Map playerEquipment;
    private int gamemode;
    private int playerId;
    private int spectating;
    private int dimension;

    // ========== МЕТОДЫ ==========

    public EntityTracker(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 51
        // Вызовы методов: com.viaversion.viaversion.api.connection.StoredObject.<init>, java.util.concurrent.ConcurrentHashMap.<init>, java.util.HashMap.<init> и другие...
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.EntityTracker.clientEntityTypes, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.EntityTracker.metadataBuffer, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.EntityTracker.vehicles, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.EntityTracker.entityReplacements, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.EntityTracker.playersByEntityId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeEntity(int arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Map.remove, java.util.Map.containsKey, de.gerrygames.viarewind.replacement.EntityReplacement.despawn
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.EntityTracker.clientEntityTypes, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.EntityTracker.entityReplacements, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.EntityTracker.playersByEntityId, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.EntityTracker.playersByUniqueId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addPlayer(java.lang.Integer arg0, java.util.UUID arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.Map.put
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.EntityTracker.playersByUniqueId, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.EntityTracker.playersByEntityId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.UUID getPlayerUUID(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Map.get
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.EntityTracker.playersByEntityId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getPlayerEntityId(java.util.UUID arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Map.getOrDefault, java.lang.Integer.intValue
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.EntityTracker.playersByUniqueId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.viaversion.viaversion.api.minecraft.item.Item[] getPlayerEquipment(java.util.UUID arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.EntityTracker.playerEquipment
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setPlayerEquipment(java.util.UUID arg0, com.viaversion.viaversion.api.minecraft.item.Item[] arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Map.put
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.EntityTracker.playerEquipment
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Map getClientEntityTypes() {
        // Байткод инструкций: 3
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.EntityTracker.clientEntityTypes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void addMetadataToBuffer(int arg0, java.util.List arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Map.containsKey, java.util.Map.get, java.util.List.addAll, java.util.List.isEmpty
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.EntityTracker.metadataBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addEntityReplacement(de.gerrygames.viarewind.replacement.EntityReplacement arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: de.gerrygames.viarewind.replacement.EntityReplacement.getEntityId, java.lang.Integer.valueOf, java.util.Map.put
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.EntityTracker.entityReplacements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public de.gerrygames.viarewind.replacement.EntityReplacement getEntityReplacement(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Map.get
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.EntityTracker.entityReplacements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getBufferedMetadata(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Map.get
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.EntityTracker.metadataBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void sendMetadataBuffer(int arg0) {
        // Байткод инструкций: 85
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Map.containsKey, java.util.Map.get, java.util.Map.remove, de.gerrygames.viarewind.replacement.EntityReplacement.updateMetadata и другие...
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.EntityTracker.metadataBuffer, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.EntityTracker.entityReplacements, com.viaversion.viaversion.api.type.Type.VAR_INT, com.viaversion.viaversion.api.type.types.version.Types1_8.METADATA_LIST
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getVehicle(int arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Map$Entry.getValue
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.EntityTracker.vehicles
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getPassenger(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Map.getOrDefault, java.lang.Integer.intValue
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.EntityTracker.vehicles
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setPassenger(int arg0, int arg1) {
        // Байткод инструкций: 107
        // Вызовы методов: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.EntityTracker.getUser, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.create, java.lang.Integer.valueOf, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.write, de.gerrygames.viarewind.utils.PacketUtil.sendToServer и другие...
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.EntityTracker.spectating, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.EntityTracker.playerId, com.viaversion.viaversion.api.type.Type.VAR_INT, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.EntityTracker.vehicles
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getSpectating() {
        // Байткод инструкций: 3
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.EntityTracker.spectating
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean setSpectating(int arg0) {
        // Байткод инструкций: 139
        // Вызовы методов: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.EntityTracker.getPassenger, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.EntityTracker.getUser, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.create, java.lang.Integer.valueOf, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.write и другие...
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.EntityTracker.playerId, com.viaversion.viaversion.api.type.Type.VAR_INT, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.EntityTracker.spectating, com.viaversion.viaversion.api.type.Type.INT, com.viaversion.viaversion.api.type.Type.BOOLEAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getGamemode() {
        // Байткод инструкций: 3
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.EntityTracker.gamemode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setGamemode(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.EntityTracker.gamemode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getPlayerId() {
        // Байткод инструкций: 3
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.EntityTracker.playerId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setPlayerId(int arg0) {
        // Байткод инструкций: 7
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.EntityTracker.spectating, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.EntityTracker.playerId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clearEntities() {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.Map.clear
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.EntityTracker.clientEntityTypes, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.EntityTracker.entityReplacements, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.EntityTracker.vehicles, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.EntityTracker.metadataBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getDimension() {
        // Байткод инструкций: 3
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.EntityTracker.dimension
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setDimension(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.EntityTracker.dimension
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setClientEntityId(int arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Map.remove, java.util.Map.put
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.EntityTracker.spectating, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.EntityTracker.playerId, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.storage.EntityTracker.clientEntityTypes, com.viaversion.viaversion.api.minecraft.entities.Entity1_10Types$EntityType.ENTITY_HUMAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
