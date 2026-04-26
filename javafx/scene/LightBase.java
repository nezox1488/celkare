package javafx.scene;

// Декомпилировано с демаппингом из: javafx/scene/LightBase.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class LightBase extends javafx.scene.Node {

    // ========== ПОЛЯ ==========
    private com.sun.javafx.geom.transform.Affine3D localToSceneTx;
    private javafx.beans.property.ObjectProperty color;
    private javafx.beans.property.BooleanProperty lightOn;
    private javafx.collections.ObservableList scope;
    private javafx.collections.ObservableList exclusionScope;

    // ========== МЕТОДЫ ==========

    protected LightBase() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.LightBase.<init>
        // Доступ к полям: javafx.scene.paint.Color.WHITE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected LightBase(javafx.scene.paint.Color arg0) {
        // Байткод инструкций: 29
        // Строковые константы: "System can't support Condition..."
        // Вызовы методов: javafx.scene.Node.<init>, com.sun.javafx.geom.transform.Affine3D.<init>, com.sun.javafx.scene.LightBaseHelper.initHelper, javafx.application.Platform.isSupported, java.lang.Class.getName
        // Доступ к полям: javafx.scene.LightBase.localToSceneTx, javafx.application.ConditionalFeature.SCENE3D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setColor(javafx.scene.paint.Color arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.LightBase.colorProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.paint.Color getColor() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.LightBase.color
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty colorProperty() {
        // Байткод инструкций: 15
        // Строковые константы: "color"
        // Вызовы методов: javafx.scene.LightBase$2.<init>
        // Доступ к полям: javafx.scene.LightBase.color
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setLightOn(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.LightBase.lightOnProperty, javafx.beans.property.BooleanProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isLightOn() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.BooleanProperty.get
        // Доступ к полям: javafx.scene.LightBase.lightOn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final javafx.beans.property.BooleanProperty lightOnProperty() {
        // Байткод инструкций: 16
        // Строковые константы: "lightOn"
        // Вызовы методов: javafx.scene.LightBase$3.<init>
        // Доступ к полям: javafx.scene.LightBase.lightOn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.collections.ObservableList getScope() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.LightBase$4.<init>
        // Доступ к полям: javafx.scene.LightBase.scope
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.collections.ObservableList getExclusionScope() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.LightBase$5.<init>
        // Доступ к полям: javafx.scene.LightBase.exclusionScope
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void doOnChanged(javafx.collections.ListChangeListener$Change arg0, javafx.collections.ObservableList arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: com.sun.javafx.scene.NodeHelper.markDirty, javafx.collections.ListChangeListener$Change.next, javafx.collections.ListChangeListener$Change.getRemoved, java.util.List.forEach, javafx.collections.ListChangeListener$Change.getAddedSubList
        // Доступ к полям: com.sun.javafx.scene.DirtyBits.NODE_LIGHT_SCOPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void scenesChanged(javafx.scene.Scene arg0, javafx.scene.SubScene arg1, javafx.scene.Scene arg2, javafx.scene.SubScene arg3) {
        // Байткод инструкций: 27
        // Вызовы методов: javafx.scene.SubScene.removeLight, javafx.scene.Scene.removeLight, javafx.scene.SubScene.addLight, javafx.scene.Scene.addLight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    javafx.beans.property.DoubleProperty getLightDoubleProperty(java.lang.String arg0, double arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.scene.LightBase$6.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void markOwnerDirty() {
        // Байткод инструкций: 18
        // Вызовы методов: javafx.scene.LightBase.getSubScene, javafx.scene.SubScene.markContentDirty, javafx.scene.LightBase.getScene, javafx.scene.Scene.setNeedsRepaint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void markChildrenDirty(javafx.scene.Node arg0) {
        // Байткод инструкций: 50
        // Вызовы методов: com.sun.javafx.scene.NodeHelper.markDirty, javafx.scene.Parent.getChildren, javafx.collections.ObservableList.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: com.sun.javafx.scene.DirtyBits.NODE_DRAWMODE, javafx.scene.LightBase.scope, javafx.scene.LightBase.exclusionScope
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void doMarkDirty(com.sun.javafx.scene.DirtyBits arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: javafx.scene.LightBase.getScope, javafx.collections.ObservableList.isEmpty, javafx.scene.LightBase.markOwnerDirty, javafx.collections.ObservableList.forEach
        // Доступ к полям: javafx.scene.LightBase.scope, com.sun.javafx.scene.DirtyBits.NODE_LIGHT_SCOPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void doUpdatePeer() {
        // Байткод инструкций: 96
        // Вызовы методов: javafx.scene.LightBase.getPeer, javafx.scene.LightBase.isDirty, javafx.scene.LightBase.getColor, com.sun.javafx.tk.Toolkit.getPaintAccessor, com.sun.javafx.tk.Toolkit$PaintAccessor.getPlatformPaint и другие...
        // Доступ к полям: com.sun.javafx.scene.DirtyBits.NODE_LIGHT, javafx.scene.paint.Color.WHITE, com.sun.javafx.scene.DirtyBits.NODE_LIGHT_SCOPE, javafx.scene.LightBase.scope, javafx.scene.LightBase.exclusionScope
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.sun.javafx.geom.BaseBounds doComputeGeomBounds(com.sun.javafx.geom.BaseBounds arg0, com.sun.javafx.geom.transform.BaseTransform arg1) {
        // Байткод инструкций: 4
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

    private static com.sun.javafx.sg.prism.NGNode lambda$doUpdatePeer$3(javafx.scene.Node arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.Node.getPeer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.sun.javafx.sg.prism.NGNode lambda$doUpdatePeer$2(javafx.scene.Node arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.Node.getPeer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$doOnChanged$1(javafx.collections.ObservableList arg0, javafx.scene.Node arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.collections.ObservableList.remove, javafx.scene.LightBase.markChildrenDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$new$0(javafx.beans.Observable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.scene.NodeHelper.markDirty
        // Доступ к полям: com.sun.javafx.scene.DirtyBits.NODE_LIGHT_TRANSFORM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
