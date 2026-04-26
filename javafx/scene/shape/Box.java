package javafx.scene.shape;

// Декомпилировано с демаппингом из: javafx/scene/shape/Box.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class Box extends javafx.scene.shape.Shape3D {

    // ========== ПОЛЯ ==========
    private javafx.scene.shape.TriangleMesh mesh;
    public static final double DEFAULT_SIZE = 2.0;
    private javafx.beans.property.DoubleProperty depth;
    private javafx.beans.property.DoubleProperty height;
    private javafx.beans.property.DoubleProperty width;

    // ========== МЕТОДЫ ==========

    public Box() {
        // Байткод инструкций: 6
        // Числовые константы: 2.0, 2.0, 2.0
        // Вызовы методов: javafx.scene.shape.Box.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Box(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.shape.Shape3D.<init>, com.sun.javafx.scene.shape.BoxHelper.initHelper, javafx.scene.shape.Box.setWidth, javafx.scene.shape.Box.setHeight, javafx.scene.shape.Box.setDepth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setDepth(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.shape.Box.depthProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getDepth() {
        // Байткод инструкций: 11
        // Числовые константы: 2.0
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.shape.Box.depth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty depthProperty() {
        // Байткод инструкций: 16
        // Строковые константы: "depth"
        // Числовые константы: 2.0
        // Вызовы методов: javafx.scene.shape.Box$2.<init>
        // Доступ к полям: javafx.scene.shape.Box.depth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setHeight(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.shape.Box.heightProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getHeight() {
        // Байткод инструкций: 11
        // Числовые константы: 2.0
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.shape.Box.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty heightProperty() {
        // Байткод инструкций: 16
        // Строковые константы: "height"
        // Числовые константы: 2.0
        // Вызовы методов: javafx.scene.shape.Box$3.<init>
        // Доступ к полям: javafx.scene.shape.Box.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setWidth(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.shape.Box.widthProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getWidth() {
        // Байткод инструкций: 11
        // Числовые константы: 2.0
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.shape.Box.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty widthProperty() {
        // Байткод инструкций: 16
        // Строковые константы: "width"
        // Числовые константы: 2.0
        // Вызовы методов: javafx.scene.shape.Box$4.<init>
        // Доступ к полям: javafx.scene.shape.Box.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.sg.prism.NGNode doCreatePeer() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.sg.prism.NGBox.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void doUpdatePeer() {
        // Байткод инструкций: 73
        // Вызовы методов: com.sun.javafx.scene.NodeHelper.isDirty, com.sun.javafx.scene.NodeHelper.getPeer, javafx.scene.shape.Box.getWidth, javafx.scene.shape.Box.getHeight, javafx.scene.shape.Box.getDepth и другие...
        // Доступ к полям: com.sun.javafx.scene.DirtyBits.MESH_GEOM, javafx.scene.shape.Box.key, javafx.scene.shape.Box.manager, javafx.scene.shape.Box.mesh
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.sun.javafx.geom.BaseBounds doComputeGeomBounds(com.sun.javafx.geom.BaseBounds arg0, com.sun.javafx.geom.transform.BaseTransform arg1) {
        // Байткод инструкций: 60
        // Числовые константы: 0.5, 0.5, 0.5
        // Вызовы методов: javafx.scene.shape.Box.getWidth, javafx.scene.shape.Box.getHeight, javafx.scene.shape.Box.getDepth, com.sun.javafx.geom.BaseBounds.makeEmpty, com.sun.javafx.geom.BaseBounds.deriveWithNewBounds и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean doComputeContains(double arg0, double arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: javafx.scene.shape.Box.getWidth, javafx.scene.shape.Box.getHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean doComputeIntersects(com.sun.javafx.geom.PickRay arg0, com.sun.javafx.scene.input.PickResultChooser arg1) {
        // Байткод инструкций: 541
        // Числовые константы: 2.0, 2.0, 2.0, Infinity, Infinity и еще 15
        // Вызовы методов: javafx.scene.shape.Box.getWidth, javafx.scene.shape.Box.getHeight, javafx.scene.shape.Box.getDepth, com.sun.javafx.geom.PickRay.getDirectionNoClone, com.sun.javafx.geom.PickRay.getOriginNoClone и другие...
        // Доступ к полям: com.sun.javafx.geom.Vec3d.x, com.sun.javafx.geom.Vec3d.y, com.sun.javafx.geom.Vec3d.z, javafx.scene.shape.CullFace.FRONT, javafx.scene.shape.CullFace.BACK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static javafx.scene.shape.TriangleMesh createMesh(float arg0, float arg1, float arg2) {
        // Байткод инструкций: 523
        // Вызовы методов: javafx.scene.shape.TriangleMesh.<init>, javafx.scene.shape.TriangleMesh.getPoints, javafx.collections.ObservableFloatArray.setAll, javafx.scene.shape.TriangleMesh.getTexCoords, javafx.scene.shape.TriangleMesh.getFaces и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
