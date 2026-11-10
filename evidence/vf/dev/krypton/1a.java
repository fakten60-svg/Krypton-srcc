package dev.krypton;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1937;
import net.minecraft.class_2338;

public class 1A {
   final double[] 1S;
   int 8;
   double 7;
   double 1i;
   double 16;
   boolean 17;
   boolean 1Q;
   double 1N;
   double 1s;
   double 4;
   class_2338 1X;
   boolean 1I;
   long 5;
   long 12;
   class_1937 3;
   float 2;
   float 6;
   double 1M;
   double 9;
   double 1A;
   double 1;
   double 0;
   double 1h;
   boolean 1q;
   boolean 10;
   private static final long a = d.a(-8461247721012703170L, -4789523955458456239L, MethodHandles.lookup().lookupClass()).a(234581188032339L);
   private static final long b;

   private _A/* $VF was: 1A*/(long var1) {
      var1 = a ^ var1;
      super();
      this.1S = new double[(int)b];
   }

   static {
      long var0 = a ^ 41917805436550L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 6077935363078868740L;
      byte[] var6 = var2.doFinal(
         new byte[]{
            (byte)(var4 >>> 56),
            (byte)(var4 >>> 48),
            (byte)(var4 >>> 40),
            (byte)(var4 >>> 32),
            (byte)(var4 >>> 24),
            (byte)(var4 >>> 16),
            (byte)(var4 >>> 8),
            (byte)var4
         }
      );
      long var7 = (var6[0] & 255L) << 56
         | (var6[1] & 255L) << 48
         | (var6[2] & 255L) << 40
         | (var6[3] & 255L) << 32
         | (var6[4] & 255L) << 24
         | (var6[5] & 255L) << 16
         | (var6[6] & 255L) << 8
         | var6[7] & 255L;
      byte var10001 = -1;
      b = var7;
   }
}
