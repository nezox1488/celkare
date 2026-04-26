package javafx.scene.shape;

// Декомпилировано с демаппингом из: javafx/scene/shape/Mesh.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class Mesh {

    // ========== ПОЛЯ ==========
    private com.sun.javafx.scene.shape.MeshHelper meshHelper;
    private final javafx.beans.property.BooleanProperty dirty;

    // ========== МЕТОДЫ ==========

    protected Mesh() {
        // Байткод инструкций: 23
        // Строковые константы: "System can't support Condition..."
        // Вызовы методов: java.lang.Object.<init>, javafx.beans.property.SimpleBooleanProperty.<init>, javafx.application.Platform.isSupported, java.lang.Class.getName, com.sun.javafx.logging.PlatformLogger.getLogger
        // Доступ к полям: javafx.scene.shape.Mesh.meshHelper, javafx.scene.shape.Mesh.dirty, javafx.application.ConditionalFeature.SCENE3D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean isDirty() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.beans.property.BooleanProperty.getValue, java.lang.Boolean.booleanValue
        // Доступ к полям: javafx.scene.shape.Mesh.dirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void setDirty(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Boolean.valueOf, javafx.beans.property.BooleanProperty.setValue
        // Доступ к полям: javafx.scene.shape.Mesh.dirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final javafx.beans.property.BooleanProperty dirtyProperty() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.shape.Mesh.dirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    abstract com.sun.javafx.sg.prism.NGTriangleMesh getPGMesh();

    abstract void updatePG();

    abstract com.sun.javafx.geom.BaseBounds computeBounds(com.sun.javafx.geom.BaseBounds arg0);

}
