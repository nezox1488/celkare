package javafx.scene.transform;

// Декомпилировано с демаппингом из: javafx/scene/transform/Rotate.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class Rotate extends javafx.scene.transform.Transform {

    // ========== ПОЛЯ ==========
    public static final javafx.geometry.Point3D X_AXIS;
    public static final javafx.geometry.Point3D Y_AXIS;
    public static final javafx.geometry.Point3D Z_AXIS;
    private javafx.scene.transform.Rotate$MatrixCache cache;
    private javafx.scene.transform.Rotate$MatrixCache inverseCache;
    private javafx.beans.property.DoubleProperty angle;
    private javafx.beans.property.DoubleProperty pivotX;
    private javafx.beans.property.DoubleProperty pivotY;
    private javafx.beans.property.DoubleProperty pivotZ;
    private javafx.beans.property.ObjectProperty axis;

    // ========== МЕТОДЫ ==========

    public Rotate() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.transform.Transform.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Rotate(double arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.transform.Transform.<init>, javafx.scene.transform.Rotate.setAngle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Rotate(double arg0, javafx.geometry.Point3D arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.scene.transform.Transform.<init>, javafx.scene.transform.Rotate.setAngle, javafx.scene.transform.Rotate.setAxis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Rotate(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.transform.Transform.<init>, javafx.scene.transform.Rotate.setAngle, javafx.scene.transform.Rotate.setPivotX, javafx.scene.transform.Rotate.setPivotY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Rotate(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.scene.transform.Rotate.<init>, javafx.scene.transform.Rotate.setPivotZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Rotate(double arg0, double arg1, double arg2, double arg3, javafx.geometry.Point3D arg4) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.transform.Rotate.<init>, javafx.scene.transform.Rotate.setPivotZ, javafx.scene.transform.Rotate.setAxis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setAngle(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.transform.Rotate.angleProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getAngle() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.transform.Rotate.angle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty angleProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.transform.Rotate$1.<init>
        // Доступ к полям: javafx.scene.transform.Rotate.angle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setPivotX(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.transform.Rotate.pivotXProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getPivotX() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.transform.Rotate.pivotX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty pivotXProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.transform.Rotate$2.<init>
        // Доступ к полям: javafx.scene.transform.Rotate.pivotX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setPivotY(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.transform.Rotate.pivotYProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getPivotY() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.transform.Rotate.pivotY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty pivotYProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.transform.Rotate$3.<init>
        // Доступ к полям: javafx.scene.transform.Rotate.pivotY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setPivotZ(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.transform.Rotate.pivotZProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getPivotZ() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.transform.Rotate.pivotZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty pivotZProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.transform.Rotate$4.<init>
        // Доступ к полям: javafx.scene.transform.Rotate.pivotZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setAxis(javafx.geometry.Point3D arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.transform.Rotate.axisProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.geometry.Point3D getAxis() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.transform.Rotate.axis, javafx.scene.transform.Rotate.Z_AXIS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty axisProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.transform.Rotate$5.<init>
        // Доступ к полям: javafx.scene.transform.Rotate.axis, javafx.scene.transform.Rotate.Z_AXIS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double getMxx() {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.transform.Rotate.updateCache
        // Доступ к полям: javafx.scene.transform.Rotate.cache, javafx.scene.transform.Rotate$MatrixCache.mxx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getMxy() {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.transform.Rotate.updateCache
        // Доступ к полям: javafx.scene.transform.Rotate.cache, javafx.scene.transform.Rotate$MatrixCache.mxy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getMxz() {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.transform.Rotate.updateCache
        // Доступ к полям: javafx.scene.transform.Rotate.cache, javafx.scene.transform.Rotate$MatrixCache.mxz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getTx() {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.transform.Rotate.updateCache
        // Доступ к полям: javafx.scene.transform.Rotate.cache, javafx.scene.transform.Rotate$MatrixCache.tx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getMyx() {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.transform.Rotate.updateCache
        // Доступ к полям: javafx.scene.transform.Rotate.cache, javafx.scene.transform.Rotate$MatrixCache.myx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getMyy() {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.transform.Rotate.updateCache
        // Доступ к полям: javafx.scene.transform.Rotate.cache, javafx.scene.transform.Rotate$MatrixCache.myy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getMyz() {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.transform.Rotate.updateCache
        // Доступ к полям: javafx.scene.transform.Rotate.cache, javafx.scene.transform.Rotate$MatrixCache.myz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getTy() {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.transform.Rotate.updateCache
        // Доступ к полям: javafx.scene.transform.Rotate.cache, javafx.scene.transform.Rotate$MatrixCache.ty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getMzx() {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.transform.Rotate.updateCache
        // Доступ к полям: javafx.scene.transform.Rotate.cache, javafx.scene.transform.Rotate$MatrixCache.mzx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getMzy() {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.transform.Rotate.updateCache
        // Доступ к полям: javafx.scene.transform.Rotate.cache, javafx.scene.transform.Rotate$MatrixCache.mzy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getMzz() {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.transform.Rotate.updateCache
        // Доступ к полям: javafx.scene.transform.Rotate.cache, javafx.scene.transform.Rotate$MatrixCache.mzz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getTz() {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.transform.Rotate.updateCache
        // Доступ к полям: javafx.scene.transform.Rotate.cache, javafx.scene.transform.Rotate$MatrixCache.tz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    boolean computeIs2D() {
        // Байткод инструкций: 26
        // Вызовы методов: javafx.scene.transform.Rotate.getAxis, javafx.geometry.Point3D.getX, javafx.geometry.Point3D.getY, javafx.scene.transform.Rotate.getAngle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean computeIsIdentity() {
        // Байткод инструкций: 32
        // Вызовы методов: javafx.scene.transform.Rotate.getAngle, javafx.scene.transform.Rotate.getAxis, javafx.geometry.Point3D.getX, javafx.geometry.Point3D.getY, javafx.geometry.Point3D.getZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void fill2DArray(double[] arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: javafx.scene.transform.Rotate.updateCache
        // Доступ к полям: javafx.scene.transform.Rotate.cache, javafx.scene.transform.Rotate$MatrixCache.mxx, javafx.scene.transform.Rotate$MatrixCache.mxy, javafx.scene.transform.Rotate$MatrixCache.tx, javafx.scene.transform.Rotate$MatrixCache.myx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void fill3DArray(double[] arg0) {
        // Байткод инструкций: 75
        // Вызовы методов: javafx.scene.transform.Rotate.updateCache и другие...
        // Доступ к полям: javafx.scene.transform.Rotate.cache, javafx.scene.transform.Rotate$MatrixCache.mxx, javafx.scene.transform.Rotate$MatrixCache.mxy, javafx.scene.transform.Rotate$MatrixCache.mxz, javafx.scene.transform.Rotate$MatrixCache.tx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.scene.transform.Transform createConcatenation(javafx.scene.transform.Transform arg0) {
        // Байткод инструкций: 76
        // Вызовы методов: javafx.scene.transform.Rotate.getPivotX, javafx.scene.transform.Rotate.getPivotY, javafx.scene.transform.Rotate.getPivotZ, javafx.scene.transform.Rotate.getAxis, javafx.geometry.Point3D.normalize и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.scene.transform.Transform createInverse() throws javafx.scene.transform.NonInvertibleTransformException {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.scene.transform.Rotate.getAngle, javafx.scene.transform.Rotate.getPivotX, javafx.scene.transform.Rotate.getPivotY, javafx.scene.transform.Rotate.getPivotZ, javafx.scene.transform.Rotate.getAxis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.scene.transform.Rotate clone() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.transform.Rotate.getAngle, javafx.scene.transform.Rotate.getPivotX, javafx.scene.transform.Rotate.getPivotY, javafx.scene.transform.Rotate.getPivotZ, javafx.scene.transform.Rotate.getAxis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point2D transform(double arg0, double arg1) {
        // Байткод инструкций: 38
        // Вызовы методов: javafx.scene.transform.Rotate.ensureCanTransform2DPoint, javafx.scene.transform.Rotate.updateCache, javafx.geometry.Point2D.<init>
        // Доступ к полям: javafx.scene.transform.Rotate.cache, javafx.scene.transform.Rotate$MatrixCache.mxx, javafx.scene.transform.Rotate$MatrixCache.mxy, javafx.scene.transform.Rotate$MatrixCache.tx, javafx.scene.transform.Rotate$MatrixCache.myx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point3D transform(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 69
        // Вызовы методов: javafx.scene.transform.Rotate.updateCache, javafx.geometry.Point3D.<init> и другие...
        // Доступ к полям: javafx.scene.transform.Rotate.cache, javafx.scene.transform.Rotate$MatrixCache.mxx, javafx.scene.transform.Rotate$MatrixCache.mxy, javafx.scene.transform.Rotate$MatrixCache.mxz, javafx.scene.transform.Rotate$MatrixCache.tx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void transform2DPointsImpl(double[] arg0, int arg1, double[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 57
        // Вызовы методов: javafx.scene.transform.Rotate.updateCache и другие...
        // Доступ к полям: javafx.scene.transform.Rotate.cache, javafx.scene.transform.Rotate$MatrixCache.mxx, javafx.scene.transform.Rotate$MatrixCache.mxy, javafx.scene.transform.Rotate$MatrixCache.tx, javafx.scene.transform.Rotate$MatrixCache.myx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void transform3DPointsImpl(double[] arg0, int arg1, double[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 99
        // Вызовы методов: javafx.scene.transform.Rotate.updateCache и другие...
        // Доступ к полям: javafx.scene.transform.Rotate.cache, javafx.scene.transform.Rotate$MatrixCache.mxx, javafx.scene.transform.Rotate$MatrixCache.mxy, javafx.scene.transform.Rotate$MatrixCache.mxz, javafx.scene.transform.Rotate$MatrixCache.tx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.geometry.Point2D deltaTransform(double arg0, double arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: javafx.scene.transform.Rotate.ensureCanTransform2DPoint, javafx.scene.transform.Rotate.updateCache, javafx.geometry.Point2D.<init>
        // Доступ к полям: javafx.scene.transform.Rotate.cache, javafx.scene.transform.Rotate$MatrixCache.mxx, javafx.scene.transform.Rotate$MatrixCache.mxy, javafx.scene.transform.Rotate$MatrixCache.myx, javafx.scene.transform.Rotate$MatrixCache.myy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point3D deltaTransform(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 57
        // Вызовы методов: javafx.scene.transform.Rotate.updateCache, javafx.geometry.Point3D.<init> и другие...
        // Доступ к полям: javafx.scene.transform.Rotate.cache, javafx.scene.transform.Rotate$MatrixCache.mxx, javafx.scene.transform.Rotate$MatrixCache.mxy, javafx.scene.transform.Rotate$MatrixCache.mxz, javafx.scene.transform.Rotate$MatrixCache.myx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point2D inverseTransform(double arg0, double arg1) {
        // Байткод инструкций: 38
        // Вызовы методов: javafx.scene.transform.Rotate.ensureCanTransform2DPoint, javafx.scene.transform.Rotate.updateInverseCache, javafx.geometry.Point2D.<init>
        // Доступ к полям: javafx.scene.transform.Rotate.inverseCache, javafx.scene.transform.Rotate$MatrixCache.mxx, javafx.scene.transform.Rotate$MatrixCache.mxy, javafx.scene.transform.Rotate$MatrixCache.tx, javafx.scene.transform.Rotate$MatrixCache.myx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point3D inverseTransform(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 69
        // Вызовы методов: javafx.scene.transform.Rotate.updateInverseCache, javafx.geometry.Point3D.<init> и другие...
        // Доступ к полям: javafx.scene.transform.Rotate.inverseCache, javafx.scene.transform.Rotate$MatrixCache.mxx, javafx.scene.transform.Rotate$MatrixCache.mxy, javafx.scene.transform.Rotate$MatrixCache.mxz, javafx.scene.transform.Rotate$MatrixCache.tx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void inverseTransform2DPointsImpl(double[] arg0, int arg1, double[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 57
        // Вызовы методов: javafx.scene.transform.Rotate.updateInverseCache и другие...
        // Доступ к полям: javafx.scene.transform.Rotate.inverseCache, javafx.scene.transform.Rotate$MatrixCache.mxx, javafx.scene.transform.Rotate$MatrixCache.mxy, javafx.scene.transform.Rotate$MatrixCache.tx, javafx.scene.transform.Rotate$MatrixCache.myx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void inverseTransform3DPointsImpl(double[] arg0, int arg1, double[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 99
        // Вызовы методов: javafx.scene.transform.Rotate.updateInverseCache и другие...
        // Доступ к полям: javafx.scene.transform.Rotate.inverseCache, javafx.scene.transform.Rotate$MatrixCache.mxx, javafx.scene.transform.Rotate$MatrixCache.mxy, javafx.scene.transform.Rotate$MatrixCache.mxz, javafx.scene.transform.Rotate$MatrixCache.tx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.geometry.Point2D inverseDeltaTransform(double arg0, double arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: javafx.scene.transform.Rotate.ensureCanTransform2DPoint, javafx.scene.transform.Rotate.updateInverseCache, javafx.geometry.Point2D.<init>
        // Доступ к полям: javafx.scene.transform.Rotate.inverseCache, javafx.scene.transform.Rotate$MatrixCache.mxx, javafx.scene.transform.Rotate$MatrixCache.mxy, javafx.scene.transform.Rotate$MatrixCache.myx, javafx.scene.transform.Rotate$MatrixCache.myy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point3D inverseDeltaTransform(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 57
        // Вызовы методов: javafx.scene.transform.Rotate.updateInverseCache, javafx.geometry.Point3D.<init> и другие...
        // Доступ к полям: javafx.scene.transform.Rotate.inverseCache, javafx.scene.transform.Rotate$MatrixCache.mxx, javafx.scene.transform.Rotate$MatrixCache.mxy, javafx.scene.transform.Rotate$MatrixCache.mxz, javafx.scene.transform.Rotate$MatrixCache.myx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 45
        // Строковые константы: "Rotate [", "angle=", ", pivotX=" и еще 4
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, javafx.scene.transform.Rotate.getAngle, javafx.scene.transform.Rotate.getPivotX, javafx.scene.transform.Rotate.getPivotY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void apply(com.sun.javafx.geom.transform.Affine3D arg0) {
        // Байткод инструкций: 68
        // Вызовы методов: javafx.scene.transform.Rotate.getPivotX, javafx.scene.transform.Rotate.getPivotY, javafx.scene.transform.Rotate.getPivotZ, javafx.scene.transform.Rotate.getAngle, com.sun.javafx.geom.transform.Affine3D.translate и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.javafx.geom.transform.BaseTransform derive(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 75
        // Вызовы методов: javafx.scene.transform.Rotate.isIdentity, javafx.scene.transform.Rotate.getPivotX, javafx.scene.transform.Rotate.getPivotY, javafx.scene.transform.Rotate.getPivotZ, javafx.scene.transform.Rotate.getAngle и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void validate() {
        // Байткод инструкций: 16
        // Вызовы методов: javafx.scene.transform.Rotate.getAxis, javafx.scene.transform.Rotate.getAngle, javafx.scene.transform.Rotate.getPivotX, javafx.scene.transform.Rotate.getPivotY, javafx.scene.transform.Rotate.getPivotZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void transformChanged() {
        // Байткод инструкций: 10
        // Вызовы методов: javafx.scene.transform.Rotate$MatrixCache.invalidate, javafx.scene.transform.Transform.transformChanged
        // Доступ к полям: javafx.scene.transform.Rotate.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void appendTo(javafx.scene.transform.Affine arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.transform.Rotate.getAngle, javafx.scene.transform.Rotate.getPivotX, javafx.scene.transform.Rotate.getPivotY, javafx.scene.transform.Rotate.getPivotZ, javafx.scene.transform.Rotate.getAxis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void prependTo(javafx.scene.transform.Affine arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.transform.Rotate.getAngle, javafx.scene.transform.Rotate.getPivotX, javafx.scene.transform.Rotate.getPivotY, javafx.scene.transform.Rotate.getPivotZ, javafx.scene.transform.Rotate.getAxis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void updateCache() {
        // Байткод инструкций: 28
        // Вызовы методов: javafx.scene.transform.Rotate$MatrixCache.<init>, javafx.scene.transform.Rotate.getAngle, javafx.scene.transform.Rotate.getAxis, javafx.scene.transform.Rotate.getPivotX, javafx.scene.transform.Rotate.getPivotY
        // Доступ к полям: javafx.scene.transform.Rotate.cache, javafx.scene.transform.Rotate$MatrixCache.valid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void updateInverseCache() {
        // Байткод инструкций: 29
        // Вызовы методов: javafx.scene.transform.Rotate$MatrixCache.<init>, javafx.scene.transform.Rotate.getAngle, javafx.scene.transform.Rotate.getAxis, javafx.scene.transform.Rotate.getPivotX, javafx.scene.transform.Rotate.getPivotY
        // Доступ к полям: javafx.scene.transform.Rotate.inverseCache, javafx.scene.transform.Rotate$MatrixCache.valid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.scene.transform.Transform clone() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.transform.Rotate.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.transform.Rotate.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
