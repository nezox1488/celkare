package baritone.api.pathing.movement;

// Декомпилировано с демаппингом из: baritone/api/pathing/movement/MovementStatus.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public final enum MovementStatus extends java.lang.Enum {

    // ========== ПОЛЯ ==========
    public static final baritone.api.pathing.movement.MovementStatus WAITING;
    public static final baritone.api.pathing.movement.MovementStatus FAILED;
    public static final baritone.api.pathing.movement.MovementStatus RUNNING;
    public static final baritone.api.pathing.movement.MovementStatus SUCCESS;
    public static final baritone.api.pathing.movement.MovementStatus CANCELED;
    public static final baritone.api.pathing.movement.MovementStatus UNREACHABLE;
    private final boolean complete;
    public static final baritone.api.pathing.movement.MovementStatus PREPPING;
    private static final baritone.api.pathing.movement.MovementStatus[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static baritone.api.pathing.movement.MovementStatus valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static baritone.api.pathing.movement.MovementStatus[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lbaritone.api.pathing.movement.MovementStatus;.clone
        // Доступ к полям: baritone.api.pathing.movement.MovementStatus.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean isComplete() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.api.pathing.movement.MovementStatus.complete
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static baritone.api.pathing.movement.MovementStatus[] $values() {
        // Байткод инструкций: 31
        // Доступ к полям: baritone.api.pathing.movement.MovementStatus.PREPPING, baritone.api.pathing.movement.MovementStatus.WAITING, baritone.api.pathing.movement.MovementStatus.RUNNING, baritone.api.pathing.movement.MovementStatus.SUCCESS, baritone.api.pathing.movement.MovementStatus.UNREACHABLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private MovementStatus(java.lang.String arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Enum.<init>
        // Доступ к полям: baritone.api.pathing.movement.MovementStatus.complete
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
