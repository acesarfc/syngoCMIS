// Source code is decompiled from a .class file using FernFlower decompiler.
package org.example.cmis.server;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import org.apache.chemistry.opencmis.commons.exceptions.CmisRuntimeException;

public class ContentRangeInputStream extends FilterInputStream {
  // private static final int BUFFER_SIZE = 4096;
   private long offset;
   private long length;
   private long remaining;

   public ContentRangeInputStream(InputStream stream, BigInteger offset, BigInteger length) {
      super(stream);
      this.offset = offset != null ? offset.longValue() : 0L;
      this.length = length != null ? length.longValue() : Long.MAX_VALUE;
      this.remaining = this.length;
      if (this.offset > 0L) {
         this.skipBytes();
      }

   }

   private void skipBytes() {
      long remainingSkipBytes = this.offset;

      try {
         while(remainingSkipBytes > 0L) {
            long skipped = super.skip(remainingSkipBytes);
            remainingSkipBytes -= skipped;
            if (skipped == 0L) {
               this.skipBytesByReading(remainingSkipBytes);
               break;
            }
         }

      } catch (IOException var5) {
         throw new CmisRuntimeException("Skipping the stream failed!", var5);
      }
   }

   private void skipBytesByReading(long remainingSkipBytes) {
      try {
         long skipped;
         for(byte[] buffer = new byte[4096]; remainingSkipBytes > 0L; remainingSkipBytes -= skipped) {
            skipped = (long)super.read(buffer, 0, (int)Math.min((long)buffer.length, remainingSkipBytes));
            if (skipped == -1L) {
               break;
            }
         }

      } catch (IOException var6) {
         throw new CmisRuntimeException("Reading the stream failed!", var6);
      }
   }

   public boolean markSupported() {
      return false;
   }

   public long skip(long n) throws IOException {
      if (this.remaining <= 0L) {
         return 0L;
      } else {
         long skipped = super.skip(n);
         this.remaining -= skipped;
         return skipped;
      }
   }

   public int available() throws IOException {
      if (this.remaining <= 0L) {
         return 0;
      } else {
         int avail = super.available();
         return this.remaining < (long)avail ? (int)this.remaining : avail;
      }
   }

   public int read() throws IOException {
      if (this.remaining <= 0L) {
         return -1;
      } else {
         --this.remaining;
         return super.read();
      }
   }

   public int read(byte[] b, int off, int len) throws IOException {
      if (this.remaining <= 0L) {
         return -1;
      } else {
         int readBytes = super.read(b, off, (int)Math.min((long)len, this.remaining));
         if (readBytes == -1) {
            return -1;
         } else {
            this.remaining -= (long)readBytes;
            return readBytes;
         }
      }
   }

   public int read(byte[] b) throws IOException {
      return this.read(b, 0, b.length);
   }
}
