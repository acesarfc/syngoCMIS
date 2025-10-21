// Source code is decompiled from a .class file using FernFlower decompiler.
package org.example.cmis.server;

import com.icoserve.ws.va26.client.dms.VA26_DocumentManipulationService;
import com.icoserve.ws.va26.client.qs.VA26_QueryService;
import com.icoserve.ws.va26.client.qs.WsFault;
import com.icoserve.ws.va26.client.types.DocumentFuzzySearch;
import com.icoserve.ws.va26.client.types.DocumentInfo;
import com.icoserve.ws.va26.client.types.FindGenericDocumentsRequest;
import com.icoserve.ws.va26.client.types.FindGenericDocumentsResponse;
import com.icoserve.ws.va26.client.types.GenericContainerInfo;
import com.icoserve.ws.va26.client.types.GenericDocumentFuzzySearch;
import com.icoserve.ws.va26.client.types.GenericDocumentFuzzySearchResult;
import com.icoserve.ws.va26.client.types.GenericFile;
import com.icoserve.ws.va26.client.types.GenericFileInfo;
import com.icoserve.ws.va26.client.types.GenericImportResult;
import com.icoserve.ws.va26.client.types.GetGenericContainerRequest;
import com.icoserve.ws.va26.client.types.GetGenericContainerResponse;
import com.icoserve.ws.va26.client.types.ImportGenericFileIntoOrgUnitRequest;
import com.icoserve.ws.va26.client.types.ImportGenericFileIntoOrgUnitResponse;
import com.icoserve.ws.va26.client.types.PatientSearch;
import java.math.BigInteger;
import java.rmi.RemoteException;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import org.apache.chemistry.opencmis.commons.impl.jaxb.CmisContentStreamType;
import org.apache.chemistry.opencmis.commons.impl.jaxb.CmisPropertiesType;
import org.apache.chemistry.opencmis.commons.impl.jaxb.CmisProperty;
import org.apache.chemistry.opencmis.commons.impl.jaxb.CmisPropertyId;
import org.apache.chemistry.opencmis.commons.impl.jaxb.CmisPropertyString;
import org.apache.log4j.Logger;
import org.example.cmis.server.SYNGO_TYPE;

public class SYNGO_GenericDocuments {
   private static final Logger LOG = Logger.getLogger(SYNGO_GenericDocuments.class);

   public SYNGO_GenericDocuments() {
   }

   public static String createGenericDocument(VA26_QueryService queryService, VA26_DocumentManipulationService service, String repositoryId, CmisPropertiesType properties, String folderId, CmisContentStreamType contentStream, String username) throws CmisException {
      CMIS_SYNGO_ParseID folder = new CMIS_SYNGO_ParseID(SYNGO_TYPE.FOLDER, folderId);
      LOG.info("Llamada a createGenericDocument -> carpetaRecibida: " + folderId);

      try {
         ImportGenericFileIntoOrgUnitRequest genericImport = new ImportGenericFileIntoOrgUnitRequest();
         if (contentStream.getLength() != BigInteger.ZERO || contentStream.getLength() != null) {
            genericImport.setData(contentStream.getStream());
            genericImport.setGenericFileInfo(extractGenericFileInfo(properties, contentStream));
         }

         genericImport.setDocumentInfo(extractDocumentInfo(properties));
         genericImport.setPatientSearch(SYNGO_Patients.extractPatientSearch(properties, true));
         genericImport.setGenericContainerInfo(extractGenericContainerInfo(properties));
         genericImport.setSite("DEFAULT");
         LOG.info("aaaaaaaaaaa");
         genericImport.getGenericFileInfo().setOriginator(username);
         LOG.info("bbbbbbbbb");
         if (null == folder.getType()) {
            LOG.info("createGenericDocument 1 ");
         } else {
            LOG.info("createGenericDocument 2: " + folder.getType());
            switch (folder.getType().ordinal()) {
               case 1:
                  genericImport.setOrganizationalUnitName(folder.getId());
                  break;
               case 2:
                  genericImport.getGenericContainerInfo().setContainerId(folder.getId());

                  try {
                     GetGenericContainerRequest gcReq = new GetGenericContainerRequest();
                     gcReq.setGenericContainerPk(Long.parseLong(genericImport.getGenericContainerInfo().getContainerId()));
                     GetGenericContainerResponse gcRes = queryService.getGenericContainer(gcReq);
                     if (gcRes != null && gcRes.get_return() != null) {
                        FindGenericDocumentsRequest docReq = new FindGenericDocumentsRequest();
                        GenericDocumentFuzzySearch gdFuzS = new GenericDocumentFuzzySearch();
                        gdFuzS.setMaximumResults(100L);
                        DocumentFuzzySearch docFuzSearch = new DocumentFuzzySearch();
                        docFuzSearch.setInstanceUid(gcRes.get_return().getGenericContainerUid());
                        gdFuzS.setDocumentFuzzySearch(docFuzSearch);
                        docReq.setGenericDocumentFuzzySearch(gdFuzS);
                        FindGenericDocumentsResponse docRes = queryService.findGenericDocuments(docReq);
                        if (docRes != null && docRes.get_return() == null) {
                        }

                        GenericDocumentFuzzySearchResult allDate = null;
                        GenericDocumentFuzzySearchResult[] var16 = docRes.get_return();
                        int var17 = var16.length;

                        for(int var18 = 0; var18 < var17; ++var18) {
                           GenericDocumentFuzzySearchResult document = var16[var18];
                           if (document.getGenericContainer().getId() == gcRes.get_return().getId()) {
                              allDate = document;
                              break;
                           }
                        }

                        if (allDate != null && allDate.getPatient() == null) {
                        }

                        genericImport.setPatientSearch(new PatientSearch());
                        genericImport.getPatientSearch().setPatientId("" + allDate.getPatient().getPatientId());
                        if (allDate.getGenericContainer() != null && allDate.getGenericContainer().getCodingSystemId() != null) {
                           genericImport.getGenericContainerInfo().setCodingSystemId(allDate.getGenericContainer().getCodingSystemId());
                        }
                     }
                  } catch (Exception var20) {
                  }
            }
         }

         LOG.info("Preparing Generic Import");
         ImportGenericFileIntoOrgUnitResponse importRes = service.importGenericFileIntoOrgUnit(genericImport);
         LOG.info("eeeeeeeee");
         GenericImportResult genRes = importRes.get_return();
         LOG.info("ffffffff");
         LOG.info("Created GENERIC_DOC docPK:" + genRes.getDocumentPk() + " genDocPK:" + genRes.getGenericFilePk() + " refNum:" + genRes.getReferencePointer() + " entPK:" + genRes.getEntityPk());
         return String.valueOf(genRes.getGenericFilePk());
      } catch (Exception var21) {
         LOG.info("excepcion" + var21);
         return null;
      }
   }

   private static GenericFileInfo extractGenericFileInfo(CmisPropertiesType properties, CmisContentStreamType contentStream) throws CmisException {
      if (properties != null && properties.getProperty() != null) {
         GenericFileInfo documentInfo = new GenericFileInfo();
         Iterator var3 = properties.getProperty().iterator();

         while(var3.hasNext()) {
            CmisProperty prop = (CmisProperty)var3.next();
            if (prop.getPropertyDefinitionId().equals("cmis:description")) {
               documentInfo.setDescription((String)((CmisPropertyString)prop).getValue().get(0));
            }

            if (prop.getPropertyDefinitionId().equals("cmis:name")) {
               documentInfo.setFileName((String)((CmisPropertyString)prop).getValue().get(0));
               documentInfo.setArchiveFileName(documentInfo.getFileName());
            }

            if (prop.getPropertyDefinitionId().equals("cmis:objectId")) {
               documentInfo.setFileId((String)((CmisPropertyId)prop).getValue().get(0));
            }
         }

         if (documentInfo.getArchiveFileName() == null) {
            documentInfo.setArchiveFileName(contentStream.getFilename());
            documentInfo.setFileName(contentStream.getFilename());
         }

         if (documentInfo.getFileId() == null) {
            documentInfo.setFileId(contentStream.getFilename());
         }

         documentInfo.setApplicationId(PropertiesLoaderService.APPLICATION_ID);
         return documentInfo;
      } else {
         throw new CmisException("Properties must not be empty", new CmisFaultType());
      }
   }

   private static DocumentInfo extractDocumentInfo(CmisPropertiesType properties) throws CmisException {
      if (properties != null && properties.getProperty() != null) {
         DocumentInfo documentInfo = new DocumentInfo();
         Iterator var2 = properties.getProperty().iterator();

         while(var2.hasNext()) {
            CmisProperty prop = (CmisProperty)var2.next();
            if (prop.getPropertyDefinitionId().equals("ico:documentDescription")) {
               documentInfo.setDescription((String)((CmisPropertyString)prop).getValue().get(0));
            }

            if (prop.getPropertyDefinitionId().equals("ico:accessionNumber")) {
               documentInfo.setAccessionNumber((String)((CmisPropertyString)prop).getValue().get(0));
            }
         }

         documentInfo.setCreationTimestamp(Calendar.getInstance());
         return documentInfo;
      } else {
         throw new CmisException("Properties must not be empty", new CmisFaultType());
      }
   }

   private static GenericContainerInfo extractGenericContainerInfo(CmisPropertiesType properties) throws CmisException {
      if (properties != null && properties.getProperty() != null) {
         GenericContainerInfo documentInfo = new GenericContainerInfo();
         Iterator var2 = properties.getProperty().iterator();

         while(var2.hasNext()) {
            CmisProperty prop = (CmisProperty)var2.next();
            if (prop.getPropertyDefinitionId().equals("ico:containerID")) {
               documentInfo.setContainerId((String)((CmisPropertyId)prop).getValue().get(0));
            }
         }

         return documentInfo;
      } else {
         throw new CmisException("Properties must not be empty", new CmisFaultType());
      }
   }

   public static String findGenericDocumentByName(VA26_QueryService queryService, String name) throws CmisException {
      try {
         FindGenericDocumentsRequest docReq = new FindGenericDocumentsRequest();
         GenericDocumentFuzzySearch docSearch = new GenericDocumentFuzzySearch();
         docReq.setGenericDocumentFuzzySearch(docSearch);
         docSearch.setMaximumResults(1L);
         DocumentFuzzySearch docFuzzSearch = new DocumentFuzzySearch();
         docSearch.setDocumentFuzzySearch(docFuzzSearch);
         docFuzzSearch.setDescription(name);
         FindGenericDocumentsResponse res = queryService.findGenericDocuments(docReq);
         GenericDocumentFuzzySearchResult[] docs = res.get_return();
         LOG.info("getChildren se han buscado documetons hijos:");
         if (docs != null) {
            GenericDocumentFuzzySearchResult document = docs[0];
            LOG.debug("GD ORG UNIT: " + document.getOrganizationalUnit().getName() + " GD PK: " + document.getGenericContainer().getDocumentPk());
            List<GenericFile> gds = FileBridgeRepository.findAllGenericDocumentsInGenericContainer(queryService, String.valueOf(document.getGenericContainer().getDocumentPk()), BigInteger.valueOf(1L), BigInteger.valueOf(0L));
            LOG.info("getChildren FIN buscamos genericdocuments dentro del gc: " + gds.get(0));
            if (gds != null && gds.size() > 0) {
               LOG.info("ha encontrado ficheros deentro del generic container");
               LOG.info("fichero encontrado: " + ((GenericFile)gds.get(0)).getFileId());
               return ((GenericFile)gds.get(0)).getFileId();
            }
         }
      } catch (RemoteException var9) {
         java.util.logging.Logger.getLogger(SYNGO_GenericDocuments.class.getName()).log(Level.SEVERE, (String)null, var9);
      } catch (WsFault var10) {
         java.util.logging.Logger.getLogger(SYNGO_GenericDocuments.class.getName()).log(Level.SEVERE, (String)null, var10);
      }

      return null;
   }
}
