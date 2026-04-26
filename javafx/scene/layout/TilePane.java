package javafx.scene.layout;

// Декомпилировано с демаппингом из: javafx/scene/layout/TilePane.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class TilePane extends javafx.scene.layout.Pane {

    // ========== ПОЛЯ ==========
    private static final java.lang.String MARGIN_CONSTRAINT = "tilepane-margin";
    private static final java.lang.String ALIGNMENT_CONSTRAINT = "tilepane-alignment";
    private static final javafx.util.Callback marginAccessor;
    private double _tileWidth;
    private double _tileHeight;
    private javafx.beans.property.ObjectProperty orientation;
    private javafx.beans.property.IntegerProperty prefRows;
    private javafx.beans.property.IntegerProperty prefColumns;
    private javafx.beans.property.DoubleProperty prefTileWidth;
    private javafx.beans.property.DoubleProperty prefTileHeight;
    private javafx.scene.layout.TilePane$TileSizeProperty tileWidth;
    private javafx.scene.layout.TilePane$TileSizeProperty tileHeight;
    private javafx.beans.property.DoubleProperty hgap;
    private javafx.beans.property.DoubleProperty vgap;
    private javafx.beans.property.ObjectProperty alignment;
    private javafx.beans.property.ObjectProperty tileAlignment;
    private int actualRows;
    private int actualColumns;

    // ========== МЕТОДЫ ==========

    public static void setAlignment(javafx.scene.Node arg0, javafx.geometry.Pos arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "tilepane-alignment"
        // Вызовы методов: javafx.scene.layout.TilePane.setConstraint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static javafx.geometry.Pos getAlignment(javafx.scene.Node arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "tilepane-alignment"
        // Вызовы методов: javafx.scene.layout.TilePane.getConstraint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void setMargin(javafx.scene.Node arg0, javafx.geometry.Insets arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "tilepane-margin"
        // Вызовы методов: javafx.scene.layout.TilePane.setConstraint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static javafx.geometry.Insets getMargin(javafx.scene.Node arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "tilepane-margin"
        // Вызовы методов: javafx.scene.layout.TilePane.getConstraint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void clearConstraints(javafx.scene.Node arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.scene.layout.TilePane.setAlignment, javafx.scene.layout.TilePane.setMargin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public TilePane() {
        // Байткод инструкций: 15
        // Числовые константы: -1.0, -1.0
        // Вызовы методов: javafx.scene.layout.Pane.<init>
        // Доступ к полям: javafx.scene.layout.TilePane._tileWidth, javafx.scene.layout.TilePane._tileHeight, javafx.scene.layout.TilePane.actualRows, javafx.scene.layout.TilePane.actualColumns
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public TilePane(javafx.geometry.Orientation arg0) {
        // Байткод инструкций: 18
        // Числовые константы: -1.0, -1.0
        // Вызовы методов: javafx.scene.layout.Pane.<init>, javafx.scene.layout.TilePane.setOrientation
        // Доступ к полям: javafx.scene.layout.TilePane._tileWidth, javafx.scene.layout.TilePane._tileHeight, javafx.scene.layout.TilePane.actualRows, javafx.scene.layout.TilePane.actualColumns
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public TilePane(double arg0, double arg1) {
        // Байткод инструкций: 21
        // Числовые константы: -1.0, -1.0
        // Вызовы методов: javafx.scene.layout.Pane.<init>, javafx.scene.layout.TilePane.setHgap, javafx.scene.layout.TilePane.setVgap
        // Доступ к полям: javafx.scene.layout.TilePane._tileWidth, javafx.scene.layout.TilePane._tileHeight, javafx.scene.layout.TilePane.actualRows, javafx.scene.layout.TilePane.actualColumns
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public TilePane(javafx.geometry.Orientation arg0, double arg1, double arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.layout.TilePane.<init>, javafx.scene.layout.TilePane.setOrientation, javafx.scene.layout.TilePane.setHgap, javafx.scene.layout.TilePane.setVgap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public TilePane(javafx.scene.Node[] arg0) {
        // Байткод инструкций: 20
        // Числовые константы: -1.0, -1.0
        // Вызовы методов: javafx.scene.layout.Pane.<init>, javafx.scene.layout.TilePane.getChildren, javafx.collections.ObservableList.addAll
        // Доступ к полям: javafx.scene.layout.TilePane._tileWidth, javafx.scene.layout.TilePane._tileHeight, javafx.scene.layout.TilePane.actualRows, javafx.scene.layout.TilePane.actualColumns
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public TilePane(javafx.geometry.Orientation arg0, javafx.scene.Node[] arg1) {
        // Байткод инструкций: 23
        // Числовые константы: -1.0, -1.0
        // Вызовы методов: javafx.scene.layout.Pane.<init>, javafx.scene.layout.TilePane.setOrientation, javafx.scene.layout.TilePane.getChildren, javafx.collections.ObservableList.addAll
        // Доступ к полям: javafx.scene.layout.TilePane._tileWidth, javafx.scene.layout.TilePane._tileHeight, javafx.scene.layout.TilePane.actualRows, javafx.scene.layout.TilePane.actualColumns
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public TilePane(double arg0, double arg1, javafx.scene.Node[] arg2) {
        // Байткод инструкций: 26
        // Числовые константы: -1.0, -1.0
        // Вызовы методов: javafx.scene.layout.Pane.<init>, javafx.scene.layout.TilePane.setHgap, javafx.scene.layout.TilePane.setVgap, javafx.scene.layout.TilePane.getChildren, javafx.collections.ObservableList.addAll
        // Доступ к полям: javafx.scene.layout.TilePane._tileWidth, javafx.scene.layout.TilePane._tileHeight, javafx.scene.layout.TilePane.actualRows, javafx.scene.layout.TilePane.actualColumns
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public TilePane(javafx.geometry.Orientation arg0, double arg1, double arg2, javafx.scene.Node[] arg3) {
        // Байткод инструкций: 17
        // Вызовы методов: javafx.scene.layout.TilePane.<init>, javafx.scene.layout.TilePane.setOrientation, javafx.scene.layout.TilePane.setHgap, javafx.scene.layout.TilePane.setVgap, javafx.scene.layout.TilePane.getChildren
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.beans.property.ObjectProperty orientationProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.layout.TilePane$1.<init>
        // Доступ к полям: javafx.scene.layout.TilePane.orientation, javafx.geometry.Orientation.HORIZONTAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOrientation(javafx.geometry.Orientation arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.layout.TilePane.orientationProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.geometry.Orientation getOrientation() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.layout.TilePane.orientation, javafx.geometry.Orientation.HORIZONTAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.IntegerProperty prefRowsProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.layout.TilePane$2.<init>
        // Доступ к полям: javafx.scene.layout.TilePane.prefRows
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setPrefRows(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.layout.TilePane.prefRowsProperty, javafx.beans.property.IntegerProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final int getPrefRows() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.IntegerProperty.get
        // Доступ к полям: javafx.scene.layout.TilePane.prefRows
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final javafx.beans.property.IntegerProperty prefColumnsProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.layout.TilePane$3.<init>
        // Доступ к полям: javafx.scene.layout.TilePane.prefColumns
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setPrefColumns(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.layout.TilePane.prefColumnsProperty, javafx.beans.property.IntegerProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final int getPrefColumns() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.IntegerProperty.get
        // Доступ к полям: javafx.scene.layout.TilePane.prefColumns
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final javafx.beans.property.DoubleProperty prefTileWidthProperty() {
        // Байткод инструкций: 14
        // Числовые константы: -1.0
        // Вызовы методов: javafx.scene.layout.TilePane$4.<init>
        // Доступ к полям: javafx.scene.layout.TilePane.prefTileWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setPrefTileWidth(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.layout.TilePane.prefTileWidthProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getPrefTileWidth() {
        // Байткод инструкций: 11
        // Числовые константы: -1.0
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.layout.TilePane.prefTileWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty prefTileHeightProperty() {
        // Байткод инструкций: 14
        // Числовые константы: -1.0
        // Вызовы методов: javafx.scene.layout.TilePane$5.<init>
        // Доступ к полям: javafx.scene.layout.TilePane.prefTileHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setPrefTileHeight(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.layout.TilePane.prefTileHeightProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getPrefTileHeight() {
        // Байткод инструкций: 11
        // Числовые константы: -1.0
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.layout.TilePane.prefTileHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.ReadOnlyDoubleProperty tileWidthProperty() {
        // Байткод инструкций: 16
        // Строковые константы: "tileWidth"
        // Вызовы методов: javafx.scene.layout.TilePane$6.<init>
        // Доступ к полям: javafx.scene.layout.TilePane.tileWidth, javafx.scene.layout.TilePane._tileWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void invalidateTileWidth() {
        // Байткод инструкций: 13
        // Числовые константы: -1.0
        // Вызовы методов: javafx.scene.layout.TilePane$TileSizeProperty.invalidate
        // Доступ к полям: javafx.scene.layout.TilePane.tileWidth, javafx.scene.layout.TilePane._tileWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getTileWidth() {
        // Байткод инструкций: 21
        // Числовые константы: -1.0
        // Вызовы методов: javafx.scene.layout.TilePane$TileSizeProperty.get, javafx.scene.layout.TilePane.computeTileWidth
        // Доступ к полям: javafx.scene.layout.TilePane.tileWidth, javafx.scene.layout.TilePane._tileWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.ReadOnlyDoubleProperty tileHeightProperty() {
        // Байткод инструкций: 16
        // Строковые константы: "tileHeight"
        // Вызовы методов: javafx.scene.layout.TilePane$7.<init>
        // Доступ к полям: javafx.scene.layout.TilePane.tileHeight, javafx.scene.layout.TilePane._tileHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void invalidateTileHeight() {
        // Байткод инструкций: 13
        // Числовые константы: -1.0
        // Вызовы методов: javafx.scene.layout.TilePane$TileSizeProperty.invalidate
        // Доступ к полям: javafx.scene.layout.TilePane.tileHeight, javafx.scene.layout.TilePane._tileHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getTileHeight() {
        // Байткод инструкций: 21
        // Числовые константы: -1.0
        // Вызовы методов: javafx.scene.layout.TilePane$TileSizeProperty.get, javafx.scene.layout.TilePane.computeTileHeight
        // Доступ к полям: javafx.scene.layout.TilePane.tileHeight, javafx.scene.layout.TilePane._tileHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty hgapProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.layout.TilePane$8.<init>
        // Доступ к полям: javafx.scene.layout.TilePane.hgap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setHgap(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.layout.TilePane.hgapProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getHgap() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.layout.TilePane.hgap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty vgapProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.layout.TilePane$9.<init>
        // Доступ к полям: javafx.scene.layout.TilePane.vgap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setVgap(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.layout.TilePane.vgapProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getVgap() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.layout.TilePane.vgap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.ObjectProperty alignmentProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.layout.TilePane$10.<init>
        // Доступ к полям: javafx.scene.layout.TilePane.alignment, javafx.geometry.Pos.TOP_LEFT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setAlignment(javafx.geometry.Pos arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.layout.TilePane.alignmentProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.geometry.Pos getAlignment() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.layout.TilePane.alignment, javafx.geometry.Pos.TOP_LEFT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.geometry.Pos getAlignmentInternal() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.layout.TilePane.getAlignment
        // Доступ к полям: javafx.geometry.Pos.TOP_LEFT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty tileAlignmentProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.layout.TilePane$11.<init>
        // Доступ к полям: javafx.scene.layout.TilePane.tileAlignment, javafx.geometry.Pos.CENTER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setTileAlignment(javafx.geometry.Pos arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.layout.TilePane.tileAlignmentProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.geometry.Pos getTileAlignment() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.layout.TilePane.tileAlignment, javafx.geometry.Pos.CENTER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.geometry.Pos getTileAlignmentInternal() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.layout.TilePane.getTileAlignment
        // Доступ к полям: javafx.geometry.Pos.CENTER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Orientation getContentBias() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.layout.TilePane.getOrientation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void requestLayout() {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.scene.layout.TilePane.invalidateTileWidth, javafx.scene.layout.TilePane.invalidateTileHeight, javafx.scene.layout.Pane.requestLayout
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected double computeMinWidth(double arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: javafx.scene.layout.TilePane.getContentBias, javafx.scene.layout.TilePane.getInsets, javafx.geometry.Insets.getLeft, javafx.scene.layout.TilePane.getTileWidth, javafx.geometry.Insets.getRight
        // Доступ к полям: javafx.geometry.Orientation.HORIZONTAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    protected double computeMinHeight(double arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: javafx.scene.layout.TilePane.getContentBias, javafx.scene.layout.TilePane.getInsets, javafx.geometry.Insets.getTop, javafx.scene.layout.TilePane.getTileHeight, javafx.geometry.Insets.getBottom
        // Доступ к полям: javafx.geometry.Orientation.VERTICAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    protected double computePrefWidth(double arg0) {
        // Байткод инструкций: 69
        // Числовые константы: -1.0
        // Вызовы методов: javafx.scene.layout.TilePane.getManagedChildren, javafx.scene.layout.TilePane.getInsets, javafx.geometry.Insets.getTop, javafx.scene.layout.TilePane.snapSpaceY, javafx.geometry.Insets.getBottom и другие...
        // Доступ к полям: javafx.geometry.Orientation.HORIZONTAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    protected double computePrefHeight(double arg0) {
        // Байткод инструкций: 69
        // Числовые константы: -1.0
        // Вызовы методов: javafx.scene.layout.TilePane.getManagedChildren, javafx.scene.layout.TilePane.getInsets, javafx.geometry.Insets.getLeft, javafx.scene.layout.TilePane.snapSpaceX, javafx.geometry.Insets.getRight и другие...
        // Доступ к полям: javafx.geometry.Orientation.HORIZONTAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double computeTileWidth() {
        // Байткод инструкций: 65
        // Числовые константы: -1.0, -1.0, -1.0
        // Вызовы методов: javafx.scene.layout.TilePane.getManagedChildren, javafx.scene.layout.TilePane.getPrefTileWidth, java.util.List.size, java.util.List.get, javafx.scene.Node.getContentBias и другие...
        // Доступ к полям: javafx.geometry.Orientation.VERTICAL, javafx.scene.layout.TilePane.marginAccessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double computeTileHeight() {
        // Байткод инструкций: 63
        // Числовые константы: -1.0, -1.0
        // Вызовы методов: javafx.scene.layout.TilePane.getManagedChildren, javafx.scene.layout.TilePane.getPrefTileHeight, java.util.List.size, java.util.List.get, javafx.scene.Node.getContentBias и другие...
        // Доступ к полям: javafx.geometry.Orientation.HORIZONTAL, javafx.scene.layout.TilePane.marginAccessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private int computeOther(int arg0, int arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Math.max, java.lang.Math.ceil
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int computeColumns(double arg0, double arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: javafx.scene.layout.TilePane.getHgap, javafx.scene.layout.TilePane.snapSpaceX, java.lang.Math.max
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int computeRows(double arg0, double arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: javafx.scene.layout.TilePane.getVgap, javafx.scene.layout.TilePane.snapSpaceY, java.lang.Math.max
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private double computeContentWidth(int arg0, double arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: javafx.scene.layout.TilePane.getHgap, javafx.scene.layout.TilePane.snapSpaceX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double computeContentHeight(int arg0, double arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: javafx.scene.layout.TilePane.getVgap, javafx.scene.layout.TilePane.snapSpaceY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    protected void layoutChildren() {
        // Байткод инструкций: 356
        // Числовые константы: -1.0
        // Вызовы методов: javafx.scene.layout.TilePane.getManagedChildren, javafx.scene.layout.TilePane.getAlignmentInternal, javafx.geometry.Pos.getHpos, javafx.geometry.Pos.getVpos, javafx.scene.layout.TilePane.getWidth и другие...
        // Доступ к полям: javafx.geometry.Orientation.HORIZONTAL, javafx.scene.layout.TilePane.actualColumns, javafx.scene.layout.TilePane.actualRows, javafx.geometry.HPos.LEFT, javafx.geometry.VPos.TOP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.util.List getClassCssMetaData() {
        // Байткод инструкций: 2
        // Доступ к полям: javafx.scene.layout.TilePane$StyleableProperties.STYLEABLES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getCssMetaData() {
        // Байткод инструкций: 2
        // Вызовы методов: javafx.scene.layout.TilePane.getClassCssMetaData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Double lambda$layoutChildren$1(double arg0, java.lang.Integer arg1) {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Double.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static javafx.geometry.Insets lambda$static$0(javafx.scene.Node arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.layout.TilePane.getMargin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
