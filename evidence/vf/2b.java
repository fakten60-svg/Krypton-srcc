import io.netty.channel.ChannelDuplexHandler;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.channel.PendingWriteQueue;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.concurrent.Future;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.net.SocketAddress;
import java.nio.channels.ConnectionPendingException;
import java.util.concurrent.TimeUnit;

public abstract class 2b extends ChannelDuplexHandler {
   private static final InternalLogger 0 = InternalLoggerFactory.getInstance(2b.class);
   private static final long 2 = 10000L;
   static final String 9 = "none";
   private final SocketAddress 3j;
   private volatile SocketAddress 4;
   private volatile long 3 = 10000L;
   private volatile ChannelHandlerContext 30;
   private PendingWriteQueue 3J;
   private boolean 7;
   private boolean 6;
   private boolean 1;
   private final 7l 5 = new 7l(this, null);
   private Future 3X;
   private final ChannelFutureListener 8 = new 7S(this);

   protected _b/* $VF was: 2b*/(SocketAddress var1) {
      this.3j = (SocketAddress)ObjectUtil.checkNotNull(var1, "proxyAddress");
   }

   public abstract String _/* $VF was: 2*/();

   public abstract String _/* $VF was: 3*/();

   public final SocketAddress _/* $VF was: 6*/() {
      return this.3j;
   }

   public final SocketAddress _/* $VF was: 9*/() {
      return this.4;
   }

   public final boolean _/* $VF was: 8*/() {
      return this.5.isSuccess();
   }

   public final Future _/* $VF was: 2*/() {
      return this.5;
   }

   public final long _/* $VF was: 8*/() {
      return this.3;
   }

   public final void _/* $VF was: 6*/(long var1) {
      if (var1 <= 0L) {
         var1 = 0L;
      }

      this.3 = var1;
   }

   public final void handlerAdded(ChannelHandlerContext var1) throws Exception {
      this.30 = var1;
      this.3(var1);
      if (var1.channel().isActive()) {
         this.1(var1);
      }
   }

   protected abstract void _/* $VF was: 3*/(ChannelHandlerContext var1) throws Exception;

   protected abstract void _/* $VF was: 7*/(ChannelHandlerContext var1) throws Exception;

   protected abstract void _/* $VF was: 9*/(ChannelHandlerContext var1) throws Exception;

   public final void connect(ChannelHandlerContext var1, SocketAddress var2, SocketAddress var3, ChannelPromise var4) throws Exception {
      if (this.4 != null) {
         var4.setFailure(new ConnectionPendingException());
      } else {
         this.4 = var2;
         var1.connect(this.3j, var3, var4);
      }
   }

   public final void channelActive(ChannelHandlerContext var1) throws Exception {
      this.1(var1);
      var1.fireChannelActive();
   }

   private void _/* $VF was: 1*/(ChannelHandlerContext var1) throws Exception {
      long var2 = this.3;
      if (var2 > 0L) {
         this.3X = var1.executor().schedule(new 72(this), var2, TimeUnit.MILLISECONDS);
      }

      Object var4 = this.8(var1);
      if (var4 != null) {
         this.6(var4);
      }

      8(var1);
   }

   protected abstract Object _/* $VF was: 8*/(ChannelHandlerContext var1) throws Exception;

   protected final void _/* $VF was: 6*/(Object var1) {
      this.30.writeAndFlush(var1).addListener(this.8);
   }

   public final void channelInactive(ChannelHandlerContext var1) throws Exception {
      if (this.7) {
         var1.fireChannelInactive();
      } else {
         this.4(new 1v(this.4("disconnected")));
      }
   }

   public final void exceptionCaught(ChannelHandlerContext var1, Throwable var2) throws Exception {
      if (this.7) {
         var1.fireExceptionCaught(var2);
      } else {
         this.4(var2);
      }
   }

   public final void channelRead(ChannelHandlerContext var1, Object var2) throws Exception {
      if (this.7) {
         this.6 = false;
         var1.fireChannelRead(var2);
      } else {
         this.6 = true;
         Throwable var3 = null;

         try {
            boolean var4 = this.2(var1, var2);
            if (var4) {
               this.1();
            }
         } catch (Throwable var8) {
            var3 = var8;
         } finally {
            ReferenceCountUtil.release(var2);
            if (var3 != null) {
               this.4(var3);
            }
         }
      }
   }

   protected abstract boolean _/* $VF was: 2*/(ChannelHandlerContext var1, Object var2) throws Exception;

   private void _/* $VF was: 1*/() {
      this.7 = true;
      this.3();
      if (!this.5.isDone()) {
         boolean var1 = true;
         var1 &= this.1();
         this.30.fireUserEventTriggered(new 3p(this.2(), this.3(), this.3j, this.4));
         var1 &= this.9();
         if (var1) {
            this.8();
            if (this.1) {
               this.30.flush();
            }

            this.5.trySuccess(this.30.channel());
         } else {
            1v var2 = new 1v("failed to remove all codec handlers added by the proxy handler; bug?");
            this.9(var2);
         }
      }
   }

   private boolean _/* $VF was: 9*/() {
      try {
         this.9(this.30);
         return true;
      } catch (Exception var2) {
         0.warn("Failed to remove proxy decoders:", var2);
         return false;
      }
   }

   private boolean _/* $VF was: 1*/() {
      try {
         this.7(this.30);
         return true;
      } catch (Exception var2) {
         0.warn("Failed to remove proxy encoders:", var2);
         return false;
      }
   }

   private void _/* $VF was: 4*/(Throwable var1) {
      this.7 = true;
      this.3();
      if (!this.5.isDone()) {
         if (!(var1 instanceof 1v)) {
            var1 = new 1v(this.4(var1.toString()), (Throwable)var1);
         }

         this.9();
         this.1();
         this.9((Throwable)var1);
      }
   }

   private void _/* $VF was: 9*/(Throwable var1) {
      this.2(var1);
      this.5.tryFailure(var1);
      this.30.fireExceptionCaught(var1);
      this.30.close();
   }

   private void _/* $VF was: 3*/() {
      if (this.3X != null) {
         this.3X.cancel(false);
         this.3X = null;
      }
   }

   protected final String _/* $VF was: 4*/(String var1) {
      if (var1 == null) {
         var1 = "";
      }

      StringBuilder var2 = new StringBuilder(128 + var1.length())
         .append(this.2())
         .append(", ")
         .append(this.3())
         .append(", ")
         .append(this.3j)
         .append(" => ")
         .append(this.4);
      if (!var1.isEmpty()) {
         var2.append(", ").append(var1);
      }

      return var2.toString();
   }

   public final void channelReadComplete(ChannelHandlerContext var1) throws Exception {
      if (this.6) {
         this.6 = false;
         8(var1);
      } else {
         var1.fireChannelReadComplete();
      }
   }

   public final void write(ChannelHandlerContext var1, Object var2, ChannelPromise var3) throws Exception {
      if (this.7) {
         this.8();
         var1.write(var2, var3);
      } else {
         this.5(var1, var2, var3);
      }
   }

   public final void flush(ChannelHandlerContext var1) throws Exception {
      if (this.7) {
         this.8();
         var1.flush();
      } else {
         this.1 = true;
      }
   }

   private static void _/* $VF was: 8*/(ChannelHandlerContext var0) {
      if (!var0.channel().config().isAutoRead()) {
         var0.read();
      }
   }

   private void _/* $VF was: 8*/() {
      if (this.3J != null) {
         this.3J.removeAndWriteAll();
         this.3J = null;
      }
   }

   private void _/* $VF was: 2*/(Throwable var1) {
      if (this.3J != null) {
         this.3J.removeAndFailAll(var1);
         this.3J = null;
      }
   }

   private void _/* $VF was: 5*/(ChannelHandlerContext var1, Object var2, ChannelPromise var3) {
      PendingWriteQueue var4 = this.3J;
      if (var4 == null) {
         this.3J = var4 = new PendingWriteQueue(var1);
      }

      var4.add(var2, var3);
   }

   static void _/* $VF was: 7*/(2b var0, Throwable var1) {
      var0.4(var1);
   }

   static 7l _/* $VF was: 0*/(2b var0) {
      return var0.5;
   }

   static ChannelHandlerContext _/* $VF was: 0*/(2b var0) {
      return var0.30;
   }
}
