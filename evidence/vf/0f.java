import java.io.PrintWriter;

public class 0f {
   public static void main(String[] var0) {
      long var2 = System.currentTimeMillis();
      int var4 = var0.length + 1;
      String[] var1 = new String[var4];
      var1[0] = "jlc";

      for (int var5 = 0; var5 < var0.length; var5++) {
         var1[var5 + 1] = var0[var5];
      }

      73 var11 = new 73();
      if (!var11.5(var1)) {
         System.exit(1);
      }

      7_ var6 = new 7_();
      int var7 = var11.4 ? var11.2 : 0;
      0j var8 = new 0j(new PrintWriter(System.out, true), var7);

      try {
         var6.3(var11.3, var11.7, var8);
      } catch (6w var10) {
         System.err.println("Convertion failure: " + var10);
      }

      System.exit(0);
   }
}
