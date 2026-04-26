package com.sun.javafx.geom.transform;

// Декомпилировано с демаппингом из: com/sun/javafx/geom/transform/AffineBase.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class AffineBase extends com.sun.javafx.geom.transform.BaseTransform {

    // ========== ПОЛЯ ==========
    protected static final int APPLY_IDENTITY = 0;
    protected static final int APPLY_TRANSLATE = 1;
    protected static final int APPLY_SCALE = 2;
    protected static final int APPLY_SHEAR = 4;
    protected static final int APPLY_3D = 8;
    protected static final int APPLY_2D_MASK = 7;
    protected static final int APPLY_2D_DELTA_MASK = 6;
    protected static final int HI_SHIFT = 4;
    protected static final int HI_IDENTITY = 0;
    protected static final int HI_TRANSLATE = 16;
    protected static final int HI_SCALE = 32;
    protected static final int HI_SHEAR = 64;
    protected static final int HI_3D = 128;
    protected double mxx;
    protected double myx;
    protected double mxy;
    protected double myy;
    protected double mxt;
    protected double myt;
    protected transient int state;
    protected transient int type;
    private static final int[] rot90conversion;

    // ========== МЕТОДЫ ==========

    public AffineBase() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected static void stateError() {
        // Байткод инструкций: 5
        // Строковые константы: "missing case in transform stat..."
        // Вызовы методов: java.lang.InternalError.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void updateState() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.geom.transform.AffineBase.updateState2D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void updateState2D() {
        // Байткод инструкций: 124
        // Доступ к полям: com.sun.javafx.geom.transform.AffineBase.mxy, com.sun.javafx.geom.transform.AffineBase.myx, com.sun.javafx.geom.transform.AffineBase.mxx, com.sun.javafx.geom.transform.AffineBase.myy, com.sun.javafx.geom.transform.AffineBase.mxt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getType() {
        // Байткод инструкций: 18
        // Вызовы методов: com.sun.javafx.geom.transform.AffineBase.updateState, com.sun.javafx.geom.transform.AffineBase.calculateType
        // Доступ к полям: com.sun.javafx.geom.transform.AffineBase.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int calculateType() {
        // Байткод инструкций: 367
        // Числовые константы: -1.0, -1.0, -1.0
        // Вызовы методов: com.sun.javafx.geom.transform.AffineBase.stateError и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.AffineBase.state, com.sun.javafx.geom.transform.AffineBase.mxx, com.sun.javafx.geom.transform.AffineBase.mxy, com.sun.javafx.geom.transform.AffineBase.myx, com.sun.javafx.geom.transform.AffineBase.myy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public double getMxx() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.geom.transform.AffineBase.mxx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getMyy() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.geom.transform.AffineBase.myy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getMxy() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.geom.transform.AffineBase.mxy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getMyx() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.geom.transform.AffineBase.myx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getMxt() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.geom.transform.AffineBase.mxt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getMyt() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.geom.transform.AffineBase.myt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public boolean isIdentity() {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.javafx.geom.transform.AffineBase.getType
        // Доступ к полям: com.sun.javafx.geom.transform.AffineBase.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isTranslateOrIdentity() {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.javafx.geom.transform.AffineBase.getType
        // Доступ к полям: com.sun.javafx.geom.transform.AffineBase.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean is2D() {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.javafx.geom.transform.AffineBase.getType
        // Доступ к полям: com.sun.javafx.geom.transform.AffineBase.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public double getDeterminant() {
        // Байткод инструкций: 36
        // Вызовы методов: com.sun.javafx.geom.transform.AffineBase.stateError
        // Доступ к полям: com.sun.javafx.geom.transform.AffineBase.state, com.sun.javafx.geom.transform.AffineBase.mxx, com.sun.javafx.geom.transform.AffineBase.myy, com.sun.javafx.geom.transform.AffineBase.mxy, com.sun.javafx.geom.transform.AffineBase.myx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    protected abstract void reset3Delements();

    public void setToIdentity() {
        // Байткод инструкций: 27
        // Вызовы методов: com.sun.javafx.geom.transform.AffineBase.reset3Delements
        // Доступ к полям: com.sun.javafx.geom.transform.AffineBase.myy, com.sun.javafx.geom.transform.AffineBase.mxx, com.sun.javafx.geom.transform.AffineBase.myt, com.sun.javafx.geom.transform.AffineBase.mxt, com.sun.javafx.geom.transform.AffineBase.mxy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setTransform(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5) {
        // Байткод инструкций: 23
        // Вызовы методов: com.sun.javafx.geom.transform.AffineBase.reset3Delements, com.sun.javafx.geom.transform.AffineBase.updateState2D
        // Доступ к полям: com.sun.javafx.geom.transform.AffineBase.mxx, com.sun.javafx.geom.transform.AffineBase.myx, com.sun.javafx.geom.transform.AffineBase.mxy, com.sun.javafx.geom.transform.AffineBase.myy, com.sun.javafx.geom.transform.AffineBase.mxt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setToShear(double arg0, double arg1) {
        // Байткод инструкций: 45
        // Вызовы методов: com.sun.javafx.geom.transform.AffineBase.reset3Delements
        // Доступ к полям: com.sun.javafx.geom.transform.AffineBase.mxx, com.sun.javafx.geom.transform.AffineBase.mxy, com.sun.javafx.geom.transform.AffineBase.myx, com.sun.javafx.geom.transform.AffineBase.myy, com.sun.javafx.geom.transform.AffineBase.mxt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.Point2D transform(com.sun.javafx.geom.Point2D arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.geom.transform.AffineBase.transform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Point2D transform(com.sun.javafx.geom.Point2D arg0, com.sun.javafx.geom.Point2D arg1) {
        // Байткод инструкций: 174
        // Вызовы методов: com.sun.javafx.geom.Point2D.<init>, com.sun.javafx.geom.transform.AffineBase.stateError, com.sun.javafx.geom.Point2D.setLocation и другие...
        // Доступ к полям: com.sun.javafx.geom.Point2D.x, com.sun.javafx.geom.Point2D.y, com.sun.javafx.geom.transform.AffineBase.state, com.sun.javafx.geom.transform.AffineBase.mxx, com.sun.javafx.geom.transform.AffineBase.mxy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Vec3d transform(com.sun.javafx.geom.Vec3d arg0, com.sun.javafx.geom.Vec3d arg1) {
        // Байткод инструкций: 197
        // Вызовы методов: com.sun.javafx.geom.Vec3d.<init>, com.sun.javafx.geom.transform.AffineBase.stateError и другие...
        // Доступ к полям: com.sun.javafx.geom.Vec3d.x, com.sun.javafx.geom.Vec3d.y, com.sun.javafx.geom.Vec3d.z, com.sun.javafx.geom.transform.AffineBase.state, com.sun.javafx.geom.transform.AffineBase.mxx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Vec3d deltaTransform(com.sun.javafx.geom.Vec3d arg0, com.sun.javafx.geom.Vec3d arg1) {
        // Байткод инструкций: 97
        // Вызовы методов: com.sun.javafx.geom.Vec3d.<init>, com.sun.javafx.geom.transform.AffineBase.stateError и другие...
        // Доступ к полям: com.sun.javafx.geom.Vec3d.x, com.sun.javafx.geom.Vec3d.y, com.sun.javafx.geom.Vec3d.z, com.sun.javafx.geom.transform.AffineBase.state, com.sun.javafx.geom.transform.AffineBase.mxx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.geom.BaseBounds transform2DBounds(com.sun.javafx.geom.RectBounds arg0, com.sun.javafx.geom.RectBounds arg1) {
        // Байткод инструкций: 335
        // Вызовы методов: com.sun.javafx.geom.transform.AffineBase.stateError, com.sun.javafx.geom.RectBounds.getMinX, com.sun.javafx.geom.RectBounds.getMinY, com.sun.javafx.geom.RectBounds.getMaxX, com.sun.javafx.geom.RectBounds.getMaxY и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.AffineBase.state, com.sun.javafx.geom.transform.AffineBase.mxx, com.sun.javafx.geom.transform.AffineBase.mxy, com.sun.javafx.geom.transform.AffineBase.myx, com.sun.javafx.geom.transform.AffineBase.myy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.geom.BaseBounds transform3DBounds(com.sun.javafx.geom.BaseBounds arg0, com.sun.javafx.geom.BaseBounds arg1) {
        // Байткод инструкций: 380
        // Вызовы методов: com.sun.javafx.geom.transform.AffineBase.stateError, com.sun.javafx.geom.BaseBounds.getMinX, com.sun.javafx.geom.BaseBounds.getMinY, com.sun.javafx.geom.BaseBounds.getMinZ, com.sun.javafx.geom.BaseBounds.getMaxX и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.AffineBase.state, com.sun.javafx.geom.transform.AffineBase.mxx, com.sun.javafx.geom.transform.AffineBase.mxy, com.sun.javafx.geom.transform.AffineBase.myx, com.sun.javafx.geom.transform.AffineBase.myy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.BaseBounds transform(com.sun.javafx.geom.BaseBounds arg0, com.sun.javafx.geom.BaseBounds arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: com.sun.javafx.geom.BaseBounds.getBoundsType, com.sun.javafx.geom.transform.AffineBase.transform3DBounds, com.sun.javafx.geom.transform.AffineBase.transform2DBounds
        // Доступ к полям: com.sun.javafx.geom.BaseBounds$BoundsType.RECTANGLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void transform(com.sun.javafx.geom.Rectangle arg0, com.sun.javafx.geom.Rectangle arg1) {
        // Байткод инструкций: 41
        // Вызовы методов: com.sun.javafx.geom.transform.AffineBase.stateError, com.sun.javafx.geom.RectBounds.<init>, com.sun.javafx.geom.transform.AffineBase.transform, com.sun.javafx.geom.Rectangle.setBounds, com.sun.javafx.geom.transform.Translate2D.transform
        // Доступ к полям: com.sun.javafx.geom.transform.AffineBase.state, com.sun.javafx.geom.transform.AffineBase.mxt, com.sun.javafx.geom.transform.AffineBase.myt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void transform(float[] arg0, int arg1, float[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.javafx.geom.transform.AffineBase.doTransform
        // Доступ к полям: com.sun.javafx.geom.transform.AffineBase.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void deltaTransform(float[] arg0, int arg1, float[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.javafx.geom.transform.AffineBase.doTransform
        // Доступ к полям: com.sun.javafx.geom.transform.AffineBase.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void doTransform(float[] arg0, int arg1, float[] arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 382
        // Вызовы методов: java.lang.System.arraycopy, com.sun.javafx.geom.transform.AffineBase.stateError и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.AffineBase.mxx, com.sun.javafx.geom.transform.AffineBase.mxy, com.sun.javafx.geom.transform.AffineBase.mxt, com.sun.javafx.geom.transform.AffineBase.myx, com.sun.javafx.geom.transform.AffineBase.myy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void transform(double[] arg0, int arg1, double[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.javafx.geom.transform.AffineBase.doTransform
        // Доступ к полям: com.sun.javafx.geom.transform.AffineBase.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void deltaTransform(double[] arg0, int arg1, double[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.javafx.geom.transform.AffineBase.doTransform
        // Доступ к полям: com.sun.javafx.geom.transform.AffineBase.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void doTransform(double[] arg0, int arg1, double[] arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 354
        // Вызовы методов: java.lang.System.arraycopy, com.sun.javafx.geom.transform.AffineBase.stateError и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.AffineBase.mxx, com.sun.javafx.geom.transform.AffineBase.mxy, com.sun.javafx.geom.transform.AffineBase.mxt, com.sun.javafx.geom.transform.AffineBase.myx, com.sun.javafx.geom.transform.AffineBase.myy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void transform(float[] arg0, int arg1, double[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 354
        // Вызовы методов: com.sun.javafx.geom.transform.AffineBase.stateError и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.AffineBase.state, com.sun.javafx.geom.transform.AffineBase.mxx, com.sun.javafx.geom.transform.AffineBase.mxy, com.sun.javafx.geom.transform.AffineBase.mxt, com.sun.javafx.geom.transform.AffineBase.myx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void transform(double[] arg0, int arg1, float[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 354
        // Вызовы методов: com.sun.javafx.geom.transform.AffineBase.stateError и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.AffineBase.state, com.sun.javafx.geom.transform.AffineBase.mxx, com.sun.javafx.geom.transform.AffineBase.mxy, com.sun.javafx.geom.transform.AffineBase.mxt, com.sun.javafx.geom.transform.AffineBase.myx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.Point2D inverseTransform(com.sun.javafx.geom.Point2D arg0, com.sun.javafx.geom.Point2D arg1) throws com.sun.javafx.geom.transform.NoninvertibleTransformException {
        // Байткод инструкций: 199
        // Строковые константы: "Determinant is 0", "Determinant is 0"
        // Числовые константы: 4.9E-324
        // Вызовы методов: com.sun.javafx.geom.Point2D.<init>, com.sun.javafx.geom.transform.AffineBase.stateError, java.lang.Math.abs, com.sun.javafx.geom.transform.NoninvertibleTransformException.<init>, com.sun.javafx.geom.Point2D.setLocation и другие...
        // Доступ к полям: com.sun.javafx.geom.Point2D.x, com.sun.javafx.geom.Point2D.y, com.sun.javafx.geom.transform.AffineBase.state, com.sun.javafx.geom.transform.AffineBase.mxt, com.sun.javafx.geom.transform.AffineBase.myt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Vec3d inverseTransform(com.sun.javafx.geom.Vec3d arg0, com.sun.javafx.geom.Vec3d arg1) throws com.sun.javafx.geom.transform.NoninvertibleTransformException {
        // Байткод инструкций: 195
        // Строковые константы: "Determinant is 0", "Determinant is 0"
        // Числовые константы: 4.9E-324
        // Вызовы методов: com.sun.javafx.geom.Vec3d.<init>, com.sun.javafx.geom.transform.AffineBase.stateError, java.lang.Math.abs, com.sun.javafx.geom.transform.NoninvertibleTransformException.<init>, com.sun.javafx.geom.Vec3d.set и другие...
        // Доступ к полям: com.sun.javafx.geom.Vec3d.x, com.sun.javafx.geom.Vec3d.y, com.sun.javafx.geom.Vec3d.z, com.sun.javafx.geom.transform.AffineBase.state, com.sun.javafx.geom.transform.AffineBase.mxt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Vec3d inverseDeltaTransform(com.sun.javafx.geom.Vec3d arg0, com.sun.javafx.geom.Vec3d arg1) throws com.sun.javafx.geom.transform.NoninvertibleTransformException {
        // Байткод инструкций: 148
        // Строковые константы: "Determinant is 0", "Determinant is 0"
        // Числовые константы: 4.9E-324
        // Вызовы методов: com.sun.javafx.geom.Vec3d.<init>, com.sun.javafx.geom.transform.AffineBase.stateError, java.lang.Math.abs, com.sun.javafx.geom.transform.NoninvertibleTransformException.<init>, com.sun.javafx.geom.Vec3d.set и другие...
        // Доступ к полям: com.sun.javafx.geom.Vec3d.x, com.sun.javafx.geom.Vec3d.y, com.sun.javafx.geom.Vec3d.z, com.sun.javafx.geom.transform.AffineBase.state, com.sun.javafx.geom.transform.AffineBase.mxx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.geom.BaseBounds inversTransform2DBounds(com.sun.javafx.geom.RectBounds arg0, com.sun.javafx.geom.RectBounds arg1) throws com.sun.javafx.geom.transform.NoninvertibleTransformException {
        // Байткод инструкций: 429
        // Строковые константы: "Determinant is 0", "Determinant is 0", "Determinant is 0" и еще 1
        // Числовые константы: 4.9E-324
        // Вызовы методов: com.sun.javafx.geom.transform.AffineBase.stateError, java.lang.Math.abs, com.sun.javafx.geom.transform.NoninvertibleTransformException.<init>, com.sun.javafx.geom.RectBounds.getMinX, com.sun.javafx.geom.RectBounds.getMinY и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.AffineBase.state, com.sun.javafx.geom.transform.AffineBase.mxx, com.sun.javafx.geom.transform.AffineBase.myy, com.sun.javafx.geom.transform.AffineBase.mxy, com.sun.javafx.geom.transform.AffineBase.myx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.geom.BaseBounds inversTransform3DBounds(com.sun.javafx.geom.BaseBounds arg0, com.sun.javafx.geom.BaseBounds arg1) throws com.sun.javafx.geom.transform.NoninvertibleTransformException {
        // Байткод инструкций: 354
        // Строковые константы: "Determinant is 0", "Determinant is 0"
        // Числовые константы: 4.9E-324
        // Вызовы методов: com.sun.javafx.geom.transform.AffineBase.stateError, java.lang.Math.abs, com.sun.javafx.geom.transform.NoninvertibleTransformException.<init>, com.sun.javafx.geom.BaseBounds.getMinX, com.sun.javafx.geom.BaseBounds.getMinY и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.AffineBase.state, com.sun.javafx.geom.transform.AffineBase.mxx, com.sun.javafx.geom.transform.AffineBase.myy, com.sun.javafx.geom.transform.AffineBase.mxy, com.sun.javafx.geom.transform.AffineBase.myx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.BaseBounds inverseTransform(com.sun.javafx.geom.BaseBounds arg0, com.sun.javafx.geom.BaseBounds arg1) throws com.sun.javafx.geom.transform.NoninvertibleTransformException {
        // Байткод инструкций: 22
        // Вызовы методов: com.sun.javafx.geom.BaseBounds.getBoundsType, com.sun.javafx.geom.transform.AffineBase.inversTransform3DBounds, com.sun.javafx.geom.transform.AffineBase.inversTransform2DBounds
        // Доступ к полям: com.sun.javafx.geom.BaseBounds$BoundsType.RECTANGLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void inverseTransform(com.sun.javafx.geom.Rectangle arg0, com.sun.javafx.geom.Rectangle arg1) throws com.sun.javafx.geom.transform.NoninvertibleTransformException {
        // Байткод инструкций: 41
        // Вызовы методов: com.sun.javafx.geom.transform.AffineBase.stateError, com.sun.javafx.geom.RectBounds.<init>, com.sun.javafx.geom.transform.AffineBase.inverseTransform, com.sun.javafx.geom.Rectangle.setBounds, com.sun.javafx.geom.transform.Translate2D.transform
        // Доступ к полям: com.sun.javafx.geom.transform.AffineBase.state, com.sun.javafx.geom.transform.AffineBase.mxt, com.sun.javafx.geom.transform.AffineBase.myt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void inverseTransform(float[] arg0, int arg1, float[] arg2, int arg3, int arg4) throws com.sun.javafx.geom.transform.NoninvertibleTransformException {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.javafx.geom.transform.AffineBase.doInverseTransform
        // Доступ к полям: com.sun.javafx.geom.transform.AffineBase.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void inverseDeltaTransform(float[] arg0, int arg1, float[] arg2, int arg3, int arg4) throws com.sun.javafx.geom.transform.NoninvertibleTransformException {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.javafx.geom.transform.AffineBase.doInverseTransform
        // Доступ к полям: com.sun.javafx.geom.transform.AffineBase.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void doInverseTransform(float[] arg0, int arg1, float[] arg2, int arg3, int arg4, int arg5) throws com.sun.javafx.geom.transform.NoninvertibleTransformException {
        // Байткод инструкций: 494
        // Строковые константы: "Determinant is 0", "Determinant is 0", "Determinant is 0" и еще 1
        // Числовые константы: 4.9E-324, 4.9E-324
        // Вызовы методов: java.lang.System.arraycopy, com.sun.javafx.geom.transform.AffineBase.stateError, java.lang.Math.abs, com.sun.javafx.geom.transform.NoninvertibleTransformException.<init> и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.AffineBase.mxx, com.sun.javafx.geom.transform.AffineBase.mxy, com.sun.javafx.geom.transform.AffineBase.mxt, com.sun.javafx.geom.transform.AffineBase.myx, com.sun.javafx.geom.transform.AffineBase.myy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void inverseTransform(double[] arg0, int arg1, double[] arg2, int arg3, int arg4) throws com.sun.javafx.geom.transform.NoninvertibleTransformException {
        // Байткод инструкций: 467
        // Строковые константы: "Determinant is 0", "Determinant is 0", "Determinant is 0" и еще 1
        // Числовые константы: 4.9E-324, 4.9E-324
        // Вызовы методов: java.lang.System.arraycopy, com.sun.javafx.geom.transform.AffineBase.stateError, java.lang.Math.abs, com.sun.javafx.geom.transform.NoninvertibleTransformException.<init> и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.AffineBase.state, com.sun.javafx.geom.transform.AffineBase.mxx, com.sun.javafx.geom.transform.AffineBase.mxy, com.sun.javafx.geom.transform.AffineBase.mxt, com.sun.javafx.geom.transform.AffineBase.myx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.Shape createTransformedShape(com.sun.javafx.geom.Shape arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.geom.Path2D.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void translate(double arg0, double arg1) {
        // Байткод инструкций: 317
        // Вызовы методов: com.sun.javafx.geom.transform.AffineBase.stateError и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.AffineBase.state, com.sun.javafx.geom.transform.AffineBase.mxx, com.sun.javafx.geom.transform.AffineBase.mxy, com.sun.javafx.geom.transform.AffineBase.mxt, com.sun.javafx.geom.transform.AffineBase.myx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void rotate90() {
        // Байткод инструкций: 51
        // Доступ к полям: com.sun.javafx.geom.transform.AffineBase.mxx, com.sun.javafx.geom.transform.AffineBase.mxy, com.sun.javafx.geom.transform.AffineBase.myx, com.sun.javafx.geom.transform.AffineBase.myy, com.sun.javafx.geom.transform.AffineBase.rot90conversion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void rotate180() {
        // Байткод инструкций: 56
        // Доступ к полям: com.sun.javafx.geom.transform.AffineBase.mxx, com.sun.javafx.geom.transform.AffineBase.myy, com.sun.javafx.geom.transform.AffineBase.state, com.sun.javafx.geom.transform.AffineBase.mxy, com.sun.javafx.geom.transform.AffineBase.myx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void rotate270() {
        // Байткод инструкций: 51
        // Доступ к полям: com.sun.javafx.geom.transform.AffineBase.mxx, com.sun.javafx.geom.transform.AffineBase.mxy, com.sun.javafx.geom.transform.AffineBase.myx, com.sun.javafx.geom.transform.AffineBase.myy, com.sun.javafx.geom.transform.AffineBase.rot90conversion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void rotate(double arg0) {
        // Байткод инструкций: 88
        // Числовые константы: -1.0, -1.0
        // Вызовы методов: java.lang.Math.sin, com.sun.javafx.geom.transform.AffineBase.rotate90, com.sun.javafx.geom.transform.AffineBase.rotate270, java.lang.Math.cos, com.sun.javafx.geom.transform.AffineBase.rotate180 и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.AffineBase.mxx, com.sun.javafx.geom.transform.AffineBase.mxy, com.sun.javafx.geom.transform.AffineBase.myx, com.sun.javafx.geom.transform.AffineBase.myy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void scale(double arg0, double arg1) {
        // Байткод инструкций: 153
        // Вызовы методов: com.sun.javafx.geom.transform.AffineBase.stateError и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.AffineBase.state, com.sun.javafx.geom.transform.AffineBase.mxx, com.sun.javafx.geom.transform.AffineBase.myy, com.sun.javafx.geom.transform.AffineBase.mxy, com.sun.javafx.geom.transform.AffineBase.myx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void shear(double arg0, double arg1) {
        // Байткод инструкций: 149
        // Вызовы методов: com.sun.javafx.geom.transform.AffineBase.stateError, com.sun.javafx.geom.transform.AffineBase.updateState2D и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.AffineBase.state, com.sun.javafx.geom.transform.AffineBase.mxx, com.sun.javafx.geom.transform.AffineBase.mxy, com.sun.javafx.geom.transform.AffineBase.myx, com.sun.javafx.geom.transform.AffineBase.myy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void concatenate(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 513
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.getDegree, com.sun.javafx.geom.transform.BaseTransform$Degree.ordinal, com.sun.javafx.geom.transform.BaseTransform.getMxt, com.sun.javafx.geom.transform.BaseTransform.getMyt, com.sun.javafx.geom.transform.AffineBase.translate и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.AffineBase$1.$SwitchMap$com$sun$javafx$geom$transform$BaseTransform$Degree, com.sun.javafx.geom.transform.BaseTransform$Degree.AFFINE_2D, com.sun.javafx.geom.transform.AffineBase.state, com.sun.javafx.geom.transform.AffineBase.mxy, com.sun.javafx.geom.transform.AffineBase.myx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void concatenate(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5) {
        // Байткод инструкций: 87
        // Вызовы методов: com.sun.javafx.geom.transform.AffineBase.updateState и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.AffineBase.mxx, com.sun.javafx.geom.transform.AffineBase.mxy, com.sun.javafx.geom.transform.AffineBase.mxt, com.sun.javafx.geom.transform.AffineBase.myx, com.sun.javafx.geom.transform.AffineBase.myy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void invert() throws com.sun.javafx.geom.transform.NoninvertibleTransformException {
        // Байткод инструкций: 337
        // Строковые константы: "Determinant is 0", "Determinant is 0", "Determinant is 0" и еще 1
        // Числовые константы: 4.9E-324, 4.9E-324
        // Вызовы методов: com.sun.javafx.geom.transform.AffineBase.stateError, java.lang.Math.abs, com.sun.javafx.geom.transform.NoninvertibleTransformException.<init> и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.AffineBase.state, com.sun.javafx.geom.transform.AffineBase.mxx, com.sun.javafx.geom.transform.AffineBase.mxy, com.sun.javafx.geom.transform.AffineBase.mxt, com.sun.javafx.geom.transform.AffineBase.myx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
