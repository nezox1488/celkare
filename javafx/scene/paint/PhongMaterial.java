package javafx.scene.paint;

// Декомпилировано с демаппингом из: javafx/scene/paint/PhongMaterial.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class PhongMaterial extends javafx.scene.paint.Material {

    // ========== ПОЛЯ ==========
    private boolean diffuseColorDirty;
    private boolean specularColorDirty;
    private boolean specularPowerDirty;
    private boolean diffuseMapDirty;
    private boolean specularMapDirty;
    private boolean bumpMapDirty;
    private boolean selfIlluminationMapDirty;
    private javafx.beans.property.ObjectProperty diffuseColor;
    private javafx.beans.property.ObjectProperty specularColor;
    private javafx.beans.property.DoubleProperty specularPower;
    private final com.sun.javafx.beans.event.AbstractNotifyListener platformImageChangeListener;
    private javafx.beans.property.ObjectProperty diffuseMap;
    private javafx.scene.image.Image oldDiffuseMap;
    private javafx.beans.property.ObjectProperty specularMap;
    private javafx.scene.image.Image oldSpecularMap;
    private javafx.beans.property.ObjectProperty bumpMap;
    private javafx.scene.image.Image oldBumpMap;
    private javafx.beans.property.ObjectProperty selfIlluminationMap;
    private javafx.scene.image.Image oldSelfIlluminationMap;
    private com.sun.javafx.sg.prism.NGPhongMaterial peer;

    // ========== МЕТОДЫ ==========

    public PhongMaterial() {
        // Байткод инструкций: 33
        // Вызовы методов: javafx.scene.paint.Material.<init>, javafx.scene.paint.PhongMaterial$4.<init>, javafx.scene.paint.PhongMaterial.setDiffuseColor
        // Доступ к полям: javafx.scene.paint.PhongMaterial.diffuseColorDirty, javafx.scene.paint.PhongMaterial.specularColorDirty, javafx.scene.paint.PhongMaterial.specularPowerDirty, javafx.scene.paint.PhongMaterial.diffuseMapDirty, javafx.scene.paint.PhongMaterial.specularMapDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PhongMaterial(javafx.scene.paint.Color arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: javafx.scene.paint.Material.<init>, javafx.scene.paint.PhongMaterial$4.<init>, javafx.scene.paint.PhongMaterial.setDiffuseColor
        // Доступ к полям: javafx.scene.paint.PhongMaterial.diffuseColorDirty, javafx.scene.paint.PhongMaterial.specularColorDirty, javafx.scene.paint.PhongMaterial.specularPowerDirty, javafx.scene.paint.PhongMaterial.diffuseMapDirty, javafx.scene.paint.PhongMaterial.specularMapDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PhongMaterial(javafx.scene.paint.Color arg0, javafx.scene.image.Image arg1, javafx.scene.image.Image arg2, javafx.scene.image.Image arg3, javafx.scene.image.Image arg4) {
        // Байткод инструкций: 45
        // Вызовы методов: javafx.scene.paint.Material.<init>, javafx.scene.paint.PhongMaterial$4.<init>, javafx.scene.paint.PhongMaterial.setDiffuseColor, javafx.scene.paint.PhongMaterial.setDiffuseMap, javafx.scene.paint.PhongMaterial.setSpecularMap
        // Доступ к полям: javafx.scene.paint.PhongMaterial.diffuseColorDirty, javafx.scene.paint.PhongMaterial.specularColorDirty, javafx.scene.paint.PhongMaterial.specularPowerDirty, javafx.scene.paint.PhongMaterial.diffuseMapDirty, javafx.scene.paint.PhongMaterial.specularMapDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setDiffuseColor(javafx.scene.paint.Color arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.paint.PhongMaterial.diffuseColorProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.paint.Color getDiffuseColor() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.paint.PhongMaterial.diffuseColor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty diffuseColorProperty() {
        // Байткод инструкций: 15
        // Строковые константы: "diffuseColor"
        // Вызовы методов: javafx.scene.paint.PhongMaterial$1.<init>
        // Доступ к полям: javafx.scene.paint.PhongMaterial.diffuseColor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setSpecularColor(javafx.scene.paint.Color arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.paint.PhongMaterial.specularColorProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.paint.Color getSpecularColor() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.paint.PhongMaterial.specularColor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty specularColorProperty() {
        // Байткод инструкций: 15
        // Строковые константы: "specularColor"
        // Вызовы методов: javafx.scene.paint.PhongMaterial$2.<init>
        // Доступ к полям: javafx.scene.paint.PhongMaterial.specularColor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setSpecularPower(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.paint.PhongMaterial.specularPowerProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getSpecularPower() {
        // Байткод инструкций: 11
        // Числовые константы: 32.0
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.paint.PhongMaterial.specularPower
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty specularPowerProperty() {
        // Байткод инструкций: 16
        // Строковые константы: "specularPower"
        // Числовые константы: 32.0
        // Вызовы методов: javafx.scene.paint.PhongMaterial$3.<init>
        // Доступ к полям: javafx.scene.paint.PhongMaterial.specularPower
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setDiffuseMap(javafx.scene.image.Image arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.paint.PhongMaterial.diffuseMapProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.image.Image getDiffuseMap() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.paint.PhongMaterial.diffuseMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty diffuseMapProperty() {
        // Байткод инструкций: 15
        // Строковые константы: "diffuseMap"
        // Вызовы методов: javafx.scene.paint.PhongMaterial$5.<init>
        // Доступ к полям: javafx.scene.paint.PhongMaterial.diffuseMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setSpecularMap(javafx.scene.image.Image arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.paint.PhongMaterial.specularMapProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.image.Image getSpecularMap() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.paint.PhongMaterial.specularMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty specularMapProperty() {
        // Байткод инструкций: 15
        // Строковые константы: "specularMap"
        // Вызовы методов: javafx.scene.paint.PhongMaterial$6.<init>
        // Доступ к полям: javafx.scene.paint.PhongMaterial.specularMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setBumpMap(javafx.scene.image.Image arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.paint.PhongMaterial.bumpMapProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.image.Image getBumpMap() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.paint.PhongMaterial.bumpMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty bumpMapProperty() {
        // Байткод инструкций: 15
        // Строковые константы: "bumpMap"
        // Вызовы методов: javafx.scene.paint.PhongMaterial$7.<init>
        // Доступ к полям: javafx.scene.paint.PhongMaterial.bumpMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setSelfIlluminationMap(javafx.scene.image.Image arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.paint.PhongMaterial.selfIlluminationMapProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.image.Image getSelfIlluminationMap() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.paint.PhongMaterial.selfIlluminationMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty selfIlluminationMapProperty() {
        // Байткод инструкций: 15
        // Строковые константы: "selfIlluminationMap"
        // Вызовы методов: javafx.scene.paint.PhongMaterial$8.<init>
        // Доступ к полям: javafx.scene.paint.PhongMaterial.selfIlluminationMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void setDirty(boolean arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: javafx.scene.paint.Material.setDirty
        // Доступ к полям: javafx.scene.paint.PhongMaterial.diffuseColorDirty, javafx.scene.paint.PhongMaterial.specularColorDirty, javafx.scene.paint.PhongMaterial.specularPowerDirty, javafx.scene.paint.PhongMaterial.diffuseMapDirty, javafx.scene.paint.PhongMaterial.specularMapDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.javafx.sg.prism.NGPhongMaterial getNGMaterial() {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.javafx.sg.prism.NGPhongMaterial.<init>
        // Доступ к полям: javafx.scene.paint.PhongMaterial.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void updatePG() {
        // Байткод инструкций: 123
        // Вызовы методов: javafx.scene.paint.PhongMaterial.isDirty, com.sun.javafx.scene.paint.MaterialHelper.getNGMaterial, javafx.scene.paint.PhongMaterial.getDiffuseColor, com.sun.javafx.tk.Toolkit.getPaintAccessor, com.sun.javafx.tk.Toolkit$PaintAccessor.getPlatformPaint и другие...
        // Доступ к полям: javafx.scene.paint.PhongMaterial.diffuseColorDirty, javafx.scene.paint.PhongMaterial.specularColorDirty, javafx.scene.paint.PhongMaterial.specularPowerDirty, javafx.scene.paint.PhongMaterial.diffuseMapDirty, javafx.scene.paint.PhongMaterial.specularMapDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 16
        // Вызовы методов: javafx.scene.paint.PhongMaterial.getDiffuseColor, javafx.scene.paint.PhongMaterial.getSpecularColor, javafx.scene.paint.PhongMaterial.getSpecularPower, javafx.scene.paint.PhongMaterial.getDiffuseMap, javafx.scene.paint.PhongMaterial.getSpecularMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
