public class 13 {
   public static final int 8 = 0;
   public static final int 3 = 1;
   public static final int 9 = 2;
   public static final int 0 = 3;
   public static final 13 1 = new 13(1);
   public static final 13 6 = new 13(2);
   public static final 13 5 = new 13(0);
   public static final 13 7 = new 13(3);
   private int 4;

   public static 13 _/* $VF was: 6*/(int var0) {
      switch (var0) {
         case 0:
            return 5;
         case 1:
            return 1;
         case 2:
            return 6;
         case 3:
            return 7;
         default:
            throw new IllegalArgumentException("Invalid channel code: " + var0);
      }
   }

   private _3/* $VF was: 13*/(int var1) {
      this.4 = var1;
      if (var1 < 0 || var1 > 3) {
         throw new IllegalArgumentException("channels");
      }
   }

   public int _/* $VF was: 4*/() {
      return this.4;
   }

   public int _/* $VF was: 1*/() {
      return this.4 == 0 ? 2 : 1;
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = false;
      if (var1 instanceof 13) {
         13 var3 = (13)var1;
         var2 = var3.4 == this.4;
      }

      return var2;
   }

   @Override
   public int hashCode() {
      return this.4;
   }
}
