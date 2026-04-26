package com.sun.prism.impl;

// Декомпилировано с демаппингом из: com/sun/prism/impl/MeshTempState.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class MeshTempState {

    // ========== ПОЛЯ ==========
    final com.sun.javafx.geom.Vec3f vec3f1;
    final com.sun.javafx.geom.Vec3f vec3f2;
    final com.sun.javafx.geom.Vec3f vec3f3;
    final com.sun.javafx.geom.Vec3f vec3f4;
    final com.sun.javafx.geom.Vec3f vec3f5;
    final com.sun.javafx.geom.Vec3f vec3f6;
    final com.sun.javafx.geom.Vec2f vec2f1;
    final com.sun.javafx.geom.Vec2f vec2f2;
    final int[] smFace;
    final int[] triVerts;
    final com.sun.javafx.geom.Vec3f[] triPoints;
    final com.sun.javafx.geom.Vec2f[] triTexCoords;
    final com.sun.javafx.geom.Vec3f[] triNormals;
    final int[] triPointIndex;
    final int[] triNormalIndex;
    final int[] triTexCoordIndex;
    final float[][] matrix;
    final float[] vector;
    final com.sun.javafx.geom.Quat4f quat;
    com.sun.prism.impl.MeshVertex[] pool;
    com.sun.prism.impl.MeshVertex[] pVertex;
    int[] indexBuffer;
    short[] indexBufferShort;
    float[] vertexBuffer;
    private static final java.lang.ThreadLocal tempStateRef;

    // ========== МЕТОДЫ ==========

    private MeshTempState() {
        // Байткод инструкций: 105
        // Вызовы методов: java.lang.Object.<init>, com.sun.javafx.geom.Vec3f.<init>, com.sun.javafx.geom.Vec2f.<init>, com.sun.javafx.geom.Quat4f.<init> и другие...
        // Доступ к полям: com.sun.prism.impl.MeshTempState.vec3f1, com.sun.prism.impl.MeshTempState.vec3f2, com.sun.prism.impl.MeshTempState.vec3f3, com.sun.prism.impl.MeshTempState.vec3f4, com.sun.prism.impl.MeshTempState.vec3f5
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.sun.prism.impl.MeshTempState getInstance() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.ThreadLocal.get
        // Доступ к полям: com.sun.prism.impl.MeshTempState.tempStateRef
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
