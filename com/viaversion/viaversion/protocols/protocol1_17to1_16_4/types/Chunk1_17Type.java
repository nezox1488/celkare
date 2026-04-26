package com.viaversion.viaversion.protocols.protocol1_17to1_16_4.types;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_17to1_16_4/types/Chunk1_17Type.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Chunk1_17Type extends com.viaversion.viaversion.api.type.Type {

    // ========== ПОЛЯ ==========
    private static final com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag[] EMPTY_COMPOUNDS;
    private final int ySectionCount;

    // ========== МЕТОДЫ ==========

    public Chunk1_17Type(int arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.api.type.Type.<init>, com.google.common.base.Preconditions.checkArgument
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_17to1_16_4.types.Chunk1_17Type.ySectionCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.minecraft.chunks.Chunk read(io.netty.buffer.ByteBuf arg0) throws java.lang.Exception {
        // Байткод инструкций: 116
        // Строковые константы: "Found ", " more bytes than expected whil...", "/"
        // Вызовы методов: io.netty.buffer.ByteBuf.readInt, com.viaversion.viaversion.api.type.Type.read, java.util.BitSet.valueOf, com.viaversion.viaversion.api.type.types.VarIntType.readPrimitive, java.util.BitSet.get и другие...
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.LONG_ARRAY_PRIMITIVE, com.viaversion.viaversion.api.type.Type.NBT, com.viaversion.viaversion.api.type.Type.VAR_INT_ARRAY_PRIMITIVE, com.viaversion.viaversion.api.type.Type.VAR_INT, com.viaversion.viaversion.protocols.protocol1_17to1_16_4.types.Chunk1_17Type.ySectionCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(io.netty.buffer.ByteBuf arg0, com.viaversion.viaversion.api.minecraft.chunks.Chunk arg1) throws java.lang.Exception {
        // Байткод инструкций: 101
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.chunks.Chunk.getX, io.netty.buffer.ByteBuf.writeInt, com.viaversion.viaversion.api.minecraft.chunks.Chunk.getZ, com.viaversion.viaversion.api.minecraft.chunks.Chunk.getChunkMask, java.util.BitSet.toLongArray и другие...
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.LONG_ARRAY_PRIMITIVE, com.viaversion.viaversion.api.type.Type.NBT, com.viaversion.viaversion.api.type.Type.VAR_INT_ARRAY_PRIMITIVE, com.viaversion.viaversion.api.type.types.version.Types1_16.CHUNK_SECTION, com.viaversion.viaversion.api.type.Type.VAR_INT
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
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_17to1_16_4.types.Chunk1_17Type.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(io.netty.buffer.ByteBuf arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_17to1_16_4.types.Chunk1_17Type.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
