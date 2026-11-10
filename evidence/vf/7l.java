import io.netty.util.concurrent.DefaultPromise;
import io.netty.util.concurrent.EventExecutor;

public class 7l extends DefaultPromise {
   final 2b 8;

   private _l/* $VF was: 7l*/(2b var1) {
      this.8 = var1;
   }

   protected EventExecutor executor() {
      if (2b.0(this.8) == null) {
         throw new IllegalStateException();
      } else {
         return 2b.0(this.8).executor();
      }
   }

   _l/* $VF was: 7l*/(2b var1, 7S var2) {
      this(var1);
   }
}
