package javafx.scene.transform;

// Декомпилировано с демаппингом из: javafx/scene/transform/Transform.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class Transform implements java.lang.Cloneable, javafx.event.EventTarget {

    // ========== ПОЛЯ ==========
    private java.lang.ref.SoftReference inverseCache;
    private com.sun.javafx.util.WeakReferenceQueue nodes;
    private javafx.scene.transform.Transform$LazyBooleanProperty type2D;
    private javafx.scene.transform.Transform$LazyBooleanProperty identity;
    private com.sun.javafx.event.EventHandlerManager internalEventDispatcher;
    private javafx.beans.property.ObjectProperty onTransformChanged;

    // ========== МЕТОДЫ ==========

    public Transform() {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Object.<init>, com.sun.javafx.util.WeakReferenceQueue.<init>
        // Доступ к полям: javafx.scene.transform.Transform.inverseCache, javafx.scene.transform.Transform.nodes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static javafx.scene.transform.Affine affine(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5) {
        // Байткод инструкций: 24
        // Вызовы методов: javafx.scene.transform.Affine.<init>, javafx.scene.transform.Affine.setMxx, javafx.scene.transform.Affine.setMxy, javafx.scene.transform.Affine.setTx, javafx.scene.transform.Affine.setMyx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.scene.transform.Affine affine(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7, double arg8, double arg9, double arg10, double arg11) {
        // Байткод инструкций: 42
        // Вызовы методов: javafx.scene.transform.Affine.<init>, javafx.scene.transform.Affine.setMxx, javafx.scene.transform.Affine.setMxy, javafx.scene.transform.Affine.setMxz, javafx.scene.transform.Affine.setTx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.scene.transform.Translate translate(double arg0, double arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.transform.Translate.<init>, javafx.scene.transform.Translate.setX, javafx.scene.transform.Translate.setY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.scene.transform.Rotate rotate(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.scene.transform.Rotate.<init>, javafx.scene.transform.Rotate.setAngle, javafx.scene.transform.Rotate.setPivotX, javafx.scene.transform.Rotate.setPivotY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.scene.transform.Scale scale(double arg0, double arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.transform.Scale.<init>, javafx.scene.transform.Scale.setX, javafx.scene.transform.Scale.setY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.scene.transform.Scale scale(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 18
        // Вызовы методов: javafx.scene.transform.Scale.<init>, javafx.scene.transform.Scale.setX, javafx.scene.transform.Scale.setY, javafx.scene.transform.Scale.setPivotX, javafx.scene.transform.Scale.setPivotY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.scene.transform.Shear shear(double arg0, double arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.transform.Shear.<init>, javafx.scene.transform.Shear.setX, javafx.scene.transform.Shear.setY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.scene.transform.Shear shear(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 18
        // Вызовы методов: javafx.scene.transform.Shear.<init>, javafx.scene.transform.Shear.setX, javafx.scene.transform.Shear.setY, javafx.scene.transform.Shear.setPivotX, javafx.scene.transform.Shear.setPivotY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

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

    public double getTx() {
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

    public double getTy() {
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

    public double getTz() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getElement(javafx.scene.transform.MatrixType arg0, int arg1, int arg2) {
        // Байткод инструкций: 165
        // Строковые константы: "Cannot access 2D matrix of a 3..."
        // Вызовы методов: javafx.scene.transform.MatrixType.rows, javafx.scene.transform.MatrixType.columns, java.lang.IndexOutOfBoundsException.<init>, javafx.scene.transform.MatrixType.ordinal, javafx.scene.transform.Transform.isType2D и другие...
        // Доступ к полям: javafx.scene.transform.Transform$5.$SwitchMap$javafx$scene$transform$MatrixType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    boolean computeIs2D() {
        // Байткод инструкций: 31
        // Вызовы методов: javafx.scene.transform.Transform.getMxz, javafx.scene.transform.Transform.getMzx, javafx.scene.transform.Transform.getMzy, javafx.scene.transform.Transform.getMzz, javafx.scene.transform.Transform.getTz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean computeIsIdentity() {
        // Байткод инструкций: 66
        // Вызовы методов: javafx.scene.transform.Transform.getMxx, javafx.scene.transform.Transform.getMxy, javafx.scene.transform.Transform.getMxz, javafx.scene.transform.Transform.getTx, javafx.scene.transform.Transform.getMyx и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public double determinant() {
        // Байткод инструкций: 51
        // Вызовы методов: javafx.scene.transform.Transform.getMyx, javafx.scene.transform.Transform.getMyy, javafx.scene.transform.Transform.getMyz, javafx.scene.transform.Transform.getMzx, javafx.scene.transform.Transform.getMzy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final boolean isType2D() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.transform.Transform.computeIs2D, javafx.scene.transform.Transform$LazyBooleanProperty.get
        // Доступ к полям: javafx.scene.transform.Transform.type2D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final javafx.beans.property.ReadOnlyBooleanProperty type2DProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.transform.Transform$2.<init>
        // Доступ к полям: javafx.scene.transform.Transform.type2D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean isIdentity() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.transform.Transform.computeIsIdentity, javafx.scene.transform.Transform$LazyBooleanProperty.get
        // Доступ к полям: javafx.scene.transform.Transform.identity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final javafx.beans.property.ReadOnlyBooleanProperty identityProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.transform.Transform$3.<init>
        // Доступ к полям: javafx.scene.transform.Transform.identity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private double transformDiff(javafx.scene.transform.Transform arg0, double arg1, double arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.transform.Transform.transform, javafx.geometry.Point2D.distance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double transformDiff(javafx.scene.transform.Transform arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 16
        // Вызовы методов: javafx.scene.transform.Transform.transform, javafx.geometry.Point3D.distance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public boolean similarTo(javafx.scene.transform.Transform arg0, javafx.geometry.Bounds arg1, double arg2) {
        // Байткод инструкций: 216
        // Вызовы методов: javafx.scene.transform.Transform.isType2D, javafx.geometry.Bounds.getMinX, javafx.geometry.Bounds.getMinY, javafx.scene.transform.Transform.transformDiff, javafx.geometry.Bounds.getMaxY и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void fill2DArray(double[] arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: javafx.scene.transform.Transform.getMxx, javafx.scene.transform.Transform.getMxy, javafx.scene.transform.Transform.getTx, javafx.scene.transform.Transform.getMyx, javafx.scene.transform.Transform.getMyy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void fill3DArray(double[] arg0) {
        // Байткод инструкций: 61
        // Вызовы методов: javafx.scene.transform.Transform.getMxx, javafx.scene.transform.Transform.getMxy, javafx.scene.transform.Transform.getMxz, javafx.scene.transform.Transform.getTx, javafx.scene.transform.Transform.getMyx и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double[] toArray(javafx.scene.transform.MatrixType arg0, double[] arg1) {
        // Байткод инструкций: 71
        // Вызовы методов: javafx.scene.transform.Transform.checkRequestedMAT, javafx.scene.transform.MatrixType.elements, javafx.scene.transform.MatrixType.ordinal, javafx.scene.transform.Transform.fill2DArray, javafx.scene.transform.Transform.fill3DArray и другие...
        // Доступ к полям: javafx.scene.transform.Transform$5.$SwitchMap$javafx$scene$transform$MatrixType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double[] toArray(javafx.scene.transform.MatrixType arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.transform.Transform.toArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double[] row(javafx.scene.transform.MatrixType arg0, int arg1, double[] arg2) {
        // Байткод инструкций: 187
        // Вызовы методов: javafx.scene.transform.Transform.checkRequestedMAT, javafx.scene.transform.MatrixType.rows, java.lang.IndexOutOfBoundsException.<init>, javafx.scene.transform.MatrixType.columns, javafx.scene.transform.MatrixType.ordinal и другие...
        // Доступ к полям: javafx.scene.transform.Transform$5.$SwitchMap$javafx$scene$transform$MatrixType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double[] row(javafx.scene.transform.MatrixType arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.transform.Transform.row
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double[] column(javafx.scene.transform.MatrixType arg0, int arg1, double[] arg2) {
        // Байткод инструкций: 299
        // Вызовы методов: javafx.scene.transform.Transform.checkRequestedMAT, javafx.scene.transform.MatrixType.columns, java.lang.IndexOutOfBoundsException.<init>, javafx.scene.transform.MatrixType.rows, javafx.scene.transform.MatrixType.ordinal и другие...
        // Доступ к полям: javafx.scene.transform.Transform$5.$SwitchMap$javafx$scene$transform$MatrixType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double[] column(javafx.scene.transform.MatrixType arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.transform.Transform.column
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.scene.transform.Transform createConcatenation(javafx.scene.transform.Transform arg0) {
        // Байткод инструкций: 217
        // Вызовы методов: javafx.scene.transform.Transform.getMxx, javafx.scene.transform.Transform.getMxy, javafx.scene.transform.Transform.getMxz, javafx.scene.transform.Transform.getTx, javafx.scene.transform.Transform.getMyx и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.scene.transform.Transform createInverse() throws javafx.scene.transform.NonInvertibleTransformException {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.transform.Transform.getInverseCache, javafx.scene.transform.Transform.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.scene.transform.Transform clone() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.scene.transform.TransformUtils.immutableTransform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point2D transform(double arg0, double arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: javafx.scene.transform.Transform.ensureCanTransform2DPoint, javafx.scene.transform.Transform.getMxx, javafx.scene.transform.Transform.getMxy, javafx.scene.transform.Transform.getTx, javafx.scene.transform.Transform.getMyx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point2D transform(javafx.geometry.Point2D arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.geometry.Point2D.getX, javafx.geometry.Point2D.getY, javafx.scene.transform.Transform.transform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point3D transform(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 55
        // Вызовы методов: javafx.scene.transform.Transform.getMxx, javafx.scene.transform.Transform.getMxy, javafx.scene.transform.Transform.getMxz, javafx.scene.transform.Transform.getTx, javafx.scene.transform.Transform.getMyx и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point3D transform(javafx.geometry.Point3D arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.geometry.Point3D.getX, javafx.geometry.Point3D.getY, javafx.geometry.Point3D.getZ, javafx.scene.transform.Transform.transform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Bounds transform(javafx.geometry.Bounds arg0) {
        // Байткод инструкций: 130
        // Вызовы методов: javafx.scene.transform.Transform.isType2D, javafx.geometry.Bounds.getMinZ, javafx.geometry.Bounds.getMaxZ, javafx.geometry.Bounds.getMinX, javafx.geometry.Bounds.getMinY и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void transform2DPointsImpl(double[] arg0, int arg1, double[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 61
        // Вызовы методов: javafx.scene.transform.Transform.getMxx, javafx.scene.transform.Transform.getMxy, javafx.scene.transform.Transform.getTx, javafx.scene.transform.Transform.getMyx, javafx.scene.transform.Transform.getMyy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void transform3DPointsImpl(double[] arg0, int arg1, double[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 109
        // Вызовы методов: javafx.scene.transform.Transform.getMxx, javafx.scene.transform.Transform.getMxy, javafx.scene.transform.Transform.getMxz, javafx.scene.transform.Transform.getTx, javafx.scene.transform.Transform.getMyx и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void transform2DPoints(double[] arg0, int arg1, double[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 36
        // Строковые константы: "Cannot transform 2D points wit..."
        // Вызовы методов: java.lang.NullPointerException.<init>, javafx.scene.transform.Transform.isType2D, java.lang.IllegalStateException.<init>, javafx.scene.transform.Transform.getFixedSrcOffset, javafx.scene.transform.Transform.transform2DPointsImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void transform3DPoints(double[] arg0, int arg1, double[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.NullPointerException.<init>, javafx.scene.transform.Transform.getFixedSrcOffset, javafx.scene.transform.Transform.transform3DPointsImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.geometry.Point2D deltaTransform(double arg0, double arg1) {
        // Байткод инструкций: 24
        // Вызовы методов: javafx.scene.transform.Transform.ensureCanTransform2DPoint, javafx.scene.transform.Transform.getMxx, javafx.scene.transform.Transform.getMxy, javafx.scene.transform.Transform.getMyx, javafx.scene.transform.Transform.getMyy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point2D deltaTransform(javafx.geometry.Point2D arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.geometry.Point2D.getX, javafx.geometry.Point2D.getY, javafx.scene.transform.Transform.deltaTransform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point3D deltaTransform(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 46
        // Вызовы методов: javafx.scene.transform.Transform.getMxx, javafx.scene.transform.Transform.getMxy, javafx.scene.transform.Transform.getMxz, javafx.scene.transform.Transform.getMyx, javafx.scene.transform.Transform.getMyy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point3D deltaTransform(javafx.geometry.Point3D arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.geometry.Point3D.getX, javafx.geometry.Point3D.getY, javafx.geometry.Point3D.getZ, javafx.scene.transform.Transform.deltaTransform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point2D inverseTransform(double arg0, double arg1) throws javafx.scene.transform.NonInvertibleTransformException {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.scene.transform.Transform.ensureCanTransform2DPoint, javafx.scene.transform.Transform.getInverseCache, javafx.scene.transform.Transform.transform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point2D inverseTransform(javafx.geometry.Point2D arg0) throws javafx.scene.transform.NonInvertibleTransformException {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.geometry.Point2D.getX, javafx.geometry.Point2D.getY, javafx.scene.transform.Transform.inverseTransform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point3D inverseTransform(double arg0, double arg1, double arg2) throws javafx.scene.transform.NonInvertibleTransformException {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.scene.transform.Transform.getInverseCache, javafx.scene.transform.Transform.transform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point3D inverseTransform(javafx.geometry.Point3D arg0) throws javafx.scene.transform.NonInvertibleTransformException {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.geometry.Point3D.getX, javafx.geometry.Point3D.getY, javafx.geometry.Point3D.getZ, javafx.scene.transform.Transform.inverseTransform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Bounds inverseTransform(javafx.geometry.Bounds arg0) throws javafx.scene.transform.NonInvertibleTransformException {
        // Байткод инструкций: 130
        // Вызовы методов: javafx.scene.transform.Transform.isType2D, javafx.geometry.Bounds.getMinZ, javafx.geometry.Bounds.getMaxZ, javafx.geometry.Bounds.getMinX, javafx.geometry.Bounds.getMinY и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void inverseTransform2DPointsImpl(double[] arg0, int arg1, double[] arg2, int arg3, int arg4) throws javafx.scene.transform.NonInvertibleTransformException {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.scene.transform.Transform.getInverseCache, javafx.scene.transform.Transform.transform2DPointsImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void inverseTransform3DPointsImpl(double[] arg0, int arg1, double[] arg2, int arg3, int arg4) throws javafx.scene.transform.NonInvertibleTransformException {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.scene.transform.Transform.getInverseCache, javafx.scene.transform.Transform.transform3DPointsImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void inverseTransform2DPoints(double[] arg0, int arg1, double[] arg2, int arg3, int arg4) throws javafx.scene.transform.NonInvertibleTransformException {
        // Байткод инструкций: 36
        // Строковые константы: "Cannot transform 2D points wit..."
        // Вызовы методов: java.lang.NullPointerException.<init>, javafx.scene.transform.Transform.isType2D, java.lang.IllegalStateException.<init>, javafx.scene.transform.Transform.getFixedSrcOffset, javafx.scene.transform.Transform.inverseTransform2DPointsImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void inverseTransform3DPoints(double[] arg0, int arg1, double[] arg2, int arg3, int arg4) throws javafx.scene.transform.NonInvertibleTransformException {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.NullPointerException.<init>, javafx.scene.transform.Transform.getFixedSrcOffset, javafx.scene.transform.Transform.inverseTransform3DPointsImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.geometry.Point2D inverseDeltaTransform(double arg0, double arg1) throws javafx.scene.transform.NonInvertibleTransformException {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.scene.transform.Transform.ensureCanTransform2DPoint, javafx.scene.transform.Transform.getInverseCache, javafx.scene.transform.Transform.deltaTransform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point2D inverseDeltaTransform(javafx.geometry.Point2D arg0) throws javafx.scene.transform.NonInvertibleTransformException {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.geometry.Point2D.getX, javafx.geometry.Point2D.getY, javafx.scene.transform.Transform.inverseDeltaTransform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point3D inverseDeltaTransform(double arg0, double arg1, double arg2) throws javafx.scene.transform.NonInvertibleTransformException {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.scene.transform.Transform.getInverseCache, javafx.scene.transform.Transform.deltaTransform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point3D inverseDeltaTransform(javafx.geometry.Point3D arg0) throws javafx.scene.transform.NonInvertibleTransformException {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.geometry.Point3D.getX, javafx.geometry.Point3D.getY, javafx.geometry.Point3D.getZ, javafx.scene.transform.Transform.inverseDeltaTransform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int getFixedSrcOffset(double[] arg0, int arg1, double[] arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.System.arraycopy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private com.sun.javafx.event.EventHandlerManager getInternalEventDispatcher() {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.javafx.event.EventHandlerManager.<init>
        // Доступ к полям: javafx.scene.transform.Transform.internalEventDispatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.event.EventDispatchChain buildEventDispatchChain(javafx.event.EventDispatchChain arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.transform.Transform.getInternalEventDispatcher, javafx.event.EventDispatchChain.append
        // Доступ к полям: javafx.scene.transform.Transform.internalEventDispatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void addEventHandler(javafx.event.EventType arg0, javafx.event.EventHandler arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.scene.transform.Transform.getInternalEventDispatcher, com.sun.javafx.event.EventHandlerManager.addEventHandler, javafx.scene.transform.Transform.validate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void removeEventHandler(javafx.event.EventType arg0, javafx.event.EventHandler arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.transform.Transform.getInternalEventDispatcher, com.sun.javafx.event.EventHandlerManager.removeEventHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void addEventFilter(javafx.event.EventType arg0, javafx.event.EventHandler arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.scene.transform.Transform.getInternalEventDispatcher, com.sun.javafx.event.EventHandlerManager.addEventFilter, javafx.scene.transform.Transform.validate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void removeEventFilter(javafx.event.EventType arg0, javafx.event.EventHandler arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.transform.Transform.getInternalEventDispatcher, com.sun.javafx.event.EventHandlerManager.removeEventFilter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setOnTransformChanged(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.scene.transform.Transform.onTransformChangedProperty, javafx.beans.property.ObjectProperty.set, javafx.scene.transform.Transform.validate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.event.EventHandler getOnTransformChanged() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.transform.Transform.onTransformChanged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty onTransformChangedProperty() {
        // Байткод инструкций: 15
        // Строковые константы: "onTransformChanged"
        // Вызовы методов: javafx.scene.transform.Transform$4.<init>
        // Доступ к полям: javafx.scene.transform.Transform.onTransformChanged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void checkRequestedMAT(javafx.scene.transform.MatrixType arg0) throws java.lang.IllegalArgumentException {
        // Байткод инструкций: 13
        // Строковые константы: "Cannot access 2D matrix for a ..."
        // Вызовы методов: javafx.scene.transform.MatrixType.is2D, javafx.scene.transform.Transform.isType2D, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void ensureCanTransform2DPoint() throws java.lang.IllegalStateException {
        // Байткод инструкций: 10
        // Строковые константы: "Cannot transform 2D point with..."
        // Вызовы методов: javafx.scene.transform.Transform.isType2D, java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void validate() {
        // Байткод инструкций: 37
        // Вызовы методов: javafx.scene.transform.Transform.getMxx, javafx.scene.transform.Transform.getMxy, javafx.scene.transform.Transform.getMxz, javafx.scene.transform.Transform.getTx, javafx.scene.transform.Transform.getMyx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract void apply(com.sun.javafx.geom.transform.Affine3D arg0);

    abstract com.sun.javafx.geom.transform.BaseTransform derive(com.sun.javafx.geom.transform.BaseTransform arg0);

    void add(javafx.scene.Node arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.util.WeakReferenceQueue.add
        // Доступ к полям: javafx.scene.transform.Transform.nodes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void remove(javafx.scene.Node arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.util.WeakReferenceQueue.remove
        // Доступ к полям: javafx.scene.transform.Transform.nodes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void transformChanged() {
        // Байткод инструкций: 45
        // Вызовы методов: com.sun.javafx.util.WeakReferenceQueue.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.sun.javafx.scene.NodeHelper.transformsChanged, javafx.scene.transform.Transform$LazyBooleanProperty.invalidate
        // Доступ к полям: javafx.scene.transform.Transform.inverseCache, javafx.scene.transform.Transform.nodes, javafx.scene.transform.Transform.type2D, javafx.scene.transform.Transform.identity, javafx.scene.transform.Transform.internalEventDispatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void appendTo(javafx.scene.transform.Affine arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: javafx.scene.transform.Transform.getMxx, javafx.scene.transform.Transform.getMxy, javafx.scene.transform.Transform.getMxz, javafx.scene.transform.Transform.getTx, javafx.scene.transform.Transform.getMyx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void prependTo(javafx.scene.transform.Affine arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: javafx.scene.transform.Transform.getMxx, javafx.scene.transform.Transform.getMxy, javafx.scene.transform.Transform.getMxz, javafx.scene.transform.Transform.getTx, javafx.scene.transform.Transform.getMyx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private javafx.scene.transform.Transform getInverseCache() throws javafx.scene.transform.NonInvertibleTransformException {
        // Байткод инструкций: 52
        // Вызовы методов: java.lang.ref.SoftReference.get, javafx.scene.transform.Transform.getMxx, javafx.scene.transform.Transform.getMxy, javafx.scene.transform.Transform.getMxz, javafx.scene.transform.Transform.getTx и другие...
        // Доступ к полям: javafx.scene.transform.Transform.inverseCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void clearInverseCache() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.ref.SoftReference.clear
        // Доступ к полям: javafx.scene.transform.Transform.inverseCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static javafx.scene.transform.Transform createImmutableTransform() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.transform.Transform$ImmutableTransform.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static javafx.scene.transform.Transform createImmutableTransform(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7, double arg8, double arg9, double arg10, double arg11) {
        // Байткод инструкций: 16
        // Вызовы методов: javafx.scene.transform.Transform$ImmutableTransform.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static javafx.scene.transform.Transform createImmutableTransform(javafx.scene.transform.Transform arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7, double arg8, double arg9, double arg10, double arg11, double arg12) {
        // Байткод инструкций: 36
        // Вызовы методов: javafx.scene.transform.Transform$ImmutableTransform.<init>, javafx.scene.transform.Transform$ImmutableTransform.setToTransform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static javafx.scene.transform.Transform createImmutableTransform(javafx.scene.transform.Transform arg0, javafx.scene.transform.Transform arg1, javafx.scene.transform.Transform arg2) {
        // Байткод инструкций: 16
        // Вызовы методов: javafx.scene.transform.Transform$ImmutableTransform.<init>, javafx.scene.transform.Transform$ImmutableTransform.setToConcatenation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.transform.Transform.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
