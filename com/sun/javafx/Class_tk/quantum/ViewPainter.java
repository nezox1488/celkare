package com.sun.javafx.tk.quantum;

// Декомпилировано с демаппингом из: com/sun/javafx/tk/quantum/ViewPainter.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

abstract class ViewPainter implements java.lang.Runnable {

    // ========== ПОЛЯ ==========
    private static com.sun.javafx.sg.prism.NodePath[] ROOT_PATHS;
    protected static final java.util.concurrent.locks.ReentrantLock renderLock;
    protected int penWidth;
    protected int penHeight;
    protected int viewWidth;
    protected int viewHeight;
    protected final com.sun.javafx.tk.quantum.SceneState sceneState;
    protected com.sun.prism.Presentable presentable;
    protected com.sun.prism.ResourceFactory factory;
    protected boolean freshBackBuffer;
    private int width;
    private int height;
    private com.sun.javafx.sg.prism.NGNode root;
    private com.sun.javafx.sg.prism.NGNode overlayRoot;
    private com.sun.javafx.geom.Rectangle dirtyRect;
    private com.sun.javafx.geom.RectBounds clip;
    private com.sun.javafx.geom.RectBounds dirtyRegionTemp;
    private com.sun.javafx.geom.DirtyRegionPool dirtyRegionPool;
    private com.sun.javafx.geom.DirtyRegionContainer dirtyRegionContainer;
    private com.sun.javafx.geom.transform.Affine3D field148;
    private com.sun.javafx.geom.transform.Affine3D scaleTx;
    private com.sun.javafx.geom.transform.GeneralTransform3D viewProjTx;
    private com.sun.javafx.geom.transform.GeneralTransform3D projTx;
    private com.sun.prism.RTTexture sceneBuffer;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    protected ViewPainter(com.sun.javafx.tk.quantum.GlassScene arg0) {
        // Байткод инструкций: 71
        // Строковые константы: "Scene state is null"
        // Вызовы методов: java.lang.Object.<init>, com.sun.javafx.tk.quantum.GlassScene.getSceneState, java.lang.NullPointerException.<init>, com.sun.javafx.geom.transform.Affine3D.<init>, com.sun.javafx.geom.transform.GeneralTransform3D.<init> и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.ViewPainter.penWidth, com.sun.javafx.tk.quantum.ViewPainter.penHeight, com.sun.javafx.tk.quantum.ViewPainter.sceneState, com.sun.prism.impl.PrismSettings.dirtyOptsEnabled, com.sun.javafx.tk.quantum.ViewPainter.tx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void setRoot(com.sun.javafx.sg.prism.NGNode arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.tk.quantum.ViewPainter.root
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void setOverlayRoot(com.sun.javafx.sg.prism.NGNode arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.tk.quantum.ViewPainter.overlayRoot
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void adjustPerspective(com.sun.javafx.sg.prism.NGCamera arg0) {
        // Байткод инструкций: 52
        // Числовые константы: 2.0, 2.0, -1.0
        // Вызовы методов: java.lang.AssertionError.<init>, com.sun.javafx.geom.transform.Affine3D.setToScale, com.sun.javafx.geom.transform.Affine3D.translate, com.sun.javafx.geom.transform.GeneralTransform3D.mul, com.sun.javafx.sg.prism.NGCamera.getProjViewTx и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.ViewPainter.$assertionsDisabled, com.sun.prism.impl.PrismSettings.dirtyOptsEnabled, com.sun.javafx.tk.quantum.ViewPainter.scaleTx, com.sun.javafx.tk.quantum.ViewPainter.width, com.sun.javafx.tk.quantum.ViewPainter.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void paintImpl(com.sun.prism.Graphics arg0) {
        // Байткод инструкций: 690
        // Строковые константы: "Dirty Opts Computed", "Render Roots Discovered"
        // Числовые константы: 0.3, 0.3, 0.3, 0.3
        // Вызовы методов: com.sun.javafx.sg.prism.NGNode.renderForcedContent, com.sun.javafx.tk.quantum.ViewPainter.getPixelScaleFactorX, com.sun.javafx.tk.quantum.ViewPainter.getPixelScaleFactorY, com.sun.prism.Graphics.setPixelScaleFactors, com.sun.javafx.tk.quantum.SceneState.getScene и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.ViewPainter.width, com.sun.javafx.tk.quantum.ViewPainter.height, com.sun.javafx.tk.quantum.ViewPainter.root, com.sun.javafx.tk.quantum.ViewPainter.overlayRoot, com.sun.javafx.tk.quantum.ViewPainter.freshBackBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void paintOverdraw(com.sun.prism.Graphics arg0, com.sun.javafx.geom.Rectangle arg1) {
        // Байткод инструкций: 62
        // Вызовы методов: com.sun.prism.Graphics.getClipRectIndex, com.sun.javafx.sg.prism.NGNode.drawDirtyOpts, com.sun.prism.Image.fromIntArgbPreData, com.sun.prism.ResourceFactory.getCachedTexture, com.sun.prism.Graphics.drawTexture и другие...
        // Доступ к полям: com.sun.javafx.geom.Rectangle.width, com.sun.javafx.geom.Rectangle.height, com.sun.javafx.tk.quantum.ViewPainter.root, com.sun.javafx.geom.transform.BaseTransform.IDENTITY_TRANSFORM, com.sun.javafx.tk.quantum.ViewPainter.projTx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static com.sun.javafx.sg.prism.NodePath getRootPath(int arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.javafx.sg.prism.NodePath.<init>
        // Доступ к полям: com.sun.javafx.tk.quantum.ViewPainter.ROOT_PATHS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void disposePresentable() {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.prism.GraphicsResource.dispose
        // Доступ к полям: com.sun.javafx.tk.quantum.ViewPainter.presentable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean validateStageGraphics() {
        // Байткод инструкций: 37
        // Вызовы методов: com.sun.javafx.tk.quantum.SceneState.isValid, com.sun.javafx.tk.quantum.SceneState.getWidth, com.sun.javafx.tk.quantum.SceneState.getHeight, com.sun.javafx.tk.quantum.SceneState.isWindowVisible, com.sun.javafx.tk.quantum.SceneState.isWindowMinimized
        // Доступ к полям: com.sun.javafx.tk.quantum.ViewPainter.sceneState, com.sun.javafx.tk.quantum.ViewPainter.viewWidth, com.sun.javafx.tk.quantum.ViewPainter.width, com.sun.javafx.tk.quantum.ViewPainter.viewHeight, com.sun.javafx.tk.quantum.ViewPainter.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected float getPixelScaleFactorX() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.prism.Presentable.getPixelScaleFactorX
        // Доступ к полям: com.sun.javafx.tk.quantum.ViewPainter.presentable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    protected float getPixelScaleFactorY() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.prism.Presentable.getPixelScaleFactorY
        // Доступ к полям: com.sun.javafx.tk.quantum.ViewPainter.presentable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private void doPaint(com.sun.prism.Graphics arg0, com.sun.javafx.sg.prism.NodePath arg1) {
        // Байткод инструкций: 94
        // Строковые константы: "Painting"
        // Вызовы методов: com.sun.javafx.sg.prism.NodePath.isEmpty, com.sun.javafx.sg.prism.NGNode.clearDirtyTree, com.sun.javafx.sg.prism.NodePath.getCurrentNode, java.lang.AssertionError.<init>, com.sun.javafx.logging.PulseLogger.newPhase и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.ViewPainter.root, com.sun.javafx.tk.quantum.ViewPainter.$assertionsDisabled, com.sun.javafx.logging.PulseLogger.PULSE_LOGGING_ENABLED, com.sun.javafx.tk.quantum.ViewPainter.sceneState, com.sun.prism.paint.Paint$Type.COLOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
