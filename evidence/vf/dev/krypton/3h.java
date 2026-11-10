package dev.krypton;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_1792;
import net.minecraft.class_1799;

public class 3H extends 3M implements 3E {
   private static final double 9f = 0.61;
   private static final double 9y = 60.0;
   private static final double 9u = 62.0;
   private static final double 9x = 72.0;
   private static final double 9l = 74.0;
   private static final String[] 80;
   private static final String[] 9;
   private static final Comparator 8A;
   private static final class_1792[] 1;
   private final 0 8;
   private final 3_ 9h;
   private final Map 3;
   private final Map 9T;
   private final 2l 92;
   private final 2l 9n;
   private final Runnable[] 8U;
   private final Runnable[] 0;
   private List 8i;
   private List 96;
   private List 4;
   private List 8e;
   private List 8E;
   private String 3V;
   private long 7;
   private boolean 3M;
   private boolean 87;
   private boolean 2;
   private boolean 8l;
   private boolean 8k;
   private boolean 9k;
   private String 3X;
   private String 8a;
   private String 8n;
   private int 8g;
   private int 8G;
   private 1U 86;
   private 7h 6;
   private 1C 8z;
   private 1C 3h;
   private double 9J;
   private double 98;
   private double 9a;
   private double 9R;
   private double 9z;
   private double 9N;
   private double 9p;
   private double 9Y;
   private double 9E;
   private double 9S;
   private double 9X;
   private long 91;
   private static final long a;
   private static final String[] b;
   private static final String[] h;
   private static final Map i;
   private static final long[] j;
   private static final Integer[] n;
   private static final Map o;
   private static final long p;
   private static final Object[] t;
   private static final String[] u;

   public _H/* $VF was: 3H*/(0 var1, long var2) {
      var2 = a ^ var2;
      long var4 = (var2 ^ 1189554116799075195L) & 8011198090059773399L;
      long var6 = (var2 ^ 588889050952652561L) & -1741767637173667844L;
      long var8 = (var2 ^ 720702247275560941L) & -7972567883975501913L;
      long var10001 = (var2 ^ 4831237608047475354L) & -5993515969824183461L;
      int var10 = (int)(((var2 ^ 4831237608047475354L) & -5993515969824183461L) >>> 48);
      int var11 = (int)(((var2 ^ 4831237608047475354L) & -5993515969824183461L) << 16 >>> 48);
      int var12 = (int)(var10001 << 32 >>> 32);
      long var13 = (var2 ^ 20307271842780425L) & 2992218906667244919L;
      long var15 = (var2 ^ 1298228052006645009L) & 7595866122880826365L;
      var10001 = (var2 ^ 396354548593269856L) & -992033318205920273L;
      int var17 = (int)(((var2 ^ 396354548593269856L) & -992033318205920273L) >>> 48);
      int var18 = (int)(((var2 ^ 396354548593269856L) & -992033318205920273L) << 16 >>> 48);
      int var19 = (int)(var10001 << 32 >>> 32);
      long var20 = (var2 ^ 720912581571583609L) & -2202564862037461009L;
      var10001 = (var2 ^ -8064062220184937381L) & 5316631299350265847L;
      int var22 = (int)(((var2 ^ -8064062220184937381L) & 5316631299350265847L) >>> 48);
      int var23 = (int)(((var2 ^ -8064062220184937381L) & 5316631299350265847L) << 16 >>> 48);
      int var24 = (int)(var10001 << 32 >>> 32);
      long var25 = (var2 ^ 162734630292110463L) & 6752564350052988371L;
      super(var4, b<"e">(14347, 1788731663035513984L ^ var2));
      this.9h = new 3_("", (short)var22, (char)var23, d<"t">(31688, 7904599536564951850L ^ var2), var24);
      this.3 = new HashMap();
      this.9T = new HashMap();
      this.92 = new 2l((short)var10, (char)var11, var12);
      this.9n = new 2l((short)var10, (char)var11, var12);
      this.8U = new Runnable[]{this::1F, this::1h};
      this.0 = new Runnable[]{this::1e, this::1t};
      f<"â">(this, f<"Z">(4873208156007632944L, var2), 4893940597071581679L, var2);
      f<"â">(this, f<"Z">(4873208156007632944L, var2), 4866447656592639080L, var2);
      f<"â">(this, f<"Z">(4873208156007632944L, var2), 4875089388380838178L, var2);
      f<"â">(this, f<"Z">(4873208156007632944L, var2), 4899608593557514860L, var2);
      f<"â">(this, "", 4872710799430817690L, var2);
      f<"â">(this, (boolean)d<"t">(11764, 701102232752852247L ^ var2), 4866160642637792485L, var2);
      f<"â">(this, b<"e">(5237, 4725056577608519861L ^ var2), 4878346527802702857L, var2);
      f<"â">(this, "", 4865449401661563547L, var2);
      f<"â">(this, "", 4893507661026766015L, var2);
      f<"â">(this, d<"t">(24400, 5413309128112865207L ^ var2), 4897855188594437101L, var2);
      f<"â">(this, d<"t">(30119, 6760665033424622935L ^ var2), 4899650581158189451L, var2);
      f<"â">(this, f<"Â">(4864020495014803069L, var2), 4875292046932157830L, var2);
      f<"â">(this, -1.0, 4896032133121505746L, var2);
      this.8 = var1;
      f<"ò">(this, new Object[]{b<"e">(17439, 6098578816322682882L ^ var2), f<"Ã">(this, 4872870091152340246L, var2), var8}, 4873299902640827590L, var2);
      f<"ò">(f<"Ã">(this, 4872870091152340246L, var2), new Object[]{this::1, var25}, 4865987982495979272L, var2);
   }

   public native void method_25426();

   @Override
   public native void method_25432();

   public native void method_25419();

   @Override
   protected native double _/* $VF was: 6*/(Object[] var1);

   @Override
   protected native double _q/* $VF was: 6q*/(Object[] var1);

   @Override
   protected native 3_ _/* $VF was: 1*/(Object[] var1);

   @Override
   protected native void _u/* $VF was: 2u*/(Object[] var1);

   private native boolean _B/* $VF was: 4B*/(Object[] var1);

   @Override
   protected native void _x/* $VF was: 8x*/(Object[] var1);

   private native void _6/* $VF was: 16*/(Object[] var1);

   private native void _Y/* $VF was: 1Y*/(Object[] var1);

   private native void _m/* $VF was: 0m*/(Object[] var1);

   private native void _1/* $VF was: 31*/(Object[] var1);

   private native void _C/* $VF was: 1C*/(Object[] var1);

   private native void _S/* $VF was: 1S*/(Object[] var1);

   private native void _1/* $VF was: 11*/(Object[] var1);

   private native double _y/* $VF was: 1y*/(Object[] var1);

   private native double _c/* $VF was: 1c*/(Object[] var1);

   private native double _o/* $VF was: 1o*/(Object[] var1);

   private native void _K/* $VF was: 1K*/(Object[] var1);

   private native void _s/* $VF was: 6s*/(Object[] var1);

   private native class_1792 _/* $VF was: 9*/(Object[] var1);

   private native class_1799 _/* $VF was: 2*/(Object[] var1);

   private native String _/* $VF was: 5*/(Object[] var1);

   private native void _A/* $VF was: 1A*/(long var1);

   private static native String _/* $VF was: 7*/(Object[] var0);

   private static native String _/* $VF was: 6*/(Object[] var0);

   private native List _/* $VF was: 1*/(Object[] var1);

   private native int _/* $VF was: 0*/(Object[] var1);

   private native 1U _/* $VF was: 3*/(Object[] var1);

   private native 2Z _/* $VF was: 3*/(Object[] var1);

   private static native List _/* $VF was: 7*/(Object[] var0);

   private native void _G/* $VF was: 1G*/(Object[] var1);

   private native void _x/* $VF was: 1x*/(Object[] var1);

   private native void _W/* $VF was: 6W*/(Object[] var1);

   private native void _G/* $VF was: 6G*/(Object[] var1);

   private native void _p/* $VF was: 0p*/(Object[] var1);

   private native void _T/* $VF was: 2T*/(Object[] var1);

   private native void _4/* $VF was: 14*/(long var1);

   private native void _u/* $VF was: 7u*/(Object[] var1);

   private native void _0/* $VF was: 20*/(Object[] var1);

   private static native boolean _5/* $VF was: 45*/(Object[] var0);

   private native void _y/* $VF was: 2y*/(Object[] var1);

   private native String _/* $VF was: 1*/(Object[] var1);

   private native String _x/* $VF was: 1x*/(Object[] var1);

   private native boolean _b/* $VF was: 0b*/(Object[] var1);

   private native void _b/* $VF was: 1b*/(Object[] var1);

   private native void _n/* $VF was: 1n*/(long var1);

   private native void _8/* $VF was: 28*/(Object[] var1);

   @Override
   public native void _/* $VF was: 7*/(Object[] var1);

   @Override
   public native void _/* $VF was: 3*/(Object[] var1);

   @Override
   public native void _B/* $VF was: 6B*/(Object[] var1);

   @Override
   public native void _C/* $VF was: 6C*/(Object[] var1);

   @Override
   public native void _/* $VF was: 8*/(Object[] var1);

   @Override
   public native void _/* $VF was: 4*/(Object[] var1);

   @Override
   public native void _/* $VF was: 9*/(Object[] var1);

   @Override
   public native void _/* $VF was: 1*/(Object[] var1);

   @Override
   public native void _/* $VF was: 6*/(Object[] var1);

   @Override
   public native void _/* $VF was: 5*/(Object[] var1);

   @Override
   public native void _/* $VF was: 2*/(Object[] var1);

   @Override
   public native void _0/* $VF was: 30*/(Object[] var1);

   @Override
   public native void _/* $VF was: 0*/(Object[] var1);

   @Override
   protected native boolean _/* $VF was: 7*/(Object[] var1);

   @Override
   protected native boolean _/* $VF was: 4*/(Object[] var1);

   @Override
   protected native boolean _/* $VF was: 5*/(Object[] var1);

   @Override
   protected native boolean _/* $VF was: 0*/(Object[] var1);

   @Override
   protected native void _7/* $VF was: 07*/(Object[] var1);

   private native void _W/* $VF was: 1W*/(long var1);

   private native void _8/* $VF was: 18*/(long var1);

   private native void _/* $VF was: 8*/(int var1, long var2, class_1792 var4);

   private native void _/* $VF was: 5*/(long var1);

   private native void _u/* $VF was: 1u*/(long var1);

   private native void _y/* $VF was: 1y*/(int var1, byte var2, int var3);

   private native void __/* $VF was: 1_*/(int var1, int var2, byte var3);

   private native void _v/* $VF was: 1v*/(int var1, byte var2, int var3);

   private native void _M/* $VF was: 1M*/(long var1);

   private native void _H/* $VF was: 1H*/(int var1, int var2, short var3);

   private native void _6/* $VF was: 16*/(long var1);

   private native void _o/* $VF was: 1o*/(int var1, int var2, char var3);

   private native void _/* $VF was: 3*/(long var1, int var3);

   private native void _/* $VF was: 6*/(long var1, int var3, short var4);

   private native void _5/* $VF was: 15*/(long var1);

   private native void _x/* $VF was: 7x*/(long var1, 1C var3);

   private native void _/* $VF was: 1*/(char var1, char var2, int var3);

   private native void _t/* $VF was: 1t*/(long var1);

   private native void _e/* $VF was: 1e*/(long var1);

   private native void _h/* $VF was: 1h*/(long var1);

   private native void _F/* $VF was: 1F*/(long var1);

   private static native int _/* $VF was: 3*/(long var0, 1U var2, 1U var3);

   static {
      a.b804821ee8d998c32.a.init(3H.class, 31);
      1aae2899e20c9d8();
   }

   private static native 2Q a(2Q var0);

   private static native String b(byte[] var0);

   private static native String b(int var0, long var1);

   private static native Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native int d(int var0, long var1);

   private static native int d(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite d(Lookup var0, String var1, MethodType var2);

   private static native int i(long var0, long var2);

   private static native void c();

   private static native Class j(long var0, long var2);

   private static native Field e(Class var0, String var1, Class var2);

   private static native Field f(Class var0, String var1, Class var2);

   private static native Field k(long var0, long var2);

   private static native Method e(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method f(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method l(long var0, long var2);

   private static native MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite f(Lookup var0, String var1, MethodType var2);
}
