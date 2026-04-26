package javafx.scene.shape;

// Декомпилировано с демаппингом из: javafx/scene/shape/PathElement.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class PathElement {

    // ========== ПОЛЯ ==========
    private com.sun.javafx.scene.shape.PathElementHelper pathElementHelper;
    com.sun.javafx.util.WeakReferenceQueue nodes;
    private javafx.beans.property.BooleanProperty absolute;

    // ========== МЕТОДЫ ==========

    public PathElement() {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Object.<init>, com.sun.javafx.util.WeakReferenceQueue.<init>
        // Доступ к полям: javafx.scene.shape.PathElement.pathElementHelper, javafx.scene.shape.PathElement.nodes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void addNode(javafx.scene.Node arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.util.WeakReferenceQueue.add
        // Доступ к полям: javafx.scene.shape.PathElement.nodes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void removeNode(javafx.scene.Node arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.util.WeakReferenceQueue.remove
        // Доступ к полям: javafx.scene.shape.PathElement.nodes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void method27() {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.javafx.util.WeakReferenceQueue.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, javafx.scene.shape.Path.markPathDirty
        // Доступ к полям: javafx.scene.shape.PathElement.nodes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract void addTo(com.sun.javafx.sg.prism.NGPath arg0);

    public final void setAbsolute(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.shape.PathElement.absoluteProperty, javafx.beans.property.BooleanProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isAbsolute() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.beans.property.BooleanProperty.get
        // Доступ к полям: javafx.scene.shape.PathElement.absolute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final javafx.beans.property.BooleanProperty absoluteProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.shape.PathElement$2.<init>
        // Доступ к полям: javafx.scene.shape.PathElement.absolute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
