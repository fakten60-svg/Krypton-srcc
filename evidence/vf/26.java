import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPipeline;
import io.netty.handler.codec.base64.Base64;
import io.netty.handler.codec.http.DefaultFullHttpRequest;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpHeaders;
import io.netty.handler.codec.http.HttpMethod;
import io.netty.handler.codec.http.HttpResponse;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.netty.handler.codec.http.HttpUtil;
import io.netty.handler.codec.http.HttpVersion;
import io.netty.handler.codec.http.LastHttpContent;
import io.netty.util.AsciiString;
import io.netty.util.CharsetUtil;
import io.netty.util.internal.ObjectUtil;
import java.net.InetSocketAddress;
import java.net.SocketAddress;

public class 26 extends 2b {
   private static final String 2 = "http";
   private static final String 9 = "basic";
   private final 7u 0 = new 7u(null);
   private final String 6;
   private final String 4;
   private final CharSequence 8;
   private final HttpHeaders 5;
   private final boolean 1;
   private HttpResponseStatus 3;
   private HttpHeaders 7;

   public _6/* $VF was: 26*/(SocketAddress var1) {
      this(var1, null);
   }

   public _6/* $VF was: 26*/(SocketAddress var1, HttpHeaders var2) {
      this(var1, var2, false);
   }

   public _6/* $VF was: 26*/(SocketAddress var1, HttpHeaders var2, boolean var3) {
      super(var1);
      this.6 = null;
      this.4 = null;
      this.8 = null;
      this.5 = var2;
      this.1 = var3;
   }

   public _6/* $VF was: 26*/(SocketAddress var1, String var2, String var3) {
      this(var1, var2, var3, null);
   }

   public _6/* $VF was: 26*/(SocketAddress var1, String var2, String var3, HttpHeaders var4) {
      this(var1, var2, var3, var4, false);
   }

   public _6/* $VF was: 26*/(SocketAddress var1, String var2, String var3, HttpHeaders var4, boolean var5) {
      super(var1);
      this.6 = (String)ObjectUtil.checkNotNull(var2, "username");
      this.4 = (String)ObjectUtil.checkNotNull(var3, "password");
      ByteBuf var6 = Unpooled.copiedBuffer(var2 + ':' + var3, CharsetUtil.UTF_8);

      ByteBuf var7;
      try {
         var7 = Base64.encode(var6, false);
      } finally {
         var6.release();
      }

      try {
         this.8 = new AsciiString("Basic " + var7.toString(CharsetUtil.US_ASCII));
      } finally {
         var7.release();
      }

      this.5 = var4;
      this.1 = var5;
   }

   @Override
   public String _/* $VF was: 2*/() {
      return "http";
   }

   @Override
   public String _/* $VF was: 3*/() {
      return this.8 != null ? "basic" : "none";
   }

   public String _/* $VF was: 8*/() {
      return this.6;
   }

   public String _/* $VF was: 0*/() {
      return this.4;
   }

   @Override
   protected void _/* $VF was: 3*/(ChannelHandlerContext var1) throws Exception {
      ChannelPipeline var2 = var1.pipeline();
      String var3 = var1.name();
      var2.addBefore(var3, null, this.0);
   }

   @Override
   protected void _/* $VF was: 7*/(ChannelHandlerContext var1) throws Exception {
      this.0.9.removeOutboundHandler();
   }

   @Override
   protected void _/* $VF was: 9*/(ChannelHandlerContext var1) throws Exception {
      this.0.9.removeInboundHandler();
   }

   @Override
   protected Object _/* $VF was: 8*/(ChannelHandlerContext var1) throws Exception {
      InetSocketAddress var2 = (InetSocketAddress)this.9();
      String var3 = HttpUtil.formatHostnameForHttp(var2);
      int var4 = var2.getPort();
      String var5 = var3 + ":" + var4;
      String var6 = !this.1 || var4 != 80 && var4 != 443 ? var5 : var3;
      DefaultFullHttpRequest var7 = new DefaultFullHttpRequest(HttpVersion.HTTP_1_1, HttpMethod.CONNECT, var5, Unpooled.EMPTY_BUFFER, false);
      var7.headers().set(HttpHeaderNames.HOST, var6);
      if (this.8 != null) {
         var7.headers().set(HttpHeaderNames.PROXY_AUTHORIZATION, this.8);
      }

      if (this.5 != null) {
         var7.headers().add(this.5);
      }

      return var7;
   }

   @Override
   protected boolean _/* $VF was: 2*/(ChannelHandlerContext var1, Object var2) throws Exception {
      if (var2 instanceof HttpResponse) {
         if (this.3 != null) {
            throw new 12(this.4("too many responses"), null);
         }

         HttpResponse var3 = (HttpResponse)var2;
         this.3 = var3.status();
         this.7 = var3.headers();
      }

      boolean var4 = var2 instanceof LastHttpContent;
      if (var4) {
         if (this.3 == null) {
            throw new 12(this.4("missing response"), this.7);
         }

         if (this.3.code() != 200) {
            throw new 12(this.4("status: " + this.3), this.7);
         }
      }

      return var4;
   }
}
