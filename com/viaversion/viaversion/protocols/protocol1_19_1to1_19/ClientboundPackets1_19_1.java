package com.viaversion.viaversion.protocols.protocol1_19_1to1_19;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_19_1to1_19/ClientboundPackets1_19_1.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final enum ClientboundPackets1_19_1 extends java.lang.Enum implements com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType {

    // ========== ПОЛЯ ==========
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 SPAWN_ENTITY;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 SPAWN_EXPERIENCE_ORB;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 SPAWN_PLAYER;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 ENTITY_ANIMATION;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 STATISTICS;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 BLOCK_CHANGED_ACK;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 BLOCK_BREAK_ANIMATION;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 BLOCK_ENTITY_DATA;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 BLOCK_ACTION;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 BLOCK_CHANGE;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 BOSSBAR;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 SERVER_DIFFICULTY;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 CHAT_PREVIEW;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 CLEAR_TITLES;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 TAB_COMPLETE;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 DECLARE_COMMANDS;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 CLOSE_WINDOW;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 WINDOW_ITEMS;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 WINDOW_PROPERTY;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 SET_SLOT;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 COOLDOWN;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 CUSTOM_CHAT_COMPLETIONS;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 PLUGIN_MESSAGE;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 NAMED_SOUND;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 DELETE_CHAT_MESSAGE;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 DISCONNECT;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 ENTITY_STATUS;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 EXPLOSION;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 UNLOAD_CHUNK;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 GAME_EVENT;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 OPEN_HORSE_WINDOW;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 WORLD_BORDER_INIT;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 KEEP_ALIVE;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 CHUNK_DATA;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 EFFECT;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 SPAWN_PARTICLE;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 UPDATE_LIGHT;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 JOIN_GAME;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 MAP_DATA;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 TRADE_LIST;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 ENTITY_POSITION;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 ENTITY_POSITION_AND_ROTATION;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 ENTITY_ROTATION;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 VEHICLE_MOVE;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 OPEN_BOOK;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 OPEN_WINDOW;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 OPEN_SIGN_EDITOR;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 PING;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 CRAFT_RECIPE_RESPONSE;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 PLAYER_ABILITIES;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 PLAYER_CHAT_HEADER;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 PLAYER_CHAT;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 COMBAT_END;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 COMBAT_ENTER;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 COMBAT_KILL;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 PLAYER_INFO;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 FACE_PLAYER;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 PLAYER_POSITION;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 UNLOCK_RECIPES;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 REMOVE_ENTITIES;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 REMOVE_ENTITY_EFFECT;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 RESOURCE_PACK;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 RESPAWN;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 ENTITY_HEAD_LOOK;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 MULTI_BLOCK_CHANGE;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 SELECT_ADVANCEMENTS_TAB;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 SERVER_DATA;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 ACTIONBAR;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 WORLD_BORDER_CENTER;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 WORLD_BORDER_LERP_SIZE;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 WORLD_BORDER_SIZE;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 WORLD_BORDER_WARNING_DELAY;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 WORLD_BORDER_WARNING_DISTANCE;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 CAMERA;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 HELD_ITEM_CHANGE;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 UPDATE_VIEW_POSITION;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 UPDATE_VIEW_DISTANCE;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 SPAWN_POSITION;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 SET_DISPLAY_CHAT_PREVIEW;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 DISPLAY_SCOREBOARD;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 ENTITY_METADATA;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 ATTACH_ENTITY;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 ENTITY_VELOCITY;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 ENTITY_EQUIPMENT;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 SET_EXPERIENCE;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 UPDATE_HEALTH;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 SCOREBOARD_OBJECTIVE;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 SET_PASSENGERS;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 TEAMS;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 UPDATE_SCORE;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 SET_SIMULATION_DISTANCE;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 TITLE_SUBTITLE;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 TIME_UPDATE;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 TITLE_TEXT;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 TITLE_TIMES;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 ENTITY_SOUND;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 SOUND;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 STOP_SOUND;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 SYSTEM_CHAT;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 TAB_LIST;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 NBT_QUERY;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 COLLECT_ITEM;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 ENTITY_TELEPORT;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 ADVANCEMENTS;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 ENTITY_PROPERTIES;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 ENTITY_EFFECT;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 DECLARE_RECIPES;
    public static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 TAGS;
    private static final com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lcom.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1;.clone
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1 valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private ClientboundPackets1_19_1(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getId() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1.ordinal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_19_1to1_19.ClientboundPackets1_19_1.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
