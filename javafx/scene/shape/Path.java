package javafx.scene.shape;

// Декомпилировано с демаппингом из: javafx/scene/shape/Path.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class Path extends javafx.scene.shape.Shape {

    // ========== ПОЛЯ ==========
    private com.sun.javafx.geom.Path2D path2d;
    private javafx.beans.property.ObjectProperty fillRule;
    private boolean isPathValid;
    private final javafx.collections.ObservableList elements;

    // ========== МЕТОДЫ ==========

    public Path() {
        // Байткод инструкций: 26
        // Вызовы методов: javafx.scene.shape.Shape.<init>, com.sun.javafx.scene.shape.PathHelper.initHelper, javafx.scene.shape.Path.fillProperty, javafx.css.StyleableProperty.applyStyle, javafx.scene.shape.Path.strokeProperty
        // Доступ к полям: javafx.scene.shape.Path.path2d, javafx.scene.paint.Color.BLACK, javafx.scene.shape.Path.elements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Path(javafx.scene.shape.PathElement[] arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: javafx.scene.shape.Shape.<init>, com.sun.javafx.scene.shape.PathHelper.initHelper, javafx.scene.shape.Path.fillProperty, javafx.css.StyleableProperty.applyStyle, javafx.scene.shape.Path.strokeProperty
        // Доступ к полям: javafx.scene.shape.Path.path2d, javafx.scene.paint.Color.BLACK, javafx.scene.shape.Path.elements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Path(java.util.Collection arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: javafx.scene.shape.Shape.<init>, com.sun.javafx.scene.shape.PathHelper.initHelper, javafx.scene.shape.Path.fillProperty, javafx.css.StyleableProperty.applyStyle, javafx.scene.shape.Path.strokeProperty
        // Доступ к полям: javafx.scene.shape.Path.path2d, javafx.scene.paint.Color.BLACK, javafx.scene.shape.Path.elements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void markPathDirty() {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.javafx.scene.NodeHelper.markDirty, com.sun.javafx.scene.NodeHelper.geomChanged
        // Доступ к полям: javafx.scene.shape.Path.path2d, com.sun.javafx.scene.DirtyBits.NODE_CONTENTS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setFillRule(javafx.scene.shape.FillRule arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.shape.Path.fillRuleProperty, javafx.beans.property.ObjectProperty.set
        // Доступ к полям: javafx.scene.shape.Path.fillRule, javafx.scene.shape.FillRule.NON_ZERO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.shape.FillRule getFillRule() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.shape.Path.fillRule, javafx.scene.shape.FillRule.NON_ZERO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty fillRuleProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.shape.Path$2.<init>
        // Доступ к полям: javafx.scene.shape.Path.fillRule, javafx.scene.shape.FillRule.NON_ZERO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.collections.ObservableList getElements() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.shape.Path.elements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.sg.prism.NGNode doCreatePeer() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.sg.prism.NGPath.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.geom.Path2D doConfigShape() {
        // Байткод инструкций: 43
        // Вызовы методов: javafx.scene.shape.Path.getElements, javafx.scene.shape.Path.getFillRule, com.sun.javafx.scene.shape.PathUtils.configShape, com.sun.javafx.geom.Path2D.setWindingRule, com.sun.javafx.geom.Path2D.<init>
        // Доступ к полям: javafx.scene.shape.Path.isPathValid, javafx.scene.shape.Path.path2d, javafx.scene.shape.FillRule.EVEN_ODD, javafx.scene.shape.FillRule.NON_ZERO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.geometry.Bounds doComputeLayoutBounds() {
        // Байткод инструкций: 14
        // Числовые константы: -1.0, -1.0
        // Вызовы методов: javafx.geometry.BoundingBox.<init>
        // Доступ к полям: javafx.scene.shape.Path.isPathValid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean isFirstPathElementValid() {
        // Байткод инструкций: 50
        // Строковые константы: "First element of the path can ...", "Missing initial moveto in path..."
        // Вызовы методов: javafx.scene.shape.Path.getElements, javafx.collections.ObservableList.size, javafx.collections.ObservableList.get, javafx.scene.shape.PathElement.isAbsolute, java.io.PrintStream.printf
        // Доступ к полям: java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void doUpdatePeer() {
        // Байткод инструкций: 48
        // Вызовы методов: com.sun.javafx.scene.NodeHelper.isDirty, com.sun.javafx.scene.NodeHelper.getPeer, com.sun.javafx.sg.prism.NGPath.acceptsPath2dOnUpdate, com.sun.javafx.scene.shape.ShapeHelper.configShape, com.sun.javafx.sg.prism.NGPath.updateWithPath2d
        // Доступ к полям: com.sun.javafx.scene.DirtyBits.NODE_CONTENTS, javafx.scene.shape.Path.isPathValid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private javafx.scene.paint.Paint doCssGetFillInitialValue() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.scene.paint.Paint doCssGetStrokeInitialValue() {
        // Байткод инструкций: 2
        // Доступ к полям: javafx.scene.paint.Color.BLACK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 64
        // Строковые константы: "Path[", "id=", ", " и еще 6
        // Вызовы методов: java.lang.StringBuilder.<init>, javafx.scene.shape.Path.getId, java.lang.StringBuilder.append, javafx.scene.shape.Path.getElements, javafx.scene.shape.Path.getFill и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
