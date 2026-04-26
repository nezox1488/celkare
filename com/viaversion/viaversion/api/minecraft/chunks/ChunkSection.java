package com.viaversion.viaversion.api.minecraft.chunks;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/minecraft/chunks/ChunkSection.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface ChunkSection {

    // ========== ПОЛЯ ==========
    public static final int SIZE = 4096;
    public static final int BIOME_SIZE = 64;

    // ========== МЕТОДЫ ==========

    public static int index(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 10
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int xFromIndex(int arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int yFromIndex(int arg0) {
        // Байткод инструкций: 6
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int zFromIndex(int arg0) {
        // Байткод инструкций: 6
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getFlatBlock(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.chunks.ChunkSection.palette, com.viaversion.viaversion.api.minecraft.chunks.DataPalette.idAt
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.chunks.PaletteType.BLOCKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getFlatBlock(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.chunks.ChunkSection.index, com.viaversion.viaversion.api.minecraft.chunks.ChunkSection.getFlatBlock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setFlatBlock(int arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.chunks.ChunkSection.palette, com.viaversion.viaversion.api.minecraft.chunks.DataPalette.setIdAt
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.chunks.PaletteType.BLOCKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setFlatBlock(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.chunks.ChunkSection.index, com.viaversion.viaversion.api.minecraft.chunks.ChunkSection.setFlatBlock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getBlockWithoutData(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.chunks.ChunkSection.getFlatBlock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getBlockData(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.chunks.ChunkSection.getFlatBlock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setBlockWithData(int arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.chunks.ChunkSection.index, com.viaversion.viaversion.api.minecraft.chunks.ChunkSection.setFlatBlock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setBlockWithData(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.chunks.ChunkSection.setFlatBlock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setPaletteIndex(int arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.chunks.ChunkSection.palette, com.viaversion.viaversion.api.minecraft.chunks.DataPalette.setPaletteIndexAt
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.chunks.PaletteType.BLOCKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getPaletteIndex(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.chunks.ChunkSection.palette, com.viaversion.viaversion.api.minecraft.chunks.DataPalette.paletteIndexAt
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.chunks.PaletteType.BLOCKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getPaletteSize() {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.chunks.ChunkSection.palette, com.viaversion.viaversion.api.minecraft.chunks.DataPalette.size
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.chunks.PaletteType.BLOCKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getPaletteEntry(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.chunks.ChunkSection.palette, com.viaversion.viaversion.api.minecraft.chunks.DataPalette.idByIndex
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.chunks.PaletteType.BLOCKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setPaletteEntry(int arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.chunks.ChunkSection.palette, com.viaversion.viaversion.api.minecraft.chunks.DataPalette.setIdByIndex
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.chunks.PaletteType.BLOCKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void replacePaletteEntry(int arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.chunks.ChunkSection.palette, com.viaversion.viaversion.api.minecraft.chunks.DataPalette.replaceId
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.chunks.PaletteType.BLOCKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addPaletteEntry(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.chunks.ChunkSection.palette, com.viaversion.viaversion.api.minecraft.chunks.DataPalette.addId
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.chunks.PaletteType.BLOCKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clearPalette() {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.chunks.ChunkSection.palette, com.viaversion.viaversion.api.minecraft.chunks.DataPalette.clear
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.chunks.PaletteType.BLOCKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract int getNonAirBlocksCount();

    public abstract void setNonAirBlocksCount(int arg0);

    public boolean hasLight() {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.chunks.ChunkSection.getLight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract com.viaversion.viaversion.api.minecraft.chunks.ChunkSectionLight getLight();

    public abstract void setLight(com.viaversion.viaversion.api.minecraft.chunks.ChunkSectionLight arg0);

    public abstract com.viaversion.viaversion.api.minecraft.chunks.DataPalette palette(com.viaversion.viaversion.api.minecraft.chunks.PaletteType arg0);

    public abstract void addPalette(com.viaversion.viaversion.api.minecraft.chunks.PaletteType arg0, com.viaversion.viaversion.api.minecraft.chunks.DataPalette arg1);

    public abstract void removePalette(com.viaversion.viaversion.api.minecraft.chunks.PaletteType arg0);

}
