package javafx.scene.effect;

// Декомпилировано с демаппингом из: javafx/scene/effect/PerspectiveTransform.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class PerspectiveTransform extends javafx.scene.effect.Effect {

    // ========== ПОЛЯ ==========
    private javafx.beans.property.ObjectProperty input;
    private javafx.beans.property.DoubleProperty ulx;
    private javafx.beans.property.DoubleProperty uly;
    private javafx.beans.property.DoubleProperty urx;
    private javafx.beans.property.DoubleProperty ury;
    private javafx.beans.property.DoubleProperty lrx;
    private javafx.beans.property.DoubleProperty lry;
    private javafx.beans.property.DoubleProperty llx;
    private javafx.beans.property.DoubleProperty lly;
    private float[] devcoords;

    // ========== МЕТОДЫ ==========

    public PerspectiveTransform() {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.scene.effect.Effect.<init>
        // Доступ к полям: javafx.scene.effect.PerspectiveTransform.devcoords
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PerspectiveTransform(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7) {
        // Байткод инструкций: 31
        // Вызовы методов: javafx.scene.effect.Effect.<init>, javafx.scene.effect.PerspectiveTransform.setUlx, javafx.scene.effect.PerspectiveTransform.setUly, javafx.scene.effect.PerspectiveTransform.setUrx, javafx.scene.effect.PerspectiveTransform.setUry
        // Доступ к полям: javafx.scene.effect.PerspectiveTransform.devcoords
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void updateXform() {
        // Байткод инструкций: 29
        // Вызовы методов: javafx.scene.effect.PerspectiveTransform.getPeer, javafx.scene.effect.PerspectiveTransform.getUlx, javafx.scene.effect.PerspectiveTransform.getUly, javafx.scene.effect.PerspectiveTransform.getUrx, javafx.scene.effect.PerspectiveTransform.getUry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.scenario.effect.PerspectiveTransform createPeer() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.PerspectiveTransform.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setInput(javafx.scene.effect.Effect arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.PerspectiveTransform.inputProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.effect.Effect getInput() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.effect.PerspectiveTransform.input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty inputProperty() {
        // Байткод инструкций: 14
        // Строковые константы: "input"
        // Вызовы методов: javafx.scene.effect.Effect$EffectInputProperty.<init>
        // Доступ к полям: javafx.scene.effect.PerspectiveTransform.input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean checkChainContains(javafx.scene.effect.Effect arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: javafx.scene.effect.PerspectiveTransform.getInput, javafx.scene.effect.Effect.checkChainContains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final void setUlx(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.PerspectiveTransform.ulxProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getUlx() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.effect.PerspectiveTransform.ulx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty ulxProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.effect.PerspectiveTransform$1.<init>
        // Доступ к полям: javafx.scene.effect.PerspectiveTransform.ulx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setUly(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.PerspectiveTransform.ulyProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getUly() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.effect.PerspectiveTransform.uly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty ulyProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.effect.PerspectiveTransform$2.<init>
        // Доступ к полям: javafx.scene.effect.PerspectiveTransform.uly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setUrx(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.PerspectiveTransform.urxProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getUrx() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.effect.PerspectiveTransform.urx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty urxProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.effect.PerspectiveTransform$3.<init>
        // Доступ к полям: javafx.scene.effect.PerspectiveTransform.urx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setUry(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.PerspectiveTransform.uryProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getUry() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.effect.PerspectiveTransform.ury
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty uryProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.effect.PerspectiveTransform$4.<init>
        // Доступ к полям: javafx.scene.effect.PerspectiveTransform.ury
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setLrx(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.PerspectiveTransform.lrxProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getLrx() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.effect.PerspectiveTransform.lrx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty lrxProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.effect.PerspectiveTransform$5.<init>
        // Доступ к полям: javafx.scene.effect.PerspectiveTransform.lrx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setLry(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.PerspectiveTransform.lryProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getLry() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.effect.PerspectiveTransform.lry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty lryProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.effect.PerspectiveTransform$6.<init>
        // Доступ к полям: javafx.scene.effect.PerspectiveTransform.lry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setLlx(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.PerspectiveTransform.llxProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getLlx() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.effect.PerspectiveTransform.llx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty llxProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.effect.PerspectiveTransform$7.<init>
        // Доступ к полям: javafx.scene.effect.PerspectiveTransform.llx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setLly(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.PerspectiveTransform.llyProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getLly() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.effect.PerspectiveTransform.lly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty llyProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.effect.PerspectiveTransform$8.<init>
        // Доступ к полям: javafx.scene.effect.PerspectiveTransform.lly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void update() {
        // Байткод инструкций: 23
        // Вызовы методов: javafx.scene.effect.PerspectiveTransform.getInput, javafx.scene.effect.Effect.sync, javafx.scene.effect.PerspectiveTransform.getPeer, javafx.scene.effect.Effect.getPeer, com.sun.scenario.effect.PerspectiveTransform.setInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.javafx.geom.BaseBounds getBounds(com.sun.javafx.geom.BaseBounds arg0, com.sun.javafx.geom.transform.BaseTransform arg1, javafx.scene.Node arg2, com.sun.javafx.scene.BoundsAccessor arg3) {
        // Байткод инструкций: 98
        // Вызовы методов: javafx.scene.effect.PerspectiveTransform.setupDevCoords, com.sun.javafx.geom.RectBounds.<init> и другие...
        // Доступ к полям: javafx.scene.effect.PerspectiveTransform.devcoords
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void setupDevCoords(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 66
        // Вызовы методов: javafx.scene.effect.PerspectiveTransform.getUlx, javafx.scene.effect.PerspectiveTransform.getUly, javafx.scene.effect.PerspectiveTransform.getUrx, javafx.scene.effect.PerspectiveTransform.getUry, javafx.scene.effect.PerspectiveTransform.getLrx и другие...
        // Доступ к полям: javafx.scene.effect.PerspectiveTransform.devcoords
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    javafx.scene.effect.Effect copy() {
        // Байткод инструкций: 20
        // Вызовы методов: javafx.scene.effect.PerspectiveTransform.getUlx, javafx.scene.effect.PerspectiveTransform.getUly, javafx.scene.effect.PerspectiveTransform.getUrx, javafx.scene.effect.PerspectiveTransform.getUry, javafx.scene.effect.PerspectiveTransform.getLrx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.scenario.effect.Effect createPeer() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.effect.PerspectiveTransform.createPeer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
