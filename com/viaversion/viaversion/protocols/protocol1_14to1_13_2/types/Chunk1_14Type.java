package com.viaversion.viaversion.protocols.protocol1_14to1_13_2.types;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_14to1_13_2/types/Chunk1_14Type.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Chunk1_14Type extends com.viaversion.viaversion.api.type.Type {

    // ========== МЕТОДЫ ==========

    public Chunk1_14Type() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.api.type.Type.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.minecraft.chunks.Chunk read(io.netty.buffer.ByteBuf arg0) throws java.lang.Exception {
        // Байткод инструкций: 137
        // Строковые константы: "Found ", " more bytes than expected whil...", "/"
        // Вызовы методов: io.netty.buffer.ByteBuf.readInt, io.netty.buffer.ByteBuf.readBoolean, com.viaversion.viaversion.api.type.types.VarIntType.readPrimitive, com.viaversion.viaversion.api.type.Type.read, io.netty.buffer.ByteBuf.readShort и другие...
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.VAR_INT, com.viaversion.viaversion.api.type.Type.NBT, com.viaversion.viaversion.api.type.types.version.Types1_13.CHUNK_SECTION, com.viaversion.viaversion.api.type.Type.NBT_ARRAY, com.viaversion.viaversion.api.type.Type.REMAINING_BYTES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(io.netty.buffer.ByteBuf arg0, com.viaversion.viaversion.api.minecraft.chunks.Chunk arg1) throws java.lang.Exception {
        // Байткод инструкций: 131
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.chunks.Chunk.getX, io.netty.buffer.ByteBuf.writeInt, com.viaversion.viaversion.api.minecraft.chunks.Chunk.getZ, com.viaversion.viaversion.api.minecraft.chunks.Chunk.isFullChunk, io.netty.buffer.ByteBuf.writeBoolean и другие...
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.VAR_INT, com.viaversion.viaversion.api.type.Type.NBT, com.viaversion.viaversion.api.type.types.version.Types1_13.CHUNK_SECTION, com.viaversion.viaversion.api.type.Type.NBT_ARRAY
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
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_14to1_13_2.types.Chunk1_14Type.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(io.netty.buffer.ByteBuf arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_14to1_13_2.types.Chunk1_14Type.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
