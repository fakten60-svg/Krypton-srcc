package dev.krypton;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_437;

public class 56 extends class_437 implements 9Z {
   private static final 2l 0Y;
   public List 0C;
   public 7Z 0b;
   private double 0M;
   private final 2l 0Q;
   private final 2l 5;
   private final 4s 4;
   private String 3;
   private int 0i;
   private int 0A;
   private double 0R;
   private String 0o;
   private long 0U;
   private String 0G;
   private long 0P;
   private long 0t;
   private List 8;
   private double 0;
   private final int[] 0r;
   private final int[] 2;
   private final int[] 08;
   private int 0e;
   private int 0D;
   private long 0x;
   private double 7;
   private double 0X;
   private double 0g;
   private double 6;
   private double 07;
   private double 1;
   private int 9;
   private String 00;
   private static final long a;
   private static final String[] b;
   private static final String[] c;
   private static final Map e;
   private static final long[] f;
   private static final Integer[] g;
   private static final Map h;
   private static final long[] i;
   private static final Long[] j;
   private static final Map k;
   private static final Object[] l;
   private static final String[] m;

   public native void _/* $VF was: 6*/(Object[] var1);

   public _6/* $VF was: 56*/(int var1, byte var2, int var3) {
      long var4 = ((long)var1 << 32 | (long)var2 << 56 >>> 32 | (long)var3 << 40 >>> 40) ^ a;
      long var6 = (var4 ^ 6919072422515694742L) & 1682934295238276847L;
      long var8 = (var4 ^ 3733879556476488773L) & -4322697533303980619L;
      long var10 = (var4 ^ -4176714774547607263L) & 2936989050339319747L;
      long var12 = (var4 ^ 364175317529713606L) & 2320050898141707117L;
      super(class_2561.method_43473());
      d<"Õ">(this, new ArrayList(), 2494858800148515313L, var4);
      this.0Q = new 2l(0, 0, 0, 0, var12);
      this.5 = new 2l(0, 0, 0, 0, var12);
      this.4 = new 4s(var8);
      d<"Õ">(this, null, 2492671317872827864L, var4);
      d<"Õ">(this, -1.0, 2491412679393176610L, var4);
      int var10000 = 1Z.0();
      d<"Õ">(this, null, 2492797890092825104L, var4);
      d<"Õ">(this, c<"i">(23863, 6061383512302012614L ^ var4), 2488537581060019031L, var4);
      d<"Õ">(this, d<"Ö">(2494103983491318634L, var4), 2500658989974474899L, var4);
      this.0r = new int[4];
      this.2 = new int[4];
      this.08 = new int[4];
      d<"Õ">(this, b<"n">(23695, 962714769703863538L ^ var4), 2490467930224771519L, var4);
      d<"Õ">(this, b<"n">(12701, 5270250315689617905L ^ var4), 2493338735600301244L, var4);
      d<"Õ">(this, c<"i">(23548, 8878510172943207950L ^ var4), 2494211170307254654L, var4);
      d<"Õ">(this, b<"n">(12701, 5270250315689617905L ^ var4), 2486036046492741094L, var4);
      d<"Õ">(this, a<"b">(23576, 2998672542771459533L ^ var4), 2487044172577405895L, var4);
      int var15 = b<"n">(29763, 4018377339115514918L ^ var4);
      int var16 = b<"n">(2678, 2670331689008026128L ^ var4);
      9h[] var17 = d<"Ö">(2501463566794139767L, var4);
      int var14 = var10000;
      int var18 = var17.length;
      int var19 = 0;

      while (true) {
         if (var19 < var18) {
            9h var20 = var17[var19];
            if (var2 >= 0) {
               if (var14 != 0) {
                  break;
               }

               d<"z">(
                  d<"í">(this, 2494858800148515313L, var4),
                  new 7E(var6, var15, b<"n">(10134, 6101515812387291108L ^ var4), var16, b<"n">(31902, 1573030404992148735L ^ var4), var20, this),
                  2494312918899999342L,
                  var4
               );
            }

            var15 += var16 + b<"n">(27793, 7083050321022498034L ^ var4);
            var19++;
            if (var14 == 0) {
               continue;
            }
         }

         if (var2 > 0) {
            d<"Õ">(this, new 7Z(var15, b<"n">(10134, 6101515812387291108L ^ var4), var10, var16, this), 2491290927983664193L, var4);
         }
         break;
      }
   }

   public native boolean _/* $VF was: 5*/(Object[] var1);

   public native void _/* $VF was: 7*/(Object[] var1);

   protected native void method_56131();

   public native void method_25420(class_332 var1, int var2, int var3, float var4);

   public native void method_25394(class_332 var1, int var2, int var3, float var4);

   @Override
   public native void _Y/* $VF was: 0Y*/(Object[] var1);

   private native void _/* $VF was: 4*/(Object[] var1);

   private native void _/* $VF was: 5*/(Object[] var1);

   @Override
   public native boolean _/* $VF was: 9*/(Object[] var1);

   @Override
   public native void _4/* $VF was: 04*/(Object[] var1);

   private native void _/* $VF was: 3*/(Object[] var1);

   private static native void _/* $VF was: 8*/(Object[] var0);

   public native boolean method_25404(class_11908 var1);

   public native boolean method_25400(class_11905 var1);

   public native boolean method_25402(class_11909 var1, boolean var2);

   private native boolean _/* $VF was: 7*/(Object[] var1);

   private native boolean _/* $VF was: 0*/(Object[] var1);

   public native boolean method_25403(class_11909 var1, double var2, double var4);

   public native boolean method_25401(double var1, double var3, double var5, double var7);

   public native boolean method_25421();

   public native void method_25419();

   public native void _/* $VF was: 1*/(Object[] var1);

   public native boolean method_25406(class_11909 var1);

   private native void _/* $VF was: 0*/(Object[] var1);

   static {
      a.b804821ee8d998c32.a.init(56.class, 27);
      1aae288b7073d0a();
   }

   private static native 2Q a(2Q var0);

   private static native String a(byte[] var0);

   private static native String a(int var0, long var1);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native int b(int var0, long var1);

   private static native int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native long c(int var0, long var1);

   private static native long c(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite c(Lookup var0, String var1, MethodType var2);

   private static native int e(long var0, long var2);

   private static native void b();

   private static native Class f(long var0, long var2);

   private static native Field c(Class var0, String var1, Class var2);

   private static native Field d(Class var0, String var1, Class var2);

   private static native Field g(long var0, long var2);

   private static native Method c(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method d(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method h(long var0, long var2);

   private static native MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite d(Lookup var0, String var1, MethodType var2);
}
