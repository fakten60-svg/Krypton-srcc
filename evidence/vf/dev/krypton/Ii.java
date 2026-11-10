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
import java.util.concurrent.CompletableFuture;

public final class Ii {
   private static final Map<Integer, String[]> LABELS = new HashMap<>();
   private static Field moduleId;
   private static Field settingId;

   public static String text(Object var0, boolean var1) {
      try {
         int var2 = (moduleId.getByte(var0) & 255) << 8 | settingId.getByte(var0) & 255;
         String[] var3 = LABELS.get(var2);
         if (var3 != null) {
            return var3[var1 ? 1 : 0];
         } else {
            return var1 ? "" : "Keybind";
         }
      } catch (IllegalAccessException var4) {
         throw new IllegalStateException("Cannot read setting identifier", var4);
      }
   }

   public static void install() throws ReflectiveOperationException {
      Class var0 = Class.forName("dev.krypton.4q");
      moduleId = var0.getDeclaredField("8");
      moduleId.setAccessible(true);
      settingId = var0.getDeclaredField("4");
      settingId.setAccessible(true);

      try (InputStream var1 = Ii.class.getResourceAsStream("/dev/krypton/Io/c")) {
         if (var1 == null) {
            throw new IllegalStateException("setting labels unavailable");
         }

         for (JsonElement var3 : JsonParser.parseReader(new InputStreamReader(var1, StandardCharsets.UTF_8)).getAsJsonArray()) {
            JsonObject var4 = var3.getAsJsonObject();
            LABELS.put(
               Integer.parseInt(var4.get("id").getAsString(), 16),
               new String[]{var4.get("label").getAsString(), var4.has("description") ? var4.get("description").getAsString() : ""}
            );
         }
      } catch (IOException var14) {
         throw new IllegalStateException("setting labels unreadable", var14);
      }

      Map var15 = (Map)var0.getField("2").get(null);

      try {
         try (InputStream var16 = Ii.class.getResourceAsStream("/dev/krypton/Io/d")) {
            if (var16 == null) {
               throw new IllegalStateException("Setting metadata is missing");
            }

            for (JsonElement var5 : JsonParser.parseReader(new InputStreamReader(var16, StandardCharsets.UTF_8)).getAsJsonArray()) {
               JsonArray var6 = var5.getAsJsonArray();
               byte[][] var7 = new byte[var6.size()][];

               for (int var8 = 0; var8 < var7.length; var8++) {
                  var7[var8] = Base64.getDecoder().decode(var6.get(var8).getAsString());
               }

               int var19 = (var7[3][0] & 255) << 8 | var7[3][1] & 255;
               var15.put(var19, CompletableFuture.completedFuture(var7));
            }
         }
      } catch (IOException var12) {
         throw new IllegalStateException("setting data unreadable", var12);
      }
   }
}
