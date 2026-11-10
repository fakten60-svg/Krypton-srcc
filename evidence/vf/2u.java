public abstract class 2u implements 1I {
   private boolean 8 = false;
   private 3i 6 = null;

   @Override
   public synchronized void _/* $VF was: 1*/(3i var1) throws 6w {
      if (!this.4()) {
         this.6 = var1;
         this.7();
         this.9(true);
      }
   }

   protected void _/* $VF was: 7*/() throws 6w {
   }

   protected void _/* $VF was: 9*/(boolean var1) {
      this.8 = var1;
   }

   @Override
   public synchronized boolean _/* $VF was: 4*/() {
      return this.8;
   }

   @Override
   public synchronized void _/* $VF was: 4*/() {
      if (this.4()) {
         this.3();
         this.9(false);
         this.6 = null;
      }
   }

   protected void _/* $VF was: 3*/() {
   }

   @Override
   public void _/* $VF was: 9*/(short[] var1, int var2, int var3) throws 6w {
      if (this.4()) {
         this.3(var1, var2, var3);
      }
   }

   protected void _/* $VF was: 3*/(short[] var1, int var2, int var3) throws 6w {
   }

   @Override
   public void _/* $VF was: 2*/() {
      if (this.4()) {
         this.5();
      }
   }

   protected void _/* $VF was: 5*/() {
   }

   protected 3i _/* $VF was: 4*/() {
      return this.6;
   }
}
