package javafx.scene.shape;

// Декомпилировано с демаппингом из: javafx/scene/shape/TriangleMesh.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class TriangleMesh extends javafx.scene.shape.Mesh {

    // ========== ПОЛЯ ==========
    private final javafx.collections.ObservableFloatArray points;
    private final javafx.collections.ObservableFloatArray normals;
    private final javafx.collections.ObservableFloatArray texCoords;
    private final javafx.scene.shape.ObservableFaceArray faces;
    private final javafx.collections.ObservableIntegerArray faceSmoothingGroups;
    private final javafx.scene.shape.TriangleMesh$Listener pointsSyncer;
    private final javafx.scene.shape.TriangleMesh$Listener normalsSyncer;
    private final javafx.scene.shape.TriangleMesh$Listener texCoordsSyncer;
    private final javafx.scene.shape.TriangleMesh$Listener facesSyncer;
    private final javafx.scene.shape.TriangleMesh$Listener faceSmoothingGroupsSyncer;
    private final boolean isPredefinedShape;
    private boolean isValidDirty;
    private boolean isPointsValid;
    private boolean isNormalsValid;
    private boolean isTexCoordsValid;
    private boolean isFacesValid;
    private boolean isFaceSmoothingGroupValid;
    private int refCount;
    private com.sun.javafx.geom.BaseBounds cachedBounds;
    private javafx.beans.property.ObjectProperty vertexFormat;
    private com.sun.javafx.sg.prism.NGTriangleMesh peer;

    // ========== МЕТОДЫ ==========

    public TriangleMesh() {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.shape.TriangleMesh.<init>, com.sun.javafx.scene.shape.TriangleMeshHelper.initHelper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public TriangleMesh(javafx.scene.shape.VertexFormat arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.scene.shape.TriangleMesh.<init>, javafx.scene.shape.TriangleMesh.setVertexFormat, com.sun.javafx.scene.shape.TriangleMeshHelper.initHelper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    TriangleMesh(boolean arg0) {
        // Байткод инструкций: 106
        // Вызовы методов: javafx.scene.shape.Mesh.<init>, javafx.collections.FXCollections.observableFloatArray, com.sun.javafx.scene.shape.ObservableFaceArrayImpl.<init>, javafx.collections.FXCollections.observableIntegerArray, javafx.scene.shape.TriangleMesh$Listener.<init> и другие...
        // Доступ к полям: javafx.scene.shape.TriangleMesh.points, javafx.scene.shape.TriangleMesh.normals, javafx.scene.shape.TriangleMesh.texCoords, javafx.scene.shape.TriangleMesh.faces, javafx.scene.shape.TriangleMesh.faceSmoothingGroups
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setVertexFormat(javafx.scene.shape.VertexFormat arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.shape.TriangleMesh.vertexFormatProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.shape.VertexFormat getVertexFormat() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.shape.TriangleMesh.vertexFormat, javafx.scene.shape.VertexFormat.POINT_TEXCOORD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty vertexFormatProperty() {
        // Байткод инструкций: 15
        // Строковые константы: "vertexFormat"
        // Вызовы методов: javafx.scene.shape.TriangleMesh$2.<init>
        // Доступ к полям: javafx.scene.shape.TriangleMesh.vertexFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final int getPointElementSize() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.shape.TriangleMesh.getVertexFormat, javafx.scene.shape.VertexFormat.getPointElementSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int getNormalElementSize() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.shape.TriangleMesh.getVertexFormat, javafx.scene.shape.VertexFormat.getNormalElementSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int getTexCoordElementSize() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.shape.TriangleMesh.getVertexFormat, javafx.scene.shape.VertexFormat.getTexCoordElementSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int getFaceElementSize() {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.shape.TriangleMesh.getVertexFormat, javafx.scene.shape.VertexFormat.getVertexIndexSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final javafx.collections.ObservableFloatArray getPoints() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.shape.TriangleMesh.points
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.collections.ObservableFloatArray getNormals() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.shape.TriangleMesh.normals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.collections.ObservableFloatArray getTexCoords() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.shape.TriangleMesh.texCoords
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.scene.shape.ObservableFaceArray getFaces() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.shape.TriangleMesh.faces
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.collections.ObservableIntegerArray getFaceSmoothingGroups() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.shape.TriangleMesh.faceSmoothingGroups
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void setDirty(boolean arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: javafx.scene.shape.Mesh.setDirty, javafx.scene.shape.TriangleMesh$Listener.setDirty
        // Доступ к полям: javafx.scene.shape.TriangleMesh.pointsSyncer, javafx.scene.shape.TriangleMesh.normalsSyncer, javafx.scene.shape.TriangleMesh.texCoordsSyncer, javafx.scene.shape.TriangleMesh.facesSyncer, javafx.scene.shape.TriangleMesh.faceSmoothingGroupsSyncer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    int getRefCount() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.shape.TriangleMesh.refCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    synchronized void incRef() {
        // Байткод инструкций: 7
        // Доступ к полям: javafx.scene.shape.TriangleMesh.refCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    synchronized void decRef() {
        // Байткод инструкций: 7
        // Доступ к полям: javafx.scene.shape.TriangleMesh.refCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.javafx.sg.prism.NGTriangleMesh getPGTriangleMesh() {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.javafx.sg.prism.NGTriangleMesh.<init>
        // Доступ к полям: javafx.scene.shape.TriangleMesh.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.javafx.sg.prism.NGTriangleMesh getPGMesh() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.shape.TriangleMesh.getPGTriangleMesh
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean validatePoints() {
        // Байткод инструкций: 27
        // Строковые константы: "points.size() has to be divisi..."
        // Вызовы методов: javafx.collections.ObservableFloatArray.size, javafx.scene.shape.TriangleMesh.getVertexFormat, javafx.scene.shape.VertexFormat.getPointElementSize, java.lang.Class.getName, com.sun.javafx.logging.PlatformLogger.getLogger
        // Доступ к полям: javafx.scene.shape.TriangleMesh.points
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean validateNormals() {
        // Байткод инструкций: 34
        // Строковые константы: "normals.size() has to be divis..."
        // Вызовы методов: javafx.scene.shape.TriangleMesh.getVertexFormat, javafx.collections.ObservableFloatArray.size, javafx.scene.shape.VertexFormat.getNormalElementSize, java.lang.Class.getName, com.sun.javafx.logging.PlatformLogger.getLogger
        // Доступ к полям: javafx.scene.shape.VertexFormat.POINT_NORMAL_TEXCOORD, javafx.scene.shape.TriangleMesh.normals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean validateTexCoords() {
        // Байткод инструкций: 27
        // Строковые константы: "texCoords.size() has to be div..."
        // Вызовы методов: javafx.collections.ObservableFloatArray.size, javafx.scene.shape.TriangleMesh.getVertexFormat, javafx.scene.shape.VertexFormat.getTexCoordElementSize, java.lang.Class.getName, com.sun.javafx.logging.PlatformLogger.getLogger
        // Доступ к полям: javafx.scene.shape.TriangleMesh.texCoords
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean validateFaces() {
        // Байткод инструкций: 198
        // Строковые константы: "faces.size() has to be divisib...", "The values in the faces array ...", "The values in the faces array ..."
        // Вызовы методов: javafx.scene.shape.ObservableFaceArray.size, java.lang.Class.getName, javafx.scene.shape.TriangleMesh.getFaceElementSize, com.sun.javafx.logging.PlatformLogger.getLogger, com.sun.javafx.logging.PlatformLogger.warning и другие...
        // Доступ к полям: javafx.scene.shape.TriangleMesh.faces, javafx.scene.shape.VertexFormat.POINT_TEXCOORD, javafx.scene.shape.TriangleMesh.points, javafx.scene.shape.TriangleMesh.texCoords, javafx.scene.shape.VertexFormat.POINT_NORMAL_TEXCOORD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean validateFaceSmoothingGroups() {
        // Байткод инструкций: 26
        // Строковые константы: "faceSmoothingGroups.size() has..."
        // Вызовы методов: javafx.collections.ObservableIntegerArray.size, javafx.scene.shape.ObservableFaceArray.size, javafx.scene.shape.TriangleMesh.getFaceElementSize, java.lang.Class.getName, com.sun.javafx.logging.PlatformLogger.getLogger
        // Доступ к полям: javafx.scene.shape.TriangleMesh.faceSmoothingGroups, javafx.scene.shape.TriangleMesh.faces
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean validate() {
        // Байткод инструкций: 121
        // Вызовы методов: javafx.scene.shape.TriangleMesh.validatePoints, javafx.scene.shape.TriangleMesh.validateNormals, javafx.scene.shape.TriangleMesh.validateTexCoords, javafx.scene.shape.TriangleMesh.validateFaces, javafx.scene.shape.TriangleMesh.validateFaceSmoothingGroups и другие...
        // Доступ к полям: javafx.scene.shape.TriangleMesh.isPredefinedShape, javafx.scene.shape.TriangleMesh.isValidDirty, javafx.scene.shape.TriangleMesh.pointsSyncer, javafx.scene.shape.TriangleMesh$Listener.dirtyInFull, javafx.scene.shape.TriangleMesh.isPointsValid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void updatePG() {
        // Байткод инструкций: 67
        // Вызовы методов: javafx.scene.shape.TriangleMesh.isDirty, javafx.scene.shape.TriangleMesh.getPGTriangleMesh, javafx.scene.shape.TriangleMesh.validate, javafx.scene.shape.TriangleMesh.getVertexFormat, com.sun.javafx.sg.prism.NGTriangleMesh.setUserDefinedNormals и другие...
        // Доступ к полям: javafx.scene.shape.VertexFormat.POINT_NORMAL_TEXCOORD, javafx.scene.shape.TriangleMesh.pointsSyncer, javafx.scene.shape.TriangleMesh.normalsSyncer, javafx.scene.shape.TriangleMesh.texCoordsSyncer, javafx.scene.shape.TriangleMesh.facesSyncer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.javafx.geom.BaseBounds computeBounds(com.sun.javafx.geom.BaseBounds arg0) {
        // Байткод инструкций: 59
        // Вызовы методов: javafx.scene.shape.TriangleMesh.isDirty, com.sun.javafx.geom.BoxBounds.<init>, javafx.scene.shape.TriangleMesh.validate, javafx.collections.ObservableFloatArray.size, javafx.scene.shape.TriangleMesh.getVertexFormat и другие...
        // Доступ к полям: javafx.scene.shape.TriangleMesh.cachedBounds, javafx.scene.shape.TriangleMesh.points
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.geometry.Point3D computeCentroid(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7, double arg8) {
        // Байткод инструкций: 43
        // Числовые константы: 2.0, 3.0, 2.0, 3.0, 2.0 и еще 1
        // Вызовы методов: javafx.geometry.Point3D.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.geometry.Point2D computeCentroid(javafx.geometry.Point2D arg0, javafx.geometry.Point2D arg1, javafx.geometry.Point2D arg2) {
        // Байткод инструкций: 22
        // Числовые константы: 3.0, 3.0
        // Вызовы методов: javafx.geometry.Point2D.midpoint, javafx.geometry.Point2D.subtract, javafx.geometry.Point2D.getX, javafx.geometry.Point2D.getY, javafx.geometry.Point2D.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean computeIntersectsFace(com.sun.javafx.geom.PickRay arg0, com.sun.javafx.geom.Vec3d arg1, com.sun.javafx.geom.Vec3d arg2, int arg3, javafx.scene.shape.CullFace arg4, javafx.scene.Node arg5, boolean arg6, com.sun.javafx.scene.input.PickResultChooser arg7) {
        // Байткод инструкций: 756
        // Числовые константы: 90.0, 90.0
        // Вызовы методов: javafx.scene.shape.TriangleMesh.getVertexFormat, javafx.scene.shape.VertexFormat.getVertexIndexSize, javafx.scene.shape.VertexFormat.getPointElementSize, javafx.scene.shape.ObservableFaceArray.get, javafx.collections.ObservableFloatArray.get и другие...
        // Доступ к полям: javafx.scene.shape.TriangleMesh.faces, javafx.scene.shape.TriangleMesh.points, com.sun.javafx.geom.Vec3d.y, com.sun.javafx.geom.Vec3d.z, com.sun.javafx.geom.Vec3d.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean doComputeIntersects(com.sun.javafx.geom.PickRay arg0, com.sun.javafx.scene.input.PickResultChooser arg1, javafx.scene.Node arg2, javafx.scene.shape.CullFace arg3, boolean arg4) {
        // Байткод инструкций: 44
        // Вызовы методов: javafx.scene.shape.TriangleMesh.validate, javafx.scene.shape.ObservableFaceArray.size, com.sun.javafx.geom.PickRay.getOriginNoClone, com.sun.javafx.geom.PickRay.getDirectionNoClone, javafx.scene.shape.TriangleMesh.computeIntersectsFace
        // Доступ к полям: javafx.scene.shape.TriangleMesh.faces
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
