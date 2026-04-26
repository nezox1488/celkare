package com.viaversion.viaversion.data.entity;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/data/entity/EntityTrackerBase.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class EntityTrackerBase implements com.viaversion.viaversion.api.data.entity.EntityTracker, com.viaversion.viaversion.api.data.entity.ClientEntityIdChangeListener {

    // ========== ПОЛЯ ==========
    private final com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap entityTypes;
    private final com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap entityData;
    private final com.viaversion.viaversion.api.connection.UserConnection connection;
    private final com.viaversion.viaversion.api.minecraft.entities.EntityType playerType;
    private int clientEntityId;
    private int currentWorldSectionHeight;
    private int currentMinY;
    private java.lang.String currentWorld;
    private int biomesSent;
    private java.util.Map dimensions;

    // ========== МЕТОДЫ ==========

    public EntityTrackerBase(com.viaversion.viaversion.api.connection.UserConnection arg0, com.viaversion.viaversion.api.minecraft.entities.EntityType arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.data.entity.EntityTrackerBase.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public EntityTrackerBase(com.viaversion.viaversion.api.connection.UserConnection arg0, com.viaversion.viaversion.api.minecraft.entities.EntityType arg1, boolean arg2) {
        // Байткод инструкций: 33
        // Вызовы методов: java.lang.Object.<init>, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMap.hashmap, java.util.Collections.emptyMap
        // Доступ к полям: com.viaversion.viaversion.data.entity.EntityTrackerBase.entityTypes, com.viaversion.viaversion.data.entity.EntityTrackerBase.clientEntityId, com.viaversion.viaversion.data.entity.EntityTrackerBase.currentWorldSectionHeight, com.viaversion.viaversion.data.entity.EntityTrackerBase.biomesSent, com.viaversion.viaversion.data.entity.EntityTrackerBase.dimensions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.connection.UserConnection user() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.data.entity.EntityTrackerBase.connection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void addEntity(int arg0, com.viaversion.viaversion.api.minecraft.entities.EntityType arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.put
        // Доступ к полям: com.viaversion.viaversion.data.entity.EntityTrackerBase.entityTypes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasEntity(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.containsKey
        // Доступ к полям: com.viaversion.viaversion.data.entity.EntityTrackerBase.entityTypes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.viaversion.viaversion.api.minecraft.entities.EntityType entityType(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.get
        // Доступ к полям: com.viaversion.viaversion.data.entity.EntityTrackerBase.entityTypes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.data.entity.StoredEntityData entityData(int arg0) {
        // Байткод инструкций: 28
        // Строковые константы: "Entity data storage has to be ..."
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument, com.viaversion.viaversion.data.entity.EntityTrackerBase.entityType, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.computeIfAbsent
        // Доступ к полям: com.viaversion.viaversion.data.entity.EntityTrackerBase.entityData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.data.entity.StoredEntityData entityDataIfPresent(int arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "Entity data storage has to be ..."
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.get
        // Доступ к полям: com.viaversion.viaversion.data.entity.EntityTrackerBase.entityData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void removeEntity(int arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.remove
        // Доступ к полям: com.viaversion.viaversion.data.entity.EntityTrackerBase.entityTypes, com.viaversion.viaversion.data.entity.EntityTrackerBase.entityData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clearEntities() {
        // Байткод инструкций: 11
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.clear
        // Доступ к полям: com.viaversion.viaversion.data.entity.EntityTrackerBase.entityTypes, com.viaversion.viaversion.data.entity.EntityTrackerBase.entityData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int clientEntityId() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.data.entity.EntityTrackerBase.clientEntityId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setClientEntityId(int arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.put, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.remove
        // Доступ к полям: com.viaversion.viaversion.data.entity.EntityTrackerBase.playerType, com.viaversion.viaversion.data.entity.EntityTrackerBase.entityTypes, com.viaversion.viaversion.data.entity.EntityTrackerBase.clientEntityId, com.viaversion.viaversion.data.entity.EntityTrackerBase.entityData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean trackClientEntity() {
        // Байткод инструкций: 17
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.put
        // Доступ к полям: com.viaversion.viaversion.data.entity.EntityTrackerBase.clientEntityId, com.viaversion.viaversion.data.entity.EntityTrackerBase.entityTypes, com.viaversion.viaversion.data.entity.EntityTrackerBase.playerType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int currentWorldSectionHeight() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.data.entity.EntityTrackerBase.currentWorldSectionHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setCurrentWorldSectionHeight(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.data.entity.EntityTrackerBase.currentWorldSectionHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int currentMinY() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.data.entity.EntityTrackerBase.currentMinY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setCurrentMinY(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.data.entity.EntityTrackerBase.currentMinY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String currentWorld() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.data.entity.EntityTrackerBase.currentWorld
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setCurrentWorld(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.data.entity.EntityTrackerBase.currentWorld
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int biomesSent() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.data.entity.EntityTrackerBase.biomesSent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setBiomesSent(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.data.entity.EntityTrackerBase.biomesSent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.minecraft.entities.EntityType playerType() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.data.entity.EntityTrackerBase.playerType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.data.entity.DimensionData dimensionData(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: com.viaversion.viaversion.data.entity.EntityTrackerBase.dimensions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setDimensions(java.util.Map arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.data.entity.EntityTrackerBase.dimensions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static com.viaversion.viaversion.api.data.entity.StoredEntityData lambda$entityData$0(com.viaversion.viaversion.api.minecraft.entities.EntityType arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.data.entity.StoredEntityImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
