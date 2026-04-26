package com.sun.javafx.sg.prism;

// Декомпилировано с демаппингом из: com/sun/javafx/sg/prism/NGTriangleMesh.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class NGTriangleMesh {

    // ========== ПОЛЯ ==========
    private boolean meshDirty;
    private com.sun.prism.Mesh mesh;
    private boolean userDefinedNormals;
    private float[] points;
    private int[] pointsFromAndLengthIndices;
    private float[] normals;
    private int[] normalsFromAndLengthIndices;
    private float[] texCoords;
    private int[] texCoordsFromAndLengthIndices;
    private int[] faces;
    private int[] facesFromAndLengthIndices;
    private int[] faceSmoothingGroups;
    private int[] faceSmoothingGroupsFromAndLengthIndices;

    // ========== МЕТОДЫ ==========

    public NGTriangleMesh() {
        // Байткод инструкций: 29
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.javafx.sg.prism.NGTriangleMesh.meshDirty, com.sun.javafx.sg.prism.NGTriangleMesh.userDefinedNormals, com.sun.javafx.sg.prism.NGTriangleMesh.pointsFromAndLengthIndices, com.sun.javafx.sg.prism.NGTriangleMesh.normalsFromAndLengthIndices, com.sun.javafx.sg.prism.NGTriangleMesh.texCoordsFromAndLengthIndices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.prism.Mesh createMesh(com.sun.prism.ResourceFactory arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: com.sun.prism.Mesh.isValid, com.sun.prism.Mesh.dispose, com.sun.prism.ResourceFactory.createMesh
        // Доступ к полям: com.sun.javafx.sg.prism.NGTriangleMesh.mesh, com.sun.javafx.sg.prism.NGTriangleMesh.meshDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean validate() {
        // Байткод инструкций: 63
        // Строковые константы: "NGTriangleMesh: buildGeometry ..."
        // Вызовы методов: com.sun.prism.Mesh.buildGeometry, java.lang.RuntimeException.<init> и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGTriangleMesh.points, com.sun.javafx.sg.prism.NGTriangleMesh.texCoords, com.sun.javafx.sg.prism.NGTriangleMesh.faces, com.sun.javafx.sg.prism.NGTriangleMesh.faceSmoothingGroups, com.sun.javafx.sg.prism.NGTriangleMesh.userDefinedNormals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void setPointsByRef(float[] arg0) {
        // Байткод инструкций: 7
        // Доступ к полям: com.sun.javafx.sg.prism.NGTriangleMesh.meshDirty, com.sun.javafx.sg.prism.NGTriangleMesh.points
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setNormalsByRef(float[] arg0) {
        // Байткод инструкций: 7
        // Доступ к полям: com.sun.javafx.sg.prism.NGTriangleMesh.meshDirty, com.sun.javafx.sg.prism.NGTriangleMesh.normals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setTexCoordsByRef(float[] arg0) {
        // Байткод инструкций: 7
        // Доступ к полям: com.sun.javafx.sg.prism.NGTriangleMesh.meshDirty, com.sun.javafx.sg.prism.NGTriangleMesh.texCoords
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setFacesByRef(int[] arg0) {
        // Байткод инструкций: 7
        // Доступ к полям: com.sun.javafx.sg.prism.NGTriangleMesh.meshDirty, com.sun.javafx.sg.prism.NGTriangleMesh.faces
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setFaceSmoothingGroupsByRef(int[] arg0) {
        // Байткод инструкций: 7
        // Доступ к полям: com.sun.javafx.sg.prism.NGTriangleMesh.meshDirty, com.sun.javafx.sg.prism.NGTriangleMesh.faceSmoothingGroups
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setUserDefinedNormals(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.sg.prism.NGTriangleMesh.userDefinedNormals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isUserDefinedNormals() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.sg.prism.NGTriangleMesh.userDefinedNormals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void syncPoints(com.sun.javafx.collections.FloatArraySyncer arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.sun.javafx.collections.FloatArraySyncer.syncTo
        // Доступ к полям: com.sun.javafx.sg.prism.NGTriangleMesh.meshDirty, com.sun.javafx.sg.prism.NGTriangleMesh.points, com.sun.javafx.sg.prism.NGTriangleMesh.pointsFromAndLengthIndices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void syncNormals(com.sun.javafx.collections.FloatArraySyncer arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.sun.javafx.collections.FloatArraySyncer.syncTo
        // Доступ к полям: com.sun.javafx.sg.prism.NGTriangleMesh.meshDirty, com.sun.javafx.sg.prism.NGTriangleMesh.normals, com.sun.javafx.sg.prism.NGTriangleMesh.normalsFromAndLengthIndices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void syncTexCoords(com.sun.javafx.collections.FloatArraySyncer arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.sun.javafx.collections.FloatArraySyncer.syncTo
        // Доступ к полям: com.sun.javafx.sg.prism.NGTriangleMesh.meshDirty, com.sun.javafx.sg.prism.NGTriangleMesh.texCoords, com.sun.javafx.sg.prism.NGTriangleMesh.texCoordsFromAndLengthIndices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void syncFaces(com.sun.javafx.collections.IntegerArraySyncer arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.sun.javafx.collections.IntegerArraySyncer.syncTo
        // Доступ к полям: com.sun.javafx.sg.prism.NGTriangleMesh.meshDirty, com.sun.javafx.sg.prism.NGTriangleMesh.faces, com.sun.javafx.sg.prism.NGTriangleMesh.facesFromAndLengthIndices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void syncFaceSmoothingGroups(com.sun.javafx.collections.IntegerArraySyncer arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.sun.javafx.collections.IntegerArraySyncer.syncTo
        // Доступ к полям: com.sun.javafx.sg.prism.NGTriangleMesh.meshDirty, com.sun.javafx.sg.prism.NGTriangleMesh.faceSmoothingGroups, com.sun.javafx.sg.prism.NGTriangleMesh.faceSmoothingGroupsFromAndLengthIndices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    int[] test_getFaceSmoothingGroups() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.sg.prism.NGTriangleMesh.faceSmoothingGroups
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    int[] test_getFaces() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.sg.prism.NGTriangleMesh.faces
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    float[] test_getPoints() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.sg.prism.NGTriangleMesh.points
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    float[] test_getNormals() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.sg.prism.NGTriangleMesh.normals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    float[] test_getTexCoords() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.sg.prism.NGTriangleMesh.texCoords
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.prism.Mesh test_getMesh() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.sg.prism.NGTriangleMesh.mesh
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
