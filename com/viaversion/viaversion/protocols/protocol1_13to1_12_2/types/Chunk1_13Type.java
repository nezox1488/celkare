package com.viaversion.viaversion.protocols.protocol1_13to1_12_2.types;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_13to1_12_2/types/Chunk1_13Type.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Chunk1_13Type extends com.viaversion.viaversion.api.type.PartialType {

    // ========== МЕТОДЫ ==========

    public Chunk1_13Type(com.viaversion.viaversion.protocols.protocol1_9_3to1_9_1_2.storage.ClientWorld arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.api.type.PartialType.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.minecraft.chunks.Chunk read(io.netty.buffer.ByteBuf arg0, com.viaversion.viaversion.protocols.protocol1_9_3to1_9_1_2.storage.ClientWorld arg1) throws java.lang.Exception {
        // Байткод инструкций: 164
        // Строковые константы: "Chunk x=", " z=", " doesn't have biome data!" и еще 3
        // Вызовы методов: io.netty.buffer.ByteBuf.readInt, io.netty.buffer.ByteBuf.readBoolean, com.viaversion.viaversion.api.type.types.VarIntType.readPrimitive, io.netty.buffer.ByteBuf.readSlice, com.viaversion.viaversion.api.type.Type.read и другие...
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.VAR_INT, com.viaversion.viaversion.api.type.types.version.Types1_13.CHUNK_SECTION, com.viaversion.viaversion.api.minecraft.Environment.NORMAL, java.util.logging.Level.WARNING, com.viaversion.viaversion.api.type.Type.NBT_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(io.netty.buffer.ByteBuf arg0, com.viaversion.viaversion.protocols.protocol1_9_3to1_9_1_2.storage.ClientWorld arg1, com.viaversion.viaversion.api.minecraft.chunks.Chunk arg2) throws java.lang.Exception {
        // Байткод инструкций: 133
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.chunks.Chunk.getX, io.netty.buffer.ByteBuf.writeInt, com.viaversion.viaversion.api.minecraft.chunks.Chunk.getZ, com.viaversion.viaversion.api.minecraft.chunks.Chunk.isFullChunk, io.netty.buffer.ByteBuf.writeBoolean и другие...
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.VAR_INT, com.viaversion.viaversion.api.type.types.version.Types1_13.CHUNK_SECTION, com.viaversion.viaversion.api.type.Type.NBT_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Class getBaseClass() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(io.netty.buffer.ByteBuf arg0, java.lang.Object arg1, java.lang.Object arg2) throws java.lang.Exception {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.types.Chunk1_13Type.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object read(io.netty.buffer.ByteBuf arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.types.Chunk1_13Type.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
