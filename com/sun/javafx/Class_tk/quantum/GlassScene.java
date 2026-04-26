package com.sun.javafx.tk.quantum;

// Декомпилировано с демаппингом из: com/sun/javafx/tk/quantum/GlassScene.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

abstract class GlassScene implements com.sun.javafx.tk.TKScene {

    // ========== ПОЛЯ ==========
    private com.sun.javafx.tk.quantum.GlassStage stage;
    protected com.sun.javafx.tk.TKSceneListener sceneListener;
    protected com.sun.javafx.tk.TKDragGestureListener dragGestureListener;
    protected com.sun.javafx.tk.TKDragSourceListener dragSourceListener;
    protected com.sun.javafx.tk.TKDropTargetListener dropTargetListener;
    protected javafx.scene.input.InputMethodRequests inputMethodRequests;
    private com.sun.javafx.tk.TKScenePaintListener scenePaintListener;
    private com.sun.javafx.sg.prism.NGNode root;
    private com.sun.javafx.sg.prism.NGCamera camera;
    protected com.sun.prism.paint.Paint fillPaint;
    private volatile boolean entireSceneDirty;
    private boolean doPresent;
    private final java.util.concurrent.atomic.AtomicBoolean painting;
    private final boolean depthBuffer;
    private final boolean msaa;
    com.sun.javafx.tk.quantum.SceneState sceneState;
    private java.security.AccessControlContext accessCtrlCtx;
    private com.sun.javafx.sg.prism.NGLightBase[] lights;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    protected GlassScene(boolean arg0, boolean arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: java.lang.Object.<init>, java.util.concurrent.atomic.AtomicBoolean.<init>, com.sun.javafx.tk.quantum.SceneState.<init>
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassScene.entireSceneDirty, com.sun.javafx.tk.quantum.GlassScene.doPresent, com.sun.javafx.tk.quantum.GlassScene.painting, com.sun.javafx.tk.quantum.GlassScene.accessCtrlCtx, com.sun.javafx.tk.quantum.GlassScene.msaa
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void dispose() {
        // Байткод инструкций: 41
        // Вызовы методов: java.lang.AssertionError.<init>, com.sun.javafx.tk.quantum.GlassScene.setTKScenePaintListener
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassScene.$assertionsDisabled, com.sun.javafx.tk.quantum.GlassScene.stage, com.sun.javafx.tk.quantum.GlassScene.root, com.sun.javafx.tk.quantum.GlassScene.camera, com.sun.javafx.tk.quantum.GlassScene.fillPaint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.security.AccessControlContext getAccessControlContext() {
        // Байткод инструкций: 12
        // Строковые константы: "Scene security context has not..."
        // Вызовы методов: java.lang.RuntimeException.<init>
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassScene.accessCtrlCtx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setSecurityContext(java.security.AccessControlContext arg0) {
        // Байткод инструкций: 18
        // Строковые константы: "Scene security context has bee..."
        // Вызовы методов: java.lang.RuntimeException.<init>, java.security.AccessController.getContext, com.sun.javafx.tk.quantum.GlassStage.doIntersectionPrivilege
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassScene.accessCtrlCtx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void waitForRenderingToComplete() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.tk.quantum.PaintCollector.getInstance, com.sun.javafx.tk.quantum.PaintCollector.waitForRenderingToComplete
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void waitForSynchronization() {
        // Байткод инструкций: 3
        // Вызовы методов: java.util.concurrent.locks.ReentrantLock.lock
        // Доступ к полям: com.sun.javafx.tk.quantum.ViewPainter.renderLock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void releaseSynchronization(boolean arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.tk.quantum.GlassScene.updateSceneState, java.util.concurrent.locks.ReentrantLock.unlock
        // Доступ к полям: com.sun.javafx.tk.quantum.ViewPainter.renderLock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean getDepthBuffer() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassScene.depthBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean isMSAA() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassScene.msaa
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected abstract boolean isSynchronous();

    public void setTKSceneListener(com.sun.javafx.tk.TKSceneListener arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassScene.sceneListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void setTKScenePaintListener(com.sun.javafx.tk.TKScenePaintListener arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassScene.scenePaintListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setTKDropTargetListener(com.sun.javafx.tk.TKDropTargetListener arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassScene.dropTargetListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setTKDragSourceListener(com.sun.javafx.tk.TKDragSourceListener arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassScene.dragSourceListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setTKDragGestureListener(com.sun.javafx.tk.TKDragGestureListener arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassScene.dragGestureListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setInputMethodRequests(javafx.scene.input.InputMethodRequests arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassScene.inputMethodRequests
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setRoot(com.sun.javafx.sg.prism.NGNode arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.tk.quantum.GlassScene.entireSceneNeedsRepaint
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassScene.root
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected com.sun.javafx.sg.prism.NGNode getRoot() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassScene.root
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.javafx.sg.prism.NGCamera getCamera() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassScene.camera
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.sg.prism.NGLightBase[] getLights() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassScene.lights
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setLights(com.sun.javafx.sg.prism.NGLightBase[] arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassScene.lights
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setCamera(com.sun.javafx.sg.prism.NGCamera arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.javafx.tk.quantum.GlassScene.entireSceneNeedsRepaint
        // Доступ к полям: com.sun.javafx.sg.prism.NGCamera.INSTANCE, com.sun.javafx.tk.quantum.GlassScene.camera
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setFillPaint(java.lang.Object arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.tk.quantum.GlassScene.entireSceneNeedsRepaint
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassScene.fillPaint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setCursor(java.lang.Object arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void markDirty() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.tk.quantum.GlassScene.sceneChanged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void entireSceneNeedsRepaint() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.application.Platform.isFxApplicationThread, com.sun.javafx.tk.quantum.GlassScene.sceneChanged, javafx.application.Platform.runLater
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassScene.entireSceneDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isEntireSceneDirty() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassScene.entireSceneDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clearEntireSceneDirty() {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassScene.entireSceneDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.tk.TKClipboard createDragboard(boolean arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "DND"
        // Вызовы методов: com.sun.javafx.tk.quantum.GlassScene$1.<init>, com.sun.javafx.tk.quantum.QuantumClipboard.getDragboardInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final com.sun.javafx.tk.quantum.GlassStage getStage() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassScene.stage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void setStage(com.sun.javafx.tk.quantum.GlassStage arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.tk.quantum.GlassScene.sceneChanged
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassScene.stage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final com.sun.javafx.tk.quantum.SceneState getSceneState() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassScene.sceneState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final void updateSceneState() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.tk.quantum.SceneState.update
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassScene.sceneState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected com.sun.glass.ui.View getPlatformView() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean setPainting(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.atomic.AtomicBoolean.getAndSet
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassScene.painting
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void repaint() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void stageVisible(boolean arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.javafx.tk.quantum.PaintCollector.getInstance, com.sun.javafx.tk.quantum.PaintCollector.removeDirtyScene, com.sun.javafx.tk.quantum.PaintCollector.addDirtyScene
        // Доступ к полям: com.sun.prism.impl.PrismSettings.forceRepaint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sceneChanged() {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.javafx.tk.quantum.PaintCollector.getInstance, com.sun.javafx.tk.quantum.PaintCollector.addDirtyScene, com.sun.javafx.tk.quantum.PaintCollector.removeDirtyScene
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassScene.stage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final synchronized void frameRendered() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.tk.TKScenePaintListener.frameRendered
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassScene.scenePaintListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final synchronized void setDoPresent(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassScene.doPresent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final synchronized boolean getDoPresent() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassScene.doPresent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected com.sun.prism.paint.Color getClearColor() {
        // Байткод инструкций: 59
        // Вызовы методов: com.sun.javafx.tk.quantum.WindowStage.getPlatformWindow, com.sun.glass.ui.Window.isTransparentWindow, com.sun.prism.paint.Paint.isOpaque, com.sun.glass.ui.Window.isUnifiedWindow, com.sun.prism.paint.Paint.getType и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassScene.stage, com.sun.prism.paint.Color.TRANSPARENT, com.sun.javafx.tk.quantum.GlassScene.fillPaint, com.sun.prism.paint.Color.WHITE, com.sun.prism.paint.Paint$Type.COLOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final com.sun.prism.paint.Paint getCurrentPaint() {
        // Байткод инструкций: 49
        // Вызовы методов: com.sun.javafx.tk.quantum.WindowStage.getStyle, com.sun.prism.paint.Color.equals, com.sun.prism.paint.Paint.isOpaque, com.sun.prism.paint.Paint.getType
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassScene.stage, javafx.stage.StageStyle.TRANSPARENT, com.sun.prism.paint.Color.TRANSPARENT, com.sun.javafx.tk.quantum.GlassScene.fillPaint, com.sun.prism.paint.Paint$Type.COLOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Object.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$entireSceneNeedsRepaint$1() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.tk.quantum.GlassScene.sceneChanged
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassScene.entireSceneDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.security.AccessControlContext lambda$setSecurityContext$0() {
        // Байткод инструкций: 2
        // Вызовы методов: java.security.AccessController.getContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
