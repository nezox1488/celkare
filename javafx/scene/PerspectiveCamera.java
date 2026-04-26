package javafx.scene;

// Декомпилировано с демаппингом из: javafx/scene/PerspectiveCamera.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class PerspectiveCamera extends javafx.scene.Camera {

    // ========== ПОЛЯ ==========
    private boolean fixedEyeAtCameraZero;
    private static final com.sun.javafx.geom.transform.Affine3D LOOK_AT_TX;
    private static final com.sun.javafx.geom.transform.Affine3D LOOK_AT_TX_FIXED_EYE;
    private javafx.beans.property.DoubleProperty fieldOfView;
    private javafx.beans.property.BooleanProperty verticalFieldOfView;

    // ========== МЕТОДЫ ==========

    public final void setFieldOfView(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.PerspectiveCamera.fieldOfViewProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getFieldOfView() {
        // Байткод инструкций: 11
        // Числовые константы: 30.0
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.PerspectiveCamera.fieldOfView
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty fieldOfViewProperty() {
        // Байткод инструкций: 16
        // Строковые константы: "fieldOfView"
        // Числовые константы: 30.0
        // Вызовы методов: javafx.scene.PerspectiveCamera$2.<init>
        // Доступ к полям: javafx.scene.PerspectiveCamera.fieldOfView
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setVerticalFieldOfView(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.PerspectiveCamera.verticalFieldOfViewProperty, javafx.beans.property.BooleanProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isVerticalFieldOfView() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.BooleanProperty.get
        // Доступ к полям: javafx.scene.PerspectiveCamera.verticalFieldOfView
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final javafx.beans.property.BooleanProperty verticalFieldOfViewProperty() {
        // Байткод инструкций: 16
        // Строковые константы: "verticalFieldOfView"
        // Вызовы методов: javafx.scene.PerspectiveCamera$3.<init>
        // Доступ к полям: javafx.scene.PerspectiveCamera.verticalFieldOfView
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public PerspectiveCamera() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.PerspectiveCamera.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PerspectiveCamera(boolean arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "System can't support Condition..."
        // Вызовы методов: javafx.scene.Camera.<init>, com.sun.javafx.scene.PerspectiveCameraHelper.initHelper, javafx.application.Platform.isSupported, java.lang.Class.getName, com.sun.javafx.logging.PlatformLogger.getLogger
        // Доступ к полям: javafx.scene.PerspectiveCamera.fixedEyeAtCameraZero, javafx.application.ConditionalFeature.SCENE3D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isFixedEyeAtCameraZero() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.PerspectiveCamera.fixedEyeAtCameraZero
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    final com.sun.javafx.geom.PickRay computePickRay(double arg0, double arg1, com.sun.javafx.geom.PickRay arg2) {
        // Байткод инструкций: 22
        // Вызовы методов: javafx.scene.PerspectiveCamera.getViewWidth, javafx.scene.PerspectiveCamera.getViewHeight, javafx.scene.PerspectiveCamera.getFieldOfView, java.lang.Math.toRadians, javafx.scene.PerspectiveCamera.isVerticalFieldOfView
        // Доступ к полям: javafx.scene.PerspectiveCamera.fixedEyeAtCameraZero
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    javafx.scene.Camera copy() {
        // Байткод инструкций: 20
        // Вызовы методов: javafx.scene.PerspectiveCamera.<init>, javafx.scene.PerspectiveCamera.getNearClip, javafx.scene.PerspectiveCamera.setNearClip, javafx.scene.PerspectiveCamera.getFarClip, javafx.scene.PerspectiveCamera.setFarClip
        // Доступ к полям: javafx.scene.PerspectiveCamera.fixedEyeAtCameraZero
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.sg.prism.NGNode doCreatePeer() {
        // Байткод инструкций: 23
        // Вызовы методов: com.sun.javafx.sg.prism.NGPerspectiveCamera.<init>, javafx.scene.PerspectiveCamera.getNearClip, com.sun.javafx.sg.prism.NGPerspectiveCamera.setNearClip, javafx.scene.PerspectiveCamera.getFarClip, com.sun.javafx.sg.prism.NGPerspectiveCamera.setFarClip
        // Доступ к полям: javafx.scene.PerspectiveCamera.fixedEyeAtCameraZero
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void doUpdatePeer() {
        // Байткод инструкций: 19
        // Вызовы методов: javafx.scene.PerspectiveCamera.getPeer, javafx.scene.PerspectiveCamera.isDirty, javafx.scene.PerspectiveCamera.isVerticalFieldOfView, com.sun.javafx.sg.prism.NGPerspectiveCamera.setVerticalFieldOfView, javafx.scene.PerspectiveCamera.getFieldOfView
        // Доступ к полям: com.sun.javafx.scene.DirtyBits.NODE_CAMERA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void computeProjectionTransform(com.sun.javafx.geom.transform.GeneralTransform3D arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: javafx.scene.PerspectiveCamera.isVerticalFieldOfView, javafx.scene.PerspectiveCamera.getFieldOfView, java.lang.Math.toRadians, javafx.scene.PerspectiveCamera.getViewWidth, javafx.scene.PerspectiveCamera.getViewHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void computeViewTransform(com.sun.javafx.geom.transform.Affine3D arg0) {
        // Байткод инструкций: 78
        // Числовые константы: 2.0, 2.0
        // Вызовы методов: javafx.scene.PerspectiveCamera.isFixedEyeAtCameraZero, com.sun.javafx.geom.transform.Affine3D.setTransform, javafx.scene.PerspectiveCamera.getViewWidth, javafx.scene.PerspectiveCamera.getViewHeight, javafx.scene.PerspectiveCamera.isVerticalFieldOfView и другие...
        // Доступ к полям: javafx.scene.PerspectiveCamera.LOOK_AT_TX_FIXED_EYE, javafx.scene.PerspectiveCamera.LOOK_AT_TX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.javafx.geom.Vec3d computePosition(com.sun.javafx.geom.Vec3d arg0) {
        // Байткод инструкций: 54
        // Числовые константы: 2.0, 2.0, 2.0
        // Вызовы методов: com.sun.javafx.geom.Vec3d.<init>, com.sun.javafx.geom.Vec3d.set, javafx.scene.PerspectiveCamera.getViewWidth, javafx.scene.PerspectiveCamera.getViewHeight, javafx.scene.PerspectiveCamera.isVerticalFieldOfView и другие...
        // Доступ к полям: javafx.scene.PerspectiveCamera.fixedEyeAtCameraZero
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
