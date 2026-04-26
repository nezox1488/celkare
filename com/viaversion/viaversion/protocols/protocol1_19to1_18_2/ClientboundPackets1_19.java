package com.viaversion.viaversion.protocols.protocol1_19to1_18_2;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_19to1_18_2/ClientboundPackets1_19.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final enum ClientboundPackets1_19 extends java.lang.Enum implements com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType {

    // ========== ПОЛЯ ==========
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 SPAWN_ENTITY;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 SPAWN_EXPERIENCE_ORB;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 SPAWN_PLAYER;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 ENTITY_ANIMATION;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 STATISTICS;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 BLOCK_CHANGED_ACK;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 BLOCK_BREAK_ANIMATION;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 BLOCK_ENTITY_DATA;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 BLOCK_ACTION;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 BLOCK_CHANGE;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 BOSSBAR;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 SERVER_DIFFICULTY;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 CHAT_PREVIEW;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 CLEAR_TITLES;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 TAB_COMPLETE;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 DECLARE_COMMANDS;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 CLOSE_WINDOW;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 WINDOW_ITEMS;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 WINDOW_PROPERTY;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 SET_SLOT;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 COOLDOWN;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 PLUGIN_MESSAGE;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 NAMED_SOUND;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 DISCONNECT;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 ENTITY_STATUS;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 EXPLOSION;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 UNLOAD_CHUNK;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 GAME_EVENT;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 OPEN_HORSE_WINDOW;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 WORLD_BORDER_INIT;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 KEEP_ALIVE;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 CHUNK_DATA;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 EFFECT;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 SPAWN_PARTICLE;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 UPDATE_LIGHT;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 JOIN_GAME;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 MAP_DATA;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 TRADE_LIST;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 ENTITY_POSITION;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 ENTITY_POSITION_AND_ROTATION;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 ENTITY_ROTATION;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 VEHICLE_MOVE;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 OPEN_BOOK;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 OPEN_WINDOW;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 OPEN_SIGN_EDITOR;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 PING;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 CRAFT_RECIPE_RESPONSE;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 PLAYER_ABILITIES;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 PLAYER_CHAT;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 COMBAT_END;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 COMBAT_ENTER;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 COMBAT_KILL;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 PLAYER_INFO;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 FACE_PLAYER;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 PLAYER_POSITION;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 UNLOCK_RECIPES;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 REMOVE_ENTITIES;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 REMOVE_ENTITY_EFFECT;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 RESOURCE_PACK;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 RESPAWN;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 ENTITY_HEAD_LOOK;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 MULTI_BLOCK_CHANGE;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 SELECT_ADVANCEMENTS_TAB;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 SERVER_DATA;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 ACTIONBAR;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 WORLD_BORDER_CENTER;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 WORLD_BORDER_LERP_SIZE;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 WORLD_BORDER_SIZE;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 WORLD_BORDER_WARNING_DELAY;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 WORLD_BORDER_WARNING_DISTANCE;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 CAMERA;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 HELD_ITEM_CHANGE;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 UPDATE_VIEW_POSITION;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 UPDATE_VIEW_DISTANCE;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 SPAWN_POSITION;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 SET_DISPLAY_CHAT_PREVIEW;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 DISPLAY_SCOREBOARD;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 ENTITY_METADATA;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 ATTACH_ENTITY;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 ENTITY_VELOCITY;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 ENTITY_EQUIPMENT;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 SET_EXPERIENCE;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 UPDATE_HEALTH;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 SCOREBOARD_OBJECTIVE;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 SET_PASSENGERS;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 TEAMS;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 UPDATE_SCORE;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 SET_SIMULATION_DISTANCE;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 TITLE_SUBTITLE;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 TIME_UPDATE;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 TITLE_TEXT;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 TITLE_TIMES;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 ENTITY_SOUND;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 SOUND;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 STOP_SOUND;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 SYSTEM_CHAT;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 TAB_LIST;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 NBT_QUERY;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 COLLECT_ITEM;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 ENTITY_TELEPORT;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 ADVANCEMENTS;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 ENTITY_PROPERTIES;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 ENTITY_EFFECT;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 DECLARE_RECIPES;
    public static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 TAGS;
    private static final com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lcom.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19;.clone
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19 valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private ClientboundPackets1_19(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getId() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19.ordinal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_19to1_18_2.ClientboundPackets1_19.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
