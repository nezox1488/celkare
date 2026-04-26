package javafx.scene.layout;

// Декомпилировано с демаппингом из: javafx/scene/layout/TilePane$TileSizeProperty.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

abstract class TilePane$TileSizeProperty extends javafx.beans.property.ReadOnlyDoubleProperty {

    // ========== ПОЛЯ ==========
    private final java.lang.String name;
    private com.sun.javafx.binding.ExpressionHelper helper;
    private double value;
    private boolean valid;
    final javafx.scene.layout.TilePane this$0;

    // ========== МЕТОДЫ ==========

    TilePane$TileSizeProperty(javafx.scene.layout.TilePane arg0, java.lang.String arg1, double arg2) {
        // Байткод инструкций: 23
        // Числовые константы: -1.0
        // Вызовы методов: javafx.beans.property.ReadOnlyDoubleProperty.<init>
        // Доступ к полям: javafx.scene.layout.TilePane$TileSizeProperty.this$0, javafx.scene.layout.TilePane$TileSizeProperty.name, javafx.scene.layout.TilePane$TileSizeProperty.value, javafx.scene.layout.TilePane$TileSizeProperty.valid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object getBean() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.layout.TilePane$TileSizeProperty.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.layout.TilePane$TileSizeProperty.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void addListener(javafx.beans.InvalidationListener arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.binding.ExpressionHelper.addListener
        // Доступ к полям: javafx.scene.layout.TilePane$TileSizeProperty.helper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeListener(javafx.beans.InvalidationListener arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.binding.ExpressionHelper.removeListener
        // Доступ к полям: javafx.scene.layout.TilePane$TileSizeProperty.helper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addListener(javafx.beans.value.ChangeListener arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.binding.ExpressionHelper.addListener
        // Доступ к полям: javafx.scene.layout.TilePane$TileSizeProperty.helper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeListener(javafx.beans.value.ChangeListener arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.binding.ExpressionHelper.removeListener
        // Доступ к полям: javafx.scene.layout.TilePane$TileSizeProperty.helper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double get() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.layout.TilePane$TileSizeProperty.compute
        // Доступ к полям: javafx.scene.layout.TilePane$TileSizeProperty.valid, javafx.scene.layout.TilePane$TileSizeProperty.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public void invalidate() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.binding.ExpressionHelper.fireValueChangedEvent
        // Доступ к полям: javafx.scene.layout.TilePane$TileSizeProperty.valid, javafx.scene.layout.TilePane$TileSizeProperty.helper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract double compute();

}
