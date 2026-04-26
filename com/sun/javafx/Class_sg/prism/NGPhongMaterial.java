package com.sun.javafx.sg.prism;

// Декомпилировано с демаппингом из: com/sun/javafx/sg/prism/NGPhongMaterial.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class NGPhongMaterial {

    // ========== ПОЛЯ ==========
    private static final com.sun.prism.Image WHITE_1X1;
    private com.sun.prism.PhongMaterial material;
    private com.sun.prism.paint.Color diffuseColor;
    private boolean diffuseColorDirty;
    private com.sun.prism.TextureMap diffuseMap;
    private com.sun.prism.paint.Color specularColor;
    private boolean specularColorDirty;
    private float specularPower;
    private boolean specularPowerDirty;
    private com.sun.prism.TextureMap specularMap;
    private com.sun.prism.TextureMap bumpMap;
    private com.sun.prism.TextureMap selfIllumMap;

    // ========== МЕТОДЫ ==========

    public NGPhongMaterial() {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Object.<init>, com.sun.prism.TextureMap.<init>
        // Доступ к полям: com.sun.javafx.sg.prism.NGPhongMaterial.diffuseColorDirty, com.sun.prism.PhongMaterial$MapType.DIFFUSE, com.sun.javafx.sg.prism.NGPhongMaterial.diffuseMap, com.sun.javafx.sg.prism.NGPhongMaterial.specularColorDirty, com.sun.javafx.sg.prism.NGPhongMaterial.specularPowerDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.prism.Material createMaterial(com.sun.prism.ResourceFactory arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: com.sun.prism.PhongMaterial.isValid, com.sun.javafx.sg.prism.NGPhongMaterial.disposeMaterial, com.sun.prism.ResourceFactory.createPhongMaterial, com.sun.javafx.sg.prism.NGPhongMaterial.validate
        // Доступ к полям: com.sun.javafx.sg.prism.NGPhongMaterial.material
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void disposeMaterial() {
        // Байткод инструкций: 32
        // Вызовы методов: com.sun.prism.TextureMap.setDirty, com.sun.prism.PhongMaterial.dispose
        // Доступ к полям: com.sun.javafx.sg.prism.NGPhongMaterial.diffuseColorDirty, com.sun.javafx.sg.prism.NGPhongMaterial.specularColorDirty, com.sun.javafx.sg.prism.NGPhongMaterial.specularPowerDirty, com.sun.javafx.sg.prism.NGPhongMaterial.diffuseMap, com.sun.javafx.sg.prism.NGPhongMaterial.specularMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void validate(com.sun.prism.ResourceFactory arg0) {
        // Байткод инструкций: 135
        // Вызовы методов: com.sun.prism.paint.Color.getRed, com.sun.prism.paint.Color.getGreen, com.sun.prism.paint.Color.getBlue, com.sun.prism.paint.Color.getAlpha, com.sun.prism.PhongMaterial.setDiffuseColor и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGPhongMaterial.diffuseColorDirty, com.sun.javafx.sg.prism.NGPhongMaterial.diffuseColor, com.sun.javafx.sg.prism.NGPhongMaterial.material, com.sun.javafx.sg.prism.NGPhongMaterial.diffuseMap, com.sun.javafx.sg.prism.NGPhongMaterial.WHITE_1X1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setDiffuseColor(java.lang.Object arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: com.sun.javafx.sg.prism.NGPhongMaterial.diffuseColor, com.sun.javafx.sg.prism.NGPhongMaterial.diffuseColorDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setSpecularColor(java.lang.Object arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: com.sun.javafx.sg.prism.NGPhongMaterial.specularColor, com.sun.javafx.sg.prism.NGPhongMaterial.specularColorDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setSpecularPower(float arg0) {
        // Байткод инструкций: 14
        // Числовые константы: 0.001, 0.001
        // Доступ к полям: com.sun.javafx.sg.prism.NGPhongMaterial.specularPower, com.sun.javafx.sg.prism.NGPhongMaterial.specularPowerDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setDiffuseMap(java.lang.Object arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.prism.TextureMap.setImage, com.sun.prism.TextureMap.setDirty
        // Доступ к полям: com.sun.javafx.sg.prism.NGPhongMaterial.diffuseMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setSpecularMap(java.lang.Object arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.prism.TextureMap.setImage, com.sun.prism.TextureMap.setDirty
        // Доступ к полям: com.sun.javafx.sg.prism.NGPhongMaterial.specularMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setBumpMap(java.lang.Object arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.prism.TextureMap.setImage, com.sun.prism.TextureMap.setDirty
        // Доступ к полям: com.sun.javafx.sg.prism.NGPhongMaterial.bumpMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setSelfIllumMap(java.lang.Object arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.prism.TextureMap.setImage, com.sun.prism.TextureMap.setDirty
        // Доступ к полям: com.sun.javafx.sg.prism.NGPhongMaterial.selfIllumMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.prism.paint.Color test_getDiffuseColor() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.sg.prism.NGPhongMaterial.diffuseColor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
