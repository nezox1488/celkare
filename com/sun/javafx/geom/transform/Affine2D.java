package com.sun.javafx.geom.transform;

// Декомпилировано с демаппингом из: com/sun/javafx/geom/transform/Affine2D.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class Affine2D extends com.sun.javafx.geom.transform.AffineBase {

    // ========== ПОЛЯ ==========
    private static final long BASE_HASH;

    // ========== МЕТОДЫ ==========

    private Affine2D(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5, int arg6) {
        // Байткод инструкций: 27
        // Вызовы методов: com.sun.javafx.geom.transform.AffineBase.<init>
        // Доступ к полям: com.sun.javafx.geom.transform.Affine2D.mxx, com.sun.javafx.geom.transform.Affine2D.myx, com.sun.javafx.geom.transform.Affine2D.mxy, com.sun.javafx.geom.transform.Affine2D.myy, com.sun.javafx.geom.transform.Affine2D.mxt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Affine2D() {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.javafx.geom.transform.AffineBase.<init>
        // Доступ к полям: com.sun.javafx.geom.transform.Affine2D.myy, com.sun.javafx.geom.transform.Affine2D.mxx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Affine2D(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.geom.transform.AffineBase.<init>, com.sun.javafx.geom.transform.Affine2D.setTransform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Affine2D(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5) {
        // Байткод инструкций: 29
        // Вызовы методов: com.sun.javafx.geom.transform.AffineBase.<init>, com.sun.javafx.geom.transform.Affine2D.updateState2D
        // Доступ к полям: com.sun.javafx.geom.transform.Affine2D.mxx, com.sun.javafx.geom.transform.Affine2D.myx, com.sun.javafx.geom.transform.Affine2D.mxy, com.sun.javafx.geom.transform.Affine2D.myy, com.sun.javafx.geom.transform.Affine2D.mxt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Affine2D(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5) {
        // Байткод инструкций: 23
        // Вызовы методов: com.sun.javafx.geom.transform.AffineBase.<init>, com.sun.javafx.geom.transform.Affine2D.updateState2D
        // Доступ к полям: com.sun.javafx.geom.transform.Affine2D.mxx, com.sun.javafx.geom.transform.Affine2D.myx, com.sun.javafx.geom.transform.Affine2D.mxy, com.sun.javafx.geom.transform.Affine2D.myy, com.sun.javafx.geom.transform.Affine2D.mxt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.transform.BaseTransform$Degree getDegree() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.javafx.geom.transform.BaseTransform$Degree.AFFINE_2D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void reset3Delements() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void rotate(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.javafx.geom.transform.Affine2D.translate, com.sun.javafx.geom.transform.Affine2D.rotate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void rotate(double arg0, double arg1) {
        // Байткод инструкций: 99
        // Вызовы методов: com.sun.javafx.geom.transform.Affine2D.rotate180, com.sun.javafx.geom.transform.Affine2D.rotate90, com.sun.javafx.geom.transform.Affine2D.rotate270, java.lang.Math.sqrt, com.sun.javafx.geom.transform.Affine2D.updateState2D и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.Affine2D.mxx, com.sun.javafx.geom.transform.Affine2D.mxy, com.sun.javafx.geom.transform.Affine2D.myx, com.sun.javafx.geom.transform.Affine2D.myy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void rotate(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.javafx.geom.transform.Affine2D.translate, com.sun.javafx.geom.transform.Affine2D.rotate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void quadrantRotate(int arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.sun.javafx.geom.transform.Affine2D.rotate90, com.sun.javafx.geom.transform.Affine2D.rotate180, com.sun.javafx.geom.transform.Affine2D.rotate270
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void quadrantRotate(int arg0, double arg1, double arg2) {
        // Байткод инструкций: 180
        // Вызовы методов: com.sun.javafx.geom.transform.Affine2D.rotate90, com.sun.javafx.geom.transform.Affine2D.rotate180, com.sun.javafx.geom.transform.Affine2D.rotate270 и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.Affine2D.mxt, com.sun.javafx.geom.transform.Affine2D.mxx, com.sun.javafx.geom.transform.Affine2D.mxy, com.sun.javafx.geom.transform.Affine2D.myt, com.sun.javafx.geom.transform.Affine2D.myx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setToTranslation(double arg0, double arg1) {
        // Байткод инструкций: 43
        // Доступ к полям: com.sun.javafx.geom.transform.Affine2D.mxx, com.sun.javafx.geom.transform.Affine2D.myx, com.sun.javafx.geom.transform.Affine2D.mxy, com.sun.javafx.geom.transform.Affine2D.myy, com.sun.javafx.geom.transform.Affine2D.mxt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setToRotation(double arg0) {
        // Байткод инструкций: 80
        // Числовые константы: -1.0, -1.0
        // Вызовы методов: java.lang.Math.sin, java.lang.Math.cos и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.Affine2D.state, com.sun.javafx.geom.transform.Affine2D.type, com.sun.javafx.geom.transform.Affine2D.mxx, com.sun.javafx.geom.transform.Affine2D.myx, com.sun.javafx.geom.transform.Affine2D.mxy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setToRotation(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 54
        // Вызовы методов: com.sun.javafx.geom.transform.Affine2D.setToRotation и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.Affine2D.myx, com.sun.javafx.geom.transform.Affine2D.mxx, com.sun.javafx.geom.transform.Affine2D.mxt, com.sun.javafx.geom.transform.Affine2D.myt, com.sun.javafx.geom.transform.Affine2D.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setToRotation(double arg0, double arg1) {
        // Байткод инструкций: 98
        // Числовые константы: -1.0, -1.0
        // Вызовы методов: java.lang.Math.sqrt и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.Affine2D.state, com.sun.javafx.geom.transform.Affine2D.type, com.sun.javafx.geom.transform.Affine2D.mxx, com.sun.javafx.geom.transform.Affine2D.myx, com.sun.javafx.geom.transform.Affine2D.mxy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setToRotation(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 55
        // Вызовы методов: com.sun.javafx.geom.transform.Affine2D.setToRotation и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.Affine2D.myx, com.sun.javafx.geom.transform.Affine2D.mxx, com.sun.javafx.geom.transform.Affine2D.mxt, com.sun.javafx.geom.transform.Affine2D.myt, com.sun.javafx.geom.transform.Affine2D.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setToQuadrantRotation(int arg0) {
        // Байткод инструкций: 109
        // Числовые константы: -1.0, -1.0, -1.0, -1.0
        // Доступ к полям: com.sun.javafx.geom.transform.Affine2D.mxx, com.sun.javafx.geom.transform.Affine2D.myx, com.sun.javafx.geom.transform.Affine2D.mxy, com.sun.javafx.geom.transform.Affine2D.myy, com.sun.javafx.geom.transform.Affine2D.mxt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setToQuadrantRotation(int arg0, double arg1, double arg2) {
        // Байткод инструкций: 175
        // Числовые константы: -1.0, -1.0, -1.0, -1.0
        // Доступ к полям: com.sun.javafx.geom.transform.Affine2D.mxx, com.sun.javafx.geom.transform.Affine2D.myx, com.sun.javafx.geom.transform.Affine2D.mxy, com.sun.javafx.geom.transform.Affine2D.myy, com.sun.javafx.geom.transform.Affine2D.mxt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setToScale(double arg0, double arg1) {
        // Байткод инструкций: 43
        // Доступ к полям: com.sun.javafx.geom.transform.Affine2D.mxx, com.sun.javafx.geom.transform.Affine2D.myx, com.sun.javafx.geom.transform.Affine2D.mxy, com.sun.javafx.geom.transform.Affine2D.myy, com.sun.javafx.geom.transform.Affine2D.mxt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setTransform(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 141
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.getDegree, com.sun.javafx.geom.transform.BaseTransform$Degree.ordinal, com.sun.javafx.geom.transform.Affine2D.setToIdentity, com.sun.javafx.geom.transform.BaseTransform.getMxt, com.sun.javafx.geom.transform.BaseTransform.getMyt и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.Affine2D$1.$SwitchMap$com$sun$javafx$geom$transform$BaseTransform$Degree, java.lang.System.out, com.sun.javafx.geom.transform.BaseTransform$Degree.AFFINE_2D, com.sun.javafx.geom.transform.Affine2D.mxx, com.sun.javafx.geom.transform.Affine2D.myx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void preConcatenate(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 508
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.getDegree, com.sun.javafx.geom.transform.BaseTransform$Degree.ordinal, com.sun.javafx.geom.transform.BaseTransform.getMxt, com.sun.javafx.geom.transform.BaseTransform.getMyt, com.sun.javafx.geom.transform.Affine2D.translate и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.Affine2D$1.$SwitchMap$com$sun$javafx$geom$transform$BaseTransform$Degree, com.sun.javafx.geom.transform.BaseTransform$Degree.AFFINE_2D, com.sun.javafx.geom.transform.Affine2D.state, com.sun.javafx.geom.transform.Affine2D.mxt, com.sun.javafx.geom.transform.Affine2D.myt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.transform.Affine2D createInverse() throws com.sun.javafx.geom.transform.NoninvertibleTransformException {
        // Байткод инструкций: 320
        // Строковые константы: "Determinant is 0", "Determinant is 0", "Determinant is 0" и еще 1
        // Числовые константы: 4.9E-324, 4.9E-324
        // Вызовы методов: com.sun.javafx.geom.transform.Affine2D.stateError, java.lang.Math.abs, com.sun.javafx.geom.transform.NoninvertibleTransformException.<init>, com.sun.javafx.geom.transform.Affine2D.<init> и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.Affine2D.state, com.sun.javafx.geom.transform.Affine2D.mxx, com.sun.javafx.geom.transform.Affine2D.myy, com.sun.javafx.geom.transform.Affine2D.mxy, com.sun.javafx.geom.transform.Affine2D.myx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void transform(com.sun.javafx.geom.Point2D[] arg0, int arg1, com.sun.javafx.geom.Point2D[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 189
        // Вызовы методов: com.sun.javafx.geom.Point2D.<init>, com.sun.javafx.geom.transform.Affine2D.stateError, com.sun.javafx.geom.Point2D.setLocation и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.Affine2D.state, com.sun.javafx.geom.Point2D.x, com.sun.javafx.geom.Point2D.y, com.sun.javafx.geom.transform.Affine2D.mxx, com.sun.javafx.geom.transform.Affine2D.mxy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.Point2D deltaTransform(com.sun.javafx.geom.Point2D arg0, com.sun.javafx.geom.Point2D arg1) {
        // Байткод инструкций: 84
        // Вызовы методов: com.sun.javafx.geom.Point2D.<init>, com.sun.javafx.geom.transform.Affine2D.stateError, com.sun.javafx.geom.Point2D.setLocation и другие...
        // Доступ к полям: com.sun.javafx.geom.Point2D.x, com.sun.javafx.geom.Point2D.y, com.sun.javafx.geom.transform.Affine2D.state, com.sun.javafx.geom.transform.Affine2D.mxx, com.sun.javafx.geom.transform.Affine2D.mxy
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
        // Байткод инструкций: 20
        // Вызовы методов: com.sun.javafx.geom.transform.Affine2D._matround
        // Доступ к полям: com.sun.javafx.geom.transform.Affine2D.mxx, com.sun.javafx.geom.transform.Affine2D.mxy, com.sun.javafx.geom.transform.Affine2D.mxt, com.sun.javafx.geom.transform.Affine2D.myx, com.sun.javafx.geom.transform.Affine2D.myy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean is2D() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void restoreTransform(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.javafx.geom.transform.Affine2D.setTransform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void restoreTransform(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7, double arg8, double arg9, double arg10, double arg11) {
        // Байткод инструкций: 37
        // Вызовы методов: com.sun.javafx.geom.transform.Affine2D.degreeError, com.sun.javafx.geom.transform.Affine2D.setTransform
        // Доступ к полям: com.sun.javafx.geom.transform.BaseTransform$Degree.AFFINE_2D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.transform.BaseTransform deriveWithTranslation(double arg0, double arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.geom.transform.Affine2D.translate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.transform.BaseTransform deriveWithTranslation(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: com.sun.javafx.geom.transform.Affine2D.translate, com.sun.javafx.geom.transform.Affine3D.<init>, com.sun.javafx.geom.transform.Affine3D.translate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.transform.BaseTransform deriveWithScale(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: com.sun.javafx.geom.transform.Affine2D.scale, com.sun.javafx.geom.transform.Affine3D.<init>, com.sun.javafx.geom.transform.Affine3D.scale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.transform.BaseTransform deriveWithRotation(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 47
        // Вызовы методов: com.sun.javafx.geom.transform.Affine2D.almostZero, com.sun.javafx.geom.transform.Affine2D.rotate, com.sun.javafx.geom.transform.Affine3D.<init>, com.sun.javafx.geom.transform.Affine3D.rotate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.transform.BaseTransform deriveWithPreTranslation(double arg0, double arg1) {
        // Байткод инструкций: 56
        // Доступ к полям: com.sun.javafx.geom.transform.Affine2D.mxt, com.sun.javafx.geom.transform.Affine2D.myt, com.sun.javafx.geom.transform.Affine2D.state, com.sun.javafx.geom.transform.Affine2D.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.transform.BaseTransform deriveWithConcatenation(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.javafx.geom.transform.Affine2D.getInstance, com.sun.javafx.geom.transform.Affine2D.concatenate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.transform.BaseTransform deriveWithConcatenation(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7, double arg8, double arg9, double arg10, double arg11) {
        // Байткод инструкций: 56
        // Вызовы методов: com.sun.javafx.geom.transform.Affine2D.concatenate, com.sun.javafx.geom.transform.Affine3D.<init>, com.sun.javafx.geom.transform.Affine3D.concatenate и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.transform.BaseTransform deriveWithConcatenation(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.is2D, com.sun.javafx.geom.transform.Affine2D.concatenate, com.sun.javafx.geom.transform.Affine3D.<init>, com.sun.javafx.geom.transform.Affine3D.concatenate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.transform.BaseTransform deriveWithPreConcatenation(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.is2D, com.sun.javafx.geom.transform.Affine2D.preConcatenate, com.sun.javafx.geom.transform.Affine3D.<init>, com.sun.javafx.geom.transform.Affine3D.preConcatenate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.transform.BaseTransform deriveWithNewTransform(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.is2D, com.sun.javafx.geom.transform.Affine2D.setTransform, com.sun.javafx.geom.transform.Affine2D.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.transform.BaseTransform copy() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.geom.transform.Affine2D.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 71
        // Числовые константы: 31, 31, 31, 31, 31 и еще 2
        // Вызовы методов: com.sun.javafx.geom.transform.Affine2D.isIdentity, com.sun.javafx.geom.transform.Affine2D.getMyy, java.lang.Double.doubleToLongBits, com.sun.javafx.geom.transform.Affine2D.getMyx, com.sun.javafx.geom.transform.Affine2D.getMxy и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.Affine2D.BASE_HASH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 55
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.getType, com.sun.javafx.geom.transform.BaseTransform.getMxx, com.sun.javafx.geom.transform.BaseTransform.getMxy, com.sun.javafx.geom.transform.BaseTransform.getMxt, com.sun.javafx.geom.transform.BaseTransform.getMyx и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.Affine2D.mxx, com.sun.javafx.geom.transform.Affine2D.mxy, com.sun.javafx.geom.transform.Affine2D.mxt, com.sun.javafx.geom.transform.Affine2D.myx, com.sun.javafx.geom.transform.Affine2D.myy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.javafx.geom.transform.BaseTransform createInverse() throws com.sun.javafx.geom.transform.NoninvertibleTransformException {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.geom.transform.Affine2D.createInverse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
