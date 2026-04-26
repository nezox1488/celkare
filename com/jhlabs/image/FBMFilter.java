package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/FBMFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class FBMFilter extends com.jhlabs.image.PointFilter implements java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    public static final int NOISE = 0;
    public static final int RIDGED = 1;
    public static final int VLNOISE = 2;
    public static final int SCNOISE = 3;
    public static final int CELLULAR = 4;
    private float scale;
    private float stretch;
    private float angle;
    private float amount;
    private float field80;
    private float octaves;
    private float lacunarity;
    private float gain;
    private float bias;
    private int operation;
    private float m00;
    private float m01;
    private float m10;
    private float m11;
    private float min;
    private float max;
    private com.jhlabs.image.Colormap colormap;
    private boolean ridged;
    private com.jhlabs.math.FBM fBm;
    protected java.util.Random random;
    private int basisType;
    private com.jhlabs.math.Function2D basis;

    // ========== МЕТОДЫ ==========

    public FBMFilter() {
        // Байткод инструкций: 58
        // Числовые константы: 32.0, 4.0, 0.5, 0.5
        // Вызовы методов: com.jhlabs.image.PointFilter.<init>, com.jhlabs.image.Gradient.<init>, java.util.Random.<init>, com.jhlabs.image.FBMFilter.setBasisType и другие...
        // Доступ к полям: com.jhlabs.image.FBMFilter.scale, com.jhlabs.image.FBMFilter.stretch, com.jhlabs.image.FBMFilter.angle, com.jhlabs.image.FBMFilter.amount, com.jhlabs.image.FBMFilter.H
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setAmount(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.FBMFilter.amount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getAmount() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.FBMFilter.amount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setOperation(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.FBMFilter.operation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getOperation() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.FBMFilter.operation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setScale(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.FBMFilter.scale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getScale() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.FBMFilter.scale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setStretch(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.FBMFilter.stretch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getStretch() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.FBMFilter.stretch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setAngle(float arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: java.lang.Math.cos, java.lang.Math.sin
        // Доступ к полям: com.jhlabs.image.FBMFilter.angle, com.jhlabs.image.FBMFilter.m00, com.jhlabs.image.FBMFilter.m01, com.jhlabs.image.FBMFilter.m10, com.jhlabs.image.FBMFilter.m11
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getAngle() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.FBMFilter.angle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setOctaves(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.FBMFilter.octaves
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getOctaves() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.FBMFilter.octaves
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setH(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.FBMFilter.H
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getH() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.FBMFilter.H
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setLacunarity(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.FBMFilter.lacunarity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getLacunarity() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.FBMFilter.lacunarity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setGain(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.FBMFilter.gain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getGain() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.FBMFilter.gain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setBias(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.FBMFilter.bias
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getBias() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.FBMFilter.bias
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setColormap(com.jhlabs.image.Colormap arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.FBMFilter.colormap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.jhlabs.image.Colormap getColormap() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.FBMFilter.colormap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setBasisType(int arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: com.jhlabs.math.Noise.<init>, com.jhlabs.math.RidgedFBM.<init>, com.jhlabs.math.VLNoise.<init>, com.jhlabs.math.SCNoise.<init>, com.jhlabs.math.CellularFunction2D.<init>
        // Доступ к полям: com.jhlabs.image.FBMFilter.basisType, com.jhlabs.image.FBMFilter.basis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getBasisType() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.FBMFilter.basisType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setBasis(com.jhlabs.math.Function2D arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.FBMFilter.basis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.jhlabs.math.Function2D getBasis() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.FBMFilter.basis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.jhlabs.math.FBM makeFBM(float arg0, float arg1, float arg2) {
        // Байткод инструкций: 25
        // Вызовы методов: com.jhlabs.math.FBM.<init>, com.jhlabs.math.Noise.findRange
        // Доступ к полям: com.jhlabs.image.FBMFilter.basis, com.jhlabs.image.FBMFilter.min, com.jhlabs.image.FBMFilter.max
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.awt.image.BufferedImage filter(java.awt.image.BufferedImage arg0, java.awt.image.BufferedImage arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.jhlabs.image.FBMFilter.makeFBM, com.jhlabs.image.PointFilter.filter
        // Доступ к полям: com.jhlabs.image.FBMFilter.H, com.jhlabs.image.FBMFilter.lacunarity, com.jhlabs.image.FBMFilter.octaves, com.jhlabs.image.FBMFilter.fBm
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int filterRGB(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 120
        // Числовые константы: -16777216, 255.0
        // Вызовы методов: com.jhlabs.math.FBM.evaluate, com.jhlabs.image.ImageMath.gain, com.jhlabs.image.ImageMath.bias, com.jhlabs.image.Colormap.getColor, com.jhlabs.image.PixelUtils.clamp и другие...
        // Доступ к полям: com.jhlabs.image.FBMFilter.m00, com.jhlabs.image.FBMFilter.m01, com.jhlabs.image.FBMFilter.m10, com.jhlabs.image.FBMFilter.m11, com.jhlabs.image.FBMFilter.scale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Texture/Fractal Brownian Motio..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
