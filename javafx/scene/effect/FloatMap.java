package javafx.scene.effect;

// Декомпилировано с демаппингом из: javafx/scene/effect/FloatMap.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class FloatMap {

    // ========== ПОЛЯ ==========
    private com.sun.scenario.effect.FloatMap map;
    private float[] buf;
    private boolean mapBufferDirty;
    private javafx.beans.property.BooleanProperty effectDirty;
    private javafx.beans.property.IntegerProperty width;
    private javafx.beans.property.IntegerProperty height;

    // ========== МЕТОДЫ ==========

    com.sun.scenario.effect.FloatMap getImpl() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.effect.FloatMap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void updateBuffer() {
        // Байткод инструкций: 31
        // Вызовы методов: javafx.scene.effect.FloatMap.getWidth, javafx.scene.effect.FloatMap.getHeight, com.sun.javafx.util.Utils.clampMax
        // Доступ к полям: javafx.scene.effect.FloatMap.buf, javafx.scene.effect.FloatMap.mapBufferDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void update() {
        // Байткод инструкций: 28
        // Вызовы методов: javafx.scene.effect.FloatMap.getWidth, com.sun.javafx.util.Utils.clamp, javafx.scene.effect.FloatMap.getHeight, com.sun.scenario.effect.FloatMap.<init>, com.sun.scenario.effect.FloatMap.put
        // Доступ к полям: javafx.scene.effect.FloatMap.mapBufferDirty, javafx.scene.effect.FloatMap.map, javafx.scene.effect.FloatMap.buf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void sync() {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.scene.effect.FloatMap.isEffectDirty, javafx.scene.effect.FloatMap.update, javafx.scene.effect.FloatMap.clearDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setEffectDirty(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.FloatMap.effectDirtyProperty, javafx.beans.property.BooleanProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final javafx.beans.property.BooleanProperty effectDirtyProperty() {
        // Байткод инструкций: 14
        // Строковые константы: "effectDirty"
        // Вызовы методов: javafx.beans.property.SimpleBooleanProperty.<init>
        // Доступ к полям: javafx.scene.effect.FloatMap.effectDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean isEffectDirty() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.BooleanProperty.get
        // Доступ к полям: javafx.scene.effect.FloatMap.effectDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void markDirty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.effect.FloatMap.setEffectDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void clearDirty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.effect.FloatMap.setEffectDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatMap() {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Object.<init>, javafx.scene.effect.FloatMap.updateBuffer, javafx.scene.effect.FloatMap.markDirty
        // Доступ к полям: javafx.scene.effect.FloatMap.mapBufferDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FloatMap(int arg0, int arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Object.<init>, javafx.scene.effect.FloatMap.setWidth, javafx.scene.effect.FloatMap.setHeight, javafx.scene.effect.FloatMap.updateBuffer, javafx.scene.effect.FloatMap.markDirty
        // Доступ к полям: javafx.scene.effect.FloatMap.mapBufferDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setWidth(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.FloatMap.widthProperty, javafx.beans.property.IntegerProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final int getWidth() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.IntegerProperty.get
        // Доступ к полям: javafx.scene.effect.FloatMap.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final javafx.beans.property.IntegerProperty widthProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.effect.FloatMap$1.<init>
        // Доступ к полям: javafx.scene.effect.FloatMap.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setHeight(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.FloatMap.heightProperty, javafx.beans.property.IntegerProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final int getHeight() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.IntegerProperty.get
        // Доступ к полям: javafx.scene.effect.FloatMap.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final javafx.beans.property.IntegerProperty heightProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.effect.FloatMap$2.<init>
        // Доступ к полям: javafx.scene.effect.FloatMap.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setSample(int arg0, int arg1, int arg2, float arg3) {
        // Байткод инструкций: 17
        // Вызовы методов: javafx.scene.effect.FloatMap.getWidth, javafx.scene.effect.FloatMap.markDirty
        // Доступ к полям: javafx.scene.effect.FloatMap.buf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setSamples(int arg0, int arg1, float arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: javafx.scene.effect.FloatMap.getWidth, javafx.scene.effect.FloatMap.markDirty
        // Доступ к полям: javafx.scene.effect.FloatMap.buf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setSamples(int arg0, int arg1, float arg2, float arg3) {
        // Байткод инструкций: 26
        // Вызовы методов: javafx.scene.effect.FloatMap.getWidth, javafx.scene.effect.FloatMap.markDirty
        // Доступ к полям: javafx.scene.effect.FloatMap.buf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setSamples(int arg0, int arg1, float arg2, float arg3, float arg4) {
        // Байткод инструкций: 33
        // Вызовы методов: javafx.scene.effect.FloatMap.getWidth, javafx.scene.effect.FloatMap.markDirty
        // Доступ к полям: javafx.scene.effect.FloatMap.buf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setSamples(int arg0, int arg1, float arg2, float arg3, float arg4, float arg5) {
        // Байткод инструкций: 40
        // Вызовы методов: javafx.scene.effect.FloatMap.getWidth, javafx.scene.effect.FloatMap.markDirty
        // Доступ к полям: javafx.scene.effect.FloatMap.buf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    javafx.scene.effect.FloatMap copy() {
        // Байткод инструкций: 20
        // Вызовы методов: javafx.scene.effect.FloatMap.getWidth, javafx.scene.effect.FloatMap.getHeight, javafx.scene.effect.FloatMap.<init>, java.lang.System.arraycopy
        // Доступ к полям: javafx.scene.effect.FloatMap.buf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
