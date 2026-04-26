package javafx.animation;

// Декомпилировано с демаппингом из: javafx/animation/PathTransition.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class PathTransition extends javafx.animation.Transition {

    // ========== ПОЛЯ ==========
    private javafx.beans.property.ObjectProperty node;
    private double totalLength;
    private final java.util.ArrayList segments;
    private static final javafx.scene.Node DEFAULT_NODE;
    private static final int SMOOTH_ZONE = 10;
    private javafx.scene.Node cachedNode;
    private javafx.beans.property.ObjectProperty duration;
    private static final javafx.util.Duration DEFAULT_DURATION;
    private javafx.beans.property.ObjectProperty path;
    private static final javafx.scene.shape.Shape DEFAULT_PATH;
    private javafx.beans.property.ObjectProperty orientation;
    private static final javafx.animation.PathTransition$OrientationType DEFAULT_ORIENTATION;
    private boolean cachedIsNormalRequired;

    // ========== МЕТОДЫ ==========

    public final void setNode(javafx.scene.Node arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.animation.PathTransition.nodeProperty, javafx.beans.property.ObjectProperty.set
        // Доступ к полям: javafx.animation.PathTransition.node
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.Node getNode() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.animation.PathTransition.node, javafx.animation.PathTransition.DEFAULT_NODE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty nodeProperty() {
        // Байткод инструкций: 15
        // Строковые константы: "node"
        // Вызовы методов: javafx.beans.property.SimpleObjectProperty.<init>
        // Доступ к полям: javafx.animation.PathTransition.node, javafx.animation.PathTransition.DEFAULT_NODE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setDuration(javafx.util.Duration arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.util.Duration.equals, javafx.animation.PathTransition.durationProperty, javafx.beans.property.ObjectProperty.set
        // Доступ к полям: javafx.animation.PathTransition.duration, javafx.animation.PathTransition.DEFAULT_DURATION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.util.Duration getDuration() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.animation.PathTransition.duration, javafx.animation.PathTransition.DEFAULT_DURATION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty durationProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.animation.PathTransition$1.<init>
        // Доступ к полям: javafx.animation.PathTransition.duration, javafx.animation.PathTransition.DEFAULT_DURATION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setPath(javafx.scene.shape.Shape arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.animation.PathTransition.pathProperty, javafx.beans.property.ObjectProperty.set
        // Доступ к полям: javafx.animation.PathTransition.path
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.shape.Shape getPath() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.animation.PathTransition.path, javafx.animation.PathTransition.DEFAULT_PATH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty pathProperty() {
        // Байткод инструкций: 15
        // Строковые константы: "path"
        // Вызовы методов: javafx.beans.property.SimpleObjectProperty.<init>
        // Доступ к полям: javafx.animation.PathTransition.path, javafx.animation.PathTransition.DEFAULT_PATH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOrientation(javafx.animation.PathTransition$OrientationType arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.animation.PathTransition$OrientationType.equals, javafx.animation.PathTransition.orientationProperty, javafx.beans.property.ObjectProperty.set
        // Доступ к полям: javafx.animation.PathTransition.orientation, javafx.animation.PathTransition.DEFAULT_ORIENTATION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.animation.PathTransition$OrientationType getOrientation() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.animation.PathTransition.orientation, javafx.animation.PathTransition$OrientationType.NONE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty orientationProperty() {
        // Байткод инструкций: 15
        // Строковые константы: "orientation"
        // Вызовы методов: javafx.beans.property.SimpleObjectProperty.<init>
        // Доступ к полям: javafx.animation.PathTransition.orientation, javafx.animation.PathTransition.DEFAULT_ORIENTATION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public PathTransition(javafx.util.Duration arg0, javafx.scene.shape.Shape arg1, javafx.scene.Node arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: javafx.animation.Transition.<init>, java.util.ArrayList.<init>, javafx.animation.PathTransition.setDuration, javafx.animation.PathTransition.setPath, javafx.animation.PathTransition.setNode
        // Доступ к полям: javafx.animation.PathTransition.totalLength, javafx.animation.PathTransition.segments
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PathTransition(javafx.util.Duration arg0, javafx.scene.shape.Shape arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.animation.PathTransition.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PathTransition() {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.animation.PathTransition.<init>
        // Доступ к полям: javafx.animation.PathTransition.DEFAULT_DURATION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void interpolate(double arg0) {
        // Байткод инструкций: 153
        // Числовые константы: 10.0, 2.0, 2.0, 0.5, 2.0
        // Вызовы методов: java.lang.Math.max, java.lang.Math.min, java.util.ArrayList.size, javafx.animation.PathTransition.findSegment, java.util.ArrayList.get и другие...
        // Доступ к полям: javafx.animation.PathTransition.totalLength, javafx.animation.PathTransition.segments, javafx.animation.PathTransition$Segment.accumLength, javafx.animation.PathTransition$Segment.length, javafx.animation.PathTransition$Segment.prevSeg
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private javafx.scene.Node getTargetNode() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.animation.PathTransition.getNode, javafx.animation.PathTransition.getParentTargetNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean startable(boolean arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: javafx.animation.Transition.startable, javafx.animation.PathTransition.getTargetNode, javafx.animation.PathTransition.getPath, javafx.scene.shape.Shape.getLayoutBounds, javafx.geometry.Bounds.isEmpty
        // Доступ к полям: javafx.animation.PathTransition.cachedNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void sync(boolean arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: javafx.animation.Transition.sync, javafx.animation.PathTransition.getTargetNode, javafx.animation.PathTransition.recomputeSegments, javafx.animation.PathTransition.getOrientation
        // Доступ к полям: javafx.animation.PathTransition.cachedNode, javafx.animation.PathTransition$OrientationType.ORTHOGONAL_TO_TANGENT, javafx.animation.PathTransition.cachedIsNormalRequired
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void recomputeSegments() {
        // Байткод инструкций: 89
        // Вызовы методов: java.util.ArrayList.clear, javafx.animation.PathTransition.getPath, javafx.animation.PathTransition$Segment.getZeroSegment, com.sun.javafx.scene.shape.ShapeHelper.configShape, com.sun.javafx.scene.NodeHelper.getLeafTransform и другие...
        // Доступ к полям: javafx.animation.PathTransition.segments, javafx.animation.PathTransition$Segment.accumLength, javafx.animation.PathTransition.totalLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int findSegment(int arg0, int arg1, double arg2) {
        // Байткод инструкций: 60
        // Вызовы методов: java.util.ArrayList.get, javafx.animation.PathTransition.findSegment и другие...
        // Доступ к полям: javafx.animation.PathTransition.segments, javafx.animation.PathTransition$Segment.isMoveTo, javafx.animation.PathTransition$Segment.accumLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static double interpolate(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 31
        // Числовые константы: 180.0, -360.0, 360.0
        // Вызовы методов: java.lang.Math.abs, javafx.animation.PathTransition.normalize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private static double normalize(double arg0) {
        // Байткод инструкций: 23
        // Числовые константы: 360.0, 360.0, 360.0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

}
