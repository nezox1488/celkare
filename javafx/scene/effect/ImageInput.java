package javafx.scene.effect;

// Декомпилировано с демаппингом из: javafx/scene/effect/ImageInput.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class ImageInput extends javafx.scene.effect.Effect {

    // ========== ПОЛЯ ==========
    private javafx.beans.property.ObjectProperty source;
    private final com.sun.javafx.beans.event.AbstractNotifyListener platformImageChangeListener;
    private javafx.scene.image.Image oldImage;
    private javafx.beans.property.DoubleProperty x;
    private javafx.beans.property.DoubleProperty y;

    // ========== МЕТОДЫ ==========

    public ImageInput() {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.scene.effect.Effect.<init>, javafx.scene.effect.ImageInput$1.<init>
        // Доступ к полям: javafx.scene.effect.ImageInput.platformImageChangeListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ImageInput(javafx.scene.image.Image arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.effect.Effect.<init>, javafx.scene.effect.ImageInput$1.<init>, javafx.scene.effect.ImageInput.setSource
        // Доступ к полям: javafx.scene.effect.ImageInput.platformImageChangeListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ImageInput(javafx.scene.image.Image arg0, double arg1, double arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: javafx.scene.effect.Effect.<init>, javafx.scene.effect.ImageInput$1.<init>, javafx.scene.effect.ImageInput.setSource, javafx.scene.effect.ImageInput.setX, javafx.scene.effect.ImageInput.setY
        // Доступ к полям: javafx.scene.effect.ImageInput.platformImageChangeListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.scenario.effect.Identity createPeer() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.scenario.effect.Identity.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setSource(javafx.scene.image.Image arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.ImageInput.sourceProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.image.Image getSource() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.effect.ImageInput.source
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty sourceProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.effect.ImageInput$2.<init>
        // Доступ к полям: javafx.scene.effect.ImageInput.source
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setX(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.ImageInput.xProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getX() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.effect.ImageInput.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty xProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.effect.ImageInput$3.<init>
        // Доступ к полям: javafx.scene.effect.ImageInput.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setY(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.ImageInput.yProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getY() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.effect.ImageInput.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty yProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.effect.ImageInput$4.<init>
        // Доступ к полям: javafx.scene.effect.ImageInput.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void update() {
        // Байткод инструкций: 36
        // Вызовы методов: javafx.scene.effect.ImageInput.getPeer, javafx.scene.effect.ImageInput.getSource, com.sun.javafx.tk.Toolkit.getImageAccessor, com.sun.javafx.tk.Toolkit$ImageAccessor.getPlatformImage, com.sun.javafx.tk.Toolkit.getToolkit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean checkChainContains(javafx.scene.effect.Effect arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    com.sun.javafx.geom.BaseBounds getBounds(com.sun.javafx.geom.BaseBounds arg0, com.sun.javafx.geom.transform.BaseTransform arg1, javafx.scene.Node arg2, com.sun.javafx.scene.BoundsAccessor arg3) {
        // Байткод инструкций: 46
        // Вызовы методов: javafx.scene.effect.ImageInput.getSource, com.sun.javafx.tk.Toolkit.getImageAccessor, com.sun.javafx.tk.Toolkit$ImageAccessor.getPlatformImage, javafx.scene.effect.ImageInput.getX, javafx.scene.effect.ImageInput.getY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    javafx.scene.effect.Effect copy() {
        // Байткод инструкций: 10
        // Вызовы методов: javafx.scene.effect.ImageInput.getSource, javafx.scene.effect.ImageInput.getX, javafx.scene.effect.ImageInput.getY, javafx.scene.effect.ImageInput.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.scenario.effect.Effect createPeer() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.scene.effect.ImageInput.createPeer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
