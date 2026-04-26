package com.viaversion.viaversion.api.minecraft.item;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/minecraft/item/DataItem.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class DataItem implements com.viaversion.viaversion.api.minecraft.item.Item {

    // ========== ПОЛЯ ==========
    private int identifier;
    private byte amount;
    private short data;
    private com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag tag;

    // ========== МЕТОДЫ ==========

    public DataItem() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DataItem(int arg0, byte arg1, short arg2, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg3) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.item.DataItem.identifier, com.viaversion.viaversion.api.minecraft.item.DataItem.amount, com.viaversion.viaversion.api.minecraft.item.DataItem.data, com.viaversion.viaversion.api.minecraft.item.DataItem.tag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DataItem(com.viaversion.viaversion.api.minecraft.item.Item arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.item.Item.identifier, com.viaversion.viaversion.api.minecraft.item.Item.amount, com.viaversion.viaversion.api.minecraft.item.Item.data, com.viaversion.viaversion.api.minecraft.item.Item.tag, com.viaversion.viaversion.api.minecraft.item.DataItem.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int identifier() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.item.DataItem.identifier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setIdentifier(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.item.DataItem.identifier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int amount() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.item.DataItem.amount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setAmount(int arg0) {
        // Байткод инструкций: 25
        // Строковые константы: "Invalid item amount: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.item.DataItem.amount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public short data() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.item.DataItem.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setData(short arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.item.DataItem.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag tag() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.item.DataItem.tag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setTag(com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.item.DataItem.tag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.minecraft.item.Item copy() {
        // Байткод инструкций: 12
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.item.DataItem.<init>
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.item.DataItem.identifier, com.viaversion.viaversion.api.minecraft.item.DataItem.amount, com.viaversion.viaversion.api.minecraft.item.DataItem.data, com.viaversion.viaversion.api.minecraft.item.DataItem.tag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 50
        // Вызовы методов: java.lang.Object.getClass, java.util.Objects.equals
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.item.DataItem.identifier, com.viaversion.viaversion.api.minecraft.item.DataItem.amount, com.viaversion.viaversion.api.minecraft.item.DataItem.data, com.viaversion.viaversion.api.minecraft.item.DataItem.tag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 34
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.hashCode
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.item.DataItem.identifier, com.viaversion.viaversion.api.minecraft.item.DataItem.amount, com.viaversion.viaversion.api.minecraft.item.DataItem.data, com.viaversion.viaversion.api.minecraft.item.DataItem.tag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 27
        // Строковые константы: "Item{identifier=", ", amount=", ", data=" и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.item.DataItem.identifier, com.viaversion.viaversion.api.minecraft.item.DataItem.amount, com.viaversion.viaversion.api.minecraft.item.DataItem.data, com.viaversion.viaversion.api.minecraft.item.DataItem.tag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
