package javafx.scene.shape;

// Декомпилировано с демаппингом из: javafx/scene/shape/Sphere.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class Sphere extends javafx.scene.shape.Shape3D {

    // ========== ПОЛЯ ==========
    static final int DEFAULT_DIVISIONS = 64;
    static final double DEFAULT_RADIUS = 1.0;
    private int divisions;
    private javafx.scene.shape.TriangleMesh mesh;
    private javafx.beans.property.DoubleProperty radius;

    // ========== МЕТОДЫ ==========

    public Sphere() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.shape.Sphere.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Sphere(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.shape.Sphere.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Sphere(double arg0, int arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: javafx.scene.shape.Shape3D.<init>, com.sun.javafx.scene.shape.SphereHelper.initHelper, javafx.scene.shape.Sphere.setRadius
        // Доступ к полям: javafx.scene.shape.Sphere.divisions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setRadius(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.shape.Sphere.radiusProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getRadius() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.shape.Sphere.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty radiusProperty() {
        // Байткод инструкций: 16
        // Строковые константы: "radius"
        // Вызовы методов: javafx.scene.shape.Sphere$2.<init>
        // Доступ к полям: javafx.scene.shape.Sphere.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getDivisions() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.shape.Sphere.divisions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private com.sun.javafx.sg.prism.NGNode doCreatePeer() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.sg.prism.NGSphere.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void doUpdatePeer() {
        // Байткод инструкций: 54
        // Вызовы методов: com.sun.javafx.scene.NodeHelper.isDirty, com.sun.javafx.scene.NodeHelper.getPeer, javafx.scene.shape.Sphere.getRadius, com.sun.javafx.sg.prism.NGSphere.updateMesh, javafx.scene.shape.Sphere$SphereKey.<init> и другие...
        // Доступ к полям: com.sun.javafx.scene.DirtyBits.MESH_GEOM, javafx.scene.shape.Sphere.key, javafx.scene.shape.Sphere.divisions, javafx.scene.shape.Sphere.manager, javafx.scene.shape.Sphere.mesh
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.sun.javafx.geom.BaseBounds doComputeGeomBounds(com.sun.javafx.geom.BaseBounds arg0, com.sun.javafx.geom.transform.BaseTransform arg1) {
        // Байткод инструкций: 31
        // Вызовы методов: javafx.scene.shape.Sphere.getRadius, com.sun.javafx.geom.BaseBounds.makeEmpty, com.sun.javafx.geom.BaseBounds.deriveWithNewBounds, com.sun.javafx.geom.transform.BaseTransform.transform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean doComputeContains(double arg0, double arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: javafx.scene.shape.Sphere.getRadius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean doComputeIntersects(com.sun.javafx.geom.PickRay arg0, com.sun.javafx.scene.input.PickResultChooser arg1) {
        // Байткод инструкций: 276
        // Числовые константы: 2.0, 4.0, 2.0, 2.0, 360.0 и еще 3
        // Вызовы методов: javafx.scene.shape.Sphere.getRadius, com.sun.javafx.geom.PickRay.getDirectionNoClone, com.sun.javafx.geom.PickRay.getOriginNoClone, java.lang.Math.sqrt, com.sun.javafx.geom.PickRay.getNearClip и другие...
        // Доступ к полям: javafx.scene.shape.Sphere.divisions, javafx.scene.shape.Sphere.mesh, com.sun.javafx.geom.Vec3d.x, com.sun.javafx.geom.Vec3d.y, com.sun.javafx.geom.Vec3d.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static int correctDivisions(int arg0) {
        // Байткод инструкций: 8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static javafx.scene.shape.TriangleMesh createMesh(int arg0, float arg1) {
        // Байткод инструкций: 652
        // Числовые константы: 3.1415927, 0.5, 0.5, 3.1415927, 0.00390625 и еще 2
        // Вызовы методов: javafx.scene.shape.Sphere.correctDivisions, java.lang.Math.sin, java.lang.Math.cos, javafx.scene.shape.TriangleMesh.<init>, javafx.scene.shape.TriangleMesh.getPoints и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
