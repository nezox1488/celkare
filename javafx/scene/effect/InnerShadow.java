package javafx.scene.effect;

// Декомпилировано с демаппингом из: javafx/scene/effect/InnerShadow.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class InnerShadow extends javafx.scene.effect.Effect {

    // ========== ПОЛЯ ==========
    private boolean changeIsLocal;
    private javafx.beans.property.ObjectProperty input;
    private javafx.beans.property.DoubleProperty radius;
    private javafx.beans.property.DoubleProperty width;
    private javafx.beans.property.DoubleProperty height;
    private javafx.beans.property.ObjectProperty blurType;
    private javafx.beans.property.DoubleProperty choke;
    private javafx.beans.property.ObjectProperty color;
    private javafx.beans.property.DoubleProperty offsetX;
    private javafx.beans.property.DoubleProperty offsetY;

    // ========== МЕТОДЫ ==========

    public InnerShadow() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.effect.Effect.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public InnerShadow(double arg0, javafx.scene.paint.Color arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.scene.effect.Effect.<init>, javafx.scene.effect.InnerShadow.setRadius, javafx.scene.effect.InnerShadow.setColor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public InnerShadow(double arg0, double arg1, double arg2, javafx.scene.paint.Color arg3) {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.scene.effect.Effect.<init>, javafx.scene.effect.InnerShadow.setRadius, javafx.scene.effect.InnerShadow.setOffsetX, javafx.scene.effect.InnerShadow.setOffsetY, javafx.scene.effect.InnerShadow.setColor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public InnerShadow(javafx.scene.effect.BlurType arg0, javafx.scene.paint.Color arg1, double arg2, double arg3, double arg4, double arg5) {
        // Байткод инструкций: 21
        // Вызовы методов: javafx.scene.effect.Effect.<init>, javafx.scene.effect.InnerShadow.setBlurType, javafx.scene.effect.InnerShadow.setColor, javafx.scene.effect.InnerShadow.setRadius, javafx.scene.effect.InnerShadow.setChoke
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.scenario.effect.InnerShadow createPeer() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.InnerShadow.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setInput(javafx.scene.effect.Effect arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.InnerShadow.inputProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.effect.Effect getInput() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.effect.InnerShadow.input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty inputProperty() {
        // Байткод инструкций: 14
        // Строковые константы: "input"
        // Вызовы методов: javafx.scene.effect.Effect$EffectInputProperty.<init>
        // Доступ к полям: javafx.scene.effect.InnerShadow.input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean checkChainContains(javafx.scene.effect.Effect arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: javafx.scene.effect.InnerShadow.getInput, javafx.scene.effect.Effect.checkChainContains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final void setRadius(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.InnerShadow.radiusProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getRadius() {
        // Байткод инструкций: 11
        // Числовые константы: 10.0
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.effect.InnerShadow.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty radiusProperty() {
        // Байткод инструкций: 14
        // Числовые константы: 10.0
        // Вызовы методов: javafx.scene.effect.InnerShadow$1.<init>
        // Доступ к полям: javafx.scene.effect.InnerShadow.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void updateRadius(double arg0) {
        // Байткод инструкций: 56
        // Числовые константы: 2.0, 2.0, 2.0
        // Вызовы методов: javafx.beans.property.DoubleProperty.isBound, javafx.scene.effect.InnerShadow.getWidth, javafx.scene.effect.InnerShadow.setHeight, javafx.scene.effect.InnerShadow.getHeight, javafx.scene.effect.InnerShadow.setWidth и другие...
        // Доступ к полям: javafx.scene.effect.InnerShadow.width, javafx.scene.effect.InnerShadow.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setWidth(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.InnerShadow.widthProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getWidth() {
        // Байткод инструкций: 11
        // Числовые константы: 21.0
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.effect.InnerShadow.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty widthProperty() {
        // Байткод инструкций: 14
        // Числовые константы: 21.0
        // Вызовы методов: javafx.scene.effect.InnerShadow$2.<init>
        // Доступ к полям: javafx.scene.effect.InnerShadow.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void updateWidth(double arg0) {
        // Байткод инструкций: 57
        // Числовые константы: 2.0, 2.0, 2.0, 2.0
        // Вызовы методов: javafx.beans.property.DoubleProperty.isBound, javafx.scene.effect.InnerShadow.getHeight, javafx.scene.effect.InnerShadow.setRadius, javafx.scene.effect.InnerShadow.getRadius, javafx.scene.effect.InnerShadow.setHeight и другие...
        // Доступ к полям: javafx.scene.effect.InnerShadow.radius, javafx.scene.effect.InnerShadow.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setHeight(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.InnerShadow.heightProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getHeight() {
        // Байткод инструкций: 11
        // Числовые константы: 21.0
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.effect.InnerShadow.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty heightProperty() {
        // Байткод инструкций: 14
        // Числовые константы: 21.0
        // Вызовы методов: javafx.scene.effect.InnerShadow$3.<init>
        // Доступ к полям: javafx.scene.effect.InnerShadow.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void updateHeight(double arg0) {
        // Байткод инструкций: 57
        // Числовые константы: 2.0, 2.0, 2.0, 2.0
        // Вызовы методов: javafx.beans.property.DoubleProperty.isBound, javafx.scene.effect.InnerShadow.getWidth, javafx.scene.effect.InnerShadow.setRadius, javafx.scene.effect.InnerShadow.getRadius, javafx.scene.effect.InnerShadow.setWidth и другие...
        // Доступ к полям: javafx.scene.effect.InnerShadow.radius, javafx.scene.effect.InnerShadow.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setBlurType(javafx.scene.effect.BlurType arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.InnerShadow.blurTypeProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.effect.BlurType getBlurType() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.effect.InnerShadow.blurType, javafx.scene.effect.BlurType.THREE_PASS_BOX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty blurTypeProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.effect.InnerShadow$4.<init>
        // Доступ к полям: javafx.scene.effect.InnerShadow.blurType, javafx.scene.effect.BlurType.THREE_PASS_BOX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setChoke(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.InnerShadow.chokeProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getChoke() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.effect.InnerShadow.choke
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty chokeProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.effect.InnerShadow$5.<init>
        // Доступ к полям: javafx.scene.effect.InnerShadow.choke
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setColor(javafx.scene.paint.Color arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.InnerShadow.colorProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.paint.Color getColor() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.effect.InnerShadow.color, javafx.scene.paint.Color.BLACK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty colorProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.effect.InnerShadow$6.<init>
        // Доступ к полям: javafx.scene.effect.InnerShadow.color, javafx.scene.paint.Color.BLACK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOffsetX(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.InnerShadow.offsetXProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getOffsetX() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.effect.InnerShadow.offsetX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty offsetXProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.effect.InnerShadow$7.<init>
        // Доступ к полям: javafx.scene.effect.InnerShadow.offsetX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOffsetY(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.InnerShadow.offsetYProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getOffsetY() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.effect.InnerShadow.offsetY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty offsetYProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.effect.InnerShadow$8.<init>
        // Доступ к полям: javafx.scene.effect.InnerShadow.offsetY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.scene.paint.Color getColorInternal() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.effect.InnerShadow.getColor
        // Доступ к полям: javafx.scene.paint.Color.BLACK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.scene.effect.BlurType getBlurTypeInternal() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.effect.InnerShadow.getBlurType
        // Доступ к полям: javafx.scene.effect.BlurType.THREE_PASS_BOX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void update() {
        // Байткод инструкций: 79
        // Числовые константы: 255.0, 255.0
        // Вызовы методов: javafx.scene.effect.InnerShadow.getInput, javafx.scene.effect.Effect.sync, javafx.scene.effect.InnerShadow.getPeer, javafx.scene.effect.Effect.getPeer, com.sun.scenario.effect.InnerShadow.setShadowSourceInput и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.javafx.geom.BaseBounds getBounds(com.sun.javafx.geom.BaseBounds arg0, com.sun.javafx.geom.transform.BaseTransform arg1, javafx.scene.Node arg2, com.sun.javafx.scene.BoundsAccessor arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.scene.effect.InnerShadow.getInput, javafx.scene.effect.InnerShadow.getInputBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    javafx.scene.effect.Effect copy() {
        // Байткод инструкций: 30
        // Вызовы методов: javafx.scene.effect.InnerShadow.getBlurType, javafx.scene.effect.InnerShadow.getColor, javafx.scene.effect.InnerShadow.getRadius, javafx.scene.effect.InnerShadow.getChoke, javafx.scene.effect.InnerShadow.getOffsetX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.scenario.effect.Effect createPeer() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.effect.InnerShadow.createPeer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
