package com.sun.javafx.tk;

// Декомпилировано с демаппингом из: com/sun/javafx/tk/Toolkit$PaintAccessor.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface Toolkit$PaintAccessor {

    // ========== МЕТОДЫ ==========

    public abstract boolean isMutable(javafx.scene.paint.Paint arg0);

    public abstract java.lang.Object getPlatformPaint(javafx.scene.paint.Paint arg0);

    public abstract void addListener(javafx.scene.paint.Paint arg0, com.sun.javafx.beans.event.AbstractNotifyListener arg1);

    public abstract void removeListener(javafx.scene.paint.Paint arg0, com.sun.javafx.beans.event.AbstractNotifyListener arg1);

}
