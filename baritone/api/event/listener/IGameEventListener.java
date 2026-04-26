package baritone.api.event.listener;

// Декомпилировано с демаппингом из: baritone/api/event/listener/IGameEventListener.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public abstract interface IGameEventListener {

    // ========== МЕТОДЫ ==========

    public abstract void onPlayerUpdate(baritone.api.event.events.PlayerUpdateEvent arg0);

    public abstract void onConnection(switch.aBX arg0);

    public abstract void onPreTabComplete(baritone.api.event.events.TabCompleteEvent arg0);

    public abstract void onSendChatMessage(baritone.api.event.events.ChatEvent arg0);

    public abstract void onBlockInteract(baritone.api.event.events.BlockInteractEvent arg0);

    public abstract void onWorldEvent(baritone.api.event.events.WorldEvent arg0);

    public abstract void onOpenContainer(switch.aCQ arg0);

    public abstract void onCancelProcesses();

    public abstract void onPlayerUpdateOffsets(switch.aCy arg0);

    public abstract void onPlayerSprintState(baritone.api.event.events.SprintStateEvent arg0);

    public abstract void onRenderPass(baritone.api.event.events.RenderEvent arg0);

    public abstract void onSendPacket(baritone.api.event.events.PacketEvent arg0);

    public abstract void onPlayerDeath();

    public abstract void onChunkEvent(baritone.api.event.events.ChunkEvent arg0);

    public abstract void onPathEvent(baritone.api.event.events.PathEvent arg0);

    public abstract void onReceivePacket(baritone.api.event.events.PacketEvent arg0);

    public abstract void onTick(baritone.api.event.events.TickEvent arg0);

    public abstract void onRayTrace(switch.aCB arg0);

    public abstract void onPlayerRotationMove(baritone.api.event.events.RotationMoveEvent arg0);

}
