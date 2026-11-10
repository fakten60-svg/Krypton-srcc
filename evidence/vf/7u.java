import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandler;
import io.netty.channel.ChannelOutboundHandler;
import io.netty.channel.ChannelPromise;
import io.netty.handler.codec.http.HttpClientCodec;
import java.net.SocketAddress;

public class 7u implements ChannelInboundHandler, ChannelOutboundHandler {
   final HttpClientCodec 9 = new HttpClientCodec();

   private _u/* $VF was: 7u*/() {
   }

   public void handlerAdded(ChannelHandlerContext var1) throws Exception {
      this.9.handlerAdded(var1);
   }

   public void handlerRemoved(ChannelHandlerContext var1) throws Exception {
      this.9.handlerRemoved(var1);
   }

   public void exceptionCaught(ChannelHandlerContext var1, Throwable var2) throws Exception {
      this.9.exceptionCaught(var1, var2);
   }

   public void channelRegistered(ChannelHandlerContext var1) throws Exception {
      this.9.channelRegistered(var1);
   }

   public void channelUnregistered(ChannelHandlerContext var1) throws Exception {
      this.9.channelUnregistered(var1);
   }

   public void channelActive(ChannelHandlerContext var1) throws Exception {
      this.9.channelActive(var1);
   }

   public void channelInactive(ChannelHandlerContext var1) throws Exception {
      this.9.channelInactive(var1);
   }

   public void channelRead(ChannelHandlerContext var1, Object var2) throws Exception {
      this.9.channelRead(var1, var2);
   }

   public void channelReadComplete(ChannelHandlerContext var1) throws Exception {
      this.9.channelReadComplete(var1);
   }

   public void userEventTriggered(ChannelHandlerContext var1, Object var2) throws Exception {
      this.9.userEventTriggered(var1, var2);
   }

   public void channelWritabilityChanged(ChannelHandlerContext var1) throws Exception {
      this.9.channelWritabilityChanged(var1);
   }

   public void bind(ChannelHandlerContext var1, SocketAddress var2, ChannelPromise var3) throws Exception {
      this.9.bind(var1, var2, var3);
   }

   public void connect(ChannelHandlerContext var1, SocketAddress var2, SocketAddress var3, ChannelPromise var4) throws Exception {
      this.9.connect(var1, var2, var3, var4);
   }

   public void disconnect(ChannelHandlerContext var1, ChannelPromise var2) throws Exception {
      this.9.disconnect(var1, var2);
   }

   public void close(ChannelHandlerContext var1, ChannelPromise var2) throws Exception {
      this.9.close(var1, var2);
   }

   public void deregister(ChannelHandlerContext var1, ChannelPromise var2) throws Exception {
      this.9.deregister(var1, var2);
   }

   public void read(ChannelHandlerContext var1) throws Exception {
      this.9.read(var1);
   }

   public void write(ChannelHandlerContext var1, Object var2, ChannelPromise var3) throws Exception {
      this.9.write(var1, var2, var3);
   }

   public void flush(ChannelHandlerContext var1) throws Exception {
      this.9.flush(var1);
   }

   _u/* $VF was: 7u*/(1P var1) {
      this();
   }
}
