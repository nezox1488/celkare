package com.sun.javafx.tk.quantum;

// Декомпилировано с демаппингом из: com/sun/javafx/tk/quantum/UploadingPainter.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class UploadingPainter extends com.sun.javafx.tk.quantum.ViewPainter implements java.lang.Runnable {

    // ========== ПОЛЯ ==========
    private com.sun.prism.RTTexture rttexture;
    private com.sun.prism.RTTexture resolveRTT;
    private com.sun.prism.impl.QueuedPixelSource pixelSource;
    private float penScaleX;
    private float penScaleY;

    // ========== МЕТОДЫ ==========

    UploadingPainter(com.sun.javafx.tk.quantum.GlassScene arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.javafx.tk.quantum.ViewPainter.<init>, com.sun.prism.impl.QueuedPixelSource.<init>
        // Доступ к полям: com.sun.javafx.tk.quantum.UploadingPainter.resolveRTT, com.sun.javafx.tk.quantum.UploadingPainter.pixelSource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void disposeRTTexture() {
        // Байткод инструкций: 21
        // Вызовы методов: com.sun.prism.RTTexture.dispose
        // Доступ к полям: com.sun.javafx.tk.quantum.UploadingPainter.rttexture, com.sun.javafx.tk.quantum.UploadingPainter.resolveRTT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getPixelScaleFactorX() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.tk.quantum.SceneState.getRenderScaleX
        // Доступ к полям: com.sun.javafx.tk.quantum.UploadingPainter.sceneState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getPixelScaleFactorY() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.tk.quantum.SceneState.getRenderScaleY
        // Доступ к полям: com.sun.javafx.tk.quantum.UploadingPainter.sceneState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void run() {
        // Байткод инструкций: 573
        // Строковые константы: "UploadingPainter: validateStag..."
        // Вызовы методов: java.util.concurrent.locks.ReentrantLock.lock, com.sun.javafx.tk.quantum.UploadingPainter.validateStageGraphics, java.io.PrintStream.println, com.sun.javafx.tk.quantum.UploadingPainter.paintImpl, com.sun.prism.RTTexture.isLocked и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.UploadingPainter.renderLock, com.sun.javafx.tk.quantum.QuantumToolkit.verbose, java.lang.System.err, com.sun.javafx.tk.quantum.UploadingPainter.rttexture, com.sun.javafx.tk.quantum.UploadingPainter.resolveRTT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.sun.prism.RTTexture resolveRenderTarget(com.sun.prism.Graphics arg0, int arg1, int arg2) {
        // Байткод инструкций: 69
        // Вызовы методов: com.sun.prism.RTTexture.lock, com.sun.prism.RTTexture.isSurfaceLost, com.sun.prism.RTTexture.getContentWidth, com.sun.prism.RTTexture.getContentHeight, com.sun.prism.RTTexture.unlock и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.UploadingPainter.resolveRTT, com.sun.prism.Texture$WrapMode.CLAMP_NOT_NEEDED, com.sun.javafx.tk.quantum.UploadingPainter.rttexture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
