package com.sun.javafx.sg.prism;

// Декомпилировано с демаппингом из: com/sun/javafx/sg/prism/NGSpotLight.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class NGSpotLight extends com.sun.javafx.sg.prism.NGPointLight {

    // ========== ПОЛЯ ==========
    private static final javafx.geometry.Point3D DEFAULT_DIRECTION;
    private static final float DEFAULT_INNER_ANGLE = 0.0;
    private static final float DEFAULT_OUTER_ANGLE = 30.0;
    private static final float DEFAULT_FALLOFF = 1.0;
    private javafx.geometry.Point3D direction;
    private final com.sun.javafx.geom.Vec3d effectiveDir;
    private float innerAngle;
    private float outerAngle;
    private float falloff;

    // ========== МЕТОДЫ ==========

    public NGSpotLight() {
        // Байткод инструкций: 20
        // Числовые константы: 30.0
        // Вызовы методов: com.sun.javafx.sg.prism.NGPointLight.<init>, com.sun.javafx.geom.Vec3d.<init>
        // Доступ к полям: com.sun.javafx.sg.prism.NGSpotLight.DEFAULT_DIRECTION, com.sun.javafx.sg.prism.NGSpotLight.direction, com.sun.javafx.sg.prism.NGSpotLight.effectiveDir, com.sun.javafx.sg.prism.NGSpotLight.innerAngle, com.sun.javafx.sg.prism.NGSpotLight.outerAngle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static javafx.geometry.Point3D getDefaultDirection() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.javafx.sg.prism.NGSpotLight.DEFAULT_DIRECTION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static float getDefaultInnerAngle() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static float getDefaultOuterAngle() {
        // Байткод инструкций: 2
        // Числовые константы: 30.0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static float getDefaultFalloff() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public javafx.geometry.Point3D getDirection() {
        // Байткод инструкций: 33
        // Вызовы методов: javafx.geometry.Point3D.getX, javafx.geometry.Point3D.getY, javafx.geometry.Point3D.getZ, com.sun.javafx.geom.Vec3d.<init>, com.sun.javafx.sg.prism.NGSpotLight.getWorldTransform
        // Доступ к полям: com.sun.javafx.sg.prism.NGSpotLight.direction, com.sun.javafx.sg.prism.NGSpotLight.effectiveDir, com.sun.javafx.geom.Vec3d.x, com.sun.javafx.geom.Vec3d.y, com.sun.javafx.geom.Vec3d.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setDirection(javafx.geometry.Point3D arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.geometry.Point3D.equals, com.sun.javafx.sg.prism.NGSpotLight.visualsChanged
        // Доступ к полям: com.sun.javafx.sg.prism.NGSpotLight.direction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getInnerAngle() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.sg.prism.NGSpotLight.innerAngle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setInnerAngle(float arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.javafx.sg.prism.NGSpotLight.visualsChanged
        // Доступ к полям: com.sun.javafx.sg.prism.NGSpotLight.innerAngle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getOuterAngle() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.sg.prism.NGSpotLight.outerAngle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setOuterAngle(float arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.javafx.sg.prism.NGSpotLight.visualsChanged
        // Доступ к полям: com.sun.javafx.sg.prism.NGSpotLight.outerAngle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getFalloff() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.sg.prism.NGSpotLight.falloff
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setFalloff(float arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.javafx.sg.prism.NGSpotLight.visualsChanged
        // Доступ к полям: com.sun.javafx.sg.prism.NGSpotLight.falloff
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
