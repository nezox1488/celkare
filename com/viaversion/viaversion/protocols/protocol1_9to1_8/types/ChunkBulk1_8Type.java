package com.viaversion.viaversion.protocols.protocol1_9to1_8.types;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_9to1_8/types/ChunkBulk1_8Type.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ChunkBulk1_8Type extends com.viaversion.viaversion.api.type.PartialType {

    // ========== ПОЛЯ ==========
    private static final int BLOCKS_PER_SECTION = 4096;
    private static final int BLOCKS_BYTES = 8192;
    private static final int LIGHT_BYTES = 2048;
    private static final int BIOME_BYTES = 256;

    // ========== МЕТОДЫ ==========

    public ChunkBulk1_8Type(com.viaversion.viaversion.protocols.protocol1_9_3to1_9_1_2.storage.ClientWorld arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.api.type.PartialType.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Class getBaseClass() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.minecraft.chunks.Chunk[] read(io.netty.buffer.ByteBuf arg0, com.viaversion.viaversion.protocols.protocol1_9_3to1_9_1_2.storage.ClientWorld arg1) throws java.lang.Exception {
        // Байткод инструкций: 64
        // Вызовы методов: io.netty.buffer.ByteBuf.readBoolean, com.viaversion.viaversion.api.type.types.VarIntType.readPrimitive, com.viaversion.viaversion.protocols.protocol1_9to1_8.types.ChunkBulk1_8Type$ChunkBulkSection.<init>, com.viaversion.viaversion.protocols.protocol1_9to1_8.types.ChunkBulk1_8Type$ChunkBulkSection.readData, com.viaversion.viaversion.protocols.protocol1_9to1_8.types.ChunkBulk1_8Type$ChunkBulkSection.access$000 и другие...
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.VAR_INT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(io.netty.buffer.ByteBuf arg0, com.viaversion.viaversion.protocols.protocol1_9_3to1_9_1_2.storage.ClientWorld arg1, com.viaversion.viaversion.api.minecraft.chunks.Chunk[] arg2) throws java.lang.Exception {
        // Байткод инструкций: 115
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.chunks.Chunk.getSections, com.viaversion.viaversion.api.minecraft.chunks.ChunkSection.getLight, com.viaversion.viaversion.api.minecraft.chunks.ChunkSectionLight.hasSkyLight, io.netty.buffer.ByteBuf.writeBoolean, com.viaversion.viaversion.api.type.types.VarIntType.writePrimitive и другие...
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.VAR_INT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(io.netty.buffer.ByteBuf arg0, java.lang.Object arg1, java.lang.Object arg2) throws java.lang.Exception {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_9to1_8.types.ChunkBulk1_8Type.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object read(io.netty.buffer.ByteBuf arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_9to1_8.types.ChunkBulk1_8Type.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
