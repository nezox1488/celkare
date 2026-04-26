package javafx.scene.effect;

// Декомпилировано с демаппингом из: javafx/scene/effect/Lighting.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class Lighting extends javafx.scene.effect.Effect {

    // ========== ПОЛЯ ==========
    private final javafx.scene.effect.Light defaultLight;
    private javafx.beans.property.ObjectProperty light;
    private final javafx.scene.effect.Lighting$LightChangeListener lightChangeListener;
    private javafx.beans.property.ObjectProperty bumpInput;
    private javafx.beans.property.ObjectProperty contentInput;
    private javafx.beans.property.DoubleProperty diffuseConstant;
    private javafx.beans.property.DoubleProperty specularConstant;
    private javafx.beans.property.DoubleProperty specularExponent;
    private javafx.beans.property.DoubleProperty surfaceScale;

    // ========== МЕТОДЫ ==========

    com.sun.scenario.effect.PhongLighting createPeer() {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.scene.effect.Lighting.getLightInternal, javafx.scene.effect.Light.getPeer, com.sun.scenario.effect.PhongLighting.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public Lighting() {
        // Байткод инструкций: 33
        // Числовые константы: 10.0
        // Вызовы методов: javafx.scene.effect.Effect.<init>, javafx.scene.effect.Light$Distant.<init>, javafx.scene.effect.Lighting$1.<init>, javafx.scene.effect.Lighting$LightChangeListener.<init>, javafx.scene.effect.Shadow.<init>
        // Доступ к полям: javafx.scene.effect.Lighting.defaultLight, javafx.scene.effect.Lighting.light, javafx.scene.effect.Lighting.lightChangeListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Lighting(javafx.scene.effect.Light arg0) {
        // Байткод инструкций: 36
        // Числовые константы: 10.0
        // Вызовы методов: javafx.scene.effect.Effect.<init>, javafx.scene.effect.Light$Distant.<init>, javafx.scene.effect.Lighting$1.<init>, javafx.scene.effect.Lighting$LightChangeListener.<init>, javafx.scene.effect.Shadow.<init>
        // Доступ к полям: javafx.scene.effect.Lighting.defaultLight, javafx.scene.effect.Lighting.light, javafx.scene.effect.Lighting.lightChangeListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setLight(javafx.scene.effect.Light arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.Lighting.lightProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.effect.Light getLight() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.effect.Lighting.light
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty lightProperty() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.effect.Lighting.light
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    javafx.scene.effect.Effect copy() {
        // Байткод инструкций: 32
        // Вызовы методов: javafx.scene.effect.Lighting.getLight, javafx.scene.effect.Lighting.<init>, javafx.scene.effect.Lighting.getBumpInput, javafx.scene.effect.Lighting.setBumpInput, javafx.scene.effect.Lighting.getContentInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setBumpInput(javafx.scene.effect.Effect arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.Lighting.bumpInputProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.effect.Effect getBumpInput() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.effect.Lighting.bumpInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty bumpInputProperty() {
        // Байткод инструкций: 14
        // Строковые константы: "bumpInput"
        // Вызовы методов: javafx.scene.effect.Effect$EffectInputProperty.<init>
        // Доступ к полям: javafx.scene.effect.Lighting.bumpInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setContentInput(javafx.scene.effect.Effect arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.Lighting.contentInputProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.effect.Effect getContentInput() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.effect.Lighting.contentInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty contentInputProperty() {
        // Байткод инструкций: 14
        // Строковые константы: "contentInput"
        // Вызовы методов: javafx.scene.effect.Effect$EffectInputProperty.<init>
        // Доступ к полям: javafx.scene.effect.Lighting.contentInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean checkChainContains(javafx.scene.effect.Effect arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: javafx.scene.effect.Lighting.getBumpInput, javafx.scene.effect.Lighting.getContentInput, javafx.scene.effect.Effect.checkChainContains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final void setDiffuseConstant(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.Lighting.diffuseConstantProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getDiffuseConstant() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.effect.Lighting.diffuseConstant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty diffuseConstantProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.effect.Lighting$2.<init>
        // Доступ к полям: javafx.scene.effect.Lighting.diffuseConstant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setSpecularConstant(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.Lighting.specularConstantProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getSpecularConstant() {
        // Байткод инструкций: 11
        // Числовые константы: 0.3
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.effect.Lighting.specularConstant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty specularConstantProperty() {
        // Байткод инструкций: 14
        // Числовые константы: 0.3
        // Вызовы методов: javafx.scene.effect.Lighting$3.<init>
        // Доступ к полям: javafx.scene.effect.Lighting.specularConstant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setSpecularExponent(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.Lighting.specularExponentProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getSpecularExponent() {
        // Байткод инструкций: 11
        // Числовые константы: 20.0
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.effect.Lighting.specularExponent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty specularExponentProperty() {
        // Байткод инструкций: 14
        // Числовые константы: 20.0
        // Вызовы методов: javafx.scene.effect.Lighting$4.<init>
        // Доступ к полям: javafx.scene.effect.Lighting.specularExponent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setSurfaceScale(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.Lighting.surfaceScaleProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getSurfaceScale() {
        // Байткод инструкций: 11
        // Числовые константы: 1.5
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.effect.Lighting.surfaceScale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty surfaceScaleProperty() {
        // Байткод инструкций: 14
        // Числовые константы: 1.5
        // Вызовы методов: javafx.scene.effect.Lighting$5.<init>
        // Доступ к полям: javafx.scene.effect.Lighting.surfaceScale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.scene.effect.Light getLightInternal() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.effect.Lighting.getLight
        // Доступ к полям: javafx.scene.effect.Lighting.defaultLight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void update() {
        // Байткод инструкций: 86
        // Числовые константы: 2.0, 2.0, 40.0, 10.0
        // Вызовы методов: javafx.scene.effect.Lighting.getBumpInput, javafx.scene.effect.Effect.sync, javafx.scene.effect.Lighting.getContentInput, javafx.scene.effect.Lighting.getPeer, javafx.scene.effect.Effect.getPeer и другие...
        // Доступ к полям: javafx.scene.effect.Lighting.lightChangeListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.javafx.geom.BaseBounds getBounds(com.sun.javafx.geom.BaseBounds arg0, com.sun.javafx.geom.transform.BaseTransform arg1, javafx.scene.Node arg2, com.sun.javafx.scene.BoundsAccessor arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.scene.effect.Lighting.getContentInput, javafx.scene.effect.Lighting.getInputBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.scenario.effect.Effect createPeer() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.effect.Lighting.createPeer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
