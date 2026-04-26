package de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage;

// Декомпилировано с демаппингом из: de/gerrygames/viarewind/protocol/protocol1_8to1_9/storage/EntityTracker.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class EntityTracker extends com.viaversion.viaversion.api.connection.StoredObject implements com.viaversion.viaversion.api.data.entity.ClientEntityIdChangeListener {

    // ========== ПОЛЯ ==========
    private final java.util.Map vehicleMap;
    private final java.util.Map clientEntityTypes;
    private final java.util.Map metadataBuffer;
    private final java.util.Map entityReplacements;
    private final java.util.Map entityOffsets;
    private int playerId;
    private int playerGamemode;

    // ========== МЕТОДЫ ==========

    public EntityTracker(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: com.viaversion.viaversion.api.connection.StoredObject.<init>, java.util.concurrent.ConcurrentHashMap.<init>
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.EntityTracker.vehicleMap, de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.EntityTracker.clientEntityTypes, de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.EntityTracker.metadataBuffer, de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.EntityTracker.entityReplacements, de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.EntityTracker.entityOffsets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setPlayerId(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.EntityTracker.playerId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getPlayerId() {
        // Байткод инструкций: 3
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.EntityTracker.playerId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getPlayerGamemode() {
        // Байткод инструкций: 3
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.EntityTracker.playerGamemode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setPlayerGamemode(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.EntityTracker.playerGamemode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeEntity(int arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Map.remove, java.util.Map.forEach, java.util.Map.entrySet, java.util.Set.removeIf
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.EntityTracker.vehicleMap, de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.EntityTracker.clientEntityTypes, de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.EntityTracker.entityOffsets, de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.EntityTracker.entityReplacements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void resetEntityOffset(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Map.remove
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.EntityTracker.entityOffsets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.minecraft.Vector getEntityOffset(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Map.computeIfAbsent
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.EntityTracker.entityOffsets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void addToEntityOffset(int arg0, short arg1, short arg2, short arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Map.compute
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.EntityTracker.entityOffsets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setEntityOffset(int arg0, short arg1, short arg2, short arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Map.compute
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.EntityTracker.entityOffsets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setEntityOffset(int arg0, com.viaversion.viaversion.api.minecraft.Vector arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Map.put
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.EntityTracker.entityOffsets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List getPassengers(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Integer.valueOf, java.util.ArrayList.<init>, java.util.Map.getOrDefault
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.EntityTracker.vehicleMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setPassengers(int arg0, java.util.List arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Map.put
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.EntityTracker.vehicleMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addEntityReplacement(de.gerrygames.viarewind.replacement.EntityReplacement arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: de.gerrygames.viarewind.replacement.EntityReplacement.getEntityId, java.lang.Integer.valueOf, java.util.Map.put
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.EntityTracker.entityReplacements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public de.gerrygames.viarewind.replacement.EntityReplacement getEntityReplacement(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Map.get
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.EntityTracker.entityReplacements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map getClientEntityTypes() {
        // Байткод инструкций: 3
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.EntityTracker.clientEntityTypes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void addMetadataToBuffer(int arg0, java.util.List arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Map.containsKey, java.util.Map.get, java.util.List.addAll, java.util.List.isEmpty
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.EntityTracker.metadataBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List getBufferedMetadata(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Map.get
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.EntityTracker.metadataBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isInsideVehicle(int arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.util.Map.values, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.Integer.valueOf
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.EntityTracker.vehicleMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getVehicle(int arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Map$Entry.getValue
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.EntityTracker.vehicleMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isPassenger(int arg0, int arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Map.containsKey, java.util.Map.get, java.util.List.contains
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.EntityTracker.vehicleMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void sendMetadataBuffer(int arg0) {
        // Байткод инструкций: 89
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Map.containsKey, java.util.Map.get, java.util.Map.remove, de.gerrygames.viarewind.replacement.EntityReplacement.updateMetadata и другие...
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.EntityTracker.metadataBuffer, de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.EntityTracker.entityReplacements, com.viaversion.viaversion.api.type.Type.VAR_INT, com.viaversion.viaversion.api.type.types.version.Types1_8.METADATA_LIST
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setClientEntityId(int arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Map.remove, java.util.Map.put
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.EntityTracker.clientEntityTypes, de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.EntityTracker.playerId, com.viaversion.viaversion.api.minecraft.entities.Entity1_10Types$EntityType.ENTITY_HUMAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static com.viaversion.viaversion.api.minecraft.Vector lambda$setEntityOffset$4(short arg0, short arg1, short arg2, java.lang.Integer arg3, com.viaversion.viaversion.api.minecraft.Vector arg4) {
        // Байткод инструкций: 21
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.Vector.<init>, com.viaversion.viaversion.api.minecraft.Vector.setBlockX, com.viaversion.viaversion.api.minecraft.Vector.setBlockY, com.viaversion.viaversion.api.minecraft.Vector.setBlockZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.viaversion.viaversion.api.minecraft.Vector lambda$addToEntityOffset$3(short arg0, short arg1, short arg2, java.lang.Integer arg3, com.viaversion.viaversion.api.minecraft.Vector arg4) {
        // Байткод инструкций: 30
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.Vector.<init>, com.viaversion.viaversion.api.minecraft.Vector.getBlockX, com.viaversion.viaversion.api.minecraft.Vector.setBlockX, com.viaversion.viaversion.api.minecraft.Vector.getBlockY, com.viaversion.viaversion.api.minecraft.Vector.setBlockY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.viaversion.viaversion.api.minecraft.Vector lambda$getEntityOffset$2(java.lang.Integer arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.Vector.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean lambda$removeEntity$1(java.util.Map$Entry arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Map$Entry.getValue, java.util.List.isEmpty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static void lambda$removeEntity$0(int arg0, java.lang.Integer arg1, java.util.List arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Integer.valueOf, java.util.List.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
