public class 6t implements 9M {
   protected 5o 7;
   protected 1e 8;
   protected 97 2;
   protected 97 9;
   protected 0k 1;
   protected int 5;
   protected int 3;
   protected int 0;
   protected 0b[] 6;
   protected 3r 4 = null;

   public _t/* $VF was: 6t*/() {
      this.4 = new 3r();
   }

   public void _/* $VF was: 5*/(5o var1, 1e var2, 97 var3, 97 var4, 0k var5, int var6) {
      this.7 = var1;
      this.8 = var2;
      this.2 = var3;
      this.9 = var4;
      this.1 = var5;
      this.5 = var6;
   }

   @Override
   public void _/* $VF was: 5*/() throws 6O {
      this.0 = this.8.7();
      this.6 = new 0b[32];
      this.3 = this.8.6();
      this.9();
      this.0();
      this.6();
      if (this.4 != null || this.8.3()) {
         this.1();
         this.2();
      }
   }

   protected void _/* $VF was: 9*/() {
      if (this.3 == 3) {
         for (int var1 = 0; var1 < this.0; var1++) {
            this.6[var1] = new 06(var1);
         }
      } else if (this.3 == 1) {
         int var2;
         for (var2 = 0; var2 < this.8.5(); var2++) {
            this.6[var2] = new 0c(var2);
         }

         while (var2 < this.0) {
            this.6[var2] = new 0S(var2);
            var2++;
         }
      } else {
         for (int var3 = 0; var3 < this.0; var3++) {
            this.6[var3] = new 0c(var3);
         }
      }
   }

   protected void _/* $VF was: 0*/() throws 6O {
      for (int var1 = 0; var1 < this.0; var1++) {
         this.6[var1].1(this.7, this.8, this.4);
      }
   }

   protected void _/* $VF was: 6*/() {
   }

   protected void _/* $VF was: 1*/() {
      for (int var1 = 0; var1 < this.0; var1++) {
         this.6[var1].4(this.7, this.8);
      }
   }

   protected void _/* $VF was: 2*/() {
      boolean var1 = false;
      boolean var2 = false;
      int var3 = this.8.6();

      do {
         for (int var4 = 0; var4 < this.0; var4++) {
            var1 = this.6[var4].7(this.7);
         }

         do {
            for (int var5 = 0; var5 < this.0; var5++) {
               var2 = this.6[var5].5(this.5, this.2, this.9);
            }

            this.2.6z(this.1);
            if (this.5 == 0 && var3 != 3) {
               this.9.6z(this.1);
            }
         } while (!var2);
      } while (!var1);
   }
}
