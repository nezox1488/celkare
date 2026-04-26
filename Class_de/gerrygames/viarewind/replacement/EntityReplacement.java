package de.gerrygames.viarewind.replacement;

// Декомпилировано с демаппингом из: de/gerrygames/viarewind/replacement/EntityReplacement.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface EntityReplacement {

    // ========== МЕТОДЫ ==========

    public abstract int getEntityId();

    public abstract void setLocation(double arg0, double arg1, double arg2);

    public abstract void relMove(double arg0, double arg1, double arg2);

    public abstract void setYawPitch(float arg0, float arg1);

    public abstract void setHeadYaw(float arg0);

    public abstract void spawn();

    public abstract void despawn();

    public abstract void updateMetadata(java.util.List arg0);

}
