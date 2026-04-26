package com.sun.javafx.scene;

// Декомпилировано с демаппингом из: com/sun/javafx/scene/CameraHelper.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class CameraHelper extends com.sun.javafx.scene.NodeHelper {

    // ========== ПОЛЯ ==========
    private static final com.sun.javafx.scene.CameraHelper theInstance;
    private static com.sun.javafx.scene.CameraHelper$CameraAccessor cameraAccessor;

    // ========== МЕТОДЫ ==========

    public CameraHelper() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.scene.NodeHelper.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static com.sun.javafx.scene.CameraHelper getInstance() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.javafx.scene.CameraHelper.theInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void initHelper(javafx.scene.Camera arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.scene.CameraHelper.getInstance, com.sun.javafx.scene.CameraHelper.setHelper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected com.sun.javafx.sg.prism.NGNode createPeerImpl(javafx.scene.Node arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "Applications should not extend..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void updatePeerImpl(javafx.scene.Node arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.scene.NodeHelper.updatePeerImpl, com.sun.javafx.scene.CameraHelper$CameraAccessor.doUpdatePeer
        // Доступ к полям: com.sun.javafx.scene.CameraHelper.cameraAccessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void markDirtyImpl(javafx.scene.Node arg0, com.sun.javafx.scene.DirtyBits arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.javafx.scene.NodeHelper.markDirtyImpl, com.sun.javafx.scene.CameraHelper$CameraAccessor.doMarkDirty
        // Доступ к полям: com.sun.javafx.scene.CameraHelper.cameraAccessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected com.sun.javafx.geom.BaseBounds computeGeomBoundsImpl(javafx.scene.Node arg0, com.sun.javafx.geom.BaseBounds arg1, com.sun.javafx.geom.transform.BaseTransform arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.scene.CameraHelper$CameraAccessor.doComputeGeomBounds
        // Доступ к полям: com.sun.javafx.scene.CameraHelper.cameraAccessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean computeContainsImpl(javafx.scene.Node arg0, double arg1, double arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.scene.CameraHelper$CameraAccessor.doComputeContains
        // Доступ к полям: com.sun.javafx.scene.CameraHelper.cameraAccessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static javafx.geometry.Point2D project(javafx.scene.Camera arg0, javafx.geometry.Point3D arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.scene.CameraHelper$CameraAccessor.project
        // Доступ к полям: com.sun.javafx.scene.CameraHelper.cameraAccessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.geometry.Point2D pickNodeXYPlane(javafx.scene.Camera arg0, javafx.scene.Node arg1, double arg2, double arg3) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.scene.CameraHelper$CameraAccessor.pickNodeXYPlane
        // Доступ к полям: com.sun.javafx.scene.CameraHelper.cameraAccessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.geometry.Point3D pickProjectPlane(javafx.scene.Camera arg0, double arg1, double arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.scene.CameraHelper$CameraAccessor.pickProjectPlane
        // Доступ к полям: com.sun.javafx.scene.CameraHelper.cameraAccessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void setCameraAccessor(com.sun.javafx.scene.CameraHelper$CameraAccessor arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // Доступ к полям: com.sun.javafx.scene.CameraHelper.cameraAccessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
