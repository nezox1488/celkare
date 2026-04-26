package com.sun.javafx.sg.prism;

// Декомпилировано с демаппингом из: com/sun/javafx/sg/prism/NGCamera.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class NGCamera extends com.sun.javafx.sg.prism.NGNode {

    // ========== ПОЛЯ ==========
    public static final com.sun.javafx.sg.prism.NGCamera INSTANCE;
    protected com.sun.javafx.geom.transform.Affine3D worldTransform;
    protected double viewWidth;
    protected double viewHeight;
    protected double zNear;
    protected double zFar;
    private com.sun.javafx.geom.Vec3d worldPosition;
    protected com.sun.javafx.geom.transform.GeneralTransform3D projViewTx;

    // ========== МЕТОДЫ ==========

    public NGCamera() {
        // Байткод инструкций: 30
        // Числовые константы: 0.1, 100.0
        // Вызовы методов: com.sun.javafx.sg.prism.NGNode.<init>, com.sun.javafx.geom.transform.Affine3D.<init>, com.sun.javafx.geom.Vec3d.<init>, com.sun.javafx.geom.transform.GeneralTransform3D.<init>
        // Доступ к полям: com.sun.javafx.sg.prism.NGCamera.worldTransform, com.sun.javafx.sg.prism.NGCamera.viewWidth, com.sun.javafx.sg.prism.NGCamera.viewHeight, com.sun.javafx.sg.prism.NGCamera.zNear, com.sun.javafx.sg.prism.NGCamera.zFar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doRender(com.sun.prism.Graphics arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void renderContent(com.sun.prism.Graphics arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean hasOverlappingContents() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setNearClip(float arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.sun.javafx.sg.prism.NGCamera.zNear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double getNearClip() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.sg.prism.NGCamera.zNear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public void setFarClip(float arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.sun.javafx.sg.prism.NGCamera.zFar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double getFarClip() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.sg.prism.NGCamera.zFar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public void setViewWidth(double arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.sg.prism.NGCamera.viewWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double getViewWidth() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.sg.prism.NGCamera.viewWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public void setViewHeight(double arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.sg.prism.NGCamera.viewHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double getViewHeight() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.sg.prism.NGCamera.viewHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public void setProjViewTransform(com.sun.javafx.geom.transform.GeneralTransform3D arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.geom.transform.GeneralTransform3D.set
        // Доступ к полям: com.sun.javafx.sg.prism.NGCamera.projViewTx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setPosition(com.sun.javafx.geom.Vec3d arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.geom.Vec3d.set
        // Доступ к полям: com.sun.javafx.sg.prism.NGCamera.worldPosition
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setWorldTransform(com.sun.javafx.geom.transform.Affine3D arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.geom.transform.Affine3D.setTransform
        // Доступ к полям: com.sun.javafx.sg.prism.NGCamera.worldTransform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.transform.GeneralTransform3D getProjViewTx(com.sun.javafx.geom.transform.GeneralTransform3D arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.javafx.geom.transform.GeneralTransform3D.<init>, com.sun.javafx.geom.transform.GeneralTransform3D.set
        // Доступ к полям: com.sun.javafx.sg.prism.NGCamera.projViewTx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Vec3d getPositionInWorld(com.sun.javafx.geom.Vec3d arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.javafx.geom.Vec3d.<init>, com.sun.javafx.geom.Vec3d.set
        // Доступ к полям: com.sun.javafx.sg.prism.NGCamera.worldPosition
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void release() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract com.sun.javafx.geom.PickRay computePickRay(float arg0, float arg1, com.sun.javafx.geom.PickRay arg2);

}
