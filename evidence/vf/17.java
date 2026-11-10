import a.b804821ee8d998c32.a;
import java.io.IOException;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.function.Consumer;

public class 17 {
   private 46 6;
   private final List 5;
   private Consumer 2;
   private final ByteBuffer 4;
   private final ConcurrentLinkedQueue 1;
   private boolean 9;
   private int 8;
   private ByteBuffer 0;
   private static final long a;
   private static final String b;
   private static final long[] c;
   private static final Integer[] d;
   private static final Map e;
   private static final Object[] f;
   private static final String[] g;

   public _7/* $VF was: 17*/(long var1) {
      var1 = a ^ var1;
      super();
      this.5 = new ArrayList();
      this.4 = b<"E">(a<"a">(21856, 7556125644456065018L ^ var1), 1303396456163630883L, var1);
      this.1 = new ConcurrentLinkedQueue();
      b<"Ú">(this, (boolean)a<"a">(15263, 8484473587546626304L ^ var1), 1302642341844573173L, var1);
      b<"Ú">(this, a<"a">(23197, 8974324387420796931L ^ var1), 1301598393064991655L, var1);
   }

   public native void _/* $VF was: 8*/(Object[] var1);

   public native void _/* $VF was: 7*/(Object[] var1);

   public native void _/* $VF was: 4*/(Object[] var1);

   public native void _/* $VF was: 5*/(Object[] var1);

   public native void _/* $VF was: 9*/(Object[] var1) throws IOException;

   public native void _/* $VF was: 3*/(Object[] var1) throws IOException;

   public native void _/* $VF was: 6*/(Object[] var1);

   public native boolean _/* $VF was: 7*/(Object[] var1);

   static {
      a.b804821ee8d998c32.a.init(17.class, 2);
      1ad7bbd363();
   }

   private static native Exception a(Exception var0);

   private static native String a(byte[] var0);

   private static native int a(int var0, long var1);

   private static native int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native int a(long var0, long var2);

   private static native void a();

   private static native Class b(long var0, long var2);

   private static native Field a(Class var0, String var1, Class var2);

   private static native Field b(Class var0, String var1, Class var2);

   private static native Field c(long var0, long var2);

   private static native Method a(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method b(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method d(long var0, long var2);

   private static native MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);
}
