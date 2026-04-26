package baritone.api.utils;

// Декомпилировано с демаппингом из: baritone/api/utils/IPlayerContext.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public abstract interface IPlayerContext {

    // ========== МЕТОДЫ ==========

    public abstract switch.Ay player();

    public abstract switch.acN objectMouseOver();

    public abstract switch.afp world();

    public abstract baritone.api.cache.IWorldData worldData();

    public boolean isLookingAt(switch.acA arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: baritone.api.utils.IPlayerContext.getSelectedBlock, java.util.Optional.of, java.util.Optional.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Iterable entities() {
        // Байткод инструкций: 5
        // Вызовы методов: baritone.api.utils.IPlayerContext.world, switch.On.instanceof
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.api.utils.BetterBlockPos playerFeet() {
        // Байткод инструкций: 37
        // Числовые константы: 0.1251
        // Вызовы методов: baritone.api.utils.IPlayerContext.player, switch.Ay.ai, baritone.api.utils.BetterBlockPos.<init>, baritone.api.utils.IPlayerContext.world, switch.afp.getBlockState
        // Доступ к полям: switch.adt.float, switch.adt.volatile, switch.adt.class
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public switch.adt playerHead() {
        // Байткод инструкций: 21
        // Вызовы методов: baritone.api.utils.IPlayerContext.player, switch.Ay.ai, switch.Ay.RQ, switch.adt.<init>
        // Доступ к полям: switch.adt.float, switch.adt.volatile, switch.adt.class
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.stream.Stream entitiesStream() {
        // Байткод инструкций: 6
        // Вызовы методов: baritone.api.utils.IPlayerContext.entities, java.lang.Iterable.spliterator, java.util.stream.StreamSupport.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract baritone.api.utils.IPlayerController playerController();

    public static double eyeHeight(boolean arg0) {
        // Байткод инструкций: 8
        // Числовые константы: 1.27, 1.62
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public switch.adt playerFeetAsVec() {
        // Байткод инструкций: 16
        // Вызовы методов: baritone.api.utils.IPlayerContext.player, switch.Ay.ai, switch.adt.<init>
        // Доступ к полям: switch.adt.float, switch.adt.volatile, switch.adt.class
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Optional getSelectedBlock() {
        // Байткод инструкций: 17
        // Вызовы методов: baritone.api.utils.IPlayerContext.objectMouseOver, switch.acN.transient, switch.acC.class, java.util.Optional.of, java.util.Optional.empty
        // Доступ к полям: switch.acN$class.float
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract switch.vm minecraft();

    public baritone.api.utils.Rotation playerRotations() {
        // Байткод инструкций: 18
        // Вызовы методов: baritone.api.utils.IPlayerContext.player, java.lang.Float.floatValue, baritone.api.utils.Rotation.<init>
        // Доступ к полям: switch.yL.continue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
