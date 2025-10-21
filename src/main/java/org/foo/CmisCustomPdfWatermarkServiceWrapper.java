// Source code is decompiled from a .class file using FernFlower decompiler.
package org.foo;

import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigInteger;
import javax.imageio.ImageIO;
import javax.servlet.http.HttpServletRequest;
import org.apache.chemistry.opencmis.commons.data.ContentStream;
import org.apache.chemistry.opencmis.commons.data.ExtensionsData;
import org.apache.chemistry.opencmis.commons.exceptions.CmisRuntimeException;
import org.apache.chemistry.opencmis.commons.impl.dataobjects.ContentStreamImpl;
import org.apache.chemistry.opencmis.commons.server.CallContext;
import org.apache.chemistry.opencmis.commons.server.CmisService;
import org.apache.chemistry.opencmis.commons.server.TempStoreOutputStream;
import org.apache.chemistry.opencmis.server.shared.TempStoreOutputStreamFactory;
import org.apache.chemistry.opencmis.server.shared.ThresholdOutputStream;
import org.apache.chemistry.opencmis.server.support.wrapper.AbstractCmisServiceWrapper;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.edit.PDPageContentStream;
import org.apache.pdfbox.pdmodel.graphics.xobject.PDPixelMap;
import org.apache.pdfbox.pdmodel.graphics.xobject.PDXObjectImage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CmisCustomPdfWatermarkServiceWrapper extends AbstractCmisServiceWrapper {
   private static final Logger LOG = LoggerFactory.getLogger(CmisCustomPdfWatermarkServiceWrapper.class);
   public static final String USER_FILTER_NAME = "userfilter";
   private String userToWatermark = null;

   public CmisCustomPdfWatermarkServiceWrapper(CmisService service) {
      super(service);
   }

   public void initialize(Object[] params) {
      LOG.info("Initializing the CmisCustomPdfWatermarkServiceWrapper.");
      Object[] var2 = params;
      int var3 = params.length;

      for(int var4 = 0; var4 < var3; ++var4) {
         Object parm = var2[var4];
         if (parm != null) {
            LOG.info("[CmisCustomPdfWatermarkServiceWrapper]Parameter:" + parm.toString());
            String[] parts = parm.toString().split("=");
            if ("userfilter".equalsIgnoreCase(parts[0])) {
               this.userToWatermark = parts[1];
            }
         }
      }

   }

   protected void slflog(String operation, String repositoryId) {
      if (repositoryId == null) {
         repositoryId = "<none>";
      }

      HttpServletRequest request = (HttpServletRequest)this.getCallContext().get("httpServletRequest");
      String userAgent = request.getHeader("User-Agent");
      if (userAgent == null) {
         userAgent = "<unknown>";
      }

      String binding = this.getCallContext().getBinding();
      LOG.info("Operation: {}, Repository ID: {}, Binding: {}, User Agent: {}", new Object[]{operation, repositoryId, binding, userAgent});
   }

   public ContentStream getContentStream(String repositoryId, String objectId, String streamId, BigInteger offset, BigInteger length, ExtensionsData extension) {
      this.slflog("getContentStream override from Chameleon module --------------", repositoryId);
      long startTime = System.currentTimeMillis();
      CallContext sharedContext = this.getCallContext();
      ContentStream retVal = this.getWrappedService().getContentStream(repositoryId, objectId, streamId, offset, length, extension);
      if (sharedContext.getUsername().equalsIgnoreCase(this.userToWatermark) && retVal != null && ((ContentStream)retVal).getMimeType().contains("pdf")) {
         InputStream rawStream = ((ContentStream)retVal).getStream();
         PDDocument modifiedPDF = this.watermarkPDF(rawStream);
         TempStoreOutputStreamFactory outFactory = (TempStoreOutputStreamFactory)sharedContext.get("streamFactory");
         Object out;
         if (outFactory != null) {
            out = outFactory.newOutputStream();
         } else {
            out = new ThresholdOutputStream((File)null, 4194304, -1L);
         }

         try {
            modifiedPDF.save((OutputStream)out);
            modifiedPDF.close();
            InputStream modifiedInputStream = ((TempStoreOutputStream)out).getInputStream();
            retVal = new ContentStreamImpl(((ContentStream)retVal).getFileName(), (BigInteger)null, "application/pdf", modifiedInputStream);
         } catch (Exception var16) {
            this.slflog("error transposing stream getContentStream ", var16.getMessage());
            LOG.error("Could not watermark PDF document: {}", var16.getMessage(), var16);
            throw new CmisRuntimeException("Could not watermark PDF document!");
         }
      }

      LOG.info("[CmisCustomServiceWrapper] Exiting method getContentStream. time (ms):" + (System.currentTimeMillis() - startTime));
      return (ContentStream)retVal;
   }

   public PDDocument watermarkPDF(InputStream rawStream) {
      PDDocument pdf = null;

      try {
         pdf = PDDocument.load(rawStream);
         InputStream watermarkStream = CmisCustomPdfWatermarkServiceWrapper.class.getClassLoader().getResourceAsStream("cmis.png");
         BufferedImage buffered = ImageIO.read(watermarkStream);
         this.addImageToPage(pdf, 0, 0, 0, 1.0F, buffered);
         pdf.getDocumentInformation().setTitle("Modified by fileBridge");
      } catch (Exception var5) {
         this.slflog("error watermarking pdf in getContentStream ", var5.getMessage());
      }

      return pdf;
   }

   public void addImageToPage(PDDocument document, int pdfpage, int x, int y, float scale, BufferedImage tmp_image) throws IOException {
      BufferedImage image = new BufferedImage(tmp_image.getWidth(), tmp_image.getHeight(), 6);
      image.createGraphics().drawRenderedImage(tmp_image, (AffineTransform)null);
      PDXObjectImage ximage = new PDPixelMap(document, image);
      PDPage page = (PDPage)document.getDocumentCatalog().getAllPages().get(pdfpage);
      PDPageContentStream contentStream = new PDPageContentStream(document, page, true, true);
      contentStream.drawXObject(ximage, (float)x, (float)y, (float)ximage.getWidth() * scale, (float)ximage.getHeight() * scale);
      contentStream.close();
   }
}
