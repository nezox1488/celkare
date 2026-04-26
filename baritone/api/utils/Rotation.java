package baritone.api.utils;

// Декомпилировано с демаппингом из: baritone/api/utils/Rotation.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public final class Rotation extends java.lang.Record {

    // ========== ПОЛЯ ==========
    private final float pitch;
    public static final baritone.api.utils.Rotation NONE;
    private final float yaw;

    // ========== МЕТОДЫ ==========

    public switch.adt to3DVector() {
        // Байткод инструкций: 3
        // Вызовы методов: baritone.api.utils.RotationUtils.calcVec3dFromRotation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.api.utils.Rotation subtract(baritone.api.utils.Rotation arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: baritone.api.utils.Rotation.<init>
        // Доступ к полям: baritone.api.utils.Rotation.yaw, baritone.api.utils.Rotation.pitch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public Rotation(float arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Record.<init>
        // Доступ к полям: baritone.api.utils.Rotation.yaw, baritone.api.utils.Rotation.pitch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public baritone.api.utils.Rotation withPitch(float arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: baritone.api.utils.Rotation.<init>
        // Доступ к полям: baritone.api.utils.Rotation.yaw
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static float normalizeYaw(float arg0) {
        // Байткод инструкций: 24
        // Числовые константы: 360.0, -180.0, 360.0, 180.0, 360.0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 6
        // Доступ к полям: baritone.api.utils.Rotation.yaw, baritone.api.utils.Rotation.pitch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public float pitch() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.api.utils.Rotation.pitch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static float clampPitch(float arg0) {
        // Байткод инструкций: 6
        // Числовые константы: -90.0, 90.0
        // Вызовы методов: java.lang.Math.min, java.lang.Math.max
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public baritone.api.utils.Rotation normalizeAndClamp() {
        // Байткод инструкций: 10
        // Вызовы методов: baritone.api.utils.Rotation.normalizeYaw, baritone.api.utils.Rotation.clampPitch, baritone.api.utils.Rotation.<init>
        // Доступ к полям: baritone.api.utils.Rotation.yaw, baritone.api.utils.Rotation.pitch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public float yaw() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.api.utils.Rotation.yaw
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public final int hashCode() {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public baritone.api.utils.Rotation add(baritone.api.utils.Rotation arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: baritone.api.utils.Rotation.<init>
        // Доступ к полям: baritone.api.utils.Rotation.yaw, baritone.api.utils.Rotation.pitch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.api.utils.Rotation clamp() {
        // Байткод инструкций: 9
        // Вызовы методов: baritone.api.utils.Rotation.clampPitch, baritone.api.utils.Rotation.<init>
        // Доступ к полям: baritone.api.utils.Rotation.yaw, baritone.api.utils.Rotation.pitch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isReallyCloseTo(baritone.api.utils.Rotation arg0) {
        // Байткод инструкций: 20
        // Числовые константы: 0.01
        // Вызовы методов: baritone.api.utils.Rotation.yawIsReallyClose, java.lang.Math.abs
        // Доступ к полям: baritone.api.utils.Rotation.pitch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean yawIsReallyClose(baritone.api.utils.Rotation arg0) {
        // Байткод инструкций: 26
        // Числовые константы: 0.01, 359.99
        // Вызовы методов: baritone.api.utils.Rotation.normalizeYaw, java.lang.Math.abs
        // Доступ к полям: baritone.api.utils.Rotation.yaw
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public baritone.api.utils.Rotation normalize() {
        // Байткод инструкций: 9
        // Вызовы методов: baritone.api.utils.Rotation.normalizeYaw, baritone.api.utils.Rotation.<init>
        // Доступ к полям: baritone.api.utils.Rotation.yaw, baritone.api.utils.Rotation.pitch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
