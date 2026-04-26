package com.viaversion.viaversion.protocols.protocol1_9to1_8.types;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_9to1_8/types/Chunk1_8Type.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Chunk1_8Type extends com.viaversion.viaversion.api.type.PartialType {

    // ========== МЕТОДЫ ==========

    public Chunk1_8Type(com.viaversion.viaversion.protocols.protocol1_9_3to1_9_1_2.storage.ClientWorld arg0) {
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

    public com.viaversion.viaversion.api.minecraft.chunks.Chunk read(io.netty.buffer.ByteBuf arg0, com.viaversion.viaversion.protocols.protocol1_9_3to1_9_1_2.storage.ClientWorld arg1) throws java.lang.Exception {
        // Байткод инструкций: 59
        // Вызовы методов: io.netty.buffer.ByteBuf.readInt, io.netty.buffer.ByteBuf.readBoolean, io.netty.buffer.ByteBuf.readUnsignedShort, com.viaversion.viaversion.api.type.types.VarIntType.readPrimitive, io.netty.buffer.ByteBuf.readBytes и другие...
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.VAR_INT, com.viaversion.viaversion.api.minecraft.Environment.NORMAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(io.netty.buffer.ByteBuf arg0, com.viaversion.viaversion.protocols.protocol1_9_3to1_9_1_2.storage.ClientWorld arg1, com.viaversion.viaversion.api.minecraft.chunks.Chunk arg2) throws java.lang.Exception {
        // Байткод инструкций: 33
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.chunks.Chunk.getX, io.netty.buffer.ByteBuf.writeInt, com.viaversion.viaversion.api.minecraft.chunks.Chunk.getZ, com.viaversion.viaversion.api.minecraft.chunks.Chunk.isFullChunk, io.netty.buffer.ByteBuf.writeBoolean
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.VAR_INT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.viaversion.viaversion.api.minecraft.chunks.Chunk deserialize(int arg0, int arg1, boolean arg2, boolean arg3, int arg4, byte[] arg5) throws java.lang.Exception {
        // Байткод инструкций: 122
        // Вызовы методов: io.netty.buffer.Unpooled.wrappedBuffer, com.viaversion.viaversion.api.type.Type.read, com.viaversion.viaversion.api.minecraft.chunks.ChunkSection.getLight, com.viaversion.viaversion.api.minecraft.chunks.ChunkSectionLight.readBlockLight, com.viaversion.viaversion.api.minecraft.chunks.ChunkSectionLight.readSkyLight и другие...
        // Доступ к полям: com.viaversion.viaversion.api.type.types.version.Types1_8.CHUNK_SECTION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] serialize(com.viaversion.viaversion.api.minecraft.chunks.Chunk arg0) throws java.lang.Exception {
        // Байткод инструкций: 136
        // Вызовы методов: io.netty.buffer.Unpooled.buffer, com.viaversion.viaversion.api.minecraft.chunks.Chunk.getSections, com.viaversion.viaversion.api.minecraft.chunks.Chunk.getBitmask, com.viaversion.viaversion.api.type.Type.write, com.viaversion.viaversion.api.minecraft.chunks.ChunkSection.getLight и другие...
        // Доступ к полям: com.viaversion.viaversion.api.type.types.version.Types1_8.CHUNK_SECTION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(io.netty.buffer.ByteBuf arg0, java.lang.Object arg1, java.lang.Object arg2) throws java.lang.Exception {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_9to1_8.types.Chunk1_8Type.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object read(io.netty.buffer.ByteBuf arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_9to1_8.types.Chunk1_8Type.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
