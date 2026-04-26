package javafx.scene;

// Декомпилировано с демаппингом из: javafx/scene/ParallelCamera.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class ParallelCamera extends javafx.scene.Camera {

    // ========== МЕТОДЫ ==========

    public ParallelCamera() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Camera.<init>, com.sun.javafx.scene.ParallelCameraHelper.initHelper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    javafx.scene.Camera copy() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.ParallelCamera.<init>, javafx.scene.ParallelCamera.getNearClip, javafx.scene.ParallelCamera.setNearClip, javafx.scene.ParallelCamera.getFarClip, javafx.scene.ParallelCamera.setFarClip
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.sg.prism.NGNode doCreatePeer() {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.javafx.sg.prism.NGParallelCamera.<init>, javafx.scene.ParallelCamera.getNearClip, com.sun.javafx.sg.prism.NGParallelCamera.setNearClip, javafx.scene.ParallelCamera.getFarClip, com.sun.javafx.sg.prism.NGParallelCamera.setFarClip
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final com.sun.javafx.geom.PickRay computePickRay(double arg0, double arg1, com.sun.javafx.geom.PickRay arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.ParallelCamera.getViewHeight, javafx.scene.ParallelCamera.getCameraTransform, javafx.scene.ParallelCamera.getNearClip, javafx.scene.ParallelCamera.getFarClip, com.sun.javafx.geom.PickRay.computeParallelPickRay
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void computeProjectionTransform(com.sun.javafx.geom.transform.GeneralTransform3D arg0) {
        // Байткод инструкций: 31
        // Числовые константы: 2.0, 2.0
        // Вызовы методов: javafx.scene.ParallelCamera.getViewWidth, javafx.scene.ParallelCamera.getViewHeight, com.sun.javafx.geom.transform.GeneralTransform3D.ortho
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void computeViewTransform(com.sun.javafx.geom.transform.Affine3D arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.geom.transform.Affine3D.setToIdentity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.javafx.geom.Vec3d computePosition(com.sun.javafx.geom.Vec3d arg0) {
        // Байткод инструкций: 31
        // Числовые константы: 2.0, 2.0, 15.0
        // Вызовы методов: com.sun.javafx.geom.Vec3d.<init>, javafx.scene.ParallelCamera.getViewWidth, javafx.scene.ParallelCamera.getViewHeight, java.lang.Math.toRadians, java.lang.Math.tan
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
