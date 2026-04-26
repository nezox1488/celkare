package com.sun.prism;

// Декомпилировано с демаппингом из: com/sun/prism/MeshView.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface MeshView implements com.sun.prism.GraphicsResource {

    // ========== ПОЛЯ ==========
    public static final int CULL_NONE;
    public static final int CULL_BACK;
    public static final int CULL_FRONT;

    // ========== МЕТОДЫ ==========

    public abstract void setCullingMode(int arg0);

    public abstract void setMaterial(com.sun.prism.Material arg0);

    public abstract void setWireframe(boolean arg0);

    public abstract void setAmbientLight(float arg0, float arg1, float arg2);

    public abstract void setLight(int arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8, float arg9, float arg10, float arg11, float arg12, float arg13, float arg14, float arg15, float arg16, float arg17);

    public abstract void render(com.sun.prism.Graphics arg0);

    public abstract boolean isValid();

}
