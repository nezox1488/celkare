package com.sun.scenario.effect.light;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/light/SpotLight.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class SpotLight extends com.sun.scenario.effect.light.PointLight {

    // ========== ПОЛЯ ==========
    private float pointsAtX;
    private float pointsAtY;
    private float pointsAtZ;
    private float specularExponent;

    // ========== МЕТОДЫ ==========

    public SpotLight() {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.scenario.effect.light.SpotLight.<init>
        // Доступ к полям: com.sun.scenario.effect.Color4f.WHITE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SpotLight(float arg0, float arg1, float arg2, com.sun.scenario.effect.Color4f arg3) {
        // Байткод инструкций: 20
        // Вызовы методов: com.sun.scenario.effect.light.PointLight.<init>
        // Доступ к полям: com.sun.scenario.effect.light.Light$Type.SPOT, com.sun.scenario.effect.light.SpotLight.pointsAtX, com.sun.scenario.effect.light.SpotLight.pointsAtY, com.sun.scenario.effect.light.SpotLight.pointsAtZ, com.sun.scenario.effect.light.SpotLight.specularExponent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getPointsAtX() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.light.SpotLight.pointsAtX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setPointsAtX(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.scenario.effect.light.SpotLight.pointsAtX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getPointsAtY() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.light.SpotLight.pointsAtY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setPointsAtY(float arg0) {
        // Байткод инструкций: 7
        // Доступ к полям: com.sun.scenario.effect.light.SpotLight.pointsAtY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getPointsAtZ() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.light.SpotLight.pointsAtZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setPointsAtZ(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.scenario.effect.light.SpotLight.pointsAtZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getSpecularExponent() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.light.SpotLight.specularExponent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setSpecularExponent(float arg0) {
        // Байткод инструкций: 19
        // Строковые константы: "Specular exponent must be in t..."
        // Числовые константы: 4.0
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.sun.scenario.effect.light.SpotLight.specularExponent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float[] getNormalizedLightPosition() {
        // Байткод инструкций: 54
        // Вызовы методов: com.sun.scenario.effect.light.SpotLight.getX, com.sun.scenario.effect.light.SpotLight.getY, com.sun.scenario.effect.light.SpotLight.getZ, java.lang.Math.sqrt и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public float[] getNormalizedLightDirection() {
        // Байткод инструкций: 63
        // Вызовы методов: com.sun.scenario.effect.light.SpotLight.getX, com.sun.scenario.effect.light.SpotLight.getY, com.sun.scenario.effect.light.SpotLight.getZ, java.lang.Math.sqrt и другие...
        // Доступ к полям: com.sun.scenario.effect.light.SpotLight.pointsAtX, com.sun.scenario.effect.light.SpotLight.pointsAtY, com.sun.scenario.effect.light.SpotLight.pointsAtZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
