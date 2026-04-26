package javafx.scene.shape;

// Декомпилировано с демаппингом из: javafx/scene/shape/Shape3D.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class Shape3D extends javafx.scene.Node {

    // ========== ПОЛЯ ==========
    private static final javafx.scene.paint.PhongMaterial DEFAULT_MATERIAL;
    javafx.scene.shape.PredefinedMeshManager manager;
    javafx.scene.shape.Shape3D$Key key;
    private javafx.beans.property.ObjectProperty material;
    private javafx.beans.property.ObjectProperty drawMode;
    private javafx.beans.property.ObjectProperty cullFace;

    // ========== МЕТОДЫ ==========

    protected Shape3D() {
        // Байткод инструкций: 17
        // Строковые константы: "System can't support Condition..."
        // Вызовы методов: javafx.scene.Node.<init>, javafx.scene.shape.PredefinedMeshManager.getInstance, javafx.application.Platform.isSupported, java.lang.Class.getName, com.sun.javafx.logging.PlatformLogger.getLogger
        // Доступ к полям: javafx.scene.shape.Shape3D.manager, javafx.application.ConditionalFeature.SCENE3D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setMaterial(javafx.scene.paint.Material arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.shape.Shape3D.materialProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.paint.Material getMaterial() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.shape.Shape3D.material
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty materialProperty() {
        // Байткод инструкций: 15
        // Строковые константы: "material"
        // Вызовы методов: javafx.scene.shape.Shape3D$2.<init>
        // Доступ к полям: javafx.scene.shape.Shape3D.material
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setDrawMode(javafx.scene.shape.DrawMode arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.shape.Shape3D.drawModeProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.shape.DrawMode getDrawMode() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.shape.Shape3D.drawMode, javafx.scene.shape.DrawMode.FILL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty drawModeProperty() {
        // Байткод инструкций: 16
        // Строковые константы: "drawMode"
        // Вызовы методов: javafx.scene.shape.Shape3D$3.<init>
        // Доступ к полям: javafx.scene.shape.Shape3D.drawMode, javafx.scene.shape.DrawMode.FILL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setCullFace(javafx.scene.shape.CullFace arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.shape.Shape3D.cullFaceProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.shape.CullFace getCullFace() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.shape.Shape3D.cullFace, javafx.scene.shape.CullFace.BACK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty cullFaceProperty() {
        // Байткод инструкций: 16
        // Строковые константы: "cullFace"
        // Вызовы методов: javafx.scene.shape.Shape3D$4.<init>
        // Доступ к полям: javafx.scene.shape.Shape3D.cullFace, javafx.scene.shape.CullFace.BACK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.geom.BaseBounds doComputeGeomBounds(com.sun.javafx.geom.BaseBounds arg0, com.sun.javafx.geom.transform.BaseTransform arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.javafx.geom.BoxBounds.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean doComputeContains(double arg0, double arg1) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void doUpdatePeer() {
        // Байткод инструкций: 58
        // Вызовы методов: com.sun.javafx.scene.NodeHelper.getPeer, com.sun.javafx.scene.NodeHelper.isDirty, javafx.scene.shape.Shape3D.getMaterial, com.sun.javafx.scene.paint.MaterialHelper.updatePG, com.sun.javafx.scene.paint.MaterialHelper.getNGMaterial и другие...
        // Доступ к полям: com.sun.javafx.scene.DirtyBits.MATERIAL, javafx.scene.shape.Shape3D.DEFAULT_MATERIAL, com.sun.javafx.scene.DirtyBits.NODE_DRAWMODE, javafx.scene.shape.DrawMode.FILL, com.sun.javafx.scene.DirtyBits.NODE_CULLFACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
