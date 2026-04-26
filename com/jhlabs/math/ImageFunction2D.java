package com.jhlabs.math;

// Декомпилировано с демаппингом из: com/jhlabs/math/ImageFunction2D.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class ImageFunction2D implements com.jhlabs.math.Function2D {

    // ========== ПОЛЯ ==========
    public static final int ZERO = 0;
    public static final int CLAMP = 1;
    public static final int WRAP = 2;
    protected int[] pixels;
    protected int width;
    protected int height;
    protected int edgeAction;
    protected boolean alpha;

    // ========== МЕТОДЫ ==========

    public ImageFunction2D(java.awt.image.BufferedImage arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.jhlabs.math.ImageFunction2D.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ImageFunction2D(java.awt.image.BufferedImage arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.jhlabs.math.ImageFunction2D.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ImageFunction2D(java.awt.image.BufferedImage arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.Object.<init>, java.awt.image.BufferedImage.getWidth, java.awt.image.BufferedImage.getHeight, com.jhlabs.math.ImageFunction2D.getRGB, com.jhlabs.math.ImageFunction2D.init
        // Доступ к полям: com.jhlabs.math.ImageFunction2D.edgeAction, com.jhlabs.math.ImageFunction2D.alpha
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ImageFunction2D(int[] arg0, int arg1, int arg2, int arg3, boolean arg4) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Object.<init>, com.jhlabs.math.ImageFunction2D.init
        // Доступ к полям: com.jhlabs.math.ImageFunction2D.edgeAction, com.jhlabs.math.ImageFunction2D.alpha
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ImageFunction2D(java.awt.Image arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.jhlabs.math.ImageFunction2D.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ImageFunction2D(java.awt.Image arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 57
        // Строковые константы: "interrupted waiting for pixels...", "image fetch aborted"
        // Вызовы методов: java.lang.Object.<init>, java.awt.image.PixelGrabber.<init>, java.awt.image.PixelGrabber.grabPixels, java.lang.RuntimeException.<init>, java.awt.image.PixelGrabber.status и другие...
        // Доступ к полям: com.jhlabs.math.ImageFunction2D.edgeAction, com.jhlabs.math.ImageFunction2D.alpha
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int[] getRGB(java.awt.image.BufferedImage arg0, int arg1, int arg2, int arg3, int arg4, int[] arg5) {
        // Байткод инструкций: 31
        // Вызовы методов: java.awt.image.BufferedImage.getType, java.awt.image.BufferedImage.getRaster, java.awt.image.WritableRaster.getDataElements, java.awt.image.BufferedImage.getRGB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void init(int[] arg0, int arg1, int arg2, int arg3, boolean arg4) {
        // Байткод инструкций: 16
        // Доступ к полям: com.jhlabs.math.ImageFunction2D.pixels, com.jhlabs.math.ImageFunction2D.width, com.jhlabs.math.ImageFunction2D.height, com.jhlabs.math.ImageFunction2D.edgeAction, com.jhlabs.math.ImageFunction2D.alpha
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float evaluate(float arg0, float arg1) {
        // Байткод инструкций: 109
        // Числовые константы: 255.0, 255.0
        // Вызовы методов: com.jhlabs.image.ImageMath.mod, com.jhlabs.image.PixelUtils.brightness и другие...
        // Доступ к полям: com.jhlabs.math.ImageFunction2D.edgeAction, com.jhlabs.math.ImageFunction2D.width, com.jhlabs.math.ImageFunction2D.height, com.jhlabs.math.ImageFunction2D.alpha, com.jhlabs.math.ImageFunction2D.pixels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setEdgeAction(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.math.ImageFunction2D.edgeAction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getEdgeAction() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.math.ImageFunction2D.edgeAction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getWidth() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.math.ImageFunction2D.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getHeight() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.math.ImageFunction2D.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int[] getPixels() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.math.ImageFunction2D.pixels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
