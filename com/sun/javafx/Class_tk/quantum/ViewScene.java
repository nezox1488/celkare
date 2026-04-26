package com.sun.javafx.tk.quantum;

// Декомпилировано с демаппингом из: com/sun/javafx/tk/quantum/ViewScene.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class ViewScene extends com.sun.javafx.tk.quantum.GlassScene {

    // ========== ПОЛЯ ==========
    private static final java.lang.String UNSUPPORTED_FORMAT = "Transparent windows only supported for BYTE_BGRA_PRE format on LITTLE_ENDIAN machines";
    private com.sun.glass.ui.View platformView;
    private com.sun.javafx.tk.quantum.ViewPainter painter;
    private com.sun.javafx.tk.quantum.PaintRenderJob paintRenderJob;

    // ========== МЕТОДЫ ==========

    public ViewScene(boolean arg0, boolean arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.javafx.tk.quantum.GlassScene.<init>, com.sun.glass.ui.Application.GetApplication, com.sun.glass.ui.Application.createView, com.sun.javafx.tk.quantum.GlassViewEventHandler.<init>, com.sun.glass.ui.View.setEventHandler
        // Доступ к полям: com.sun.javafx.tk.quantum.ViewScene.platformView
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean isSynchronous() {
        // Байткод инструкций: 13
        // Доступ к полям: com.sun.javafx.tk.quantum.ViewScene.painter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected com.sun.glass.ui.View getPlatformView() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.tk.quantum.ViewScene.platformView
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.javafx.tk.quantum.ViewPainter getPainter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.tk.quantum.ViewScene.painter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setStage(com.sun.javafx.tk.quantum.GlassStage arg0) {
        // Байткод инструкций: 60
        // Строковые константы: "Transparent windows only suppo..."
        // Вызовы методов: com.sun.javafx.tk.quantum.GlassScene.setStage, com.sun.javafx.tk.quantum.WindowStage.needsUpdateWindow, com.sun.prism.GraphicsPipeline.getPipeline, com.sun.prism.GraphicsPipeline.isUploading, com.sun.glass.ui.Pixels.getNativeFormat и другие...
        // Доступ к полям: java.nio.ByteOrder.LITTLE_ENDIAN, com.sun.javafx.tk.quantum.ViewScene.painter, com.sun.javafx.tk.quantum.ViewScene.paintRenderJob
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.javafx.tk.quantum.WindowStage getWindowStage() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.tk.quantum.ViewScene.getStage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void dispose() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.tk.quantum.QuantumToolkit.runWithRenderLock, com.sun.javafx.tk.quantum.GlassScene.dispose
        // Доступ к полям: com.sun.javafx.tk.quantum.ViewScene.platformView
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setRoot(com.sun.javafx.sg.prism.NGNode arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.javafx.tk.quantum.GlassScene.setRoot, com.sun.javafx.tk.quantum.ViewPainter.setRoot
        // Доступ к полям: com.sun.javafx.tk.quantum.ViewScene.painter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setCursor(java.lang.Object arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.tk.quantum.GlassScene.setCursor, com.sun.glass.ui.Application.invokeLater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void repaint() {
        // Байткод инструкций: 18
        // Вызовы методов: com.sun.javafx.tk.quantum.ViewScene.setPainting, com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.addRenderJob
        // Доступ к полям: com.sun.javafx.tk.quantum.ViewScene.platformView, com.sun.javafx.tk.quantum.ViewScene.paintRenderJob
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void enableInputMethodEvents(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.glass.ui.View.enableInputMethodEvents
        // Доступ к полям: com.sun.javafx.tk.quantum.ViewScene.platformView
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void finishInputMethodComposition() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.View.finishInputMethodComposition
        // Доступ к полям: com.sun.javafx.tk.quantum.ViewScene.platformView
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.tk.quantum.ViewScene.getPlatformView, java.lang.Object.hashCode, com.sun.glass.ui.View.getWidth, com.sun.glass.ui.View.getHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void synchroniseOverlayWarning() {
        // Байткод инструкций: 42
        // Вызовы методов: com.sun.javafx.tk.quantum.ViewScene.waitForSynchronization, com.sun.javafx.tk.quantum.ViewScene.getWindowStage, com.sun.javafx.tk.quantum.WindowStage.getWarning, com.sun.javafx.tk.quantum.ViewPainter.setOverlayRoot, com.sun.javafx.scene.NodeHelper.getPeer
        // Доступ к полям: com.sun.javafx.tk.quantum.ViewScene.painter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$setCursor$1(java.lang.Object arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: com.sun.javafx.tk.quantum.CursorUtils.getPlatformCursor, com.sun.glass.ui.View.getWindow, com.sun.glass.ui.Window.setCursor
        // Доступ к полям: com.sun.javafx.tk.quantum.ViewScene.platformView
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.Object lambda$dispose$0() {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.glass.ui.View.close, com.sun.javafx.tk.quantum.ViewScene.updateSceneState
        // Доступ к полям: com.sun.javafx.tk.quantum.ViewScene.platformView, com.sun.javafx.tk.quantum.ViewScene.painter, com.sun.javafx.tk.quantum.ViewScene.paintRenderJob
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
