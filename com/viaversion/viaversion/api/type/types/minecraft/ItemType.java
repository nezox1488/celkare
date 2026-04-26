package com.viaversion.viaversion.api.type.types.minecraft;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/type/types/minecraft/ItemType.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ItemType extends com.viaversion.viaversion.api.type.types.minecraft.BaseItemType {

    // ========== МЕТОДЫ ==========

    public ItemType() {
        // Байткод инструкций: 4
        // Строковые константы: "Item"
        // Вызовы методов: com.viaversion.viaversion.api.type.types.minecraft.BaseItemType.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.minecraft.item.Item read(io.netty.buffer.ByteBuf arg0) throws java.lang.Exception {
        // Байткод инструкций: 31
        // Вызовы методов: io.netty.buffer.ByteBuf.readShort, com.viaversion.viaversion.api.minecraft.item.DataItem.<init>, com.viaversion.viaversion.api.minecraft.item.Item.setIdentifier, io.netty.buffer.ByteBuf.readByte, com.viaversion.viaversion.api.minecraft.item.Item.setAmount
        // Доступ к полям: com.viaversion.viaversion.api.type.types.minecraft.ItemType.NBT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(io.netty.buffer.ByteBuf arg0, com.viaversion.viaversion.api.minecraft.item.Item arg1) throws java.lang.Exception {
        // Байткод инструкций: 30
        // Вызовы методов: io.netty.buffer.ByteBuf.writeShort, com.viaversion.viaversion.api.minecraft.item.Item.identifier, com.viaversion.viaversion.api.minecraft.item.Item.amount, io.netty.buffer.ByteBuf.writeByte, com.viaversion.viaversion.api.minecraft.item.Item.data
        // Доступ к полям: com.viaversion.viaversion.api.type.types.minecraft.ItemType.NBT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object read(io.netty.buffer.ByteBuf arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.api.type.types.minecraft.ItemType.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(io.netty.buffer.ByteBuf arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.api.type.types.minecraft.ItemType.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
