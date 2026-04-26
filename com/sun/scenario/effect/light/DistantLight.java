package com.sun.scenario.effect.light;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/light/DistantLight.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class DistantLight extends com.sun.scenario.effect.light.Light {

    // ========== ПОЛЯ ==========
    private float azimuth;
    private float elevation;

    // ========== МЕТОДЫ ==========

    public DistantLight() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.scenario.effect.light.DistantLight.<init>
        // Доступ к полям: com.sun.scenario.effect.Color4f.WHITE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DistantLight(float arg0, float arg1, com.sun.scenario.effect.Color4f arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.scenario.effect.light.Light.<init>
        // Доступ к полям: com.sun.scenario.effect.light.Light$Type.DISTANT, com.sun.scenario.effect.light.DistantLight.azimuth, com.sun.scenario.effect.light.DistantLight.elevation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getAzimuth() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.light.DistantLight.azimuth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setAzimuth(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.scenario.effect.light.DistantLight.azimuth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getElevation() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.light.DistantLight.elevation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setElevation(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.scenario.effect.light.DistantLight.elevation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float[] getNormalizedLightPosition() {
        // Байткод инструкций: 73
        // Вызовы методов: java.lang.Math.toRadians, java.lang.Math.cos, java.lang.Math.sin, java.lang.Math.sqrt и другие...
        // Доступ к полям: com.sun.scenario.effect.light.DistantLight.azimuth, com.sun.scenario.effect.light.DistantLight.elevation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
