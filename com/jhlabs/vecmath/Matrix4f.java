package com.jhlabs.vecmath;

// Декомпилировано с демаппингом из: com/jhlabs/vecmath/Matrix4f.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class Matrix4f {

    // ========== ПОЛЯ ==========
    public float m00;
    public float m01;
    public float m02;
    public float m03;
    public float m10;
    public float m11;
    public float m12;
    public float m13;
    public float m20;
    public float m21;
    public float m22;
    public float m23;
    public float m30;
    public float m31;
    public float m32;
    public float m33;

    // ========== МЕТОДЫ ==========

    public Matrix4f() {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Object.<init>, com.jhlabs.vecmath.Matrix4f.setIdentity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Matrix4f(com.jhlabs.vecmath.Matrix4f arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, com.jhlabs.vecmath.Matrix4f.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Matrix4f(float[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, com.jhlabs.vecmath.Matrix4f.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void set(com.jhlabs.vecmath.Matrix4f arg0) {
        // Байткод инструкций: 65
        // Доступ к полям: com.jhlabs.vecmath.Matrix4f.m00, com.jhlabs.vecmath.Matrix4f.m01, com.jhlabs.vecmath.Matrix4f.m02, com.jhlabs.vecmath.Matrix4f.m03, com.jhlabs.vecmath.Matrix4f.m10
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void set(float[] arg0) {
        // Байткод инструкций: 81
        // Доступ к полям: com.jhlabs.vecmath.Matrix4f.m00, com.jhlabs.vecmath.Matrix4f.m01, com.jhlabs.vecmath.Matrix4f.m02, com.jhlabs.vecmath.Matrix4f.m03, com.jhlabs.vecmath.Matrix4f.m10
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void get(com.jhlabs.vecmath.Matrix4f arg0) {
        // Байткод инструкций: 65
        // Доступ к полям: com.jhlabs.vecmath.Matrix4f.m00, com.jhlabs.vecmath.Matrix4f.m01, com.jhlabs.vecmath.Matrix4f.m02, com.jhlabs.vecmath.Matrix4f.m03, com.jhlabs.vecmath.Matrix4f.m10
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void get(float[] arg0) {
        // Байткод инструкций: 81
        // Доступ к полям: com.jhlabs.vecmath.Matrix4f.m00, com.jhlabs.vecmath.Matrix4f.m01, com.jhlabs.vecmath.Matrix4f.m02, com.jhlabs.vecmath.Matrix4f.m03, com.jhlabs.vecmath.Matrix4f.m10
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setIdentity() {
        // Байткод инструкций: 49
        // Доступ к полям: com.jhlabs.vecmath.Matrix4f.m00, com.jhlabs.vecmath.Matrix4f.m01, com.jhlabs.vecmath.Matrix4f.m02, com.jhlabs.vecmath.Matrix4f.m03, com.jhlabs.vecmath.Matrix4f.m10
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void mul(com.jhlabs.vecmath.Matrix4f arg0) {
        // Байткод инструкций: 385
        // Доступ к полям: com.jhlabs.vecmath.Matrix4f.m00, com.jhlabs.vecmath.Matrix4f.m01, com.jhlabs.vecmath.Matrix4f.m02, com.jhlabs.vecmath.Matrix4f.m03, com.jhlabs.vecmath.Matrix4f.m10
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void invert() {
        // Байткод инструкций: 9
        // Вызовы методов: com.jhlabs.vecmath.Matrix4f.<init>, com.jhlabs.vecmath.Matrix4f.invert
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void invert(com.jhlabs.vecmath.Matrix4f arg0) {
        // Байткод инструкций: 71
        // Числовые константы: -1.0, -1.0, -1.0
        // Доступ к полям: com.jhlabs.vecmath.Matrix4f.m00, com.jhlabs.vecmath.Matrix4f.m10, com.jhlabs.vecmath.Matrix4f.m01, com.jhlabs.vecmath.Matrix4f.m20, com.jhlabs.vecmath.Matrix4f.m02
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void set(com.jhlabs.vecmath.AxisAngle4f arg0) {
        // Байткод инструкций: 34
        // Числовые константы: 0.5
        // Вызовы методов: java.lang.Math.cos, java.lang.Math.sin, com.jhlabs.vecmath.Quat4f.<init>, com.jhlabs.vecmath.Matrix4f.set
        // Доступ к полям: com.jhlabs.vecmath.AxisAngle4f.angle, com.jhlabs.vecmath.AxisAngle4f.x, com.jhlabs.vecmath.AxisAngle4f.y, com.jhlabs.vecmath.AxisAngle4f.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void set(com.jhlabs.vecmath.Quat4f arg0) {
        // Байткод инструкций: 136
        // Доступ к полям: com.jhlabs.vecmath.Quat4f.x, com.jhlabs.vecmath.Quat4f.y, com.jhlabs.vecmath.Quat4f.z, com.jhlabs.vecmath.Quat4f.w, com.jhlabs.vecmath.Matrix4f.m00
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void transform(com.jhlabs.vecmath.Point3f arg0) {
        // Байткод инструкций: 73
        // Доступ к полям: com.jhlabs.vecmath.Point3f.x, com.jhlabs.vecmath.Matrix4f.m00, com.jhlabs.vecmath.Point3f.y, com.jhlabs.vecmath.Matrix4f.m10, com.jhlabs.vecmath.Point3f.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void transform(com.jhlabs.vecmath.Vector3f arg0) {
        // Байткод инструкций: 64
        // Доступ к полям: com.jhlabs.vecmath.Vector3f.x, com.jhlabs.vecmath.Matrix4f.m00, com.jhlabs.vecmath.Vector3f.y, com.jhlabs.vecmath.Matrix4f.m10, com.jhlabs.vecmath.Vector3f.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setTranslation(com.jhlabs.vecmath.Vector3f arg0) {
        // Байткод инструкций: 13
        // Доступ к полям: com.jhlabs.vecmath.Vector3f.x, com.jhlabs.vecmath.Matrix4f.m30, com.jhlabs.vecmath.Vector3f.y, com.jhlabs.vecmath.Matrix4f.m31, com.jhlabs.vecmath.Vector3f.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void set(float arg0) {
        // Байткод инструкций: 10
        // Доступ к полям: com.jhlabs.vecmath.Matrix4f.m00, com.jhlabs.vecmath.Matrix4f.m11, com.jhlabs.vecmath.Matrix4f.m22
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void rotX(float arg0) {
        // Байткод инструкций: 60
        // Вызовы методов: java.lang.Math.sin, java.lang.Math.cos и другие...
        // Доступ к полям: com.jhlabs.vecmath.Matrix4f.m00, com.jhlabs.vecmath.Matrix4f.m01, com.jhlabs.vecmath.Matrix4f.m02, com.jhlabs.vecmath.Matrix4f.m03, com.jhlabs.vecmath.Matrix4f.m10
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void rotY(float arg0) {
        // Байткод инструкций: 60
        // Вызовы методов: java.lang.Math.sin, java.lang.Math.cos и другие...
        // Доступ к полям: com.jhlabs.vecmath.Matrix4f.m00, com.jhlabs.vecmath.Matrix4f.m01, com.jhlabs.vecmath.Matrix4f.m02, com.jhlabs.vecmath.Matrix4f.m03, com.jhlabs.vecmath.Matrix4f.m10
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void rotZ(float arg0) {
        // Байткод инструкций: 60
        // Вызовы методов: java.lang.Math.sin, java.lang.Math.cos и другие...
        // Доступ к полям: com.jhlabs.vecmath.Matrix4f.m00, com.jhlabs.vecmath.Matrix4f.m01, com.jhlabs.vecmath.Matrix4f.m02, com.jhlabs.vecmath.Matrix4f.m03, com.jhlabs.vecmath.Matrix4f.m10
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
