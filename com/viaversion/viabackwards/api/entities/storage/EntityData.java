package com.viaversion.viabackwards.api.entities.storage;

// Декомпилировано с демаппингом из: com/viaversion/viabackwards/api/entities/storage/EntityData.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class EntityData {

    // ========== ПОЛЯ ==========
    private final com.viaversion.viabackwards.api.BackwardsProtocol protocol;
    private final int field4;
    private final int replacementId;
    private final java.lang.String key;
    private com.viaversion.viabackwards.api.entities.storage.EntityData$NameVisibility nameVisibility;
    private com.viaversion.viabackwards.api.entities.storage.EntityData$MetaCreator defaultMeta;

    // ========== МЕТОДЫ ==========

    public EntityData(com.viaversion.viabackwards.api.BackwardsProtocol arg0, com.viaversion.viaversion.api.minecraft.entities.EntityType arg1, int arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.entities.EntityType.name, com.viaversion.viaversion.api.minecraft.entities.EntityType.getId, com.viaversion.viabackwards.api.entities.storage.EntityData.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public EntityData(com.viaversion.viabackwards.api.BackwardsProtocol arg0, java.lang.String arg1, int arg2, int arg3) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Object.<init>, java.lang.String.toLowerCase
        // Доступ к полям: com.viaversion.viabackwards.api.entities.storage.EntityData$NameVisibility.NONE, com.viaversion.viabackwards.api.entities.storage.EntityData.nameVisibility, com.viaversion.viabackwards.api.entities.storage.EntityData.protocol, com.viaversion.viabackwards.api.entities.storage.EntityData.id, com.viaversion.viabackwards.api.entities.storage.EntityData.replacementId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viabackwards.api.entities.storage.EntityData jsonName() {
        // Байткод инструкций: 5
        // Доступ к полям: com.viaversion.viabackwards.api.entities.storage.EntityData$NameVisibility.JSON, com.viaversion.viabackwards.api.entities.storage.EntityData.nameVisibility
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viabackwards.api.entities.storage.EntityData plainName() {
        // Байткод инструкций: 5
        // Доступ к полям: com.viaversion.viabackwards.api.entities.storage.EntityData$NameVisibility.PLAIN, com.viaversion.viabackwards.api.entities.storage.EntityData.nameVisibility
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viabackwards.api.entities.storage.EntityData spawnMetadata(com.viaversion.viabackwards.api.entities.storage.EntityData$MetaCreator arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.viaversion.viabackwards.api.entities.storage.EntityData.defaultMeta
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hasBaseMeta() {
        // Байткод инструкций: 9
        // Доступ к полям: com.viaversion.viabackwards.api.entities.storage.EntityData.defaultMeta
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int typeId() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.api.entities.storage.EntityData.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object mobName() {
        // Байткод инструкций: 50
        // Строковые константы: "Entity name for ", " not found in protocol "
        // Вызовы методов: com.viaversion.viabackwards.api.BackwardsProtocol.getMappingData, com.viaversion.viabackwards.api.data.BackwardsMappings.mappedEntityName, com.viaversion.viabackwards.ViaBackwards.getPlatform, com.viaversion.viabackwards.api.ViaBackwardsPlatform.getLogger, java.lang.StringBuilder.<init>
        // Доступ к полям: com.viaversion.viabackwards.api.entities.storage.EntityData.nameVisibility, com.viaversion.viabackwards.api.entities.storage.EntityData$NameVisibility.NONE, com.viaversion.viabackwards.api.entities.storage.EntityData.protocol, com.viaversion.viabackwards.api.entities.storage.EntityData.key, com.viaversion.viabackwards.api.entities.storage.EntityData$NameVisibility.JSON
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int replacementId() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.api.entities.storage.EntityData.replacementId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.viaversion.viabackwards.api.entities.storage.EntityData$MetaCreator defaultMeta() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.api.entities.storage.EntityData.defaultMeta
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isObjectType() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int objectData() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 29
        // Строковые константы: "EntityData{id=", ", mobName='", ", replacementId=" и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.viaversion.viabackwards.api.entities.storage.EntityData.id, com.viaversion.viabackwards.api.entities.storage.EntityData.key, com.viaversion.viabackwards.api.entities.storage.EntityData.replacementId, com.viaversion.viabackwards.api.entities.storage.EntityData.defaultMeta
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
