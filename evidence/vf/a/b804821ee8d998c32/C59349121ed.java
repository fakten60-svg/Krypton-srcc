package a.b804821ee8d998c32;

import java.nio.charset.StandardCharsets;

public final class C59349121ed {
   private C59349121ed() {
   }

   public static byte[] me8d7edc3f1() {
      StackTraceElement[] var0 = new Throwable().getStackTrace();
      String var1 = var0.length > 5 && var0[5].getFileName() != null ? var0[5].getFileName() : "";
      int var2 = var0.length > 5 ? var0[5].getLineNumber() : 0;
      int var3 = var0.length > 3 ? var0[3].getLineNumber() : 0;
      int var4 = var0.length > 1 ? var0[1].getLineNumber() : 0;
      return (var1 + "|" + var2 + "|" + var3 + "|" + var4).getBytes(StandardCharsets.UTF_8);
   }

   private static byte[] m02535af452() {
      return new byte[14];
   }

   private static byte[] mb0b822e295() {
      return new byte[51];
   }

   private static byte[] m9179997c5e() {
      return new byte[56];
   }

   private static byte[] macc48fe84a() {
      return new byte[44];
   }
}
