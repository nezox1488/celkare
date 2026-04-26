package javafx.scene.shape;

// Декомпилировано с демаппингом из: javafx/scene/shape/SVGPath.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class SVGPath extends javafx.scene.shape.Shape {

    // ========== ПОЛЯ ==========
    private javafx.beans.property.ObjectProperty fillRule;
    private com.sun.javafx.geom.Path2D path2d;
    private javafx.beans.property.StringProperty content;
    private java.lang.Object svgPathObject;

    // ========== МЕТОДЫ ==========

    public SVGPath() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.shape.Shape.<init>, com.sun.javafx.scene.shape.SVGPathHelper.initHelper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setFillRule(javafx.scene.shape.FillRule arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.shape.SVGPath.fillRuleProperty, javafx.beans.property.ObjectProperty.set
        // Доступ к полям: javafx.scene.shape.SVGPath.fillRule, javafx.scene.shape.FillRule.NON_ZERO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.shape.FillRule getFillRule() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.shape.SVGPath.fillRule, javafx.scene.shape.FillRule.NON_ZERO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty fillRuleProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.shape.SVGPath$2.<init>
        // Доступ к полям: javafx.scene.shape.SVGPath.fillRule, javafx.scene.shape.FillRule.NON_ZERO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setContent(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.shape.SVGPath.contentProperty, javafx.beans.property.StringProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.lang.String getContent() {
        // Байткод инструкций: 12
        // Строковые константы: ""
        // Вызовы методов: javafx.beans.property.StringProperty.get
        // Доступ к полям: javafx.scene.shape.SVGPath.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.StringProperty contentProperty() {
        // Байткод инструкций: 14
        // Строковые константы: ""
        // Вызовы методов: javafx.scene.shape.SVGPath$3.<init>
        // Доступ к полям: javafx.scene.shape.SVGPath.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.sg.prism.NGNode doCreatePeer() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.sg.prism.NGSVGPath.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.geom.Path2D doConfigShape() {
        // Байткод инструкций: 25
        // Вызовы методов: javafx.scene.shape.SVGPath.createSVGPath2D, javafx.scene.shape.SVGPath.getFillRule, com.sun.javafx.geom.Path2D.setWindingRule
        // Доступ к полям: javafx.scene.shape.SVGPath.path2d, javafx.scene.shape.FillRule.NON_ZERO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void doUpdatePeer() {
        // Байткод инструкций: 47
        // Вызовы методов: com.sun.javafx.scene.NodeHelper.isDirty, com.sun.javafx.scene.NodeHelper.getPeer, com.sun.javafx.sg.prism.NGSVGPath.acceptsPath2dOnUpdate, com.sun.javafx.geom.Path2D.<init>, com.sun.javafx.scene.shape.ShapeHelper.configShape
        // Доступ к полям: com.sun.javafx.scene.DirtyBits.SHAPE_FILLRULE, com.sun.javafx.scene.DirtyBits.NODE_CONTENTS, javafx.scene.shape.SVGPath.svgPathObject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 66
        // Строковые константы: "SVGPath[", "id=", ", " и еще 7
        // Вызовы методов: java.lang.StringBuilder.<init>, javafx.scene.shape.SVGPath.getId, java.lang.StringBuilder.append, javafx.scene.shape.SVGPath.getContent, javafx.scene.shape.SVGPath.getFill и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.geom.Path2D createSVGPath2D() {
        // Байткод инструкций: 29
        // Строковые константы: "Failed to configure svg path "..."
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.createSVGPath2D, com.sun.javafx.util.Logging.getJavaFXLogger, javafx.scene.shape.SVGPath.getContent, java.lang.RuntimeException.getMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object createSVGPathObject() {
        // Байткод инструкций: 29
        // Строковые константы: "Failed to configure svg path "..."
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.createSVGPathObject, com.sun.javafx.util.Logging.getJavaFXLogger, javafx.scene.shape.SVGPath.getContent, java.lang.RuntimeException.getMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
