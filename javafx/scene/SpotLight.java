package javafx.scene;

// Декомпилировано с демаппингом из: javafx/scene/SpotLight.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class SpotLight extends javafx.scene.PointLight {

    // ========== ПОЛЯ ==========
    private javafx.beans.property.ObjectProperty direction;
    private static final javafx.geometry.Point3D DEFAULT_DIRECTION;
    private javafx.beans.property.DoubleProperty innerAngle;
    private static final double DEFAULT_INNER_ANGLE;
    private javafx.beans.property.DoubleProperty outerAngle;
    private static final double DEFAULT_OUTER_ANGLE;
    private javafx.beans.property.DoubleProperty falloff;
    private static final double DEFAULT_FALLOFF;

    // ========== МЕТОДЫ ==========

    public SpotLight() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.PointLight.<init>, com.sun.javafx.scene.SpotLightHelper.initHelper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SpotLight(javafx.scene.paint.Color arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.PointLight.<init>, com.sun.javafx.scene.SpotLightHelper.initHelper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setDirection(javafx.geometry.Point3D arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.SpotLight.directionProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.geometry.Point3D getDirection() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.SpotLight.direction, javafx.scene.SpotLight.DEFAULT_DIRECTION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty directionProperty() {
        // Байткод инструкций: 16
        // Строковые константы: "direction"
        // Вызовы методов: javafx.scene.SpotLight$2.<init>
        // Доступ к полям: javafx.scene.SpotLight.direction, javafx.scene.SpotLight.DEFAULT_DIRECTION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setInnerAngle(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.SpotLight.innerAngleProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getInnerAngle() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.SpotLight.innerAngle, javafx.scene.SpotLight.DEFAULT_INNER_ANGLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty innerAngleProperty() {
        // Байткод инструкций: 13
        // Строковые константы: "innerAngle"
        // Вызовы методов: javafx.scene.SpotLight.getLightDoubleProperty
        // Доступ к полям: javafx.scene.SpotLight.innerAngle, javafx.scene.SpotLight.DEFAULT_INNER_ANGLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOuterAngle(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.SpotLight.outerAngleProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getOuterAngle() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.SpotLight.outerAngle, javafx.scene.SpotLight.DEFAULT_OUTER_ANGLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty outerAngleProperty() {
        // Байткод инструкций: 13
        // Строковые константы: "outerAngle"
        // Вызовы методов: javafx.scene.SpotLight.getLightDoubleProperty
        // Доступ к полям: javafx.scene.SpotLight.outerAngle, javafx.scene.SpotLight.DEFAULT_OUTER_ANGLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setFalloff(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.SpotLight.falloffProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getFalloff() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.SpotLight.falloff, javafx.scene.SpotLight.DEFAULT_FALLOFF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty falloffProperty() {
        // Байткод инструкций: 13
        // Строковые константы: "falloff"
        // Вызовы методов: javafx.scene.SpotLight.getLightDoubleProperty
        // Доступ к полям: javafx.scene.SpotLight.falloff, javafx.scene.SpotLight.DEFAULT_FALLOFF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.sg.prism.NGNode doCreatePeer() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.sg.prism.NGSpotLight.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void doUpdatePeer() {
        // Байткод инструкций: 29
        // Вызовы методов: javafx.scene.SpotLight.isDirty, javafx.scene.SpotLight.getPeer, javafx.scene.SpotLight.getDirection, com.sun.javafx.sg.prism.NGSpotLight.setDirection, javafx.scene.SpotLight.getInnerAngle
        // Доступ к полям: com.sun.javafx.scene.DirtyBits.NODE_LIGHT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
