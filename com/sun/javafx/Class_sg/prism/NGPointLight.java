package com.sun.javafx.sg.prism;

// Декомпилировано с демаппингом из: com/sun/javafx/sg/prism/NGPointLight.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class NGPointLight extends com.sun.javafx.sg.prism.NGLightBase {

    // ========== ПОЛЯ ==========
    private static final float DEFAULT_CA = 1.0;
    private static final float DEFAULT_LA = 0.0;
    private static final float DEFAULT_QA = 0.0;
    private static final float DEFAULT_MAX_RANGE = Infinity;
    private static final javafx.geometry.Point3D SIMULATED_DIRECTION;
    private static final float SIMULATED_INNER_ANGLE = 0.0;
    private static final float SIMULATED_OUTER_ANGLE = 180.0;
    private static final float SIMULATED_FALLOFF = 0.0;
    private float field136;
    private float field137;
    private float field138;
    private float maxRange;

    // ========== МЕТОДЫ ==========

    public NGPointLight() {
        // Байткод инструкций: 15
        // Числовые константы: Infinity
        // Вызовы методов: com.sun.javafx.sg.prism.NGLightBase.<init>
        // Доступ к полям: com.sun.javafx.sg.prism.NGPointLight.ca, com.sun.javafx.sg.prism.NGPointLight.la, com.sun.javafx.sg.prism.NGPointLight.qa, com.sun.javafx.sg.prism.NGPointLight.maxRange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static float getDefaultCa() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static float getDefaultLa() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static float getDefaultQa() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static float getDefaultMaxRange() {
        // Байткод инструкций: 2
        // Числовые константы: Infinity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static javafx.geometry.Point3D getSimulatedDirection() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.javafx.sg.prism.NGPointLight.SIMULATED_DIRECTION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static float getSimulatedInnerAngle() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static float getSimulatedOuterAngle() {
        // Байткод инструкций: 2
        // Числовые константы: 180.0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static float getSimulatedFalloff() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public javafx.geometry.Point3D getDirection() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.javafx.sg.prism.NGPointLight.SIMULATED_DIRECTION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public float getInnerAngle() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getOuterAngle() {
        // Байткод инструкций: 2
        // Числовые константы: 180.0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getFalloff() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getCa() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.sg.prism.NGPointLight.ca
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setCa(float arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.javafx.sg.prism.NGPointLight.visualsChanged
        // Доступ к полям: com.sun.javafx.sg.prism.NGPointLight.ca
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getLa() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.sg.prism.NGPointLight.la
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setLa(float arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.javafx.sg.prism.NGPointLight.visualsChanged
        // Доступ к полям: com.sun.javafx.sg.prism.NGPointLight.la
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getQa() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.sg.prism.NGPointLight.qa
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setQa(float arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.javafx.sg.prism.NGPointLight.visualsChanged
        // Доступ к полям: com.sun.javafx.sg.prism.NGPointLight.qa
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getMaxRange() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.sg.prism.NGPointLight.maxRange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setMaxRange(float arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: com.sun.javafx.sg.prism.NGPointLight.visualsChanged
        // Доступ к полям: com.sun.javafx.sg.prism.NGPointLight.maxRange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
