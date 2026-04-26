package com.viaversion.viaversion.api.type.types.version;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/type/types/version/PaletteType1_18.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class PaletteType1_18 extends com.viaversion.viaversion.api.type.Type {

    // ========== ПОЛЯ ==========
    private final int globalPaletteBits;
    private final com.viaversion.viaversion.api.minecraft.chunks.PaletteType type;

    // ========== МЕТОДЫ ==========

    public PaletteType1_18(com.viaversion.viaversion.api.minecraft.chunks.PaletteType arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viaversion.api.type.Type.<init>
        // Доступ к полям: com.viaversion.viaversion.api.type.types.version.PaletteType1_18.globalPaletteBits, com.viaversion.viaversion.api.type.types.version.PaletteType1_18.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.minecraft.chunks.DataPalette read(io.netty.buffer.ByteBuf arg0) throws java.lang.Exception {
        // Байткод инструкций: 143
        // Вызовы методов: io.netty.buffer.ByteBuf.readByte, com.viaversion.viaversion.api.minecraft.chunks.PaletteType.size, com.viaversion.viaversion.api.minecraft.chunks.DataPaletteImpl.<init>, com.viaversion.viaversion.api.type.types.VarIntType.readPrimitive, com.viaversion.viaversion.api.minecraft.chunks.DataPaletteImpl.addId и другие...
        // Доступ к полям: com.viaversion.viaversion.api.type.types.version.PaletteType1_18.type, com.viaversion.viaversion.api.type.Type.VAR_INT, com.viaversion.viaversion.api.type.Type.LONG_ARRAY_PRIMITIVE, com.viaversion.viaversion.api.type.types.version.PaletteType1_18.globalPaletteBits, com.viaversion.viaversion.api.minecraft.chunks.PaletteType.BLOCKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(io.netty.buffer.ByteBuf arg0, com.viaversion.viaversion.api.minecraft.chunks.DataPalette arg1) throws java.lang.Exception {
        // Байткод инструкций: 99
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.chunks.DataPalette.size, io.netty.buffer.ByteBuf.writeByte, com.viaversion.viaversion.api.minecraft.chunks.DataPalette.idByIndex, com.viaversion.viaversion.api.type.types.VarIntType.writePrimitive, com.viaversion.viaversion.util.MathUtil.ceilLog2 и другие...
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.VAR_INT, com.viaversion.viaversion.api.type.types.version.PaletteType1_18.type, com.viaversion.viaversion.api.minecraft.chunks.PaletteType.BLOCKS, com.viaversion.viaversion.api.type.types.version.PaletteType1_18.globalPaletteBits, com.viaversion.viaversion.api.type.Type.LONG_ARRAY_PRIMITIVE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object read(io.netty.buffer.ByteBuf arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.api.type.types.version.PaletteType1_18.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(io.netty.buffer.ByteBuf arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.api.type.types.version.PaletteType1_18.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
