package javafx.scene;

// Декомпилировано с демаппингом из: javafx/scene/Node$NodeTransformation.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class Node$NodeTransformation {

    // ========== ПОЛЯ ==========
    private javafx.beans.property.DoubleProperty translateX;
    private javafx.beans.property.DoubleProperty translateY;
    private javafx.beans.property.DoubleProperty translateZ;
    private javafx.beans.property.DoubleProperty scaleX;
    private javafx.beans.property.DoubleProperty scaleY;
    private javafx.beans.property.DoubleProperty scaleZ;
    private javafx.beans.property.DoubleProperty rotate;
    private javafx.beans.property.ObjectProperty rotationAxis;
    private javafx.collections.ObservableList transforms;
    private javafx.scene.Node$LazyTransformProperty localToParentTransform;
    private javafx.scene.Node$LazyTransformProperty localToSceneTransform;
    private int listenerReasons;
    private javafx.beans.InvalidationListener localToSceneInvLstnr;
    final javafx.scene.Node this$0;

    // ========== МЕТОДЫ ==========

    private Node$NodeTransformation(javafx.scene.Node arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: javafx.scene.Node$NodeTransformation.this$0, javafx.scene.Node$NodeTransformation.listenerReasons
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private javafx.beans.InvalidationListener getLocalToSceneInvalidationListener() {
        // Байткод инструкций: 11
        // Доступ к полям: javafx.scene.Node$NodeTransformation.localToSceneInvLstnr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void incListenerReasons() {
        // Байткод инструкций: 22
        // Вызовы методов: javafx.scene.Node.getParent, javafx.scene.Node.localToSceneTransformProperty, javafx.scene.Node$NodeTransformation.getLocalToSceneInvalidationListener, javafx.beans.property.ReadOnlyObjectProperty.addListener
        // Доступ к полям: javafx.scene.Node$NodeTransformation.listenerReasons, javafx.scene.Node$NodeTransformation.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void decListenerReasons() {
        // Байткод инструкций: 29
        // Вызовы методов: javafx.scene.Node.getParent, javafx.scene.Node.localToSceneTransformProperty, javafx.scene.Node$NodeTransformation.getLocalToSceneInvalidationListener, javafx.beans.property.ReadOnlyObjectProperty.removeListener, javafx.scene.Node$LazyTransformProperty.validityUnknown
        // Доступ к полям: javafx.scene.Node$NodeTransformation.listenerReasons, javafx.scene.Node$NodeTransformation.this$0, javafx.scene.Node$NodeTransformation.localToSceneTransform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.transform.Transform getLocalToParentTransform() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node$NodeTransformation.localToParentTransformProperty, javafx.beans.property.ReadOnlyObjectProperty.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ReadOnlyObjectProperty localToParentTransformProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Node$NodeTransformation$1.<init>
        // Доступ к полям: javafx.scene.Node$NodeTransformation.localToParentTransform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void invalidateLocalToParentTransform() {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.scene.Node$LazyTransformProperty.invalidate
        // Доступ к полям: javafx.scene.Node$NodeTransformation.localToParentTransform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.transform.Transform getLocalToSceneTransform() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Node$NodeTransformation.localToSceneTransformProperty, javafx.beans.property.ReadOnlyObjectProperty.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ReadOnlyObjectProperty localToSceneTransformProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Node$NodeTransformation$LocalToSceneTransformProperty.<init>
        // Доступ к полям: javafx.scene.Node$NodeTransformation.localToSceneTransform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void invalidateLocalToSceneTransform() {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.scene.Node$LazyTransformProperty.invalidate
        // Доступ к полям: javafx.scene.Node$NodeTransformation.localToSceneTransform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double getTranslateX() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.Node$NodeTransformation.translateX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty translateXProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.Node$NodeTransformation$2.<init>
        // Доступ к полям: javafx.scene.Node$NodeTransformation.translateX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double getTranslateY() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.Node$NodeTransformation.translateY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty translateYProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.Node$NodeTransformation$3.<init>
        // Доступ к полям: javafx.scene.Node$NodeTransformation.translateY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double getTranslateZ() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.Node$NodeTransformation.translateZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty translateZProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.Node$NodeTransformation$4.<init>
        // Доступ к полям: javafx.scene.Node$NodeTransformation.translateZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double getScaleX() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.Node$NodeTransformation.scaleX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty scaleXProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.Node$NodeTransformation$5.<init>
        // Доступ к полям: javafx.scene.Node$NodeTransformation.scaleX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double getScaleY() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.Node$NodeTransformation.scaleY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty scaleYProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.Node$NodeTransformation$6.<init>
        // Доступ к полям: javafx.scene.Node$NodeTransformation.scaleY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double getScaleZ() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.Node$NodeTransformation.scaleZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty scaleZProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.Node$NodeTransformation$7.<init>
        // Доступ к полям: javafx.scene.Node$NodeTransformation.scaleZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double getRotate() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.Node$NodeTransformation.rotate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty rotateProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.Node$NodeTransformation$8.<init>
        // Доступ к полям: javafx.scene.Node$NodeTransformation.rotate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Point3D getRotationAxis() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.Node$NodeTransformation.rotationAxis, javafx.scene.Node.DEFAULT_ROTATION_AXIS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty rotationAxisProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.Node$NodeTransformation$9.<init>
        // Доступ к полям: javafx.scene.Node$NodeTransformation.rotationAxis, javafx.scene.Node.DEFAULT_ROTATION_AXIS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.collections.ObservableList getTransforms() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.Node$NodeTransformation$10.<init>
        // Доступ к полям: javafx.scene.Node$NodeTransformation.transforms
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean canSetTranslateX() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.beans.property.DoubleProperty.isBound
        // Доступ к полям: javafx.scene.Node$NodeTransformation.translateX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean canSetTranslateY() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.beans.property.DoubleProperty.isBound
        // Доступ к полям: javafx.scene.Node$NodeTransformation.translateY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean canSetTranslateZ() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.beans.property.DoubleProperty.isBound
        // Доступ к полям: javafx.scene.Node$NodeTransformation.translateZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean canSetScaleX() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.beans.property.DoubleProperty.isBound
        // Доступ к полям: javafx.scene.Node$NodeTransformation.scaleX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean canSetScaleY() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.beans.property.DoubleProperty.isBound
        // Доступ к полям: javafx.scene.Node$NodeTransformation.scaleY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean canSetScaleZ() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.beans.property.DoubleProperty.isBound
        // Доступ к полям: javafx.scene.Node$NodeTransformation.scaleZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean canSetRotate() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.beans.property.DoubleProperty.isBound
        // Доступ к полям: javafx.scene.Node$NodeTransformation.rotate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasTransforms() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.collections.ObservableList.isEmpty
        // Доступ к полям: javafx.scene.Node$NodeTransformation.transforms
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasScaleOrRotate() {
        // Байткод инструкций: 50
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.Node$NodeTransformation.scaleX, javafx.scene.Node$NodeTransformation.scaleY, javafx.scene.Node$NodeTransformation.scaleZ, javafx.scene.Node$NodeTransformation.rotate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void lambda$getLocalToSceneInvalidationListener$0(javafx.beans.Observable arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.Node$NodeTransformation.invalidateLocalToSceneTransform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
