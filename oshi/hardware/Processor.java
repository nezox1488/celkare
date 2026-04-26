package oshi.hardware;

// Декомпилировано с демаппингом из: oshi/hardware/Processor.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface Processor {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.String getVendor();

    public abstract void setVendor(java.lang.String arg0);

    public abstract java.lang.String getName();

    public abstract void setName(java.lang.String arg0);

    public abstract java.lang.String getIdentifier();

    public abstract void setIdentifier(java.lang.String arg0);

    public abstract boolean isCpu64bit();

    public abstract void setCpu64(boolean arg0);

    public abstract java.lang.String getStepping();

    public abstract void setStepping(java.lang.String arg0);

    public abstract java.lang.String getModel();

    public abstract void setModel(java.lang.String arg0);

    public abstract java.lang.String getFamily();

    public abstract void setFamily(java.lang.String arg0);

    public abstract float getLoad();

}
