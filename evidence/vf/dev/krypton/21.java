package dev.krypton;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_11909;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_437;

public abstract class 21 extends class_437 implements 6X, 9Z {
   protected static final 2l 6;
   protected static final 2l 9;
   protected static final 2l 0;
   protected static final 2l 7;
   protected static final 2l 0Z;
   protected static final 2l 0t;
   protected static final 2l 0A;
   protected static final 2l 03;
   protected static final 2l 0f;
   protected static final 2l 2;
   private static final 2l 5;
   private static final 2l 1;
   private static final 2l 4;
   private final 2l 8;
   private final String 06;
   protected int 3;
   protected int 0h;
   private static final long a = d.a(-6997822667539025526L, 5033370743344739040L, MethodHandles.lookup().lookupClass()).a(91384880823313L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map h;
   private static final Object[] i = new Object[132];
   private static final String[] j = new String[132];

   protected _1/* $VF was: 21*/(String var1, char var2, int var3, char var4) {
      long var5 = ((long)var2 << 48 | (long)var3 << 32 >>> 16 | (long)var4 << 48 >>> 48) ^ a;
      long var10001 = (var5 ^ (long)Constants.cl<"c",4246>()) & (long)Constants.cl<"c",4247>();
      int var7 = (int)(var10001 >>> 48);
      int var8 = (int)(var10001 << 16 >>> 48);
      int var9 = (int)(var10001 << 32 >>> 32);
      super(class_2561.method_43473());
      this.8 = new 2l((short)var7, (char)var8, var9);
      this.06 = var1;
   }

   protected abstract int _/* $VF was: 7*/(Object[] var1);

   protected abstract int _/* $VF was: 4*/(Object[] var1);

   protected int _/* $VF was: 9*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      return b<"u">((int)Constants.ci<"c",526>(), (long)Constants.cl<"c",4248>() ^ var2);
   }

   public String _/* $VF was: 0*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      return c<"b">(this, (long)Constants.cl<"c",4249>(), var2);
   }

   protected abstract void _/* $VF was: 9*/(Object[] var1);

   @Override
   public final void _Y/* $VF was: 0Y*/(Object[] var1) {
      int var5 = (Integer)var1[1];
      long var6 = (Long)var1[2];
      int var2 = (Integer)var1[3];
      class_332 var4 = (class_332)var1[0];
      float var3 = (Float)var1[4];
      long var8 = (var6 ^ (long)Constants.cl<"c",4250>()) & (long)Constants.cl<"c",4251>();
      long var10 = (var6 ^ (long)Constants.cl<"c",4252>()) & (long)Constants.cl<"c",4253>();
      long var12 = (var6 ^ (long)Constants.cl<"c",4254>()) & (long)Constants.cl<"c",4255>();
      long var14 = (var6 ^ (long)Constants.cl<"c",4256>()) & (long)Constants.cl<"c",4257>();
      long var16 = (var6 ^ (long)Constants.cl<"c",4258>()) & (long)Constants.cl<"c",4259>();
      long var18 = (var6 ^ (long)Constants.cl<"c",4260>()) & (long)Constants.cl<"c",4261>();
      long var20 = (var6 ^ (long)Constants.cl<"c",4262>()) & (long)Constants.cl<"c",4263>();
      long var22 = (var6 ^ (long)Constants.cl<"c",4264>()) & (long)Constants.cl<"c",4265>();
      long var24 = (var6 ^ (long)Constants.cl<"c",4266>()) & (long)Constants.cl<"c",4267>();
      long var26 = (var6 ^ (long)Constants.cl<"c",4268>()) & (long)Constants.cl<"c",4269>();
      long var28 = (var6 ^ (long)Constants.cl<"c",4270>()) & (long)Constants.cl<"c",4271>();
      long var10001 = (var6 ^ (long)Constants.cl<"c",4272>()) & (long)Constants.cl<"c",4273>();
      int var30 = (int)(var10001 >>> 32);
      int var31 = (int)(var10001 << 32 >>> 48);
      int var32 = (int)(var10001 << 48 >>> 48);
      long var33 = (var6 ^ (long)Constants.cl<"c",4274>()) & (long)Constants.cl<"c",4275>();
      long var35 = (var6 ^ (long)Constants.cl<"c",4276>()) & (long)Constants.cl<"c",4277>();
      long var37 = (var6 ^ (long)Constants.cl<"c",4278>()) & (long)Constants.cl<"c",4279>();
      long var39 = (var6 ^ (long)Constants.cl<"c",4280>()) & (long)Constants.cl<"c",4281>();
      long var41 = (var6 ^ (long)Constants.cl<"c",4282>()) & (long)Constants.cl<"c",4283>();
      long var43 = (var6 ^ (long)Constants.cl<"c",4284>()) & (long)Constants.cl<"c",4285>();
      long var45 = (var6 ^ (long)Constants.cl<"c",4286>()) & (long)Constants.cl<"c",4287>();
      long var47 = (var6 ^ (long)Constants.cl<"c",4288>()) & (long)Constants.cl<"c",4289>();
      long var49 = (var6 ^ (long)Constants.cl<"c",4290>()) & (long)Constants.cl<"c",4291>();
      long var51 = (var6 ^ (long)Constants.cl<"c",4292>()) & (long)Constants.cl<"c",4293>();
      long var53 = (var6 ^ (long)Constants.cl<"c",4294>()) & (long)Constants.cl<"c",4295>();
      long var55 = (var6 ^ (long)Constants.cl<"c",4296>()) & (long)Constants.cl<"c",4297>();
      long var57 = (var6 ^ (long)Constants.cl<"c",4298>()) & (long)Constants.cl<"c",4299>();
      long var59 = (var6 ^ (long)Constants.cl<"c",4300>()) & (long)Constants.cl<"c",4301>();
      long var61 = (var6 ^ (long)Constants.cl<"c",4302>()) & (long)Constants.cl<"c",4303>();
      long var63 = (var6 ^ (long)Constants.cl<"c",4304>()) & (long)Constants.cl<"c",4305>();
      long var65 = (var6 ^ (long)Constants.cl<"c",4306>()) & (long)Constants.cl<"c",4307>();
      3h var68 = c<"Y">((long)Constants.cl<"c",4308>(), var6);
      int var10000 = 1Z.0();
      c<"å">(var68, new Object[]{var24, var4}, (long)Constants.cl<"c",4309>(), var6);
      double var10003 = var5;
      short var10004 = (short)var31;
      Object[] var10007 = new Object[]{null, null, null, Integer.valueOf((char)var32)};
      var10007[2] = Integer.valueOf(var10004);
      var10007[1] = var10003;
      var10007[0] = var30;
      var5 = c<"å">(this, var10007, (long)Constants.cl<"c",4310>(), var6);
      var10003 = var2;
      var10004 = (short)var31;
      var10007 = new Object[]{null, null, null, Integer.valueOf((char)var32)};
      var10007[2] = Integer.valueOf(var10004);
      var10007[1] = var10003;
      var10007[0] = var30;
      var2 = c<"å">(this, var10007, (long)Constants.cl<"c",4311>(), var6);
      int var67 = var10000;
      int var69 = c<"å">(c<"å">(c<"Y">((long)Constants.cl<"c",4312>(), var6), (long)Constants.cl<"c",4313>(), var6), (long)Constants.cl<"c",4314>(), var6);
      int var70 = c<"å">(c<"å">(c<"Y">((long)Constants.cl<"c",4315>(), var6), (long)Constants.cl<"c",4316>(), var6), (long)Constants.cl<"c",4317>(), var6);

      double var10002;
      2l var10005;
      label29: {
         try {
            var87 = var68;
            var93 = (double)Constants.cd<"c",197>();
            var10002 = (double)Constants.cd<"c",198>();
            var10003 = var69;
            var108 = var70;
            if (c<"å">(c<"Y">((long)Constants.cl<"c",4318>(), var6), var14, (long)Constants.cl<"c",4319>(), var6)) {
               var10005 = c<"Y">((long)Constants.cl<"c",4320>(), var6);
               break label29;
            }
         } catch (2Q var84) {
            throw a(var84);
         }

         var10005 = c<"Y">((long)Constants.cl<"c",4321>(), var6);
      }

      Object[] var10008 = new Object[]{null, null, null, null, var10005, var59};
      var10008[3] = var108;
      var10008[2] = var10003;
      var10008[1] = var10002;
      var10008[0] = var93;
      c<"å">(var87, var10008, (long)Constants.cl<"c",4322>(), var6);
      var10000 = (int)Constants.ci<"c",527>();
      int var71 = c<"å">(this, new Object[0], (long)Constants.cl<"c",4323>(), var6);
      var10001 = (long)Constants.cl<"c",4324>() ^ var6;
      int var72 = c<"å">(this, new Object[0], (long)Constants.cl<"c",4325>(), var6);
      c<"µ">(this, (var69 - var71) / 2, (long)Constants.cl<"c",4326>(), var6);
      c<"µ">(this, (var70 - var72) / 2, (long)Constants.cl<"c",4327>(), var6);
      int var73 = c<"å">(this, new Object[]{var35}, (long)Constants.cl<"c",4328>(), var6);
      var10003 = c<"b">(this, (long)Constants.cl<"c",4329>(), var6);
      double var109 = c<"b">(this, (long)Constants.cl<"c",4330>(), var6);
      double var115 = c<"b">(this, (long)Constants.cl<"c",4331>(), var6) + var71;
      double var10006 = c<"b">(this, (long)Constants.cl<"c",4332>(), var6) + var72;
      double var121 = (double)Constants.cd<"c",199>();
      Object[] var10012 = new Object[]{
         null, null, null, null, null, null, c<"Ê">(new Object[]{var49}, (long)Constants.cl<"c",4333>(), var6), (double)Constants.cd<"c",200>()
      };
      var10012[5] = var61;
      var10012[4] = var121;
      var10012[3] = var10006;
      var10012[2] = var115;
      var10012[1] = var109;
      var10012[0] = var10003;
      c<"å">(var68, var10012, (long)Constants.cl<"c",4334>(), var6);
      2l var110 = c<"Y">((long)Constants.cl<"c",4335>(), var6);
      double var116 = c<"b">(this, (long)Constants.cl<"c",4336>(), var6);
      var10006 = c<"b">(this, (long)Constants.cl<"c",4337>(), var6);
      double var122 = c<"b">(this, (long)Constants.cl<"c",4338>(), var6) + var71;
      double var126 = c<"b">(this, (long)Constants.cl<"c",4339>(), var6) + var73;
      double var10009 = (double)Constants.cd<"c",201>();
      double var10010 = (double)Constants.cd<"c",202>();
      double var10011 = (double)Constants.cd<"c",203>();
      Object[] var10014 = new Object[]{null, null, null, null, null, null, null, null, null, (double)Constants.cd<"c",204>()};
      var10014[8] = var10011;
      var10014[7] = var10010;
      var10014[6] = var10009;
      var10014[5] = var126;
      var10014[4] = var122;
      var10014[3] = var10006;
      var10014[2] = var116;
      var10014[1] = var110;
      var10014[0] = var8;
      c<"å">(var68, var10014, (long)Constants.cl<"c",4340>(), var6);
      var10000 = b<"u">(var10000, var10001);
      Object[] var111 = new Object[]{null, null, 1};
      var111[1] = var26;
      var111[0] = var10000;
      2l var74 = c<"Ê">(var111, (long)Constants.cl<"c",4341>(), var6);
      2l var90 = c<"å">(c<"b">(this, (long)Constants.cl<"c",4342>(), var6), new Object[]{var74, var47}, (long)Constants.cl<"c",4343>(), var6);
      Object[] var112 = new Object[]{null, 0};
      var112[0] = var20;
      c<"å">(var90, var112, (long)Constants.cl<"c",4344>(), var6);
      int var75 = c<"b">(this, (long)Constants.cl<"c",4345>(), var6) + var71 / 2;
      int var76 = c<"b">(this, (long)Constants.cl<"c",4346>(), var6) + var73;
      2z var91 = c<"Y">((long)Constants.cl<"c",4347>(), var6);
      double var95 = c<"b">(this, (long)Constants.cl<"c",4348>(), var6);
      var10003 = var76;
      double var113 = var75 - c<"b">(this, (long)Constants.cl<"c",4349>(), var6);
      Object[] var130 = new Object[]{
         null,
         null,
         null,
         null,
         (double)Constants.cd<"c",205>(),
         c<"b">(this, (long)Constants.cl<"c",4350>(), var6),
         var74,
         var74,
         c<"b">(this, (long)Constants.cl<"c",4351>(), var6)
      };
      var130[3] = var113;
      var130[2] = var10003;
      var130[1] = var43;
      var130[0] = var95;
      c<"å">(var91, var130, (long)Constants.cl<"c",4352>(), var6);
      2z var92 = c<"Y">((long)Constants.cl<"c",4353>(), var6);
      double var96 = var75;
      var10003 = var76;
      double var114 = c<"b">(this, (long)Constants.cl<"c",4354>(), var6) + var71 - var75;
      Object[] var131 = new Object[]{
         null,
         null,
         null,
         null,
         (double)Constants.cd<"c",206>(),
         var74,
         c<"b">(this, (long)Constants.cl<"c",4355>(), var6),
         c<"b">(this, (long)Constants.cl<"c",4356>(), var6),
         var74
      };
      var131[3] = var114;
      var131[2] = var10003;
      var131[1] = var43;
      var131[0] = var96;
      c<"å">(var92, var131, (long)Constants.cl<"c",4357>(), var6);
      c<"å">(c<"Y">((long)Constants.cl<"c",4358>(), var6), new Object[]{var33}, (long)Constants.cl<"c",4359>(), var6);
      c<"å">(c<"Ê">(new Object[]{var57}, (long)Constants.cl<"c",4360>(), var6), new Object[]{var28}, (long)Constants.cl<"c",4361>(), var6);
      c<"Ê">(new Object[]{var10}, (long)Constants.cl<"c",4362>(), var6);
      c<"å">(c<"Ê">(new Object[]{var57}, (long)Constants.cl<"c",4363>(), var6), new Object[]{var41}, (long)Constants.cl<"c",4364>(), var6);
      c<"å">(c<"Y">((long)Constants.cl<"c",4365>(), var6), new Object[]{var45}, (long)Constants.cl<"c",4366>(), var6);
      Object[] var117 = new Object[]{
         null, c<"å">(this, new Object[]{var53}, (long)Constants.cl<"c",4367>(), var6), (double)(var71 - b<"u">(157, (long)Constants.cl<"c",4368>() ^ var6))
      };
      var117[0] = var51;
      String var77 = c<"å">(var68, var117, (long)Constants.cl<"c",4369>(), var6);
      double var78 = c<"å">(var68, new Object[]{var12, var77}, (long)Constants.cl<"c",4370>(), var6);
      var10002 = c<"b">(this, (long)Constants.cl<"c",4371>(), var6) + var71 / 2 - var78 / (double)Constants.cd<"c",207>();
      var10003 = c<"b">(this, (long)Constants.cl<"c",4372>(), var6)
         + (var73 - c<"å">(var68, new Object[]{var37}, (long)Constants.cl<"c",4373>(), var6)) / (double)Constants.cd<"c",208>();
      var10007 = new Object[]{null, null, null, var39, c<"Y">((long)Constants.cl<"c",4374>(), var6)};
      var10007[2] = var10003;
      var10007[1] = var10002;
      var10007[0] = var77;
      c<"å">(var68, var10007, (long)Constants.cl<"c",4375>(), var6);
      int var80 = c<"å">(this, new Object[]{var16}, (long)Constants.cl<"c",4376>(), var6);
      int var98 = c<"å">(this, new Object[]{var65}, (long)Constants.cl<"c",4377>(), var6);
      int var106 = c<"å">(this, new Object[]{var63}, (long)Constants.cl<"c",4378>(), var6);
      var10006 = var5;
      double var124 = var2;
      int var127 = c<"å">(this, new Object[]{var65}, (long)Constants.cl<"c",4379>(), var6);
      int var128 = c<"å">(this, new Object[]{var63}, (long)Constants.cl<"c",4380>(), var6);
      var10014 = new Object[]{null, null, null, null, null, null, var80};
      var10014[5] = var80;
      var10014[4] = var18;
      var10014[3] = var128;
      var10014[2] = var127;
      var10014[1] = var124;
      var10014[0] = var10006;
      var10007 = new Object[]{null, null, null, null, null, c<"å">(this, var10014, (long)Constants.cl<"c",4381>(), var6)};
      var10007[4] = var80;
      var10007[3] = var106;
      var10007[2] = var98;
      var10007[1] = var22;
      var10007[0] = var68;
      c<"Ê">(var10007, (long)Constants.cl<"c",4382>(), var6);
      int var81 = c<"b">(this, (long)Constants.cl<"c",4383>(), var6) + var73 + 1;
      int var82 = var72 - var73 - 1;

      try {
         int var99 = c<"b">(this, (long)Constants.cl<"c",4384>(), var6);
         Object[] var129 = new Object[]{null, null, null, null, null, null, null, var3};
         var129[6] = var2;
         var129[5] = var5;
         var129[4] = var82;
         var129[3] = var71;
         var129[2] = var81;
         var129[1] = var99;
         var129[0] = var68;
         c<"å">(this, var129, (long)Constants.cl<"c",4385>(), var6);
         if (var6 < (long)Constants.cl<"c",4386>()) {
            c<"å">(var68, new Object[]{var55}, (long)Constants.cl<"c",4387>(), var6);
            if (var67 != 0) {
               dev.krypton.0Z.7(new String[3]);
            }
         }
      } catch (2Q var83) {
         throw a(var83);
      }
   }

   private int _/* $VF was: 2*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = (var2 ^ (long)Constants.cl<"c",4388>()) & (long)Constants.cl<"c",4389>();
      return c<"Ê">(
         b<"u">((int)Constants.ci<"c",528>(), (long)Constants.cl<"c",4390>() ^ var2),
         c<"å">(this, new Object[]{var4}, (long)Constants.cl<"c",4391>(), var2) - b<"u">((int)Constants.ci<"c",529>(), (long)Constants.cl<"c",4392>() ^ var2),
         (long)Constants.cl<"c",4393>(),
         var2
      );
   }

   private int _/* $VF was: 0*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = (var2 ^ (long)Constants.cl<"c",4394>()) & (long)Constants.cl<"c",4395>();
      return c<"b">(this, (long)Constants.cl<"c",4396>(), var2)
         + c<"å">(this, new Object[0], (long)Constants.cl<"c",4397>(), var2)
         - c<"å">(this, new Object[]{var4}, (long)Constants.cl<"c",4398>(), var2)
         - b<"u">((int)Constants.ci<"c",530>(), (long)Constants.cl<"c",4399>() ^ var2);
   }

   private int _/* $VF was: 8*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = (var2 ^ (long)Constants.cl<"c",4400>()) & (long)Constants.cl<"c",4401>();
      long var6 = (var2 ^ (long)Constants.cl<"c",4402>()) & (long)Constants.cl<"c",4403>();
      return c<"b">(this, (long)Constants.cl<"c",4404>(), var2)
         + (c<"å">(this, new Object[]{var4}, (long)Constants.cl<"c",4405>(), var2) - c<"å">(this, new Object[]{var6}, (long)Constants.cl<"c",4406>(), var2))
            / 2;
   }

   protected void _/* $VF was: 0*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      c<"å">(
         c<"Y">((long)Constants.cl<"c",4407>(), var2),
         c<"b">(c<"Y">((long)Constants.cl<"c",4408>(), var2), (long)Constants.cl<"c",4409>(), var2),
         (long)Constants.cl<"c",4410>(),
         var2
      );
   }

   public boolean method_25402(class_11909 param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/21.a J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4411 ]
      // 006: lxor
      // 007: lstore 3
      // 008: lload 3
      // 009: dup2
      // 00a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4412 ]
      // 00d: lxor
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4413 ]
      // 011: land
      // 012: dup2
      // 013: bipush 32
      // 015: lushr
      // 016: l2i
      // 017: istore 5
      // 019: dup2
      // 01a: bipush 32
      // 01c: lshl
      // 01d: bipush 48
      // 01f: lushr
      // 020: l2i
      // 021: istore 6
      // 023: dup2
      // 024: bipush 48
      // 026: lshl
      // 027: bipush 48
      // 029: lushr
      // 02a: l2i
      // 02b: istore 7
      // 02d: pop2
      // 02e: dup2
      // 02f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4414 ]
      // 032: lxor
      // 033: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4415 ]
      // 036: land
      // 037: lstore 8
      // 039: dup2
      // 03a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4416 ]
      // 03d: lxor
      // 03e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4417 ]
      // 041: land
      // 042: lstore 10
      // 044: dup2
      // 045: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4418 ]
      // 048: lxor
      // 049: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4419 ]
      // 04c: land
      // 04d: lstore 12
      // 04f: dup2
      // 050: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4420 ]
      // 053: lxor
      // 054: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4421 ]
      // 057: land
      // 058: lstore 14
      // 05a: dup2
      // 05b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4422 ]
      // 05e: lxor
      // 05f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4423 ]
      // 062: land
      // 063: lstore 16
      // 065: pop2
      // 066: invokestatic dev/krypton/1Z.0 ()I
      // 069: istore 18
      // 06b: aload 0
      // 06c: lload 8
      // 06e: bipush 1
      // 06f: anewarray 257
      // 072: dup_x2
      // 073: dup_x2
      // 074: pop
      // 075: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 078: bipush 0
      // 079: swap
      // 07a: aastore
      // 07b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4424 ]
      // 07e: lload 3
      // 07f: invokedynamic å (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/21.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: istore 19
      // 086: aload 0
      // 087: iload 18
      // 089: ifne 1c0
      // 08c: aload 0
      // 08d: aload 1
      // 08e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4425 ]
      // 091: lload 3
      // 092: invokedynamic å (Ljava/lang/Object;JJ)D bsm=dev/krypton/21.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: iload 5
      // 099: dup_x2
      // 09a: pop
      // 09b: iload 6
      // 09d: i2s
      // 09e: iload 7
      // 0a0: i2c
      // 0a1: bipush 4
      // 0a2: anewarray 257
      // 0a5: dup_x1
      // 0a6: swap
      // 0a7: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0aa: bipush 3
      // 0ab: swap
      // 0ac: aastore
      // 0ad: dup_x1
      // 0ae: swap
      // 0af: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0b2: bipush 2
      // 0b3: swap
      // 0b4: aastore
      // 0b5: dup_x2
      // 0b6: dup_x2
      // 0b7: pop
      // 0b8: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0bb: bipush 1
      // 0bc: swap
      // 0bd: aastore
      // 0be: dup_x1
      // 0bf: swap
      // 0c0: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0c3: bipush 0
      // 0c4: swap
      // 0c5: aastore
      // 0c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4426 ]
      // 0c9: lload 3
      // 0ca: invokedynamic å (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/21.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: i2d
      // 0d0: aload 0
      // 0d1: aload 1
      // 0d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4427 ]
      // 0d5: lload 3
      // 0d6: invokedynamic å (Ljava/lang/Object;JJ)D bsm=dev/krypton/21.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: iload 5
      // 0dd: dup_x2
      // 0de: pop
      // 0df: iload 6
      // 0e1: i2s
      // 0e2: iload 7
      // 0e4: i2c
      // 0e5: bipush 4
      // 0e6: anewarray 257
      // 0e9: dup_x1
      // 0ea: swap
      // 0eb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0ee: bipush 3
      // 0ef: swap
      // 0f0: aastore
      // 0f1: dup_x1
      // 0f2: swap
      // 0f3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0f6: bipush 2
      // 0f7: swap
      // 0f8: aastore
      // 0f9: dup_x2
      // 0fa: dup_x2
      // 0fb: pop
      // 0fc: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0ff: bipush 1
      // 100: swap
      // 101: aastore
      // 102: dup_x1
      // 103: swap
      // 104: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 107: bipush 0
      // 108: swap
      // 109: aastore
      // 10a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4428 ]
      // 10d: lload 3
      // 10e: invokedynamic å (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/21.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: i2d
      // 114: aload 0
      // 115: lload 16
      // 117: bipush 1
      // 118: anewarray 257
      // 11b: dup_x2
      // 11c: dup_x2
      // 11d: pop
      // 11e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 121: bipush 0
      // 122: swap
      // 123: aastore
      // 124: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4429 ]
      // 127: lload 3
      // 128: invokedynamic å (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/21.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: aload 0
      // 12e: lload 10
      // 130: bipush 1
      // 131: anewarray 257
      // 134: dup_x2
      // 135: dup_x2
      // 136: pop
      // 137: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 13a: bipush 0
      // 13b: swap
      // 13c: aastore
      // 13d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4430 ]
      // 140: lload 3
      // 141: invokedynamic å (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/21.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 146: lload 12
      // 148: iload 19
      // 14a: iload 19
      // 14c: bipush 7
      // 14e: anewarray 257
      // 151: dup_x1
      // 152: swap
      // 153: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 156: bipush 6
      // 158: swap
      // 159: aastore
      // 15a: dup_x1
      // 15b: swap
      // 15c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 15f: bipush 5
      // 160: swap
      // 161: aastore
      // 162: dup_x2
      // 163: dup_x2
      // 164: pop
      // 165: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 168: bipush 4
      // 169: swap
      // 16a: aastore
      // 16b: dup_x1
      // 16c: swap
      // 16d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 170: bipush 3
      // 171: swap
      // 172: aastore
      // 173: dup_x1
      // 174: swap
      // 175: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 178: bipush 2
      // 179: swap
      // 17a: aastore
      // 17b: dup_x2
      // 17c: dup_x2
      // 17d: pop
      // 17e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 181: bipush 1
      // 182: swap
      // 183: aastore
      // 184: dup_x2
      // 185: dup_x2
      // 186: pop
      // 187: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 18a: bipush 0
      // 18b: swap
      // 18c: aastore
      // 18d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4431 ]
      // 190: lload 3
      // 191: invokedynamic å (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/21.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 196: ifeq 1bf
      // 199: goto 1a0
      // 19c: invokestatic dev/krypton/21.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 19f: athrow
      // 1a0: aload 0
      // 1a1: lload 14
      // 1a3: bipush 1
      // 1a4: anewarray 257
      // 1a7: dup_x2
      // 1a8: dup_x2
      // 1a9: pop
      // 1aa: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1ad: bipush 0
      // 1ae: swap
      // 1af: aastore
      // 1b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4432 ]
      // 1b3: lload 3
      // 1b4: invokedynamic å (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/21.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b9: bipush 1
      // 1ba: ireturn
      // 1bb: invokestatic dev/krypton/21.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1be: athrow
      // 1bf: aload 0
      // 1c0: aload 1
      // 1c1: iload 2
      // 1c2: invokespecial net/minecraft/class_437.method_25402 (Lnet/minecraft/class_11909;Z)Z
      // 1c5: ireturn
   }

   protected int _/* $VF was: 3*/(Object[] var1) {
      int var6 = (Integer)var1[0];
      int var3 = (Integer)var1[2];
      double var4 = (Double)var1[1];
      int var2 = (Integer)var1[3];
      long var7 = ((long)var6 << 32 | (long)var3 << 48 >>> 32 | (long)var2 << 48 >>> 48) ^ a;
      return (int)(
         var4 * c<"å">(c<"å">(c<"Y">((long)Constants.cl<"c",4433>(), var7), (long)Constants.cl<"c",4434>(), var7), (long)Constants.cl<"c",4435>(), var7)
      );
   }

   protected boolean _/* $VF was: 5*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Double
      // 07: invokevirtual java/lang/Double.doubleValue ()D
      // 0a: dstore 3
      // 0b: dup
      // 0c: bipush 5
      // 0d: aaload
      // 0e: checkcast java/lang/Integer
      // 11: invokevirtual java/lang/Integer.intValue ()I
      // 14: istore 8
      // 16: dup
      // 17: bipush 4
      // 18: aaload
      // 19: checkcast java/lang/Long
      // 1c: invokevirtual java/lang/Long.longValue ()J
      // 1f: lstore 9
      // 21: dup
      // 22: bipush 1
      // 23: aaload
      // 24: checkcast java/lang/Double
      // 27: invokevirtual java/lang/Double.doubleValue ()D
      // 2a: dstore 5
      // 2c: dup
      // 2d: bipush 3
      // 2e: aaload
      // 2f: checkcast java/lang/Integer
      // 32: invokevirtual java/lang/Integer.intValue ()I
      // 35: istore 11
      // 37: dup
      // 38: bipush 6
      // 3a: aaload
      // 3b: checkcast java/lang/Integer
      // 3e: invokevirtual java/lang/Integer.intValue ()I
      // 41: istore 2
      // 42: dup
      // 43: bipush 2
      // 44: aaload
      // 45: checkcast java/lang/Integer
      // 48: invokevirtual java/lang/Integer.intValue ()I
      // 4b: istore 7
      // 4d: pop
      // 4e: getstatic dev/krypton/21.a J
      // 51: lload 9
      // 53: lxor
      // 54: lstore 9
      // 56: invokestatic dev/krypton/1Z.0 ()I
      // 59: istore 12
      // 5b: dload 3
      // 5c: iload 7
      // 5e: i2d
      // 5f: iload 12
      // 61: ifne 7d
      // 64: dcmpl
      // 65: iflt d4
      // 68: goto 6f
      // 6b: invokestatic dev/krypton/21.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 6e: athrow
      // 6f: dload 3
      // 70: iload 7
      // 72: iload 8
      // 74: iadd
      // 75: i2d
      // 76: goto 7d
      // 79: invokestatic dev/krypton/21.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7c: athrow
      // 7d: iload 12
      // 7f: ifne ae
      // 82: dcmpg
      // 83: ifgt d4
      // 86: goto 8d
      // 89: invokestatic dev/krypton/21.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 8c: athrow
      // 8d: dload 5
      // 8f: lload 9
      // 91: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4436 ]
      // 94: lcmp
      // 95: ifgt bb
      // 98: iload 12
      // 9a: ifne bb
      // 9d: goto a4
      // a0: invokestatic dev/krypton/21.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // a3: athrow
      // a4: iload 11
      // a6: i2d
      // a7: goto ae
      // aa: invokestatic dev/krypton/21.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // ad: athrow
      // ae: dcmpl
      // af: iflt d4
      // b2: dload 5
      // b4: goto bb
      // b7: invokestatic dev/krypton/21.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // ba: athrow
      // bb: iload 11
      // bd: iload 2
      // be: iadd
      // bf: i2d
      // c0: dcmpg
      // c1: iload 12
      // c3: ifne d1
      // c6: ifgt d4
      // c9: goto d0
      // cc: invokestatic dev/krypton/21.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // cf: athrow
      // d0: bipush 1
      // d1: goto d5
      // d4: bipush 0
      // d5: ireturn
   }

   protected void _/* $VF was: 8*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 4
      // 003: aaload
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 10
      // 00c: dup
      // 00d: bipush 2
      // 00e: aaload
      // 00f: checkcast dev/krypton/2l
      // 012: astore 6
      // 014: dup
      // 015: bipush 3
      // 016: aaload
      // 017: checkcast java/lang/Long
      // 01a: invokevirtual java/lang/Long.longValue ()J
      // 01d: lstore 8
      // 01f: dup
      // 020: bipush 7
      // 022: aaload
      // 023: checkcast java/lang/Integer
      // 026: invokevirtual java/lang/Integer.intValue ()I
      // 029: istore 4
      // 02b: dup
      // 02c: bipush 6
      // 02e: aaload
      // 02f: checkcast java/lang/Integer
      // 032: invokevirtual java/lang/Integer.intValue ()I
      // 035: istore 2
      // 036: dup
      // 037: bipush 1
      // 038: aaload
      // 039: checkcast java/lang/String
      // 03c: astore 7
      // 03e: dup
      // 03f: bipush 0
      // 040: aaload
      // 041: checkcast dev/krypton/3h
      // 044: astore 5
      // 046: dup
      // 047: bipush 5
      // 048: aaload
      // 049: checkcast java/lang/Integer
      // 04c: invokevirtual java/lang/Integer.intValue ()I
      // 04f: istore 3
      // 050: pop
      // 051: getstatic dev/krypton/21.a J
      // 054: lload 8
      // 056: lxor
      // 057: lstore 8
      // 059: lload 8
      // 05b: dup2
      // 05c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4437 ]
      // 05f: lxor
      // 060: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4438 ]
      // 063: land
      // 064: dup2
      // 065: bipush 48
      // 067: lushr
      // 068: l2i
      // 069: istore 11
      // 06b: dup2
      // 06c: bipush 16
      // 06e: lshl
      // 06f: bipush 32
      // 071: lushr
      // 072: l2i
      // 073: istore 12
      // 075: dup2
      // 076: bipush 48
      // 078: lshl
      // 079: bipush 48
      // 07b: lushr
      // 07c: l2i
      // 07d: istore 13
      // 07f: pop2
      // 080: dup2
      // 081: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4439 ]
      // 084: lxor
      // 085: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4440 ]
      // 088: land
      // 089: lstore 14
      // 08b: dup2
      // 08c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4441 ]
      // 08f: lxor
      // 090: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4442 ]
      // 093: land
      // 094: lstore 16
      // 096: dup2
      // 097: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4443 ]
      // 09a: lxor
      // 09b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4444 ]
      // 09e: land
      // 09f: lstore 18
      // 0a1: dup2
      // 0a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4445 ]
      // 0a5: lxor
      // 0a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4446 ]
      // 0a9: land
      // 0aa: lstore 20
      // 0ac: dup2
      // 0ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4447 ]
      // 0b0: lxor
      // 0b1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4448 ]
      // 0b4: land
      // 0b5: lstore 22
      // 0b7: dup2
      // 0b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4449 ]
      // 0bb: lxor
      // 0bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4450 ]
      // 0bf: land
      // 0c0: lstore 24
      // 0c2: pop2
      // 0c3: invokestatic dev/krypton/1Z.5 ()I
      // 0c6: istore 26
      // 0c8: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 531 ]
      // 0cb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4451 ]
      // 0ce: lload 8
      // 0d0: lxor
      // 0d1: invokedynamic q (IJ)Ljava/lang/String; bsm=dev/krypton/21.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: iload 26
      // 0d8: ifeq 12e
      // 0db: aload 7
      // 0dd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4452 ]
      // 0e0: lload 8
      // 0e2: invokedynamic å (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/21.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: lload 8
      // 0e9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4453 ]
      // 0ec: lcmp
      // 0ed: ifge 123
      // 0f0: ifeq 120
      // 0f3: goto 0fa
      // 0f6: invokestatic dev/krypton/21.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0f9: athrow
      // 0fa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4454 ]
      // 0fd: lload 8
      // 0ff: invokedynamic Y (JJ)Ldev/krypton/2l; bsm=dev/krypton/21.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: astore 27
      // 106: iload 26
      // 108: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4455 ]
      // 10b: lload 8
      // 10d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4456 ]
      // 110: lload 8
      // 112: lcmp
      // 113: ifle 128
      // 116: invokedynamic Y (JJ)Ldev/krypton/2l; bsm=dev/krypton/21.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: astore 28
      // 11d: ifne 278
      // 120: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 532 ]
      // 123: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4457 ]
      // 126: lload 8
      // 128: lxor
      // 129: invokedynamic q (IJ)Ljava/lang/String; bsm=dev/krypton/21.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: aload 7
      // 130: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4458 ]
      // 133: lload 8
      // 135: invokedynamic å (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/21.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13a: iload 26
      // 13c: ifeq 1c1
      // 13f: ifeq 16f
      // 142: goto 149
      // 145: invokestatic dev/krypton/21.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 148: athrow
      // 149: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4459 ]
      // 14c: lload 8
      // 14e: invokedynamic Y (JJ)Ldev/krypton/2l; bsm=dev/krypton/21.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 153: astore 27
      // 155: lload 8
      // 157: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4460 ]
      // 15a: lcmp
      // 15b: ifge 16f
      // 15e: iload 26
      // 160: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4461 ]
      // 163: lload 8
      // 165: invokedynamic Y (JJ)Ldev/krypton/2l; bsm=dev/krypton/21.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16a: astore 28
      // 16c: ifne 278
      // 16f: aload 0
      // 170: aload 6
      // 172: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4462 ]
      // 175: lload 8
      // 177: lcmp
      // 178: iflt 200
      // 17b: iload 26
      // 17d: ifeq 200
      // 180: goto 187
      // 183: invokestatic dev/krypton/21.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 186: athrow
      // 187: iload 11
      // 189: i2c
      // 18a: iload 12
      // 18c: iload 13
      // 18e: i2c
      // 18f: bipush 4
      // 190: anewarray 257
      // 193: dup_x1
      // 194: swap
      // 195: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 198: bipush 3
      // 199: swap
      // 19a: aastore
      // 19b: dup_x1
      // 19c: swap
      // 19d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1a0: bipush 2
      // 1a1: swap
      // 1a2: aastore
      // 1a3: dup_x1
      // 1a4: swap
      // 1a5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1a8: bipush 1
      // 1a9: swap
      // 1aa: aastore
      // 1ab: dup_x1
      // 1ac: swap
      // 1ad: bipush 0
      // 1ae: swap
      // 1af: aastore
      // 1b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4463 ]
      // 1b3: lload 8
      // 1b5: invokedynamic å (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/21.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ba: goto 1c1
      // 1bd: invokestatic dev/krypton/21.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1c0: athrow
      // 1c1: ifeq 1ea
      // 1c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4464 ]
      // 1c7: lload 8
      // 1c9: invokedynamic Y (JJ)Ldev/krypton/2l; bsm=dev/krypton/21.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ce: astore 27
      // 1d0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4465 ]
      // 1d3: lload 8
      // 1d5: lcmp
      // 1d6: iflt 1ea
      // 1d9: iload 26
      // 1db: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4466 ]
      // 1de: lload 8
      // 1e0: invokedynamic Y (JJ)Ldev/krypton/2l; bsm=dev/krypton/21.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e5: astore 28
      // 1e7: ifne 278
      // 1ea: aload 0
      // 1eb: iload 26
      // 1ed: ifeq 22b
      // 1f0: goto 1f7
      // 1f3: invokestatic dev/krypton/21.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1f6: athrow
      // 1f7: aload 6
      // 1f9: goto 200
      // 1fc: invokestatic dev/krypton/21.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1ff: athrow
      // 200: lload 18
      // 202: dup2_x1
      // 203: pop2
      // 204: bipush 2
      // 205: anewarray 257
      // 208: dup_x1
      // 209: swap
      // 20a: bipush 1
      // 20b: swap
      // 20c: aastore
      // 20d: dup_x2
      // 20e: dup_x2
      // 20f: pop
      // 210: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 213: bipush 0
      // 214: swap
      // 215: aastore
      // 216: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4467 ]
      // 219: lload 8
      // 21b: invokedynamic å (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/21.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 220: ifeq 260
      // 223: aload 0
      // 224: goto 22b
      // 227: invokestatic dev/krypton/21.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 22a: athrow
      // 22b: lload 22
      // 22d: bipush 1
      // 22e: anewarray 257
      // 231: dup_x2
      // 232: dup_x2
      // 233: pop
      // 234: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 237: bipush 0
      // 238: swap
      // 239: aastore
      // 23a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4468 ]
      // 23d: lload 8
      // 23f: invokedynamic å (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/21.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 244: lload 8
      // 246: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4469 ]
      // 249: lcmp
      // 24a: ifge 26a
      // 24d: astore 27
      // 24f: iload 26
      // 251: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4470 ]
      // 254: lload 8
      // 256: invokedynamic Y (JJ)Ldev/krypton/2l; bsm=dev/krypton/21.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25b: astore 28
      // 25d: ifne 278
      // 260: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4471 ]
      // 263: lload 8
      // 265: invokedynamic Y (JJ)Ldev/krypton/2l; bsm=dev/krypton/21.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26a: astore 27
      // 26c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4472 ]
      // 26f: lload 8
      // 271: invokedynamic Y (JJ)Ldev/krypton/2l; bsm=dev/krypton/21.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 276: astore 28
      // 278: aload 0
      // 279: lload 24
      // 27b: aload 5
      // 27d: aload 28
      // 27f: iload 10
      // 281: iload 3
      // 282: iload 2
      // 283: iload 4
      // 285: bipush 5
      // 286: bipush 8
      // 288: anewarray 257
      // 28b: dup_x1
      // 28c: swap
      // 28d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 290: bipush 7
      // 292: swap
      // 293: aastore
      // 294: dup_x1
      // 295: swap
      // 296: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 299: bipush 6
      // 29b: swap
      // 29c: aastore
      // 29d: dup_x1
      // 29e: swap
      // 29f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2a2: bipush 5
      // 2a3: swap
      // 2a4: aastore
      // 2a5: dup_x1
      // 2a6: swap
      // 2a7: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2aa: bipush 4
      // 2ab: swap
      // 2ac: aastore
      // 2ad: dup_x1
      // 2ae: swap
      // 2af: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2b2: bipush 3
      // 2b3: swap
      // 2b4: aastore
      // 2b5: dup_x1
      // 2b6: swap
      // 2b7: bipush 2
      // 2b8: swap
      // 2b9: aastore
      // 2ba: dup_x1
      // 2bb: swap
      // 2bc: bipush 1
      // 2bd: swap
      // 2be: aastore
      // 2bf: dup_x2
      // 2c0: dup_x2
      // 2c1: pop
      // 2c2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2c5: bipush 0
      // 2c6: swap
      // 2c7: aastore
      // 2c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4473 ]
      // 2cb: lload 8
      // 2cd: invokedynamic å (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/21.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d2: aload 5
      // 2d4: lload 20
      // 2d6: aload 7
      // 2d8: bipush 2
      // 2d9: anewarray 257
      // 2dc: dup_x1
      // 2dd: swap
      // 2de: bipush 1
      // 2df: swap
      // 2e0: aastore
      // 2e1: dup_x2
      // 2e2: dup_x2
      // 2e3: pop
      // 2e4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2e7: bipush 0
      // 2e8: swap
      // 2e9: aastore
      // 2ea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4474 ]
      // 2ed: lload 8
      // 2ef: invokedynamic å (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/21.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f4: dstore 29
      // 2f6: aload 5
      // 2f8: aload 7
      // 2fa: iload 10
      // 2fc: i2d
      // 2fd: iload 2
      // 2fe: i2d
      // 2ff: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 209 ]
      // 302: ddiv
      // 303: dadd
      // 304: dload 29
      // 306: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 210 ]
      // 309: ddiv
      // 30a: dsub
      // 30b: iload 3
      // 30c: i2d
      // 30d: iload 4
      // 30f: i2d
      // 310: aload 5
      // 312: lload 14
      // 314: bipush 1
      // 315: anewarray 257
      // 318: dup_x2
      // 319: dup_x2
      // 31a: pop
      // 31b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 31e: bipush 0
      // 31f: swap
      // 320: aastore
      // 321: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4475 ]
      // 324: lload 8
      // 326: invokedynamic å (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/21.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32b: dsub
      // 32c: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 211 ]
      // 32f: ddiv
      // 330: dadd
      // 331: lload 16
      // 333: aload 27
      // 335: bipush 5
      // 336: anewarray 257
      // 339: dup_x1
      // 33a: swap
      // 33b: bipush 4
      // 33c: swap
      // 33d: aastore
      // 33e: dup_x2
      // 33f: dup_x2
      // 340: pop
      // 341: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 344: bipush 3
      // 345: swap
      // 346: aastore
      // 347: dup_x2
      // 348: dup_x2
      // 349: pop
      // 34a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 34d: bipush 2
      // 34e: swap
      // 34f: aastore
      // 350: dup_x2
      // 351: dup_x2
      // 352: pop
      // 353: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 356: bipush 1
      // 357: swap
      // 358: aastore
      // 359: dup_x1
      // 35a: swap
      // 35b: bipush 0
      // 35c: swap
      // 35d: aastore
      // 35e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4476 ]
      // 361: lload 8
      // 363: invokedynamic å (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/21.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 368: pop2
      // 369: return
   }

   protected void _/* $VF was: 3*/(Object[] var1) {
      3h var9 = (3h)var1[1];
      int var5 = (Integer)var1[3];
      2l var10 = (2l)var1[2];
      int var3 = (Integer)var1[6];
      int var4 = (Integer)var1[5];
      int var8 = (Integer)var1[7];
      long var6 = (Long)var1[0];
      int var2 = (Integer)var1[4];
      var6 = a ^ var6;
      long var11 = (var6 ^ (long)Constants.cl<"c",4477>()) & (long)Constants.cl<"c",4478>();
      double var10002 = var5;
      double var10004 = var2;
      double var10005 = var5 + var4;
      double var10006 = var2 + var3;
      Object[] var10009 = new Object[]{null, null, null, null, null, null, (double)var8};
      var10009[5] = var10006;
      var10009[4] = var10005;
      var10009[3] = var10004;
      var10009[2] = var11;
      var10009[1] = var10002;
      var10009[0] = var10;
      c<"å">(var9, var10009, (long)Constants.cl<"c",4479>(), var6);
   }

   private boolean _/* $VF was: 4*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast dev/krypton/2l
      // 11: astore 4
      // 13: pop
      // 14: getstatic dev/krypton/21.a J
      // 17: lload 2
      // 18: lxor
      // 19: lstore 2
      // 1a: lload 2
      // 1b: dup2
      // 1c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4480 ]
      // 1f: lxor
      // 20: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4481 ]
      // 23: land
      // 24: lstore 5
      // 26: pop2
      // 27: invokestatic dev/krypton/1Z.5 ()I
      // 2a: istore 7
      // 2c: aload 0
      // 2d: lload 5
      // 2f: bipush 1
      // 30: anewarray 257
      // 33: dup_x2
      // 34: dup_x2
      // 35: pop
      // 36: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 39: bipush 0
      // 3a: swap
      // 3b: aastore
      // 3c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4482 ]
      // 3f: lload 2
      // 40: invokedynamic å (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/21.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: astore 8
      // 47: aload 4
      // 49: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4483 ]
      // 4c: lload 2
      // 4d: invokedynamic b (Ljava/lang/Object;JJ)I bsm=dev/krypton/21.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: iload 7
      // 54: ifeq 7e
      // 57: aload 8
      // 59: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4484 ]
      // 5c: lload 2
      // 5d: invokedynamic b (Ljava/lang/Object;JJ)I bsm=dev/krypton/21.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: if_icmpne d7
      // 65: goto 6c
      // 68: invokestatic dev/krypton/21.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 6b: athrow
      // 6c: aload 4
      // 6e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4485 ]
      // 71: lload 2
      // 72: invokedynamic b (Ljava/lang/Object;JJ)I bsm=dev/krypton/21.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: goto 7e
      // 7a: invokestatic dev/krypton/21.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7d: athrow
      // 7e: aload 8
      // 80: lload 2
      // 81: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4486 ]
      // 84: lcmp
      // 85: ifgt c0
      // 88: iload 7
      // 8a: ifeq c0
      // 8d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4487 ]
      // 90: lload 2
      // 91: invokedynamic b (Ljava/lang/Object;JJ)I bsm=dev/krypton/21.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 96: if_icmpne d7
      // 99: goto a0
      // 9c: invokestatic dev/krypton/21.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 9f: athrow
      // a0: aload 4
      // a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4488 ]
      // a5: lload 2
      // a6: invokedynamic b (Ljava/lang/Object;JJ)I bsm=dev/krypton/21.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ab: iload 7
      // ad: ifeq d4
      // b0: goto b7
      // b3: invokestatic dev/krypton/21.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // b6: athrow
      // b7: aload 8
      // b9: goto c0
      // bc: invokestatic dev/krypton/21.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // bf: athrow
      // c0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4489 ]
      // c3: lload 2
      // c4: invokedynamic b (Ljava/lang/Object;JJ)I bsm=dev/krypton/21.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c9: if_icmpne d7
      // cc: bipush 1
      // cd: goto d4
      // d0: invokestatic dev/krypton/21.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // d3: athrow
      // d4: goto d8
      // d7: bipush 0
      // d8: ireturn
   }

   private boolean _/* $VF was: 0*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast dev/krypton/2l
      // 07: astore 4
      // 09: dup
      // 0a: bipush 1
      // 0b: aaload
      // 0c: checkcast java/lang/Integer
      // 0f: invokevirtual java/lang/Integer.intValue ()I
      // 12: istore 2
      // 13: dup
      // 14: bipush 2
      // 15: aaload
      // 16: checkcast java/lang/Integer
      // 19: invokevirtual java/lang/Integer.intValue ()I
      // 1c: istore 5
      // 1e: dup
      // 1f: bipush 3
      // 20: aaload
      // 21: checkcast java/lang/Integer
      // 24: invokevirtual java/lang/Integer.intValue ()I
      // 27: istore 3
      // 28: pop
      // 29: iload 2
      // 2a: i2l
      // 2b: bipush 48
      // 2d: lshl
      // 2e: iload 5
      // 30: i2l
      // 31: bipush 32
      // 33: lshl
      // 34: bipush 16
      // 36: lushr
      // 37: lor
      // 38: iload 3
      // 39: i2l
      // 3a: bipush 48
      // 3c: lshl
      // 3d: bipush 48
      // 3f: lushr
      // 40: lor
      // 41: getstatic dev/krypton/21.a J
      // 44: lxor
      // 45: lstore 6
      // 47: invokestatic dev/krypton/1Z.0 ()I
      // 4a: istore 8
      // 4c: aload 4
      // 4e: iload 8
      // 50: ifne 7e
      // 53: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4490 ]
      // 56: lload 6
      // 58: invokedynamic b (Ljava/lang/Object;JJ)I bsm=dev/krypton/21.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 533 ]
      // 60: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4491 ]
      // 63: lload 6
      // 65: lxor
      // 66: invokedynamic u (IJ)I bsm=dev/krypton/21.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: if_icmple fe
      // 6e: goto 75
      // 71: invokestatic dev/krypton/21.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 74: athrow
      // 75: aload 4
      // 77: goto 7e
      // 7a: invokestatic dev/krypton/21.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7d: athrow
      // 7e: iload 8
      // 80: ifne bb
      // 83: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4492 ]
      // 86: lload 6
      // 88: invokedynamic b (Ljava/lang/Object;JJ)I bsm=dev/krypton/21.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: aload 4
      // 8f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4493 ]
      // 92: lload 6
      // 94: invokedynamic b (Ljava/lang/Object;JJ)I bsm=dev/krypton/21.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 99: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 534 ]
      // 9c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4494 ]
      // 9f: lload 6
      // a1: lxor
      // a2: invokedynamic u (IJ)I bsm=dev/krypton/21.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a7: iadd
      // a8: if_icmple fe
      // ab: goto b2
      // ae: invokestatic dev/krypton/21.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // b1: athrow
      // b2: aload 4
      // b4: goto bb
      // b7: invokestatic dev/krypton/21.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // ba: athrow
      // bb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4495 ]
      // be: lload 6
      // c0: invokedynamic b (Ljava/lang/Object;JJ)I bsm=dev/krypton/21.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c5: iload 8
      // c7: iload 3
      // c8: iflt e9
      // cb: ifne fb
      // ce: aload 4
      // d0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4496 ]
      // d3: lload 6
      // d5: invokedynamic b (Ljava/lang/Object;JJ)I bsm=dev/krypton/21.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // da: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 535 ]
      // dd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 4497 ]
      // e0: lload 6
      // e2: lxor
      // e3: invokedynamic u (IJ)I bsm=dev/krypton/21.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e8: iadd
      // e9: if_icmple fe
      // ec: goto f3
      // ef: invokestatic dev/krypton/21.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // f2: athrow
      // f3: bipush 1
      // f4: goto fb
      // f7: invokestatic dev/krypton/21.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // fa: athrow
      // fb: goto ff
      // fe: bipush 0
      // ff: ireturn
   }

   protected 2l _/* $VF was: 5*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = (var2 ^ (long)Constants.cl<"c",4498>()) & (long)Constants.cl<"c",4499>();
      int var10000 = b<"u">((int)Constants.ci<"c",536>(), (long)Constants.cl<"c",4500>() ^ var2);
      Object[] var10004 = new Object[]{null, null, 1};
      var10004[1] = var4;
      var10004[0] = var10000;
      return c<"Ê">(var10004, (long)Constants.cl<"c",4501>(), var2);
   }

   public void method_25420(class_332 var1, int var2, int var3, float var4) {
   }

   public boolean method_25422() {
      return false;
   }

   public final void method_25394(class_332 var1, int var2, int var3, float var4) {
   }

   public boolean method_25421() {
      return false;
   }

   static {
      long var20 = a ^ 121242343890190L;
      long var22 = (var20 ^ 6989727243069873640L) & 616409565356323835L;
      long var24 = (var20 ^ -2223063072553274407L) & 2042727505833622397L;
      b();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[2];
      int var16 = 0;
      String var15 = "G\u0088ô\u0014¾6\u001e\u0099\u008f[\u0007.áÚ\u0085D\u0010\u0016ÜÁ`Qa§\u0005\u0014Ü®l©1?×";
      int var17 = "G\u0088ô\u0014¾6\u001e\u0099\u008f[\u0007.áÚ\u0085D\u0010\u0016ÜÁ`Qa§\u0005\u0014Ü®l©1?×".length();
      char var14 = 16;
      int var13 = -1;

      while (true) {
         byte[] var19 = var11.doFinal(var15.substring(++var13, var13 + var14).getBytes("ISO-8859-1"));
         String var34 = a(var19).intern();
         int var10001 = -1;
         var18[var16++] = var34;
         if ((var13 += var14) >= var17) {
            b = var18;
            c = new String[2];
            h = new HashMap(13);
            Cipher var0;
            var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var6 = new long[39];
            int var3 = 0;
            String var4 = "¦·\u008däÂm\u008f:PÕ\u0007\u001f\u001cpXE|:\u0003G.B-ÖøC\u0012Þ\u0091\u0004\u009e÷¢\u0019D\u0095~\u0081ÂÞöY5\u0000\u008aü\u009c\u0097ö\u0090Ø~½Á¢Ø¶¦\u0099¦*Azé\u0088±\u0014J%:þ\u009d\u001aË\u0010\u0087\tª\u007fñfÇWÛj\u0087yþ\u0080Úi\u008a\u00009á\u0006\u009d\u0001:le±K%\u008c\np\u0084²\u0006\tâm\u0089'I\u007fêÔ\fßl¼zçÛý,ª\u001ekÝ2J\u00848\u0093 )\\IÜ²\u009cL\\K5qþ¾w3t§y\u009bW\u0098`ìzn\u000b@?ô?\"uã#ÖGúÂ×SoÓ)è\"Ú.&íg2Ê:j\u0000Ê\u0000\u0091\u001a\u0095-nýò\u001c\u0093ý)z¦âÇpjÉOûÄl\u008e\u0016\u0080O\u0018OLê:\u0003\u0015b<:¯¤Ã\u0007W:Õq´6\u0084:ûõ£\b\u0019\u008e°N\u0012Ç·^½j\u0093\u007fr\u0098Ü8\u0083¢®\u000eDë@¼ÇüjêÙbo£9mO%&¶\u001fßË6Á\u001bOõ\u0011ã·";
            int var5 = "¦·\u008däÂm\u008f:PÕ\u0007\u001f\u001cpXE|:\u0003G.B-ÖøC\u0012Þ\u0091\u0004\u009e÷¢\u0019D\u0095~\u0081ÂÞöY5\u0000\u008aü\u009c\u0097ö\u0090Ø~½Á¢Ø¶¦\u0099¦*Azé\u0088±\u0014J%:þ\u009d\u001aË\u0010\u0087\tª\u007fñfÇWÛj\u0087yþ\u0080Úi\u008a\u00009á\u0006\u009d\u0001:le±K%\u008c\np\u0084²\u0006\tâm\u0089'I\u007fêÔ\fßl¼zçÛý,ª\u001ekÝ2J\u00848\u0093 )\\IÜ²\u009cL\\K5qþ¾w3t§y\u009bW\u0098`ìzn\u000b@?ô?\"uã#ÖGúÂ×SoÓ)è\"Ú.&íg2Ê:j\u0000Ê\u0000\u0091\u001a\u0095-nýò\u001c\u0093ý)z¦âÇpjÉOûÄl\u008e\u0016\u0080O\u0018OLê:\u0003\u0015b<:¯¤Ã\u0007W:Õq´6\u0084:ûõ£\b\u0019\u008e°N\u0012Ç·^½j\u0093\u007fr\u0098Ü8\u0083¢®\u000eDë@¼ÇüjêÙbo£9mO%&¶\u001fßË6Á\u001bOõ\u0011ã·"
               .length();
            byte var2 = 0;

            label32:
            while (true) {
               var10001 = var2;
               var2 += 8;
               byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
               long[] var29 = var6;
               var10001 = var3++;
               long var37 = (var7[0] & 255L) << 56
                  | (var7[1] & 255L) << 48
                  | (var7[2] & 255L) << 40
                  | (var7[3] & 255L) << 32
                  | (var7[4] & 255L) << 24
                  | (var7[5] & 255L) << 16
                  | (var7[6] & 255L) << 8
                  | var7[7] & 255L;
               byte var40 = -1;

               while (true) {
                  long var8 = var37;
                  byte[] var10 = var0.doFinal(
                     new byte[]{
                        (byte)(var8 >>> 56),
                        (byte)(var8 >>> 48),
                        (byte)(var8 >>> 40),
                        (byte)(var8 >>> 32),
                        (byte)(var8 >>> 24),
                        (byte)(var8 >>> 16),
                        (byte)(var8 >>> 8),
                        (byte)var8
                     }
                  );
                  long var42 = (var10[0] & 255L) << 56
                     | (var10[1] & 255L) << 48
                     | (var10[2] & 255L) << 40
                     | (var10[3] & 255L) << 32
                     | (var10[4] & 255L) << 24
                     | (var10[5] & 255L) << 16
                     | (var10[6] & 255L) << 8
                     | var10[7] & 255L;
                  switch (var40) {
                     case 0:
                        var29[var10001] = var42;
                        if (var2 >= var5) {
                           f = var6;
                           g = new Integer[39];
                           6 = new 2l(
                              b<"u">(28932, 588043496343081800L ^ var20),
                              b<"u">(16915, 9172738902305382469L ^ var20),
                              b<"u">(31357, 8048518762845509692L ^ var20),
                              b<"u">(31836, 7905856579015974454L ^ var20),
                              var24
                           );
                           9 = new 2l(
                              b<"u">(32362, 5461765939233135660L ^ var20),
                              b<"u">(28669, 5226086296034643381L ^ var20),
                              b<"u">(5010, 5934064417100231106L ^ var20),
                              b<"u">(17553, 5213103460045989629L ^ var20),
                              var24
                           );
                           0 = new 2l(
                              b<"u">(28864, 4717505564457177768L ^ var20),
                              b<"u">(31409, 3447758827530426605L ^ var20),
                              var22,
                              b<"u">(31409, 3447758827530426605L ^ var20)
                           );
                           7 = new 2l(
                              b<"u">(31409, 3447758827530426605L ^ var20),
                              b<"u">(31409, 3447758827530426605L ^ var20),
                              var22,
                              b<"u">(31409, 3447758827530426605L ^ var20)
                           );
                           0Z = new 2l(
                              b<"u">(17383, 3558942946734285230L ^ var20),
                              b<"u">(27227, 8743315299698149397L ^ var20),
                              b<"u">(26969, 8197488154695633682L ^ var20),
                              b<"u">(4817, 1951815139534958778L ^ var20),
                              var24
                           );
                           0t = new 2l(
                              b<"u">(22519, 7134324605034509747L ^ var20),
                              b<"u">(13773, 3257612716983736205L ^ var20),
                              b<"u">(10973, 2490425258297313431L ^ var20),
                              b<"u">(8644, 212935039388861340L ^ var20),
                              var24
                           );
                           0A = new 2l(
                              b<"u">(4237, 3056594397894144735L ^ var20),
                              b<"u">(7071, 5223834777725336005L ^ var20),
                              b<"u">(25335, 1845743603592167588L ^ var20),
                              b<"u">(5166, 3854379534293399157L ^ var20),
                              var24
                           );
                           03 = new 2l(
                              b<"u">(6327, 8655881255897955032L ^ var20),
                              b<"u">(5993, 2188740282161657134L ^ var20),
                              b<"u">(31290, 3258872702238005351L ^ var20),
                              b<"u">(17244, 8676286282793951513L ^ var20),
                              var24
                           );
                           0f = new 2l(
                              b<"u">(15786, 2577443733842878439L ^ var20),
                              b<"u">(27687, 4829504441955782248L ^ var20),
                              var22,
                              b<"u">(32396, 1635150121058475215L ^ var20)
                           );
                           2 = new 2l(
                              b<"u">(10779, 9124790306134575193L ^ var20),
                              b<"u">(28403, 3855212816916090014L ^ var20),
                              var22,
                              b<"u">(1496, 1922520113841006470L ^ var20)
                           );
                           5 = new 2l(0, 0, 0, b<"u">(8081, 3577207729969429966L ^ var20), var24);
                           1 = new 2l(0, 0, 0, 0, var24);
                           4 = new 2l(
                              b<"u">(4817, 1951815139534958778L ^ var20),
                              b<"u">(4817, 1951815139534958778L ^ var20),
                              b<"u">(4817, 1951815139534958778L ^ var20),
                              b<"u">(7022, 7360601277676091707L ^ var20),
                              var24
                           );
                           return;
                        }
                        break;
                     default:
                        var29[var10001] = var42;
                        if (var2 < var5) {
                           continue label32;
                        }

                        var4 = "âwfä\u0018ùEF;F×\u0083Dêul";
                        var5 = "âwfä\u0018ùEF;F×\u0083Dêul".length();
                        var2 = 0;
                  }

                  byte var33 = var2;
                  var2 += 8;
                  var7 = var4.substring(var33, var2).getBytes("ISO-8859-1");
                  var29 = var6;
                  var10001 = var3++;
                  var37 = (var7[0] & 255L) << 56
                     | (var7[1] & 255L) << 48
                     | (var7[2] & 255L) << 40
                     | (var7[3] & 255L) << 32
                     | (var7[4] & 255L) << 24
                     | (var7[5] & 255L) << 16
                     | (var7[6] & 255L) << 8
                     | var7[7] & 255L;
                  var40 = 0;
               }
            }
         }

         var14 = var15.charAt(var13);
      }
   }

   private static 2Q a(2Q var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = (int)Constants.ci<"c",537>() & var0[var4]) < 192) {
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & (long)Constants.cl<"c",4502>()) ^ (int)Constants.ci<"c",538>();
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])e.get(var3);
            if (var4 == null) {
               var4 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",3582>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",3583>()),
                  new IvParameterSpec(new byte[8])
               };
               e.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException((String)Constants.cs<"c",3584>(), var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = b[var5].getBytes((String)Constants.cs<"c",3585>());
         c[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return c[var5];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException(
            (String)Constants.cs<"c",3586>() + (String)Constants.cs<"c",3587>() + var1 + (String)Constants.cs<"c",3588>() + var2.toString(), var5
         );
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",4503>()) ^ (int)Constants.ci<"c",539>();
      if (g[var3] == null) {
         byte[] var4 = new byte[]{
            (byte)(var1 >>> 56),
            (byte)(var1 >>> 48),
            (byte)(var1 >>> 40),
            (byte)(var1 >>> 32),
            (byte)(var1 >>> 24),
            (byte)(var1 >>> 16),
            (byte)(var1 >>> 8),
            (byte)var1
         };
         long var5 = f[var3];
         byte[] var7 = new byte[]{
            (byte)(var5 >>> 56),
            (byte)(var5 >>> 48),
            (byte)(var5 >>> 40),
            (byte)(var5 >>> 32),
            (byte)(var5 >>> 24),
            (byte)(var5 >>> 16),
            (byte)(var5 >>> 8),
            (byte)var5
         };
         Long var8 = Thread.currentThread().threadId();
         Object[] var9 = (Object[])h.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",3589>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",3590>()),
                  new IvParameterSpec(new byte[8])
               };
               h.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException((String)Constants.cs<"c",3591>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",540>()) << 24
            | (var10[5] & (int)Constants.ci<"c",541>()) << 16
            | (var10[6] & (int)Constants.ci<"c",542>()) << 8
            | var10[7] & (int)Constants.ci<"c",543>();
         g[var3] = var15;
      }

      return g[var3];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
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
            (String)Constants.cs<"c",3592>() + (String)Constants.cs<"c",3593>() + var1 + (String)Constants.cs<"c",3594>() + var2.toString(), var5
         );
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (j[var4] != null) {
         return var4;
      } else {
         Object var5 = i[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 28;
               case 1 -> 59;
               case 2 -> 3;
               case 3 -> 34;
               case 4 -> 35;
               case 5 -> 21;
               case 6 -> 23;
               case 7 -> 26;
               case 8 -> 9;
               case 9 -> 48;
               case 10 -> 32;
               case 11 -> 39;
               case 12 -> 60;
               case 13 -> 33;
               case 14 -> 24;
               case 15 -> 7;
               case 16 -> 43;
               case 17 -> 19;
               case 18 -> 2;
               case 19 -> 50;
               case 20 -> 17;
               case 21 -> 14;
               case 22 -> 42;
               case 23 -> 55;
               case 24 -> 31;
               case 25 -> 46;
               case 26 -> 22;
               case 27 -> 45;
               case 28 -> 51;
               case 29 -> 25;
               case 30 -> 56;
               case 31 -> 44;
               case 32 -> 57;
               case 33 -> 1;
               case 34 -> 4;
               case 35 -> 41;
               case 36 -> 11;
               case 37 -> 62;
               case 38 -> 36;
               case 39 -> 0;
               case 40 -> 18;
               case 41 -> 6;
               case 42 -> 16;
               case 43 -> 54;
               case 44 -> 37;
               case 45 -> 49;
               case 46 -> 12;
               case 47 -> 61;
               case 48 -> 10;
               case 49 -> 58;
               case 50 -> 29;
               case 51 -> 27;
               case 52 -> 5;
               case 53 -> 63;
               case 54 -> 38;
               case 55 -> 47;
               case 56 -> 13;
               case 57 -> 8;
               case 58 -> 52;
               case 59 -> 15;
               case 60 -> 20;
               case 61 -> 53;
               case 62 -> 40;
               default -> 30;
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

            j[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      Object[] var10000 = i;
      i[0] = (String)Constants.cs<"c",3595>();
      var10000[1] = (String)Constants.cs<"c",3596>();
      var10000[2] = int.class;
      j[2] = (String)Constants.cs<"c",3597>();
      var10000[3] = (String)Constants.cs<"c",3598>();
      var10000[4] = (String)Constants.cs<"c",3599>();
      var10000[5] = (String)Constants.cs<"c",3600>();
      var10000[6] = void.class;
      j[6] = (String)Constants.cs<"c",3601>();
      var10000[7] = (String)Constants.cs<"c",3602>();
      var10000[8] = (String)Constants.cs<"c",3603>();
      var10000[9] = (String)Constants.cs<"c",3604>();
      var10000[10] = (String)Constants.cs<"c",3605>();
      var10000[11] = (String)Constants.cs<"c",3606>();
      var10000[12] = (String)Constants.cs<"c",3607>();
      var10000[13] = (String)Constants.cs<"c",3608>();
      var10000[14] = (String)Constants.cs<"c",3609>();
      var10000[15] = (String)Constants.cs<"c",3610>();
      var10000[16] = (String)Constants.cs<"c",3611>();
      var10000[17] = (String)Constants.cs<"c",3612>();
      var10000[18] = (String)Constants.cs<"c",3613>();
      var10000[19] = double.class;
      j[19] = (String)Constants.cs<"c",3614>();
      var10000[20] = (String)Constants.cs<"c",3615>();
      var10000[21] = (String)Constants.cs<"c",3616>();
      var10000[22] = (String)Constants.cs<"c",3617>();
      var10000[23] = (String)Constants.cs<"c",3618>();
      var10000[24] = (String)Constants.cs<"c",3619>();
      var10000[25] = (String)Constants.cs<"c",3620>();
      var10000[26] = (String)Constants.cs<"c",3621>();
      var10000[27] = (String)Constants.cs<"c",3622>();
      var10000[28] = (String)Constants.cs<"c",3623>();
      var10000[29] = (String)Constants.cs<"c",3624>();
      var10000[30] = (String)Constants.cs<"c",3625>();
      var10000[31] = boolean.class;
      j[31] = (String)Constants.cs<"c",3626>();
      var10000[32] = (String)Constants.cs<"c",3627>();
      var10000[33] = (String)Constants.cs<"c",3628>();
      var10000[34] = (String)Constants.cs<"c",3629>();
      var10000[35] = (String)Constants.cs<"c",3630>();
      var10000[36] = (String)Constants.cs<"c",3631>();
      var10000[37] = (String)Constants.cs<"c",3632>();
      var10000[38] = (String)Constants.cs<"c",3633>();
      var10000[39] = (String)Constants.cs<"c",3634>();
      var10000[40] = (String)Constants.cs<"c",3635>();
      var10000[41] = (String)Constants.cs<"c",3636>();
      var10000[42] = long.class;
      j[42] = (String)Constants.cs<"c",3637>();
      var10000[43] = (String)Constants.cs<"c",3638>();
      var10000[44] = (String)Constants.cs<"c",3639>();
      var10000[45] = (String)Constants.cs<"c",3640>();
      var10000[46] = (String)Constants.cs<"c",3641>();
      var10000[47] = (String)Constants.cs<"c",3642>();
      var10000[48] = (String)Constants.cs<"c",3643>();
      var10000[49] = (String)Constants.cs<"c",3644>();
      var10000[50] = (String)Constants.cs<"c",3645>();
      var10000[51] = (String)Constants.cs<"c",3646>();
      var10000[52] = (String)Constants.cs<"c",3647>();
      var10000[53] = (String)Constants.cs<"c",3648>();
      var10000[54] = (String)Constants.cs<"c",3649>();
      var10000[55] = (String)Constants.cs<"c",3650>();
      var10000[56] = (String)Constants.cs<"c",3651>();
      var10000[57] = (String)Constants.cs<"c",3652>();
      var10000[58] = (String)Constants.cs<"c",3653>();
      var10000[59] = (String)Constants.cs<"c",3654>();
      var10000[60] = (String)Constants.cs<"c",3655>();
      var10000[61] = (String)Constants.cs<"c",3656>();
      var10000[62] = (String)Constants.cs<"c",3657>();
      var10000[63] = (String)Constants.cs<"c",3658>();
      var10000[64] = (String)Constants.cs<"c",3659>();
      var10000[65] = (String)Constants.cs<"c",3660>();
      var10000[66] = (String)Constants.cs<"c",3661>();
      var10000[67] = (String)Constants.cs<"c",3662>();
      var10000[68] = (String)Constants.cs<"c",3663>();
      var10000[69] = (String)Constants.cs<"c",3664>();
      var10000[70] = (String)Constants.cs<"c",3665>();
      var10000[71] = (String)Constants.cs<"c",3666>();
      var10000[72] = (String)Constants.cs<"c",3667>();
      var10000[73] = (String)Constants.cs<"c",3668>();
      var10000[74] = (String)Constants.cs<"c",3669>();
      var10000[75] = (String)Constants.cs<"c",3670>();
      var10000[76] = (String)Constants.cs<"c",3671>();
      var10000[77] = (String)Constants.cs<"c",3672>();
      var10000[78] = (String)Constants.cs<"c",3673>();
      var10000[79] = (String)Constants.cs<"c",3674>();
      var10000[80] = (String)Constants.cs<"c",3675>();
      var10000[81] = (String)Constants.cs<"c",3676>();
      var10000[82] = (String)Constants.cs<"c",3677>();
      var10000[83] = (String)Constants.cs<"c",3678>();
      var10000[84] = (String)Constants.cs<"c",3679>();
      var10000[85] = (String)Constants.cs<"c",3680>();
      var10000[86] = (String)Constants.cs<"c",3681>();
      var10000[87] = (String)Constants.cs<"c",3682>();
      var10000[88] = (String)Constants.cs<"c",3683>();
      var10000[89] = (String)Constants.cs<"c",3684>();
      var10000[90] = (String)Constants.cs<"c",3685>();
      var10000[91] = (String)Constants.cs<"c",3686>();
      var10000[92] = (String)Constants.cs<"c",3687>();
      var10000[93] = (String)Constants.cs<"c",3688>();
      var10000[94] = (String)Constants.cs<"c",3689>();
      var10000[95] = (String)Constants.cs<"c",3690>();
      var10000[96] = (String)Constants.cs<"c",3691>();
      var10000[97] = (String)Constants.cs<"c",3692>();
      var10000[98] = (String)Constants.cs<"c",3693>();
      var10000[99] = (String)Constants.cs<"c",3694>();
      var10000[100] = (String)Constants.cs<"c",3695>();
      var10000[101] = (String)Constants.cs<"c",3696>();
      var10000[102] = (String)Constants.cs<"c",3697>();
      var10000[103] = (String)Constants.cs<"c",3698>();
      var10000[104] = (String)Constants.cs<"c",3699>();
      var10000[105] = (String)Constants.cs<"c",3700>();
      var10000[106] = (String)Constants.cs<"c",3701>();
      var10000[107] = (String)Constants.cs<"c",3702>();
      var10000[108] = (String)Constants.cs<"c",3703>();
      var10000[109] = (String)Constants.cs<"c",3704>();
      var10000[110] = (String)Constants.cs<"c",3705>();
      var10000[111] = (String)Constants.cs<"c",3706>();
      var10000[112] = (String)Constants.cs<"c",3707>();
      var10000[113] = (String)Constants.cs<"c",3708>();
      var10000[114] = (String)Constants.cs<"c",3709>();
      var10000[115] = (String)Constants.cs<"c",3710>();
      var10000[116] = (String)Constants.cs<"c",3711>();
      var10000[117] = (String)Constants.cs<"c",3712>();
      var10000[118] = (String)Constants.cs<"c",3713>();
      var10000[119] = (String)Constants.cs<"c",3714>();
      var10000[120] = (String)Constants.cs<"c",3715>();
      var10000[121] = (String)Constants.cs<"c",3716>();
      var10000[122] = (String)Constants.cs<"c",3717>();
      var10000[123] = (String)Constants.cs<"c",3718>();
      var10000[124] = (String)Constants.cs<"c",3719>();
      var10000[125] = (String)Constants.cs<"c",3720>();
      var10000[126] = (String)Constants.cs<"c",3721>();
      var10000[127] = (String)Constants.cs<"c",3722>();
      var10000[128] = (String)Constants.cs<"c",3723>();
      var10000[129] = (String)Constants.cs<"c",3724>();
      var10000[130] = (String)Constants.cs<"c",3725>();
      var10000[131] = (String)Constants.cs<"c",3726>();
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(j[var4]);
            i[var4] = var5;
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = j[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               i[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     i[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",3727>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",3728>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",4504>(), 0L);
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = j[var4];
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
               i[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",3729>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",4505>(), 0L);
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
                     i[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",3730>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",3731>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",3732>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",4506>(), 0L);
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
         if (var8 != 'b' && var8 != 181 && var8 != 'Y' && var8 != 'Q') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 229) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 202) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'b') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 181) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'Y') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",3733>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",3734>()))
            .append((String)Constants.cs<"c",3735>())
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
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
            (String)Constants.cs<"c",3736>() + (String)Constants.cs<"c",3737>() + var1 + (String)Constants.cs<"c",3738>() + var2.toString(), var5
         );
      }
   }
}
