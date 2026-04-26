package baritone.api.utils;

// Декомпилировано с демаппингом из: baritone/api/utils/AbstractAimProcessor.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public abstract class AbstractAimProcessor implements baritone.api.behavior.look.ITickableAimProcessor {

    // ========== ПОЛЯ ==========
    private final baritone.api.utils.ForkableRandom rand;
    private double randomPitchOffset;
    private double randomYawOffset;
    protected final baritone.api.utils.IPlayerContext ctx;

    // ========== МЕТОДЫ ==========

    public final void advance(int arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: baritone.api.utils.AbstractAimProcessor.tick
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private float calculateMouseMove(float arg0, float arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: baritone.api.utils.AbstractAimProcessor.angleToMouse, baritone.api.utils.AbstractAimProcessor.mouseToAngle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public final baritone.api.behavior.look.ITickableAimProcessor fork() {
        // Байткод инструкций: 6
        // Вызовы методов: baritone.api.utils.AbstractAimProcessor$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int angleToMouse(float arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: baritone.api.utils.AbstractAimProcessor.mouseToAngle, java.lang.Math.round
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected abstract baritone.api.utils.Rotation getPrevRotation();

    public AbstractAimProcessor(baritone.api.utils.IPlayerContext arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Object.<init>, baritone.api.utils.ForkableRandom.<init>
        // Доступ к полям: baritone.api.utils.AbstractAimProcessor.ctx, baritone.api.utils.AbstractAimProcessor.rand
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public baritone.api.utils.Rotation nextRotation(baritone.api.utils.Rotation arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: baritone.api.utils.AbstractAimProcessor.peekRotation, baritone.api.utils.AbstractAimProcessor.tick
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private float mouseToAngle(int arg0) {
        // Байткод инструкций: 27
        // Числовые константы: 0.6000000238418579, 0.20000000298023224, 8.0, 0.15
        // Вызовы методов: baritone.api.utils.IPlayerContext.minecraft
        // Доступ к полям: baritone.api.utils.AbstractAimProcessor.ctx, switch.vm.volatile, switch.v.return
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    AbstractAimProcessor(baritone.api.utils.AbstractAimProcessor arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Object.<init>, baritone.api.utils.ForkableRandom.fork
        // Доступ к полям: baritone.api.utils.AbstractAimProcessor.ctx, baritone.api.utils.AbstractAimProcessor.rand, baritone.api.utils.AbstractAimProcessor.randomYawOffset, baritone.api.utils.AbstractAimProcessor.randomPitchOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void tick() {
        // Байткод инструкций: 27
        // Числовые константы: 0.5, 0.5
        // Вызовы методов: baritone.api.utils.ForkableRandom.nextDouble, baritone.Baritone.settings, java.lang.Double.doubleValue
        // Доступ к полям: baritone.api.utils.AbstractAimProcessor.rand, baritone.api.Settings.randomLooking, baritone.api.Settings$Setting.value, baritone.api.utils.AbstractAimProcessor.randomYawOffset, baritone.api.utils.AbstractAimProcessor.randomPitchOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private float nudgeToLevel(float arg0) {
        // Байткод инструкций: 20
        // Числовые константы: -20.0, 10.0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public final baritone.api.utils.Rotation peekRotation(baritone.api.utils.Rotation arg0) {
        // Байткод инструкций: 48
        // Вызовы методов: baritone.api.utils.AbstractAimProcessor.getPrevRotation, baritone.api.utils.Rotation.yaw, baritone.api.utils.Rotation.pitch, baritone.api.utils.AbstractAimProcessor.nudgeToLevel, baritone.api.utils.AbstractAimProcessor.calculateMouseMove
        // Доступ к полям: baritone.api.utils.AbstractAimProcessor.randomYawOffset, baritone.api.utils.AbstractAimProcessor.randomPitchOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
