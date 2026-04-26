package com.viaversion.viaversion.api.type.types.minecraft;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/type/types/minecraft/NBTType.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class NBTType extends com.viaversion.viaversion.api.type.Type {

    // ========== ПОЛЯ ==========
    private static final int MAX_NBT_BYTES = 2097152;
    private static final int MAX_NESTING_LEVEL = 512;

    // ========== МЕТОДЫ ==========

    public NBTType() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.api.type.Type.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag read(io.netty.buffer.ByteBuf arg0) throws java.lang.Exception {
        // Байткод инструкций: 24
        // Числовые константы: 2097152
        // Вызовы методов: io.netty.buffer.ByteBuf.readerIndex, io.netty.buffer.ByteBuf.readByte, io.netty.buffer.ByteBufInputStream.<init>, com.viaversion.viaversion.libs.opennbt.tag.limiter.TagLimiter.create, com.viaversion.viaversion.libs.opennbt.NBTIO.readTag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(io.netty.buffer.ByteBuf arg0, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg1) throws java.lang.Exception {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.buffer.ByteBuf.writeByte, io.netty.buffer.ByteBufOutputStream.<init>, com.viaversion.viaversion.libs.opennbt.NBTIO.writeTag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object read(io.netty.buffer.ByteBuf arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.api.type.types.minecraft.NBTType.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(io.netty.buffer.ByteBuf arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.api.type.types.minecraft.NBTType.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
