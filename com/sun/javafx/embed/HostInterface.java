package com.sun.javafx.embed;

// Декомпилировано с демаппингом из: com/sun/javafx/embed/HostInterface.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface HostInterface {

    // ========== МЕТОДЫ ==========

    public abstract void setEmbeddedStage(com.sun.javafx.embed.EmbeddedStageInterface arg0);

    public abstract void setEmbeddedScene(com.sun.javafx.embed.EmbeddedSceneInterface arg0);

    public abstract boolean requestFocus();

    public abstract boolean traverseFocusOut(boolean arg0);

    public abstract void repaint();

    public abstract void setPreferredSize(int arg0, int arg1);

    public abstract void setEnabled(boolean arg0);

    public abstract void setCursor(com.sun.javafx.cursor.CursorFrame arg0);

    public abstract boolean grabFocus();

    public abstract void ungrabFocus();

}
