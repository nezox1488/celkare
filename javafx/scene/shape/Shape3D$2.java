package javafx.scene.shape;

// Декомпилировано с демаппингом из: javafx/scene/shape/Shape3D$2.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class Shape3D$2 extends javafx.beans.property.SimpleObjectProperty {

    // ========== ПОЛЯ ==========
    private javafx.scene.paint.Material old;
    private final javafx.beans.value.ChangeListener materialChangeListener;
    private final javafx.beans.value.WeakChangeListener weakMaterialChangeListener;
    final javafx.scene.shape.Shape3D this$0;

    // ========== МЕТОДЫ ==========

    Shape3D$2(javafx.scene.shape.Shape3D arg0, java.lang.Object arg1, java.lang.String arg2) {
        // Байткод инструкций: 22
        // Вызовы методов: javafx.beans.property.SimpleObjectProperty.<init>, javafx.beans.value.WeakChangeListener.<init>
        // Доступ к полям: javafx.scene.shape.Shape3D$2.this$0, javafx.scene.shape.Shape3D$2.old, javafx.scene.shape.Shape3D$2.materialChangeListener, javafx.scene.shape.Shape3D$2.weakMaterialChangeListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void invalidated() {
        // Байткод инструкций: 33
        // Вызовы методов: com.sun.javafx.scene.paint.MaterialHelper.dirtyProperty, javafx.beans.property.BooleanProperty.removeListener, javafx.scene.shape.Shape3D$2.get, javafx.beans.property.BooleanProperty.addListener, com.sun.javafx.scene.NodeHelper.markDirty
        // Доступ к полям: javafx.scene.shape.Shape3D$2.old, javafx.scene.shape.Shape3D$2.weakMaterialChangeListener, javafx.scene.shape.Shape3D$2.this$0, com.sun.javafx.scene.DirtyBits.MATERIAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$$0(javafx.beans.value.ObservableValue arg0, java.lang.Boolean arg1, java.lang.Boolean arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Boolean.booleanValue, com.sun.javafx.scene.NodeHelper.markDirty
        // Доступ к полям: javafx.scene.shape.Shape3D$2.this$0, com.sun.javafx.scene.DirtyBits.MATERIAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
