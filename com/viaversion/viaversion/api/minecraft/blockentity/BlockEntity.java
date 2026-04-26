package com.viaversion.viaversion.api.minecraft.blockentity;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/minecraft/blockentity/BlockEntity.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface BlockEntity {

    // ========== МЕТОДЫ ==========

    public byte sectionX() {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.blockentity.BlockEntity.packedXZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte sectionZ() {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.blockentity.BlockEntity.packedXZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public abstract byte packedXZ();

    public abstract short y();

    public abstract int typeId();

    public abstract com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag tag();

    public abstract com.viaversion.viaversion.api.minecraft.blockentity.BlockEntity withTypeId(int arg0);

}
