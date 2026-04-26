package javafx.scene.effect;

// Декомпилировано с демаппингом из: javafx/scene/effect/DisplacementMap.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class DisplacementMap extends javafx.scene.effect.Effect {

    // ========== ПОЛЯ ==========
    private javafx.beans.property.ObjectProperty input;
    private final javafx.scene.effect.FloatMap defaultMap;
    private javafx.beans.property.ObjectProperty mapData;
    private final javafx.scene.effect.DisplacementMap$MapDataChangeListener mapDataChangeListener;
    private javafx.beans.property.DoubleProperty scaleX;
    private javafx.beans.property.DoubleProperty scaleY;
    private javafx.beans.property.DoubleProperty offsetX;
    private javafx.beans.property.DoubleProperty offsetY;
    private javafx.beans.property.BooleanProperty wrap;

    // ========== МЕТОДЫ ==========

    com.sun.scenario.effect.DisplacementMap createPeer() {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.scenario.effect.FloatMap.<init>, com.sun.scenario.effect.DisplacementMap.<init>
        // Доступ к полям: com.sun.scenario.effect.Effect.DefaultInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public DisplacementMap() {
        // Байткод инструкций: 23
        // Вызовы методов: javafx.scene.effect.Effect.<init>, javafx.scene.effect.FloatMap.<init>, javafx.scene.effect.DisplacementMap$MapDataChangeListener.<init>, javafx.scene.effect.DisplacementMap.setMapData
        // Доступ к полям: javafx.scene.effect.DisplacementMap.defaultMap, javafx.scene.effect.DisplacementMap.mapDataChangeListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DisplacementMap(javafx.scene.effect.FloatMap arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: javafx.scene.effect.Effect.<init>, javafx.scene.effect.FloatMap.<init>, javafx.scene.effect.DisplacementMap$MapDataChangeListener.<init>, javafx.scene.effect.DisplacementMap.setMapData
        // Доступ к полям: javafx.scene.effect.DisplacementMap.defaultMap, javafx.scene.effect.DisplacementMap.mapDataChangeListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DisplacementMap(javafx.scene.effect.FloatMap arg0, double arg1, double arg2, double arg3, double arg4) {
        // Байткод инструкций: 31
        // Вызовы методов: javafx.scene.effect.Effect.<init>, javafx.scene.effect.FloatMap.<init>, javafx.scene.effect.DisplacementMap$MapDataChangeListener.<init>, javafx.scene.effect.DisplacementMap.setMapData, javafx.scene.effect.DisplacementMap.setOffsetX
        // Доступ к полям: javafx.scene.effect.DisplacementMap.defaultMap, javafx.scene.effect.DisplacementMap.mapDataChangeListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setInput(javafx.scene.effect.Effect arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.DisplacementMap.inputProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.effect.Effect getInput() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.effect.DisplacementMap.input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty inputProperty() {
        // Байткод инструкций: 14
        // Строковые константы: "input"
        // Вызовы методов: javafx.scene.effect.Effect$EffectInputProperty.<init>
        // Доступ к полям: javafx.scene.effect.DisplacementMap.input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean checkChainContains(javafx.scene.effect.Effect arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: javafx.scene.effect.DisplacementMap.getInput, javafx.scene.effect.Effect.checkChainContains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final void setMapData(javafx.scene.effect.FloatMap arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.DisplacementMap.mapDataProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.effect.FloatMap getMapData() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.effect.DisplacementMap.mapData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty mapDataProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.effect.DisplacementMap$1.<init>
        // Доступ к полям: javafx.scene.effect.DisplacementMap.mapData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setScaleX(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.DisplacementMap.scaleXProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getScaleX() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.effect.DisplacementMap.scaleX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty scaleXProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.effect.DisplacementMap$2.<init>
        // Доступ к полям: javafx.scene.effect.DisplacementMap.scaleX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setScaleY(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.DisplacementMap.scaleYProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getScaleY() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.effect.DisplacementMap.scaleY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty scaleYProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.effect.DisplacementMap$3.<init>
        // Доступ к полям: javafx.scene.effect.DisplacementMap.scaleY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOffsetX(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.DisplacementMap.offsetXProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getOffsetX() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.effect.DisplacementMap.offsetX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty offsetXProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.effect.DisplacementMap$4.<init>
        // Доступ к полям: javafx.scene.effect.DisplacementMap.offsetX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOffsetY(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.DisplacementMap.offsetYProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getOffsetY() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.effect.DisplacementMap.offsetY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty offsetYProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.effect.DisplacementMap$5.<init>
        // Доступ к полям: javafx.scene.effect.DisplacementMap.offsetY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setWrap(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.DisplacementMap.wrapProperty, javafx.beans.property.BooleanProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isWrap() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.BooleanProperty.get
        // Доступ к полям: javafx.scene.effect.DisplacementMap.wrap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final javafx.beans.property.BooleanProperty wrapProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.effect.DisplacementMap$6.<init>
        // Доступ к полям: javafx.scene.effect.DisplacementMap.wrap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void update() {
        // Байткод инструкций: 73
        // Вызовы методов: javafx.scene.effect.DisplacementMap.getInput, javafx.scene.effect.Effect.sync, javafx.scene.effect.DisplacementMap.getPeer, javafx.scene.effect.Effect.getPeer, com.sun.scenario.effect.DisplacementMap.setContentInput и другие...
        // Доступ к полям: javafx.scene.effect.DisplacementMap.mapDataChangeListener, javafx.scene.effect.DisplacementMap.defaultMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.javafx.geom.BaseBounds getBounds(com.sun.javafx.geom.BaseBounds arg0, com.sun.javafx.geom.transform.BaseTransform arg1, javafx.scene.Node arg2, com.sun.javafx.scene.BoundsAccessor arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.effect.DisplacementMap.getInput, javafx.scene.effect.DisplacementMap.getInputBounds, javafx.scene.effect.DisplacementMap.transformBounds
        // Доступ к полям: com.sun.javafx.geom.transform.BaseTransform.IDENTITY_TRANSFORM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    javafx.scene.effect.Effect copy() {
        // Байткод инструкций: 21
        // Вызовы методов: javafx.scene.effect.DisplacementMap.getMapData, javafx.scene.effect.FloatMap.copy, javafx.scene.effect.DisplacementMap.getOffsetX, javafx.scene.effect.DisplacementMap.getOffsetY, javafx.scene.effect.DisplacementMap.getScaleX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.scenario.effect.Effect createPeer() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.effect.DisplacementMap.createPeer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
