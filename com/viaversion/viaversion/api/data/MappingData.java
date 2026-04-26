package com.viaversion.viaversion.api.data;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/data/MappingData.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface MappingData {

    // ========== МЕТОДЫ ==========

    public abstract void load();

    public abstract int getNewBlockStateId(int arg0);

    public abstract int getNewBlockId(int arg0);

    public abstract int getNewItemId(int arg0);

    public abstract int getOldItemId(int arg0);

    public abstract int getNewParticleId(int arg0);

    public abstract java.util.List getTags(com.viaversion.viaversion.api.minecraft.RegistryType arg0);

    public abstract com.viaversion.viaversion.util.Int2IntBiMap getItemMappings();

    public abstract com.viaversion.viaversion.api.data.ParticleMappings getParticleMappings();

    public abstract com.viaversion.viaversion.api.data.Mappings getBlockMappings();

    public abstract com.viaversion.viaversion.api.data.Mappings getBlockEntityMappings();

    public abstract com.viaversion.viaversion.api.data.Mappings getBlockStateMappings();

    public abstract com.viaversion.viaversion.api.data.Mappings getSoundMappings();

    public abstract com.viaversion.viaversion.api.data.Mappings getStatisticsMappings();

    public abstract com.viaversion.viaversion.api.data.Mappings getEnchantmentMappings();

    public abstract com.viaversion.viaversion.api.data.FullMappings getEntityMappings();

    public abstract com.viaversion.viaversion.api.data.FullMappings getArgumentTypeMappings();

    public abstract com.viaversion.viaversion.api.data.Mappings getPaintingMappings();

}
