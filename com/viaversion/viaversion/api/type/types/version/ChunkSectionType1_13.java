package com.viaversion.viaversion.api.type.types.version;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/type/types/version/ChunkSectionType1_13.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ChunkSectionType1_13 extends com.viaversion.viaversion.api.type.Type {

    // ========== ПОЛЯ ==========
    private static final int GLOBAL_PALETTE = 14;

    // ========== МЕТОДЫ ==========

    public ChunkSectionType1_13() {
        // Байткод инструкций: 5
        // Строковые константы: "Chunk Section Type"
        // Вызовы методов: com.viaversion.viaversion.api.type.Type.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.minecraft.chunks.ChunkSection read(io.netty.buffer.ByteBuf arg0) throws java.lang.Exception {
        // Байткод инструкций: 97
        // Числовые константы: 64.0
        // Вызовы методов: io.netty.buffer.ByteBuf.readUnsignedByte, com.viaversion.viaversion.api.type.types.VarIntType.readPrimitive, com.viaversion.viaversion.api.minecraft.chunks.ChunkSectionImpl.<init>, com.viaversion.viaversion.api.minecraft.chunks.ChunkSection.addPaletteEntry, com.viaversion.viaversion.api.type.Type.read и другие...
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.VAR_INT, com.viaversion.viaversion.api.type.Type.LONG_ARRAY_PRIMITIVE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(io.netty.buffer.ByteBuf arg0, com.viaversion.viaversion.api.minecraft.chunks.ChunkSection arg1) throws java.lang.Exception {
        // Байткод инструкций: 71
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.chunks.ChunkSection.getPaletteSize, io.netty.buffer.ByteBuf.writeByte, com.viaversion.viaversion.api.type.types.VarIntType.writePrimitive, com.viaversion.viaversion.api.minecraft.chunks.ChunkSection.getPaletteEntry, java.lang.Object.getClass и другие...
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.VAR_INT, com.viaversion.viaversion.api.type.Type.LONG_ARRAY_PRIMITIVE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object read(io.netty.buffer.ByteBuf arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.api.type.types.version.ChunkSectionType1_13.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(io.netty.buffer.ByteBuf arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.api.type.types.version.ChunkSectionType1_13.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
