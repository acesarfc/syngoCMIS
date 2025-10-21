// Source code is decompiled from a .class file using FernFlower decompiler.
package org.example.cmis.server;

import com.icoserve.ws.va26.client.types.Attachment;
import com.icoserve.ws.va26.client.types.GenericManipulationAttributes;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.activation.DataHandler;
import javax.activation.DataSource;
import org.apache.axiom.attachments.ByteArrayDataSource;
import org.apache.chemistry.opencmis.commons.impl.jaxb.CmisContentStreamType;

public class SYNGO_ContentStream {
   public SYNGO_ContentStream() {
   }

   public static GenericManipulationAttributes getGenericManipulationAttributes() {
      GenericManipulationAttributes toReturn = new GenericManipulationAttributes();
      toReturn.setColumns(1024);
      toReturn.setRows(1024);
      return toReturn;
   }

   public static void streamAttachments(Attachment in, Attachment out) {
      streamAttachments(in, out, (CmisContentStreamType)null);
   }

   public static void streamAttachments(Attachment in, Attachment out, CmisContentStreamType toReturn) {
      try {
         out.setExtension(in.getExtension());
         out.setFileName(in.getFileName());
         if (in.getExtension().equals("txt21231")) {
            String example = "asdfaFASJHFKLahfasf";
            InputStream inputStream = in.getData().getInputStream();
            ByteArrayOutputStream buffer = new ByteArrayOutputStream();

            try {
               byte[] data = new byte[16384];

               int nRead;
               while((nRead = inputStream.read(data, 0, data.length)) != -1) {
                  System.out.println("readed: " + new String(data, 0, nRead));
                  buffer.write(data, 0, nRead);
               }

               buffer.flush();
               inputStream.close();
            } catch (IOException var8) {
            }

            byte[] buff2 = example.getBytes();
            DataSource ds = new ByteArrayDataSource(example.getBytes());
            System.out.println(ds.getContentType() + " " + ds.getName());
            out.setData(new DataHandler(ds));
            if (toReturn != null) {
               toReturn.setLength(BigInteger.valueOf((long)buff2.length));
            }
         } else {
            DataSource ds = new InputStreamDataSource(new InputStreamProxy(in.getData().getInputStream()), "application/octet-stream");
            out.setData(new DataHandler(ds));
         }
      } catch (IOException var9) {
         Logger.getLogger(SYNGO_ContentStream.class.getName()).log(Level.SEVERE, (String)null, var9);
      }

   }
}
