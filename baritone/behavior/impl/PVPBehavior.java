package baritone.behavior.impl;

// Декомпилировано с демаппингом из: baritone/behavior/impl/PVPBehavior.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class PVPBehavior extends baritone.behavior.Behavior {

    // ========== ПОЛЯ ==========
    private final org.apache.commons.lang3.tuple.MutablePair pvpPair;
    private boolean wasTitle;

    // ========== МЕТОДЫ ==========

    public PVPBehavior(baritone.Baritone arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: baritone.behavior.Behavior.<init>, java.lang.Boolean.valueOf, org.apache.commons.lang3.tuple.MutablePair.<init>
        // Доступ к полям: baritone.behavior.impl.PVPBehavior.pvpPair
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.commons.lang3.tuple.MutablePair getPvpPair() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.behavior.impl.PVPBehavior.pvpPair
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void onPlayerUpdate(baritone.api.event.events.PlayerUpdateEvent arg0) {
        // Байткод инструкций: 45
        // Вызовы методов: baritone.api.event.events.PlayerUpdateEvent.getState, baritone.api.utils.IPlayerContext.world, switch.afp.finally, java.util.List.stream, java.util.stream.Stream.filter
        // Доступ к полям: baritone.api.event.events.type.EventState.PRE, baritone.behavior.impl.PVPBehavior.wasTitle, baritone.behavior.impl.PVPBehavior.ctx, switch.yL.continue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onConnection(switch.aBX arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.commons.lang3.tuple.MutablePair.setLeft, java.lang.Boolean.valueOf, org.apache.commons.lang3.tuple.MutablePair.setRight
        // Доступ к полям: baritone.behavior.impl.PVPBehavior.pvpPair
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean lambda$onPlayerUpdate$0(switch.qs arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: baritone.api.utils.IPlayerContext.player, switch.qs.Ea
        // Доступ к полям: baritone.behavior.impl.PVPBehavior.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void onReceivePacket(baritone.api.event.events.PacketEvent arg0) {
        // Байткод инструкций: 87
        // Строковые константы: "pvp началось", "pvp"
        // Вызовы методов: baritone.api.event.events.PacketEvent.getState, baritone.api.event.events.PacketEvent.getPacket, switch.Li.volatile, switch.Li.instanceof, switch.adZ.volatile и другие...
        // Доступ к полям: baritone.api.event.events.type.EventState.PRE, switch.Li$class.volatile, baritone.behavior.impl.PVPBehavior.wasTitle, baritone.behavior.impl.PVPBehavior$1.$SwitchMap$net$minecraft$network$play$server$SUpdateBossInfoPacket$Operation, baritone.behavior.impl.PVPBehavior.pvpPair
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
