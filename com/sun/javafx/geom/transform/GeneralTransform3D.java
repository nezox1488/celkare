package com.sun.javafx.geom.transform;

// Декомпилировано с демаппингом из: com/sun/javafx/geom/transform/GeneralTransform3D.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class GeneralTransform3D implements com.sun.javafx.geom.transform.CanTransformVec3d {

    // ========== ПОЛЯ ==========
    protected double[] mat;
    private boolean identity;
    private com.sun.javafx.geom.Vec3d tempV3d;
    private static final double EPSILON_ABSOLUTE = 1.0E-5;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public GeneralTransform3D() {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Object.<init>, com.sun.javafx.geom.transform.GeneralTransform3D.setIdentity
        // Доступ к полям: com.sun.javafx.geom.transform.GeneralTransform3D.mat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isAffine() {
        // Байткод инструкций: 32
        // Вызовы методов: com.sun.javafx.geom.transform.GeneralTransform3D.isInfOrNaN, com.sun.javafx.geom.transform.GeneralTransform3D.almostZero, com.sun.javafx.geom.transform.GeneralTransform3D.almostOne
        // Доступ к полям: com.sun.javafx.geom.transform.GeneralTransform3D.mat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.javafx.geom.transform.GeneralTransform3D set(com.sun.javafx.geom.transform.GeneralTransform3D arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.System.arraycopy, com.sun.javafx.geom.transform.GeneralTransform3D.updateState
        // Доступ к полям: com.sun.javafx.geom.transform.GeneralTransform3D.mat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.transform.GeneralTransform3D set(double[] arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.System.arraycopy, com.sun.javafx.geom.transform.GeneralTransform3D.updateState
        // Доступ к полям: com.sun.javafx.geom.transform.GeneralTransform3D.mat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double[] get(double[] arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.System.arraycopy
        // Доступ к полям: com.sun.javafx.geom.transform.GeneralTransform3D.mat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double get(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: com.sun.javafx.geom.transform.GeneralTransform3D.$assertionsDisabled, com.sun.javafx.geom.transform.GeneralTransform3D.mat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public com.sun.javafx.geom.BaseBounds transform(com.sun.javafx.geom.BaseBounds arg0, com.sun.javafx.geom.BaseBounds arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.javafx.geom.Vec3d.<init>, com.sun.javafx.geom.transform.TransformHelper.general3dBoundsTransform
        // Доступ к полям: com.sun.javafx.geom.transform.GeneralTransform3D.tempV3d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Point2D transform(com.sun.javafx.geom.Point2D arg0, com.sun.javafx.geom.Point2D arg1) {
        // Байткод инструкций: 105
        // Вызовы методов: com.sun.javafx.geom.Point2D.<init> и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.GeneralTransform3D.mat, com.sun.javafx.geom.Point2D.x, com.sun.javafx.geom.Point2D.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Vec3d transform(com.sun.javafx.geom.Vec3d arg0, com.sun.javafx.geom.Vec3d arg1) {
        // Байткод инструкций: 155
        // Вызовы методов: com.sun.javafx.geom.Vec3d.<init> и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.GeneralTransform3D.mat, com.sun.javafx.geom.Vec3d.x, com.sun.javafx.geom.Vec3d.y, com.sun.javafx.geom.Vec3d.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Vec3d transform(com.sun.javafx.geom.Vec3d arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.geom.transform.GeneralTransform3D.transform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Vec3f transformNormal(com.sun.javafx.geom.Vec3f arg0, com.sun.javafx.geom.Vec3f arg1) {
        // Байткод инструкций: 100
        // Вызовы методов: com.sun.javafx.geom.Vec3f.<init> и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.GeneralTransform3D.mat, com.sun.javafx.geom.Vec3f.x, com.sun.javafx.geom.Vec3f.y, com.sun.javafx.geom.Vec3f.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Vec3f transformNormal(com.sun.javafx.geom.Vec3f arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.geom.transform.GeneralTransform3D.transformNormal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.transform.GeneralTransform3D perspective(boolean arg0, double arg1, double arg2, double arg3, double arg4) {
        // Байткод инструкций: 127
        // Числовые константы: 0.5, -2.0, -1.0
        // Вызовы методов: java.lang.Math.sin, java.lang.Math.cos, com.sun.javafx.geom.transform.GeneralTransform3D.updateState и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.GeneralTransform3D.mat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.transform.GeneralTransform3D ortho(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5) {
        // Байткод инструкций: 122
        // Числовые константы: 2.0, 2.0, 2.0
        // Вызовы методов: com.sun.javafx.geom.transform.GeneralTransform3D.updateState и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.GeneralTransform3D.mat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double computeClipZCoord() {
        // Байткод инструкций: 26
        // Доступ к полям: com.sun.javafx.geom.transform.GeneralTransform3D.mat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double determinant() {
        // Байткод инструкций: 320
        // Доступ к полям: com.sun.javafx.geom.transform.GeneralTransform3D.mat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public com.sun.javafx.geom.transform.GeneralTransform3D invert() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.geom.transform.GeneralTransform3D.invert
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.geom.transform.GeneralTransform3D invert(com.sun.javafx.geom.transform.GeneralTransform3D arg0) {
        // Байткод инструкций: 112
        // Вызовы методов: java.lang.System.arraycopy, com.sun.javafx.geom.transform.GeneralTransform3D.luDecomposition, com.sun.javafx.geom.transform.SingularMatrixException.<init>, com.sun.javafx.geom.transform.GeneralTransform3D.luBacksubstitution, com.sun.javafx.geom.transform.GeneralTransform3D.updateState и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.GeneralTransform3D.mat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean luDecomposition(double[] arg0, int[] arg1) {
        // Байткод инструкций: 309
        // Вызовы методов: java.lang.Math.abs и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static void luBacksubstitution(double[] arg0, int[] arg1, double[] arg2) {
        // Байткод инструкций: 239
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.transform.GeneralTransform3D mul(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 496
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.isIdentity, com.sun.javafx.geom.transform.BaseTransform.getMxx, com.sun.javafx.geom.transform.BaseTransform.getMxy, com.sun.javafx.geom.transform.BaseTransform.getMxz, com.sun.javafx.geom.transform.BaseTransform.getMxt и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.GeneralTransform3D.mat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.transform.GeneralTransform3D scale(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 126
        // Вызовы методов: com.sun.javafx.geom.transform.GeneralTransform3D.updateState и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.GeneralTransform3D.mat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.transform.GeneralTransform3D mul(com.sun.javafx.geom.transform.GeneralTransform3D arg0) {
        // Байткод инструкций: 1274
        // Вызовы методов: com.sun.javafx.geom.transform.GeneralTransform3D.isIdentity, com.sun.javafx.geom.transform.GeneralTransform3D.isAffine, com.sun.javafx.geom.transform.GeneralTransform3D.updateState и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.GeneralTransform3D.mat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.transform.GeneralTransform3D setIdentity() {
        // Байткод инструкций: 85
        // Доступ к полям: com.sun.javafx.geom.transform.GeneralTransform3D.mat, com.sun.javafx.geom.transform.GeneralTransform3D.identity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isIdentity() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.geom.transform.GeneralTransform3D.identity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void updateState() {
        // Байткод инструкций: 120
        // Доступ к полям: com.sun.javafx.geom.transform.GeneralTransform3D.mat, com.sun.javafx.geom.transform.GeneralTransform3D.identity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean isInfOrNaN() {
        // Байткод инструкций: 30
        // Доступ к полям: com.sun.javafx.geom.transform.GeneralTransform3D.mat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean almostZero(double arg0) {
        // Байткод инструкций: 14
        // Числовые константы: 1.0E-5, -1.0E-5
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean almostOne(double arg0) {
        // Байткод инструкций: 14
        // Числовые константы: 1.00001, 0.99999
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.javafx.geom.transform.GeneralTransform3D copy() {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.javafx.geom.transform.GeneralTransform3D.<init>, com.sun.javafx.geom.transform.GeneralTransform3D.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 66
        // Доступ к полям: com.sun.javafx.geom.transform.GeneralTransform3D.mat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
