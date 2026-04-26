package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/PlasmaFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class PlasmaFilter extends com.jhlabs.image.WholeImageFilter {

    // ========== ПОЛЯ ==========
    public float turbulence;
    private float scaling;
    private com.jhlabs.image.Colormap colormap;
    private java.util.Random randomGenerator;
    private long seed;
    private boolean useColormap;
    private boolean useImageColors;

    // ========== МЕТОДЫ ==========

    public PlasmaFilter() {
        // Байткод инструкций: 28
        // Числовые константы: 567
        // Вызовы методов: com.jhlabs.image.WholeImageFilter.<init>, com.jhlabs.image.LinearColormap.<init>, java.util.Random.<init>
        // Доступ к полям: com.jhlabs.image.PlasmaFilter.turbulence, com.jhlabs.image.PlasmaFilter.scaling, com.jhlabs.image.PlasmaFilter.colormap, com.jhlabs.image.PlasmaFilter.seed, com.jhlabs.image.PlasmaFilter.useColormap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setTurbulence(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.PlasmaFilter.turbulence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getTurbulence() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.PlasmaFilter.turbulence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setScaling(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.PlasmaFilter.scaling
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getScaling() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.PlasmaFilter.scaling
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setColormap(com.jhlabs.image.Colormap arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.PlasmaFilter.colormap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.jhlabs.image.Colormap getColormap() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.PlasmaFilter.colormap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setUseColormap(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.PlasmaFilter.useColormap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getUseColormap() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.PlasmaFilter.useColormap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setUseImageColors(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.PlasmaFilter.useImageColors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getUseImageColors() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.PlasmaFilter.useImageColors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setSeed(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.jhlabs.image.PlasmaFilter.seed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getSeed() {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.PlasmaFilter.seed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void randomize() {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Date.<init>, java.util.Date.getTime
        // Доступ к полям: com.jhlabs.image.PlasmaFilter.seed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int randomRGB(int[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 47
        // Числовые константы: 255.0, 255.0, 255.0, -16777216
        // Вызовы методов: java.util.Random.nextFloat
        // Доступ к полям: com.jhlabs.image.PlasmaFilter.useImageColors, com.jhlabs.image.PlasmaFilter.originalSpace, java.awt.Rectangle.width, com.jhlabs.image.PlasmaFilter.randomGenerator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int displace(int arg0, float arg1) {
        // Байткод инструкций: 70
        // Числовые константы: 0.5, 0.5, 0.5, -16777216
        // Вызовы методов: java.util.Random.nextFloat, com.jhlabs.image.PixelUtils.clamp и другие...
        // Доступ к полям: com.jhlabs.image.PlasmaFilter.randomGenerator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int average(int arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.jhlabs.image.PixelUtils.combinePixels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int getPixel(int arg0, int arg1, int[] arg2, int arg3) {
        // Байткод инструкций: 8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void putPixel(int arg0, int arg1, int arg2, int[] arg3, int arg4) {
        // Байткод инструкций: 9
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean doPixel(int arg0, int arg1, int arg2, int arg3, int[] arg4, int arg5, int arg6, int arg7) {
        // Байткод инструкций: 288
        // Числовые константы: 256.0
        // Вызовы методов: com.jhlabs.image.PlasmaFilter.getPixel, com.jhlabs.image.PlasmaFilter.average, com.jhlabs.image.PlasmaFilter.displace, com.jhlabs.image.PlasmaFilter.putPixel, com.jhlabs.image.PlasmaFilter.doPixel и другие...
        // Доступ к полям: com.jhlabs.image.PlasmaFilter.turbulence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected int[] filterPixels(int arg0, int arg1, int[] arg2, java.awt.Rectangle arg3) {
        // Байткод инструкций: 206
        // Числовые константы: 255.0
        // Вызовы методов: java.util.Random.setSeed, com.jhlabs.image.PlasmaFilter.randomRGB, com.jhlabs.image.PlasmaFilter.putPixel, com.jhlabs.image.PlasmaFilter.doPixel, com.jhlabs.image.Colormap.getColor и другие...
        // Доступ к полям: com.jhlabs.image.PlasmaFilter.randomGenerator, com.jhlabs.image.PlasmaFilter.seed, com.jhlabs.image.PlasmaFilter.useColormap, com.jhlabs.image.PlasmaFilter.colormap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Texture/Plasma..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
