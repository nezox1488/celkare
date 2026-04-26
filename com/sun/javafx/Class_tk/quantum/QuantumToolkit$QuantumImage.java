package com.sun.javafx.tk.quantum;

// Декомпилировано с демаппингом из: com/sun/javafx/tk/quantum/QuantumToolkit$QuantumImage.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class QuantumToolkit$QuantumImage implements com.sun.javafx.tk.ImageLoader, com.sun.prism.ResourceFactoryListener {

    // ========== ПОЛЯ ==========
    private com.sun.prism.RTTexture field145;
    private com.sun.prism.Image image;
    private com.sun.prism.ResourceFactory field146;

    // ========== МЕТОДЫ ==========

    QuantumToolkit$QuantumImage(com.sun.prism.Image arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit$QuantumImage.image
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    QuantumToolkit$QuantumImage(javafx.scene.image.PixelBuffer arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: java.lang.Object.<init>, javafx.scene.image.PixelBuffer.getPixelFormat, javafx.scene.image.PixelFormat.getType, javafx.scene.image.PixelFormat$Type.ordinal, javafx.scene.image.PixelBuffer.getBuffer
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit$6.$SwitchMap$javafx$scene$image$PixelFormat$Type, com.sun.prism.PixelFormat.INT_ARGB_PRE, com.sun.javafx.tk.quantum.QuantumToolkit$QuantumImage.image, com.sun.prism.PixelFormat.BYTE_BGRA_PRE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.prism.RTTexture getRT(int arg0, int arg1, com.sun.prism.ResourceFactory arg2) {
        // Байткод инструкций: 76
        // Вызовы методов: com.sun.prism.RTTexture.getContentWidth, com.sun.prism.RTTexture.getContentHeight, com.sun.prism.RTTexture.lock, com.sun.prism.RTTexture.isSurfaceLost, com.sun.prism.RTTexture.dispose и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit$QuantumImage.rt, com.sun.javafx.tk.quantum.QuantumToolkit$QuantumImage.rf, com.sun.prism.Texture$WrapMode.CLAMP_TO_ZERO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void dispose() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.prism.RTTexture.dispose
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit$QuantumImage.rt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setImage(com.sun.prism.Image arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit$QuantumImage.image
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Exception getException() {
        // Байткод инструкций: 12
        // Строковые константы: "Unitialized image"
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit$QuantumImage.image
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getFrameCount() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.sun.javafx.tk.PlatformImage getFrame(int arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit$QuantumImage.image
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getFrameDelay(int arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getLoopCount() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public double getWidth() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.prism.Image.getWidth
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit$QuantumImage.image
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getHeight() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.prism.Image.getHeight
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit$QuantumImage.image
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public void factoryReset() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.tk.quantum.QuantumToolkit$QuantumImage.dispose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void factoryReleased() {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.javafx.tk.quantum.QuantumToolkit$QuantumImage.dispose, com.sun.prism.ResourceFactory.removeFactoryListener
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit$QuantumImage.rf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
