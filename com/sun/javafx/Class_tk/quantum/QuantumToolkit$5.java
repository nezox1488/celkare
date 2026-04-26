package com.sun.javafx.tk.quantum;

// Декомпилировано с демаппингом из: com/sun/javafx/tk/quantum/QuantumToolkit$5.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class QuantumToolkit$5 implements java.lang.Runnable {

    // ========== ПОЛЯ ==========
    final com.sun.prism.paint.Paint val$currentPaint;
    final com.sun.javafx.tk.Toolkit$ImageRenderingContext val$params;
    final com.sun.javafx.tk.quantum.QuantumToolkit this$0;

    // ========== МЕТОДЫ ==========

    QuantumToolkit$5(com.sun.javafx.tk.quantum.QuantumToolkit arg0, com.sun.prism.paint.Paint arg1, com.sun.javafx.tk.Toolkit$ImageRenderingContext arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit$5.this$0, com.sun.javafx.tk.quantum.QuantumToolkit$5.val$currentPaint, com.sun.javafx.tk.quantum.QuantumToolkit$5.val$params
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.sun.prism.paint.Color getClearColor() {
        // Байткод инструкций: 25
        // Вызовы методов: com.sun.prism.paint.Paint.getType, com.sun.prism.paint.Paint.isOpaque
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit$5.val$currentPaint, com.sun.prism.paint.Color.WHITE, com.sun.prism.paint.Paint$Type.COLOR, com.sun.prism.paint.Color.TRANSPARENT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void draw(com.sun.prism.Graphics arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 88
        // Вызовы методов: com.sun.prism.Graphics.setLights, com.sun.prism.Graphics.setDepthBuffer, com.sun.javafx.tk.quantum.QuantumToolkit$5.getClearColor, com.sun.prism.Graphics.clear, com.sun.prism.paint.Paint.getType и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit$5.val$params, com.sun.javafx.tk.Toolkit$ImageRenderingContext.lights, com.sun.javafx.tk.Toolkit$ImageRenderingContext.depthBuffer, com.sun.javafx.tk.quantum.QuantumToolkit$5.val$currentPaint, com.sun.prism.paint.Paint$Type.COLOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void renderTile(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, java.nio.IntBuffer arg6, com.sun.prism.ResourceFactory arg7, com.sun.javafx.tk.quantum.QuantumToolkit$QuantumImage arg8, com.sun.javafx.tk.quantum.QuantumToolkit$QuantumImage arg9) {
        // Байткод инструкций: 59
        // Вызовы методов: com.sun.javafx.tk.quantum.QuantumToolkit$QuantumImage.getRT, com.sun.prism.RTTexture.createGraphics, com.sun.javafx.tk.quantum.QuantumToolkit$5.draw, com.sun.prism.RTTexture.getPixels, java.nio.IntBuffer.put и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit$QuantumImage.image
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void renderWholeImage(int arg0, int arg1, int arg2, int arg3, com.sun.prism.ResourceFactory arg4, com.sun.javafx.tk.quantum.QuantumToolkit$QuantumImage arg5) {
        // Байткод инструкций: 64
        // Вызовы методов: com.sun.javafx.tk.quantum.QuantumToolkit$QuantumImage.getRT, com.sun.prism.RTTexture.createGraphics, com.sun.javafx.tk.quantum.QuantumToolkit$5.draw, com.sun.prism.RTTexture.getPixels, com.sun.prism.Image.fromIntArgbPreData и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int computeTileSize(int arg0, int arg1) {
        // Байткод инструкций: 26
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void run() {
        // Байткод инструкций: 289
        // Вызовы методов: com.sun.prism.GraphicsPipeline.getDefaultResourceFactory, com.sun.prism.ResourceFactory.isDeviceReady, com.sun.javafx.tk.quantum.QuantumToolkit$QuantumImage.<init>, com.sun.prism.ResourceFactory.getMaximumTextureSize, java.nio.IntBuffer.allocate и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit$5.val$params, com.sun.javafx.tk.Toolkit$ImageRenderingContext.x, com.sun.javafx.tk.Toolkit$ImageRenderingContext.y, com.sun.javafx.tk.Toolkit$ImageRenderingContext.width, com.sun.javafx.tk.Toolkit$ImageRenderingContext.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
