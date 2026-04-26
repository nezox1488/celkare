package com.sun.javafx.tk.quantum;

// Декомпилировано с демаппингом из: com/sun/javafx/tk/quantum/SceneState.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class SceneState extends com.sun.prism.PresentableState {

    // ========== ПОЛЯ ==========
    final com.sun.javafx.tk.quantum.GlassScene scene;
    private com.sun.prism.paint.Color clearColor;
    private com.sun.prism.paint.Paint currentPaint;
    private com.sun.javafx.sg.prism.NGCamera camera;

    // ========== МЕТОДЫ ==========

    public SceneState(com.sun.javafx.tk.quantum.GlassScene arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.prism.PresentableState.<init>
        // Доступ к полям: com.sun.javafx.tk.quantum.SceneState.scene
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isMSAA() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.tk.quantum.GlassScene.isMSAA
        // Доступ к полям: com.sun.javafx.tk.quantum.SceneState.scene
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.javafx.tk.quantum.GlassScene getScene() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.tk.quantum.SceneState.scene
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isValid() {
        // Байткод инструкций: 21
        // Вызовы методов: com.sun.javafx.tk.quantum.SceneState.getWindow, com.sun.javafx.tk.quantum.SceneState.getView, com.sun.javafx.tk.quantum.SceneState.isViewClosed, com.sun.javafx.tk.quantum.SceneState.getWidth, com.sun.javafx.tk.quantum.SceneState.getHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void update() {
        // Байткод инструкций: 39
        // Вызовы методов: com.sun.javafx.tk.quantum.GlassScene.getPlatformView, com.sun.javafx.tk.quantum.GlassScene.getClearColor, com.sun.javafx.tk.quantum.GlassScene.getCurrentPaint, com.sun.prism.PresentableState.update, com.sun.javafx.tk.quantum.GlassScene.getCamera
        // Доступ к полям: com.sun.javafx.tk.quantum.SceneState.scene, com.sun.javafx.tk.quantum.SceneState.view, com.sun.javafx.tk.quantum.SceneState.clearColor, com.sun.javafx.tk.quantum.SceneState.currentPaint, com.sun.javafx.tk.quantum.SceneState.camera
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void uploadPixels(com.sun.prism.PixelSource arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.glass.ui.Application.invokeLater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.prism.paint.Color getClearColor() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.tk.quantum.SceneState.clearColor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.prism.paint.Paint getCurrentPaint() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.tk.quantum.SceneState.currentPaint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.javafx.sg.prism.NGCamera getCamera() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.tk.quantum.SceneState.camera
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$uploadPixels$0(com.sun.prism.PixelSource arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.javafx.tk.quantum.SceneState.isValid, com.sun.javafx.tk.quantum.SceneState.access$001, com.sun.prism.PixelSource.skipLatestPixels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$001(com.sun.javafx.tk.quantum.SceneState arg0, com.sun.prism.PixelSource arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.PresentableState.uploadPixels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
