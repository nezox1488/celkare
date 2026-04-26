package javafx.scene.transform;

// Декомпилировано с демаппингом из: javafx/scene/transform/Affine$AffineElementProperty.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class Affine$AffineElementProperty extends javafx.beans.property.SimpleDoubleProperty {

    // ========== ПОЛЯ ==========
    private boolean needsValueChangedEvent;
    private double oldValue;
    final javafx.scene.transform.Affine this$0;

    // ========== МЕТОДЫ ==========

    public Affine$AffineElementProperty(javafx.scene.transform.Affine arg0, double arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: javafx.beans.property.SimpleDoubleProperty.<init>
        // Доступ к полям: javafx.scene.transform.Affine$AffineElementProperty.this$0, javafx.scene.transform.Affine$AffineElementProperty.needsValueChangedEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void invalidated() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.transform.Affine$AffineAtomicChange.runs, javafx.scene.transform.Affine.updateState, javafx.scene.transform.Affine.transformChanged
        // Доступ к полям: javafx.scene.transform.Affine$AffineElementProperty.this$0, javafx.scene.transform.Affine.atomicChange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void fireValueChangedEvent() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.transform.Affine$AffineAtomicChange.runs, javafx.beans.property.SimpleDoubleProperty.fireValueChangedEvent
        // Доступ к полям: javafx.scene.transform.Affine$AffineElementProperty.this$0, javafx.scene.transform.Affine.atomicChange, javafx.scene.transform.Affine$AffineElementProperty.needsValueChangedEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void preProcessAtomicChange() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.transform.Affine$AffineElementProperty.get
        // Доступ к полям: javafx.scene.transform.Affine$AffineElementProperty.oldValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void postProcessAtomicChange() {
        // Байткод инструкций: 16
        // Вызовы методов: javafx.scene.transform.Affine$AffineElementProperty.get, javafx.beans.property.SimpleDoubleProperty.fireValueChangedEvent
        // Доступ к полям: javafx.scene.transform.Affine$AffineElementProperty.needsValueChangedEvent, javafx.scene.transform.Affine$AffineElementProperty.oldValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
