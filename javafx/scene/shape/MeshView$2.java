package javafx.scene.shape;

// Декомпилировано с демаппингом из: javafx/scene/shape/MeshView$2.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class MeshView$2 extends javafx.beans.property.SimpleObjectProperty {

    // ========== ПОЛЯ ==========
    private javafx.scene.shape.Mesh old;
    private final javafx.beans.value.ChangeListener meshChangeListener;
    private final javafx.beans.value.WeakChangeListener weakMeshChangeListener;
    final javafx.scene.shape.MeshView this$0;

    // ========== МЕТОДЫ ==========

    MeshView$2(javafx.scene.shape.MeshView arg0, java.lang.Object arg1, java.lang.String arg2) {
        // Байткод инструкций: 22
        // Вызовы методов: javafx.beans.property.SimpleObjectProperty.<init>, javafx.beans.value.WeakChangeListener.<init>
        // Доступ к полям: javafx.scene.shape.MeshView$2.this$0, javafx.scene.shape.MeshView$2.old, javafx.scene.shape.MeshView$2.meshChangeListener, javafx.scene.shape.MeshView$2.weakMeshChangeListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void invalidated() {
        // Байткод инструкций: 37
        // Вызовы методов: javafx.scene.shape.Mesh.dirtyProperty, javafx.beans.property.BooleanProperty.removeListener, javafx.scene.shape.MeshView$2.get, javafx.beans.property.BooleanProperty.addListener, com.sun.javafx.scene.NodeHelper.markDirty
        // Доступ к полям: javafx.scene.shape.MeshView$2.old, javafx.scene.shape.MeshView$2.weakMeshChangeListener, javafx.scene.shape.MeshView$2.this$0, com.sun.javafx.scene.DirtyBits.MESH, com.sun.javafx.scene.DirtyBits.MESH_GEOM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$$0(javafx.beans.value.ObservableValue arg0, java.lang.Boolean arg1, java.lang.Boolean arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Boolean.booleanValue, com.sun.javafx.scene.NodeHelper.markDirty, com.sun.javafx.scene.NodeHelper.geomChanged
        // Доступ к полям: javafx.scene.shape.MeshView$2.this$0, com.sun.javafx.scene.DirtyBits.MESH_GEOM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
