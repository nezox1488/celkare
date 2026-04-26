package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/Controller.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

public abstract interface Controller {

    // ========== МЕТОДЫ ==========

    public abstract net.java.games.input.Controller[] getControllers();

    public abstract net.java.games.input.Controller$Type getType();

    public abstract net.java.games.input.Component[] getComponents();

    public abstract net.java.games.input.Component getComponent(net.java.games.input.Component$Identifier arg0);

    public abstract net.java.games.input.Rumbler[] getRumblers();

    public abstract boolean poll();

    public abstract void setEventQueueSize(int arg0);

    public abstract net.java.games.input.EventQueue getEventQueue();

    public abstract net.java.games.input.Controller$PortType getPortType();

    public abstract int getPortNumber();

    public abstract java.lang.String getName();

}
