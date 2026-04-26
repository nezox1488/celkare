package javafx.scene;

// Декомпилировано с демаппингом из: javafx/scene/Camera.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class Camera extends javafx.scene.Node {

    // ========== ПОЛЯ ==========
    private com.sun.javafx.geom.transform.Affine3D localToSceneTx;
    private double farClipInScene;
    private double nearClipInScene;
    private javafx.scene.Scene ownerScene;
    private javafx.scene.SubScene ownerSubScene;
    private com.sun.javafx.geom.transform.GeneralTransform3D projViewTx;
    private com.sun.javafx.geom.transform.GeneralTransform3D projTx;
    private com.sun.javafx.geom.transform.Affine3D viewTx;
    private double viewWidth;
    private double viewHeight;
    private com.sun.javafx.geom.Vec3d position;
    private boolean clipInSceneValid;
    private boolean projViewTxValid;
    private boolean localToSceneValid;
    private boolean sceneToLocalValid;
    private com.sun.javafx.geom.transform.Affine3D sceneToLocalTx;
    private javafx.beans.property.DoubleProperty nearClip;
    private javafx.beans.property.DoubleProperty farClip;

    // ========== МЕТОДЫ ==========

    protected Camera() {
        // Байткод инструкций: 70
        // Вызовы методов: javafx.scene.Node.<init>, com.sun.javafx.geom.transform.Affine3D.<init>, com.sun.javafx.scene.CameraHelper.initHelper, com.sun.javafx.geom.transform.GeneralTransform3D.<init>, com.sun.javafx.geom.Vec3d.<init> и другие...
        // Доступ к полям: javafx.scene.Camera.localToSceneTx, javafx.scene.Camera.ownerScene, javafx.scene.Camera.ownerSubScene, javafx.scene.Camera.projViewTx, javafx.scene.Camera.projTx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    double getFarClipInScene() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Camera.updateClipPlane
        // Доступ к полям: javafx.scene.Camera.farClipInScene
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    double getNearClipInScene() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Camera.updateClipPlane
        // Доступ к полям: javafx.scene.Camera.nearClipInScene
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private void updateClipPlane() {
        // Байткод инструкций: 29
        // Вызовы методов: javafx.scene.Camera.getLocalToSceneTransform, javafx.scene.Camera.getNearClip, javafx.scene.transform.Transform.transform, javafx.geometry.Point3D.getZ, javafx.scene.Camera.getFarClip
        // Доступ к полям: javafx.scene.Camera.clipInSceneValid, javafx.scene.Camera.nearClipInScene, javafx.scene.Camera.farClipInScene
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.javafx.geom.transform.Affine3D getSceneToLocalTransform() {
        // Байткод инструкций: 35
        // Строковые константы: "getSceneToLocalTransform"
        // Вызовы методов: javafx.scene.Camera.getCameraTransform, com.sun.javafx.geom.transform.Affine3D.setTransform, com.sun.javafx.geom.transform.Affine3D.invert, java.lang.Class.getName, com.sun.javafx.logging.PlatformLogger.getLogger
        // Доступ к полям: javafx.scene.Camera.sceneToLocalValid, javafx.scene.Camera.sceneToLocalTx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setNearClip(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Camera.nearClipProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getNearClip() {
        // Байткод инструкций: 11
        // Числовые константы: 0.1
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.Camera.nearClip
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty nearClipProperty() {
        // Байткод инструкций: 16
        // Строковые константы: "nearClip"
        // Числовые константы: 0.1
        // Вызовы методов: javafx.scene.Camera$2.<init>
        // Доступ к полям: javafx.scene.Camera.nearClip
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setFarClip(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Camera.farClipProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getFarClip() {
        // Байткод инструкций: 11
        // Числовые константы: 100.0
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.Camera.farClip
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty farClipProperty() {
        // Байткод инструкций: 16
        // Строковые константы: "farClip"
        // Числовые константы: 100.0
        // Вызовы методов: javafx.scene.Camera$3.<init>
        // Доступ к полям: javafx.scene.Camera.farClip
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    javafx.scene.Camera copy() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void doUpdatePeer() {
        // Байткод инструкций: 63
        // Вызовы методов: javafx.scene.Camera.getPeer, com.sun.javafx.scene.NodeHelper.isDirtyEmpty, javafx.scene.Camera.isDirty, javafx.scene.Camera.getNearClip, com.sun.javafx.sg.prism.NGCamera.setNearClip и другие...
        // Доступ к полям: com.sun.javafx.scene.DirtyBits.NODE_CAMERA, com.sun.javafx.scene.DirtyBits.NODE_CAMERA_TRANSFORM, javafx.scene.Camera.position
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setViewWidth(double arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.scene.NodeHelper.markDirty
        // Доступ к полям: javafx.scene.Camera.viewWidth, com.sun.javafx.scene.DirtyBits.NODE_CAMERA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    double getViewWidth() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.Camera.viewWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    void setViewHeight(double arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.scene.NodeHelper.markDirty
        // Доступ к полям: javafx.scene.Camera.viewHeight, com.sun.javafx.scene.DirtyBits.NODE_CAMERA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    double getViewHeight() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.Camera.viewHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    void setOwnerScene(javafx.scene.Scene arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, javafx.scene.Camera.markOwnerDirty
        // Доступ к полям: javafx.scene.Camera.ownerScene, javafx.scene.Camera.ownerSubScene
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setOwnerSubScene(javafx.scene.SubScene arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, javafx.scene.Camera.markOwnerDirty
        // Доступ к полям: javafx.scene.Camera.ownerSubScene, javafx.scene.Camera.ownerScene
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void doMarkDirty(com.sun.javafx.scene.DirtyBits arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: javafx.scene.Camera.markOwnerDirty
        // Доступ к полям: com.sun.javafx.scene.DirtyBits.NODE_CAMERA_TRANSFORM, javafx.scene.Camera.localToSceneValid, javafx.scene.Camera.sceneToLocalValid, javafx.scene.Camera.clipInSceneValid, javafx.scene.Camera.projViewTxValid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void markOwnerDirty() {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.scene.Scene.markCameraDirty, javafx.scene.SubScene.markContentDirty
        // Доступ к полям: javafx.scene.Camera.ownerScene, javafx.scene.Camera.ownerSubScene
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.javafx.geom.transform.Affine3D getCameraTransform() {
        // Байткод инструкций: 18
        // Вызовы методов: com.sun.javafx.geom.transform.Affine3D.setToIdentity, javafx.scene.Camera.getLocalToSceneTransform, com.sun.javafx.scene.transform.TransformHelper.apply
        // Доступ к полям: javafx.scene.Camera.localToSceneValid, javafx.scene.Camera.localToSceneTx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    abstract void computeProjectionTransform(com.sun.javafx.geom.transform.GeneralTransform3D arg0);

    abstract void computeViewTransform(com.sun.javafx.geom.transform.Affine3D arg0);

    com.sun.javafx.geom.transform.GeneralTransform3D getProjViewTransform() {
        // Байткод инструкций: 36
        // Вызовы методов: javafx.scene.Camera.computeProjectionTransform, javafx.scene.Camera.computeViewTransform, com.sun.javafx.geom.transform.GeneralTransform3D.set, com.sun.javafx.geom.transform.GeneralTransform3D.mul, javafx.scene.Camera.getSceneToLocalTransform
        // Доступ к полям: javafx.scene.Camera.projViewTxValid, javafx.scene.Camera.projTx, javafx.scene.Camera.viewTx, javafx.scene.Camera.projViewTx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.geometry.Point2D project(javafx.geometry.Point3D arg0) {
        // Байткод инструкций: 39
        // Числовые константы: 2.0, 2.0
        // Вызовы методов: javafx.scene.Camera.getProjViewTransform, javafx.geometry.Point3D.getX, javafx.geometry.Point3D.getY, javafx.geometry.Point3D.getZ, com.sun.javafx.geom.Vec3d.<init>
        // Доступ к полям: com.sun.javafx.geom.Vec3d.x, com.sun.javafx.geom.Vec3d.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.geometry.Point2D pickNodeXYPlane(javafx.scene.Node arg0, double arg1, double arg2) {
        // Байткод инструкций: 70
        // Вызовы методов: javafx.scene.Camera.computePickRay, com.sun.javafx.geom.transform.Affine3D.<init>, javafx.scene.Node.getLocalToSceneTransform, com.sun.javafx.scene.transform.TransformHelper.apply, com.sun.javafx.geom.PickRay.getOriginNoClone и другие...
        // Доступ к полям: com.sun.javafx.geom.Vec3d.z, com.sun.javafx.geom.Vec3d.x, com.sun.javafx.geom.Vec3d.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    javafx.geometry.Point3D pickProjectPlane(double arg0, double arg1) {
        // Байткод инструкций: 26
        // Вызовы методов: javafx.scene.Camera.computePickRay, com.sun.javafx.geom.Vec3d.<init>, com.sun.javafx.geom.PickRay.getOriginNoClone, com.sun.javafx.geom.PickRay.getDirectionNoClone, com.sun.javafx.geom.Vec3d.add
        // Доступ к полям: com.sun.javafx.geom.Vec3d.x, com.sun.javafx.geom.Vec3d.y, com.sun.javafx.geom.Vec3d.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    abstract com.sun.javafx.geom.PickRay computePickRay(double arg0, double arg1, com.sun.javafx.geom.PickRay arg2);

    abstract com.sun.javafx.geom.Vec3d computePosition(com.sun.javafx.geom.Vec3d arg0);

    private com.sun.javafx.geom.BaseBounds doComputeGeomBounds(com.sun.javafx.geom.BaseBounds arg0, com.sun.javafx.geom.transform.BaseTransform arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.javafx.geom.BoxBounds.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean doComputeContains(double arg0, double arg1) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void lambda$new$0(javafx.beans.Observable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.scene.NodeHelper.markDirty
        // Доступ к полям: com.sun.javafx.scene.DirtyBits.NODE_CAMERA_TRANSFORM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
