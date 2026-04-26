package com.viaversion.viaversion.api.minecraft.chunks;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/minecraft/chunks/Chunk.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface Chunk {

    // ========== МЕТОДЫ ==========

    public abstract int getX();

    public abstract int getZ();

    public abstract boolean isBiomeData();

    public abstract boolean isFullChunk();

    public abstract boolean isIgnoreOldLightData();

    public abstract void setIgnoreOldLightData(boolean arg0);

    public abstract int getBitmask();

    public abstract void setBitmask(int arg0);

    public abstract java.util.BitSet getChunkMask();

    public abstract void setChunkMask(java.util.BitSet arg0);

    public abstract com.viaversion.viaversion.api.minecraft.chunks.ChunkSection[] getSections();

    public abstract void setSections(com.viaversion.viaversion.api.minecraft.chunks.ChunkSection[] arg0);

    public abstract int[] getBiomeData();

    public abstract void setBiomeData(int[] arg0);

    public abstract com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag getHeightMap();

    public abstract void setHeightMap(com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg0);

    public abstract java.util.List getBlockEntities();

    public abstract java.util.List blockEntities();

}
