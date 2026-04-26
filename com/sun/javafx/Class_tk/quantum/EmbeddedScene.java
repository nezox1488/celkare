package com.sun.javafx.tk.quantum;

// Декомпилировано с демаппингом из: com/sun/javafx/tk/quantum/EmbeddedScene.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class EmbeddedScene extends com.sun.javafx.tk.quantum.GlassScene implements com.sun.javafx.embed.EmbeddedSceneInterface {

    // ========== ПОЛЯ ==========
    private com.sun.javafx.embed.HostInterface host;
    private com.sun.javafx.tk.quantum.UploadingPainter painter;
    private com.sun.javafx.tk.quantum.PaintRenderJob paintRenderJob;
    private float renderScaleX;
    private float renderScaleY;
    private final com.sun.javafx.tk.quantum.EmbeddedSceneDnD embeddedDnD;
    private volatile java.nio.IntBuffer texBits;
    private volatile int texLineStride;
    private volatile float texScaleFactorX;
    private volatile float texScaleFactorY;
    private volatile javafx.scene.image.PixelFormat pixelFormat;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public EmbeddedScene(com.sun.javafx.embed.HostInterface arg0, boolean arg1, boolean arg2) {
        // Байткод инструкций: 79
        // Вызовы методов: com.sun.javafx.tk.quantum.GlassScene.<init>, com.sun.javafx.tk.quantum.EmbeddedState.<init>, com.sun.javafx.tk.quantum.EmbeddedSceneDnD.<init>, com.sun.javafx.tk.quantum.PaintCollector.getInstance, com.sun.javafx.tk.quantum.UploadingPainter.<init> и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.EmbeddedScene.texScaleFactorX, com.sun.javafx.tk.quantum.EmbeddedScene.texScaleFactorY, com.sun.javafx.tk.quantum.EmbeddedScene.sceneState, com.sun.javafx.tk.quantum.EmbeddedScene.host, com.sun.javafx.tk.quantum.EmbeddedScene.embeddedDnD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void dispose() {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.AssertionError.<init>, com.sun.javafx.tk.quantum.QuantumToolkit.runWithRenderLock, com.sun.javafx.tk.quantum.GlassScene.dispose
        // Доступ к полям: com.sun.javafx.tk.quantum.EmbeddedScene.$assertionsDisabled, com.sun.javafx.tk.quantum.EmbeddedScene.host
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setStage(com.sun.javafx.tk.quantum.GlassStage arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: com.sun.javafx.tk.quantum.GlassScene.setStage, java.lang.AssertionError.<init>, com.sun.javafx.embed.HostInterface.setEmbeddedScene
        // Доступ к полям: com.sun.javafx.tk.quantum.EmbeddedScene.$assertionsDisabled, com.sun.javafx.tk.quantum.EmbeddedScene.host
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean isSynchronous() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setRoot(com.sun.javafx.sg.prism.NGNode arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.tk.quantum.GlassScene.setRoot, com.sun.javafx.tk.quantum.UploadingPainter.setRoot
        // Доступ к полям: com.sun.javafx.tk.quantum.EmbeddedScene.painter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.tk.TKClipboard createDragboard(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.tk.quantum.EmbeddedSceneDnD.createDragboard
        // Доступ к полям: com.sun.javafx.tk.quantum.EmbeddedScene.embeddedDnD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void enableInputMethodEvents(boolean arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.io.PrintStream.println
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit.verbose, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void finishInputMethodComposition() {
        // Байткод инструкций: 7
        // Строковые константы: "EmbeddedScene.finishInputMetho..."
        // Вызовы методов: java.io.PrintStream.println
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit.verbose, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setPixelScaleFactors(float arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.javafx.tk.quantum.EmbeddedScene.entireSceneNeedsRepaint
        // Доступ к полям: com.sun.javafx.tk.quantum.EmbeddedScene.renderScaleX, com.sun.javafx.tk.quantum.EmbeddedScene.renderScaleY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getRenderScaleX() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.tk.quantum.EmbeddedScene.renderScaleX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getRenderScaleY() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.tk.quantum.EmbeddedScene.renderScaleY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public javafx.scene.image.PixelFormat getPixelFormat() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.tk.quantum.EmbeddedScene.pixelFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void uploadPixels(com.sun.glass.ui.Pixels arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: com.sun.glass.ui.Pixels.getPixels, com.sun.glass.ui.Pixels.getWidthUnsafe, com.sun.glass.ui.Pixels.getScaleXUnsafe, com.sun.glass.ui.Pixels.getScaleYUnsafe, com.sun.javafx.embed.HostInterface.repaint
        // Доступ к полям: com.sun.javafx.tk.quantum.EmbeddedScene.texBits, com.sun.javafx.tk.quantum.EmbeddedScene.texLineStride, com.sun.javafx.tk.quantum.EmbeddedScene.texScaleFactorX, com.sun.javafx.tk.quantum.EmbeddedScene.texScaleFactorY, com.sun.javafx.tk.quantum.EmbeddedScene.host
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void repaint() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.addRenderJob
        // Доступ к полям: com.sun.javafx.tk.quantum.EmbeddedScene.paintRenderJob
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean traverseOut(com.sun.javafx.scene.traversal.Direction arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: com.sun.javafx.embed.HostInterface.traverseFocusOut
        // Доступ к полям: com.sun.javafx.scene.traversal.Direction.NEXT, com.sun.javafx.tk.quantum.EmbeddedScene.host, com.sun.javafx.scene.traversal.Direction.PREVIOUS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setSize(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.application.Platform.runLater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getPixels(java.nio.IntBuffer arg0, int arg1, int arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.javafx.tk.quantum.QuantumToolkit.runWithRenderLock, java.lang.Boolean.booleanValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected com.sun.prism.paint.Color getClearColor() {
        // Байткод инструкций: 23
        // Вызовы методов: com.sun.prism.paint.Paint.getType, com.sun.prism.paint.Color.getAlpha, com.sun.javafx.tk.quantum.GlassScene.getClearColor
        // Доступ к полям: com.sun.javafx.tk.quantum.EmbeddedScene.fillPaint, com.sun.prism.paint.Paint$Type.COLOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void mouseEvent(int arg0, int arg1, boolean arg2, boolean arg3, boolean arg4, boolean arg5, boolean arg6, int arg7, int arg8, int arg9, int arg10, boolean arg11, boolean arg12, boolean arg13, boolean arg14, boolean arg15) {
        // Байткод инструкций: 20
        // Вызовы методов: javafx.application.Platform.runLater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void scrollEvent(int arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7, double arg8, double arg9, double arg10, boolean arg11, boolean arg12, boolean arg13, boolean arg14, boolean arg15) {
        // Байткод инструкций: 20
        // Вызовы методов: javafx.application.Platform.runLater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void inputMethodEvent(javafx.event.EventType arg0, javafx.collections.ObservableList arg1, java.lang.String arg2, int arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.application.Platform.runLater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void menuEvent(int arg0, int arg1, int arg2, int arg3, boolean arg4) {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.application.Platform.runLater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void keyEvent(int arg0, int arg1, char[] arg2, int arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.application.Platform.runLater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void zoomEvent(int arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6, boolean arg7, boolean arg8, boolean arg9, boolean arg10, boolean arg11) {
        // Байткод инструкций: 16
        // Вызовы методов: javafx.application.Platform.runLater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void rotateEvent(int arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6, boolean arg7, boolean arg8, boolean arg9, boolean arg10, boolean arg11) {
        // Байткод инструкций: 16
        // Вызовы методов: javafx.application.Platform.runLater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void swipeEvent(int arg0, double arg1, double arg2, double arg3, double arg4, boolean arg5, boolean arg6, boolean arg7, boolean arg8) {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.application.Platform.runLater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setCursor(java.lang.Object arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.javafx.tk.quantum.GlassScene.setCursor, com.sun.javafx.embed.HostInterface.setCursor
        // Доступ к полям: com.sun.javafx.tk.quantum.EmbeddedScene.host
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setDragStartListener(com.sun.javafx.embed.HostDragStartListener arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.tk.quantum.EmbeddedSceneDnD.setDragStartListener
        // Доступ к полям: com.sun.javafx.tk.quantum.EmbeddedScene.embeddedDnD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.embed.EmbeddedSceneDTInterface createDropTarget() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.tk.quantum.EmbeddedSceneDnD.createDropTarget
        // Доступ к полям: com.sun.javafx.tk.quantum.EmbeddedScene.embeddedDnD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.scene.input.InputMethodRequests getInputMethodRequests() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.tk.quantum.EmbeddedScene.inputMethodRequests
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$swipeEvent$19(int arg0, double arg1, double arg2, double arg3, double arg4, boolean arg5, boolean arg6, boolean arg7, boolean arg8) {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.javafx.tk.quantum.EmbeddedScene.getAccessControlContext, java.security.AccessController.doPrivileged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.Void lambda$swipeEvent$18(int arg0, double arg1, double arg2, double arg3, double arg4, boolean arg5, boolean arg6, boolean arg7, boolean arg8) {
        // Байткод инструкций: 23
        // Вызовы методов: com.sun.javafx.embed.AbstractEvents.swipeIDToFXEventType, com.sun.javafx.tk.TKSceneListener.swipeEvent
        // Доступ к полям: com.sun.javafx.tk.quantum.EmbeddedScene.sceneListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$rotateEvent$17(int arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6, boolean arg7, boolean arg8, boolean arg9, boolean arg10, boolean arg11) {
        // Байткод инструкций: 19
        // Вызовы методов: com.sun.javafx.tk.quantum.EmbeddedScene.getAccessControlContext, java.security.AccessController.doPrivileged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.Void lambda$rotateEvent$16(int arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6, boolean arg7, boolean arg8, boolean arg9, boolean arg10, boolean arg11) {
        // Байткод инструкций: 25
        // Вызовы методов: com.sun.javafx.embed.AbstractEvents.rotateIDToFXEventType, com.sun.javafx.tk.TKSceneListener.rotateEvent
        // Доступ к полям: com.sun.javafx.tk.quantum.EmbeddedScene.sceneListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$zoomEvent$15(int arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6, boolean arg7, boolean arg8, boolean arg9, boolean arg10, boolean arg11) {
        // Байткод инструкций: 19
        // Вызовы методов: com.sun.javafx.tk.quantum.EmbeddedScene.getAccessControlContext, java.security.AccessController.doPrivileged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.Void lambda$zoomEvent$14(int arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6, boolean arg7, boolean arg8, boolean arg9, boolean arg10, boolean arg11) {
        // Байткод инструкций: 25
        // Вызовы методов: com.sun.javafx.embed.AbstractEvents.zoomIDToFXEventType, com.sun.javafx.tk.TKSceneListener.zoomEvent
        // Доступ к полям: com.sun.javafx.tk.quantum.EmbeddedScene.sceneListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$keyEvent$13(int arg0, char[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.tk.quantum.EmbeddedScene.getAccessControlContext, java.security.AccessController.doPrivileged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.Void lambda$keyEvent$12(int arg0, char[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 71
        // Вызовы методов: java.lang.String.<init>, com.sun.javafx.embed.AbstractEvents.keyIDToFXEventType, com.sun.javafx.scene.input.KeyCodeMap.valueOf, javafx.scene.input.KeyEvent.<init>, com.sun.javafx.tk.TKSceneListener.keyEvent и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.EmbeddedScene.sceneListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$menuEvent$11(int arg0, int arg1, int arg2, int arg3, boolean arg4) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.javafx.tk.quantum.EmbeddedScene.getAccessControlContext, java.security.AccessController.doPrivileged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.Void lambda$menuEvent$10(int arg0, int arg1, int arg2, int arg3, boolean arg4) {
        // Байткод инструкций: 18
        // Вызовы методов: com.sun.javafx.tk.TKSceneListener.menuEvent
        // Доступ к полям: com.sun.javafx.tk.quantum.EmbeddedScene.sceneListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$inputMethodEvent$9(javafx.event.EventType arg0, javafx.collections.ObservableList arg1, java.lang.String arg2, int arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: java.security.AccessController.doPrivileged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.Void lambda$inputMethodEvent$8(javafx.event.EventType arg0, javafx.collections.ObservableList arg1, java.lang.String arg2, int arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.javafx.tk.TKSceneListener.inputMethodEvent
        // Доступ к полям: com.sun.javafx.tk.quantum.EmbeddedScene.sceneListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$scrollEvent$7(int arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7, double arg8, double arg9, double arg10, boolean arg11, boolean arg12, boolean arg13, boolean arg14, boolean arg15) {
        // Байткод инструкций: 23
        // Вызовы методов: com.sun.javafx.tk.quantum.EmbeddedScene.getAccessControlContext, java.security.AccessController.doPrivileged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.Void lambda$scrollEvent$6(int arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7, double arg8, double arg9, double arg10, boolean arg11, boolean arg12, boolean arg13, boolean arg14, boolean arg15) {
        // Байткод инструкций: 34
        // Вызовы методов: com.sun.javafx.embed.AbstractEvents.scrollIDToFXEventType, com.sun.javafx.tk.TKSceneListener.scrollEvent
        // Доступ к полям: com.sun.javafx.tk.quantum.EmbeddedScene.sceneListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$mouseEvent$5(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, boolean arg6, boolean arg7, boolean arg8, boolean arg9, boolean arg10, boolean arg11, boolean arg12, boolean arg13, boolean arg14, boolean arg15) {
        // Байткод инструкций: 23
        // Вызовы методов: com.sun.javafx.tk.quantum.EmbeddedScene.getAccessControlContext, java.security.AccessController.doPrivileged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.Void lambda$mouseEvent$4(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, boolean arg6, boolean arg7, boolean arg8, boolean arg9, boolean arg10, boolean arg11, boolean arg12, boolean arg13, boolean arg14, boolean arg15) {
        // Байткод инструкций: 46
        // Вызовы методов: java.lang.AssertionError.<init>, com.sun.javafx.embed.AbstractEvents.mouseIDToFXEventID, com.sun.javafx.embed.AbstractEvents.mouseButtonToFXMouseButton, com.sun.javafx.tk.TKSceneListener.mouseEvent
        // Доступ к полям: com.sun.javafx.tk.quantum.EmbeddedScene.sceneListener, com.sun.javafx.tk.quantum.EmbeddedScene.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Boolean lambda$getPixels$3(int arg0, int arg1, java.nio.IntBuffer arg2) {
        // Байткод инструкций: 118
        // Вызовы методов: com.sun.javafx.tk.quantum.EmbeddedScene.getRenderScaleX, com.sun.javafx.tk.quantum.EmbeddedScene.getRenderScaleY, java.lang.Boolean.valueOf, java.lang.Math.ceil, java.nio.IntBuffer.rewind и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.EmbeddedScene.texScaleFactorX, com.sun.javafx.tk.quantum.EmbeddedScene.texScaleFactorY, com.sun.javafx.tk.quantum.EmbeddedScene.texBits, com.sun.javafx.tk.quantum.EmbeddedScene.texLineStride
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$setSize$2(int arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.javafx.tk.quantum.EmbeddedScene.getAccessControlContext, java.security.AccessController.doPrivileged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.Void lambda$setSize$1(int arg0, int arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.javafx.tk.TKSceneListener.changedSize
        // Доступ к полям: com.sun.javafx.tk.quantum.EmbeddedScene.sceneListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object lambda$dispose$0() {
        // Байткод инструкций: 20
        // Вызовы методов: com.sun.javafx.embed.HostInterface.setEmbeddedScene, com.sun.javafx.tk.quantum.EmbeddedScene.updateSceneState
        // Доступ к полям: com.sun.javafx.tk.quantum.EmbeddedScene.host, com.sun.javafx.tk.quantum.EmbeddedScene.painter, com.sun.javafx.tk.quantum.EmbeddedScene.paintRenderJob, com.sun.javafx.tk.quantum.EmbeddedScene.texBits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
