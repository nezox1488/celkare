package com.sun.prism.impl;

// Декомпилировано с демаппингом из: com/sun/prism/impl/MeshUtil.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class MeshUtil {

    // ========== ПОЛЯ ==========
    static final float NORMAL_WELD_COS = 0.9952;
    static final float TANGENT_WELD_COS = 0.866;
    static final float G_UV_PARALLEL = 0.9988;
    static final float COS_1_DEGREE = 0.9998477;
    static final float BIG_ENOUGH_NORMA2 = 0.0625;
    static final double PI = 3.141592653589793;
    static final float INV_SQRT2 = 0.70710677;
    static final float DEAD_FACE = 9.094947E-13;
    static final float MAGIC_SMALL = 1.0E-10;
    static final float COS110 = -0.33333334;

    // ========== МЕТОДЫ ==========

    private MeshUtil() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isDeadFace(float arg0) {
        // Байткод инструкций: 10
        // Числовые константы: 9.094947E-13
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean isDeadFace(int[] arg0) {
        // Байткод инструкций: 28
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean isNormalAlmostEqual(com.sun.javafx.geom.Vec3f arg0, com.sun.javafx.geom.Vec3f arg1) {
        // Байткод инструкций: 12
        // Числовые константы: 0.9998477
        // Вызовы методов: com.sun.javafx.geom.Vec3f.dot
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean isTangentOk(com.sun.javafx.geom.Vec3f[] arg0, com.sun.javafx.geom.Vec3f[] arg1) {
        // Байткод инструкций: 36
        // Числовые константы: 0.9952, 0.866, 0.866
        // Вызовы методов: com.sun.javafx.geom.Vec3f.dot
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean isNormalOkAfterWeld(com.sun.javafx.geom.Vec3f arg0) {
        // Байткод инструкций: 12
        // Числовые константы: 0.0625
        // Вызовы методов: com.sun.javafx.geom.Vec3f.dot
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean isTangentOK(com.sun.javafx.geom.Vec3f[] arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.impl.MeshUtil.isTangentOk
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean isOppositeLookingNormals(com.sun.javafx.geom.Vec3f[] arg0, com.sun.javafx.geom.Vec3f[] arg1) {
        // Байткод инструкций: 18
        // Числовые константы: -0.33333334
        // Вызовы методов: com.sun.javafx.geom.Vec3f.dot
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static float fabs(float arg0) {
        // Байткод инструкций: 11
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    static void getOrt(com.sun.javafx.geom.Vec3f arg0, com.sun.javafx.geom.Vec3f arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.javafx.geom.Vec3f.cross
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void orthogonalizeTB(com.sun.javafx.geom.Vec3f[] arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: com.sun.prism.impl.MeshUtil.getOrt, com.sun.javafx.geom.Vec3f.normalize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void computeTBNNormalized(com.sun.javafx.geom.Vec3f arg0, com.sun.javafx.geom.Vec3f arg1, com.sun.javafx.geom.Vec3f arg2, com.sun.javafx.geom.Vec2f arg3, com.sun.javafx.geom.Vec2f arg4, com.sun.javafx.geom.Vec2f arg5, com.sun.javafx.geom.Vec3f[] arg6) {
        // Байткод инструкций: 200
        // Вызовы методов: com.sun.prism.impl.MeshTempState.getInstance, com.sun.javafx.geom.Vec3f.sub, com.sun.javafx.geom.Vec3f.cross, com.sun.javafx.geom.Vec3f.set, com.sun.javafx.geom.Vec3f.normalize и другие...
        // Доступ к полям: com.sun.prism.impl.MeshTempState.vec3f1, com.sun.prism.impl.MeshTempState.vec3f2, com.sun.prism.impl.MeshTempState.vec3f3, com.sun.javafx.geom.Vec2f.x, com.sun.javafx.geom.Vec2f.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void fixParallelTB(com.sun.javafx.geom.Vec3f[] arg0) {
        // Байткод инструкций: 49
        // Числовые константы: 0.70710677, 0.70710677
        // Вызовы методов: com.sun.prism.impl.MeshTempState.getInstance, com.sun.javafx.geom.Vec3f.add, com.sun.javafx.geom.Vec3f.cross, com.sun.javafx.geom.Vec3f.normalize, com.sun.javafx.geom.Vec3f.mul
        // Доступ к полям: com.sun.prism.impl.MeshTempState.vec3f1, com.sun.prism.impl.MeshTempState.vec3f2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void generateTB(com.sun.javafx.geom.Vec3f arg0, com.sun.javafx.geom.Vec3f arg1, com.sun.javafx.geom.Vec3f arg2, com.sun.javafx.geom.Vec3f[] arg3) {
        // Байткод инструкций: 66
        // Вызовы методов: com.sun.prism.impl.MeshTempState.getInstance, com.sun.javafx.geom.Vec3f.sub, com.sun.javafx.geom.Vec3f.dot, com.sun.javafx.geom.Vec3f.set, com.sun.javafx.geom.Vec3f.normalize и другие...
        // Доступ к полям: com.sun.prism.impl.MeshTempState.vec3f1, com.sun.prism.impl.MeshTempState.vec3f2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static double clamp(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 17
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    static void fixTSpace(com.sun.javafx.geom.Vec3f[] arg0) {
        // Байткод инструкций: 217
        // Числовые константы: 0.998, -1.0, -1.0, 1.5707963267948966, 0.5
        // Вызовы методов: com.sun.javafx.geom.Vec3f.length, com.sun.prism.impl.MeshTempState.getInstance, com.sun.javafx.geom.Vec3f.set, com.sun.prism.impl.MeshUtil.getOrt, com.sun.javafx.geom.Vec3f.dot и другие...
        // Доступ к полям: com.sun.prism.impl.MeshTempState.vec3f1, com.sun.prism.impl.MeshTempState.vec3f2, com.sun.prism.impl.MeshTempState.vec3f3, com.sun.prism.impl.MeshTempState.vec3f4, com.sun.prism.impl.MeshTempState.vec3f5
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void buildQuat(com.sun.javafx.geom.Vec3f[] arg0, com.sun.javafx.geom.Quat4f arg1) {
        // Байткод инструкций: 297
        // Числовые константы: 0.5, 0.5, 0.5, 0.5
        // Вызовы методов: com.sun.prism.impl.MeshTempState.getInstance, java.lang.Math.sqrt и другие...
        // Доступ к полям: com.sun.prism.impl.MeshTempState.matrix, com.sun.prism.impl.MeshTempState.vector, com.sun.javafx.geom.Vec3f.x, com.sun.javafx.geom.Vec3f.y, com.sun.javafx.geom.Vec3f.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
