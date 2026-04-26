package com.sun.javafx.geom.transform;

// Декомпилировано с демаппингом из: com/sun/javafx/geom/transform/Affine3D.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class Affine3D extends com.sun.javafx.geom.transform.AffineBase {

    // ========== ПОЛЯ ==========
    private double mxz;
    private double myz;
    private double mzx;
    private double mzy;
    private double mzz;
    private double mzt;

    // ========== МЕТОДЫ ==========

    public Affine3D() {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.javafx.geom.transform.AffineBase.<init>
        // Доступ к полям: com.sun.javafx.geom.transform.Affine3D.mzz, com.sun.javafx.geom.transform.Affine3D.myy, com.sun.javafx.geom.transform.Affine3D.mxx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Affine3D(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.geom.transform.AffineBase.<init>, com.sun.javafx.geom.transform.Affine3D.setTransform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Affine3D(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7, double arg8, double arg9, double arg10, double arg11) {
        // Байткод инструкций: 41
        // Вызовы методов: com.sun.javafx.geom.transform.AffineBase.<init>, com.sun.javafx.geom.transform.Affine3D.updateState
        // Доступ к полям: com.sun.javafx.geom.transform.Affine3D.mxx, com.sun.javafx.geom.transform.Affine3D.mxy, com.sun.javafx.geom.transform.Affine3D.mxz, com.sun.javafx.geom.transform.Affine3D.mxt, com.sun.javafx.geom.transform.Affine3D.myx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Affine3D(com.sun.javafx.geom.transform.Affine3D arg0) {
        // Байткод инструкций: 59
        // Вызовы методов: com.sun.javafx.geom.transform.AffineBase.<init> и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.Affine3D.mxx, com.sun.javafx.geom.transform.Affine3D.mxy, com.sun.javafx.geom.transform.Affine3D.mxz, com.sun.javafx.geom.transform.Affine3D.mxt, com.sun.javafx.geom.transform.Affine3D.myx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.transform.BaseTransform copy() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.geom.transform.Affine3D.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.transform.BaseTransform$Degree getDegree() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.javafx.geom.transform.BaseTransform$Degree.AFFINE_3D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void reset3Delements() {
        // Байткод инструкций: 19
        // Доступ к полям: com.sun.javafx.geom.transform.Affine3D.mxz, com.sun.javafx.geom.transform.Affine3D.myz, com.sun.javafx.geom.transform.Affine3D.mzx, com.sun.javafx.geom.transform.Affine3D.mzy, com.sun.javafx.geom.transform.Affine3D.mzz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void updateState() {
        // Байткод инструкций: 45
        // Вызовы методов: com.sun.javafx.geom.transform.AffineBase.updateState, com.sun.javafx.geom.transform.Affine3D.almostZero, com.sun.javafx.geom.transform.Affine3D.almostOne
        // Доступ к полям: com.sun.javafx.geom.transform.Affine3D.mxz, com.sun.javafx.geom.transform.Affine3D.myz, com.sun.javafx.geom.transform.Affine3D.mzx, com.sun.javafx.geom.transform.Affine3D.mzy, com.sun.javafx.geom.transform.Affine3D.mzz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double getMxz() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.geom.transform.Affine3D.mxz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getMyz() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.geom.transform.Affine3D.myz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getMzx() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.geom.transform.Affine3D.mzx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getMzy() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.geom.transform.Affine3D.mzy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getMzz() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.geom.transform.Affine3D.mzz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getMzt() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.geom.transform.Affine3D.mzt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getDeterminant() {
        // Байткод инструкций: 54
        // Вызовы методов: com.sun.javafx.geom.transform.AffineBase.getDeterminant и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.Affine3D.state, com.sun.javafx.geom.transform.Affine3D.mxx, com.sun.javafx.geom.transform.Affine3D.myy, com.sun.javafx.geom.transform.Affine3D.mzz, com.sun.javafx.geom.transform.Affine3D.mzy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public void setTransform(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 51
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.getMxx, com.sun.javafx.geom.transform.BaseTransform.getMxy, com.sun.javafx.geom.transform.BaseTransform.getMxz, com.sun.javafx.geom.transform.BaseTransform.getMxt, com.sun.javafx.geom.transform.BaseTransform.getMyx и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.Affine3D.mxx, com.sun.javafx.geom.transform.Affine3D.mxy, com.sun.javafx.geom.transform.Affine3D.mxz, com.sun.javafx.geom.transform.Affine3D.mxt, com.sun.javafx.geom.transform.Affine3D.myx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setTransform(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7, double arg8, double arg9, double arg10, double arg11) {
        // Байткод инструкций: 39
        // Вызовы методов: com.sun.javafx.geom.transform.Affine3D.updateState
        // Доступ к полям: com.sun.javafx.geom.transform.Affine3D.mxx, com.sun.javafx.geom.transform.Affine3D.mxy, com.sun.javafx.geom.transform.Affine3D.mxz, com.sun.javafx.geom.transform.Affine3D.mxt, com.sun.javafx.geom.transform.Affine3D.myx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setToTranslation(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 88
        // Доступ к полям: com.sun.javafx.geom.transform.Affine3D.mxx, com.sun.javafx.geom.transform.Affine3D.mxy, com.sun.javafx.geom.transform.Affine3D.mxz, com.sun.javafx.geom.transform.Affine3D.mxt, com.sun.javafx.geom.transform.Affine3D.myx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setToScale(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 88
        // Доступ к полям: com.sun.javafx.geom.transform.Affine3D.mxx, com.sun.javafx.geom.transform.Affine3D.mxy, com.sun.javafx.geom.transform.Affine3D.mxz, com.sun.javafx.geom.transform.Affine3D.mxt, com.sun.javafx.geom.transform.Affine3D.myx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setToRotation(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6) {
        // Байткод инструкций: 34
        // Вызовы методов: com.sun.javafx.geom.transform.Affine3D.setToRotation, com.sun.javafx.geom.transform.Affine3D.preTranslate, com.sun.javafx.geom.transform.Affine3D.translate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setToRotation(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 151
        // Вызовы методов: java.lang.Math.sqrt, com.sun.javafx.geom.transform.Affine3D.almostZero, com.sun.javafx.geom.transform.Affine3D.setToIdentity, java.lang.Math.sin, java.lang.Math.cos и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.Affine3D.mxx, com.sun.javafx.geom.transform.Affine3D.mxy, com.sun.javafx.geom.transform.Affine3D.mxz, com.sun.javafx.geom.transform.Affine3D.mxt, com.sun.javafx.geom.transform.Affine3D.myx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.BaseBounds transform(com.sun.javafx.geom.BaseBounds arg0, com.sun.javafx.geom.BaseBounds arg1) {
        // Байткод инструкций: 198
        // Вызовы методов: com.sun.javafx.geom.transform.AffineBase.transform, com.sun.javafx.geom.Vec3d.<init>, com.sun.javafx.geom.transform.TransformHelper.general3dBoundsTransform, com.sun.javafx.geom.BaseBounds.getMinX, com.sun.javafx.geom.BaseBounds.getMinY и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.Affine3D.state, com.sun.javafx.geom.transform.Affine3D.mxx, com.sun.javafx.geom.transform.Affine3D.mxt, com.sun.javafx.geom.transform.Affine3D.myy, com.sun.javafx.geom.transform.Affine3D.myt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Vec3d transform(com.sun.javafx.geom.Vec3d arg0, com.sun.javafx.geom.Vec3d arg1) {
        // Байткод инструкций: 86
        // Вызовы методов: com.sun.javafx.geom.transform.AffineBase.transform, com.sun.javafx.geom.Vec3d.<init> и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.Affine3D.state, com.sun.javafx.geom.Vec3d.x, com.sun.javafx.geom.Vec3d.y, com.sun.javafx.geom.Vec3d.z, com.sun.javafx.geom.transform.Affine3D.mxx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Vec3d deltaTransform(com.sun.javafx.geom.Vec3d arg0, com.sun.javafx.geom.Vec3d arg1) {
        // Байткод инструкций: 77
        // Вызовы методов: com.sun.javafx.geom.transform.AffineBase.deltaTransform, com.sun.javafx.geom.Vec3d.<init> и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.Affine3D.state, com.sun.javafx.geom.Vec3d.x, com.sun.javafx.geom.Vec3d.y, com.sun.javafx.geom.Vec3d.z, com.sun.javafx.geom.transform.Affine3D.mxx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void inverseTransform(float[] arg0, int arg1, float[] arg2, int arg3, int arg4) throws com.sun.javafx.geom.transform.NoninvertibleTransformException {
        // Байткод инструкций: 24
        // Вызовы методов: com.sun.javafx.geom.transform.AffineBase.inverseTransform, com.sun.javafx.geom.transform.Affine3D.createInverse, com.sun.javafx.geom.transform.BaseTransform.transform
        // Доступ к полям: com.sun.javafx.geom.transform.Affine3D.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void inverseDeltaTransform(float[] arg0, int arg1, float[] arg2, int arg3, int arg4) throws com.sun.javafx.geom.transform.NoninvertibleTransformException {
        // Байткод инструкций: 24
        // Вызовы методов: com.sun.javafx.geom.transform.AffineBase.inverseDeltaTransform, com.sun.javafx.geom.transform.Affine3D.createInverse, com.sun.javafx.geom.transform.BaseTransform.deltaTransform
        // Доступ к полям: com.sun.javafx.geom.transform.Affine3D.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void inverseTransform(double[] arg0, int arg1, double[] arg2, int arg3, int arg4) throws com.sun.javafx.geom.transform.NoninvertibleTransformException {
        // Байткод инструкций: 24
        // Вызовы методов: com.sun.javafx.geom.transform.AffineBase.inverseTransform, com.sun.javafx.geom.transform.Affine3D.createInverse, com.sun.javafx.geom.transform.BaseTransform.transform
        // Доступ к полям: com.sun.javafx.geom.transform.Affine3D.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.Point2D inverseTransform(com.sun.javafx.geom.Point2D arg0, com.sun.javafx.geom.Point2D arg1) throws com.sun.javafx.geom.transform.NoninvertibleTransformException {
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.javafx.geom.transform.AffineBase.inverseTransform, com.sun.javafx.geom.transform.Affine3D.createInverse, com.sun.javafx.geom.transform.BaseTransform.transform
        // Доступ к полям: com.sun.javafx.geom.transform.Affine3D.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Vec3d inverseTransform(com.sun.javafx.geom.Vec3d arg0, com.sun.javafx.geom.Vec3d arg1) throws com.sun.javafx.geom.transform.NoninvertibleTransformException {
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.javafx.geom.transform.AffineBase.inverseTransform, com.sun.javafx.geom.transform.Affine3D.createInverse, com.sun.javafx.geom.transform.BaseTransform.transform
        // Доступ к полям: com.sun.javafx.geom.transform.Affine3D.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Vec3d inverseDeltaTransform(com.sun.javafx.geom.Vec3d arg0, com.sun.javafx.geom.Vec3d arg1) throws com.sun.javafx.geom.transform.NoninvertibleTransformException {
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.javafx.geom.transform.AffineBase.inverseDeltaTransform, com.sun.javafx.geom.transform.Affine3D.createInverse, com.sun.javafx.geom.transform.BaseTransform.deltaTransform
        // Доступ к полям: com.sun.javafx.geom.transform.Affine3D.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.BaseBounds inverseTransform(com.sun.javafx.geom.BaseBounds arg0, com.sun.javafx.geom.BaseBounds arg1) throws com.sun.javafx.geom.transform.NoninvertibleTransformException {
        // Байткод инструкций: 21
        // Вызовы методов: com.sun.javafx.geom.transform.AffineBase.inverseTransform, com.sun.javafx.geom.transform.Affine3D.createInverse, com.sun.javafx.geom.transform.BaseTransform.transform
        // Доступ к полям: com.sun.javafx.geom.transform.Affine3D.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void inverseTransform(com.sun.javafx.geom.Rectangle arg0, com.sun.javafx.geom.Rectangle arg1) throws com.sun.javafx.geom.transform.NoninvertibleTransformException {
        // Байткод инструкций: 18
        // Вызовы методов: com.sun.javafx.geom.transform.AffineBase.inverseTransform, com.sun.javafx.geom.transform.Affine3D.createInverse, com.sun.javafx.geom.transform.BaseTransform.transform
        // Доступ к полям: com.sun.javafx.geom.transform.Affine3D.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.transform.BaseTransform createInverse() throws com.sun.javafx.geom.transform.NoninvertibleTransformException {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.geom.transform.Affine3D.copy, com.sun.javafx.geom.transform.BaseTransform.invert
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void invert() throws com.sun.javafx.geom.transform.NoninvertibleTransformException {
        // Байткод инструкций: 141
        // Вызовы методов: com.sun.javafx.geom.transform.AffineBase.invert, com.sun.javafx.geom.transform.Affine3D.minor, com.sun.javafx.geom.transform.Affine3D.getDeterminant, com.sun.javafx.geom.transform.Affine3D.updateState и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.Affine3D.state, com.sun.javafx.geom.transform.Affine3D.mxx, com.sun.javafx.geom.transform.Affine3D.mxy, com.sun.javafx.geom.transform.Affine3D.mxz, com.sun.javafx.geom.transform.Affine3D.mxt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private double minor(int arg0, int arg1) {
        // Байткод инструкций: 108
        // Доступ к полям: com.sun.javafx.geom.transform.Affine3D.mxx, com.sun.javafx.geom.transform.Affine3D.mxy, com.sun.javafx.geom.transform.Affine3D.mxz, com.sun.javafx.geom.transform.Affine3D.myx, com.sun.javafx.geom.transform.Affine3D.myy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public com.sun.javafx.geom.transform.Affine3D deriveWithNewTransform(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.geom.transform.Affine3D.setTransform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.transform.Affine3D deriveWithTranslation(double arg0, double arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.geom.transform.Affine3D.translate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void translate(double arg0, double arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: com.sun.javafx.geom.transform.AffineBase.translate, com.sun.javafx.geom.transform.Affine3D.translate
        // Доступ к полям: com.sun.javafx.geom.transform.Affine3D.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void translate(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 95
        // Вызовы методов: com.sun.javafx.geom.transform.AffineBase.translate, com.sun.javafx.geom.transform.Affine3D.updateState и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.Affine3D.state, com.sun.javafx.geom.transform.Affine3D.mzt, com.sun.javafx.geom.transform.Affine3D.type, com.sun.javafx.geom.transform.Affine3D.mxx, com.sun.javafx.geom.transform.Affine3D.mxy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.transform.Affine3D deriveWithPreTranslation(double arg0, double arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.geom.transform.Affine3D.preTranslate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.transform.BaseTransform deriveWithTranslation(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.geom.transform.Affine3D.translate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.transform.BaseTransform deriveWithScale(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.geom.transform.Affine3D.scale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.transform.BaseTransform deriveWithRotation(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.geom.transform.Affine3D.rotate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void preTranslate(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 92
        // Вызовы методов: com.sun.javafx.geom.transform.Affine3D.updateState и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.Affine3D.mxt, com.sun.javafx.geom.transform.Affine3D.myt, com.sun.javafx.geom.transform.Affine3D.mzt, com.sun.javafx.geom.transform.Affine3D.state, com.sun.javafx.geom.transform.Affine3D.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void scale(double arg0, double arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: com.sun.javafx.geom.transform.AffineBase.scale, com.sun.javafx.geom.transform.Affine3D.scale
        // Доступ к полям: com.sun.javafx.geom.transform.Affine3D.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void scale(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 92
        // Вызовы методов: com.sun.javafx.geom.transform.AffineBase.scale, com.sun.javafx.geom.transform.Affine3D.updateState и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.Affine3D.state, com.sun.javafx.geom.transform.Affine3D.mzz, com.sun.javafx.geom.transform.Affine3D.type, com.sun.javafx.geom.transform.Affine3D.mxx, com.sun.javafx.geom.transform.Affine3D.mxy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void rotate(double arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.sun.javafx.geom.transform.AffineBase.rotate, com.sun.javafx.geom.transform.Affine3D.rotate
        // Доступ к полям: com.sun.javafx.geom.transform.Affine3D.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void rotate(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 324
        // Вызовы методов: com.sun.javafx.geom.transform.Affine3D.almostZero, com.sun.javafx.geom.transform.AffineBase.rotate, java.lang.Math.sqrt, java.lang.Math.sin, java.lang.Math.cos и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.Affine3D.state, com.sun.javafx.geom.transform.Affine3D.mxx, com.sun.javafx.geom.transform.Affine3D.mxy, com.sun.javafx.geom.transform.Affine3D.mxz, com.sun.javafx.geom.transform.Affine3D.myx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void shear(double arg0, double arg1) {
        // Байткод инструкций: 80
        // Вызовы методов: com.sun.javafx.geom.transform.AffineBase.shear, com.sun.javafx.geom.transform.Affine3D.updateState и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.Affine3D.state, com.sun.javafx.geom.transform.Affine3D.mxx, com.sun.javafx.geom.transform.Affine3D.mxy, com.sun.javafx.geom.transform.Affine3D.myx, com.sun.javafx.geom.transform.Affine3D.myy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.transform.Affine3D deriveWithConcatenation(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.geom.transform.Affine3D.concatenate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.transform.Affine3D deriveWithPreConcatenation(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.geom.transform.Affine3D.preConcatenate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void concatenate(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 306
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.getDegree, com.sun.javafx.geom.transform.BaseTransform$Degree.ordinal, com.sun.javafx.geom.transform.BaseTransform.getMxt, com.sun.javafx.geom.transform.BaseTransform.getMyt, com.sun.javafx.geom.transform.Affine3D.translate и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.Affine3D$1.$SwitchMap$com$sun$javafx$geom$transform$BaseTransform$Degree, com.sun.javafx.geom.transform.Affine3D.state, com.sun.javafx.geom.transform.Affine3D.mxx, com.sun.javafx.geom.transform.Affine3D.mxy, com.sun.javafx.geom.transform.Affine3D.mxz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void concatenate(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7, double arg8, double arg9, double arg10, double arg11) {
        // Байткод инструкций: 228
        // Вызовы методов: com.sun.javafx.geom.transform.Affine3D.updateState и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.Affine3D.mxx, com.sun.javafx.geom.transform.Affine3D.mxy, com.sun.javafx.geom.transform.Affine3D.mxz, com.sun.javafx.geom.transform.Affine3D.mxt, com.sun.javafx.geom.transform.Affine3D.myx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.transform.Affine3D deriveWithConcatenation(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5) {
        // Байткод инструкций: 130
        // Вызовы методов: com.sun.javafx.geom.transform.Affine3D.updateState и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.Affine3D.mxx, com.sun.javafx.geom.transform.Affine3D.mxy, com.sun.javafx.geom.transform.Affine3D.mxt, com.sun.javafx.geom.transform.Affine3D.myx, com.sun.javafx.geom.transform.Affine3D.myy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.transform.BaseTransform deriveWithConcatenation(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7, double arg8, double arg9, double arg10, double arg11) {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.javafx.geom.transform.Affine3D.concatenate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void preConcatenate(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 289
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.getDegree, com.sun.javafx.geom.transform.BaseTransform$Degree.ordinal, com.sun.javafx.geom.transform.BaseTransform.getMxt, com.sun.javafx.geom.transform.BaseTransform.getMyt, com.sun.javafx.geom.transform.Affine3D.preTranslate и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.Affine3D$1.$SwitchMap$com$sun$javafx$geom$transform$BaseTransform$Degree, com.sun.javafx.geom.transform.Affine3D.mxx, com.sun.javafx.geom.transform.Affine3D.myx, com.sun.javafx.geom.transform.Affine3D.mzx, com.sun.javafx.geom.transform.Affine3D.mxy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void restoreTransform(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5) {
        // Байткод инструкций: 5
        // Строковые константы: "must use Affine3D restore meth..."
        // Вызовы методов: java.lang.InternalError.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void restoreTransform(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7, double arg8, double arg9, double arg10, double arg11) {
        // Байткод инструкций: 39
        // Вызовы методов: com.sun.javafx.geom.transform.Affine3D.updateState
        // Доступ к полям: com.sun.javafx.geom.transform.Affine3D.mxx, com.sun.javafx.geom.transform.Affine3D.mxy, com.sun.javafx.geom.transform.Affine3D.mxz, com.sun.javafx.geom.transform.Affine3D.mxt, com.sun.javafx.geom.transform.Affine3D.myx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.transform.Affine3D lookAt(com.sun.javafx.geom.Vec3d arg0, com.sun.javafx.geom.Vec3d arg1, com.sun.javafx.geom.Vec3d arg2) {
        // Байткод инструкций: 253
        // Вызовы методов: java.lang.Math.sqrt, com.sun.javafx.geom.transform.Affine3D.updateState и другие...
        // Доступ к полям: com.sun.javafx.geom.Vec3d.x, com.sun.javafx.geom.Vec3d.y, com.sun.javafx.geom.Vec3d.z, com.sun.javafx.geom.transform.Affine3D.mxx, com.sun.javafx.geom.transform.Affine3D.mxy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean almostOne(double arg0) {
        // Байткод инструкций: 14
        // Числовые константы: 1.00001, 0.99999
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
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
        // Байткод инструкций: 38
        // Вызовы методов: com.sun.javafx.geom.transform.Affine3D._matround
        // Доступ к полям: com.sun.javafx.geom.transform.Affine3D.mxx, com.sun.javafx.geom.transform.Affine3D.mxy, com.sun.javafx.geom.transform.Affine3D.mxz, com.sun.javafx.geom.transform.Affine3D.mxt, com.sun.javafx.geom.transform.Affine3D.myx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.transform.BaseTransform deriveWithNewTransform(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.geom.transform.Affine3D.deriveWithNewTransform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.transform.BaseTransform deriveWithConcatenation(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.geom.transform.Affine3D.deriveWithConcatenation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.transform.BaseTransform deriveWithPreConcatenation(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.geom.transform.Affine3D.deriveWithPreConcatenation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.transform.BaseTransform deriveWithConcatenation(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.javafx.geom.transform.Affine3D.deriveWithConcatenation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.transform.BaseTransform deriveWithPreTranslation(double arg0, double arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.geom.transform.Affine3D.deriveWithPreTranslation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.transform.BaseTransform deriveWithTranslation(double arg0, double arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.geom.transform.Affine3D.deriveWithTranslation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
