package javafx.scene.transform;

// Декомпилировано с демаппингом из: javafx/scene/transform/Affine.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class Affine extends javafx.scene.transform.Transform {

    // ========== ПОЛЯ ==========
    javafx.scene.transform.Affine$AffineAtomicChange atomicChange;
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
    private javafx.scene.transform.Affine$AffineElementProperty mxx;
    private javafx.scene.transform.Affine$AffineElementProperty mxy;
    private javafx.scene.transform.Affine$AffineElementProperty mxz;
    private javafx.scene.transform.Affine$AffineElementProperty field148;
    private javafx.scene.transform.Affine$AffineElementProperty myx;
    private javafx.scene.transform.Affine$AffineElementProperty myy;
    private javafx.scene.transform.Affine$AffineElementProperty myz;
    private javafx.scene.transform.Affine$AffineElementProperty field150;
    private javafx.scene.transform.Affine$AffineElementProperty mzx;
    private javafx.scene.transform.Affine$AffineElementProperty mzy;
    private javafx.scene.transform.Affine$AffineElementProperty mzz;
    private javafx.scene.transform.Affine$AffineElementProperty field89;
    private static final int[] rot90conversion;

    // ========== МЕТОДЫ ==========

    public Affine() {
        // Байткод инструкций: 18
        // Вызовы методов: javafx.scene.transform.Transform.<init>, javafx.scene.transform.Affine$AffineAtomicChange.<init>
        // Доступ к полям: javafx.scene.transform.Affine.atomicChange, javafx.scene.transform.Affine.zz, javafx.scene.transform.Affine.yy, javafx.scene.transform.Affine.xx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Affine(javafx.scene.transform.Transform arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: javafx.scene.transform.Transform.getMxx, javafx.scene.transform.Transform.getMxy, javafx.scene.transform.Transform.getMxz, javafx.scene.transform.Transform.getTx, javafx.scene.transform.Transform.getMyx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Affine(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5) {
        // Байткод инструкций: 32
        // Вызовы методов: javafx.scene.transform.Transform.<init>, javafx.scene.transform.Affine$AffineAtomicChange.<init>, javafx.scene.transform.Affine.updateState2D
        // Доступ к полям: javafx.scene.transform.Affine.atomicChange, javafx.scene.transform.Affine.xx, javafx.scene.transform.Affine.xy, javafx.scene.transform.Affine.xt, javafx.scene.transform.Affine.yx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Affine(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7, double arg8, double arg9, double arg10, double arg11) {
        // Байткод инструкций: 47
        // Вызовы методов: javafx.scene.transform.Transform.<init>, javafx.scene.transform.Affine$AffineAtomicChange.<init>, javafx.scene.transform.Affine.updateState
        // Доступ к полям: javafx.scene.transform.Affine.atomicChange, javafx.scene.transform.Affine.xx, javafx.scene.transform.Affine.xy, javafx.scene.transform.Affine.xz, javafx.scene.transform.Affine.xt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Affine(double[] arg0, javafx.scene.transform.MatrixType arg1, int arg2) {
        // Байткод инструкций: 215
        // Строковые константы: "The array is too short.", "The matrix is not affine", "The matrix is not affine"
        // Вызовы методов: javafx.scene.transform.Transform.<init>, javafx.scene.transform.Affine$AffineAtomicChange.<init>, javafx.scene.transform.MatrixType.elements, java.lang.IndexOutOfBoundsException.<init>, javafx.scene.transform.MatrixType.ordinal и другие...
        // Доступ к полям: javafx.scene.transform.Affine.atomicChange, javafx.scene.transform.Affine$13.$SwitchMap$javafx$scene$transform$MatrixType, javafx.scene.transform.Affine.xx, javafx.scene.transform.Affine.xy, javafx.scene.transform.Affine.xt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setMxx(double arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: javafx.scene.transform.Affine.postProcessChange, javafx.scene.transform.Affine.mxxProperty, javafx.beans.property.DoubleProperty.set
        // Доступ к полям: javafx.scene.transform.Affine.mxx, javafx.scene.transform.Affine.xx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getMxx() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.transform.Affine$AffineElementProperty.get
        // Доступ к полям: javafx.scene.transform.Affine.mxx, javafx.scene.transform.Affine.xx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty mxxProperty() {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.scene.transform.Affine$1.<init>
        // Доступ к полям: javafx.scene.transform.Affine.mxx, javafx.scene.transform.Affine.xx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setMxy(double arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: javafx.scene.transform.Affine.postProcessChange, javafx.scene.transform.Affine.mxyProperty, javafx.beans.property.DoubleProperty.set
        // Доступ к полям: javafx.scene.transform.Affine.mxy, javafx.scene.transform.Affine.xy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getMxy() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.transform.Affine$AffineElementProperty.get
        // Доступ к полям: javafx.scene.transform.Affine.mxy, javafx.scene.transform.Affine.xy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty mxyProperty() {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.scene.transform.Affine$2.<init>
        // Доступ к полям: javafx.scene.transform.Affine.mxy, javafx.scene.transform.Affine.xy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setMxz(double arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: javafx.scene.transform.Affine.postProcessChange, javafx.scene.transform.Affine.mxzProperty, javafx.beans.property.DoubleProperty.set
        // Доступ к полям: javafx.scene.transform.Affine.mxz, javafx.scene.transform.Affine.xz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getMxz() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.transform.Affine$AffineElementProperty.get
        // Доступ к полям: javafx.scene.transform.Affine.mxz, javafx.scene.transform.Affine.xz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty mxzProperty() {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.scene.transform.Affine$3.<init>
        // Доступ к полям: javafx.scene.transform.Affine.mxz, javafx.scene.transform.Affine.xz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setTx(double arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: javafx.scene.transform.Affine.postProcessChange, javafx.scene.transform.Affine.txProperty, javafx.beans.property.DoubleProperty.set
        // Доступ к полям: javafx.scene.transform.Affine.tx, javafx.scene.transform.Affine.xt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getTx() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.transform.Affine$AffineElementProperty.get
        // Доступ к полям: javafx.scene.transform.Affine.tx, javafx.scene.transform.Affine.xt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty txProperty() {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.scene.transform.Affine$4.<init>
        // Доступ к полям: javafx.scene.transform.Affine.tx, javafx.scene.transform.Affine.xt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setMyx(double arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: javafx.scene.transform.Affine.postProcessChange, javafx.scene.transform.Affine.myxProperty, javafx.beans.property.DoubleProperty.set
        // Доступ к полям: javafx.scene.transform.Affine.myx, javafx.scene.transform.Affine.yx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getMyx() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.transform.Affine$AffineElementProperty.get
        // Доступ к полям: javafx.scene.transform.Affine.myx, javafx.scene.transform.Affine.yx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty myxProperty() {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.scene.transform.Affine$5.<init>
        // Доступ к полям: javafx.scene.transform.Affine.myx, javafx.scene.transform.Affine.yx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setMyy(double arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: javafx.scene.transform.Affine.postProcessChange, javafx.scene.transform.Affine.myyProperty, javafx.beans.property.DoubleProperty.set
        // Доступ к полям: javafx.scene.transform.Affine.myy, javafx.scene.transform.Affine.yy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getMyy() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.transform.Affine$AffineElementProperty.get
        // Доступ к полям: javafx.scene.transform.Affine.myy, javafx.scene.transform.Affine.yy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty myyProperty() {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.scene.transform.Affine$6.<init>
        // Доступ к полям: javafx.scene.transform.Affine.myy, javafx.scene.transform.Affine.yy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setMyz(double arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: javafx.scene.transform.Affine.postProcessChange, javafx.scene.transform.Affine.myzProperty, javafx.beans.property.DoubleProperty.set
        // Доступ к полям: javafx.scene.transform.Affine.myz, javafx.scene.transform.Affine.yz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getMyz() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.transform.Affine$AffineElementProperty.get
        // Доступ к полям: javafx.scene.transform.Affine.myz, javafx.scene.transform.Affine.yz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty myzProperty() {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.scene.transform.Affine$7.<init>
        // Доступ к полям: javafx.scene.transform.Affine.myz, javafx.scene.transform.Affine.yz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setTy(double arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: javafx.scene.transform.Affine.postProcessChange, javafx.scene.transform.Affine.tyProperty, javafx.beans.property.DoubleProperty.set
        // Доступ к полям: javafx.scene.transform.Affine.ty, javafx.scene.transform.Affine.yt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getTy() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.transform.Affine$AffineElementProperty.get
        // Доступ к полям: javafx.scene.transform.Affine.ty, javafx.scene.transform.Affine.yt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty tyProperty() {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.scene.transform.Affine$8.<init>
        // Доступ к полям: javafx.scene.transform.Affine.ty, javafx.scene.transform.Affine.yt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setMzx(double arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: javafx.scene.transform.Affine.postProcessChange, javafx.scene.transform.Affine.mzxProperty, javafx.beans.property.DoubleProperty.set
        // Доступ к полям: javafx.scene.transform.Affine.mzx, javafx.scene.transform.Affine.zx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getMzx() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.transform.Affine$AffineElementProperty.get
        // Доступ к полям: javafx.scene.transform.Affine.mzx, javafx.scene.transform.Affine.zx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty mzxProperty() {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.scene.transform.Affine$9.<init>
        // Доступ к полям: javafx.scene.transform.Affine.mzx, javafx.scene.transform.Affine.zx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setMzy(double arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: javafx.scene.transform.Affine.postProcessChange, javafx.scene.transform.Affine.mzyProperty, javafx.beans.property.DoubleProperty.set
        // Доступ к полям: javafx.scene.transform.Affine.mzy, javafx.scene.transform.Affine.zy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getMzy() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.transform.Affine$AffineElementProperty.get
        // Доступ к полям: javafx.scene.transform.Affine.mzy, javafx.scene.transform.Affine.zy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty mzyProperty() {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.scene.transform.Affine$10.<init>
        // Доступ к полям: javafx.scene.transform.Affine.mzy, javafx.scene.transform.Affine.zy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setMzz(double arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: javafx.scene.transform.Affine.postProcessChange, javafx.scene.transform.Affine.mzzProperty, javafx.beans.property.DoubleProperty.set
        // Доступ к полям: javafx.scene.transform.Affine.mzz, javafx.scene.transform.Affine.zz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getMzz() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.transform.Affine$AffineElementProperty.get
        // Доступ к полям: javafx.scene.transform.Affine.mzz, javafx.scene.transform.Affine.zz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty mzzProperty() {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.scene.transform.Affine$11.<init>
        // Доступ к полям: javafx.scene.transform.Affine.mzz, javafx.scene.transform.Affine.zz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setTz(double arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: javafx.scene.transform.Affine.postProcessChange, javafx.scene.transform.Affine.tzProperty, javafx.beans.property.DoubleProperty.set
        // Доступ к полям: javafx.scene.transform.Affine.tz, javafx.scene.transform.Affine.zt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getTz() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.transform.Affine$AffineElementProperty.get
        // Доступ к полям: javafx.scene.transform.Affine.tz, javafx.scene.transform.Affine.zt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty tzProperty() {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.scene.transform.Affine$12.<init>
        // Доступ к полям: javafx.scene.transform.Affine.tz, javafx.scene.transform.Affine.zt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setElement(javafx.scene.transform.MatrixType arg0, int arg1, int arg2, double arg3) {
        // Байткод инструкций: 209
        // Строковые константы: "Cannot access 2D matrix of a 3..."
        // Вызовы методов: javafx.scene.transform.MatrixType.rows, javafx.scene.transform.MatrixType.columns, java.lang.IndexOutOfBoundsException.<init>, javafx.scene.transform.MatrixType.ordinal, javafx.scene.transform.Affine.stateError и другие...
        // Доступ к полям: javafx.scene.transform.Affine$13.$SwitchMap$javafx$scene$transform$MatrixType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void postProcessChange() {
        // Байткод инструкций: 10
        // Вызовы методов: javafx.scene.transform.Affine$AffineAtomicChange.runs, javafx.scene.transform.Affine.updateState, javafx.scene.transform.Affine.transformChanged
        // Доступ к полям: javafx.scene.transform.Affine.atomicChange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean computeIs2D() {
        // Байткод инструкций: 9
        // Доступ к полям: javafx.scene.transform.Affine.state3d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean computeIsIdentity() {
        // Байткод инструкций: 12
        // Доступ к полям: javafx.scene.transform.Affine.state3d, javafx.scene.transform.Affine.state2d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public double determinant() {
        // Байткод инструкций: 10
        // Вызовы методов: javafx.scene.transform.Affine.getDeterminant2D, javafx.scene.transform.Affine.getDeterminant3D
        // Доступ к полям: javafx.scene.transform.Affine.state3d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double getDeterminant2D() {
        // Байткод инструкций: 36
        // Вызовы методов: javafx.scene.transform.Affine.stateError, javafx.scene.transform.Affine.getMxx, javafx.scene.transform.Affine.getMyy, javafx.scene.transform.Affine.getMxy, javafx.scene.transform.Affine.getMyx
        // Доступ к полям: javafx.scene.transform.Affine.state2d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double getDeterminant3D() {
        // Байткод инструкций: 70
        // Вызовы методов: javafx.scene.transform.Affine.stateError, javafx.scene.transform.Affine.getMxx, javafx.scene.transform.Affine.getMyy, javafx.scene.transform.Affine.getMzz, javafx.scene.transform.Affine.getMyx и другие...
        // Доступ к полям: javafx.scene.transform.Affine.state3d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public javafx.scene.transform.Transform createConcatenation(javafx.scene.transform.Transform arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.scene.transform.Affine.clone, javafx.scene.transform.Affine.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.scene.transform.Affine createInverse() throws javafx.scene.transform.NonInvertibleTransformException {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.scene.transform.Affine.clone, javafx.scene.transform.Affine.invert
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.scene.transform.Affine clone() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.transform.Affine.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setToTransform(javafx.scene.transform.Transform arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: javafx.scene.transform.Transform.getMxx, javafx.scene.transform.Transform.getMxy, javafx.scene.transform.Transform.getMxz, javafx.scene.transform.Transform.getTx, javafx.scene.transform.Transform.getMyx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setToTransform(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5) {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.scene.transform.Affine.setToTransform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setToTransform(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7, double arg8, double arg9, double arg10, double arg11) {
        // Байткод инструкций: 45
        // Вызовы методов: javafx.scene.transform.Affine$AffineAtomicChange.start, javafx.scene.transform.Affine.setMxx, javafx.scene.transform.Affine.setMxy, javafx.scene.transform.Affine.setMxz, javafx.scene.transform.Affine.setTx
        // Доступ к полям: javafx.scene.transform.Affine.atomicChange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setToTransform(double[] arg0, javafx.scene.transform.MatrixType arg1, int arg2) {
        // Байткод инструкций: 170
        // Строковые константы: "The array is too short.", "The matrix is not affine", "The matrix is not affine"
        // Вызовы методов: javafx.scene.transform.MatrixType.elements, java.lang.IndexOutOfBoundsException.<init>, javafx.scene.transform.MatrixType.ordinal, javafx.scene.transform.Affine.stateError, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: javafx.scene.transform.Affine$13.$SwitchMap$javafx$scene$transform$MatrixType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setToIdentity() {
        // Байткод инструкций: 79
        // Вызовы методов: javafx.scene.transform.Affine$AffineAtomicChange.start, javafx.scene.transform.Affine.setMxx, javafx.scene.transform.Affine.setMxy, javafx.scene.transform.Affine.setMxz, javafx.scene.transform.Affine.setTx и другие...
        // Доступ к полям: javafx.scene.transform.Affine.atomicChange, javafx.scene.transform.Affine.state3d, javafx.scene.transform.Affine.state2d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void invert() throws javafx.scene.transform.NonInvertibleTransformException {
        // Байткод инструкций: 21
        // Вызовы методов: javafx.scene.transform.Affine$AffineAtomicChange.start, javafx.scene.transform.Affine.invert2D, javafx.scene.transform.Affine.updateState2D, javafx.scene.transform.Affine.invert3D, javafx.scene.transform.Affine.updateState
        // Доступ к полям: javafx.scene.transform.Affine.atomicChange, javafx.scene.transform.Affine.state3d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void invert2D() throws javafx.scene.transform.NonInvertibleTransformException {
        // Байткод инструкций: 331
        // Строковые константы: "Determinant is 0", "Determinant is 0", "Determinant is 0" и еще 3
        // Вызовы методов: javafx.scene.transform.Affine.stateError, javafx.scene.transform.Affine.getMxx, javafx.scene.transform.Affine.getMxy, javafx.scene.transform.Affine.getTx, javafx.scene.transform.Affine.getMyx и другие...
        // Доступ к полям: javafx.scene.transform.Affine.state2d, javafx.scene.transform.Affine.atomicChange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void invert3D() throws javafx.scene.transform.NonInvertibleTransformException {
        // Байткод инструкций: 454
        // Строковые константы: "Determinant is 0", "Determinant is 0", "Determinant is 0"
        // Вызовы методов: javafx.scene.transform.Affine.stateError, javafx.scene.transform.Affine.getTx, javafx.scene.transform.Affine.setTx, javafx.scene.transform.Affine.getTy, javafx.scene.transform.Affine.setTy и другие...
        // Доступ к полям: javafx.scene.transform.Affine.state3d, javafx.scene.transform.Affine.atomicChange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void append(javafx.scene.transform.Transform arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.transform.Transform.appendTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void append(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5) {
        // Байткод инструкций: 101
        // Вызовы методов: javafx.scene.transform.Affine$AffineAtomicChange.start, javafx.scene.transform.Affine.getMxx, javafx.scene.transform.Affine.getMxy, javafx.scene.transform.Affine.getMyx, javafx.scene.transform.Affine.getMyy и другие...
        // Доступ к полям: javafx.scene.transform.Affine.state3d, javafx.scene.transform.Affine.atomicChange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void append(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7, double arg8, double arg9, double arg10, double arg11) {
        // Байткод инструкций: 207
        // Вызовы методов: javafx.scene.transform.Affine$AffineAtomicChange.start, javafx.scene.transform.Affine.getMxx, javafx.scene.transform.Affine.getMxy, javafx.scene.transform.Affine.getMxz, javafx.scene.transform.Affine.getTx и другие...
        // Доступ к полям: javafx.scene.transform.Affine.atomicChange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void append(double[] arg0, javafx.scene.transform.MatrixType arg1, int arg2) {
        // Байткод инструкций: 170
        // Строковые константы: "The array is too short.", "The matrix is not affine", "The matrix is not affine"
        // Вызовы методов: javafx.scene.transform.MatrixType.elements, java.lang.IndexOutOfBoundsException.<init>, javafx.scene.transform.MatrixType.ordinal, javafx.scene.transform.Affine.stateError, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: javafx.scene.transform.Affine$13.$SwitchMap$javafx$scene$transform$MatrixType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void appendTo(javafx.scene.transform.Affine arg0) {
        // Байткод инструкций: 123
        // Вызовы методов: javafx.scene.transform.Affine.stateError, javafx.scene.transform.Affine.getTx, javafx.scene.transform.Affine.getTy, javafx.scene.transform.Affine.appendTranslation, javafx.scene.transform.Affine.getMxx и другие...
        // Доступ к полям: javafx.scene.transform.Affine.state3d, javafx.scene.transform.Affine.state2d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void prepend(javafx.scene.transform.Transform arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.transform.Transform.prependTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void prepend(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5) {
        // Байткод инструкций: 105
        // Вызовы методов: javafx.scene.transform.Affine$AffineAtomicChange.start, javafx.scene.transform.Affine.getMxx, javafx.scene.transform.Affine.getMxy, javafx.scene.transform.Affine.getTx, javafx.scene.transform.Affine.getMyx и другие...
        // Доступ к полям: javafx.scene.transform.Affine.state3d, javafx.scene.transform.Affine.atomicChange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void prepend(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7, double arg8, double arg9, double arg10, double arg11) {
        // Байткод инструкций: 207
        // Вызовы методов: javafx.scene.transform.Affine$AffineAtomicChange.start, javafx.scene.transform.Affine.getMxx, javafx.scene.transform.Affine.getMxy, javafx.scene.transform.Affine.getMxz, javafx.scene.transform.Affine.getTx и другие...
        // Доступ к полям: javafx.scene.transform.Affine.atomicChange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void prepend(double[] arg0, javafx.scene.transform.MatrixType arg1, int arg2) {
        // Байткод инструкций: 170
        // Строковые константы: "The array is too short.", "The matrix is not affine", "The matrix is not affine"
        // Вызовы методов: javafx.scene.transform.MatrixType.elements, java.lang.IndexOutOfBoundsException.<init>, javafx.scene.transform.MatrixType.ordinal, javafx.scene.transform.Affine.stateError, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: javafx.scene.transform.Affine$13.$SwitchMap$javafx$scene$transform$MatrixType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void prependTo(javafx.scene.transform.Affine arg0) {
        // Байткод инструкций: 123
        // Вызовы методов: javafx.scene.transform.Affine.stateError, javafx.scene.transform.Affine.getTx, javafx.scene.transform.Affine.getTy, javafx.scene.transform.Affine.prependTranslation, javafx.scene.transform.Affine.getMxx и другие...
        // Доступ к полям: javafx.scene.transform.Affine.state3d, javafx.scene.transform.Affine.state2d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void appendTranslation(double arg0, double arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.transform.Affine$AffineAtomicChange.start, javafx.scene.transform.Affine.translate2D, javafx.scene.transform.Affine$AffineAtomicChange.end
        // Доступ к полям: javafx.scene.transform.Affine.atomicChange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void appendTranslation(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.transform.Affine$AffineAtomicChange.start, javafx.scene.transform.Affine.translate3D, javafx.scene.transform.Affine$AffineAtomicChange.end
        // Доступ к полям: javafx.scene.transform.Affine.atomicChange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void translate2D(double arg0, double arg1) {
        // Байткод инструкций: 273
        // Вызовы методов: javafx.scene.transform.Affine.translate3D, javafx.scene.transform.Affine.stateError, javafx.scene.transform.Affine.getMxx, javafx.scene.transform.Affine.getMxy, javafx.scene.transform.Affine.getTx и другие...
        // Доступ к полям: javafx.scene.transform.Affine.state3d, javafx.scene.transform.Affine.state2d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void translate3D(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 249
        // Вызовы методов: javafx.scene.transform.Affine.stateError, javafx.scene.transform.Affine.translate2D, javafx.scene.transform.Affine.setTz, javafx.scene.transform.Affine.getTx, javafx.scene.transform.Affine.setTx и другие...
        // Доступ к полям: javafx.scene.transform.Affine.state3d, javafx.scene.transform.Affine.state2d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void prependTranslation(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.transform.Affine$AffineAtomicChange.start, javafx.scene.transform.Affine.preTranslate3D, javafx.scene.transform.Affine$AffineAtomicChange.end
        // Доступ к полям: javafx.scene.transform.Affine.atomicChange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void prependTranslation(double arg0, double arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.transform.Affine$AffineAtomicChange.start, javafx.scene.transform.Affine.preTranslate2D, javafx.scene.transform.Affine$AffineAtomicChange.end
        // Доступ к полям: javafx.scene.transform.Affine.atomicChange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void preTranslate2D(double arg0, double arg1) {
        // Байткод инструкций: 48
        // Вызовы методов: javafx.scene.transform.Affine.preTranslate3D, javafx.scene.transform.Affine.getTx, javafx.scene.transform.Affine.setTx, javafx.scene.transform.Affine.getTy, javafx.scene.transform.Affine.setTy
        // Доступ к полям: javafx.scene.transform.Affine.state3d, javafx.scene.transform.Affine.state2d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void preTranslate3D(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 223
        // Вызовы методов: javafx.scene.transform.Affine.stateError, javafx.scene.transform.Affine.preTranslate2D, javafx.scene.transform.Affine.setTz, javafx.scene.transform.Affine.getTx, javafx.scene.transform.Affine.setTx и другие...
        // Доступ к полям: javafx.scene.transform.Affine.state3d, javafx.scene.transform.Affine.state2d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void appendScale(double arg0, double arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.transform.Affine$AffineAtomicChange.start, javafx.scene.transform.Affine.scale2D, javafx.scene.transform.Affine$AffineAtomicChange.end
        // Доступ к полям: javafx.scene.transform.Affine.atomicChange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void appendScale(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 37
        // Вызовы методов: javafx.scene.transform.Affine$AffineAtomicChange.start, javafx.scene.transform.Affine.translate2D, javafx.scene.transform.Affine.scale2D, javafx.scene.transform.Affine$AffineAtomicChange.end
        // Доступ к полям: javafx.scene.transform.Affine.atomicChange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void appendScale(double arg0, double arg1, javafx.geometry.Point2D arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.geometry.Point2D.getX, javafx.geometry.Point2D.getY, javafx.scene.transform.Affine.appendScale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void appendScale(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.transform.Affine$AffineAtomicChange.start, javafx.scene.transform.Affine.scale3D, javafx.scene.transform.Affine$AffineAtomicChange.end
        // Доступ к полям: javafx.scene.transform.Affine.atomicChange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void appendScale(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5) {
        // Байткод инструкций: 46
        // Вызовы методов: javafx.scene.transform.Affine$AffineAtomicChange.start, javafx.scene.transform.Affine.translate3D, javafx.scene.transform.Affine.scale3D, javafx.scene.transform.Affine$AffineAtomicChange.end
        // Доступ к полям: javafx.scene.transform.Affine.atomicChange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void appendScale(double arg0, double arg1, double arg2, javafx.geometry.Point3D arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.geometry.Point3D.getX, javafx.geometry.Point3D.getY, javafx.geometry.Point3D.getZ, javafx.scene.transform.Affine.appendScale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void scale2D(double arg0, double arg1) {
        // Байткод инструкций: 151
        // Вызовы методов: javafx.scene.transform.Affine.scale3D, javafx.scene.transform.Affine.stateError, javafx.scene.transform.Affine.getMxx, javafx.scene.transform.Affine.setMxx, javafx.scene.transform.Affine.getMyy и другие...
        // Доступ к полям: javafx.scene.transform.Affine.state3d, javafx.scene.transform.Affine.state2d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void scale3D(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 247
        // Вызовы методов: javafx.scene.transform.Affine.stateError, javafx.scene.transform.Affine.scale2D, javafx.scene.transform.Affine.setMzz, javafx.scene.transform.Affine.setMxx, javafx.scene.transform.Affine.setMyy и другие...
        // Доступ к полям: javafx.scene.transform.Affine.state3d, javafx.scene.transform.Affine.state2d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void prependScale(double arg0, double arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.transform.Affine$AffineAtomicChange.start, javafx.scene.transform.Affine.preScale2D, javafx.scene.transform.Affine$AffineAtomicChange.end
        // Доступ к полям: javafx.scene.transform.Affine.atomicChange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void prependScale(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 37
        // Вызовы методов: javafx.scene.transform.Affine$AffineAtomicChange.start, javafx.scene.transform.Affine.preTranslate2D, javafx.scene.transform.Affine.preScale2D, javafx.scene.transform.Affine$AffineAtomicChange.end
        // Доступ к полям: javafx.scene.transform.Affine.atomicChange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void prependScale(double arg0, double arg1, javafx.geometry.Point2D arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.geometry.Point2D.getX, javafx.geometry.Point2D.getY, javafx.scene.transform.Affine.prependScale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void prependScale(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.transform.Affine$AffineAtomicChange.start, javafx.scene.transform.Affine.preScale3D, javafx.scene.transform.Affine$AffineAtomicChange.end
        // Доступ к полям: javafx.scene.transform.Affine.atomicChange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void prependScale(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5) {
        // Байткод инструкций: 46
        // Вызовы методов: javafx.scene.transform.Affine$AffineAtomicChange.start, javafx.scene.transform.Affine.preTranslate3D, javafx.scene.transform.Affine.preScale3D, javafx.scene.transform.Affine$AffineAtomicChange.end
        // Доступ к полям: javafx.scene.transform.Affine.atomicChange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void prependScale(double arg0, double arg1, double arg2, javafx.geometry.Point3D arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.geometry.Point3D.getX, javafx.geometry.Point3D.getY, javafx.geometry.Point3D.getZ, javafx.scene.transform.Affine.prependScale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void preScale2D(double arg0, double arg1) {
        // Байткод инструкций: 293
        // Вызовы методов: javafx.scene.transform.Affine.preScale3D, javafx.scene.transform.Affine.stateError, javafx.scene.transform.Affine.getTx, javafx.scene.transform.Affine.setTx, javafx.scene.transform.Affine.getTy и другие...
        // Доступ к полям: javafx.scene.transform.Affine.state3d, javafx.scene.transform.Affine.state2d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void preScale3D(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 345
        // Вызовы методов: javafx.scene.transform.Affine.stateError, javafx.scene.transform.Affine.preScale2D, javafx.scene.transform.Affine.setMzz, javafx.scene.transform.Affine.getTx, javafx.scene.transform.Affine.setTx и другие...
        // Доступ к полям: javafx.scene.transform.Affine.state3d, javafx.scene.transform.Affine.state2d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void appendShear(double arg0, double arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.transform.Affine$AffineAtomicChange.start, javafx.scene.transform.Affine.shear2D, javafx.scene.transform.Affine$AffineAtomicChange.end
        // Доступ к полям: javafx.scene.transform.Affine.atomicChange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void appendShear(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 37
        // Вызовы методов: javafx.scene.transform.Affine$AffineAtomicChange.start, javafx.scene.transform.Affine.translate2D, javafx.scene.transform.Affine.shear2D, javafx.scene.transform.Affine$AffineAtomicChange.end
        // Доступ к полям: javafx.scene.transform.Affine.atomicChange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void appendShear(double arg0, double arg1, javafx.geometry.Point2D arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.geometry.Point2D.getX, javafx.geometry.Point2D.getY, javafx.scene.transform.Affine.appendShear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void shear2D(double arg0, double arg1) {
        // Байткод инструкций: 149
        // Вызовы методов: javafx.scene.transform.Affine.shear3D, javafx.scene.transform.Affine.stateError, javafx.scene.transform.Affine.getMxx, javafx.scene.transform.Affine.getMxy, javafx.scene.transform.Affine.setMxx и другие...
        // Доступ к полям: javafx.scene.transform.Affine.state3d, javafx.scene.transform.Affine.state2d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void shear3D(double arg0, double arg1) {
        // Байткод инструкций: 125
        // Вызовы методов: javafx.scene.transform.Affine.stateError, javafx.scene.transform.Affine.shear2D, javafx.scene.transform.Affine.setMxy, javafx.scene.transform.Affine.setMyx, javafx.scene.transform.Affine.getMxx и другие...
        // Доступ к полям: javafx.scene.transform.Affine.state3d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void prependShear(double arg0, double arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.transform.Affine$AffineAtomicChange.start, javafx.scene.transform.Affine.preShear2D, javafx.scene.transform.Affine$AffineAtomicChange.end
        // Доступ к полям: javafx.scene.transform.Affine.atomicChange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void prependShear(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 37
        // Вызовы методов: javafx.scene.transform.Affine$AffineAtomicChange.start, javafx.scene.transform.Affine.preTranslate2D, javafx.scene.transform.Affine.preShear2D, javafx.scene.transform.Affine$AffineAtomicChange.end
        // Доступ к полям: javafx.scene.transform.Affine.atomicChange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void prependShear(double arg0, double arg1, javafx.geometry.Point2D arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.geometry.Point2D.getX, javafx.geometry.Point2D.getY, javafx.scene.transform.Affine.prependShear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void preShear2D(double arg0, double arg1) {
        // Байткод инструкций: 215
        // Вызовы методов: javafx.scene.transform.Affine.preShear3D, javafx.scene.transform.Affine.stateError, javafx.scene.transform.Affine.getTx, javafx.scene.transform.Affine.getTy, javafx.scene.transform.Affine.setTx и другие...
        // Доступ к полям: javafx.scene.transform.Affine.state3d, javafx.scene.transform.Affine.state2d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void preShear3D(double arg0, double arg1) {
        // Байткод инструкций: 212
        // Вызовы методов: javafx.scene.transform.Affine.stateError, javafx.scene.transform.Affine.preShear2D, javafx.scene.transform.Affine.getTx, javafx.scene.transform.Affine.setMxy, javafx.scene.transform.Affine.getTy и другие...
        // Доступ к полям: javafx.scene.transform.Affine.state3d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void appendRotation(double arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: javafx.scene.transform.Affine$AffineAtomicChange.start, javafx.scene.transform.Affine.rotate2D, javafx.scene.transform.Affine$AffineAtomicChange.end
        // Доступ к полям: javafx.scene.transform.Affine.atomicChange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void appendRotation(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 35
        // Вызовы методов: javafx.scene.transform.Affine$AffineAtomicChange.start, javafx.scene.transform.Affine.translate2D, javafx.scene.transform.Affine.rotate2D, javafx.scene.transform.Affine$AffineAtomicChange.end
        // Доступ к полям: javafx.scene.transform.Affine.atomicChange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void appendRotation(double arg0, javafx.geometry.Point2D arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.geometry.Point2D.getX, javafx.geometry.Point2D.getY, javafx.scene.transform.Affine.appendRotation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void appendRotation(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6) {
        // Байткод инструкций: 48
        // Вызовы методов: javafx.scene.transform.Affine$AffineAtomicChange.start, javafx.scene.transform.Affine.translate3D, javafx.scene.transform.Affine.rotate3D, javafx.scene.transform.Affine$AffineAtomicChange.end
        // Доступ к полям: javafx.scene.transform.Affine.atomicChange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void appendRotation(double arg0, double arg1, double arg2, double arg3, javafx.geometry.Point3D arg4) {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.geometry.Point3D.getX, javafx.geometry.Point3D.getY, javafx.geometry.Point3D.getZ, javafx.scene.transform.Affine.appendRotation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void appendRotation(double arg0, javafx.geometry.Point3D arg1, javafx.geometry.Point3D arg2) {
        // Байткод инструкций: 16
        // Вызовы методов: javafx.geometry.Point3D.getX, javafx.geometry.Point3D.getY, javafx.geometry.Point3D.getZ, javafx.scene.transform.Affine.appendRotation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void rotate3D(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 604
        // Вызовы методов: javafx.scene.transform.Affine.rotate3D, java.lang.Math.sqrt, java.lang.Math.toRadians, java.lang.Math.sin, java.lang.Math.cos и другие...
        // Доступ к полям: javafx.scene.transform.Affine.state3d, javafx.scene.transform.Affine.state2d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void rotate2D(double arg0) {
        // Байткод инструкций: 98
        // Числовые константы: -1.0, -1.0
        // Вызовы методов: javafx.scene.transform.Affine.rotate3D, java.lang.Math.toRadians, java.lang.Math.sin, javafx.scene.transform.Affine.rotate2D_90, javafx.scene.transform.Affine.rotate2D_270 и другие...
        // Доступ к полям: javafx.scene.transform.Affine.state3d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void rotate2D_90() {
        // Байткод инструкций: 71
        // Вызовы методов: javafx.scene.transform.Affine.getMxx, javafx.scene.transform.Affine.getMxy, javafx.scene.transform.Affine.setMxx, javafx.scene.transform.Affine.setMxy, javafx.scene.transform.Affine.getMyx и другие...
        // Доступ к полям: javafx.scene.transform.Affine.rot90conversion, javafx.scene.transform.Affine.state2d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void rotate2D_180() {
        // Байткод инструкций: 53
        // Вызовы методов: javafx.scene.transform.Affine.getMxx, javafx.scene.transform.Affine.setMxx, javafx.scene.transform.Affine.getMyy, javafx.scene.transform.Affine.setMyy, javafx.scene.transform.Affine.getMxy и другие...
        // Доступ к полям: javafx.scene.transform.Affine.state2d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void rotate2D_270() {
        // Байткод инструкций: 71
        // Вызовы методов: javafx.scene.transform.Affine.getMxx, javafx.scene.transform.Affine.getMxy, javafx.scene.transform.Affine.setMxx, javafx.scene.transform.Affine.setMxy, javafx.scene.transform.Affine.getMyx и другие...
        // Доступ к полям: javafx.scene.transform.Affine.rot90conversion, javafx.scene.transform.Affine.state2d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void rotate3D(double arg0) {
        // Байткод инструкций: 123
        // Числовые константы: -1.0, -1.0
        // Вызовы методов: javafx.scene.transform.Affine.rotate2D, java.lang.Math.toRadians, java.lang.Math.sin, javafx.scene.transform.Affine.rotate3D_90, javafx.scene.transform.Affine.rotate3D_270 и другие...
        // Доступ к полям: javafx.scene.transform.Affine.state3d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void rotate3D_90() {
        // Байткод инструкций: 64
        // Вызовы методов: javafx.scene.transform.Affine.getMxx, javafx.scene.transform.Affine.getMxy, javafx.scene.transform.Affine.setMxx, javafx.scene.transform.Affine.setMxy, javafx.scene.transform.Affine.getMyx и другие...
        // Доступ к полям: javafx.scene.transform.Affine.state3d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void rotate3D_180() {
        // Байткод инструкций: 71
        // Числовые константы: -1.0, -1.0
        // Вызовы методов: javafx.scene.transform.Affine.getMxx, javafx.scene.transform.Affine.getMyy, javafx.scene.transform.Affine.setMxx, javafx.scene.transform.Affine.setMyy, javafx.scene.transform.Affine.getMxy и другие...
        // Доступ к полям: javafx.scene.transform.Affine.state3d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void rotate3D_270() {
        // Байткод инструкций: 64
        // Вызовы методов: javafx.scene.transform.Affine.getMxx, javafx.scene.transform.Affine.getMxy, javafx.scene.transform.Affine.setMxx, javafx.scene.transform.Affine.setMxy, javafx.scene.transform.Affine.getMyx и другие...
        // Доступ к полям: javafx.scene.transform.Affine.state3d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void prependRotation(double arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: javafx.scene.transform.Affine$AffineAtomicChange.start, javafx.scene.transform.Affine.preRotate2D, javafx.scene.transform.Affine$AffineAtomicChange.end
        // Доступ к полям: javafx.scene.transform.Affine.atomicChange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void prependRotation(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 35
        // Вызовы методов: javafx.scene.transform.Affine$AffineAtomicChange.start, javafx.scene.transform.Affine.preTranslate2D, javafx.scene.transform.Affine.preRotate2D, javafx.scene.transform.Affine$AffineAtomicChange.end
        // Доступ к полям: javafx.scene.transform.Affine.atomicChange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void prependRotation(double arg0, javafx.geometry.Point2D arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.geometry.Point2D.getX, javafx.geometry.Point2D.getY, javafx.scene.transform.Affine.prependRotation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void prependRotation(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6) {
        // Байткод инструкций: 48
        // Вызовы методов: javafx.scene.transform.Affine$AffineAtomicChange.start, javafx.scene.transform.Affine.preTranslate3D, javafx.scene.transform.Affine.preRotate3D, javafx.scene.transform.Affine$AffineAtomicChange.end
        // Доступ к полям: javafx.scene.transform.Affine.atomicChange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void prependRotation(double arg0, double arg1, double arg2, double arg3, javafx.geometry.Point3D arg4) {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.geometry.Point3D.getX, javafx.geometry.Point3D.getY, javafx.geometry.Point3D.getZ, javafx.scene.transform.Affine.prependRotation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void prependRotation(double arg0, javafx.geometry.Point3D arg1, javafx.geometry.Point3D arg2) {
        // Байткод инструкций: 16
        // Вызовы методов: javafx.geometry.Point3D.getX, javafx.geometry.Point3D.getY, javafx.geometry.Point3D.getZ, javafx.scene.transform.Affine.prependRotation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void preRotate3D(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 1136
        // Вызовы методов: javafx.scene.transform.Affine.preRotate3D, java.lang.Math.sqrt, java.lang.Math.toRadians, java.lang.Math.sin, java.lang.Math.cos и другие...
        // Доступ к полям: javafx.scene.transform.Affine.state3d, javafx.scene.transform.Affine.state2d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void preRotate2D(double arg0) {
        // Байткод инструкций: 120
        // Числовые константы: -1.0, -1.0
        // Вызовы методов: javafx.scene.transform.Affine.preRotate3D, java.lang.Math.toRadians, java.lang.Math.sin, javafx.scene.transform.Affine.preRotate2D_90, javafx.scene.transform.Affine.preRotate2D_270 и другие...
        // Доступ к полям: javafx.scene.transform.Affine.state3d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void preRotate2D_90() {
        // Байткод инструкций: 82
        // Вызовы методов: javafx.scene.transform.Affine.getMxx, javafx.scene.transform.Affine.getMyx, javafx.scene.transform.Affine.setMxx, javafx.scene.transform.Affine.setMyx, javafx.scene.transform.Affine.getMxy и другие...
        // Доступ к полям: javafx.scene.transform.Affine.rot90conversion, javafx.scene.transform.Affine.state2d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void preRotate2D_180() {
        // Байткод инструкций: 87
        // Вызовы методов: javafx.scene.transform.Affine.getMxx, javafx.scene.transform.Affine.setMxx, javafx.scene.transform.Affine.getMxy, javafx.scene.transform.Affine.setMxy, javafx.scene.transform.Affine.getTx и другие...
        // Доступ к полям: javafx.scene.transform.Affine.state2d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void preRotate2D_270() {
        // Байткод инструкций: 82
        // Вызовы методов: javafx.scene.transform.Affine.getMxx, javafx.scene.transform.Affine.getMyx, javafx.scene.transform.Affine.setMxx, javafx.scene.transform.Affine.setMyx, javafx.scene.transform.Affine.getMxy и другие...
        // Доступ к полям: javafx.scene.transform.Affine.rot90conversion, javafx.scene.transform.Affine.state2d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void preRotate3D(double arg0) {
        // Байткод инструкций: 144
        // Числовые константы: -1.0, -1.0
        // Вызовы методов: javafx.scene.transform.Affine.preRotate2D, java.lang.Math.toRadians, java.lang.Math.sin, javafx.scene.transform.Affine.preRotate3D_90, javafx.scene.transform.Affine.preRotate3D_270 и другие...
        // Доступ к полям: javafx.scene.transform.Affine.state3d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void preRotate3D_90() {
        // Байткод инструкций: 75
        // Вызовы методов: javafx.scene.transform.Affine.getMxx, javafx.scene.transform.Affine.getMyx, javafx.scene.transform.Affine.setMxx, javafx.scene.transform.Affine.setMyx, javafx.scene.transform.Affine.getMxy и другие...
        // Доступ к полям: javafx.scene.transform.Affine.state3d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void preRotate3D_180() {
        // Байткод инструкций: 81
        // Числовые константы: -1.0, -1.0
        // Вызовы методов: javafx.scene.transform.Affine.getMxx, javafx.scene.transform.Affine.getMyy, javafx.scene.transform.Affine.setMxx, javafx.scene.transform.Affine.setMyy, javafx.scene.transform.Affine.getTx и другие...
        // Доступ к полям: javafx.scene.transform.Affine.state3d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void preRotate3D_270() {
        // Байткод инструкций: 75
        // Вызовы методов: javafx.scene.transform.Affine.getMxx, javafx.scene.transform.Affine.getMyx, javafx.scene.transform.Affine.setMxx, javafx.scene.transform.Affine.setMyx, javafx.scene.transform.Affine.getMxy и другие...
        // Доступ к полям: javafx.scene.transform.Affine.state3d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.geometry.Point2D transform(double arg0, double arg1) {
        // Байткод инструкций: 143
        // Вызовы методов: javafx.scene.transform.Affine.ensureCanTransform2DPoint, javafx.scene.transform.Affine.stateError, javafx.scene.transform.Affine.getMxx, javafx.scene.transform.Affine.getMxy, javafx.scene.transform.Affine.getTx и другие...
        // Доступ к полям: javafx.scene.transform.Affine.state2d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point3D transform(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 271
        // Вызовы методов: javafx.scene.transform.Affine.stateError, javafx.scene.transform.Affine.getMxx, javafx.scene.transform.Affine.getMxy, javafx.scene.transform.Affine.getTx, javafx.scene.transform.Affine.getMyx и другие...
        // Доступ к полям: javafx.scene.transform.Affine.state3d, javafx.scene.transform.Affine.state2d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void transform2DPointsImpl(double[] arg0, int arg1, double[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 331
        // Вызовы методов: javafx.scene.transform.Affine.stateError, javafx.scene.transform.Affine.getMxx, javafx.scene.transform.Affine.getMxy, javafx.scene.transform.Affine.getTx, javafx.scene.transform.Affine.getMyx и другие...
        // Доступ к полям: javafx.scene.transform.Affine.state2d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void transform3DPointsImpl(double[] arg0, int arg1, double[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 659
        // Вызовы методов: javafx.scene.transform.Affine.stateError, javafx.scene.transform.Affine.getMxx, javafx.scene.transform.Affine.getMxy, javafx.scene.transform.Affine.getTx, javafx.scene.transform.Affine.getMyx и другие...
        // Доступ к полям: javafx.scene.transform.Affine.state3d, javafx.scene.transform.Affine.state2d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.geometry.Point2D deltaTransform(double arg0, double arg1) {
        // Байткод инструкций: 63
        // Вызовы методов: javafx.scene.transform.Affine.ensureCanTransform2DPoint, javafx.scene.transform.Affine.stateError, javafx.scene.transform.Affine.getMxx, javafx.scene.transform.Affine.getMxy, javafx.scene.transform.Affine.getMyx и другие...
        // Доступ к полям: javafx.scene.transform.Affine.state2d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point3D deltaTransform(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 143
        // Вызовы методов: javafx.scene.transform.Affine.stateError, javafx.scene.transform.Affine.getMxx, javafx.scene.transform.Affine.getMxy, javafx.scene.transform.Affine.getMyx, javafx.scene.transform.Affine.getMyy и другие...
        // Доступ к полям: javafx.scene.transform.Affine.state3d, javafx.scene.transform.Affine.state2d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point2D inverseTransform(double arg0, double arg1) throws javafx.scene.transform.NonInvertibleTransformException {
        // Байткод инструкций: 195
        // Строковые константы: "Determinant is 0", "Determinant is 0", "Determinant is 0" и еще 1
        // Вызовы методов: javafx.scene.transform.Affine.ensureCanTransform2DPoint, javafx.scene.transform.Transform.inverseTransform, javafx.scene.transform.Affine.getMxy, javafx.scene.transform.Affine.getMyx, javafx.scene.transform.NonInvertibleTransformException.<init> и другие...
        // Доступ к полям: javafx.scene.transform.Affine.state2d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point3D inverseTransform(double arg0, double arg1, double arg2) throws javafx.scene.transform.NonInvertibleTransformException {
        // Байткод инструкций: 341
        // Строковые константы: "Determinant is 0", "Determinant is 0", "Determinant is 0" и еще 3
        // Вызовы методов: javafx.scene.transform.Affine.stateError, javafx.scene.transform.Transform.inverseTransform, javafx.scene.transform.Affine.getMxy, javafx.scene.transform.Affine.getMyx, javafx.scene.transform.NonInvertibleTransformException.<init> и другие...
        // Доступ к полям: javafx.scene.transform.Affine.state3d, javafx.scene.transform.Affine.state2d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void inverseTransform2DPointsImpl(double[] arg0, int arg1, double[] arg2, int arg3, int arg4) throws javafx.scene.transform.NonInvertibleTransformException {
        // Байткод инструкций: 342
        // Строковые константы: "Determinant is 0", "Determinant is 0", "Determinant is 0" и еще 1
        // Вызовы методов: javafx.scene.transform.Transform.inverseTransform2DPointsImpl, javafx.scene.transform.Affine.getMxy, javafx.scene.transform.Affine.getTx, javafx.scene.transform.Affine.getMyx, javafx.scene.transform.Affine.getTy и другие...
        // Доступ к полям: javafx.scene.transform.Affine.state2d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void inverseTransform3DPointsImpl(double[] arg0, int arg1, double[] arg2, int arg3, int arg4) throws javafx.scene.transform.NonInvertibleTransformException {
        // Байткод инструкций: 642
        // Строковые константы: "Determinant is 0", "Determinant is 0", "Determinant is 0" и еще 3
        // Вызовы методов: javafx.scene.transform.Affine.stateError, javafx.scene.transform.Transform.inverseTransform3DPointsImpl, javafx.scene.transform.Affine.getMxy, javafx.scene.transform.Affine.getTx, javafx.scene.transform.Affine.getMyx и другие...
        // Доступ к полям: javafx.scene.transform.Affine.state3d, javafx.scene.transform.Affine.state2d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.geometry.Point2D inverseDeltaTransform(double arg0, double arg1) throws javafx.scene.transform.NonInvertibleTransformException {
        // Байткод инструкций: 90
        // Строковые константы: "Determinant is 0", "Determinant is 0"
        // Вызовы методов: javafx.scene.transform.Affine.ensureCanTransform2DPoint, javafx.scene.transform.Transform.inverseDeltaTransform, javafx.scene.transform.Affine.getMxy, javafx.scene.transform.Affine.getMyx, javafx.scene.transform.NonInvertibleTransformException.<init> и другие...
        // Доступ к полям: javafx.scene.transform.Affine.state2d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point3D inverseDeltaTransform(double arg0, double arg1, double arg2) throws javafx.scene.transform.NonInvertibleTransformException {
        // Байткод инструкций: 161
        // Строковые константы: "Determinant is 0", "Determinant is 0", "Determinant is 0"
        // Вызовы методов: javafx.scene.transform.Affine.stateError, javafx.scene.transform.Transform.inverseDeltaTransform, javafx.scene.transform.Affine.getMxy, javafx.scene.transform.Affine.getMyx, javafx.scene.transform.NonInvertibleTransformException.<init> и другие...
        // Доступ к полям: javafx.scene.transform.Affine.state3d, javafx.scene.transform.Affine.state2d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 102
        // Строковые константы: "Affine [\n", "	", ", " и еще 11
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, javafx.scene.transform.Affine.getMxx, javafx.scene.transform.Affine.getMxy, javafx.scene.transform.Affine.getMxz и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void updateState() {
        // Байткод инструкций: 90
        // Вызовы методов: javafx.scene.transform.Affine.updateState2D, javafx.scene.transform.Affine.getMxz, javafx.scene.transform.Affine.getMyz, javafx.scene.transform.Affine.getMzx, javafx.scene.transform.Affine.getMzy и другие...
        // Доступ к полям: javafx.scene.transform.Affine.state3d, javafx.scene.transform.Affine.state2d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void updateState2D() {
        // Байткод инструкций: 110
        // Вызовы методов: javafx.scene.transform.Affine.getMxy, javafx.scene.transform.Affine.getMyx, javafx.scene.transform.Affine.getMxx, javafx.scene.transform.Affine.getMyy, javafx.scene.transform.Affine.getTx и другие...
        // Доступ к полям: javafx.scene.transform.Affine.state2d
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
        // Вызовы методов: javafx.scene.transform.Affine.getMxx, javafx.scene.transform.Affine.getMxy, javafx.scene.transform.Affine.getMxz, javafx.scene.transform.Affine.getTx, javafx.scene.transform.Affine.getMyx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.javafx.geom.transform.BaseTransform derive(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 93
        // Вызовы методов: javafx.scene.transform.Affine.stateError, javafx.scene.transform.Affine.getTx, javafx.scene.transform.Affine.getTy, com.sun.javafx.geom.transform.BaseTransform.deriveWithTranslation, javafx.scene.transform.Affine.getMxx и другие...
        // Доступ к полям: javafx.scene.transform.Affine.state3d, javafx.scene.transform.Affine.state2d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    int getState2d() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.transform.Affine.state2d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int getState3d() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.transform.Affine.state3d
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    boolean atomicChangeRuns() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.transform.Affine$AffineAtomicChange.runs
        // Доступ к полям: javafx.scene.transform.Affine.atomicChange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public javafx.scene.transform.Transform clone() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.transform.Affine.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.scene.transform.Transform createInverse() throws javafx.scene.transform.NonInvertibleTransformException {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.transform.Affine.createInverse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.transform.Affine.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
