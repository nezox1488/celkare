package com.viaversion.viaversion.api.data.entity;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/data/entity/StoredEntityData.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface StoredEntityData {

    // ========== МЕТОДЫ ==========

    public abstract com.viaversion.viaversion.api.minecraft.entities.EntityType type();

    public abstract boolean has(java.lang.Class arg0);

    public abstract java.lang.Object get(java.lang.Class arg0);

    public abstract java.lang.Object remove(java.lang.Class arg0);

    public abstract void put(java.lang.Object arg0);

}
