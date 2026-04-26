package javafx.scene.shape;

// Декомпилировано с демаппингом из: javafx/scene/shape/MeshView.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class MeshView extends javafx.scene.shape.Shape3D {

    // ========== ПОЛЯ ==========
    private javafx.beans.property.ObjectProperty mesh;

    // ========== МЕТОДЫ ==========

    public MeshView() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.shape.Shape3D.<init>, com.sun.javafx.scene.shape.MeshViewHelper.initHelper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public MeshView(javafx.scene.shape.Mesh arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.scene.shape.Shape3D.<init>, com.sun.javafx.scene.shape.MeshViewHelper.initHelper, javafx.scene.shape.MeshView.setMesh
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setMesh(javafx.scene.shape.Mesh arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.shape.MeshView.meshProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.shape.Mesh getMesh() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.shape.MeshView.mesh
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty meshProperty() {
        // Байткод инструкций: 15
        // Строковые константы: "mesh"
        // Вызовы методов: javafx.scene.shape.MeshView$2.<init>
        // Доступ к полям: javafx.scene.shape.MeshView.mesh
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void doUpdatePeer() {
        // Байткод инструкций: 33
        // Вызовы методов: com.sun.javafx.scene.NodeHelper.getPeer, com.sun.javafx.scene.NodeHelper.isDirty, javafx.scene.shape.MeshView.getMesh, javafx.scene.shape.Mesh.updatePG, javafx.scene.shape.Mesh.getPGMesh
        // Доступ к полям: com.sun.javafx.scene.DirtyBits.MESH_GEOM, com.sun.javafx.scene.DirtyBits.MESH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.sun.javafx.sg.prism.NGNode doCreatePeer() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.sg.prism.NGMeshView.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.geom.BaseBounds doComputeGeomBounds(com.sun.javafx.geom.BaseBounds arg0, com.sun.javafx.geom.transform.BaseTransform arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: javafx.scene.shape.MeshView.getMesh, javafx.scene.shape.Mesh.computeBounds, com.sun.javafx.geom.transform.BaseTransform.transform, com.sun.javafx.geom.BaseBounds.makeEmpty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean doComputeContains(double arg0, double arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "Not supported yet."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean doComputeIntersects(com.sun.javafx.geom.PickRay arg0, com.sun.javafx.scene.input.PickResultChooser arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: javafx.scene.shape.MeshView.getMesh, javafx.scene.shape.MeshView.getCullFace, com.sun.javafx.scene.shape.MeshHelper.computeIntersects
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
