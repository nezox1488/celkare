package javafx.scene.effect;

// Декомпилировано с демаппингом из: javafx/scene/effect/DropShadow.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class DropShadow extends javafx.scene.effect.Effect {

    // ========== ПОЛЯ ==========
    private boolean changeIsLocal;
    private javafx.beans.property.ObjectProperty input;
    private javafx.beans.property.DoubleProperty radius;
    private javafx.beans.property.DoubleProperty width;
    private javafx.beans.property.DoubleProperty height;
    private javafx.beans.property.ObjectProperty blurType;
    private javafx.beans.property.DoubleProperty spread;
    private javafx.beans.property.ObjectProperty color;
    private javafx.beans.property.DoubleProperty offsetX;
    private javafx.beans.property.DoubleProperty offsetY;

    // ========== МЕТОДЫ ==========

    public DropShadow() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.effect.Effect.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DropShadow(double arg0, javafx.scene.paint.Color arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.scene.effect.Effect.<init>, javafx.scene.effect.DropShadow.setRadius, javafx.scene.effect.DropShadow.setColor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DropShadow(double arg0, double arg1, double arg2, javafx.scene.paint.Color arg3) {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.scene.effect.Effect.<init>, javafx.scene.effect.DropShadow.setRadius, javafx.scene.effect.DropShadow.setOffsetX, javafx.scene.effect.DropShadow.setOffsetY, javafx.scene.effect.DropShadow.setColor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DropShadow(javafx.scene.effect.BlurType arg0, javafx.scene.paint.Color arg1, double arg2, double arg3, double arg4, double arg5) {
        // Байткод инструкций: 21
        // Вызовы методов: javafx.scene.effect.Effect.<init>, javafx.scene.effect.DropShadow.setBlurType, javafx.scene.effect.DropShadow.setColor, javafx.scene.effect.DropShadow.setRadius, javafx.scene.effect.DropShadow.setSpread
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.scenario.effect.DropShadow createPeer() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.DropShadow.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setInput(javafx.scene.effect.Effect arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.DropShadow.inputProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.effect.Effect getInput() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.effect.DropShadow.input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty inputProperty() {
        // Байткод инструкций: 14
        // Строковые константы: "input"
        // Вызовы методов: javafx.scene.effect.Effect$EffectInputProperty.<init>
        // Доступ к полям: javafx.scene.effect.DropShadow.input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean checkChainContains(javafx.scene.effect.Effect arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: javafx.scene.effect.DropShadow.getInput, javafx.scene.effect.Effect.checkChainContains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final void setRadius(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.DropShadow.radiusProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getRadius() {
        // Байткод инструкций: 11
        // Числовые константы: 10.0
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.effect.DropShadow.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty radiusProperty() {
        // Байткод инструкций: 14
        // Числовые константы: 10.0
        // Вызовы методов: javafx.scene.effect.DropShadow$1.<init>
        // Доступ к полям: javafx.scene.effect.DropShadow.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void updateRadius(double arg0) {
        // Байткод инструкций: 56
        // Числовые константы: 2.0, 2.0, 2.0
        // Вызовы методов: javafx.beans.property.DoubleProperty.isBound, javafx.scene.effect.DropShadow.getWidth, javafx.scene.effect.DropShadow.setHeight, javafx.scene.effect.DropShadow.getHeight, javafx.scene.effect.DropShadow.setWidth и другие...
        // Доступ к полям: javafx.scene.effect.DropShadow.width, javafx.scene.effect.DropShadow.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setWidth(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.DropShadow.widthProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getWidth() {
        // Байткод инструкций: 11
        // Числовые константы: 21.0
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.effect.DropShadow.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty widthProperty() {
        // Байткод инструкций: 14
        // Числовые константы: 21.0
        // Вызовы методов: javafx.scene.effect.DropShadow$2.<init>
        // Доступ к полям: javafx.scene.effect.DropShadow.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void updateWidth(double arg0) {
        // Байткод инструкций: 57
        // Числовые константы: 2.0, 2.0, 2.0, 2.0
        // Вызовы методов: javafx.beans.property.DoubleProperty.isBound, javafx.scene.effect.DropShadow.getHeight, javafx.scene.effect.DropShadow.setRadius, javafx.scene.effect.DropShadow.getRadius, javafx.scene.effect.DropShadow.setHeight и другие...
        // Доступ к полям: javafx.scene.effect.DropShadow.radius, javafx.scene.effect.DropShadow.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setHeight(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.DropShadow.heightProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getHeight() {
        // Байткод инструкций: 11
        // Числовые константы: 21.0
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.effect.DropShadow.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty heightProperty() {
        // Байткод инструкций: 14
        // Числовые константы: 21.0
        // Вызовы методов: javafx.scene.effect.DropShadow$3.<init>
        // Доступ к полям: javafx.scene.effect.DropShadow.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void updateHeight(double arg0) {
        // Байткод инструкций: 57
        // Числовые константы: 2.0, 2.0, 2.0, 2.0
        // Вызовы методов: javafx.beans.property.DoubleProperty.isBound, javafx.scene.effect.DropShadow.getWidth, javafx.scene.effect.DropShadow.setRadius, javafx.scene.effect.DropShadow.getRadius, javafx.scene.effect.DropShadow.setWidth и другие...
        // Доступ к полям: javafx.scene.effect.DropShadow.radius, javafx.scene.effect.DropShadow.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setBlurType(javafx.scene.effect.BlurType arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.DropShadow.blurTypeProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.effect.BlurType getBlurType() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.effect.DropShadow.blurType, javafx.scene.effect.BlurType.THREE_PASS_BOX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty blurTypeProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.effect.DropShadow$4.<init>
        // Доступ к полям: javafx.scene.effect.DropShadow.blurType, javafx.scene.effect.BlurType.THREE_PASS_BOX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setSpread(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.DropShadow.spreadProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getSpread() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.effect.DropShadow.spread
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty spreadProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.effect.DropShadow$5.<init>
        // Доступ к полям: javafx.scene.effect.DropShadow.spread
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setColor(javafx.scene.paint.Color arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.DropShadow.colorProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.paint.Color getColor() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.effect.DropShadow.color, javafx.scene.paint.Color.BLACK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty colorProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.effect.DropShadow$6.<init>
        // Доступ к полям: javafx.scene.effect.DropShadow.color, javafx.scene.paint.Color.BLACK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOffsetX(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.DropShadow.offsetXProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getOffsetX() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.effect.DropShadow.offsetX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty offsetXProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.effect.DropShadow$7.<init>
        // Доступ к полям: javafx.scene.effect.DropShadow.offsetX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setOffsetY(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.DropShadow.offsetYProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getOffsetY() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.effect.DropShadow.offsetY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty offsetYProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.effect.DropShadow$8.<init>
        // Доступ к полям: javafx.scene.effect.DropShadow.offsetY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private float getClampedWidth() {
        // Байткод инструкций: 7
        // Числовые константы: 255.0
        // Вызовы методов: javafx.scene.effect.DropShadow.getWidth, com.sun.javafx.util.Utils.clamp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private float getClampedHeight() {
        // Байткод инструкций: 7
        // Числовые константы: 255.0
        // Вызовы методов: javafx.scene.effect.DropShadow.getHeight, com.sun.javafx.util.Utils.clamp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private float getClampedSpread() {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.scene.effect.DropShadow.getSpread, com.sun.javafx.util.Utils.clamp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private javafx.scene.paint.Color getColorInternal() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.effect.DropShadow.getColor
        // Доступ к полям: javafx.scene.paint.Color.BLACK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.scene.effect.BlurType getBlurTypeInternal() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.effect.DropShadow.getBlurType
        // Доступ к полям: javafx.scene.effect.BlurType.THREE_PASS_BOX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void update() {
        // Байткод инструкций: 67
        // Вызовы методов: javafx.scene.effect.DropShadow.getInput, javafx.scene.effect.Effect.sync, javafx.scene.effect.DropShadow.getPeer, javafx.scene.effect.Effect.getPeer, com.sun.scenario.effect.DropShadow.setShadowSourceInput и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.javafx.geom.BaseBounds getBounds(com.sun.javafx.geom.BaseBounds arg0, com.sun.javafx.geom.transform.BaseTransform arg1, javafx.scene.Node arg2, com.sun.javafx.scene.BoundsAccessor arg3) {
        // Байткод инструкций: 62
        // Вызовы методов: javafx.scene.effect.DropShadow.getInput, javafx.scene.effect.DropShadow.getInputBounds, javafx.scene.effect.DropShadow.getOffsetX, javafx.scene.effect.DropShadow.getOffsetY, com.sun.javafx.geom.BaseBounds.getMinX и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.BaseTransform.IDENTITY_TRANSFORM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    javafx.scene.effect.Effect copy() {
        // Байткод инструкций: 30
        // Вызовы методов: javafx.scene.effect.DropShadow.getBlurType, javafx.scene.effect.DropShadow.getColor, javafx.scene.effect.DropShadow.getRadius, javafx.scene.effect.DropShadow.getSpread, javafx.scene.effect.DropShadow.getOffsetX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.scenario.effect.Effect createPeer() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.effect.DropShadow.createPeer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
