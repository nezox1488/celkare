package javafx.scene;

// Декомпилировано с демаппингом из: javafx/scene/SubScene.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class SubScene extends javafx.scene.Node {

    // ========== ПОЛЯ ==========
    private static boolean is3DSupported;
    private final javafx.scene.SceneAntialiasing antiAliasing;
    private final boolean depthBuffer;
    private javafx.beans.property.ObjectProperty root;
    private javafx.beans.property.ObjectProperty camera;
    private javafx.scene.Camera defaultCamera;
    private javafx.beans.property.DoubleProperty width;
    private javafx.beans.property.DoubleProperty height;
    private javafx.beans.property.ObjectProperty fill;
    private javafx.beans.property.ObjectProperty userAgentStylesheet;
    boolean dirtyLayout;
    private boolean dirtyNodes;
    private com.sun.javafx.scene.traversal.TopMostTraversalEngine traversalEngine;
    private int dirtyBits;
    private java.util.List lights;

    // ========== МЕТОДЫ ==========

    public SubScene(javafx.scene.Parent arg0, double arg1, double arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.scene.SubScene.<init>
        // Доступ к полям: javafx.scene.SceneAntialiasing.DISABLED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SubScene(javafx.scene.Parent arg0, double arg1, double arg2, boolean arg3, javafx.scene.SceneAntialiasing arg4) {
        // Байткод инструкций: 82
        // Строковые константы: "System can't support Condition...", "System can't support antiAlias..."
        // Вызовы методов: javafx.scene.Node.<init>, com.sun.javafx.scene.SubSceneHelper.initHelper, com.sun.javafx.scene.traversal.SubSceneTraversalEngine.<init>, java.util.ArrayList.<init>, javafx.scene.SubScene.setRoot и другие...
        // Доступ к полям: javafx.scene.SubScene.userAgentStylesheet, javafx.scene.SubScene.dirtyLayout, javafx.scene.SubScene.dirtyNodes, javafx.scene.SubScene.traversalEngine, javafx.scene.SubScene.dirtyBits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.SceneAntialiasing getAntiAliasing() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.SubScene.antiAliasing
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean isDepthBuffer() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.SubScene.depthBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean isDepthBufferInternal() {
        // Байткод инструкций: 9
        // Доступ к полям: javafx.scene.SubScene.is3DSupported, javafx.scene.SubScene.depthBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final void setRoot(javafx.scene.Parent arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.SubScene.rootProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.Parent getRoot() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.SubScene.root
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty rootProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.SubScene$2.<init>
        // Доступ к полям: javafx.scene.SubScene.root
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setCamera(javafx.scene.Camera arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.SubScene.cameraProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.Camera getCamera() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.SubScene.camera
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty cameraProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.SubScene$3.<init>
        // Доступ к полям: javafx.scene.SubScene.camera
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    javafx.scene.Camera getEffectiveCamera() {
        // Байткод инструкций: 40
        // Вызовы методов: javafx.scene.SubScene.getCamera, javafx.scene.ParallelCamera.<init>, javafx.scene.Camera.setOwnerSubScene, javafx.scene.SubScene.getWidth, javafx.scene.Camera.setViewWidth
        // Доступ к полям: javafx.scene.SubScene.is3DSupported, javafx.scene.SubScene.defaultCamera
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final void markContentDirty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.SubScene.markDirty
        // Доступ к полям: javafx.scene.SubScene$SubSceneDirtyBits.CONTENT_DIRTY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setWidth(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.SubScene.widthProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getWidth() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.SubScene.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty widthProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.SubScene$4.<init>
        // Доступ к полям: javafx.scene.SubScene.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setHeight(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.SubScene.heightProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getHeight() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.SubScene.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty heightProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.SubScene$5.<init>
        // Доступ к полям: javafx.scene.SubScene.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setFill(javafx.scene.paint.Paint arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.SubScene.fillProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.paint.Paint getFill() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.SubScene.fill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty fillProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.SubScene$6.<init>
        // Доступ к полям: javafx.scene.SubScene.fill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void doUpdatePeer() {
        // Байткод инструкций: 105
        // Вызовы методов: javafx.scene.SubScene.isDirty, javafx.scene.SubScene.getPeer, javafx.scene.SubScene.getEffectiveCamera, javafx.scene.Camera.getSubScene, javafx.scene.Camera.syncPeer и другие...
        // Доступ к полям: javafx.scene.SubScene.dirtyNodes, javafx.scene.SubScene$SubSceneDirtyBits.CONTENT_DIRTY, javafx.scene.SubScene$SubSceneDirtyBits.FILL_DIRTY, javafx.scene.SubScene$SubSceneDirtyBits.SIZE_DIRTY, javafx.scene.SubScene$SubSceneDirtyBits.CAMERA_DIRTY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void nodeResolvedOrientationChanged() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.SubScene.getRoot, javafx.scene.Parent.parentResolvedOrientationInvalidated
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void doProcessCSS() {
        // Байткод инструкций: 23
        // Вызовы методов: javafx.scene.SubScene.getRoot, com.sun.javafx.scene.SubSceneHelper.superProcessCSS, javafx.scene.Parent.processCSS
        // Доступ к полям: javafx.scene.SubScene.cssFlag, com.sun.javafx.scene.CssFlags.CLEAN, javafx.scene.Parent.cssFlag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void processCSS() {
        // Байткод инструкций: 21
        // Вызовы методов: javafx.scene.SubScene.getRoot, javafx.scene.Parent.isDirty, javafx.scene.Parent.clearDirty, javafx.scene.Node.processCSS
        // Доступ к полям: com.sun.javafx.scene.DirtyBits.NODE_CSS, javafx.scene.SubScene.cssFlag, com.sun.javafx.scene.CssFlags.CLEAN, com.sun.javafx.scene.CssFlags.UPDATE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.beans.property.ObjectProperty userAgentStylesheetProperty() {
        // Байткод инструкций: 16
        // Строковые константы: "userAgentStylesheet"
        // Вызовы методов: javafx.scene.SubScene$7.<init>
        // Доступ к полям: javafx.scene.SubScene.userAgentStylesheet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.String getUserAgentStylesheet() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.SubScene.userAgentStylesheet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setUserAgentStylesheet(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.SubScene.userAgentStylesheetProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void updateBounds() {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.Node.updateBounds, javafx.scene.SubScene.getRoot, javafx.scene.Parent.updateBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.sun.javafx.sg.prism.NGNode doCreatePeer() {
        // Байткод инструкций: 38
        // Вызовы методов: com.sun.javafx.sg.prism.NGSubScene.<init>, com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.isMSAASupported
        // Доступ к полям: javafx.scene.SubScene.is3DSupported, javafx.scene.SubScene.antiAliasing, javafx.scene.SceneAntialiasing.DISABLED, javafx.scene.SubScene.depthBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.geom.BaseBounds doComputeGeomBounds(com.sun.javafx.geom.BaseBounds arg0, com.sun.javafx.geom.transform.BaseTransform arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: javafx.beans.property.DoubleProperty.get, java.lang.Math.ceil, com.sun.javafx.geom.BaseBounds.deriveWithNewBounds, com.sun.javafx.geom.transform.BaseTransform.transform
        // Доступ к полям: javafx.scene.SubScene.width, javafx.scene.SubScene.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void setDirtyLayout(javafx.scene.Parent arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: javafx.scene.Parent.getSubScene, javafx.scene.SubScene.getScene, javafx.scene.SubScene.markDirtyLayoutBranch, javafx.scene.SubScene.markDirty
        // Доступ к полям: javafx.scene.SubScene.dirtyLayout, javafx.scene.SubScene$SubSceneDirtyBits.CONTENT_DIRTY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setDirty(javafx.scene.Node arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: javafx.scene.Node.getSubScene, javafx.scene.SubScene.getScene, javafx.scene.SubScene.markDirty
        // Доступ к полям: javafx.scene.SubScene.dirtyNodes, javafx.scene.SubScene$SubSceneDirtyBits.CONTENT_DIRTY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void layoutPass() {
        // Байткод инструкций: 16
        // Вызовы методов: javafx.scene.SubScene.getRoot, javafx.scene.Parent.layout
        // Доступ к полям: javafx.scene.SubScene.dirtyLayout
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean traverse(javafx.scene.Node arg0, com.sun.javafx.scene.traversal.Direction arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.javafx.scene.traversal.TopMostTraversalEngine.trav
        // Доступ к полям: javafx.scene.SubScene.traversalEngine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void clearDirtyBits() {
        // Байткод инструкций: 4
        // Доступ к полям: javafx.scene.SubScene.dirtyBits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean isDirty() {
        // Байткод инструкций: 9
        // Доступ к полям: javafx.scene.SubScene.dirtyBits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void setDirty(javafx.scene.SubScene$SubSceneDirtyBits arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.scene.SubScene$SubSceneDirtyBits.getMask
        // Доступ к полям: javafx.scene.SubScene.dirtyBits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean isDirty(javafx.scene.SubScene$SubSceneDirtyBits arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.SubScene$SubSceneDirtyBits.getMask
        // Доступ к полям: javafx.scene.SubScene.dirtyBits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void markDirty(javafx.scene.SubScene$SubSceneDirtyBits arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.SubScene.isDirty, com.sun.javafx.scene.NodeHelper.markDirty, javafx.scene.SubScene.setDirty
        // Доступ к полям: com.sun.javafx.scene.DirtyBits.NODE_CONTENTS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean doComputeContains(double arg0, double arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.SubScene.subSceneComputeContains, javafx.scene.SubScene.getRoot, com.sun.javafx.scene.NodeHelper.computeContains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean subSceneComputeContains(double arg0, double arg1) {
        // Байткод инструкций: 31
        // Вызовы методов: javafx.scene.SubScene.getWidth, javafx.scene.SubScene.getHeight, javafx.scene.SubScene.getFill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private javafx.scene.input.PickResult pickRootSG(double arg0, double arg1) {
        // Байткод инструкций: 50
        // Вызовы методов: javafx.scene.SubScene.getWidth, javafx.scene.SubScene.getHeight, com.sun.javafx.scene.input.PickResultChooser.<init>, javafx.scene.SubScene.getEffectiveCamera, com.sun.javafx.geom.PickRay.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void doPickNodeLocal(com.sun.javafx.geom.PickRay arg0, com.sun.javafx.scene.input.PickResultChooser arg1) {
        // Байткод инструкций: 51
        // Вызовы методов: javafx.scene.SubScene.intersectsBounds, java.lang.Double.isNaN, com.sun.javafx.scene.input.PickResultChooser.isCloser, com.sun.javafx.scene.input.PickResultChooser.computePoint, javafx.geometry.Point3D.getX и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void addLight(javafx.scene.LightBase arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.List.contains, javafx.scene.SubScene.markDirty, java.util.List.add
        // Доступ к полям: javafx.scene.SubScene.lights, javafx.scene.SubScene$SubSceneDirtyBits.LIGHTS_DIRTY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void removeLight(javafx.scene.LightBase arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.List.remove, javafx.scene.SubScene.markDirty
        // Доступ к полям: javafx.scene.SubScene.lights, javafx.scene.SubScene$SubSceneDirtyBits.LIGHTS_DIRTY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean syncLights() {
        // Байткод инструкций: 92
        // Вызовы методов: javafx.scene.SubScene.isDirty, javafx.scene.SubScene.getPeer, com.sun.javafx.sg.prism.NGSubScene.getLights, java.util.List.isEmpty, com.sun.javafx.sg.prism.NGSubScene.setLights и другие...
        // Доступ к полям: javafx.scene.SubScene$SubSceneDirtyBits.LIGHTS_DIRTY, javafx.scene.SubScene.lights
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
