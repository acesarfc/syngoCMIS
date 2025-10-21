// Source code is decompiled from a .class file using FernFlower decompiler.
package org.example.cmis.server;

import java.io.IOException;
import java.io.InputStream;
import org.apache.log4j.Logger;

public class InputStreamProxy extends InputStream {
   private static final Logger LOG = Logger.getLogger(FileBridgeCmisServiceFactory.class);
   InputStream in;

   public InputStreamProxy(InputStream in) {
      this.in = in;
   }

   public void close() throws IOException {
      this.in.close();
   }

   public int read(byte[] b, int off, int len) throws IOException {
      LOG.info("read: " + b.length + " off: " + off + " len: " + len);
      int readed = this.in.read(b, off, len);
      if (readed > 0) {
         LOG.info("readed: " + new String(b, off, readed, "utf-8"));
         String stck = "";
         StackTraceElement[] var6 = Thread.currentThread().getStackTrace();
         int var7 = var6.length;

         for(int var8 = 0; var8 < var7; ++var8) {
            StackTraceElement stacktrace = var6[var8];
            stck = stck + "\n" + stacktrace.getClassName() + " " + stacktrace.getMethodName();
         }

         LOG.info(stck);
      }

      return readed;
   }

   public int read(byte[] b) throws IOException {
      LOG.info("read: " + b.length);
      return this.in.read(b);
   }

   public int read() throws IOException {
      LOG.info("read");
      return this.in.read();
   }
}
