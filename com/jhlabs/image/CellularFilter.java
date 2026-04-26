package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/CellularFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class CellularFilter extends com.jhlabs.image.WholeImageFilter implements com.jhlabs.math.Function2D, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    protected float scale;
    protected float stretch;
    protected float angle;
    public float amount;
    public float turbulence;
    public float gain;
    public float bias;
    public float distancePower;
    public boolean useColor;
    protected com.jhlabs.image.Colormap colormap;
    protected float[] coefficients;
    protected float angleCoefficient;
    protected java.util.Random random;
    protected float m00;
    protected float m01;
    protected float m10;
    protected float m11;
    protected com.jhlabs.image.CellularFilter$Point[] results;
    protected float randomness;
    protected int gridType;
    private float min;
    private float max;
    private static byte[] probabilities;
    private float gradientCoefficient;
    public static final int RANDOM = 0;
    public static final int SQUARE = 1;
    public static final int HEXAGONAL = 2;
    public static final int OCTAGONAL = 3;
    public static final int TRIANGULAR = 4;

    // ========== МЕТОДЫ ==========

    public CellularFilter() {
        // Байткод инструкций: 177
        // Числовые константы: 32.0, 0.5, 0.5, 2.5, 8192.0 и еще 1
        // Вызовы методов: com.jhlabs.image.WholeImageFilter.<init>, com.jhlabs.image.Gradient.<init>, java.util.Random.<init>, com.jhlabs.image.CellularFilter$Point.<init>, java.lang.Math.pow и другие...
        // Доступ к полям: com.jhlabs.image.CellularFilter.scale, com.jhlabs.image.CellularFilter.stretch, com.jhlabs.image.CellularFilter.angle, com.jhlabs.image.CellularFilter.amount, com.jhlabs.image.CellularFilter.turbulence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setScale(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.CellularFilter.scale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getScale() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.CellularFilter.scale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setStretch(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.CellularFilter.stretch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getStretch() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.CellularFilter.stretch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setAngle(float arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.Math.cos, java.lang.Math.sin
        // Доступ к полям: com.jhlabs.image.CellularFilter.angle, com.jhlabs.image.CellularFilter.m00, com.jhlabs.image.CellularFilter.m01, com.jhlabs.image.CellularFilter.m10, com.jhlabs.image.CellularFilter.m11
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getAngle() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.CellularFilter.angle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setCoefficient(int arg0, float arg1) {
        // Байткод инструкций: 6
        // Доступ к полям: com.jhlabs.image.CellularFilter.coefficients
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getCoefficient(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.jhlabs.image.CellularFilter.coefficients
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setAngleCoefficient(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.CellularFilter.angleCoefficient
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getAngleCoefficient() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.CellularFilter.angleCoefficient
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setGradientCoefficient(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.CellularFilter.gradientCoefficient
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getGradientCoefficient() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.CellularFilter.gradientCoefficient
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setF1(float arg0) {
        // Байткод инструкций: 6
        // Доступ к полям: com.jhlabs.image.CellularFilter.coefficients
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getF1() {
        // Байткод инструкций: 5
        // Доступ к полям: com.jhlabs.image.CellularFilter.coefficients
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setF2(float arg0) {
        // Байткод инструкций: 6
        // Доступ к полям: com.jhlabs.image.CellularFilter.coefficients
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getF2() {
        // Байткод инструкций: 5
        // Доступ к полям: com.jhlabs.image.CellularFilter.coefficients
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setF3(float arg0) {
        // Байткод инструкций: 6
        // Доступ к полям: com.jhlabs.image.CellularFilter.coefficients
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getF3() {
        // Байткод инструкций: 5
        // Доступ к полям: com.jhlabs.image.CellularFilter.coefficients
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setF4(float arg0) {
        // Байткод инструкций: 6
        // Доступ к полям: com.jhlabs.image.CellularFilter.coefficients
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getF4() {
        // Байткод инструкций: 5
        // Доступ к полям: com.jhlabs.image.CellularFilter.coefficients
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setColormap(com.jhlabs.image.Colormap arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.CellularFilter.colormap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.jhlabs.image.Colormap getColormap() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.CellularFilter.colormap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setRandomness(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.CellularFilter.randomness
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getRandomness() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.CellularFilter.randomness
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setGridType(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.CellularFilter.gridType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getGridType() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.CellularFilter.gridType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setDistancePower(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.CellularFilter.distancePower
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getDistancePower() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.CellularFilter.distancePower
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setTurbulence(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.CellularFilter.turbulence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getTurbulence() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.CellularFilter.turbulence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setAmount(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.CellularFilter.amount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getAmount() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.CellularFilter.amount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private float checkCube(float arg0, float arg1, int arg2, int arg3, com.jhlabs.image.CellularFilter$Point[] arg4) {
        // Байткод инструкций: 522
        // Числовые константы: 0.5, 0.5, 0.5, 0.75, 0.75 и еще 32
        // Вызовы методов: java.util.Random.setSeed, java.util.Random.nextInt, java.util.Random.nextFloat, com.jhlabs.math.Noise.noise2, java.lang.Math.abs и другие...
        // Доступ к полям: com.jhlabs.image.CellularFilter.random, com.jhlabs.image.CellularFilter.gridType, com.jhlabs.image.CellularFilter.probabilities, com.jhlabs.image.CellularFilter.randomness, com.jhlabs.image.CellularFilter.distancePower
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float evaluate(float arg0, float arg1) {
        // Байткод инструкций: 306
        // Числовые константы: Infinity, 6.2831855, 12.566371
        // Вызовы методов: com.jhlabs.image.CellularFilter.checkCube, java.lang.Math.atan2 и другие...
        // Доступ к полям: com.jhlabs.image.CellularFilter.results, com.jhlabs.image.CellularFilter$Point.distance, com.jhlabs.image.CellularFilter.coefficients, com.jhlabs.image.CellularFilter.angleCoefficient, com.jhlabs.image.CellularFilter$Point.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float turbulence2(float arg0, float arg1, float arg2) {
        // Байткод инструкций: 30
        // Вызовы методов: com.jhlabs.image.CellularFilter.evaluate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public int getPixel(int arg0, int arg1, int[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 196
        // Числовые константы: 1000.0, 1000.0, -16777216, 1000.0, 1000.0 и еще 2
        // Вызовы методов: com.jhlabs.image.CellularFilter.evaluate, com.jhlabs.image.CellularFilter.turbulence2, com.jhlabs.image.Colormap.getColor, com.jhlabs.image.ImageMath.clamp, com.jhlabs.image.ImageMath.smoothStep и другие...
        // Доступ к полям: com.jhlabs.image.CellularFilter.m00, com.jhlabs.image.CellularFilter.m01, com.jhlabs.image.CellularFilter.m10, com.jhlabs.image.CellularFilter.m11, com.jhlabs.image.CellularFilter.scale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int[] filterPixels(int arg0, int arg1, int[] arg2, java.awt.Rectangle arg3) {
        // Байткод инструкций: 38
        // Вызовы методов: com.jhlabs.image.CellularFilter.getPixel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() {
        // Байткод инструкций: 23
        // Вызовы методов: com.jhlabs.image.WholeImageFilter.clone, [F.clone, [Lcom.jhlabs.image.CellularFilter$Point;.clone, java.util.Random.<init>
        // Доступ к полям: com.jhlabs.image.CellularFilter.coefficients, com.jhlabs.image.CellularFilter.results, com.jhlabs.image.CellularFilter.random
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Texture/Cellular..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
