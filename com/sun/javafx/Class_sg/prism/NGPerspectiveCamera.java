package com.sun.javafx.sg.prism;

// Декомпилировано с демаппингом из: com/sun/javafx/sg/prism/NGPerspectiveCamera.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class NGPerspectiveCamera extends com.sun.javafx.sg.prism.NGCamera {

    // ========== ПОЛЯ ==========
    private final boolean fixedEyeAtCameraZero;
    private double fovrad;
    private boolean verticalFieldOfView;

    // ========== МЕТОДЫ ==========

    public NGPerspectiveCamera(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.sg.prism.NGCamera.<init>
        // Доступ к полям: com.sun.javafx.sg.prism.NGPerspectiveCamera.fixedEyeAtCameraZero
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setFieldOfView(float arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Math.toRadians
        // Доступ к полям: com.sun.javafx.sg.prism.NGPerspectiveCamera.fovrad
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setVerticalFieldOfView(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.sg.prism.NGPerspectiveCamera.verticalFieldOfView
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.PickRay computePickRay(float arg0, float arg1, com.sun.javafx.geom.PickRay arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: com.sun.javafx.geom.PickRay.computePerspectivePickRay
        // Доступ к полям: com.sun.javafx.sg.prism.NGPerspectiveCamera.fixedEyeAtCameraZero, com.sun.javafx.sg.prism.NGPerspectiveCamera.viewWidth, com.sun.javafx.sg.prism.NGPerspectiveCamera.viewHeight, com.sun.javafx.sg.prism.NGPerspectiveCamera.fovrad, com.sun.javafx.sg.prism.NGPerspectiveCamera.verticalFieldOfView
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
