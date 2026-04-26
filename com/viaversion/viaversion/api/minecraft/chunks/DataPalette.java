package com.viaversion.viaversion.api.minecraft.chunks;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/minecraft/chunks/DataPalette.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface DataPalette {

    // ========== МЕТОДЫ ==========

    public abstract int index(int arg0, int arg1, int arg2);

    public abstract int idAt(int arg0);

    public int idAt(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.chunks.DataPalette.index, com.viaversion.viaversion.api.minecraft.chunks.DataPalette.idAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public abstract void setIdAt(int arg0, int arg1);

    public void setIdAt(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.chunks.DataPalette.index, com.viaversion.viaversion.api.minecraft.chunks.DataPalette.setIdAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract int idByIndex(int arg0);

    public abstract void setIdByIndex(int arg0, int arg1);

    public abstract int paletteIndexAt(int arg0);

    public abstract void setPaletteIndexAt(int arg0, int arg1);

    public abstract void addId(int arg0);

    public abstract void replaceId(int arg0, int arg1);

    public abstract int size();

    public abstract void clear();

}
