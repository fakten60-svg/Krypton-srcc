package dev.krypton;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class 3R extends 3l {
   private final RandomAccessFile 0;
   private final Consumer 4;
   private static final long b = dev.krypton.d.a(-7451437278604174918L, -5570692430743615866L, MethodHandles.lookup().lookupClass()).a(37261006814202L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long l;
   private static final Object[] o = new Object[52];
   private static final String[] p = new String[52];

   _R/* $VF was: 3R*/(long var1, String var3, Consumer var4) throws IOException {
      var1 = b ^ var1;
      long var5 = (var1 ^ (long)Constants.cl<"c",13330>()) & (long)Constants.cl<"c",13331>();
      super();
      this.0 = new RandomAccessFile(var3, b<"h">((int)Constants.ci<"c",1581>(), (long)Constants.cl<"c",13332>() ^ var1));
      this.4 = var4;
      Thread var7 = new Thread(this::0);
      e<"K">(var7, b<"h">((int)Constants.ci<"c",1582>(), (long)Constants.cl<"c",13333>() ^ var1), (long)Constants.cl<"c",13334>(), var1);
      e<"K">(var7, (long)Constants.cl<"c",13335>(), var1);
   }

   @Override
   protected void _/* $VF was: 8*/(Object[] var1) {
      long var3 = (Long)var1[1];

      try {
         e<"K">(
            e<"£">(this, (long)Constants.cl<"c",13336>(), var3),
            e<"K">((ByteBuffer)var1[0], (long)Constants.cl<"c",13337>(), var3),
            (long)Constants.cl<"c",13338>(),
            var3
         );
      } catch (IOException var6) {
         e<"K">(var6, (long)Constants.cl<"c",13339>(), var3);
      }
   }

   private void _/* $VF was: 0*/(long var1) {
      var1 = b ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",13340>()) & (long)Constants.cl<"c",13341>();
      ByteBuffer var5 = e<"M">(4, (long)Constants.cl<"c",13342>(), var1);

      try {
         while (true) {
            e<"K">(this, new Object[]{var3, var5}, (long)Constants.cl<"c",13343>(), var1);
            41 var6 = e<"M">(
               e<"M">(e<"K">(var5, 0, (long)Constants.cl<"c",13344>(), var1), (long)Constants.cl<"c",13345>(), var1), (long)Constants.cl<"c",13346>(), var1
            );
            e<"K">(this, new Object[]{var3, var5}, (long)Constants.cl<"c",13347>(), var1);
            int var7 = e<"M">(e<"K">(var5, 0, (long)Constants.cl<"c",13348>(), var1), (long)Constants.cl<"c",13349>(), var1);
            ByteBuffer var8 = e<"M">(var7, (long)Constants.cl<"c",13350>(), var1);
            e<"K">(this, new Object[]{var3, var8}, (long)Constants.cl<"c",13351>(), var1);
            String var9 = e<"K">(
               e<"K">(e<"M">((long)Constants.cl<"c",13352>(), var1), e<"K">(var8, (long)Constants.cl<"c",13353>(), var1), (long)Constants.cl<"c",13354>(), var1),
               (long)Constants.cl<"c",13355>(),
               var1
            );
            e<"K">(
               e<"£">(this, (long)Constants.cl<"c",13356>(), var1),
               new 7a(var6, e<"K">(e<"M">(var9, (long)Constants.cl<"c",13357>(), var1), (long)Constants.cl<"c",13358>(), var1)),
               (long)Constants.cl<"c",13359>(),
               var1
            );
         }
      } catch (Exception var10) {
      }
   }

   private void _/* $VF was: 4*/(Object[] param1) throws IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/nio/ByteBuffer
      // 07: astore 2
      // 08: dup
      // 09: bipush 0
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 3
      // 12: pop
      // 13: getstatic dev/krypton/3R.b J
      // 16: lload 3
      // 17: lxor
      // 18: lstore 3
      // 19: invokestatic dev/krypton/9x.9 ()[Ljava/lang/String;
      // 1c: astore 5
      // 1e: aload 2
      // 1f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13360 ]
      // 22: lload 3
      // 23: invokedynamic K (Ljava/lang/Object;JJ)Ljava/nio/ByteBuffer; bsm=dev/krypton/3R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: pop
      // 29: aload 0
      // 2a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13361 ]
      // 2d: lload 3
      // 2e: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/io/RandomAccessFile; bsm=dev/krypton/3R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13362 ]
      // 36: lload 3
      // 37: invokedynamic K (Ljava/lang/Object;JJ)J bsm=dev/krypton/3R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: aload 2
      // 3d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13363 ]
      // 40: lload 3
      // 41: invokedynamic K (Ljava/lang/Object;JJ)I bsm=dev/krypton/3R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: i2l
      // 47: lcmp
      // 48: ifge 95
      // 4b: lload 3
      // 4c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13364 ]
      // 4f: lcmp
      // 50: ifgt c5
      // 53: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13365 ]
      // 56: lload 3
      // 57: invokedynamic M (JJ)V bsm=dev/krypton/3R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: aload 5
      // 5e: ifnull c5
      // 61: goto 68
      // 64: invokestatic dev/krypton/3R.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 67: athrow
      // 68: getstatic dev/krypton/3R.l J
      // 6b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13366 ]
      // 6e: lload 3
      // 6f: invokedynamic M (JJJ)V bsm=dev/krypton/3R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74: goto 29
      // 77: invokestatic dev/krypton/3R.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 7a: athrow
      // 7b: astore 6
      // 7d: lload 3
      // 7e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13367 ]
      // 81: lcmp
      // 82: ifgt 29
      // 85: aload 5
      // 87: aload 6
      // 89: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13368 ]
      // 8c: lload 3
      // 8d: invokedynamic K (Ljava/lang/Object;JJ)V bsm=dev/krypton/3R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: ifnonnull 29
      // 95: aload 2
      // 96: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13369 ]
      // 99: lload 3
      // 9a: invokedynamic K (Ljava/lang/Object;JJ)Z bsm=dev/krypton/3R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9f: ifeq c5
      // a2: aload 0
      // a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13370 ]
      // a6: lload 3
      // a7: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/io/RandomAccessFile; bsm=dev/krypton/3R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13371 ]
      // af: lload 3
      // b0: invokedynamic K (Ljava/lang/Object;JJ)Ljava/nio/channels/FileChannel; bsm=dev/krypton/3R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b5: aload 2
      // b6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13372 ]
      // b9: lload 3
      // ba: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/3R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bf: pop
      // c0: aload 5
      // c2: ifnonnull 95
      // c5: return
   }

   @Override
   public void _/* $VF was: 2*/(Object[] var1) {
      long var2 = (Long)var1[0];

      try {
         e<"K">(e<"£">(this, (long)Constants.cl<"c",13373>(), var2), (long)Constants.cl<"c",13374>(), var2);
      } catch (IOException var5) {
         e<"K">(var5, (long)Constants.cl<"c",13375>(), var2);
      }
   }

   static {
      b();
      long var5 = b ^ 136019982735296L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[2];
      int var12 = 0;
      String var11 = "Ð¶\u0098¥¿\u0018·Ç\\{\u0018õ\u001d^\u0098í0\u00adÚ÷~-½,þ\u001b<ÅV\u009d ;\u0083'uU¹[(/£5Êi0sÈU\u0086¨úpUy\u0017¿¹X\u009c}ã\u0099ß\u0000R";
      int var13 = "Ð¶\u0098¥¿\u0018·Ç\\{\u0018õ\u001d^\u0098í0\u00adÚ÷~-½,þ\u001b<ÅV\u009d ;\u0083'uU¹[(/£5Êi0sÈU\u0086¨úpUy\u0017¿¹X\u009c}ã\u0099ß\u0000R"
         .length();
      char var10 = 16;
      int var9 = -1;

      while (true) {
         byte[] var15 = var7.doFinal(var11.substring(++var9, var9 + var10).getBytes("ISO-8859-1"));
         String var20 = b(var15).intern();
         byte var10001 = -1;
         var14[var12++] = var20;
         if ((var9 += var10) >= var13) {
            f = var14;
            g = new String[2];
            Cipher var0;
            var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long var2 = -4946105215549061884L;
            byte[] var4 = var0.doFinal(
               new byte[]{
                  (byte)(var2 >>> 56),
                  (byte)(var2 >>> 48),
                  (byte)(var2 >>> 40),
                  (byte)(var2 >>> 32),
                  (byte)(var2 >>> 24),
                  (byte)(var2 >>> 16),
                  (byte)(var2 >>> 8),
                  (byte)var2
               }
            );
            long var23 = (var4[0] & 255L) << 56
               | (var4[1] & 255L) << 48
               | (var4[2] & 255L) << 40
               | (var4[3] & 255L) << 32
               | (var4[4] & 255L) << 24
               | (var4[5] & 255L) << 16
               | (var4[6] & 255L) << 8
               | var4[7] & 255L;
            var10001 = -1;
            l = var23;
            return;
         }

         var10 = var11.charAt(var9);
      }
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   private static String b(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = (int)Constants.ci<"c",1583>() & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            char var6 = (char)((char)(var5 & 31) << 6);
            byte var8 = var0[++var4];
            var6 = (char)(var6 | (char)(var8 & 63));
            var3[var1++] = var6;
         } else if (var4 < var2 - 2) {
            char var12 = (char)((char)(var5 & 15) << '\f');
            byte var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63) << 6);
            var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63));
            var3[var1++] = var12;
         }
      }

      return new String(var3, 0, var1);
   }

   private static String b(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & (long)Constants.cl<"c",13376>()) ^ (int)Constants.ci<"c",1584>();
      if (g[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])h.get(var3);
            if (var4 == null) {
               var4 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",7902>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",7903>()),
                  new IvParameterSpec(new byte[8])
               };
               h.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException((String)Constants.cs<"c",7904>(), var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = f[var5].getBytes((String)Constants.cs<"c",7905>());
         g[var5] = b(((Cipher)var4[0]).doFinal(var9));
      }

      return g[var5];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = b(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException(
            (String)Constants.cs<"c",7906>() + (String)Constants.cs<"c",7907>() + var1 + (String)Constants.cs<"c",7908>() + var2.toString(), var5
         );
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (p[var4] != null) {
         return var4;
      } else {
         Object var5 = o[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 23;
               case 1 -> 17;
               case 2 -> 6;
               case 3 -> 55;
               case 4 -> 60;
               case 5 -> 7;
               case 6 -> 45;
               case 7 -> 4;
               case 8 -> 58;
               case 9 -> 30;
               case 10 -> 26;
               case 11 -> 2;
               case 12 -> 43;
               case 13 -> 16;
               case 14 -> 52;
               case 15 -> 38;
               case 16 -> 42;
               case 17 -> 29;
               case 18 -> 51;
               case 19 -> 22;
               case 20 -> 62;
               case 21 -> 8;
               case 22 -> 3;
               case 23 -> 46;
               case 24 -> 47;
               case 25 -> 44;
               case 26 -> 36;
               case 27 -> 19;
               case 28 -> 61;
               case 29 -> 63;
               case 30 -> 54;
               case 31 -> 11;
               case 32 -> 25;
               case 33 -> 53;
               case 34 -> 5;
               case 35 -> 27;
               case 36 -> 37;
               case 37 -> 57;
               case 38 -> 56;
               case 39 -> 24;
               case 40 -> 31;
               case 41 -> 34;
               case 42 -> 14;
               case 43 -> 18;
               case 44 -> 10;
               case 45 -> 32;
               case 46 -> 40;
               case 47 -> 33;
               case 48 -> 0;
               case 49 -> 13;
               case 50 -> 15;
               case 51 -> 48;
               case 52 -> 41;
               case 53 -> 28;
               case 54 -> 12;
               case 55 -> 1;
               case 56 -> 49;
               case 57 -> 9;
               case 58 -> 35;
               case 59 -> 50;
               case 60 -> 39;
               case 61 -> 20;
               case 62 -> 21;
               default -> 59;
            };
            int[] var7 = new int[6];

            for (int var8 = 0; var8 < 6; var8++) {
               int var9 = 7 * (5 - var8);
               int var10 = (int)(var0 >>> var9 & 127L);
               var10 -= var6;
               if (var10 < 0) {
                  var10 += 128;
               }

               var7[var8] = var10;
            }

            char[] var13 = ((String)var5).toCharArray();

            for (int var14 = 0; var14 < var13.length; var14++) {
               int var16 = var7[var14 % var7.length];
               if (var16 == 0) {
                  break;
               }

               var13[var14] = (char)(var13[var14] ^ var16);
            }

            p[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      Object[] var10000 = o;
      o[0] = (String)Constants.cs<"c",7909>();
      var10000[1] = void.class;
      p[1] = (String)Constants.cs<"c",7910>();
      var10000[2] = (String)Constants.cs<"c",7911>();
      var10000[3] = (String)Constants.cs<"c",7912>();
      var10000[4] = (String)Constants.cs<"c",7913>();
      var10000[5] = (String)Constants.cs<"c",7914>();
      var10000[6] = (String)Constants.cs<"c",7915>();
      var10000[7] = (String)Constants.cs<"c",7916>();
      var10000[8] = (String)Constants.cs<"c",7917>();
      var10000[9] = long.class;
      p[9] = (String)Constants.cs<"c",7918>();
      var10000[10] = boolean.class;
      p[10] = (String)Constants.cs<"c",7919>();
      var10000[11] = int.class;
      p[11] = (String)Constants.cs<"c",7920>();
      var10000[12] = (String)Constants.cs<"c",7921>();
      var10000[13] = (String)Constants.cs<"c",7922>();
      var10000[14] = (String)Constants.cs<"c",7923>();
      var10000[15] = (String)Constants.cs<"c",7924>();
      var10000[16] = (String)Constants.cs<"c",7925>();
      var10000[17] = (String)Constants.cs<"c",7926>();
      var10000[18] = (String)Constants.cs<"c",7927>();
      var10000[19] = (String)Constants.cs<"c",7928>();
      var10000[20] = (String)Constants.cs<"c",7929>();
      var10000[21] = (String)Constants.cs<"c",7930>();
      var10000[22] = (String)Constants.cs<"c",7931>();
      var10000[23] = (String)Constants.cs<"c",7932>();
      var10000[24] = (String)Constants.cs<"c",7933>();
      var10000[25] = (String)Constants.cs<"c",7934>();
      var10000[26] = (String)Constants.cs<"c",7935>();
      var10000[27] = (String)Constants.cs<"c",7936>();
      var10000[28] = (String)Constants.cs<"c",7937>();
      var10000[29] = (String)Constants.cs<"c",7938>();
      var10000[30] = (String)Constants.cs<"c",7939>();
      var10000[31] = (String)Constants.cs<"c",7940>();
      var10000[32] = (String)Constants.cs<"c",7941>();
      var10000[33] = (String)Constants.cs<"c",7942>();
      var10000[34] = (String)Constants.cs<"c",7943>();
      var10000[35] = (String)Constants.cs<"c",7944>();
      var10000[36] = (String)Constants.cs<"c",7945>();
      var10000[37] = (String)Constants.cs<"c",7946>();
      var10000[38] = (String)Constants.cs<"c",7947>();
      var10000[39] = (String)Constants.cs<"c",7948>();
      var10000[40] = (String)Constants.cs<"c",7949>();
      var10000[41] = (String)Constants.cs<"c",7950>();
      var10000[42] = (String)Constants.cs<"c",7951>();
      var10000[43] = (String)Constants.cs<"c",7952>();
      var10000[44] = (String)Constants.cs<"c",7953>();
      var10000[45] = (String)Constants.cs<"c",7954>();
      var10000[46] = (String)Constants.cs<"c",7955>();
      var10000[47] = (String)Constants.cs<"c",7956>();
      var10000[48] = (String)Constants.cs<"c",7957>();
      var10000[49] = (String)Constants.cs<"c",7958>();
      var10000[50] = (String)Constants.cs<"c",7959>();
      var10000[51] = (String)Constants.cs<"c",7960>();
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = o[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(p[var4]);
            o[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = d(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = o[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = p[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               o[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     o[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",7961>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",7962>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",13377>(), 0L);
            }
         }
      }
   }

   private static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
      label33:
      for (Method var8 : var0.getDeclaredMethods()) {
         if (var8.getName().equals(var1) && var8.getReturnType() == var2) {
            Class[] var9 = var8.getParameterTypes();
            if (var9.length == var3) {
               for (int var10 = 0; var10 < var3; var10++) {
                  if (var9[var10] != var4[var10]) {
                     continue label33;
                  }
               }

               return var8;
            }
         }
      }

      return null;
   }

   private static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = d(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = o[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = p[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         int var11 = -1;
         int var12 = var9;

         do {
            var11++;
            var12++;
         } while ((var12 = var6.indexOf(8, var12)) > -1);

         int var13;
         Class[] var14 = new Class[var13 = var11 - 1];
         Class var15 = null;
         var12 = var9 + 1;

         for (int var16 = 0; var16 < var11; var16++) {
            int var17 = var6.indexOf(8, var12);
            var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = c(var23, var10, var15, var13, var14);
            if (var26 != null) {
               o[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",7963>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",13378>(), 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = d(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     o[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",7964>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",7965>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",7966>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",13379>(), 0L);
            }
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 163 && var8 != 245 && var8 != 242 && var8 != 'p') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'K') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'M') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 163) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 245) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 242) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",7967>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",7968>()))
            .append((String)Constants.cs<"c",7969>())
            .append(var15.toString());
         throw new RuntimeException(var13.toString());
      }
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException(
            (String)Constants.cs<"c",7970>() + (String)Constants.cs<"c",7971>() + var1 + (String)Constants.cs<"c",7972>() + var2.toString(), var5
         );
      }
   }
}
