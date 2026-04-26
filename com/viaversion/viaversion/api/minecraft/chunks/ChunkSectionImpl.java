package com.viaversion.viaversion.api.minecraft.chunks;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/minecraft/chunks/ChunkSectionImpl.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ChunkSectionImpl implements com.viaversion.viaversion.api.minecraft.chunks.ChunkSection {

    // ========== ПОЛЯ ==========
    private final java.util.EnumMap palettes;
    private com.viaversion.viaversion.api.minecraft.chunks.ChunkSectionLight light;
    private int nonAirBlocksCount;

    // ========== МЕТОДЫ ==========

    public ChunkSectionImpl() {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>, java.util.EnumMap.<init>
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.chunks.ChunkSectionImpl.palettes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ChunkSectionImpl(boolean arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>, java.util.EnumMap.<init>, com.viaversion.viaversion.api.minecraft.chunks.DataPaletteImpl.<init>, com.viaversion.viaversion.api.minecraft.chunks.ChunkSectionImpl.addPalette, com.viaversion.viaversion.api.minecraft.chunks.ChunkSectionLightImpl.<init>
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.chunks.ChunkSectionImpl.palettes, com.viaversion.viaversion.api.minecraft.chunks.PaletteType.BLOCKS, com.viaversion.viaversion.api.minecraft.chunks.ChunkSectionImpl.light
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ChunkSectionImpl(boolean arg0, int arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Object.<init>, java.util.EnumMap.<init>, com.viaversion.viaversion.api.minecraft.chunks.DataPaletteImpl.<init>, com.viaversion.viaversion.api.minecraft.chunks.ChunkSectionImpl.addPalette, com.viaversion.viaversion.api.minecraft.chunks.ChunkSectionLightImpl.<init>
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.chunks.ChunkSectionImpl.palettes, com.viaversion.viaversion.api.minecraft.chunks.PaletteType.BLOCKS, com.viaversion.viaversion.api.minecraft.chunks.ChunkSectionImpl.light
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getNonAirBlocksCount() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.chunks.ChunkSectionImpl.nonAirBlocksCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setNonAirBlocksCount(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.chunks.ChunkSectionImpl.nonAirBlocksCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.minecraft.chunks.ChunkSectionLight getLight() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.chunks.ChunkSectionImpl.light
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setLight(com.viaversion.viaversion.api.minecraft.chunks.ChunkSectionLight arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.chunks.ChunkSectionImpl.light
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.minecraft.chunks.DataPalette palette(com.viaversion.viaversion.api.minecraft.chunks.PaletteType arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.EnumMap.get
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.chunks.ChunkSectionImpl.palettes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void addPalette(com.viaversion.viaversion.api.minecraft.chunks.PaletteType arg0, com.viaversion.viaversion.api.minecraft.chunks.DataPalette arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.EnumMap.put
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.chunks.ChunkSectionImpl.palettes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removePalette(com.viaversion.viaversion.api.minecraft.chunks.PaletteType arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.EnumMap.remove
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.chunks.ChunkSectionImpl.palettes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
