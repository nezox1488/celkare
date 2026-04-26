package com.sun.prism.image;

// Декомпилировано с демаппингом из: com/sun/prism/image/CompoundImage.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class CompoundImage {

    // ========== ПОЛЯ ==========
    public static final int BORDER_SIZE_DEFAULT = 1;
    protected final int[] uSubdivision;
    protected final int[] field183;
    protected final int[] field184;
    protected final int[] vSubdivision;
    protected final int[] field35;
    protected final int[] field36;
    protected final int uSections;
    protected final int vSections;
    protected final int uBorderSize;
    protected final int vBorderSize;
    protected com.sun.prism.Image[] tiles;

    // ========== МЕТОДЫ ==========

    public CompoundImage(com.sun.prism.Image arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.prism.image.CompoundImage.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CompoundImage(com.sun.prism.Image arg0, int arg1, int arg2) {
        // Байткод инструкций: 224
        // Вызовы методов: java.lang.Object.<init>, com.sun.prism.Image.getWidth, com.sun.prism.Image.getHeight, com.sun.prism.image.CompoundImage.subdivideUVs, com.sun.prism.image.CompoundImage.uBorder и другие...
        // Доступ к полям: com.sun.prism.image.CompoundImage.uBorderSize, com.sun.prism.image.CompoundImage.vBorderSize, com.sun.prism.image.CompoundImage.uSubdivision, com.sun.prism.image.CompoundImage.vSubdivision, com.sun.prism.image.CompoundImage.uSections
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int lBorder(int arg0) {
        // Байткод инструкций: 9
        // Доступ к полям: com.sun.prism.image.CompoundImage.uBorderSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int rBorder(int arg0) {
        // Байткод инструкций: 13
        // Доступ к полям: com.sun.prism.image.CompoundImage.uSections, com.sun.prism.image.CompoundImage.uBorderSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int uBorder(int arg0) {
        // Байткод инструкций: 9
        // Доступ к полям: com.sun.prism.image.CompoundImage.vBorderSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int dBorder(int arg0) {
        // Байткод инструкций: 13
        // Доступ к полям: com.sun.prism.image.CompoundImage.vSections, com.sun.prism.image.CompoundImage.vBorderSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int[] subdivideUVs(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 50
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract com.sun.prism.Texture getTile(int arg0, int arg1, com.sun.prism.ResourceFactory arg2);

    public void drawLazy(com.sun.prism.Graphics arg0, com.sun.prism.image.Coords arg1, float arg2, float arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.prism.image.CompoundCoords.<init>, com.sun.prism.image.CompoundCoords.draw
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
