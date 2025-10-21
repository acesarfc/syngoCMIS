// Source code is decompiled from a .class file using FernFlower decompiler.
package org.example.cmis.server;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import javax.activation.DataSource;
import javax.activation.MimetypesFileTypeMap;
import org.apache.log4j.Logger;

public class InputStreamDataSource implements DataSource {
   private static final Logger LOG = Logger.getLogger(FileBridgeCmisServiceFactory.class);
   private final String name;
   private final InputStream in;

   public InputStreamDataSource(InputStream inputStream, String name) {
      this.name = name;
      this.in = inputStream;
   }

   public String getContentType() {
      LOG.info("getContentType()");
      return (new MimetypesFileTypeMap()).getContentType(this.name);
   }

   public InputStream getInputStream() throws IOException {
      LOG.info("getInputStream()");
      return this.in;
   }

   public String getName() {
      LOG.info("getName()");
      return this.name;
   }

   public OutputStream getOutputStream() throws IOException {
      LOG.info("getOutputStream()");
      throw new IOException("Read-only data");
   }
}
