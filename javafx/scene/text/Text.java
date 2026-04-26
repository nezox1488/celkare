package javafx.scene.text;

// Декомпилировано с демаппингом из: javafx/scene/text/Text.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class Text extends javafx.scene.shape.Shape {

    // ========== ПОЛЯ ==========
    private com.sun.javafx.scene.text.TextLayout layout;
    private static final javafx.scene.shape.PathElement[] EMPTY_PATH_ELEMENT_ARRAY;
    private boolean isSpan;
    private com.sun.javafx.scene.text.TextSpan textSpan;
    private com.sun.javafx.scene.text.GlyphList[] textRuns;
    private com.sun.javafx.geom.BaseBounds spanBounds;
    private boolean spanBoundsInvalid;
    private javafx.beans.property.StringProperty text;
    private javafx.beans.property.DoubleProperty x;
    private javafx.beans.property.DoubleProperty y;
    private javafx.beans.property.ObjectProperty font;
    private javafx.beans.property.ObjectProperty boundsType;
    private javafx.beans.property.DoubleProperty wrappingWidth;
    private javafx.beans.property.ObjectProperty fontSmoothingType;
    private javafx.scene.text.Text$TextAttribute attributes;
    private static final javafx.geometry.VPos DEFAULT_TEXT_ORIGIN;
    private static final javafx.scene.text.TextBoundsType DEFAULT_BOUNDS_TYPE;
    private static final boolean DEFAULT_UNDERLINE = 0;
    private static final boolean DEFAULT_STRIKETHROUGH = 0;
    private static final javafx.scene.text.TextAlignment DEFAULT_TEXT_ALIGNMENT;
    private static final double DEFAULT_LINE_SPACING = 0.0;
    private static final int DEFAULT_CARET_POSITION = -1;
    private static final int DEFAULT_SELECTION_START = -1;
    private static final int DEFAULT_SELECTION_END = -1;
    private static final javafx.scene.paint.Color DEFAULT_SELECTION_FILL;
    private static final boolean DEFAULT_CARET_BIAS = 1;

    // ========== МЕТОДЫ ==========

    public Text() {
        // Байткод инструкций: 38
        // Вызовы методов: javafx.scene.shape.Shape.<init>, com.sun.javafx.scene.shape.TextHelper.initHelper, com.sun.javafx.geom.RectBounds.<init>, javafx.scene.text.Text.setAccessibleRole, javafx.scene.text.Text.parentProperty
        // Доступ к полям: javafx.scene.text.Text.textRuns, javafx.scene.text.Text.spanBounds, javafx.scene.text.Text.spanBoundsInvalid, javafx.scene.AccessibleRole.TEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Text(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.text.Text.<init>, javafx.scene.text.Text.setText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Text(double arg0, double arg1, java.lang.String arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: javafx.scene.text.Text.<init>, javafx.scene.text.Text.setX, javafx.scene.text.Text.setY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.sun.javafx.sg.prism.NGNode doCreatePeer() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.sg.prism.NGText.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean isSpan() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.text.Text.isSpan
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void checkSpan() {
        // Байткод инструкций: 26
        // Вызовы методов: javafx.scene.text.Text.isManaged, javafx.scene.text.Text.getParent, javafx.scene.text.Text.isSpan, javafx.scene.text.Text.pickOnBoundsProperty, javafx.beans.property.BooleanProperty.isBound
        // Доступ к полям: javafx.scene.text.Text.isSpan
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkOrientation() {
        // Байткод инструкций: 34
        // Вызовы методов: javafx.scene.text.Text.isSpan, javafx.scene.text.Text.getEffectiveNodeOrientation, javafx.scene.text.Text.getTextLayout, com.sun.javafx.scene.text.TextLayout.setDirection, javafx.scene.text.Text.needsTextLayout
        // Доступ к полям: javafx.geometry.NodeOrientation.RIGHT_TO_LEFT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean usesMirroring() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void needsFullTextLayout() {
        // Байткод инструкций: 26
        // Вызовы методов: javafx.scene.text.Text.isSpan, javafx.scene.text.Text.getTextLayout, javafx.scene.text.Text.getTextInternal, javafx.scene.text.Text.getFontInternal, com.sun.javafx.scene.text.TextLayout.setContent
        // Доступ к полям: javafx.scene.text.Text.textSpan
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void needsTextLayout() {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.javafx.scene.NodeHelper.geomChanged, com.sun.javafx.scene.NodeHelper.markDirty
        // Доступ к полям: javafx.scene.text.Text.textRuns, com.sun.javafx.scene.DirtyBits.NODE_CONTENTS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.javafx.scene.text.TextSpan getTextSpan() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.text.Text$2.<init>
        // Доступ к полям: javafx.scene.text.Text.textSpan
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.scene.text.TextLayout getTextLayout() {
        // Байткод инструкций: 91
        // Вызовы методов: javafx.scene.text.Text.isSpan, javafx.scene.text.Text.getParent, javafx.scene.text.TextFlow.getTextLayout, com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.getTextLayoutFactory и другие...
        // Доступ к полям: javafx.scene.text.Text.layout, javafx.scene.text.Text.DEFAULT_TEXT_ALIGNMENT, javafx.geometry.NodeOrientation.RIGHT_TO_LEFT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void layoutSpan(com.sun.javafx.scene.text.GlyphList[] arg0) {
        // Байткод инструкций: 65
        // Вызовы методов: javafx.scene.text.Text.getTextSpan, com.sun.javafx.scene.text.GlyphList.getTextSpan, com.sun.javafx.scene.NodeHelper.geomChanged, com.sun.javafx.scene.NodeHelper.markDirty и другие...
        // Доступ к полям: javafx.scene.text.Text.textRuns, javafx.scene.text.Text.spanBoundsInvalid, com.sun.javafx.scene.DirtyBits.NODE_CONTENTS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.javafx.geom.BaseBounds getSpanBounds() {
        // Байткод инструкций: 91
        // Числовые константы: Infinity, Infinity
        // Вызовы методов: javafx.scene.text.Text.getRuns, com.sun.javafx.scene.text.GlyphList.getLocation, com.sun.javafx.scene.text.GlyphList.getWidth, com.sun.javafx.scene.text.GlyphList.getLineBounds, com.sun.javafx.geom.RectBounds.getHeight и другие...
        // Доступ к полям: javafx.scene.text.Text.spanBoundsInvalid, com.sun.javafx.geom.Point2D.x, com.sun.javafx.geom.Point2D.y, javafx.scene.text.Text.spanBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.scene.text.GlyphList[] getRuns() {
        // Байткод инструкций: 26
        // Вызовы методов: javafx.scene.text.Text.isSpan, javafx.scene.text.Text.getParent, javafx.scene.Parent.layout, javafx.scene.text.Text.getTextLayout, com.sun.javafx.scene.text.TextLayout.getRuns
        // Доступ к полям: javafx.scene.text.Text.textRuns
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.geom.Shape getShape() {
        // Байткод инструкций: 45
        // Вызовы методов: javafx.scene.text.Text.getTextLayout, javafx.scene.text.Text.isStrikethrough, javafx.scene.text.Text.isUnderline, javafx.scene.text.Text.isSpan, javafx.scene.text.Text.getTextSpan
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.geom.BaseBounds getVisualBounds() {
        // Байткод инструкций: 37
        // Вызовы методов: com.sun.javafx.scene.shape.ShapeHelper.getMode, javafx.scene.text.Text.getStrokeType, javafx.scene.text.Text.isStrikethrough, javafx.scene.text.Text.isUnderline, javafx.scene.text.Text.getTextLayout
        // Доступ к полям: com.sun.javafx.sg.prism.NGShape$Mode.FILL, javafx.scene.shape.StrokeType.INSIDE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.geom.BaseBounds getLogicalBounds() {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.text.Text.getTextLayout, com.sun.javafx.scene.text.TextLayout.getBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setText(java.lang.String arg0) {
        // Байткод инструкций: 10
        // Строковые константы: ""
        // Вызовы методов: javafx.scene.text.Text.textProperty, javafx.beans.property.StringProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.lang.String getText() {
        // Байткод инструкций: 12
        // Строковые константы: ""
        // Вызовы методов: javafx.beans.property.StringProperty.get
        // Доступ к полям: javafx.scene.text.Text.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String getTextInternal() {
        // Байткод инструкций: 11
        // Строковые константы: ""
        // Вызовы методов: javafx.scene.text.Text.getText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.StringProperty textProperty() {
        // Байткод инструкций: 14
        // Строковые константы: ""
        // Вызовы методов: javafx.scene.text.Text$3.<init>
        // Доступ к полям: javafx.scene.text.Text.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setX(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.text.Text.xProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getX() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.text.Text.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty xProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.text.Text$4.<init>
        // Доступ к полям: javafx.scene.text.Text.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setY(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.text.Text.yProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getY() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.text.Text.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty yProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.text.Text$5.<init>
        // Доступ к полям: javafx.scene.text.Text.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setFont(javafx.scene.text.Font arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.text.Text.fontProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.text.Font getFont() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.text.Font.getDefault, javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.text.Text.font
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object getFontInternal() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.text.Text.getFont, javafx.scene.text.Font.getDefault, com.sun.javafx.scene.text.FontHelper.getNativeFont
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty fontProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.text.Font.getDefault, javafx.scene.text.Text$6.<init>
        // Доступ к полям: javafx.scene.text.Text.font
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setTextOrigin(javafx.geometry.VPos arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.text.Text.textOriginProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.geometry.VPos getTextOrigin() {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.scene.text.Text$TextAttribute.getTextOrigin
        // Доступ к полям: javafx.scene.text.Text.attributes, javafx.scene.text.Text$TextAttribute.textOrigin, javafx.scene.text.Text.DEFAULT_TEXT_ORIGIN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty textOriginProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.text.Text.getTextAttribute, javafx.scene.text.Text$TextAttribute.textOriginProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setBoundsType(javafx.scene.text.TextBoundsType arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.text.Text.boundsTypeProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.text.TextBoundsType getBoundsType() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.text.Text.boundsTypeProperty, javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.text.Text.boundsType, javafx.scene.text.Text.DEFAULT_BOUNDS_TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty boundsTypeProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.text.Text$7.<init>
        // Доступ к полям: javafx.scene.text.Text.boundsType, javafx.scene.text.Text.DEFAULT_BOUNDS_TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setWrappingWidth(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.text.Text.wrappingWidthProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getWrappingWidth() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.text.Text.wrappingWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty wrappingWidthProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.text.Text$8.<init>
        // Доступ к полям: javafx.scene.text.Text.wrappingWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setUnderline(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.text.Text.underlineProperty, javafx.beans.property.BooleanProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isUnderline() {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.scene.text.Text$TextAttribute.isUnderline
        // Доступ к полям: javafx.scene.text.Text.attributes, javafx.scene.text.Text$TextAttribute.underline
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final javafx.beans.property.BooleanProperty underlineProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.text.Text.getTextAttribute, javafx.scene.text.Text$TextAttribute.underlineProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setStrikethrough(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.text.Text.strikethroughProperty, javafx.beans.property.BooleanProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isStrikethrough() {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.scene.text.Text$TextAttribute.isStrikethrough
        // Доступ к полям: javafx.scene.text.Text.attributes, javafx.scene.text.Text$TextAttribute.strikethrough
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final javafx.beans.property.BooleanProperty strikethroughProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.text.Text.getTextAttribute, javafx.scene.text.Text$TextAttribute.strikethroughProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setTextAlignment(javafx.scene.text.TextAlignment arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.text.Text.textAlignmentProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.text.TextAlignment getTextAlignment() {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.scene.text.Text$TextAttribute.getTextAlignment
        // Доступ к полям: javafx.scene.text.Text.attributes, javafx.scene.text.Text$TextAttribute.textAlignment, javafx.scene.text.Text.DEFAULT_TEXT_ALIGNMENT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty textAlignmentProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.text.Text.getTextAttribute, javafx.scene.text.Text$TextAttribute.textAlignmentProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setLineSpacing(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.text.Text.lineSpacingProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getLineSpacing() {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.scene.text.Text$TextAttribute.getLineSpacing
        // Доступ к полям: javafx.scene.text.Text.attributes, javafx.scene.text.Text$TextAttribute.lineSpacing
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty lineSpacingProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.text.Text.getTextAttribute, javafx.scene.text.Text$TextAttribute.lineSpacingProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final double getBaselineOffset() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.text.Text.baselineOffsetProperty, javafx.beans.property.ReadOnlyDoubleProperty.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.ReadOnlyDoubleProperty baselineOffsetProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.text.Text.getTextAttribute, javafx.scene.text.Text$TextAttribute.baselineOffsetProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setFontSmoothingType(javafx.scene.text.FontSmoothingType arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.text.Text.fontSmoothingTypeProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.text.FontSmoothingType getFontSmoothingType() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.text.Text.fontSmoothingType, javafx.scene.text.FontSmoothingType.GRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty fontSmoothingTypeProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.text.Text$9.<init>
        // Доступ к полям: javafx.scene.text.Text.fontSmoothingType, javafx.scene.text.FontSmoothingType.GRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void doGeomChanged() {
        // Байткод инструкций: 25
        // Вызовы методов: javafx.beans.binding.ObjectBinding.invalidate, com.sun.javafx.scene.NodeHelper.markDirty
        // Доступ к полям: javafx.scene.text.Text.attributes, javafx.scene.text.Text$TextAttribute.caretBinding, javafx.scene.text.Text$TextAttribute.selectionBinding, com.sun.javafx.scene.DirtyBits.NODE_GEOMETRY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.shape.PathElement[] getSelectionShape() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.text.Text.selectionShapeProperty, javafx.beans.property.ReadOnlyObjectProperty.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ReadOnlyObjectProperty selectionShapeProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.text.Text.getTextAttribute, javafx.scene.text.Text$TextAttribute.selectionShapeProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setSelectionStart(int arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: javafx.scene.text.Text.selectionStartProperty, javafx.beans.property.IntegerProperty.set
        // Доступ к полям: javafx.scene.text.Text.attributes, javafx.scene.text.Text$TextAttribute.selectionStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final int getSelectionStart() {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.scene.text.Text$TextAttribute.getSelectionStart
        // Доступ к полям: javafx.scene.text.Text.attributes, javafx.scene.text.Text$TextAttribute.selectionStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final javafx.beans.property.IntegerProperty selectionStartProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.text.Text.getTextAttribute, javafx.scene.text.Text$TextAttribute.selectionStartProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setSelectionEnd(int arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: javafx.scene.text.Text.selectionEndProperty, javafx.beans.property.IntegerProperty.set
        // Доступ к полям: javafx.scene.text.Text.attributes, javafx.scene.text.Text$TextAttribute.selectionEnd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final int getSelectionEnd() {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.scene.text.Text$TextAttribute.getSelectionEnd
        // Доступ к полям: javafx.scene.text.Text.attributes, javafx.scene.text.Text$TextAttribute.selectionEnd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final javafx.beans.property.IntegerProperty selectionEndProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.text.Text.getTextAttribute, javafx.scene.text.Text$TextAttribute.selectionEndProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty selectionFillProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.text.Text.getTextAttribute, javafx.scene.text.Text$TextAttribute.selectionFillProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setSelectionFill(javafx.scene.paint.Paint arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.text.Text.selectionFillProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.paint.Paint getSelectionFill() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.text.Text.selectionFillProperty, javafx.beans.property.ObjectProperty.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.scene.shape.PathElement[] getCaretShape() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.text.Text.caretShapeProperty, javafx.beans.property.ReadOnlyObjectProperty.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ReadOnlyObjectProperty caretShapeProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.text.Text.getTextAttribute, javafx.scene.text.Text$TextAttribute.caretShapeProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setCaretPosition(int arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: javafx.scene.text.Text.caretPositionProperty, javafx.beans.property.IntegerProperty.set
        // Доступ к полям: javafx.scene.text.Text.attributes, javafx.scene.text.Text$TextAttribute.caretPosition
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final int getCaretPosition() {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.scene.text.Text$TextAttribute.getCaretPosition
        // Доступ к полям: javafx.scene.text.Text.attributes, javafx.scene.text.Text$TextAttribute.caretPosition
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final javafx.beans.property.IntegerProperty caretPositionProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.text.Text.getTextAttribute, javafx.scene.text.Text$TextAttribute.caretPositionProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setCaretBias(boolean arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: javafx.scene.text.Text.caretBiasProperty, javafx.beans.property.BooleanProperty.set
        // Доступ к полям: javafx.scene.text.Text.attributes, javafx.scene.text.Text$TextAttribute.caretBias
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isCaretBias() {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.scene.text.Text.getTextAttribute, javafx.scene.text.Text$TextAttribute.isCaretBias
        // Доступ к полям: javafx.scene.text.Text.attributes, javafx.scene.text.Text$TextAttribute.caretBias
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final javafx.beans.property.BooleanProperty caretBiasProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.text.Text.getTextAttribute, javafx.scene.text.Text$TextAttribute.caretBiasProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.scene.text.HitInfo hitTest(javafx.geometry.Point2D arg0) {
        // Байткод инструкций: 43
        // Вызовы методов: javafx.scene.text.Text.getTextLayout, javafx.geometry.Point2D.getX, javafx.scene.text.Text.getX, javafx.geometry.Point2D.getY, javafx.scene.text.Text.getY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.scene.shape.PathElement[] getRange(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 38
        // Вызовы методов: javafx.scene.text.Text.getTextInternal, java.lang.String.length, javafx.scene.text.Text.getTextLayout, javafx.scene.text.Text.getX, javafx.scene.text.Text.getY
        // Доступ к полям: javafx.scene.text.Text.EMPTY_PATH_ELEMENT_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.scene.shape.PathElement[] caretShape(int arg0, boolean arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: javafx.scene.text.Text.getTextInternal, java.lang.String.length, javafx.scene.text.Text.getX, javafx.scene.text.Text.getY, javafx.scene.text.Text.getYRendering
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.scene.shape.PathElement[] rangeShape(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.text.Text.getRange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.scene.shape.PathElement[] underlineShape(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.text.Text.getRange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private float getYAdjustment(com.sun.javafx.geom.BaseBounds arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: javafx.scene.text.Text.getTextOrigin, javafx.geometry.VPos.ordinal, com.sun.javafx.geom.BaseBounds.getMinY, com.sun.javafx.geom.BaseBounds.getHeight
        // Доступ к полям: javafx.scene.text.Text.DEFAULT_TEXT_ORIGIN, javafx.scene.text.Text$10.$SwitchMap$javafx$geometry$VPos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private float getYRendering() {
        // Байткод инструкций: 89
        // Вызовы методов: javafx.scene.text.Text.isSpan, javafx.scene.text.Text.getLogicalBounds, javafx.scene.text.Text.getTextOrigin, javafx.scene.text.Text.getBoundsType, javafx.scene.text.Text.getVisualBounds и другие...
        // Доступ к полям: javafx.scene.text.Text.DEFAULT_TEXT_ORIGIN, javafx.scene.text.TextBoundsType.VISUAL, javafx.scene.text.Text$10.$SwitchMap$javafx$geometry$VPos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private javafx.geometry.Bounds doComputeLayoutBounds() {
        // Байткод инструкций: 79
        // Вызовы методов: javafx.scene.text.Text.isSpan, javafx.scene.text.Text.getSpanBounds, com.sun.javafx.geom.BaseBounds.getWidth, com.sun.javafx.geom.BaseBounds.getHeight, javafx.geometry.BoundingBox.<init> и другие...
        // Доступ к полям: javafx.scene.text.TextBoundsType.VISUAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.geom.BaseBounds doComputeGeomBounds(com.sun.javafx.geom.BaseBounds arg0, com.sun.javafx.geom.transform.BaseTransform arg1) {
        // Байткод инструкций: 268
        // Вызовы методов: javafx.scene.text.Text.isSpan, com.sun.javafx.scene.shape.ShapeHelper.getMode, javafx.scene.text.Text.getStrokeType, com.sun.javafx.scene.shape.TextHelper.superComputeGeomBounds, javafx.scene.text.Text.getTextLayout и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGShape$Mode.FILL, javafx.scene.shape.StrokeType.INSIDE, javafx.scene.text.TextBoundsType.VISUAL, com.sun.javafx.sg.prism.NGShape$Mode.EMPTY, javafx.geometry.NodeOrientation.RIGHT_TO_LEFT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean doComputeContains(double arg0, double arg1) {
        // Байткод инструкций: 79
        // Вызовы методов: javafx.scene.text.Text.getSpanBounds, com.sun.javafx.geom.BaseBounds.getMinX, com.sun.javafx.geom.BaseBounds.getMinY, javafx.scene.text.Text.getRuns, com.sun.javafx.scene.text.GlyphList.getLocation и другие...
        // Доступ к полям: com.sun.javafx.geom.Point2D.x, com.sun.javafx.geom.Point2D.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private com.sun.javafx.geom.Shape doConfigShape() {
        // Байткод инструкций: 54
        // Вызовы методов: com.sun.javafx.scene.shape.ShapeHelper.getMode, javafx.scene.text.Text.getTextInternal, java.lang.String.length, com.sun.javafx.geom.Path2D.<init>, javafx.scene.text.Text.getShape и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGShape$Mode.EMPTY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.IntegerProperty tabSizeProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.text.Text.getTextAttribute, javafx.scene.text.Text$TextAttribute.tabSizeProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final int getTabSize() {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.scene.text.Text.getTextAttribute, javafx.scene.text.Text$TextAttribute.getTabSize
        // Доступ к полям: javafx.scene.text.Text.attributes, javafx.scene.text.Text$TextAttribute.tabSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final void setTabSize(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.text.Text.tabSizeProperty, javafx.beans.property.IntegerProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.util.List getClassCssMetaData() {
        // Байткод инструкций: 2
        // Доступ к полям: javafx.scene.text.Text$StyleableProperties.STYLEABLES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getCssMetaData() {
        // Байткод инструкций: 2
        // Вызовы методов: javafx.scene.text.Text.getClassCssMetaData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void updatePGText() {
        // Байткод инструкций: 132
        // Вызовы методов: com.sun.javafx.scene.NodeHelper.getPeer, com.sun.javafx.scene.NodeHelper.isDirty, javafx.scene.text.Text.isUnderline, com.sun.javafx.sg.prism.NGText.setUnderline, javafx.scene.text.Text.isStrikethrough и другие...
        // Доступ к полям: com.sun.javafx.scene.DirtyBits.TEXT_ATTRS, javafx.scene.text.FontSmoothingType.GRAY, com.sun.javafx.scene.DirtyBits.TEXT_FONT, com.sun.javafx.scene.DirtyBits.NODE_CONTENTS, com.sun.javafx.scene.DirtyBits.NODE_GEOMETRY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void doUpdatePeer() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.text.Text.updatePGText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private javafx.scene.text.Text$TextAttribute getTextAttribute() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.text.Text$TextAttribute.<init>
        // Доступ к полям: javafx.scene.text.Text.attributes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 165
        // Строковые константы: "Text[", "id=", ", " и еще 18
        // Вызовы методов: java.lang.StringBuilder.<init>, javafx.scene.text.Text.getId, java.lang.StringBuilder.append, javafx.scene.text.Text.getText, javafx.scene.text.Text.getX и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object queryAccessibleAttribute(javafx.scene.AccessibleAttribute arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 299
        // Вызовы методов: javafx.scene.AccessibleAttribute.ordinal, javafx.scene.text.Text.getAccessibleText, java.lang.String.isEmpty, javafx.scene.text.Text.getText, javafx.scene.text.Text.getFont и другие...
        // Доступ к полям: javafx.scene.text.Text$10.$SwitchMap$javafx$scene$AccessibleAttribute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$new$1(javafx.beans.Observable arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.text.Text.checkOrientation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$new$0(javafx.beans.Observable arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.text.Text.checkSpan
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
