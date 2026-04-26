package javafx.scene;

// Декомпилировано с демаппингом из: javafx/scene/Node$NodeTransformation$LocalToSceneTransformProperty.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class Node$NodeTransformation$LocalToSceneTransformProperty extends javafx.scene.Node$LazyTransformProperty {

    // ========== ПОЛЯ ==========
    private java.util.List localToSceneListeners;
    private long stamp;
    private long parentStamp;
    final javafx.scene.Node$NodeTransformation this$1;

    // ========== МЕТОДЫ ==========

    Node$NodeTransformation$LocalToSceneTransformProperty(javafx.scene.Node$NodeTransformation arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.Node$LazyTransformProperty.<init>
        // Доступ к полям: javafx.scene.Node$NodeTransformation$LocalToSceneTransformProperty.this$1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected javafx.scene.transform.Transform computeTransform(javafx.scene.transform.Transform arg0) {
        // Байткод инструкций: 46
        // Вызовы методов: javafx.scene.Node.updateLocalToParentTransform, javafx.scene.Node.getParent, javafx.scene.Node.localToSceneTransformProperty, javafx.scene.Node$NodeTransformation$LocalToSceneTransformProperty.getInternalValue, javafx.scene.Node$NodeTransformation.localToParentTransformProperty
        // Доступ к полям: javafx.scene.Node$NodeTransformation$LocalToSceneTransformProperty.stamp, javafx.scene.Node$NodeTransformation$LocalToSceneTransformProperty.this$1, javafx.scene.Node$NodeTransformation.this$0, javafx.scene.Node$NodeTransformation$LocalToSceneTransformProperty.parentStamp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getBean() {
        // Байткод инструкций: 4
        // Доступ к полям: javafx.scene.Node$NodeTransformation$LocalToSceneTransformProperty.this$1, javafx.scene.Node$NodeTransformation.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 2
        // Строковые константы: "localToSceneTransform"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean validityKnown() {
        // Байткод инструкций: 10
        // Доступ к полям: javafx.scene.Node$NodeTransformation$LocalToSceneTransformProperty.this$1, javafx.scene.Node$NodeTransformation.listenerReasons
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected int computeValidity() {
        // Байткод инструкций: 48
        // Вызовы методов: javafx.scene.Node$NodeTransformation$LocalToSceneTransformProperty.getBean, javafx.scene.Node.getParent, javafx.scene.Node.localToSceneTransformProperty, javafx.scene.Node$NodeTransformation$LocalToSceneTransformProperty.computeValidity
        // Доступ к полям: javafx.scene.Node$NodeTransformation$LocalToSceneTransformProperty.valid, javafx.scene.Node$NodeTransformation$LocalToSceneTransformProperty.parentStamp, javafx.scene.Node$NodeTransformation$LocalToSceneTransformProperty.stamp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void addListener(javafx.beans.InvalidationListener arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: javafx.scene.Node$NodeTransformation.incListenerReasons, java.util.LinkedList.<init>, java.util.List.add, javafx.scene.Node$LazyTransformProperty.addListener
        // Доступ к полям: javafx.scene.Node$NodeTransformation$LocalToSceneTransformProperty.this$1, javafx.scene.Node$NodeTransformation$LocalToSceneTransformProperty.localToSceneListeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addListener(javafx.beans.value.ChangeListener arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: javafx.scene.Node$NodeTransformation.incListenerReasons, java.util.LinkedList.<init>, java.util.List.add, javafx.scene.Node$LazyTransformProperty.addListener
        // Доступ к полям: javafx.scene.Node$NodeTransformation$LocalToSceneTransformProperty.this$1, javafx.scene.Node$NodeTransformation$LocalToSceneTransformProperty.localToSceneListeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeListener(javafx.beans.InvalidationListener arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.List.remove, javafx.scene.Node$NodeTransformation.decListenerReasons, javafx.scene.Node$LazyTransformProperty.removeListener
        // Доступ к полям: javafx.scene.Node$NodeTransformation$LocalToSceneTransformProperty.localToSceneListeners, javafx.scene.Node$NodeTransformation$LocalToSceneTransformProperty.this$1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeListener(javafx.beans.value.ChangeListener arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.List.remove, javafx.scene.Node$NodeTransformation.decListenerReasons, javafx.scene.Node$LazyTransformProperty.removeListener
        // Доступ к полям: javafx.scene.Node$NodeTransformation$LocalToSceneTransformProperty.localToSceneListeners, javafx.scene.Node$NodeTransformation$LocalToSceneTransformProperty.this$1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
