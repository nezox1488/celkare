package com.viaversion.viaversion.api.minecraft.item;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/minecraft/item/Item.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface Item {

    // ========== МЕТОДЫ ==========

    public abstract int identifier();

    public abstract void setIdentifier(int arg0);

    public abstract int amount();

    public abstract void setAmount(int arg0);

    public short data() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setData(short arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag tag();

    public abstract void setTag(com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg0);

    public abstract com.viaversion.viaversion.api.minecraft.item.Item copy();

}
