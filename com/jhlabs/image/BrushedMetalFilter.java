package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/BrushedMetalFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class BrushedMetalFilter implements java.awt.image.BufferedImageOp {

    // ========== ПОЛЯ ==========
    private int radius;
    private float amount;
    private int color;
    private float shine;
    private boolean monochrome;
    private java.util.Random randomNumbers;

    // ========== МЕТОДЫ ==========

    public BrushedMetalFilter() {
        // Байткод инструкций: 18
        // Числовые константы: 0.1, -7829368, 0.1
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.jhlabs.image.BrushedMetalFilter.radius, com.jhlabs.image.BrushedMetalFilter.amount, com.jhlabs.image.BrushedMetalFilter.color, com.jhlabs.image.BrushedMetalFilter.shine, com.jhlabs.image.BrushedMetalFilter.monochrome
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BrushedMetalFilter(int arg0, int arg1, float arg2, boolean arg3, float arg4) {
        // Байткод инструкций: 33
        // Числовые константы: 0.1, -7829368, 0.1
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.jhlabs.image.BrushedMetalFilter.radius, com.jhlabs.image.BrushedMetalFilter.amount, com.jhlabs.image.BrushedMetalFilter.color, com.jhlabs.image.BrushedMetalFilter.shine, com.jhlabs.image.BrushedMetalFilter.monochrome
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.awt.image.BufferedImage filter(java.awt.image.BufferedImage arg0, java.awt.image.BufferedImage arg1) {
        // Байткод инструкций: 202
        // Числовые константы: -16777216, 255.0, 3.141592653589793, 255.0
        // Вызовы методов: java.awt.image.BufferedImage.getWidth, java.awt.image.BufferedImage.getHeight, com.jhlabs.image.BrushedMetalFilter.createCompatibleDestImage, java.util.Random.<init>, java.lang.Math.sin и другие...
        // Доступ к полям: com.jhlabs.image.BrushedMetalFilter.randomNumbers, com.jhlabs.image.BrushedMetalFilter.color, com.jhlabs.image.BrushedMetalFilter.shine, com.jhlabs.image.BrushedMetalFilter.monochrome, com.jhlabs.image.BrushedMetalFilter.amount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int random(int arg0) {
        // Байткод инструкций: 30
        // Числовые константы: 255.0
        // Вызовы методов: java.util.Random.nextFloat
        // Доступ к полям: com.jhlabs.image.BrushedMetalFilter.randomNumbers, com.jhlabs.image.BrushedMetalFilter.amount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int clamp(int arg0) {
        // Байткод инструкций: 13
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int mod(int arg0, int arg1) {
        // Байткод инструкций: 19
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void blur(int[] arg0, int[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 151
        // Числовые константы: -16777216, 16711680, 16711680, 65280, 65280
        // Вызовы методов: com.jhlabs.image.BrushedMetalFilter.mod и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setRadius(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.BrushedMetalFilter.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getRadius() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.BrushedMetalFilter.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setAmount(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.BrushedMetalFilter.amount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getAmount() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.BrushedMetalFilter.amount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setShine(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.BrushedMetalFilter.shine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getShine() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.BrushedMetalFilter.shine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setColor(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.BrushedMetalFilter.color
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getColor() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.BrushedMetalFilter.color
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setMonochrome(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.BrushedMetalFilter.monochrome
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getMonochrome() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.BrushedMetalFilter.monochrome
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.awt.image.BufferedImage createCompatibleDestImage(java.awt.image.BufferedImage arg0, java.awt.image.ColorModel arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: java.awt.image.BufferedImage.getColorModel, java.awt.image.BufferedImage.getWidth, java.awt.image.BufferedImage.getHeight, java.awt.image.ColorModel.createCompatibleWritableRaster, java.awt.image.ColorModel.isAlphaPremultiplied
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.awt.geom.Rectangle2D getBounds2D(java.awt.image.BufferedImage arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.awt.image.BufferedImage.getWidth, java.awt.image.BufferedImage.getHeight, java.awt.Rectangle.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.awt.geom.Point2D getPoint2D(java.awt.geom.Point2D arg0, java.awt.geom.Point2D arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.awt.geom.Point2D$Double.<init>, java.awt.geom.Point2D.getX, java.awt.geom.Point2D.getY, java.awt.geom.Point2D.setLocation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.awt.RenderingHints getRenderingHints() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void setRGB(java.awt.image.BufferedImage arg0, int arg1, int arg2, int arg3, int arg4, int[] arg5) {
        // Байткод инструкций: 31
        // Вызовы методов: java.awt.image.BufferedImage.getType, java.awt.image.BufferedImage.getRaster, java.awt.image.WritableRaster.setDataElements, java.awt.image.BufferedImage.setRGB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Texture/Brushed Metal..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
