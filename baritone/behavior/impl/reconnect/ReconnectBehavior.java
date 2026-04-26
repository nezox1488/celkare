package baritone.behavior.impl.reconnect;

// Декомпилировано с демаппингом из: baritone/behavior/impl/reconnect/ReconnectBehavior.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class ReconnectBehavior extends baritone.behavior.Behavior {

    // ========== ПОЛЯ ==========
    private final baritone.behavior.impl.reconnect.ReconnectJoinerFactory reconnectJoinerFactory;
    private baritone.behavior.impl.reconnect.ReconnectRequest reconnectRequest;

    // ========== МЕТОДЫ ==========

    private java.util.Optional getJoiner() {
        // Байткод инструкций: 6
        // Вызовы методов: baritone.behavior.impl.reconnect.ReconnectBehavior.canJoin, baritone.behavior.impl.reconnect.ReconnectJoinerFactory.getJoiner
        // Доступ к полям: baritone.behavior.impl.reconnect.ReconnectBehavior.reconnectJoinerFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$onOpenContainer$2(switch.aCQ arg0, baritone.behavior.impl.reconnect.AbstractReconnectJoiner arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: baritone.behavior.impl.reconnect.AbstractReconnectJoiner.onOpenContainer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setReconnectRequest(baritone.behavior.impl.reconnect.ReconnectRequest arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: baritone.behavior.impl.reconnect.ReconnectBehavior.reconnectRequest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$onReceivePacket$1(baritone.api.event.events.PacketEvent arg0, baritone.behavior.impl.reconnect.AbstractReconnectJoiner arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: baritone.behavior.impl.reconnect.AbstractReconnectJoiner.onReceivePacket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$onPlayerUpdate$0(baritone.api.event.events.PlayerUpdateEvent arg0, baritone.behavior.impl.reconnect.AbstractReconnectJoiner arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: baritone.behavior.impl.reconnect.AbstractReconnectJoiner.onPlayerUpdate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public baritone.behavior.impl.reconnect.ReconnectRequest getReconnectRequest() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.behavior.impl.reconnect.ReconnectBehavior.reconnectRequest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void onOpenContainer(switch.aCQ arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: baritone.behavior.impl.reconnect.ReconnectBehavior.getJoiner, java.util.Optional.ifPresent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean canJoin() {
        // Байткод инструкций: 14
        // Вызовы методов: baritone.behavior.impl.reconnect.ReconnectRequest.getId, switch.wN.volatile
        // Доступ к полям: baritone.behavior.impl.reconnect.ReconnectBehavior.reconnectRequest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void onReceivePacket(baritone.api.event.events.PacketEvent arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: baritone.behavior.impl.reconnect.ReconnectBehavior.getJoiner, java.util.Optional.ifPresent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReconnectBehavior(baritone.Baritone arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: baritone.behavior.Behavior.<init>, baritone.behavior.impl.reconnect.ReconnectJoinerFactory.<init>
        // Доступ к полям: baritone.behavior.impl.reconnect.ReconnectBehavior.reconnectJoinerFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public baritone.behavior.impl.reconnect.ReconnectJoinerFactory getReconnectJoinerFactory() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.behavior.impl.reconnect.ReconnectBehavior.reconnectJoinerFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void onPlayerUpdate(baritone.api.event.events.PlayerUpdateEvent arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: baritone.behavior.impl.reconnect.ReconnectBehavior.getJoiner, java.util.Optional.ifPresent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onConnection(switch.aBX arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: baritone.behavior.impl.reconnect.ReconnectBehavior.reset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void reset() {
        // Байткод инструкций: 4
        // Доступ к полям: baritone.behavior.impl.reconnect.ReconnectBehavior.reconnectRequest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
