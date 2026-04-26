package com.sun.prism.impl.shape;

// Декомпилировано с демаппингом из: com/sun/prism/impl/shape/MaskData.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class MaskData {

    // ========== ПОЛЯ ==========
    private java.nio.ByteBuffer maskBuffer;
    private int originX;
    private int originY;
    private int width;
    private int height;

    // ========== МЕТОДЫ ==========

    public MaskData() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.nio.ByteBuffer getMaskBuffer() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.shape.MaskData.maskBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getOriginX() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.shape.MaskData.originX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getOriginY() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.shape.MaskData.originY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getWidth() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.shape.MaskData.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getHeight() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.shape.MaskData.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void uploadToTexture(com.sun.prism.Texture arg0, int arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 24
        // Вызовы методов: com.sun.prism.Texture.getPixelFormat, com.sun.prism.PixelFormat.getBytesPerPixelUnit, com.sun.prism.Texture.update
        // Доступ к полям: com.sun.prism.impl.shape.MaskData.width, com.sun.prism.impl.shape.MaskData.maskBuffer, com.sun.prism.impl.shape.MaskData.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void update(java.nio.ByteBuffer arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 16
        // Доступ к полям: com.sun.prism.impl.shape.MaskData.maskBuffer, com.sun.prism.impl.shape.MaskData.originX, com.sun.prism.impl.shape.MaskData.originY, com.sun.prism.impl.shape.MaskData.width, com.sun.prism.impl.shape.MaskData.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.sun.prism.impl.shape.MaskData create(byte[] arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.prism.impl.shape.MaskData.<init>, java.nio.ByteBuffer.wrap, com.sun.prism.impl.shape.MaskData.update
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
