package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/TransferFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class TransferFilter extends com.jhlabs.image.PointFilter {

    // ========== ПОЛЯ ==========
    protected int[] rTable;
    protected int[] gTable;
    protected int[] bTable;
    protected boolean initialized;

    // ========== МЕТОДЫ ==========

    public TransferFilter() {
        // Байткод инструкций: 9
        // Вызовы методов: com.jhlabs.image.PointFilter.<init>
        // Доступ к полям: com.jhlabs.image.TransferFilter.initialized, com.jhlabs.image.TransferFilter.canFilterIndexColorModel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int filterRGB(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 47
        // Числовые константы: -16777216
        // Доступ к полям: com.jhlabs.image.TransferFilter.rTable, com.jhlabs.image.TransferFilter.gTable, com.jhlabs.image.TransferFilter.bTable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.awt.image.BufferedImage filter(java.awt.image.BufferedImage arg0, java.awt.image.BufferedImage arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.jhlabs.image.TransferFilter.initialize, com.jhlabs.image.PointFilter.filter
        // Доступ к полям: com.jhlabs.image.TransferFilter.initialized
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void initialize() {
        // Байткод инструкций: 14
        // Вызовы методов: com.jhlabs.image.TransferFilter.makeTable
        // Доступ к полям: com.jhlabs.image.TransferFilter.initialized, com.jhlabs.image.TransferFilter.bTable, com.jhlabs.image.TransferFilter.gTable, com.jhlabs.image.TransferFilter.rTable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int[] makeTable() {
        // Байткод инструкций: 27
        // Числовые константы: 255.0, 255.0
        // Вызовы методов: com.jhlabs.image.TransferFilter.transferFunction, com.jhlabs.image.PixelUtils.clamp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected float transferFunction(float arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public int[] getLUT() {
        // Байткод инструкций: 40
        // Вызовы методов: com.jhlabs.image.TransferFilter.initialize, com.jhlabs.image.TransferFilter.filterRGB
        // Доступ к полям: com.jhlabs.image.TransferFilter.initialized
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
