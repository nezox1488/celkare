package com.sun.prism.impl;

// Декомпилировано с демаппингом из: com/sun/prism/impl/BaseMesh.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class BaseMesh extends com.sun.prism.impl.BaseGraphicsResource implements com.sun.prism.Mesh {

    // ========== ПОЛЯ ==========
    private int nVerts;
    private int nTVerts;
    private int nFaces;
    private float[] pos;
    private float[] field185;
    private int[] faces;
    private int[] smoothing;
    private boolean allSameSmoothing;
    private boolean allHardEdges;
    protected static final int POINT_SIZE = 3;
    protected static final int NORMAL_SIZE = 3;
    protected static final int TEXCOORD_SIZE = 2;
    protected static final int POINT_SIZE_VB = 3;
    protected static final int TEXCOORD_SIZE_VB = 2;
    protected static final int NORMAL_SIZE_VB = 4;
    protected static final int VERTEX_SIZE_VB = 9;
    public static final int FACE_MEMBERS_SIZE = 7;
    private boolean[] dirtyVertices;
    private float[] cachedNormals;
    private float[] cachedTangents;
    private float[] cachedBitangents;
    private float[] vertexBuffer;
    private int[] indexBuffer;
    private short[] indexBufferShort;
    private int indexBufferSize;
    private int numberOfVertices;
    private java.util.HashMap point2vbMap;
    private java.util.HashMap normal2vbMap;
    private java.util.HashMap texCoord2vbMap;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    protected BaseMesh(com.sun.prism.impl.Disposer$Record arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.impl.BaseGraphicsResource.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract boolean buildNativeGeometry(float[] arg0, int arg1, int[] arg2, int arg3);

    public abstract boolean buildNativeGeometry(float[] arg0, int arg1, short[] arg2, int arg3);

    private void convertNormalsToQuats(com.sun.prism.impl.MeshTempState arg0, int arg1, float[] arg2, float[] arg3, float[] arg4, float[] arg5, boolean[] arg6) {
        // Байткод инструкций: 152
        // Вызовы методов: com.sun.javafx.geom.Vec3f.normalize, com.sun.javafx.geom.Vec3f.set, com.sun.prism.impl.MeshUtil.fixTSpace, com.sun.prism.impl.BaseMesh.buildVSQuat и другие...
        // Доступ к полям: com.sun.prism.impl.MeshTempState.vec3f1, com.sun.prism.impl.MeshTempState.vec3f2, com.sun.prism.impl.MeshTempState.vec3f3, com.sun.javafx.geom.Vec3f.x, com.sun.javafx.geom.Vec3f.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean doBuildPNTGeometry(float[] arg0, float[] arg1, float[] arg2, int[] arg3) {
        // Байткод инструкций: 807
        // Числовые константы: 65536
        // Вызовы методов: java.util.HashMap.<init>, java.util.HashMap.clear, javafx.scene.shape.VertexFormat.getVertexIndexSize, javafx.scene.shape.VertexFormat.getPointIndexOffset, javafx.scene.shape.VertexFormat.getNormalIndexOffset и другие...
        // Доступ к полям: com.sun.prism.impl.BaseMesh.point2vbMap, com.sun.prism.impl.BaseMesh.normal2vbMap, com.sun.prism.impl.BaseMesh.texCoord2vbMap, javafx.scene.shape.VertexFormat.POINT_NORMAL_TEXCOORD, com.sun.prism.impl.BaseMesh.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean updatePNTGeometry(float[] arg0, int[] arg1, float[] arg2, int[] arg3, float[] arg4, int[] arg5) {
        // Байткод инструкций: 755
        // Вызовы методов: java.util.Arrays.fill, java.lang.Integer.valueOf, java.util.HashMap.get, java.lang.AssertionError.<init>, com.sun.prism.impl.BaseMesh$MeshGeomComp2VB.getLocs и другие...
        // Доступ к полям: com.sun.prism.impl.BaseMesh.dirtyVertices, com.sun.prism.impl.BaseMesh.numberOfVertices, com.sun.prism.impl.BaseMesh.point2vbMap, com.sun.prism.impl.BaseMesh.$assertionsDisabled, com.sun.prism.impl.BaseMesh.vertexBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean buildGeometry(boolean arg0, float[] arg1, int[] arg2, float[] arg3, int[] arg4, float[] arg5, int[] arg6, int[] arg7, int[] arg8, int[] arg9, int[] arg10) {
        // Байткод инструкций: 21
        // Вызовы методов: com.sun.prism.impl.BaseMesh.buildPNTGeometry, com.sun.prism.impl.BaseMesh.buildPTGeometry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean buildPNTGeometry(float[] arg0, int[] arg1, float[] arg2, int[] arg3, float[] arg4, int[] arg5, int[] arg6, int[] arg7) {
        // Байткод инструкций: 88
        // Вызовы методов: com.sun.prism.impl.BaseMesh.updatePNTGeometry, com.sun.prism.impl.BaseMesh.doBuildPNTGeometry и другие...
        // Доступ к полям: com.sun.prism.impl.BaseMesh.vertexBuffer, com.sun.prism.impl.BaseMesh.indexBuffer, com.sun.prism.impl.BaseMesh.indexBufferShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean buildPTGeometry(float[] arg0, float[] arg1, int[] arg2, int[] arg3) {
        // Байткод инструкций: 238
        // Числовые константы: 65536
        // Вызовы методов: javafx.scene.shape.VertexFormat.getVertexIndexSize, java.lang.AssertionError.<init>, com.sun.prism.impl.MeshTempState.getInstance, java.util.Arrays.fill, com.sun.prism.impl.BaseMesh.checkSmoothingGroup и другие...
        // Доступ к полям: com.sun.prism.impl.BaseMesh.nVerts, com.sun.prism.impl.BaseMesh.nTVerts, javafx.scene.shape.VertexFormat.POINT_TEXCOORD, com.sun.prism.impl.BaseMesh.nFaces, com.sun.prism.impl.BaseMesh.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void computeTBNormal(com.sun.prism.impl.MeshVertex[] arg0, com.sun.prism.impl.MeshVertex[] arg1, int[] arg2) {
        // Байткод инструкций: 286
        // Вызовы методов: com.sun.prism.impl.MeshTempState.getInstance, java.lang.Class.getName, com.sun.prism.impl.BaseMesh.getFace, com.sun.prism.impl.BaseMesh$FaceMembers.ordinal, com.sun.prism.impl.MeshUtil.isDeadFace и другие...
        // Доступ к полям: com.sun.prism.impl.MeshTempState.smFace, com.sun.prism.impl.MeshTempState.triVerts, com.sun.prism.impl.MeshTempState.triPoints, com.sun.prism.impl.MeshTempState.triTexCoords, com.sun.prism.impl.MeshTempState.triNormals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void buildVSQuat(com.sun.javafx.geom.Vec3f[] arg0, com.sun.javafx.geom.Quat4f arg1) {
        // Байткод инструкций: 48
        // Числовые константы: -1.0, 1.0E-10, -1.0
        // Вызовы методов: com.sun.prism.impl.MeshTempState.getInstance, com.sun.javafx.geom.Vec3f.cross, com.sun.javafx.geom.Vec3f.dot, com.sun.javafx.geom.Vec3f.mul, com.sun.prism.impl.MeshUtil.buildQuat
        // Доступ к полям: com.sun.prism.impl.MeshTempState.vec3f1, com.sun.javafx.geom.Quat4f.w
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void buildVertexBuffer(com.sun.prism.impl.MeshVertex[] arg0, float[] arg1) {
        // Байткод инструкций: 121
        // Вызовы методов: com.sun.prism.impl.MeshTempState.getInstance, com.sun.prism.impl.BaseMesh.buildVSQuat и другие...
        // Доступ к полям: com.sun.prism.impl.MeshTempState.quat, com.sun.prism.impl.BaseMesh.nVerts, com.sun.prism.impl.MeshVertex.index, com.sun.prism.impl.MeshVertex.pVert, com.sun.prism.impl.BaseMesh.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void buildIndexBuffer(com.sun.prism.impl.MeshVertex[] arg0, int[] arg1, short[] arg2) {
        // Байткод инструкций: 105
        // Вызовы методов: java.lang.AssertionError.<init> и другие...
        // Доступ к полям: com.sun.prism.impl.BaseMesh.nFaces, com.sun.prism.impl.BaseMesh.$assertionsDisabled, com.sun.prism.impl.MeshVertex.fIdx, com.sun.prism.impl.MeshVertex.index, com.sun.prism.impl.MeshVertex.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getNumVerts() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.BaseMesh.nVerts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getNumTVerts() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.BaseMesh.nTVerts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getNumFaces() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.BaseMesh.nFaces
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.sun.javafx.geom.Vec3f getVertex(int arg0, com.sun.javafx.geom.Vec3f arg1) {
        // Байткод инструкций: 31
        // Вызовы методов: com.sun.javafx.geom.Vec3f.<init>, com.sun.javafx.geom.Vec3f.set
        // Доступ к полям: com.sun.prism.impl.BaseMesh.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Vec2f getTVertex(int arg0, com.sun.javafx.geom.Vec2f arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: com.sun.javafx.geom.Vec2f.<init>, com.sun.javafx.geom.Vec2f.set
        // Доступ к полям: com.sun.prism.impl.BaseMesh.uv
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void checkSmoothingGroup() {
        // Байткод инструкций: 69
        // Доступ к полям: com.sun.prism.impl.BaseMesh.smoothing, com.sun.prism.impl.BaseMesh.allSameSmoothing, com.sun.prism.impl.BaseMesh.allHardEdges
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int[] getFace(int arg0, int[] arg1) {
        // Байткод инструкций: 49
        // Доступ к полям: com.sun.prism.impl.BaseMesh.faces, com.sun.prism.impl.BaseMesh.smoothing
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isValid() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean test_isVertexBufferNull() {
        // Байткод инструкций: 9
        // Доступ к полям: com.sun.prism.impl.BaseMesh.vertexBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    int test_getVertexBufferLength() {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.prism.impl.BaseMesh.vertexBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int test_getNumberOfVertices() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.impl.BaseMesh.numberOfVertices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
