package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/SkyFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class SkyFilter extends com.jhlabs.image.PointFilter {

    // ========== ПОЛЯ ==========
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
    private float min;
    private float max;
    private boolean ridged;
    private com.jhlabs.math.FBM fBm;
    protected java.util.Random random;
    private com.jhlabs.math.Function2D basis;
    private float cloudCover;
    private float cloudSharpness;
    private float time;
    private float glow;
    private float glowFalloff;
    private float haziness;
    private float field64;
    private float sunRadius;
    private int sunColor;
    private float sunR;
    private float sunG;
    private float sunB;
    private float sunAzimuth;
    private float sunElevation;
    private float windSpeed;
    private float cameraAzimuth;
    private float cameraElevation;
    private float fov;
    private float[] exponents;
    private float[] tan;
    private java.awt.image.BufferedImage skyColors;
    private int[] skyPixels;
    private static final float r255 = 0.003921569;
    private float width;
    private float height;
    float field106;
    float field107;

    // ========== МЕТОДЫ ==========

    public SkyFilter() {
        // Байткод инструкций: 94
        // Строковые константы: "SkyColors.png"
        // Числовые константы: 0.1, 8.0, 0.6, 0.5, 0.5 и еще 7
        // Вызовы методов: com.jhlabs.image.PointFilter.<init>, java.util.Random.<init>, java.awt.Toolkit.getDefaultToolkit, java.lang.Object.getClass, java.lang.Class.getResource и другие...
        // Доступ к полям: com.jhlabs.image.SkyFilter.scale, com.jhlabs.image.SkyFilter.stretch, com.jhlabs.image.SkyFilter.angle, com.jhlabs.image.SkyFilter.amount, com.jhlabs.image.SkyFilter.H
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setAmount(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.SkyFilter.amount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getAmount() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.SkyFilter.amount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setOperation(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.SkyFilter.operation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getOperation() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.SkyFilter.operation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setScale(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.SkyFilter.scale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getScale() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.SkyFilter.scale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setStretch(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.SkyFilter.stretch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getStretch() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.SkyFilter.stretch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setT(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.SkyFilter.t
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getT() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.SkyFilter.t
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setFOV(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.SkyFilter.fov
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getFOV() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.SkyFilter.fov
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setCloudCover(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.SkyFilter.cloudCover
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getCloudCover() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.SkyFilter.cloudCover
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setCloudSharpness(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.SkyFilter.cloudSharpness
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getCloudSharpness() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.SkyFilter.cloudSharpness
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setTime(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.SkyFilter.time
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getTime() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.SkyFilter.time
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setGlow(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.SkyFilter.glow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getGlow() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.SkyFilter.glow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setGlowFalloff(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.SkyFilter.glowFalloff
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getGlowFalloff() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.SkyFilter.glowFalloff
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setAngle(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.SkyFilter.angle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getAngle() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.SkyFilter.angle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setOctaves(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.SkyFilter.octaves
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getOctaves() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.SkyFilter.octaves
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setH(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.SkyFilter.H
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getH() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.SkyFilter.H
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setLacunarity(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.SkyFilter.lacunarity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getLacunarity() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.SkyFilter.lacunarity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setGain(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.SkyFilter.gain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getGain() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.SkyFilter.gain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setBias(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.SkyFilter.bias
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getBias() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.SkyFilter.bias
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setHaziness(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.SkyFilter.haziness
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getHaziness() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.SkyFilter.haziness
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setSunElevation(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.SkyFilter.sunElevation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getSunElevation() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.SkyFilter.sunElevation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setSunAzimuth(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.SkyFilter.sunAzimuth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getSunAzimuth() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.SkyFilter.sunAzimuth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setSunColor(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.SkyFilter.sunColor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getSunColor() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.SkyFilter.sunColor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setCameraElevation(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.SkyFilter.cameraElevation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getCameraElevation() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.SkyFilter.cameraElevation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setCameraAzimuth(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.SkyFilter.cameraAzimuth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getCameraAzimuth() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.SkyFilter.cameraAzimuth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setWindSpeed(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.SkyFilter.windSpeed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getWindSpeed() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.SkyFilter.windSpeed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public java.awt.image.BufferedImage filter(java.awt.image.BufferedImage arg0, java.awt.image.BufferedImage arg1) {
        // Байткод инструкций: 201
        // Строковые константы: " ", " "
        // Числовые константы: 0.003921569, 0.003921569, 0.003921569, 10000.0, -10000.0 и еще 6
        // Вызовы методов: java.lang.System.currentTimeMillis, java.lang.Math.pow, java.awt.image.BufferedImage.getWidth, java.awt.image.BufferedImage.getHeight, java.lang.Math.tan и другие...
        // Доступ к полям: com.jhlabs.image.SkyFilter.sunColor, com.jhlabs.image.SkyFilter.sunR, com.jhlabs.image.SkyFilter.sunG, com.jhlabs.image.SkyFilter.sunB, com.jhlabs.image.SkyFilter.mn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public float evaluate(float arg0, float arg1) {
        // Байткод инструкций: 74
        // Числовые константы: 371.0, 529.0
        // Вызовы методов: com.jhlabs.math.Noise.noise3 и другие...
        // Доступ к полям: com.jhlabs.image.SkyFilter.t, com.jhlabs.image.SkyFilter.exponents, com.jhlabs.image.SkyFilter.lacunarity, com.jhlabs.image.SkyFilter.octaves
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public int filterRGB(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 341
        // Числовые константы: 100.0, 0.003921569, 0.003921569, 0.003921569, 0.5 и еще 10
        // Вызовы методов: java.lang.Math.pow, com.jhlabs.image.SkyFilter.evaluate, java.lang.Math.min, java.lang.Math.max, java.lang.Math.exp и другие...
        // Доступ к полям: com.jhlabs.image.SkyFilter.width, com.jhlabs.image.SkyFilter.height, com.jhlabs.image.SkyFilter.haziness, com.jhlabs.image.SkyFilter.tan, com.jhlabs.image.SkyFilter.t
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Texture/Sky..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
