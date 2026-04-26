package de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types;

// Декомпилировано с демаппингом из: de/gerrygames/viarewind/protocol/protocol1_7_6_10to1_8/types/ItemArrayType.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ItemArrayType extends com.viaversion.viaversion.api.type.Type {

    // ========== ПОЛЯ ==========
    private final boolean compressed;

    // ========== МЕТОДЫ ==========

    public ItemArrayType(boolean arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.api.type.Type.<init>
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.ItemArrayType.compressed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.minecraft.item.Item[] read(io.netty.buffer.ByteBuf arg0) throws java.lang.Exception {
        // Байткод инструкций: 33
        // Вызовы методов: com.viaversion.viaversion.api.type.types.ShortType.read, java.lang.Short.shortValue, com.viaversion.viaversion.api.type.Type.read
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.SHORT, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.ItemArrayType.compressed, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Types1_7_6_10.COMPRESSED_NBT_ITEM, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Types1_7_6_10.ITEM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(io.netty.buffer.ByteBuf arg0, com.viaversion.viaversion.api.minecraft.item.Item[] arg1) throws java.lang.Exception {
        // Байткод инструкций: 37
        // Вызовы методов: java.lang.Short.valueOf, com.viaversion.viaversion.api.type.types.ShortType.write, com.viaversion.viaversion.api.type.Type.write
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.SHORT, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.ItemArrayType.compressed, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Types1_7_6_10.COMPRESSED_NBT_ITEM, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.Types1_7_6_10.ITEM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object read(io.netty.buffer.ByteBuf arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.ItemArrayType.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(io.netty.buffer.ByteBuf arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.types.ItemArrayType.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
