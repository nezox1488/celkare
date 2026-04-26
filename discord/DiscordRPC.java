package discord;

// Декомпилировано с демаппингом из: discord/DiscordRPC.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public abstract interface DiscordRPC implements com.sun.jna.Library {

    // ========== ПОЛЯ ==========
    public static final discord.DiscordRPC INSTANCE;

    // ========== МЕТОДЫ ==========

    public abstract void Discord_UpdateHandlers(discord.DiscordEventHandlers arg0);

    public abstract void Discord_UpdatePresence(discord.DiscordRichPresence arg0);

    public abstract void Discord_Respond(java.lang.String arg0, int arg1);

    public abstract void Discord_Register(java.lang.String arg0, java.lang.String arg1);

    public abstract void Discord_Shutdown();

    public abstract void Discord_UpdateConnection();

    public abstract void Discord_RegisterSteamGame(java.lang.String arg0, java.lang.String arg1);

    public abstract void Discord_RunCallbacks();

    public abstract void Discord_Initialize(java.lang.String arg0, discord.DiscordEventHandlers arg1, boolean arg2, java.lang.String arg3);

    public abstract void Discord_ClearPresence();

}
