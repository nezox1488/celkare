package com.viaversion.viaversion.api.type.types.minecraft;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/type/types/minecraft/OldMetaType.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class OldMetaType extends com.viaversion.viaversion.api.type.types.minecraft.MetaTypeTemplate {

    // ========== ПОЛЯ ==========
    private static final int END = 127;

    // ========== МЕТОДЫ ==========

    public OldMetaType() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.api.type.types.minecraft.MetaTypeTemplate.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.minecraft.metadata.Metadata read(io.netty.buffer.ByteBuf arg0) throws java.lang.Exception {
        // Байткод инструкций: 29
        // Вызовы методов: io.netty.buffer.ByteBuf.readByte, com.viaversion.viaversion.api.type.types.minecraft.OldMetaType.getType, com.viaversion.viaversion.api.minecraft.metadata.MetaType.type, com.viaversion.viaversion.api.type.Type.read, com.viaversion.viaversion.api.minecraft.metadata.Metadata.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract com.viaversion.viaversion.api.minecraft.metadata.MetaType getType(int arg0);

    public void write(io.netty.buffer.ByteBuf arg0, com.viaversion.viaversion.api.minecraft.metadata.Metadata arg1) throws java.lang.Exception {
        // Байткод инструкций: 34
        // Вызовы методов: io.netty.buffer.ByteBuf.writeByte, com.viaversion.viaversion.api.minecraft.metadata.Metadata.metaType, com.viaversion.viaversion.api.minecraft.metadata.MetaType.typeId, com.viaversion.viaversion.api.minecraft.metadata.Metadata.id, com.viaversion.viaversion.api.minecraft.metadata.MetaType.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object read(io.netty.buffer.ByteBuf arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.api.type.types.minecraft.OldMetaType.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(io.netty.buffer.ByteBuf arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.api.type.types.minecraft.OldMetaType.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
