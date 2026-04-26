package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/LightFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class LightFilter extends com.jhlabs.image.WholeImageFilter {

    // ========== ПОЛЯ ==========
    public static final int COLORS_FROM_IMAGE = 0;
    public static final int COLORS_CONSTANT = 1;
    public static final int BUMPS_FROM_IMAGE = 0;
    public static final int BUMPS_FROM_IMAGE_ALPHA = 1;
    public static final int BUMPS_FROM_MAP = 2;
    public static final int BUMPS_FROM_BEVEL = 3;
    private float bumpHeight;
    private float bumpSoftness;
    private int bumpShape;
    private float viewDistance;
    com.jhlabs.image.LightFilter$Material material;
    private java.util.Vector lights;
    private int colorSource;
    private int bumpSource;
    private com.jhlabs.math.Function2D bumpFunction;
    private java.awt.Image environmentMap;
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
    public static final int AMBIENT = 0;
    public static final int DISTANT = 1;
    public static final int POINT = 2;
    public static final int SPOT = 3;

    // ========== МЕТОДЫ ==========

    public LightFilter() {
        // Байткод инструкций: 83
        // Числовые константы: 10000.0, 5.0
        // Вызовы методов: com.jhlabs.image.WholeImageFilter.<init>, java.util.Vector.<init>, com.jhlabs.image.LightFilter$DistantLight.<init>, com.jhlabs.image.LightFilter.addLight, com.jhlabs.image.LightFilter$Material.<init> и другие...
        // Доступ к полям: com.jhlabs.image.LightFilter.viewDistance, com.jhlabs.image.LightFilter.colorSource, com.jhlabs.image.LightFilter.bumpSource, com.jhlabs.image.LightFilter.envWidth, com.jhlabs.image.LightFilter.envHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setMaterial(com.jhlabs.image.LightFilter$Material arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.LightFilter.material
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.jhlabs.image.LightFilter$Material getMaterial() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.LightFilter.material
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setBumpFunction(com.jhlabs.math.Function2D arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.LightFilter.bumpFunction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.jhlabs.math.Function2D getBumpFunction() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.LightFilter.bumpFunction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setBumpHeight(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.LightFilter.bumpHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getBumpHeight() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.LightFilter.bumpHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setBumpSoftness(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.LightFilter.bumpSoftness
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getBumpSoftness() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.LightFilter.bumpSoftness
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setBumpShape(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.LightFilter.bumpShape
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getBumpShape() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.LightFilter.bumpShape
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setViewDistance(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.LightFilter.viewDistance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getViewDistance() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.LightFilter.viewDistance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setEnvironmentMap(java.awt.image.BufferedImage arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: java.awt.image.BufferedImage.getWidth, java.awt.image.BufferedImage.getHeight, com.jhlabs.image.LightFilter.getRGB
        // Доступ к полям: com.jhlabs.image.LightFilter.environmentMap, com.jhlabs.image.LightFilter.envWidth, com.jhlabs.image.LightFilter.envHeight, com.jhlabs.image.LightFilter.envPixels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.awt.Image getEnvironmentMap() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.LightFilter.environmentMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setColorSource(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.LightFilter.colorSource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getColorSource() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.LightFilter.colorSource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setBumpSource(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.LightFilter.bumpSource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getBumpSource() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.LightFilter.bumpSource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setDiffuseColor(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.jhlabs.image.LightFilter.material, com.jhlabs.image.LightFilter$Material.diffuseColor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getDiffuseColor() {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.LightFilter.material, com.jhlabs.image.LightFilter$Material.diffuseColor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void addLight(com.jhlabs.image.LightFilter$Light arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Vector.addElement
        // Доступ к полям: com.jhlabs.image.LightFilter.lights
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeLight(com.jhlabs.image.LightFilter$Light arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Vector.removeElement
        // Доступ к полям: com.jhlabs.image.LightFilter.lights
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Vector getLights() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.LightFilter.lights
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void setFromRGB(com.jhlabs.vecmath.Color4f arg0, int arg1) {
        // Байткод инструкций: 33
        // Числовые константы: 0.003921569, 0.003921569, 0.003921569, 0.003921569
        // Вызовы методов: com.jhlabs.vecmath.Color4f.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int[] filterPixels(int arg0, int arg1, int[] arg2, java.awt.Rectangle arg3) {
        // Байткод инструкций: 849
        // Числовые константы: 6.0, -1.0, -1.0, -1.0, -1.0 и еще 4
        // Вызовы методов: java.lang.Math.abs, com.jhlabs.vecmath.Vector3f.<init>, com.jhlabs.vecmath.Color4f.<init>, java.awt.Color.<init>, com.jhlabs.math.ImageFunction2D.getWidth и другие...
        // Доступ к полям: com.jhlabs.image.LightFilter.bumpHeight, com.jhlabs.image.LightFilter.viewDistance, com.jhlabs.image.LightFilter.material, com.jhlabs.image.LightFilter$Material.diffuseColor, com.jhlabs.image.LightFilter$Material.specularColor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.jhlabs.vecmath.Color4f phongShade(com.jhlabs.vecmath.Vector3f arg0, com.jhlabs.vecmath.Vector3f arg1, com.jhlabs.vecmath.Vector3f arg2, com.jhlabs.vecmath.Color4f arg3, com.jhlabs.vecmath.Color4f arg4, com.jhlabs.image.LightFilter$Material arg5, com.jhlabs.image.LightFilter$Light[] arg6) {
        // Байткод инструкций: 278
        // Числовые константы: 10.0
        // Вызовы методов: com.jhlabs.vecmath.Color4f.set, com.jhlabs.vecmath.Color4f.scale, com.jhlabs.vecmath.Vector3f.set, com.jhlabs.vecmath.Vector3f.sub, com.jhlabs.vecmath.Vector3f.normalize и другие...
        // Доступ к полям: com.jhlabs.image.LightFilter.shadedColor, com.jhlabs.image.LightFilter$Material.ambientIntensity, com.jhlabs.image.LightFilter.n, com.jhlabs.image.LightFilter.l, com.jhlabs.image.LightFilter$Light.position
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int getEnvironmentMap(com.jhlabs.vecmath.Vector3f arg0, int[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 163
        // Числовые константы: 3.1415927, -1.0, -1.0, 3.1415927
        // Вызовы методов: java.lang.Math.acos, java.lang.Math.sin, com.jhlabs.image.ImageMath.clamp, com.jhlabs.image.ImageMath.bilinearInterpolate и другие...
        // Доступ к полям: com.jhlabs.image.LightFilter.environmentMap, com.jhlabs.vecmath.Vector3f.y, com.jhlabs.vecmath.Vector3f.x, com.jhlabs.image.LightFilter.envWidth, com.jhlabs.image.LightFilter.envHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Stylize/Light Effects..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$0(com.jhlabs.image.LightFilter arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.LightFilter.bumpShape
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
