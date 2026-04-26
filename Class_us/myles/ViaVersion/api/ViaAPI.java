package us.myles.ViaVersion.api;

// Декомпилировано с демаппингом из: us/myles/ViaVersion/api/ViaAPI.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface ViaAPI {

    // ========== МЕТОДЫ ==========

    public abstract int getPlayerVersion(java.lang.Object arg0);

    public abstract int getPlayerVersion(java.util.UUID arg0);

    public boolean isPorted(java.util.UUID arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: us.myles.ViaVersion.api.ViaAPI.isInjected
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract boolean isInjected(java.util.UUID arg0);

    public abstract java.lang.String getVersion();

    public abstract void sendRawPacket(java.lang.Object arg0, io.netty.buffer.ByteBuf arg1);

    public abstract void sendRawPacket(java.util.UUID arg0, io.netty.buffer.ByteBuf arg1);

    public abstract us.myles.ViaVersion.api.boss.BossBar createBossBar(java.lang.String arg0, us.myles.ViaVersion.api.boss.BossColor arg1, us.myles.ViaVersion.api.boss.BossStyle arg2);

    public abstract us.myles.ViaVersion.api.boss.BossBar createBossBar(java.lang.String arg0, float arg1, us.myles.ViaVersion.api.boss.BossColor arg2, us.myles.ViaVersion.api.boss.BossStyle arg3);

    public abstract java.util.SortedSet getSupportedVersions();

    public abstract java.util.SortedSet getFullSupportedVersions();

}
