package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/ShadeFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class ShadeFilter extends com.jhlabs.image.WholeImageFilter {

    // ========== ПОЛЯ ==========
    public static final int COLORS_FROM_IMAGE = 0;
    public static final int COLORS_CONSTANT = 1;
    public static final int BUMPS_FROM_IMAGE = 0;
    public static final int BUMPS_FROM_IMAGE_ALPHA = 1;
    public static final int BUMPS_FROM_MAP = 2;
    public static final int BUMPS_FROM_BEVEL = 3;
    private float bumpHeight;
    private float bumpSoftness;
    private float viewDistance;
    private int colorSource;
    private int bumpSource;
    private com.jhlabs.math.Function2D bumpFunction;
    private java.awt.image.BufferedImage environmentMap;
    private int[] envPixels;
    private int envWidth;
    private int envHeight;
    private com.jhlabs.vecmath.Vector3f field9;
    private com.jhlabs.vecmath.Vector3f v;
    private com.jhlabs.vecmath.Vector3f n;
    private com.jhlabs.vecmath.Color4f shadedColor;
    private com.jhlabs.vecmath.Color4f diffuse_color;
    private com.jhlabs.vecmath.Color4f specular_color;
    private com.jhlabs.vecmath.Vector3f tmpv;
    private com.jhlabs.vecmath.Vector3f tmpv2;
    protected static final float r255 = 0.003921569;

    // ========== МЕТОДЫ ==========

    public ShadeFilter() {
        // Байткод инструкций: 64
        // Числовые константы: 10000.0, 5.0
        // Вызовы методов: com.jhlabs.image.WholeImageFilter.<init>, com.jhlabs.vecmath.Vector3f.<init>, com.jhlabs.vecmath.Color4f.<init> и другие...
        // Доступ к полям: com.jhlabs.image.ShadeFilter.viewDistance, com.jhlabs.image.ShadeFilter.colorSource, com.jhlabs.image.ShadeFilter.bumpSource, com.jhlabs.image.ShadeFilter.envWidth, com.jhlabs.image.ShadeFilter.envHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setBumpFunction(com.jhlabs.math.Function2D arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.ShadeFilter.bumpFunction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.jhlabs.math.Function2D getBumpFunction() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.ShadeFilter.bumpFunction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setBumpHeight(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.ShadeFilter.bumpHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getBumpHeight() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.ShadeFilter.bumpHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setBumpSoftness(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.ShadeFilter.bumpSoftness
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getBumpSoftness() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.ShadeFilter.bumpSoftness
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setEnvironmentMap(java.awt.image.BufferedImage arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: java.awt.image.BufferedImage.getWidth, java.awt.image.BufferedImage.getHeight, com.jhlabs.image.ShadeFilter.getRGB
        // Доступ к полям: com.jhlabs.image.ShadeFilter.environmentMap, com.jhlabs.image.ShadeFilter.envWidth, com.jhlabs.image.ShadeFilter.envHeight, com.jhlabs.image.ShadeFilter.envPixels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.awt.image.BufferedImage getEnvironmentMap() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.ShadeFilter.environmentMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setBumpSource(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.ShadeFilter.bumpSource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getBumpSource() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.ShadeFilter.bumpSource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected void setFromRGB(com.jhlabs.vecmath.Color4f arg0, int arg1) {
        // Байткод инструкций: 33
        // Числовые константы: 0.003921569, 0.003921569, 0.003921569, 0.003921569
        // Вызовы методов: com.jhlabs.vecmath.Color4f.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int[] filterPixels(int arg0, int arg1, int[] arg2, java.awt.Rectangle arg3) {
        // Байткод инструкций: 650
        // Числовые константы: 6.0, -2.0, -2.0, -2.0, -2.0 и еще 16
        // Вызовы методов: java.lang.Math.abs, com.jhlabs.vecmath.Vector3f.<init>, com.jhlabs.vecmath.Color4f.<init>, com.jhlabs.math.ImageFunction2D.getWidth, com.jhlabs.math.ImageFunction2D.getHeight и другие...
        // Доступ к полям: com.jhlabs.image.ShadeFilter.bumpHeight, com.jhlabs.image.ShadeFilter.viewDistance, com.jhlabs.image.ShadeFilter.bumpFunction, com.jhlabs.image.ShadeFilter.bumpSource, com.jhlabs.image.ShadeFilter.bumpSoftness
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int getEnvironmentMapP(com.jhlabs.vecmath.Vector3f arg0, int[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 122
        // Числовые константы: 0.5, 0.5
        // Вызовы методов: com.jhlabs.image.ImageMath.clamp, com.jhlabs.image.ImageMath.bilinearInterpolate и другие...
        // Доступ к полям: com.jhlabs.image.ShadeFilter.environmentMap, com.jhlabs.vecmath.Vector3f.x, com.jhlabs.vecmath.Vector3f.y, com.jhlabs.image.ShadeFilter.envWidth, com.jhlabs.image.ShadeFilter.envHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Stylize/Shade..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
