package com.viaversion.viaversion.api.type.types.minecraft;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/type/types/minecraft/FlatVarIntItemType.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class FlatVarIntItemType extends com.viaversion.viaversion.api.type.types.minecraft.BaseItemType {

    // ========== МЕТОДЫ ==========

    public FlatVarIntItemType() {
        // Байткод инструкций: 4
        // Строковые константы: "FlatVarIntItem"
        // Вызовы методов: com.viaversion.viaversion.api.type.types.minecraft.BaseItemType.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.minecraft.item.Item read(io.netty.buffer.ByteBuf arg0) throws java.lang.Exception {
        // Байткод инструкций: 29
        // Вызовы методов: io.netty.buffer.ByteBuf.readBoolean, com.viaversion.viaversion.api.minecraft.item.DataItem.<init>, com.viaversion.viaversion.api.type.types.VarIntType.readPrimitive, com.viaversion.viaversion.api.minecraft.item.Item.setIdentifier, io.netty.buffer.ByteBuf.readByte
        // Доступ к полям: com.viaversion.viaversion.api.type.types.minecraft.FlatVarIntItemType.VAR_INT, com.viaversion.viaversion.api.type.types.minecraft.FlatVarIntItemType.NBT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(io.netty.buffer.ByteBuf arg0, com.viaversion.viaversion.api.minecraft.item.Item arg1) throws java.lang.Exception {
        // Байткод инструкций: 29
        // Вызовы методов: io.netty.buffer.ByteBuf.writeBoolean, com.viaversion.viaversion.api.minecraft.item.Item.identifier, com.viaversion.viaversion.api.type.types.VarIntType.writePrimitive, com.viaversion.viaversion.api.minecraft.item.Item.amount, io.netty.buffer.ByteBuf.writeByte
        // Доступ к полям: com.viaversion.viaversion.api.type.types.minecraft.FlatVarIntItemType.VAR_INT, com.viaversion.viaversion.api.type.types.minecraft.FlatVarIntItemType.NBT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object read(io.netty.buffer.ByteBuf arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.api.type.types.minecraft.FlatVarIntItemType.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(io.netty.buffer.ByteBuf arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.api.type.types.minecraft.FlatVarIntItemType.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
