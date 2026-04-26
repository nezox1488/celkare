package com.viaversion.viaversion.protocols.protocol1_18to1_17_1.types;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_18to1_17_1/types/Chunk1_18Type.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Chunk1_18Type extends com.viaversion.viaversion.api.type.Type {

    // ========== ПОЛЯ ==========
    private final com.viaversion.viaversion.api.type.types.version.ChunkSectionType1_18 sectionType;
    private final int ySectionCount;

    // ========== МЕТОДЫ ==========

    public Chunk1_18Type(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 22
        // Вызовы методов: com.viaversion.viaversion.api.type.Type.<init>, com.google.common.base.Preconditions.checkArgument, com.viaversion.viaversion.api.type.types.version.ChunkSectionType1_18.<init>
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_18to1_17_1.types.Chunk1_18Type.sectionType, com.viaversion.viaversion.protocols.protocol1_18to1_17_1.types.Chunk1_18Type.ySectionCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.minecraft.chunks.Chunk read(io.netty.buffer.ByteBuf arg0) throws java.lang.Exception {
        // Байткод инструкций: 85
        // Вызовы методов: io.netty.buffer.ByteBuf.readInt, com.viaversion.viaversion.api.type.Type.read, com.viaversion.viaversion.api.type.types.VarIntType.readPrimitive, io.netty.buffer.ByteBuf.readBytes, com.viaversion.viaversion.api.type.types.version.ChunkSectionType1_18.read и другие...
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.NBT, com.viaversion.viaversion.api.type.Type.VAR_INT, com.viaversion.viaversion.protocols.protocol1_18to1_17_1.types.Chunk1_18Type.ySectionCount, com.viaversion.viaversion.protocols.protocol1_18to1_17_1.types.Chunk1_18Type.sectionType, com.viaversion.viaversion.api.type.types.version.Types1_18.BLOCK_ENTITY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(io.netty.buffer.ByteBuf arg0, com.viaversion.viaversion.api.minecraft.chunks.Chunk arg1) throws java.lang.Exception {
        // Байткод инструкций: 96
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.chunks.Chunk.getX, io.netty.buffer.ByteBuf.writeInt, com.viaversion.viaversion.api.minecraft.chunks.Chunk.getZ, com.viaversion.viaversion.api.minecraft.chunks.Chunk.getHeightMap, com.viaversion.viaversion.api.type.Type.write и другие...
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.NBT, com.viaversion.viaversion.protocols.protocol1_18to1_17_1.types.Chunk1_18Type.sectionType, com.viaversion.viaversion.api.type.Type.VAR_INT, com.viaversion.viaversion.api.type.types.version.Types1_18.BLOCK_ENTITY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Class getBaseClass() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object read(io.netty.buffer.ByteBuf arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_18to1_17_1.types.Chunk1_18Type.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(io.netty.buffer.ByteBuf arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_18to1_17_1.types.Chunk1_18Type.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
