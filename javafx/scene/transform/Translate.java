package javafx.scene.transform;

// Декомпилировано с демаппингом из: javafx/scene/transform/Translate.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class Translate extends javafx.scene.transform.Transform {

    // ========== ПОЛЯ ==========
    private javafx.beans.property.DoubleProperty x;
    private javafx.beans.property.DoubleProperty y;
    private javafx.beans.property.DoubleProperty z;

    // ========== МЕТОДЫ ==========

    public Translate() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.transform.Transform.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Translate(double arg0, double arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.scene.transform.Transform.<init>, javafx.scene.transform.Translate.setX, javafx.scene.transform.Translate.setY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Translate(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.scene.transform.Translate.<init>, javafx.scene.transform.Translate.setZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setX(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.transform.Translate.xProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getX() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.transform.Translate.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty xProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.transform.Translate$1.<init>
        // Доступ к полям: javafx.scene.transform.Translate.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setY(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.transform.Translate.yProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getY() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.transform.Translate.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty yProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.transform.Translate$2.<init>
        // Доступ к полям: javafx.scene.transform.Translate.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setZ(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.transform.Translate.zProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getZ() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.transform.Translate.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty zProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.transform.Translate$3.<init>
        // Доступ к полям: javafx.scene.transform.Translate.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double getTx() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.transform.Translate.getX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getTy() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.transform.Translate.getY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getTz() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.transform.Translate.getZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    boolean computeIs2D() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.transform.Translate.getZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean computeIsIdentity() {
        // Байткод инструкций: 21
        // Вызовы методов: javafx.scene.transform.Translate.getX, javafx.scene.transform.Translate.getY, javafx.scene.transform.Translate.getZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void fill2DArray(double[] arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: javafx.scene.transform.Translate.getX, javafx.scene.transform.Translate.getY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void fill3DArray(double[] arg0) {
        // Байткод инструкций: 52
        // Вызовы методов: javafx.scene.transform.Translate.getX, javafx.scene.transform.Translate.getY, javafx.scene.transform.Translate.getZ и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.scene.transform.Transform createConcatenation(javafx.scene.transform.Transform arg0) {
        // Байткод инструкций: 207
        // Вызовы методов: javafx.scene.transform.Translate.getX, javafx.scene.transform.Translate.getY, javafx.scene.transform.Translate.getZ, javafx.scene.transform.Translate.<init>, javafx.scene.transform.Scale.getX и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.scene.transform.Translate createInverse() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.transform.Translate.getX, javafx.scene.transform.Translate.getY, javafx.scene.transform.Translate.getZ, javafx.scene.transform.Translate.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.scene.transform.Translate clone() {
        // Байткод инструкций: 10
        // Вызовы методов: javafx.scene.transform.Translate.getX, javafx.scene.transform.Translate.getY, javafx.scene.transform.Translate.getZ, javafx.scene.transform.Translate.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point2D transform(double arg0, double arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.transform.Translate.ensureCanTransform2DPoint, javafx.scene.transform.Translate.getX, javafx.scene.transform.Translate.getY, javafx.geometry.Point2D.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point3D transform(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 16
        // Вызовы методов: javafx.scene.transform.Translate.getX, javafx.scene.transform.Translate.getY, javafx.scene.transform.Translate.getZ, javafx.geometry.Point3D.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void transform2DPointsImpl(double[] arg0, int arg1, double[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 37
        // Вызовы методов: javafx.scene.transform.Translate.getX, javafx.scene.transform.Translate.getY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void transform3DPointsImpl(double[] arg0, int arg1, double[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 52
        // Вызовы методов: javafx.scene.transform.Translate.getX, javafx.scene.transform.Translate.getY, javafx.scene.transform.Translate.getZ и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.geometry.Point2D deltaTransform(double arg0, double arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.scene.transform.Translate.ensureCanTransform2DPoint, javafx.geometry.Point2D.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point2D deltaTransform(javafx.geometry.Point2D arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.NullPointerException.<init>, javafx.scene.transform.Translate.ensureCanTransform2DPoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point3D deltaTransform(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.geometry.Point3D.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point3D deltaTransform(javafx.geometry.Point3D arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.NullPointerException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point2D inverseTransform(double arg0, double arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.transform.Translate.ensureCanTransform2DPoint, javafx.scene.transform.Translate.getX, javafx.scene.transform.Translate.getY, javafx.geometry.Point2D.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point3D inverseTransform(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 16
        // Вызовы методов: javafx.scene.transform.Translate.getX, javafx.scene.transform.Translate.getY, javafx.scene.transform.Translate.getZ, javafx.geometry.Point3D.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void inverseTransform2DPointsImpl(double[] arg0, int arg1, double[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 33
        // Вызовы методов: javafx.scene.transform.Translate.getX, javafx.scene.transform.Translate.getY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void inverseTransform3DPointsImpl(double[] arg0, int arg1, double[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 46
        // Вызовы методов: javafx.scene.transform.Translate.getX, javafx.scene.transform.Translate.getY, javafx.scene.transform.Translate.getZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.geometry.Point2D inverseDeltaTransform(double arg0, double arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.scene.transform.Translate.ensureCanTransform2DPoint, javafx.geometry.Point2D.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point2D inverseDeltaTransform(javafx.geometry.Point2D arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.NullPointerException.<init>, javafx.scene.transform.Translate.ensureCanTransform2DPoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point3D inverseDeltaTransform(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.geometry.Point3D.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point3D inverseDeltaTransform(javafx.geometry.Point3D arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.NullPointerException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 31
        // Строковые константы: "Translate [", "x=", ", y=" и еще 2
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, javafx.scene.transform.Translate.getX, javafx.scene.transform.Translate.getY, javafx.scene.transform.Translate.getZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void apply(com.sun.javafx.geom.transform.Affine3D arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.scene.transform.Translate.getX, javafx.scene.transform.Translate.getY, javafx.scene.transform.Translate.getZ, com.sun.javafx.geom.transform.Affine3D.translate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.javafx.geom.transform.BaseTransform derive(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.scene.transform.Translate.getX, javafx.scene.transform.Translate.getY, javafx.scene.transform.Translate.getZ, com.sun.javafx.geom.transform.BaseTransform.deriveWithTranslation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void validate() {
        // Байткод инструкций: 10
        // Вызовы методов: javafx.scene.transform.Translate.getX, javafx.scene.transform.Translate.getY, javafx.scene.transform.Translate.getZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void appendTo(javafx.scene.transform.Affine arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.scene.transform.Translate.getTx, javafx.scene.transform.Translate.getTy, javafx.scene.transform.Translate.getTz, javafx.scene.transform.Affine.appendTranslation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void prependTo(javafx.scene.transform.Affine arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.scene.transform.Translate.getTx, javafx.scene.transform.Translate.getTy, javafx.scene.transform.Translate.getTz, javafx.scene.transform.Affine.prependTranslation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.scene.transform.Transform clone() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.transform.Translate.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.scene.transform.Transform createInverse() throws javafx.scene.transform.NonInvertibleTransformException {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.transform.Translate.createInverse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.transform.Translate.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
