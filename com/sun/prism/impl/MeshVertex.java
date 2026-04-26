package com.sun.prism.impl;

// Декомпилировано с демаппингом из: com/sun/prism/impl/MeshVertex.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class MeshVertex {

    // ========== ПОЛЯ ==========
    int smGroup;
    int pVert;
    int tVert;
    int fIdx;
    int index;
    com.sun.javafx.geom.Vec3f[] norm;
    com.sun.prism.impl.MeshVertex next;
    static final int IDX_UNDEFINED = -1;
    static final int IDX_SET_SMOOTH = -2;
    static final int IDX_UNITE = -3;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    MeshVertex() {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.Object.<init>, com.sun.javafx.geom.Vec3f.<init>
        // Доступ к полям: com.sun.prism.impl.MeshVertex.next, com.sun.prism.impl.MeshVertex.norm
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void avgSmNormals(com.sun.prism.impl.MeshVertex arg0) {
        // Байткод инструкций: 87
        // Вызовы методов: com.sun.prism.impl.MeshTempState.getInstance, com.sun.javafx.geom.Vec3f.set, java.lang.AssertionError.<init>, com.sun.javafx.geom.Vec3f.add, com.sun.prism.impl.MeshUtil.isNormalOkAfterWeld и другие...
        // Доступ к полям: com.sun.prism.impl.MeshTempState.vec3f1, com.sun.prism.impl.MeshVertex.index, com.sun.prism.impl.MeshVertex.norm, com.sun.prism.impl.MeshVertex.smGroup, com.sun.prism.impl.MeshVertex.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean okToWeldVertsTB(com.sun.prism.impl.MeshVertex arg0, com.sun.prism.impl.MeshVertex arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.prism.impl.MeshUtil.isTangentOk
        // Доступ к полям: com.sun.prism.impl.MeshVertex.tVert, com.sun.prism.impl.MeshVertex.norm
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static int weldWithTB(com.sun.prism.impl.MeshVertex arg0, int arg1) {
        // Байткод инструкций: 144
        // Вызовы методов: com.sun.prism.impl.MeshTempState.getInstance, com.sun.javafx.geom.Vec3f.set, com.sun.prism.impl.MeshVertex.okToWeldVertsTB, com.sun.javafx.geom.Vec3f.add, com.sun.prism.impl.MeshUtil.isTangentOK и другие...
        // Доступ к полям: com.sun.prism.impl.MeshTempState.triNormals, com.sun.prism.impl.MeshVertex.index, com.sun.prism.impl.MeshVertex.norm, com.sun.prism.impl.MeshVertex.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static void mergeSmIndexes(com.sun.prism.impl.MeshVertex arg0) {
        // Байткод инструкций: 52
        // Доступ к полям: com.sun.prism.impl.MeshVertex.next, com.sun.prism.impl.MeshVertex.smGroup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void correctSmNormals(com.sun.prism.impl.MeshVertex arg0) {
        // Байткод инструкций: 45
        // Вызовы методов: com.sun.prism.impl.MeshUtil.isOppositeLookingNormals
        // Доступ к полям: com.sun.prism.impl.MeshVertex.smGroup, com.sun.prism.impl.MeshVertex.next, com.sun.prism.impl.MeshVertex.norm
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static int processVertices(com.sun.prism.impl.MeshVertex[] arg0, int arg1, boolean arg2, boolean arg3) {
        // Байткод инструкций: 92
        // Вызовы методов: com.sun.prism.impl.MeshTempState.getInstance, com.sun.javafx.geom.Vec3f.set, com.sun.javafx.geom.Vec3f.add, com.sun.prism.impl.MeshUtil.isNormalOkAfterWeld, com.sun.javafx.geom.Vec3f.normalize и другие...
        // Доступ к полям: com.sun.prism.impl.MeshTempState.vec3f1, com.sun.prism.impl.MeshVertex.norm, com.sun.prism.impl.MeshVertex.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 45
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.getName, java.lang.Object.hashCode, java.lang.Integer.toHexString
        // Доступ к полям: com.sun.prism.impl.MeshVertex.smGroup, com.sun.prism.impl.MeshVertex.norm, com.sun.prism.impl.MeshVertex.tVert, com.sun.prism.impl.MeshVertex.fIdx, com.sun.prism.impl.MeshVertex.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void dumpInfo(com.sun.prism.impl.MeshVertex arg0) {
        // Байткод инструкций: 20
        // Строковые константы: "** dumpInfo: ", "******************************..."
        // Вызовы методов: java.io.PrintStream.println
        // Доступ к полям: java.lang.System.err, com.sun.prism.impl.MeshVertex.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
