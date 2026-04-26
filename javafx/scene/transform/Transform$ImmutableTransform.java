package javafx.scene.transform;

// Декомпилировано с демаппингом из: javafx/scene/transform/Transform$ImmutableTransform.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class Transform$ImmutableTransform extends javafx.scene.transform.Transform {

    // ========== ПОЛЯ ==========
    private static final int APPLY_IDENTITY = 0;
    private static final int APPLY_TRANSLATE = 1;
    private static final int APPLY_SCALE = 2;
    private static final int APPLY_SHEAR = 4;
    private static final int APPLY_NON_3D = 0;
    private static final int APPLY_3D_COMPLEX = 4;
    private transient int state2d;
    private transient int state3d;
    private double field151;
    private double field152;
    private double field206;
    private double field153;
    private double field154;
    private double field207;
    private double field208;
    private double field209;
    private double field210;
    private double field211;
    private double field212;
    private double field213;

    // ========== МЕТОДЫ ==========

    Transform$ImmutableTransform() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.transform.Transform.<init>
        // Доступ к полям: javafx.scene.transform.Transform$ImmutableTransform.zz, javafx.scene.transform.Transform$ImmutableTransform.yy, javafx.scene.transform.Transform$ImmutableTransform.xx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    Transform$ImmutableTransform(javafx.scene.transform.Transform arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: javafx.scene.transform.Transform.getMxx, javafx.scene.transform.Transform.getMxy, javafx.scene.transform.Transform.getMxz, javafx.scene.transform.Transform.getTx, javafx.scene.transform.Transform.getMyx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    Transform$ImmutableTransform(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7, double arg8, double arg9, double arg10, double arg11) {
        // Байткод инструкций: 41
        // Вызовы методов: javafx.scene.transform.Transform.<init>, javafx.scene.transform.Transform$ImmutableTransform.updateState
        // Доступ к полям: javafx.scene.transform.Transform$ImmutableTransform.xx, javafx.scene.transform.Transform$ImmutableTransform.xy, javafx.scene.transform.Transform$ImmutableTransform.xz, javafx.scene.transform.Transform$ImmutableTransform.xt, javafx.scene.transform.Transform$ImmutableTransform.yx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setToTransform(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7, double arg8, double arg9, double arg10, double arg11) {
        // Байткод инструкций: 39
        // Вызовы методов: javafx.scene.transform.Transform$ImmutableTransform.updateState
        // Доступ к полям: javafx.scene.transform.Transform$ImmutableTransform.xx, javafx.scene.transform.Transform$ImmutableTransform.xy, javafx.scene.transform.Transform$ImmutableTransform.xz, javafx.scene.transform.Transform$ImmutableTransform.xt, javafx.scene.transform.Transform$ImmutableTransform.yx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setToConcatenation(javafx.scene.transform.Transform$ImmutableTransform arg0, javafx.scene.transform.Transform$ImmutableTransform arg1) {
        // Байткод инструкций: 360
        // Вызовы методов: javafx.scene.transform.Transform$ImmutableTransform.updateState2D, javafx.scene.transform.Transform$ImmutableTransform.updateState и другие...
        // Доступ к полям: javafx.scene.transform.Transform$ImmutableTransform.state3d, javafx.scene.transform.Transform$ImmutableTransform.xx, javafx.scene.transform.Transform$ImmutableTransform.xy, javafx.scene.transform.Transform$ImmutableTransform.yx, javafx.scene.transform.Transform$ImmutableTransform.yy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double getMxx() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.transform.Transform$ImmutableTransform.xx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getMxy() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.transform.Transform$ImmutableTransform.xy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getMxz() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.transform.Transform$ImmutableTransform.xz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getTx() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.transform.Transform$ImmutableTransform.xt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getMyx() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.transform.Transform$ImmutableTransform.yx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getMyy() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.transform.Transform$ImmutableTransform.yy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getMyz() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.transform.Transform$ImmutableTransform.yz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getTy() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.transform.Transform$ImmutableTransform.yt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getMzx() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.transform.Transform$ImmutableTransform.zx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getMzy() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.transform.Transform$ImmutableTransform.zy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getMzz() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.transform.Transform$ImmutableTransform.zz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getTz() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.transform.Transform$ImmutableTransform.zt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double determinant() {
        // Байткод инструкций: 101
        // Вызовы методов: javafx.scene.transform.Transform$ImmutableTransform.stateError и другие...
        // Доступ к полям: javafx.scene.transform.Transform$ImmutableTransform.state3d, javafx.scene.transform.Transform$ImmutableTransform.state2d, javafx.scene.transform.Transform$ImmutableTransform.xx, javafx.scene.transform.Transform$ImmutableTransform.yy, javafx.scene.transform.Transform$ImmutableTransform.xy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public javafx.scene.transform.Transform createConcatenation(javafx.scene.transform.Transform arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: javafx.scene.transform.Affine.<init>, javafx.scene.transform.Affine.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.scene.transform.Affine createInverse() throws javafx.scene.transform.NonInvertibleTransformException {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.scene.transform.Affine.<init>, javafx.scene.transform.Affine.invert
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.scene.transform.Transform clone() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.transform.Transform$ImmutableTransform.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point2D transform(double arg0, double arg1) {
        // Байткод инструкций: 143
        // Вызовы методов: javafx.scene.transform.Transform$ImmutableTransform.ensureCanTransform2DPoint, javafx.scene.transform.Transform$ImmutableTransform.stateError, javafx.geometry.Point2D.<init> и другие...
        // Доступ к полям: javafx.scene.transform.Transform$ImmutableTransform.state2d, javafx.scene.transform.Transform$ImmutableTransform.xx, javafx.scene.transform.Transform$ImmutableTransform.xy, javafx.scene.transform.Transform$ImmutableTransform.xt, javafx.scene.transform.Transform$ImmutableTransform.yx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point3D transform(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 271
        // Вызовы методов: javafx.scene.transform.Transform$ImmutableTransform.stateError, javafx.geometry.Point3D.<init> и другие...
        // Доступ к полям: javafx.scene.transform.Transform$ImmutableTransform.state3d, javafx.scene.transform.Transform$ImmutableTransform.state2d, javafx.scene.transform.Transform$ImmutableTransform.xx, javafx.scene.transform.Transform$ImmutableTransform.xy, javafx.scene.transform.Transform$ImmutableTransform.xt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point2D deltaTransform(double arg0, double arg1) {
        // Байткод инструкций: 63
        // Вызовы методов: javafx.scene.transform.Transform$ImmutableTransform.ensureCanTransform2DPoint, javafx.scene.transform.Transform$ImmutableTransform.stateError, javafx.geometry.Point2D.<init> и другие...
        // Доступ к полям: javafx.scene.transform.Transform$ImmutableTransform.state2d, javafx.scene.transform.Transform$ImmutableTransform.xx, javafx.scene.transform.Transform$ImmutableTransform.xy, javafx.scene.transform.Transform$ImmutableTransform.yx, javafx.scene.transform.Transform$ImmutableTransform.yy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point3D deltaTransform(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 143
        // Вызовы методов: javafx.scene.transform.Transform$ImmutableTransform.stateError, javafx.geometry.Point3D.<init> и другие...
        // Доступ к полям: javafx.scene.transform.Transform$ImmutableTransform.state3d, javafx.scene.transform.Transform$ImmutableTransform.state2d, javafx.scene.transform.Transform$ImmutableTransform.xx, javafx.scene.transform.Transform$ImmutableTransform.xy, javafx.scene.transform.Transform$ImmutableTransform.yx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point2D inverseTransform(double arg0, double arg1) throws javafx.scene.transform.NonInvertibleTransformException {
        // Байткод инструкций: 191
        // Строковые константы: "Determinant is 0", "Determinant is 0", "Determinant is 0" и еще 1
        // Вызовы методов: javafx.scene.transform.Transform$ImmutableTransform.ensureCanTransform2DPoint, javafx.scene.transform.Transform.inverseTransform, javafx.scene.transform.NonInvertibleTransformException.<init>, javafx.geometry.Point2D.<init> и другие...
        // Доступ к полям: javafx.scene.transform.Transform$ImmutableTransform.state2d, javafx.scene.transform.Transform$ImmutableTransform.xy, javafx.scene.transform.Transform$ImmutableTransform.yx, javafx.scene.transform.Transform$ImmutableTransform.yt, javafx.scene.transform.Transform$ImmutableTransform.xt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point3D inverseTransform(double arg0, double arg1, double arg2) throws javafx.scene.transform.NonInvertibleTransformException {
        // Байткод инструкций: 334
        // Строковые константы: "Determinant is 0", "Determinant is 0", "Determinant is 0" и еще 3
        // Вызовы методов: javafx.scene.transform.Transform$ImmutableTransform.stateError, javafx.scene.transform.Transform.inverseTransform, javafx.scene.transform.NonInvertibleTransformException.<init>, javafx.geometry.Point3D.<init> и другие...
        // Доступ к полям: javafx.scene.transform.Transform$ImmutableTransform.state3d, javafx.scene.transform.Transform$ImmutableTransform.state2d, javafx.scene.transform.Transform$ImmutableTransform.xy, javafx.scene.transform.Transform$ImmutableTransform.yx, javafx.scene.transform.Transform$ImmutableTransform.yt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point2D inverseDeltaTransform(double arg0, double arg1) throws javafx.scene.transform.NonInvertibleTransformException {
        // Байткод инструкций: 86
        // Строковые константы: "Determinant is 0", "Determinant is 0"
        // Вызовы методов: javafx.scene.transform.Transform$ImmutableTransform.ensureCanTransform2DPoint, javafx.scene.transform.Transform.inverseDeltaTransform, javafx.scene.transform.NonInvertibleTransformException.<init>, javafx.geometry.Point2D.<init> и другие...
        // Доступ к полям: javafx.scene.transform.Transform$ImmutableTransform.state2d, javafx.scene.transform.Transform$ImmutableTransform.xy, javafx.scene.transform.Transform$ImmutableTransform.yx, javafx.scene.transform.Transform$ImmutableTransform.xx, javafx.scene.transform.Transform$ImmutableTransform.yy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point3D inverseDeltaTransform(double arg0, double arg1, double arg2) throws javafx.scene.transform.NonInvertibleTransformException {
        // Байткод инструкций: 154
        // Строковые константы: "Determinant is 0", "Determinant is 0", "Determinant is 0"
        // Вызовы методов: javafx.scene.transform.Transform$ImmutableTransform.stateError, javafx.scene.transform.Transform.inverseDeltaTransform, javafx.scene.transform.NonInvertibleTransformException.<init>, javafx.geometry.Point3D.<init> и другие...
        // Доступ к полям: javafx.scene.transform.Transform$ImmutableTransform.state3d, javafx.scene.transform.Transform$ImmutableTransform.state2d, javafx.scene.transform.Transform$ImmutableTransform.xy, javafx.scene.transform.Transform$ImmutableTransform.yx, javafx.scene.transform.Transform$ImmutableTransform.xx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 102
        // Строковые константы: "Transform [\n", "	", ", " и еще 11
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: javafx.scene.transform.Transform$ImmutableTransform.xx, javafx.scene.transform.Transform$ImmutableTransform.xy, javafx.scene.transform.Transform$ImmutableTransform.xz, javafx.scene.transform.Transform$ImmutableTransform.xt, javafx.scene.transform.Transform$ImmutableTransform.yx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void updateState() {
        // Байткод инструкций: 90
        // Вызовы методов: javafx.scene.transform.Transform$ImmutableTransform.updateState2D и другие...
        // Доступ к полям: javafx.scene.transform.Transform$ImmutableTransform.state3d, javafx.scene.transform.Transform$ImmutableTransform.xz, javafx.scene.transform.Transform$ImmutableTransform.yz, javafx.scene.transform.Transform$ImmutableTransform.zx, javafx.scene.transform.Transform$ImmutableTransform.zy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void updateState2D() {
        // Байткод инструкций: 110
        // Доступ к полям: javafx.scene.transform.Transform$ImmutableTransform.xy, javafx.scene.transform.Transform$ImmutableTransform.yx, javafx.scene.transform.Transform$ImmutableTransform.xx, javafx.scene.transform.Transform$ImmutableTransform.yy, javafx.scene.transform.Transform$ImmutableTransform.xt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void ensureCanTransform2DPoint() throws java.lang.IllegalStateException {
        // Байткод инструкций: 10
        // Строковые константы: "Cannot transform 2D point with..."
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // Доступ к полям: javafx.scene.transform.Transform$ImmutableTransform.state3d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void stateError() {
        // Байткод инструкций: 5
        // Строковые константы: "missing case in a switch"
        // Вызовы методов: java.lang.InternalError.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void apply(com.sun.javafx.geom.transform.Affine3D arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: com.sun.javafx.geom.transform.Affine3D.concatenate
        // Доступ к полям: javafx.scene.transform.Transform$ImmutableTransform.xx, javafx.scene.transform.Transform$ImmutableTransform.xy, javafx.scene.transform.Transform$ImmutableTransform.xz, javafx.scene.transform.Transform$ImmutableTransform.xt, javafx.scene.transform.Transform$ImmutableTransform.yx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.javafx.geom.transform.BaseTransform derive(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.deriveWithConcatenation
        // Доступ к полям: javafx.scene.transform.Transform$ImmutableTransform.xx, javafx.scene.transform.Transform$ImmutableTransform.xy, javafx.scene.transform.Transform$ImmutableTransform.xz, javafx.scene.transform.Transform$ImmutableTransform.xt, javafx.scene.transform.Transform$ImmutableTransform.yx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    int getState2d() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.transform.Transform$ImmutableTransform.state2d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int getState3d() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.transform.Transform$ImmutableTransform.state3d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public javafx.scene.transform.Transform createInverse() throws javafx.scene.transform.NonInvertibleTransformException {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.transform.Transform$ImmutableTransform.createInverse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.transform.Transform$ImmutableTransform.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
