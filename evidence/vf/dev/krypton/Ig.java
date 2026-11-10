package dev.krypton;

public final class Ig {
   public static native void bindModuleMetadata(Class<?> var0, Class<?> var1);

   static {
      System.load(Ih.library("f.dll").toString());
   }
}
