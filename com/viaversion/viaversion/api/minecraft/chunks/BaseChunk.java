package com.viaversion.viaversion.api.minecraft.chunks;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/minecraft/chunks/BaseChunk.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class BaseChunk implements com.viaversion.viaversion.api.minecraft.chunks.Chunk {

    // ========== ПОЛЯ ==========
    protected final int x;
    protected final int z;
    protected final boolean fullChunk;
    protected boolean ignoreOldLightData;
    protected java.util.BitSet chunkSectionBitSet;
    protected int bitmask;
    protected com.viaversion.viaversion.api.minecraft.chunks.ChunkSection[] sections;
    protected int[] biomeData;
    protected com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag heightMap;
    protected final java.util.List blockEntities;

    // ========== МЕТОДЫ ==========

    public BaseChunk(int arg0, int arg1, boolean arg2, boolean arg3, java.util.BitSet arg4, com.viaversion.viaversion.api.minecraft.chunks.ChunkSection[] arg5, int[] arg6, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg7, java.util.List arg8) {
        // Байткод инструкций: 30
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.chunks.BaseChunk.x, com.viaversion.viaversion.api.minecraft.chunks.BaseChunk.z, com.viaversion.viaversion.api.minecraft.chunks.BaseChunk.fullChunk, com.viaversion.viaversion.api.minecraft.chunks.BaseChunk.ignoreOldLightData, com.viaversion.viaversion.api.minecraft.chunks.BaseChunk.chunkSectionBitSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BaseChunk(int arg0, int arg1, boolean arg2, boolean arg3, int arg4, com.viaversion.viaversion.api.minecraft.chunks.ChunkSection[] arg5, int[] arg6, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg7, java.util.List arg8) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.chunks.BaseChunk.<init>
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.chunks.BaseChunk.bitmask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BaseChunk(int arg0, int arg1, boolean arg2, boolean arg3, int arg4, com.viaversion.viaversion.api.minecraft.chunks.ChunkSection[] arg5, int[] arg6, java.util.List arg7) {
        // Байткод инструкций: 12
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.chunks.BaseChunk.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isBiomeData() {
        // Байткод инструкций: 9
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.chunks.BaseChunk.biomeData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getX() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.chunks.BaseChunk.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getZ() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.chunks.BaseChunk.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isFullChunk() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.chunks.BaseChunk.fullChunk
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isIgnoreOldLightData() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.chunks.BaseChunk.ignoreOldLightData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setIgnoreOldLightData(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.chunks.BaseChunk.ignoreOldLightData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getBitmask() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.chunks.BaseChunk.bitmask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setBitmask(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.chunks.BaseChunk.bitmask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.BitSet getChunkMask() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.chunks.BaseChunk.chunkSectionBitSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setChunkMask(java.util.BitSet arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.chunks.BaseChunk.chunkSectionBitSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.minecraft.chunks.ChunkSection[] getSections() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.chunks.BaseChunk.sections
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setSections(com.viaversion.viaversion.api.minecraft.chunks.ChunkSection[] arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.chunks.BaseChunk.sections
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int[] getBiomeData() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.chunks.BaseChunk.biomeData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setBiomeData(int[] arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.chunks.BaseChunk.biomeData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag getHeightMap() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.chunks.BaseChunk.heightMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setHeightMap(com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.chunks.BaseChunk.heightMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List getBlockEntities() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.chunks.BaseChunk.blockEntities
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List blockEntities() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
