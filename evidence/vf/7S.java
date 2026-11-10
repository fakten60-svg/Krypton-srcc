import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.util.concurrent.Future;

public class 7S implements ChannelFutureListener {
   final 2b 0;

   _S/* $VF was: 7S*/(2b var1) {
      this.0 = var1;
   }

   public void _/* $VF was: 8*/(ChannelFuture var1) throws Exception {
      if (!var1.isSuccess()) {
         2b.7(this.0, var1.cause());
      }
   }

   public void operationComplete(Future var1) throws Exception {
      this.8((ChannelFuture)var1);
   }
}
