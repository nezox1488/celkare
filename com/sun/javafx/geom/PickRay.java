package com.sun.javafx.geom;

// Декомпилировано с демаппингом из: com/sun/javafx/geom/PickRay.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class PickRay {

    // ========== ПОЛЯ ==========
    private com.sun.javafx.geom.Vec3d origin;
    private com.sun.javafx.geom.Vec3d direction;
    private double nearClip;
    private double farClip;
    static final double EPS = 9.999999747378752E-6;
    private static final double EPSILON_ABSOLUTE = 1.0E-5;

    // ========== МЕТОДЫ ==========

    public PickRay() {
        // Байткод инструкций: 19
        // Числовые константы: Infinity
        // Вызовы методов: java.lang.Object.<init>, com.sun.javafx.geom.Vec3d.<init>
        // Доступ к полям: com.sun.javafx.geom.PickRay.origin, com.sun.javafx.geom.PickRay.direction, com.sun.javafx.geom.PickRay.nearClip, com.sun.javafx.geom.PickRay.farClip
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PickRay(com.sun.javafx.geom.Vec3d arg0, com.sun.javafx.geom.Vec3d arg1, double arg2, double arg3) {
        // Байткод инструкций: 25
        // Числовые константы: Infinity
        // Вызовы методов: java.lang.Object.<init>, com.sun.javafx.geom.Vec3d.<init>, com.sun.javafx.geom.PickRay.set
        // Доступ к полям: com.sun.javafx.geom.PickRay.origin, com.sun.javafx.geom.PickRay.direction, com.sun.javafx.geom.PickRay.nearClip, com.sun.javafx.geom.PickRay.farClip
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PickRay(double arg0, double arg1, double arg2, double arg3, double arg4) {
        // Байткод инструкций: 26
        // Числовые константы: Infinity
        // Вызовы методов: java.lang.Object.<init>, com.sun.javafx.geom.Vec3d.<init>, com.sun.javafx.geom.PickRay.set
        // Доступ к полям: com.sun.javafx.geom.PickRay.origin, com.sun.javafx.geom.PickRay.direction, com.sun.javafx.geom.PickRay.nearClip, com.sun.javafx.geom.PickRay.farClip
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.sun.javafx.geom.PickRay computePerspectivePickRay(double arg0, double arg1, boolean arg2, double arg3, double arg4, double arg5, boolean arg6, com.sun.javafx.geom.transform.Affine3D arg7, double arg8, double arg9, com.sun.javafx.geom.PickRay arg10) {
        // Байткод инструкций: 98
        // Числовые константы: 2.0, 2.0, 2.0
        // Вызовы методов: com.sun.javafx.geom.PickRay.<init>, com.sun.javafx.geom.PickRay.getDirectionNoClone, java.lang.Math.tan, com.sun.javafx.geom.PickRay.getOriginNoClone, com.sun.javafx.geom.Vec3d.set и другие...
        // Доступ к полям: com.sun.javafx.geom.Vec3d.x, com.sun.javafx.geom.Vec3d.y, com.sun.javafx.geom.Vec3d.z, com.sun.javafx.geom.PickRay.nearClip, com.sun.javafx.geom.PickRay.farClip
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.javafx.geom.PickRay computeParallelPickRay(double arg0, double arg1, double arg2, com.sun.javafx.geom.transform.Affine3D arg3, double arg4, double arg5, com.sun.javafx.geom.PickRay arg6) {
        // Байткод инструкций: 34
        // Числовые константы: 2.0, 15.0
        // Вызовы методов: com.sun.javafx.geom.PickRay.<init>, java.lang.Math.toRadians, java.lang.Math.tan, com.sun.javafx.geom.PickRay.set, com.sun.javafx.geom.PickRay.transform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void set(com.sun.javafx.geom.Vec3d arg0, com.sun.javafx.geom.Vec3d arg1, double arg2, double arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.javafx.geom.PickRay.setOrigin, com.sun.javafx.geom.PickRay.setDirection
        // Доступ к полям: com.sun.javafx.geom.PickRay.nearClip, com.sun.javafx.geom.PickRay.farClip
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void set(double arg0, double arg1, double arg2, double arg3, double arg4) {
        // Байткод инструкций: 18
        // Вызовы методов: com.sun.javafx.geom.PickRay.setOrigin, com.sun.javafx.geom.PickRay.setDirection
        // Доступ к полям: com.sun.javafx.geom.PickRay.nearClip, com.sun.javafx.geom.PickRay.farClip
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setPickRay(com.sun.javafx.geom.PickRay arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.javafx.geom.PickRay.setOrigin, com.sun.javafx.geom.PickRay.setDirection
        // Доступ к полям: com.sun.javafx.geom.PickRay.origin, com.sun.javafx.geom.PickRay.direction, com.sun.javafx.geom.PickRay.nearClip, com.sun.javafx.geom.PickRay.farClip
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.PickRay copy() {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.javafx.geom.PickRay.<init>
        // Доступ к полям: com.sun.javafx.geom.PickRay.origin, com.sun.javafx.geom.PickRay.direction, com.sun.javafx.geom.PickRay.nearClip, com.sun.javafx.geom.PickRay.farClip
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setOrigin(com.sun.javafx.geom.Vec3d arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.geom.Vec3d.set
        // Доступ к полям: com.sun.javafx.geom.PickRay.origin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setOrigin(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.geom.Vec3d.set
        // Доступ к полям: com.sun.javafx.geom.PickRay.origin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.Vec3d getOrigin(com.sun.javafx.geom.Vec3d arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.javafx.geom.Vec3d.<init>, com.sun.javafx.geom.Vec3d.set
        // Доступ к полям: com.sun.javafx.geom.PickRay.origin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Vec3d getOriginNoClone() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.geom.PickRay.origin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setDirection(com.sun.javafx.geom.Vec3d arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.geom.Vec3d.set
        // Доступ к полям: com.sun.javafx.geom.PickRay.direction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setDirection(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.geom.Vec3d.set
        // Доступ к полям: com.sun.javafx.geom.PickRay.direction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.Vec3d getDirection(com.sun.javafx.geom.Vec3d arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.javafx.geom.Vec3d.<init>, com.sun.javafx.geom.Vec3d.set
        // Доступ к полям: com.sun.javafx.geom.PickRay.direction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Vec3d getDirectionNoClone() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.geom.PickRay.direction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double getNearClip() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.geom.PickRay.nearClip
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getFarClip() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.geom.PickRay.farClip
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double distance(com.sun.javafx.geom.Vec3d arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: java.lang.Math.sqrt
        // Доступ к полям: com.sun.javafx.geom.Vec3d.x, com.sun.javafx.geom.PickRay.origin, com.sun.javafx.geom.Vec3d.y, com.sun.javafx.geom.Vec3d.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public com.sun.javafx.geom.Point2D projectToZeroPlane(com.sun.javafx.geom.transform.BaseTransform arg0, boolean arg1, com.sun.javafx.geom.Vec3d arg2, com.sun.javafx.geom.Point2D arg3) {
        // Байткод инструкций: 91
        // Вызовы методов: com.sun.javafx.geom.Vec3d.<init>, com.sun.javafx.geom.transform.BaseTransform.transform, com.sun.javafx.geom.Vec3d.add, com.sun.javafx.geom.PickRay.almostZero, com.sun.javafx.geom.Point2D.<init> и другие...
        // Доступ к полям: com.sun.javafx.geom.PickRay.origin, com.sun.javafx.geom.Vec3d.x, com.sun.javafx.geom.Vec3d.y, com.sun.javafx.geom.Vec3d.z, com.sun.javafx.geom.PickRay.direction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean almostZero(double arg0) {
        // Байткод инструкций: 14
        // Числовые константы: 1.0E-5, -1.0E-5
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isNonZero(double arg0) {
        // Байткод инструкций: 15
        // Числовые константы: 9.999999747378752E-6, -9.999999747378752E-6
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void transform(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.transform, com.sun.javafx.geom.transform.BaseTransform.deltaTransform
        // Доступ к полям: com.sun.javafx.geom.PickRay.origin, com.sun.javafx.geom.PickRay.direction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void inverseTransform(com.sun.javafx.geom.transform.BaseTransform arg0) throws com.sun.javafx.geom.transform.NoninvertibleTransformException {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.inverseTransform, com.sun.javafx.geom.transform.BaseTransform.inverseDeltaTransform
        // Доступ к полям: com.sun.javafx.geom.PickRay.origin, com.sun.javafx.geom.PickRay.direction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.PickRay project(com.sun.javafx.geom.transform.BaseTransform arg0, boolean arg1, com.sun.javafx.geom.Vec3d arg2, com.sun.javafx.geom.Point2D arg3) {
        // Байткод инструкций: 78
        // Вызовы методов: com.sun.javafx.geom.Vec3d.<init>, com.sun.javafx.geom.transform.BaseTransform.transform, com.sun.javafx.geom.Vec3d.add, com.sun.javafx.geom.PickRay.<init> и другие...
        // Доступ к полям: com.sun.javafx.geom.PickRay.origin, com.sun.javafx.geom.Vec3d.x, com.sun.javafx.geom.Vec3d.y, com.sun.javafx.geom.Vec3d.z, com.sun.javafx.geom.PickRay.direction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 6
        // Доступ к полям: com.sun.javafx.geom.PickRay.origin, com.sun.javafx.geom.PickRay.direction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
