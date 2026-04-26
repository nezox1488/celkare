package javafx.scene.effect;

// Декомпилировано с демаппингом из: javafx/scene/effect/Shadow.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class Shadow extends javafx.scene.effect.Effect {

    // ========== ПОЛЯ ==========
    private boolean changeIsLocal;
    private javafx.beans.property.ObjectProperty input;
    private javafx.beans.property.DoubleProperty radius;
    private javafx.beans.property.DoubleProperty width;
    private javafx.beans.property.DoubleProperty height;
    private javafx.beans.property.ObjectProperty blurType;
    private javafx.beans.property.ObjectProperty color;

    // ========== МЕТОДЫ ==========

    public Shadow() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.effect.Effect.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Shadow(double arg0, javafx.scene.paint.Color arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.scene.effect.Effect.<init>, javafx.scene.effect.Shadow.setRadius, javafx.scene.effect.Shadow.setColor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Shadow(javafx.scene.effect.BlurType arg0, javafx.scene.paint.Color arg1, double arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.effect.Effect.<init>, javafx.scene.effect.Shadow.setBlurType, javafx.scene.effect.Shadow.setColor, javafx.scene.effect.Shadow.setRadius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.scenario.effect.GeneralShadow createPeer() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.GeneralShadow.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setInput(javafx.scene.effect.Effect arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.Shadow.inputProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.effect.Effect getInput() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.effect.Shadow.input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty inputProperty() {
        // Байткод инструкций: 14
        // Строковые константы: "input"
        // Вызовы методов: javafx.scene.effect.Effect$EffectInputProperty.<init>
        // Доступ к полям: javafx.scene.effect.Shadow.input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean checkChainContains(javafx.scene.effect.Effect arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: javafx.scene.effect.Shadow.getInput, javafx.scene.effect.Effect.checkChainContains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final void setRadius(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.Shadow.radiusProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getRadius() {
        // Байткод инструкций: 11
        // Числовые константы: 10.0
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.effect.Shadow.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty radiusProperty() {
        // Байткод инструкций: 14
        // Числовые константы: 10.0
        // Вызовы методов: javafx.scene.effect.Shadow$1.<init>
        // Доступ к полям: javafx.scene.effect.Shadow.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void updateRadius(double arg0) {
        // Байткод инструкций: 56
        // Числовые константы: 2.0, 2.0, 2.0
        // Вызовы методов: javafx.beans.property.DoubleProperty.isBound, javafx.scene.effect.Shadow.getWidth, javafx.scene.effect.Shadow.setHeight, javafx.scene.effect.Shadow.getHeight, javafx.scene.effect.Shadow.setWidth и другие...
        // Доступ к полям: javafx.scene.effect.Shadow.width, javafx.scene.effect.Shadow.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setWidth(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.Shadow.widthProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getWidth() {
        // Байткод инструкций: 11
        // Числовые константы: 21.0
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.effect.Shadow.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty widthProperty() {
        // Байткод инструкций: 14
        // Числовые константы: 21.0
        // Вызовы методов: javafx.scene.effect.Shadow$2.<init>
        // Доступ к полям: javafx.scene.effect.Shadow.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void updateWidth(double arg0) {
        // Байткод инструкций: 57
        // Числовые константы: 2.0, 2.0, 2.0, 2.0
        // Вызовы методов: javafx.beans.property.DoubleProperty.isBound, javafx.scene.effect.Shadow.getHeight, javafx.scene.effect.Shadow.setRadius, javafx.scene.effect.Shadow.getRadius, javafx.scene.effect.Shadow.setHeight и другие...
        // Доступ к полям: javafx.scene.effect.Shadow.radius, javafx.scene.effect.Shadow.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setHeight(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.Shadow.heightProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getHeight() {
        // Байткод инструкций: 11
        // Числовые константы: 21.0
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.effect.Shadow.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty heightProperty() {
        // Байткод инструкций: 14
        // Числовые константы: 21.0
        // Вызовы методов: javafx.scene.effect.Shadow$3.<init>
        // Доступ к полям: javafx.scene.effect.Shadow.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void updateHeight(double arg0) {
        // Байткод инструкций: 57
        // Числовые константы: 2.0, 2.0, 2.0, 2.0
        // Вызовы методов: javafx.beans.property.DoubleProperty.isBound, javafx.scene.effect.Shadow.getWidth, javafx.scene.effect.Shadow.setRadius, javafx.scene.effect.Shadow.getRadius, javafx.scene.effect.Shadow.setWidth и другие...
        // Доступ к полям: javafx.scene.effect.Shadow.radius, javafx.scene.effect.Shadow.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setBlurType(javafx.scene.effect.BlurType arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.Shadow.blurTypeProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.effect.BlurType getBlurType() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.effect.Shadow.blurType, javafx.scene.effect.BlurType.THREE_PASS_BOX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty blurTypeProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.effect.Shadow$4.<init>
        // Доступ к полям: javafx.scene.effect.Shadow.blurType, javafx.scene.effect.BlurType.THREE_PASS_BOX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setColor(javafx.scene.paint.Color arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.Shadow.colorProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.paint.Color getColor() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.effect.Shadow.color, javafx.scene.paint.Color.BLACK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty colorProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.effect.Shadow$5.<init>
        // Доступ к полям: javafx.scene.effect.Shadow.color, javafx.scene.paint.Color.BLACK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private float getClampedWidth() {
        // Байткод инструкций: 7
        // Числовые константы: 255.0
        // Вызовы методов: javafx.scene.effect.Shadow.getWidth, com.sun.javafx.util.Utils.clamp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private float getClampedHeight() {
        // Байткод инструкций: 7
        // Числовые константы: 255.0
        // Вызовы методов: javafx.scene.effect.Shadow.getHeight, com.sun.javafx.util.Utils.clamp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private javafx.scene.paint.Color getColorInternal() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.effect.Shadow.getColor
        // Доступ к полям: javafx.scene.paint.Color.BLACK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.scene.effect.BlurType getBlurTypeInternal() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.effect.Shadow.getBlurType
        // Доступ к полям: javafx.scene.effect.BlurType.THREE_PASS_BOX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void update() {
        // Байткод инструкций: 43
        // Вызовы методов: javafx.scene.effect.Shadow.getInput, javafx.scene.effect.Effect.sync, javafx.scene.effect.Shadow.getPeer, javafx.scene.effect.Effect.getPeer, com.sun.scenario.effect.GeneralShadow.setInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.javafx.geom.BaseBounds getBounds(com.sun.javafx.geom.BaseBounds arg0, com.sun.javafx.geom.transform.BaseTransform arg1, javafx.scene.Node arg2, com.sun.javafx.scene.BoundsAccessor arg3) {
        // Байткод инструкций: 18
        // Вызовы методов: javafx.scene.effect.Shadow.getInput, javafx.scene.effect.Shadow.getInputBounds, javafx.scene.effect.Shadow.getClampedWidth, javafx.scene.effect.Shadow.getClampedHeight, javafx.scene.effect.Shadow.getBlurTypeInternal
        // Доступ к полям: com.sun.javafx.geom.transform.BaseTransform.IDENTITY_TRANSFORM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    javafx.scene.effect.Effect copy() {
        // Байткод инструкций: 24
        // Вызовы методов: javafx.scene.effect.Shadow.getBlurType, javafx.scene.effect.Shadow.getColor, javafx.scene.effect.Shadow.getRadius, javafx.scene.effect.Shadow.<init>, javafx.scene.effect.Shadow.getInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.scenario.effect.Effect createPeer() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.effect.Shadow.createPeer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
