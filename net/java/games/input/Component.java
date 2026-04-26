package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/Component.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

public abstract interface Component {

    // ========== МЕТОДЫ ==========

    public abstract net.java.games.input.Component$Identifier getIdentifier();

    public abstract boolean isRelative();

    public abstract boolean isAnalog();

    public abstract float getDeadZone();

    public abstract float getPollData();

    public abstract java.lang.String getName();

}
