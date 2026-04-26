package com.viaversion.viaversion.api.data.entity;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/data/entity/EntityTracker.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface EntityTracker {

    // ========== МЕТОДЫ ==========

    public abstract com.viaversion.viaversion.api.connection.UserConnection user();

    public abstract void addEntity(int arg0, com.viaversion.viaversion.api.minecraft.entities.EntityType arg1);

    public abstract boolean hasEntity(int arg0);

    public abstract com.viaversion.viaversion.api.minecraft.entities.EntityType entityType(int arg0);

    public abstract void removeEntity(int arg0);

    public abstract void clearEntities();

    public abstract com.viaversion.viaversion.api.data.entity.StoredEntityData entityData(int arg0);

    public abstract com.viaversion.viaversion.api.data.entity.StoredEntityData entityDataIfPresent(int arg0);

    public abstract int clientEntityId();

    public abstract void setClientEntityId(int arg0);

    public abstract int currentWorldSectionHeight();

    public abstract void setCurrentWorldSectionHeight(int arg0);

    public abstract int currentMinY();

    public abstract void setCurrentMinY(int arg0);

    public abstract java.lang.String currentWorld();

    public abstract void setCurrentWorld(java.lang.String arg0);

    public abstract int biomesSent();

    public abstract void setBiomesSent(int arg0);

    public abstract com.viaversion.viaversion.api.minecraft.entities.EntityType playerType();

    public abstract com.viaversion.viaversion.api.data.entity.DimensionData dimensionData(java.lang.String arg0);

    public abstract void setDimensions(java.util.Map arg0);

    public abstract boolean trackClientEntity();

}
