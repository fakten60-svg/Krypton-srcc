public class 3c {
   private static final int 9 = 32768;
   private static final int 1 = 32767;
   private int 5;
   private int 4;
   private int 2;
   private final int[] 3 = new int[32768];
   private int 6;

   _c/* $VF was: 3c*/() {
      this.5 = 0;
      this.4 = 0;
      this.2 = 0;
   }

   public int _/* $VF was: 4*/() {
      return this.4;
   }

   public int _/* $VF was: 4*/(int var1) {
      this.4 += var1;
      int var2 = 0;
      int var3 = this.2;
      if (var3 + var1 < 32768) {
         while (var1-- > 0) {
            var2 <<= 1;
            var2 |= this.3[var3++] != 0 ? 1 : 0;
         }
      } else {
         while (var1-- > 0) {
            var2 <<= 1;
            var2 |= this.3[var3] != 0 ? 1 : 0;
            var3 = var3 + 1 & 32767;
         }
      }

      this.2 = var3;
      return var2;
   }

   public int _/* $VF was: 5*/() {
      this.4++;
      int var1 = this.3[this.2];
      this.2 = this.2 + 1 & 32767;
      return var1;
   }

   public void _/* $VF was: 6*/(int var1) {
      int var2 = this.5;
      this.3[var2++] = var1 & 128;
      this.3[var2++] = var1 & 64;
      this.3[var2++] = var1 & 32;
      this.3[var2++] = var1 & 16;
      this.3[var2++] = var1 & 8;
      this.3[var2++] = var1 & 4;
      this.3[var2++] = var1 & 2;
      this.3[var2++] = var1 & 1;
      if (var2 == 32768) {
         this.5 = 0;
      } else {
         this.5 = var2;
      }
   }

   public void _/* $VF was: 0*/(int var1) {
      this.4 -= var1;
      this.2 -= var1;
      if (this.2 < 0) {
         this.2 += 32768;
      }
   }

   public void _/* $VF was: 1*/(int var1) {
      int var2 = var1 << 3;
      this.4 -= var2;
      this.2 -= var2;
      if (this.2 < 0) {
         this.2 += 32768;
      }
   }
}
