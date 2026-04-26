package javafx.scene.shape;

// Декомпилировано с демаппингом из: javafx/scene/shape/Cylinder.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class Cylinder extends javafx.scene.shape.Shape3D {

    // ========== ПОЛЯ ==========
    static final int DEFAULT_DIVISIONS = 64;
    static final double DEFAULT_RADIUS = 1.0;
    static final double DEFAULT_HEIGHT = 2.0;
    private int divisions;
    private javafx.scene.shape.TriangleMesh mesh;
    private javafx.beans.property.DoubleProperty height;
    private javafx.beans.property.DoubleProperty radius;

    // ========== МЕТОДЫ ==========

    public Cylinder() {
        // Байткод инструкций: 6
        // Числовые константы: 2.0
        // Вызовы методов: javafx.scene.shape.Cylinder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Cylinder(double arg0, double arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.shape.Cylinder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Cylinder(double arg0, double arg1, int arg2) {
        // Байткод инструкций: 24
        // Вызовы методов: javafx.scene.shape.Shape3D.<init>, com.sun.javafx.scene.shape.CylinderHelper.initHelper, javafx.scene.shape.Cylinder.setRadius, javafx.scene.shape.Cylinder.setHeight
        // Доступ к полям: javafx.scene.shape.Cylinder.divisions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setHeight(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.shape.Cylinder.heightProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getHeight() {
        // Байткод инструкций: 11
        // Числовые константы: 2.0
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.shape.Cylinder.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty heightProperty() {
        // Байткод инструкций: 16
        // Строковые константы: "height"
        // Числовые константы: 2.0
        // Вызовы методов: javafx.scene.shape.Cylinder$2.<init>
        // Доступ к полям: javafx.scene.shape.Cylinder.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setRadius(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.shape.Cylinder.radiusProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getRadius() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.shape.Cylinder.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty radiusProperty() {
        // Байткод инструкций: 16
        // Строковые константы: "radius"
        // Вызовы методов: javafx.scene.shape.Cylinder$3.<init>
        // Доступ к полям: javafx.scene.shape.Cylinder.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getDivisions() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.shape.Cylinder.divisions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void doUpdatePeer() {
        // Байткод инструкций: 66
        // Вызовы методов: com.sun.javafx.scene.NodeHelper.isDirty, com.sun.javafx.scene.NodeHelper.getPeer, javafx.scene.shape.Cylinder.getHeight, javafx.scene.shape.Cylinder.getRadius, com.sun.javafx.sg.prism.NGCylinder.updateMesh и другие...
        // Доступ к полям: com.sun.javafx.scene.DirtyBits.MESH_GEOM, javafx.scene.shape.Cylinder.key, javafx.scene.shape.Cylinder.divisions, javafx.scene.shape.Cylinder.manager, javafx.scene.shape.Cylinder.mesh
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.sun.javafx.sg.prism.NGNode doCreatePeer() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.sg.prism.NGCylinder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.geom.BaseBounds doComputeGeomBounds(com.sun.javafx.geom.BaseBounds arg0, com.sun.javafx.geom.transform.BaseTransform arg1) {
        // Байткод инструкций: 44
        // Числовые константы: 0.5
        // Вызовы методов: javafx.scene.shape.Cylinder.getHeight, javafx.scene.shape.Cylinder.getRadius, com.sun.javafx.geom.BaseBounds.makeEmpty, com.sun.javafx.geom.BaseBounds.deriveWithNewBounds, com.sun.javafx.geom.transform.BaseTransform.transform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean doComputeContains(double arg0, double arg1) {
        // Байткод инструкций: 32
        // Числовые константы: 0.5
        // Вызовы методов: javafx.scene.shape.Cylinder.getRadius, javafx.scene.shape.Cylinder.getHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean doComputeIntersects(com.sun.javafx.geom.PickRay arg0, com.sun.javafx.scene.input.PickResultChooser arg1) {
        // Байткод инструкций: 501
        // Числовые константы: 2.0, 2.0, 4.0, Infinity, 2.0 и еще 13
        // Вызовы методов: javafx.scene.shape.Cylinder.getRadius, com.sun.javafx.geom.PickRay.getDirectionNoClone, com.sun.javafx.geom.PickRay.getOriginNoClone, javafx.scene.shape.Cylinder.getHeight, javafx.scene.shape.Cylinder.getCullFace и другие...
        // Доступ к полям: javafx.scene.shape.Cylinder.divisions, javafx.scene.shape.Cylinder.mesh, com.sun.javafx.geom.Vec3d.x, com.sun.javafx.geom.Vec3d.y, com.sun.javafx.geom.Vec3d.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static javafx.scene.shape.TriangleMesh createMesh(int arg0, float arg1, float arg2) {
        // Байткод инструкций: 714
        // Числовые константы: 0.00390625, 0.5, 3.141592653589793, 3.141592653589793, 3.141592653589793 и еще 11
        // Вызовы методов: java.lang.Math.sin, java.lang.Math.cos, javafx.scene.shape.TriangleMesh.<init>, javafx.scene.shape.TriangleMesh.getPoints, javafx.collections.ObservableFloatArray.setAll и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
