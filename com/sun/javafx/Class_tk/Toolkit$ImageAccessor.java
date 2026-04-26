package com.sun.javafx.tk;

// Декомпилировано с демаппингом из: com/sun/javafx/tk/Toolkit$ImageAccessor.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface Toolkit$ImageAccessor {

    // ========== МЕТОДЫ ==========

    public abstract boolean isAnimation(javafx.scene.image.Image arg0);

    public abstract javafx.beans.property.ReadOnlyObjectProperty getImageProperty(javafx.scene.image.Image arg0);

    public abstract int[] getPreColors(javafx.scene.image.PixelFormat arg0);

    public abstract int[] getNonPreColors(javafx.scene.image.PixelFormat arg0);

    public abstract java.lang.Object getPlatformImage(javafx.scene.image.Image arg0);

    public abstract javafx.scene.image.Image fromPlatformImage(java.lang.Object arg0);

}
