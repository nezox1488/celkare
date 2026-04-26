package baritone.behavior.impl;

// Декомпилировано с демаппингом из: baritone/behavior/impl/LookBehavior.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public final class LookBehavior extends baritone.behavior.Behavior implements baritone.api.behavior.ILookBehavior {

    // ========== ПОЛЯ ==========
    private final baritone.behavior.impl.LookBehavior$AimProcessor processor;
    private baritone.api.utils.Rotation serverRotation;
    private baritone.behavior.impl.LookBehavior$Target target;
    private baritone.api.utils.Rotation prevRotation;

    // ========== МЕТОДЫ ==========

    public void onPlayerUpdate(baritone.api.event.events.PlayerUpdateEvent arg0) {
        // Байткод инструкций: 115
        // Вызовы методов: baritone.api.event.events.PlayerUpdateEvent.getState, baritone.api.event.events.type.EventState.ordinal, baritone.api.utils.IPlayerContext.player, java.lang.Float.floatValue, baritone.api.utils.Rotation.<init> и другие...
        // Доступ к полям: baritone.behavior.impl.LookBehavior.target, baritone.behavior.impl.LookBehavior$1.$SwitchMap$baritone$api$event$events$type$EventState, baritone.behavior.impl.LookBehavior$Target.mode, baritone.behavior.impl.LookBehavior$Target$Mode.NONE, switch.aFz.class
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onRayTrace(switch.aCB arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: baritone.behavior.impl.LookBehavior$AimProcessor.peekRotation, baritone.api.utils.IPlayerContext.objectMouseOver, switch.aCB.class
        // Доступ к полям: baritone.behavior.impl.LookBehavior.target, baritone.behavior.impl.LookBehavior.processor, baritone.behavior.impl.LookBehavior$Target.rotation, baritone.behavior.impl.LookBehavior.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onWorldEvent(baritone.api.event.events.WorldEvent arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: baritone.behavior.impl.LookBehavior.resetRotations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void pig() {
        // Байткод инструкций: 23
        // Вызовы методов: baritone.behavior.impl.LookBehavior$AimProcessor.peekRotation, baritone.api.utils.IPlayerContext.player, baritone.api.utils.Rotation.yaw, java.lang.Float.valueOf
        // Доступ к полям: baritone.behavior.impl.LookBehavior.target, baritone.behavior.impl.LookBehavior.processor, baritone.behavior.impl.LookBehavior$Target.rotation, baritone.behavior.impl.LookBehavior.ctx, switch.yL.continue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public baritone.api.behavior.look.IAimProcessor getAimProcessor() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.behavior.impl.LookBehavior.processor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void onTick(baritone.api.event.events.TickEvent arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: baritone.api.event.events.TickEvent.getType, baritone.behavior.impl.LookBehavior$AimProcessor.tick
        // Доступ к полям: baritone.api.event.events.TickEvent$Type.IN, baritone.behavior.impl.LookBehavior.processor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onCancelProcesses() {
        // Байткод инструкций: 5
        // Вызовы методов: baritone.behavior.Behavior.onCancelProcesses, baritone.behavior.impl.LookBehavior.resetRotations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void resetRotations() {
        // Байткод инструкций: 7
        // Доступ к полям: baritone.behavior.impl.LookBehavior.serverRotation, baritone.behavior.impl.LookBehavior.target
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LookBehavior(baritone.Baritone arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: baritone.behavior.Behavior.<init>, baritone.Baritone.getPlayerContext, baritone.behavior.impl.LookBehavior$AimProcessor.<init>
        // Доступ к полям: baritone.behavior.impl.LookBehavior.processor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Optional getEffectiveRotation() {
        // Байткод инструкций: 13
        // Вызовы методов: baritone.Baritone.settings, java.lang.Boolean.booleanValue, java.util.Optional.ofNullable, java.util.Optional.empty
        // Доступ к полям: baritone.api.Settings.freeLook, baritone.api.Settings$Setting.value, baritone.behavior.impl.LookBehavior.serverRotation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void onSendPacket(baritone.api.event.events.PacketEvent arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: baritone.api.event.events.PacketEvent.getPacket, switch.jw.class, switch.jw.volatile, baritone.api.utils.Rotation.<init>
        // Доступ к полям: baritone.behavior.impl.LookBehavior.serverRotation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onPlayerUpdateOffsets(switch.aCy arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: baritone.behavior.impl.LookBehavior$AimProcessor.peekRotation, switch.aCy.class
        // Доступ к полям: baritone.behavior.impl.LookBehavior.target, baritone.behavior.impl.LookBehavior.processor, baritone.behavior.impl.LookBehavior$Target.rotation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onPlayerRotationMove(baritone.api.event.events.RotationMoveEvent arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: baritone.behavior.impl.LookBehavior$AimProcessor.peekRotation, baritone.api.event.events.RotationMoveEvent.setRotations
        // Доступ к полям: baritone.behavior.impl.LookBehavior.target, baritone.behavior.impl.LookBehavior.processor, baritone.behavior.impl.LookBehavior$Target.rotation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void updateTarget(baritone.api.utils.Rotation arg0, boolean arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: baritone.behavior.impl.LookBehavior$Target.<init>
        // Доступ к полям: baritone.behavior.impl.LookBehavior.target
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
