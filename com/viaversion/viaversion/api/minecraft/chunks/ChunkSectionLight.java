package com.viaversion.viaversion.api.minecraft.chunks;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/minecraft/chunks/ChunkSectionLight.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface ChunkSectionLight {

    // ========== ПОЛЯ ==========
    public static final int LIGHT_LENGTH = 2048;

    // ========== МЕТОДЫ ==========

    public abstract boolean hasSkyLight();

    public abstract boolean hasBlockLight();

    public abstract byte[] getSkyLight();

    public abstract byte[] getBlockLight();

    public abstract void setSkyLight(byte[] arg0);

    public abstract void setBlockLight(byte[] arg0);

    public abstract com.viaversion.viaversion.api.minecraft.chunks.NibbleArray getSkyLightNibbleArray();

    public abstract com.viaversion.viaversion.api.minecraft.chunks.NibbleArray getBlockLightNibbleArray();

    public abstract void readSkyLight(io.netty.buffer.ByteBuf arg0);

    public abstract void readBlockLight(io.netty.buffer.ByteBuf arg0);

    public abstract void writeSkyLight(io.netty.buffer.ByteBuf arg0);

    public abstract void writeBlockLight(io.netty.buffer.ByteBuf arg0);

}
