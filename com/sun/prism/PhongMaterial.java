package com.sun.prism;

// Декомпилировано с демаппингом из: com/sun/prism/PhongMaterial.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface PhongMaterial implements com.sun.prism.Material {

    // ========== ПОЛЯ ==========
    public static final int DIFFUSE;
    public static final int SPECULAR;
    public static final int BUMP;
    public static final int SELF_ILLUM;
    public static final int MAX_MAP_TYPE;

    // ========== МЕТОДЫ ==========

    public abstract void setDiffuseColor(float arg0, float arg1, float arg2, float arg3);

    public abstract void setSpecularColor(boolean arg0, float arg1, float arg2, float arg3, float arg4);

    public abstract void setTextureMap(com.sun.prism.TextureMap arg0);

    public abstract void lockTextureMaps();

    public abstract void unlockTextureMaps();

}
