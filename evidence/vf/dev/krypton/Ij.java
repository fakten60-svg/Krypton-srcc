package dev.krypton;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

public final class Ij {
   private static final Map<String, JsonObject> MODULES = load();

   private static Map<String, JsonObject> load() {
      try {
         Map var8;
         try (InputStream var0 = Ij.class.getResourceAsStream("/dev/krypton/Io/a")) {
            if (var0 == null) {
               throw new IllegalStateException("module data unavailable");
            }

            HashMap var1 = new HashMap();

            for (JsonElement var3 : JsonParser.parseReader(new InputStreamReader(var0, StandardCharsets.UTF_8)).getAsJsonArray()) {
               JsonObject var4 = var3.getAsJsonObject();
               var1.put(var4.get("class").getAsString(), var4);
            }

            var8 = Map.copyOf(var1);
         }

         return var8;
      } catch (IOException var7) {
         throw new IllegalStateException("module data unreadable", var7);
      }
   }

   public static boolean prepare(Object var0) throws ReflectiveOperationException {
      JsonObject var1 = MODULES.get(var0.getClass().getName());
      if (var1 == null) {
         return false;
      } else {
         Class var2 = Class.forName("dev.krypton.5u");
         synchronized (var0) {
            Field var4 = var2.getDeclaredField("8");
            var4.setAccessible(true);
            if (var4.getBoolean(var0)) {
               return true;
            } else {
               for (String var8 : new String[]{"8q", "8_", "0"}) {
                  Field var9 = var2.getDeclaredField(var8);
                  var9.setAccessible(true);
                  var9.set(var0, var1.getAsJsonObject("fields").get(var8).getAsString());
               }

               Field var12 = var2.getDeclaredField("1");
               var12.setAccessible(true);
               var12.setLong(var0, var1.getAsJsonObject("fields").get("1").getAsLong());
               Field var13 = var2.getDeclaredField("8k");
               var13.setAccessible(true);
               var13.set(var0, var13.getType().getEnumConstants()[var1.get("categoryOrdinal").getAsInt()]);
               JsonArray var14 = var1.getAsJsonArray("records");
               byte[][] var15 = new byte[var14.size()][];

               for (int var16 = 0; var16 < var15.length; var16++) {
                  var15[var16] = Base64.getDecoder().decode(var14.get(var16).getAsString());
               }

               Field var17 = var2.getDeclaredField("6");
               var17.setAccessible(true);
               var17.set(var0, var15);
               var4.setBoolean(var0, true);
               return true;
            }
         }
      }
   }
}
