package com.sun.javafx.geom.transform;

// Декомпилировано с демаппингом из: com/sun/javafx/geom/transform/BaseTransform.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class BaseTransform implements com.sun.javafx.geom.transform.CanTransformVec3d {

    // ========== ПОЛЯ ==========
    public static final com.sun.javafx.geom.transform.BaseTransform IDENTITY_TRANSFORM;
    protected static final int TYPE_UNKNOWN = -1;
    public static final int TYPE_IDENTITY = 0;
    public static final int TYPE_TRANSLATION = 1;
    public static final int TYPE_UNIFORM_SCALE = 2;
    public static final int TYPE_GENERAL_SCALE = 4;
    public static final int TYPE_MASK_SCALE = 6;
    public static final int TYPE_FLIP = 64;
    public static final int TYPE_QUADRANT_ROTATION = 8;
    public static final int TYPE_GENERAL_ROTATION = 16;
    public static final int TYPE_MASK_ROTATION = 24;
    public static final int TYPE_GENERAL_TRANSFORM = 32;
    public static final int TYPE_AFFINE2D_MASK = 127;
    public static final int TYPE_AFFINE_3D = 128;
    static final double EPSILON_ABSOLUTE = 1.0E-5;

    // ========== МЕТОДЫ ==========

    public BaseTransform() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void degreeError(com.sun.javafx.geom.transform.BaseTransform$Degree arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.InternalError.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.sun.javafx.geom.transform.BaseTransform getInstance(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.isIdentity, com.sun.javafx.geom.transform.BaseTransform.isTranslateOrIdentity, com.sun.javafx.geom.transform.Translate2D.<init>, com.sun.javafx.geom.transform.BaseTransform.is2D, com.sun.javafx.geom.transform.Affine2D.<init>
        // Доступ к полям: com.sun.javafx.geom.transform.BaseTransform.IDENTITY_TRANSFORM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.javafx.geom.transform.BaseTransform getInstance(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7, double arg8, double arg9, double arg10, double arg11) {
        // Байткод инструкций: 49
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.getInstance, com.sun.javafx.geom.transform.Affine3D.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.javafx.geom.transform.BaseTransform getInstance(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5) {
        // Байткод инструкций: 31
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.getTranslateInstance, com.sun.javafx.geom.transform.Affine2D.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.javafx.geom.transform.BaseTransform getTranslateInstance(double arg0, double arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.javafx.geom.transform.Translate2D.<init>
        // Доступ к полям: com.sun.javafx.geom.transform.BaseTransform.IDENTITY_TRANSFORM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.javafx.geom.transform.BaseTransform getScaleInstance(double arg0, double arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.javafx.geom.transform.BaseTransform getRotateInstance(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.geom.transform.Affine2D.<init>, com.sun.javafx.geom.transform.Affine2D.setToRotation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.sun.javafx.geom.transform.BaseTransform$Degree getDegree();

    public abstract int getType();

    public abstract boolean isIdentity();

    public abstract boolean isTranslateOrIdentity();

    public abstract boolean is2D();

    public abstract double getDeterminant();

    public double getMxx() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getMxy() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getMxz() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getMxt() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getMyx() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getMyy() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getMyz() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getMyt() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getMzx() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getMzy() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getMzz() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getMzt() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public abstract com.sun.javafx.geom.Point2D transform(com.sun.javafx.geom.Point2D arg0, com.sun.javafx.geom.Point2D arg1);

    public abstract com.sun.javafx.geom.Point2D inverseTransform(com.sun.javafx.geom.Point2D arg0, com.sun.javafx.geom.Point2D arg1) throws com.sun.javafx.geom.transform.NoninvertibleTransformException;

    public abstract com.sun.javafx.geom.Vec3d transform(com.sun.javafx.geom.Vec3d arg0, com.sun.javafx.geom.Vec3d arg1);

    public abstract com.sun.javafx.geom.Vec3d deltaTransform(com.sun.javafx.geom.Vec3d arg0, com.sun.javafx.geom.Vec3d arg1);

    public abstract com.sun.javafx.geom.Vec3d inverseTransform(com.sun.javafx.geom.Vec3d arg0, com.sun.javafx.geom.Vec3d arg1) throws com.sun.javafx.geom.transform.NoninvertibleTransformException;

    public abstract com.sun.javafx.geom.Vec3d inverseDeltaTransform(com.sun.javafx.geom.Vec3d arg0, com.sun.javafx.geom.Vec3d arg1) throws com.sun.javafx.geom.transform.NoninvertibleTransformException;

    public abstract void transform(float[] arg0, int arg1, float[] arg2, int arg3, int arg4);

    public abstract void transform(double[] arg0, int arg1, double[] arg2, int arg3, int arg4);

    public abstract void transform(float[] arg0, int arg1, double[] arg2, int arg3, int arg4);

    public abstract void transform(double[] arg0, int arg1, float[] arg2, int arg3, int arg4);

    public abstract void deltaTransform(float[] arg0, int arg1, float[] arg2, int arg3, int arg4);

    public abstract void deltaTransform(double[] arg0, int arg1, double[] arg2, int arg3, int arg4);

    public abstract void inverseTransform(float[] arg0, int arg1, float[] arg2, int arg3, int arg4) throws com.sun.javafx.geom.transform.NoninvertibleTransformException;

    public abstract void inverseDeltaTransform(float[] arg0, int arg1, float[] arg2, int arg3, int arg4) throws com.sun.javafx.geom.transform.NoninvertibleTransformException;

    public abstract void inverseTransform(double[] arg0, int arg1, double[] arg2, int arg3, int arg4) throws com.sun.javafx.geom.transform.NoninvertibleTransformException;

    public abstract com.sun.javafx.geom.BaseBounds transform(com.sun.javafx.geom.BaseBounds arg0, com.sun.javafx.geom.BaseBounds arg1);

    public abstract void transform(com.sun.javafx.geom.Rectangle arg0, com.sun.javafx.geom.Rectangle arg1);

    public abstract com.sun.javafx.geom.BaseBounds inverseTransform(com.sun.javafx.geom.BaseBounds arg0, com.sun.javafx.geom.BaseBounds arg1) throws com.sun.javafx.geom.transform.NoninvertibleTransformException;

    public abstract void inverseTransform(com.sun.javafx.geom.Rectangle arg0, com.sun.javafx.geom.Rectangle arg1) throws com.sun.javafx.geom.transform.NoninvertibleTransformException;

    public abstract com.sun.javafx.geom.Shape createTransformedShape(com.sun.javafx.geom.Shape arg0);

    public abstract void setToIdentity();

    public abstract void setTransform(com.sun.javafx.geom.transform.BaseTransform arg0);

    public abstract void invert() throws com.sun.javafx.geom.transform.NoninvertibleTransformException;

    public abstract void restoreTransform(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5);

    public abstract void restoreTransform(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7, double arg8, double arg9, double arg10, double arg11);

    public abstract com.sun.javafx.geom.transform.BaseTransform deriveWithTranslation(double arg0, double arg1);

    public abstract com.sun.javafx.geom.transform.BaseTransform deriveWithTranslation(double arg0, double arg1, double arg2);

    public abstract com.sun.javafx.geom.transform.BaseTransform deriveWithScale(double arg0, double arg1, double arg2);

    public abstract com.sun.javafx.geom.transform.BaseTransform deriveWithRotation(double arg0, double arg1, double arg2, double arg3);

    public abstract com.sun.javafx.geom.transform.BaseTransform deriveWithPreTranslation(double arg0, double arg1);

    public abstract com.sun.javafx.geom.transform.BaseTransform deriveWithConcatenation(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5);

    public abstract com.sun.javafx.geom.transform.BaseTransform deriveWithConcatenation(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7, double arg8, double arg9, double arg10, double arg11);

    public abstract com.sun.javafx.geom.transform.BaseTransform deriveWithPreConcatenation(com.sun.javafx.geom.transform.BaseTransform arg0);

    public abstract com.sun.javafx.geom.transform.BaseTransform deriveWithConcatenation(com.sun.javafx.geom.transform.BaseTransform arg0);

    public abstract com.sun.javafx.geom.transform.BaseTransform deriveWithNewTransform(com.sun.javafx.geom.transform.BaseTransform arg0);

    public abstract com.sun.javafx.geom.transform.BaseTransform createInverse() throws com.sun.javafx.geom.transform.NoninvertibleTransformException;

    public abstract com.sun.javafx.geom.transform.BaseTransform copy();

    public int hashCode() {
        // Байткод инструкций: 112
        // Числовые константы: 31, 31, 31, 31, 31 и еще 7
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.isIdentity, com.sun.javafx.geom.transform.BaseTransform.getMzz, java.lang.Double.doubleToLongBits, com.sun.javafx.geom.transform.BaseTransform.getMzy, com.sun.javafx.geom.transform.BaseTransform.getMzx и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 87
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.getMxx, com.sun.javafx.geom.transform.BaseTransform.getMxy, com.sun.javafx.geom.transform.BaseTransform.getMxz, com.sun.javafx.geom.transform.BaseTransform.getMxt, com.sun.javafx.geom.transform.BaseTransform.getMyx и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static com.sun.javafx.geom.Point2D makePoint(com.sun.javafx.geom.Point2D arg0, com.sun.javafx.geom.Point2D arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.javafx.geom.Point2D.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean almostZero(double arg0) {
        // Байткод инструкций: 14
        // Числовые константы: 1.0E-5, -1.0E-5
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 28
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.getDegree, com.sun.javafx.geom.transform.BaseTransform.getMxx, com.sun.javafx.geom.transform.BaseTransform.getMxy, com.sun.javafx.geom.transform.BaseTransform.getMxz, com.sun.javafx.geom.transform.BaseTransform.getMxt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
