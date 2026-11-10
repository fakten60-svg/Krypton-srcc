public class 3r {
   private static short 9 = -32763;
   private short 1 = -1;

   public void _/* $VF was: 8*/(int var1, int var2) {
      int var3 = 1 << var2 - 1;

      do {
         if ((this.1 & '耀') == 0 ^ (var1 & var3) == 0) {
            this.1 = (short)(this.1 << 1);
            this.1 = (short)(this.1 ^ 9);
         } else {
            this.1 = (short)(this.1 << 1);
         }
      } while ((var3 >>>= 1) != 0);
   }

   public short _/* $VF was: 4*/() {
      short var1 = this.1;
      this.1 = -1;
      return var1;
   }
}
