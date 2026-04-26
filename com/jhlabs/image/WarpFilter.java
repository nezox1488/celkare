package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/WarpFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class WarpFilter extends com.jhlabs.image.WholeImageFilter {

    // ========== ПОЛЯ ==========
    private com.jhlabs.image.WarpGrid sourceGrid;
    private com.jhlabs.image.WarpGrid destGrid;
    private int frames;
    private java.awt.image.BufferedImage morphImage;
    private float time;

    // ========== МЕТОДЫ ==========

    public WarpFilter() {
        // Байткод инструкций: 6
        // Вызовы методов: com.jhlabs.image.WholeImageFilter.<init>
        // Доступ к полям: com.jhlabs.image.WarpFilter.frames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public WarpFilter(com.jhlabs.image.WarpGrid arg0, com.jhlabs.image.WarpGrid arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.jhlabs.image.WholeImageFilter.<init>
        // Доступ к полям: com.jhlabs.image.WarpFilter.frames, com.jhlabs.image.WarpFilter.sourceGrid, com.jhlabs.image.WarpFilter.destGrid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setSourceGrid(com.jhlabs.image.WarpGrid arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.WarpFilter.sourceGrid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.jhlabs.image.WarpGrid getSourceGrid() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.WarpFilter.sourceGrid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setDestGrid(com.jhlabs.image.WarpGrid arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.WarpFilter.destGrid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.jhlabs.image.WarpGrid getDestGrid() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.WarpFilter.destGrid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setFrames(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.WarpFilter.frames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getFrames() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.WarpFilter.frames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setMorphImage(java.awt.image.BufferedImage arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.WarpFilter.morphImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.awt.image.BufferedImage getMorphImage() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.WarpFilter.morphImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setTime(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.WarpFilter.time
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getTime() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.WarpFilter.time
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    protected void transformSpace(java.awt.Rectangle arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: java.awt.Rectangle.width, com.jhlabs.image.WarpFilter.frames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int[] filterPixels(int arg0, int arg1, int[] arg2, java.awt.Rectangle arg3) {
        // Байткод инструкций: 101
        // Вызовы методов: com.jhlabs.image.WarpFilter.getRGB, com.jhlabs.image.WarpFilter.morph, com.jhlabs.image.WarpGrid.warp, com.jhlabs.image.WarpGrid.<init>, com.jhlabs.image.WarpGrid.lerp и другие...
        // Доступ к полям: com.jhlabs.image.WarpFilter.morphImage, com.jhlabs.image.WarpFilter.sourceGrid, com.jhlabs.image.WarpFilter.destGrid, com.jhlabs.image.WarpFilter.time, com.jhlabs.image.WarpFilter.frames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void morph(int[] arg0, int[] arg1, int[] arg2, com.jhlabs.image.WarpGrid arg3, com.jhlabs.image.WarpGrid arg4, int arg5, int arg6, float arg7) {
        // Байткод инструкций: 44
        // Вызовы методов: com.jhlabs.image.WarpGrid.<init>, com.jhlabs.image.WarpGrid.lerp, com.jhlabs.image.WarpGrid.warp, com.jhlabs.image.WarpFilter.crossDissolve
        // Доступ к полям: com.jhlabs.image.WarpGrid.rows, com.jhlabs.image.WarpGrid.cols
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void crossDissolve(int[] arg0, int[] arg1, int arg2, int arg3, float arg4) {
        // Байткод инструкций: 33
        // Вызовы методов: com.jhlabs.image.ImageMath.mixColors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Distort/Mesh Warp..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
