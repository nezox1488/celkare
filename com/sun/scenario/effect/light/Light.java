package com.sun.scenario.effect.light;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/light/Light.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class Light {

    // ========== ПОЛЯ ==========
    private final com.sun.scenario.effect.light.Light$Type type;
    private com.sun.scenario.effect.Color4f color;

    // ========== МЕТОДЫ ==========

    Light(com.sun.scenario.effect.light.Light$Type arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.scenario.effect.light.Light.<init>
        // Доступ к полям: com.sun.scenario.effect.Color4f.WHITE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    Light(com.sun.scenario.effect.light.Light$Type arg0, com.sun.scenario.effect.Color4f arg1) {
        // Байткод инструкций: 17
        // Строковые константы: "Light type must be non-null"
        // Вызовы методов: java.lang.Object.<init>, java.lang.InternalError.<init>, com.sun.scenario.effect.light.Light.setColor
        // Доступ к полям: com.sun.scenario.effect.light.Light.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.scenario.effect.light.Light$Type getType() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.light.Light.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.scenario.effect.Color4f getColor() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.light.Light.color
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setColor(com.sun.scenario.effect.Color4f arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "Color must be non-null"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.sun.scenario.effect.light.Light.color
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract float[] getNormalizedLightPosition();

}
