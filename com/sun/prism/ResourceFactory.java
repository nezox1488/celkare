package com.sun.prism;

// Декомпилировано с демаппингом из: com/sun/prism/ResourceFactory.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface ResourceFactory implements com.sun.prism.GraphicsResource {

    // ========== МЕТОДЫ ==========

    public abstract boolean isDisposed();

    public abstract boolean isDeviceReady();

    public abstract com.sun.prism.impl.TextureResourcePool getTextureResourcePool();

    public abstract com.sun.prism.Texture createTexture(com.sun.prism.Image arg0, com.sun.prism.Texture$Usage arg1, com.sun.prism.Texture$WrapMode arg2);

    public abstract com.sun.prism.Texture createTexture(com.sun.prism.Image arg0, com.sun.prism.Texture$Usage arg1, com.sun.prism.Texture$WrapMode arg2, boolean arg3);

    public abstract com.sun.prism.Texture createTexture(com.sun.prism.PixelFormat arg0, com.sun.prism.Texture$Usage arg1, com.sun.prism.Texture$WrapMode arg2, int arg3, int arg4);

    public abstract com.sun.prism.Texture createTexture(com.sun.prism.PixelFormat arg0, com.sun.prism.Texture$Usage arg1, com.sun.prism.Texture$WrapMode arg2, int arg3, int arg4, boolean arg5);

    public abstract com.sun.prism.Texture createTexture(com.sun.prism.MediaFrame arg0);

    public abstract com.sun.prism.Texture getCachedTexture(com.sun.prism.Image arg0, com.sun.prism.Texture$WrapMode arg1);

    public abstract com.sun.prism.Texture getCachedTexture(com.sun.prism.Image arg0, com.sun.prism.Texture$WrapMode arg1, boolean arg2);

    public abstract boolean isFormatSupported(com.sun.prism.PixelFormat arg0);

    public abstract boolean isWrapModeSupported(com.sun.prism.Texture$WrapMode arg0);

    public abstract int getMaximumTextureSize();

    public abstract int getRTTWidth(int arg0, com.sun.prism.Texture$WrapMode arg1);

    public abstract int getRTTHeight(int arg0, com.sun.prism.Texture$WrapMode arg1);

    public abstract com.sun.prism.Texture createMaskTexture(int arg0, int arg1, com.sun.prism.Texture$WrapMode arg2);

    public abstract com.sun.prism.Texture createFloatTexture(int arg0, int arg1);

    public abstract com.sun.prism.RTTexture createRTTexture(int arg0, int arg1, com.sun.prism.Texture$WrapMode arg2);

    public abstract com.sun.prism.RTTexture createRTTexture(int arg0, int arg1, com.sun.prism.Texture$WrapMode arg2, boolean arg3);

    public abstract boolean isCompatibleTexture(com.sun.prism.Texture arg0);

    public abstract com.sun.prism.Presentable createPresentable(com.sun.prism.PresentableState arg0);

    public abstract com.sun.prism.shape.ShapeRep createPathRep();

    public abstract com.sun.prism.shape.ShapeRep createRoundRectRep();

    public abstract com.sun.prism.shape.ShapeRep createEllipseRep();

    public abstract com.sun.prism.shape.ShapeRep createArcRep();

    public abstract void addFactoryListener(com.sun.prism.ResourceFactoryListener arg0);

    public abstract void removeFactoryListener(com.sun.prism.ResourceFactoryListener arg0);

    public abstract void setRegionTexture(com.sun.prism.Texture arg0);

    public abstract com.sun.prism.Texture getRegionTexture();

    public abstract void setGlyphTexture(com.sun.prism.Texture arg0);

    public abstract com.sun.prism.Texture getGlyphTexture();

    public abstract boolean isSuperShaderAllowed();

    public abstract com.sun.prism.PhongMaterial createPhongMaterial();

    public abstract com.sun.prism.MeshView createMeshView(com.sun.prism.Mesh arg0);

    public abstract com.sun.prism.Mesh createMesh();

}
