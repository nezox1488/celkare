package de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types;

// Декомпилировано с демаппингом из: de/gerrygames/viarewind/protocol/protocol1_7_6_10to1_8/types/ItemType.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ItemType extends com.viaversion.viaversion.api.type.Type {

    // ========== ПОЛЯ ==========
    private final boolean compressed;

    // ========== МЕТОДЫ ==========

    public ItemType(boolean arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.api.type.Type.<init>
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.ItemType.compressed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.minecraft.item.Item read(io.netty.buffer.ByteBuf arg0) throws java.lang.Exception {
        // Байткод инструкций: 41
        // Вызовы методов: io.netty.buffer.ByteBuf.readerIndex, io.netty.buffer.ByteBuf.readShort, com.viaversion.viaversion.api.minecraft.item.DataItem.<init>, com.viaversion.viaversion.api.minecraft.item.Item.setIdentifier, io.netty.buffer.ByteBuf.readByte
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.ItemType.compressed, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Types1_7_6_10.COMPRESSED_NBT, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Types1_7_6_10.NBT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(io.netty.buffer.ByteBuf arg0, com.viaversion.viaversion.api.minecraft.item.Item arg1) throws java.lang.Exception {
        // Байткод инструкций: 37
        // Вызовы методов: io.netty.buffer.ByteBuf.writeShort, com.viaversion.viaversion.api.minecraft.item.Item.identifier, com.viaversion.viaversion.api.minecraft.item.Item.amount, io.netty.buffer.ByteBuf.writeByte, com.viaversion.viaversion.api.minecraft.item.Item.data
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.ItemType.compressed, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Types1_7_6_10.COMPRESSED_NBT, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Types1_7_6_10.NBT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object read(io.netty.buffer.ByteBuf arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.ItemType.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(io.netty.buffer.ByteBuf arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.ItemType.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
