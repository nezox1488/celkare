package com.sun.javafx.geom.transform;

// Декомпилировано с демаппингом из: com/sun/javafx/geom/transform/Translate2D.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class Translate2D extends com.sun.javafx.geom.transform.BaseTransform {

    // ========== ПОЛЯ ==========
    private double mxt;
    private double myt;
    private static final long BASE_HASH;

    // ========== МЕТОДЫ ==========

    public static com.sun.javafx.geom.transform.BaseTransform getInstance(double arg0, double arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.javafx.geom.transform.Translate2D.<init>
        // Доступ к полям: com.sun.javafx.geom.transform.Translate2D.IDENTITY_TRANSFORM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public Translate2D(double arg0, double arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.<init>
        // Доступ к полям: com.sun.javafx.geom.transform.Translate2D.mxt, com.sun.javafx.geom.transform.Translate2D.myt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Translate2D(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.<init>, com.sun.javafx.geom.transform.BaseTransform.isTranslateOrIdentity, com.sun.javafx.geom.transform.Translate2D.degreeError, com.sun.javafx.geom.transform.BaseTransform.getMxt, com.sun.javafx.geom.transform.BaseTransform.getMyt
        // Доступ к полям: com.sun.javafx.geom.transform.BaseTransform$Degree.TRANSLATE_2D, com.sun.javafx.geom.transform.Translate2D.mxt, com.sun.javafx.geom.transform.Translate2D.myt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.transform.BaseTransform$Degree getDegree() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.javafx.geom.transform.BaseTransform$Degree.TRANSLATE_2D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double getDeterminant() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getMxt() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.geom.transform.Translate2D.mxt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getMyt() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.geom.transform.Translate2D.myt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public int getType() {
        // Байткод инструкций: 16
        // Доступ к полям: com.sun.javafx.geom.transform.Translate2D.mxt, com.sun.javafx.geom.transform.Translate2D.myt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isIdentity() {
        // Байткод инструкций: 16
        // Доступ к полям: com.sun.javafx.geom.transform.Translate2D.mxt, com.sun.javafx.geom.transform.Translate2D.myt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isTranslateOrIdentity() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean is2D() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.javafx.geom.Point2D transform(com.sun.javafx.geom.Point2D arg0, com.sun.javafx.geom.Point2D arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: com.sun.javafx.geom.transform.Translate2D.makePoint, com.sun.javafx.geom.Point2D.setLocation
        // Доступ к полям: com.sun.javafx.geom.Point2D.x, com.sun.javafx.geom.transform.Translate2D.mxt, com.sun.javafx.geom.Point2D.y, com.sun.javafx.geom.transform.Translate2D.myt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Point2D inverseTransform(com.sun.javafx.geom.Point2D arg0, com.sun.javafx.geom.Point2D arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: com.sun.javafx.geom.transform.Translate2D.makePoint, com.sun.javafx.geom.Point2D.setLocation
        // Доступ к полям: com.sun.javafx.geom.Point2D.x, com.sun.javafx.geom.transform.Translate2D.mxt, com.sun.javafx.geom.Point2D.y, com.sun.javafx.geom.transform.Translate2D.myt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Vec3d transform(com.sun.javafx.geom.Vec3d arg0, com.sun.javafx.geom.Vec3d arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: com.sun.javafx.geom.Vec3d.<init>
        // Доступ к полям: com.sun.javafx.geom.Vec3d.x, com.sun.javafx.geom.transform.Translate2D.mxt, com.sun.javafx.geom.Vec3d.y, com.sun.javafx.geom.transform.Translate2D.myt, com.sun.javafx.geom.Vec3d.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Vec3d deltaTransform(com.sun.javafx.geom.Vec3d arg0, com.sun.javafx.geom.Vec3d arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.javafx.geom.Vec3d.<init>, com.sun.javafx.geom.Vec3d.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Vec3d inverseTransform(com.sun.javafx.geom.Vec3d arg0, com.sun.javafx.geom.Vec3d arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: com.sun.javafx.geom.Vec3d.<init>
        // Доступ к полям: com.sun.javafx.geom.Vec3d.x, com.sun.javafx.geom.transform.Translate2D.mxt, com.sun.javafx.geom.Vec3d.y, com.sun.javafx.geom.transform.Translate2D.myt, com.sun.javafx.geom.Vec3d.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Vec3d inverseDeltaTransform(com.sun.javafx.geom.Vec3d arg0, com.sun.javafx.geom.Vec3d arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.javafx.geom.Vec3d.<init>, com.sun.javafx.geom.Vec3d.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void transform(float[] arg0, int arg1, float[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 75
        // Вызовы методов: java.lang.System.arraycopy и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.Translate2D.mxt, com.sun.javafx.geom.transform.Translate2D.myt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void transform(double[] arg0, int arg1, double[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 73
        // Вызовы методов: java.lang.System.arraycopy и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.Translate2D.mxt, com.sun.javafx.geom.transform.Translate2D.myt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void transform(float[] arg0, int arg1, double[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 38
        // Доступ к полям: com.sun.javafx.geom.transform.Translate2D.mxt, com.sun.javafx.geom.transform.Translate2D.myt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void transform(double[] arg0, int arg1, float[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 38
        // Доступ к полям: com.sun.javafx.geom.transform.Translate2D.mxt, com.sun.javafx.geom.transform.Translate2D.myt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void deltaTransform(float[] arg0, int arg1, float[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.System.arraycopy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void deltaTransform(double[] arg0, int arg1, double[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.System.arraycopy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void inverseTransform(float[] arg0, int arg1, float[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 75
        // Вызовы методов: java.lang.System.arraycopy и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.Translate2D.mxt, com.sun.javafx.geom.transform.Translate2D.myt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void inverseDeltaTransform(float[] arg0, int arg1, float[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.System.arraycopy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void inverseTransform(double[] arg0, int arg1, double[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 73
        // Вызовы методов: java.lang.System.arraycopy и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.Translate2D.mxt, com.sun.javafx.geom.transform.Translate2D.myt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.BaseBounds transform(com.sun.javafx.geom.BaseBounds arg0, com.sun.javafx.geom.BaseBounds arg1) {
        // Байткод инструкций: 47
        // Вызовы методов: com.sun.javafx.geom.BaseBounds.getMinX, com.sun.javafx.geom.BaseBounds.getMinY, com.sun.javafx.geom.BaseBounds.getMinZ, com.sun.javafx.geom.BaseBounds.getMaxX, com.sun.javafx.geom.BaseBounds.getMaxY
        // Доступ к полям: com.sun.javafx.geom.transform.Translate2D.mxt, com.sun.javafx.geom.transform.Translate2D.myt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void transform(com.sun.javafx.geom.Rectangle arg0, com.sun.javafx.geom.Rectangle arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.geom.transform.Translate2D.transform
        // Доступ к полям: com.sun.javafx.geom.transform.Translate2D.mxt, com.sun.javafx.geom.transform.Translate2D.myt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.BaseBounds inverseTransform(com.sun.javafx.geom.BaseBounds arg0, com.sun.javafx.geom.BaseBounds arg1) {
        // Байткод инструкций: 47
        // Вызовы методов: com.sun.javafx.geom.BaseBounds.getMinX, com.sun.javafx.geom.BaseBounds.getMinY, com.sun.javafx.geom.BaseBounds.getMinZ, com.sun.javafx.geom.BaseBounds.getMaxX, com.sun.javafx.geom.BaseBounds.getMaxY
        // Доступ к полям: com.sun.javafx.geom.transform.Translate2D.mxt, com.sun.javafx.geom.transform.Translate2D.myt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void inverseTransform(com.sun.javafx.geom.Rectangle arg0, com.sun.javafx.geom.Rectangle arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.javafx.geom.transform.Translate2D.transform
        // Доступ к полям: com.sun.javafx.geom.transform.Translate2D.mxt, com.sun.javafx.geom.transform.Translate2D.myt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void transform(com.sun.javafx.geom.Rectangle arg0, com.sun.javafx.geom.Rectangle arg1, double arg2, double arg3) {
        // Байткод инструкций: 73
        // Вызовы методов: com.sun.javafx.geom.Rectangle.setBounds, com.sun.javafx.geom.Rectangle.translate, java.lang.Math.ceil, java.lang.Math.floor и другие...
        // Доступ к полям: com.sun.javafx.geom.Rectangle.x, com.sun.javafx.geom.Rectangle.y, com.sun.javafx.geom.Rectangle.width, com.sun.javafx.geom.Rectangle.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.Shape createTransformedShape(com.sun.javafx.geom.Shape arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.geom.Path2D.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setToIdentity() {
        // Байткод инструкций: 7
        // Доступ к полям: com.sun.javafx.geom.transform.Translate2D.myt, com.sun.javafx.geom.transform.Translate2D.mxt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setTransform(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.isTranslateOrIdentity, com.sun.javafx.geom.transform.Translate2D.degreeError, com.sun.javafx.geom.transform.BaseTransform.getMxt, com.sun.javafx.geom.transform.BaseTransform.getMyt
        // Доступ к полям: com.sun.javafx.geom.transform.BaseTransform$Degree.TRANSLATE_2D, com.sun.javafx.geom.transform.Translate2D.mxt, com.sun.javafx.geom.transform.Translate2D.myt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void invert() {
        // Байткод инструкций: 11
        // Доступ к полям: com.sun.javafx.geom.transform.Translate2D.mxt, com.sun.javafx.geom.transform.Translate2D.myt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void restoreTransform(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5) {
        // Байткод инструкций: 27
        // Вызовы методов: com.sun.javafx.geom.transform.Translate2D.degreeError
        // Доступ к полям: com.sun.javafx.geom.transform.BaseTransform$Degree.TRANSLATE_2D, com.sun.javafx.geom.transform.Translate2D.mxt, com.sun.javafx.geom.transform.Translate2D.myt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void restoreTransform(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7, double arg8, double arg9, double arg10, double arg11) {
        // Байткод инструкций: 51
        // Вызовы методов: com.sun.javafx.geom.transform.Translate2D.degreeError и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.BaseTransform$Degree.TRANSLATE_2D, com.sun.javafx.geom.transform.Translate2D.mxt, com.sun.javafx.geom.transform.Translate2D.myt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.transform.BaseTransform deriveWithTranslation(double arg0, double arg1) {
        // Байткод инструкций: 14
        // Доступ к полям: com.sun.javafx.geom.transform.Translate2D.mxt, com.sun.javafx.geom.transform.Translate2D.myt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.transform.BaseTransform deriveWithTranslation(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 36
        // Вызовы методов: com.sun.javafx.geom.transform.Affine3D.<init>, com.sun.javafx.geom.transform.Affine3D.translate
        // Доступ к полям: com.sun.javafx.geom.transform.Translate2D.mxt, com.sun.javafx.geom.transform.Translate2D.myt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.transform.BaseTransform deriveWithScale(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 49
        // Вызовы методов: com.sun.javafx.geom.transform.Affine2D.<init>, com.sun.javafx.geom.transform.Affine2D.translate, com.sun.javafx.geom.transform.Affine2D.scale, com.sun.javafx.geom.transform.Affine3D.<init>, com.sun.javafx.geom.transform.Affine3D.translate
        // Доступ к полям: com.sun.javafx.geom.transform.Translate2D.mxt, com.sun.javafx.geom.transform.Translate2D.myt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.transform.BaseTransform deriveWithRotation(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 69
        // Вызовы методов: com.sun.javafx.geom.transform.Translate2D.almostZero, com.sun.javafx.geom.transform.Affine2D.<init>, com.sun.javafx.geom.transform.Affine2D.translate, com.sun.javafx.geom.transform.Affine2D.rotate, com.sun.javafx.geom.transform.Affine3D.<init> и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.Translate2D.mxt, com.sun.javafx.geom.transform.Translate2D.myt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.transform.BaseTransform deriveWithPreTranslation(double arg0, double arg1) {
        // Байткод инструкций: 14
        // Доступ к полям: com.sun.javafx.geom.transform.Translate2D.mxt, com.sun.javafx.geom.transform.Translate2D.myt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.transform.BaseTransform deriveWithConcatenation(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5) {
        // Байткод инструкций: 47
        // Вызовы методов: com.sun.javafx.geom.transform.Affine2D.<init>
        // Доступ к полям: com.sun.javafx.geom.transform.Translate2D.mxt, com.sun.javafx.geom.transform.Translate2D.myt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.transform.BaseTransform deriveWithConcatenation(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7, double arg8, double arg9, double arg10, double arg11) {
        // Байткод инструкций: 56
        // Вызовы методов: com.sun.javafx.geom.transform.Translate2D.deriveWithConcatenation, com.sun.javafx.geom.transform.Affine3D.<init> и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.Translate2D.mxt, com.sun.javafx.geom.transform.Translate2D.myt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.transform.BaseTransform deriveWithConcatenation(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 58
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.isTranslateOrIdentity, com.sun.javafx.geom.transform.BaseTransform.getMxt, com.sun.javafx.geom.transform.BaseTransform.getMyt, com.sun.javafx.geom.transform.BaseTransform.is2D, com.sun.javafx.geom.transform.BaseTransform.getMxx и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.Translate2D.mxt, com.sun.javafx.geom.transform.Translate2D.myt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.transform.BaseTransform deriveWithPreConcatenation(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 51
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.isTranslateOrIdentity, com.sun.javafx.geom.transform.BaseTransform.getMxt, com.sun.javafx.geom.transform.BaseTransform.getMyt, com.sun.javafx.geom.transform.BaseTransform.is2D, com.sun.javafx.geom.transform.Affine2D.<init> и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.Translate2D.mxt, com.sun.javafx.geom.transform.Translate2D.myt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.transform.BaseTransform deriveWithNewTransform(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.isTranslateOrIdentity, com.sun.javafx.geom.transform.BaseTransform.getMxt, com.sun.javafx.geom.transform.BaseTransform.getMyt, com.sun.javafx.geom.transform.Translate2D.getInstance
        // Доступ к полям: com.sun.javafx.geom.transform.Translate2D.mxt, com.sun.javafx.geom.transform.Translate2D.myt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.transform.BaseTransform createInverse() {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.javafx.geom.transform.Translate2D.isIdentity, com.sun.javafx.geom.transform.Translate2D.<init>
        // Доступ к полям: com.sun.javafx.geom.transform.Translate2D.IDENTITY_TRANSFORM, com.sun.javafx.geom.transform.Translate2D.mxt, com.sun.javafx.geom.transform.Translate2D.myt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static double _matround(double arg0) {
        // Байткод инструкций: 7
        // Числовые константы: 1.0E15, 1.0E15
        // Вызовы методов: java.lang.Math.rint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.geom.transform.Translate2D._matround
        // Доступ к полям: com.sun.javafx.geom.transform.Translate2D.mxt, com.sun.javafx.geom.transform.Translate2D.myt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.transform.BaseTransform copy() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.geom.transform.Translate2D.<init>
        // Доступ к полям: com.sun.javafx.geom.transform.Translate2D.mxt, com.sun.javafx.geom.transform.Translate2D.myt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.isTranslateOrIdentity, com.sun.javafx.geom.transform.BaseTransform.getMxt, com.sun.javafx.geom.transform.BaseTransform.getMyt
        // Доступ к полям: com.sun.javafx.geom.transform.Translate2D.mxt, com.sun.javafx.geom.transform.Translate2D.myt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 32
        // Числовые константы: 31, 31
        // Вызовы методов: com.sun.javafx.geom.transform.Translate2D.isIdentity, com.sun.javafx.geom.transform.Translate2D.getMyt, java.lang.Double.doubleToLongBits, com.sun.javafx.geom.transform.Translate2D.getMxt
        // Доступ к полям: com.sun.javafx.geom.transform.Translate2D.BASE_HASH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
