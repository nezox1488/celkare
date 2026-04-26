package javafx.scene.layout;

// Декомпилировано с демаппингом из: javafx/scene/layout/Region$ShapeProperty.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class Region$ShapeProperty extends javafx.css.StyleableObjectProperty implements java.lang.Runnable {

    // ========== ПОЛЯ ==========
    final javafx.scene.layout.Region this$0;

    // ========== МЕТОДЫ ==========

    private Region$ShapeProperty(javafx.scene.layout.Region arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.css.StyleableObjectProperty.<init>
        // Доступ к полям: javafx.scene.layout.Region$ShapeProperty.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object getBean() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.layout.Region$ShapeProperty.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 2
        // Строковые константы: "shape"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.css.CssMetaData getCssMetaData() {
        // Байткод инструкций: 2
        // Доступ к полям: javafx.scene.layout.Region$StyleableProperties.SHAPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void invalidated() {
        // Байткод инструкций: 45
        // Вызовы методов: javafx.scene.layout.Region$ShapeProperty.get, com.sun.javafx.scene.shape.ShapeHelper.setShapeChangeListener, javafx.scene.layout.Region$ShapeProperty.run, javafx.scene.layout.Region$InsetsProperty.fireValueChanged
        // Доступ к полям: javafx.scene.layout.Region$ShapeProperty.this$0, javafx.scene.layout.Region._shape, javafx.scene.layout.Region.insets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void run() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.scene.NodeHelper.geomChanged, com.sun.javafx.scene.NodeHelper.markDirty
        // Доступ к полям: javafx.scene.layout.Region$ShapeProperty.this$0, com.sun.javafx.scene.DirtyBits.REGION_SHAPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
