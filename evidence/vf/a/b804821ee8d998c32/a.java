package a.b804821ee8d998c32;

import com.sun.jna.NativeLibrary;
import dev.krypton.Ih;
import java.util.HexFormat;

public final class a {
   public static void ensureLoaded() {
   }

   public static native void init(Class<?> var0, int var1);

   static {
      String var0 = Ih.library("e.dll").toString();
      System.load(var0);
      byte[] var1 = HexFormat.of().parseHex("FC975091AAABFF9C43BCFAD83182E408B788E088A51EDAAFD3ED71AB5C05AE64");
      NativeLibrary.getInstance(var0).getFunction("jvmtp_seed").invokeInt(new Object[]{var1, var1.length});
   }
}
