package com.viaversion.viaversion.api.minecraft;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/minecraft/BlockChangeRecord.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface BlockChangeRecord {

    // ========== МЕТОДЫ ==========

    public abstract byte getSectionX();

    public abstract byte getSectionY();

    public abstract byte getSectionZ();

    public abstract short getY(int arg0);

    public short getY() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.BlockChangeRecord.getY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public abstract int getBlockId();

    public abstract void setBlockId(int arg0);

}
