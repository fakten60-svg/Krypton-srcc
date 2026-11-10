package dev.krypton;

import java.lang.invoke.MethodHandles;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class 4t extends 4P {
   private static final long a = dev.krypton.d.a(-4999289454341025808L, -2444520632052564669L, MethodHandles.lookup().lookupClass()).a(78070428243625L);

   public _t/* $VF was: 4t*/(long var1, int var3, Map var4, List var5) {
      var1 = a ^ var1;
      long var6 = (var1 ^ (long)Constants.cl<"c",21529>()) & (long)Constants.cl<"c",21530>();
      long var8 = (var1 ^ (long)Constants.cl<"c",21531>()) & (long)Constants.cl<"c",21532>();
      super(var3, var8, 0B.8(new Object[]{var5, var6}), var4);
   }

   public _t/* $VF was: 4t*/(int var1, long var2, Map var4) {
      var2 = a ^ var2;
      long var5 = (var2 ^ (long)Constants.cl<"c",21533>()) & (long)Constants.cl<"c",21534>();
      this(var5, var1, var4, null);
   }

   public _t/* $VF was: 4t*/(int var1, char var2, int var3, int var4) {
      long var5 = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var4 << 48 >>> 48) ^ a;
      long var7 = (var5 ^ (long)Constants.cl<"c",21535>()) & (long)Constants.cl<"c",21536>();
      this(var7, var3, new HashMap(), null);
   }
}
