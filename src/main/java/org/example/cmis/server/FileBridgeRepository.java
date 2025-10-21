// Source code is decompiled from a .class file using FernFlower decompiler.
package org.example.cmis.server;

import com.icoserve.ws.va26.client.dms.VA26_DocumentManipulationService;
import com.icoserve.ws.va26.client.dms.VA26_DocumentManipulationServiceStub;
import com.icoserve.ws.va26.client.oas.VA26_OrganizationalUnitAdministrationService;
import com.icoserve.ws.va26.client.oas.WsFault;
import com.icoserve.ws.va26.client.qs.VA26_QueryService;
import com.icoserve.ws.va26.client.qs.VA26_QueryServiceStub;
import com.icoserve.ws.va26.client.types.Attachment;
import com.icoserve.ws.va26.client.types.CreateOrganizationalUnitRequest;
import com.icoserve.ws.va26.client.types.DeleteGenericFileRequest;
import com.icoserve.ws.va26.client.types.DeleteGenericFileResponse;
import com.icoserve.ws.va26.client.types.DeleteOrganizationalUnitRequest;
import com.icoserve.ws.va26.client.types.DeleteOrganizationalUnitResponse;
import com.icoserve.ws.va26.client.types.DocumentFuzzySearch;
import com.icoserve.ws.va26.client.types.FindGenericDocumentsRequest;
import com.icoserve.ws.va26.client.types.FindGenericDocumentsResponse;
import com.icoserve.ws.va26.client.types.FindOrganizationalUnitsRequest;
import com.icoserve.ws.va26.client.types.FindOrganizationalUnitsResponse;
import com.icoserve.ws.va26.client.types.GenericContainer;
import com.icoserve.ws.va26.client.types.GenericDocumentFuzzySearch;
import com.icoserve.ws.va26.client.types.GenericDocumentFuzzySearchResult;
import com.icoserve.ws.va26.client.types.GenericFile;
import com.icoserve.ws.va26.client.types.GenericManipulationAttributes;
import com.icoserve.ws.va26.client.types.GetGenericFileRequest;
import com.icoserve.ws.va26.client.types.GetGenericFileResponse;
import com.icoserve.ws.va26.client.types.GetGenericFilesForGenericContainerRequest;
import com.icoserve.ws.va26.client.types.GetGenericFilesForGenericContainerResponse;
import com.icoserve.ws.va26.client.types.GetOrganizationalUnitRequest;
import com.icoserve.ws.va26.client.types.GetOrganizationalUnitResponse;
import com.icoserve.ws.va26.client.types.GetOrganizationalUnitRolesForUserRequest;
import com.icoserve.ws.va26.client.types.GetOrganizationalUnitRolesForUserResponse;
import com.icoserve.ws.va26.client.types.GetRolesRequest;
import com.icoserve.ws.va26.client.types.GetRolesResponse;
import com.icoserve.ws.va26.client.types.OrganizationalUnit;
import com.icoserve.ws.va26.client.types.OrganizationalUnitInsert;
import com.icoserve.ws.va26.client.types.OrganizationalUnitSearch;
import com.icoserve.ws.va26.client.types.OrganizationalUnitUpdate;
import com.icoserve.ws.va26.client.types.RemoveAllOrganizationalUnitRolesForUserRequest;
import com.icoserve.ws.va26.client.types.RenderGenericFileRequest;
import com.icoserve.ws.va26.client.types.RenderGenericFileResponse;
import com.icoserve.ws.va26.client.types.Role;
import com.icoserve.ws.va26.client.types.SetOrganizationalUnitRolesForUserRequest;
import com.icoserve.ws.va26.client.types.UpdateOrganizationalUnitRequest;
import com.icoserve.ws.va26.client.uas.VA26_UserAdministrationService;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigInteger;
import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.logging.Level;
import java.util.regex.Pattern;
import javax.activation.MimeType;
import javax.activation.MimeTypeParseException;
import javax.xml.stream.XMLStreamException;
import org.apache.axis2.AxisFault;
import org.apache.chemistry.opencmis.commons.data.Acl;
import org.apache.chemistry.opencmis.commons.data.AllowableActions;
import org.apache.chemistry.opencmis.commons.data.ContentStream;
import org.apache.chemistry.opencmis.commons.data.FailedToDeleteData;
import org.apache.chemistry.opencmis.commons.data.ObjectData;
import org.apache.chemistry.opencmis.commons.data.ObjectInFolderData;
import org.apache.chemistry.opencmis.commons.data.ObjectInFolderList;
import org.apache.chemistry.opencmis.commons.data.ObjectParentData;
import org.apache.chemistry.opencmis.commons.data.PermissionMapping;
import org.apache.chemistry.opencmis.commons.data.Properties;
import org.apache.chemistry.opencmis.commons.data.PropertyData;
import org.apache.chemistry.opencmis.commons.data.RepositoryInfo;
import org.apache.chemistry.opencmis.commons.definitions.PermissionDefinition;
import org.apache.chemistry.opencmis.commons.definitions.PropertyDefinition;
import org.apache.chemistry.opencmis.commons.definitions.TypeDefinition;
import org.apache.chemistry.opencmis.commons.definitions.TypeDefinitionContainer;
import org.apache.chemistry.opencmis.commons.definitions.TypeDefinitionList;
import org.apache.chemistry.opencmis.commons.enums.AclPropagation;
import org.apache.chemistry.opencmis.commons.enums.Action;
import org.apache.chemistry.opencmis.commons.enums.BaseTypeId;
import org.apache.chemistry.opencmis.commons.enums.CapabilityAcl;
import org.apache.chemistry.opencmis.commons.enums.CapabilityChanges;
import org.apache.chemistry.opencmis.commons.enums.CapabilityContentStreamUpdates;
import org.apache.chemistry.opencmis.commons.enums.CapabilityJoin;
import org.apache.chemistry.opencmis.commons.enums.CapabilityOrderBy;
import org.apache.chemistry.opencmis.commons.enums.CapabilityQuery;
import org.apache.chemistry.opencmis.commons.enums.CapabilityRenditions;
import org.apache.chemistry.opencmis.commons.enums.CmisVersion;
import org.apache.chemistry.opencmis.commons.enums.SupportedPermissions;
import org.apache.chemistry.opencmis.commons.enums.Updatability;
import org.apache.chemistry.opencmis.commons.enums.VersioningState;
import org.apache.chemistry.opencmis.commons.exceptions.CmisBaseException;
import org.apache.chemistry.opencmis.commons.exceptions.CmisConstraintException;
import org.apache.chemistry.opencmis.commons.exceptions.CmisContentAlreadyExistsException;
import org.apache.chemistry.opencmis.commons.exceptions.CmisInvalidArgumentException;
import org.apache.chemistry.opencmis.commons.exceptions.CmisNameConstraintViolationException;
import org.apache.chemistry.opencmis.commons.exceptions.CmisObjectNotFoundException;
import org.apache.chemistry.opencmis.commons.exceptions.CmisPermissionDeniedException;
import org.apache.chemistry.opencmis.commons.exceptions.CmisRuntimeException;
import org.apache.chemistry.opencmis.commons.exceptions.CmisStorageException;
import org.apache.chemistry.opencmis.commons.exceptions.CmisStreamNotSupportedException;
import org.apache.chemistry.opencmis.commons.impl.IOUtils;
import org.apache.chemistry.opencmis.commons.impl.WSConverter;
import org.apache.chemistry.opencmis.commons.impl.dataobjects.AccessControlEntryImpl;
import org.apache.chemistry.opencmis.commons.impl.dataobjects.AccessControlListImpl;
import org.apache.chemistry.opencmis.commons.impl.dataobjects.AccessControlPrincipalDataImpl;
import org.apache.chemistry.opencmis.commons.impl.dataobjects.AclCapabilitiesDataImpl;
import org.apache.chemistry.opencmis.commons.impl.dataobjects.AllowableActionsImpl;
import org.apache.chemistry.opencmis.commons.impl.dataobjects.CreatablePropertyTypesImpl;
import org.apache.chemistry.opencmis.commons.impl.dataobjects.FailedToDeleteDataImpl;
import org.apache.chemistry.opencmis.commons.impl.dataobjects.NewTypeSettableAttributesImpl;
import org.apache.chemistry.opencmis.commons.impl.dataobjects.ObjectDataImpl;
import org.apache.chemistry.opencmis.commons.impl.dataobjects.ObjectInFolderDataImpl;
import org.apache.chemistry.opencmis.commons.impl.dataobjects.ObjectInFolderListImpl;
import org.apache.chemistry.opencmis.commons.impl.dataobjects.ObjectParentDataImpl;
import org.apache.chemistry.opencmis.commons.impl.dataobjects.PermissionDefinitionDataImpl;
import org.apache.chemistry.opencmis.commons.impl.dataobjects.PermissionMappingDataImpl;
import org.apache.chemistry.opencmis.commons.impl.dataobjects.PropertiesImpl;
import org.apache.chemistry.opencmis.commons.impl.dataobjects.PropertyBooleanImpl;
import org.apache.chemistry.opencmis.commons.impl.dataobjects.PropertyDateTimeImpl;
import org.apache.chemistry.opencmis.commons.impl.dataobjects.PropertyIdImpl;
import org.apache.chemistry.opencmis.commons.impl.dataobjects.PropertyIntegerImpl;
import org.apache.chemistry.opencmis.commons.impl.dataobjects.PropertyStringImpl;
import org.apache.chemistry.opencmis.commons.impl.dataobjects.RepositoryCapabilitiesImpl;
import org.apache.chemistry.opencmis.commons.impl.dataobjects.RepositoryInfoImpl;
import org.apache.chemistry.opencmis.commons.impl.jaxb.CmisContentStreamType;
import org.apache.chemistry.opencmis.commons.impl.jaxb.CmisPropertiesType;
import org.apache.chemistry.opencmis.commons.impl.server.ObjectInfoImpl;
import org.apache.chemistry.opencmis.commons.server.CallContext;
import org.apache.chemistry.opencmis.commons.server.ObjectInfoHandler;
import org.apache.chemistry.opencmis.commons.spi.Holder;
import org.apache.log4j.Logger;
import org.example.cmis.server.SYNGO_TYPE;
import org.mortbay.log.Log;

public class FileBridgeRepository {
   private static final Logger LOG = Logger.getLogger(FileBridgeCmisServiceFactory.class);
   public static final String REMOVED_FOLDER = "<DELETED>";
   public static final String sUSERNAME = "cmis";
   public static final String sPASSWORD = "$cmis";
   private static final String USER_UNKNOWN = "<unknown>";
   private static final int BUFFER_SIZE = 65536;
   private static final Pattern IN_FOLDER_QUERY_PATTERN = Pattern.compile("(?i)select\\s+.+\\s+from\\s+(\\S*).*\\s+where\\s+in_folder\\('(.*)'\\)");
   private final String repositoryId;
   private final FileBridgeTypeManager typeManager;
   private final Map<String, Boolean> readWriteUserMap;
   private final RepositoryInfo repositoryInfo10;
   private final RepositoryInfo repositoryInfo11;
   private SyngoGetPropertyValues config = new SyngoGetPropertyValues();
   private SYNGO_VA26_Servicios syngoService = new SYNGO_VA26_Servicios();

   public FileBridgeRepository(String repositoryId, String rootPath, FileBridgeTypeManager typeManager) {
      LOG.info("Inicio constructor FileBridgeRepository");
      if (repositoryId != null && repositoryId.trim().length() != 0) {
         this.repositoryId = repositoryId;
         if (rootPath != null && rootPath.trim().length() != 0) {
            this.typeManager = typeManager;
            this.readWriteUserMap = new HashMap();
            this.repositoryInfo10 = this.createRepositoryInfo(CmisVersion.CMIS_1_0);
            this.repositoryInfo11 = this.createRepositoryInfo(CmisVersion.CMIS_1_1);

            try {
               this.config.cargarProperties();
               this.syngoService.agregarFicheroConfiguracion(this.config);
            } catch (IOException var17) {
               throw new IllegalArgumentException("Problemas con el fichero de configuracion.");
            }

            try {
               LOG.info("buscamos carpeta raiz");
               ObjectData o = this.comprobarCarpetaSyngo((CallContext)null, (Set)null, PropertiesLoaderService.ORG_UNIT_ROOT, false, false, false, (ObjectInfoHandler)null);
               LOG.info("fin comprobar carpeta raiz");
               if (o == null) {
                  LOG.info("carpeta raiz no existe");

                  try {
                     VA26_OrganizationalUnitAdministrationService service = this.syngoService.createOrganizationalUnitServiceStub("cmis", "$cmis");
                     CreateOrganizationalUnitRequest createReq = new CreateOrganizationalUnitRequest();
                     OrganizationalUnitInsert orgInsert = new OrganizationalUnitInsert();
                     orgInsert.setParentOrganizationalUnit((String)null);
                     orgInsert.setParentOrganizationalUnit((String)null);
                     orgInsert.setAlternateName(PropertiesLoaderService.ORG_UNIT_ROOT);
                     orgInsert.setDescription(PropertiesLoaderService.ORG_UNIT_ROOT);
                     createReq.setName(PropertiesLoaderService.ORG_UNIT_ROOT);
                     createReq.setOrganizationalUnitInsert(orgInsert);
                     createReq.getOrganizationalUnitInsert().setAlternateName("cmis");
                     orgInsert.setChainName(PropertiesLoaderService.CHAIN_NAME);
                     service.createOrganizationalUnit(createReq);
                     LOG.info("FOLDER Creado: " + createReq.getName());
                     VA26_UserAdministrationService userService = this.syngoService.createUserAdministrationService("cmis", "$cmis");
                     GetRolesRequest grr = new GetRolesRequest();
                     GetRolesResponse grRes = userService.getRoles(grr);
                     SetOrganizationalUnitRolesForUserRequest orgRoleUserReq = new SetOrganizationalUnitRolesForUserRequest();
                     orgRoleUserReq.setOrganizationalUnitName(PropertiesLoaderService.ORG_UNIT_ROOT);
                     orgRoleUserReq.setLogin("cmis");
                     Role[] var13 = grRes.get_return();
                     int var14 = var13.length;

                     for(int var15 = 0; var15 < var14; ++var15) {
                        Role role = var13[var15];
                        if (role != null) {
                           orgRoleUserReq.addRoleNames(role.getName());
                        }
                     }

                     userService.setOrganizationalUnitRolesForUser(orgRoleUserReq);
                     LOG.info("FIN de createFolder raiz ");
                  } catch (Exception var18) {
                     if (var18 instanceof WsFault) {
                        WsFault ws = (WsFault)var18;
                        LOG.debug(ws.getFaultMessage().getWsFault().getMessage() + " " + ws.getFaultMessage().getWsFault().getReason());
                     }

                     LOG.debug(var18.toString(), var18);
                     throw new CmisObjectNotFoundException(var18.getMessage());
                  }
               }
            } catch (CmisException var19) {
               throw new IllegalArgumentException("Cannot access to root folder");
            }

            LOG.info("Fin constructor FileBridgeRepository");
         } else {
            throw new IllegalArgumentException("Invalid root folder!");
         }
      } else {
         throw new IllegalArgumentException("Invalid repository id!");
      }
   }

   private RepositoryInfo createRepositoryInfo(CmisVersion cmisVersion) {
      assert cmisVersion != null;

      LOG.info("Inicio createRepositoryInfo");
      RepositoryInfoImpl repositoryInfo = new RepositoryInfoImpl();
      repositoryInfo.setId(this.repositoryId);
      repositoryInfo.setName(this.repositoryId);
      repositoryInfo.setDescription(this.repositoryId);
      repositoryInfo.setCmisVersionSupported(cmisVersion.value());
      repositoryInfo.setProductName("FileBridge Server");
      repositoryInfo.setProductVersion("1.0");
      repositoryInfo.setVendorName("My Company");
      repositoryInfo.setRootFolder(PropertiesLoaderService.ORG_UNIT_ROOT);
      repositoryInfo.setThinClientUri("");
      repositoryInfo.setChangesIncomplete(true);
      RepositoryCapabilitiesImpl capabilities = new RepositoryCapabilitiesImpl();
      capabilities.setCapabilityAcl(CapabilityAcl.DISCOVER);
      capabilities.setAllVersionsSearchable(false);
      capabilities.setCapabilityJoin(CapabilityJoin.NONE);
      capabilities.setSupportsMultifiling(false);
      capabilities.setSupportsUnfiling(false);
      capabilities.setSupportsVersionSpecificFiling(false);
      capabilities.setIsPwcSearchable(false);
      capabilities.setIsPwcUpdatable(false);
      capabilities.setCapabilityQuery(CapabilityQuery.METADATAONLY);
      capabilities.setCapabilityChanges(CapabilityChanges.NONE);
      capabilities.setCapabilityContentStreamUpdates(CapabilityContentStreamUpdates.ANYTIME);
      capabilities.setSupportsGetDescendants(true);
      capabilities.setSupportsGetFolderTree(true);
      capabilities.setCapabilityRendition(CapabilityRenditions.NONE);
      if (cmisVersion != CmisVersion.CMIS_1_0) {
         capabilities.setCapabilityOrderBy(CapabilityOrderBy.NONE);
         NewTypeSettableAttributesImpl typeSetAttributes = new NewTypeSettableAttributesImpl();
         typeSetAttributes.setCanSetControllableAcl(false);
         typeSetAttributes.setCanSetControllablePolicy(false);
         typeSetAttributes.setCanSetCreatable(false);
         typeSetAttributes.setCanSetDescription(false);
         typeSetAttributes.setCanSetDisplayName(false);
         typeSetAttributes.setCanSetFileable(false);
         typeSetAttributes.setCanSetFulltextIndexed(false);
         typeSetAttributes.setCanSetId(false);
         typeSetAttributes.setCanSetIncludedInSupertypeQuery(false);
         typeSetAttributes.setCanSetLocalName(false);
         typeSetAttributes.setCanSetLocalNamespace(false);
         typeSetAttributes.setCanSetQueryable(false);
         typeSetAttributes.setCanSetQueryName(false);
         capabilities.setNewTypeSettableAttributes(typeSetAttributes);
         CreatablePropertyTypesImpl creatablePropertyTypes = new CreatablePropertyTypesImpl();
         capabilities.setCreatablePropertyTypes(creatablePropertyTypes);
      }

      repositoryInfo.setCapabilities(capabilities);
      AclCapabilitiesDataImpl aclCapability = new AclCapabilitiesDataImpl();
      aclCapability.setSupportedPermissions(SupportedPermissions.BASIC);
      aclCapability.setAclPropagation(AclPropagation.OBJECTONLY);
      List<PermissionDefinition> permissions = new ArrayList();
      permissions.add(this.createPermission("cmis:read", "Read"));
      permissions.add(this.createPermission("cmis:write", "Write"));
      permissions.add(this.createPermission("cmis:all", "All"));
      aclCapability.setPermissionDefinitionData(permissions);
      List<PermissionMapping> list = new ArrayList();
      list.add(this.createMapping("canCreateDocument.Folder", "cmis:read"));
      list.add(this.createMapping("canCreateFolder.Folder", "cmis:read"));
      list.add(this.createMapping("canDeleteContent.Document", "cmis:write"));
      list.add(this.createMapping("canDelete.Object", "cmis:all"));
      list.add(this.createMapping("canDeleteTree.Folder", "cmis:all"));
      list.add(this.createMapping("canGetACL.Object", "cmis:read"));
      list.add(this.createMapping("canGetAllVersions.VersionSeries", "cmis:read"));
      list.add(this.createMapping("canGetChildren.Folder", "cmis:read"));
      list.add(this.createMapping("canGetDescendents.Folder", "cmis:read"));
      list.add(this.createMapping("canGetFolderParent.Object", "cmis:read"));
      list.add(this.createMapping("canGetParents.Folder", "cmis:read"));
      list.add(this.createMapping("canGetProperties.Object", "cmis:read"));
      list.add(this.createMapping("canMove.Object", "cmis:write"));
      list.add(this.createMapping("canMove.Source", "cmis:read"));
      list.add(this.createMapping("canMove.Target", "cmis:write"));
      list.add(this.createMapping("canSetContent.Document", "cmis:write"));
      list.add(this.createMapping("canUpdateProperties.Object", "cmis:write"));
      list.add(this.createMapping("canViewContent.Object", "cmis:read"));
      Map<String, PermissionMapping> map = new LinkedHashMap();
      Iterator var8 = list.iterator();

      while(var8.hasNext()) {
         PermissionMapping pm = (PermissionMapping)var8.next();
         map.put(pm.getKey(), pm);
      }

      aclCapability.setPermissionMappingData(map);
      repositoryInfo.setAclCapabilities(aclCapability);
      LOG.info("Fin createRepositoryInfo");
      return repositoryInfo;
   }

   private PermissionDefinition createPermission(String permission, String description) {
      PermissionDefinitionDataImpl pd = new PermissionDefinitionDataImpl();
      pd.setId(permission);
      pd.setDescription(description);
      return pd;
   }

   private PermissionMapping createMapping(String key, String permission) {
      PermissionMappingDataImpl pm = new PermissionMappingDataImpl();
      pm.setKey(key);
      pm.setPermissions(Collections.singletonList(permission));
      return pm;
   }

   public String getRepositoryId() {
      return this.repositoryId;
   }

   public void setUserReadOnly(String user) {
      if (user != null && user.length() != 0) {
         this.readWriteUserMap.put(user, true);
      }
   }

   public void setUserReadWrite(String user) {
      if (user != null && user.length() != 0) {
         this.readWriteUserMap.put(user, false);
      }
   }

   public RepositoryInfo getRepositoryInfo(CallContext context) {
      LOG.info("Inicio getRepositoryInfo");
      this.checkUser(context, false);
      if (context.getCmisVersion() == CmisVersion.CMIS_1_0) {
         LOG.info("Fin getRepositoryInfo");
         return this.repositoryInfo10;
      } else {
         LOG.info("Fin getRepositoryInfo");
         return this.repositoryInfo11;
      }
   }

   public TypeDefinitionList getTypeChildren(CallContext context, String typeId, Boolean includePropertyDefinitions, BigInteger maxItems, BigInteger skipCount) {
      LOG.info("Inicio getTypeChildren");
      this.checkUser(context, false);
      LOG.info("Fin getTypeChildren");
      return this.typeManager.getTypeChildren(context, typeId, includePropertyDefinitions, maxItems, skipCount);
   }

   public List<TypeDefinitionContainer> getTypeDescendants(CallContext context, String typeId, BigInteger depth, Boolean includePropertyDefinitions) {
      LOG.info("Inicio getTypeDescendants");
      this.checkUser(context, false);
      LOG.info("Fin getTypeDescendants");
      return this.typeManager.getTypeDescendants(context, typeId, depth, includePropertyDefinitions);
   }

   public TypeDefinition getTypeDefinition(CallContext context, String typeId) {
      LOG.info("Inicio getTypeDefinition");
      this.checkUser(context, false);
      LOG.info("Fin getTypeDefinition");
      return this.typeManager.getTypeDefinition(context, typeId);
   }

   public String createDocument(CallContext context, Properties properties, String folderId, ContentStream contentStream, VersioningState versioningState) {
      LOG.info("Inicio createDocument");
      this.checkNewProperties(properties, BaseTypeId.CMIS_DOCUMENT);

      try {
         this.checkUser(context, true);
         LOG.info("Llamada a createDocument");
         String docName = null;
         VA26_DocumentManipulationService service = this.syngoService.createDocumentManipulationServiceStub("cmis", "$cmis");
         VA26_QueryService queryService = this.syngoService.createQueryServiceStub("cmis", "$cmis");
         if (properties == null) {
            throw new CmisObjectNotFoundException("Properties must not be empty");
         } else {
            docName = FileBridgeUtils.getStringProperty(properties, "cmis:name");
            if (docName == null) {
               throw new CmisObjectNotFoundException("not name ");
            } else {
               new MimeType(contentStream.getMimeType());
               CmisPropertiesType c = WSConverter.convert(properties);
               CmisContentStreamType f = WSConverter.convert(contentStream, true);
               String idnuevo = null;

               try {
                  idnuevo = SYNGO_GenericDocuments.createGenericDocument(queryService, service, this.repositoryId, WSConverter.convert(properties), folderId, f, "cmis");
               } catch (CmisException var14) {
                  java.util.logging.Logger.getLogger(FileBridgeRepository.class.getName()).log(Level.SEVERE, (String)null, var14);
               }

               LOG.info("Fin createDocument");
               return idnuevo;
            }
         }
      } catch (XMLStreamException | FileNotFoundException | MimeTypeParseException | AxisFault var15) {
         throw new CmisStorageException("error no controlado create document: " + var15.getMessage(), var15);
      }
   }

   public String createDocumentFromSource(CallContext context, String sourceId, Properties properties, String folderId, VersioningState versioningState) {
      LOG.info("Inicio createDocumentFromSource");
      this.checkUser(context, true);
      if (VersioningState.NONE != versioningState) {
         throw new CmisConstraintException("Versioning not supported!");
      } else {
         File parent = this.getFile(folderId);
         if (!parent.isDirectory()) {
            throw new CmisObjectNotFoundException("Parent is not a folder!");
         } else {
            File source = this.getFile(sourceId);
            if (!source.isFile()) {
               throw new CmisObjectNotFoundException("Source is not a document!");
            } else {
               this.checkCopyProperties(properties, BaseTypeId.CMIS_DOCUMENT.value());
               String name = null;
               if (properties != null && properties.getProperties() != null) {
                  name = FileBridgeUtils.getStringProperty(properties, "cmis:name");
               }

               if (name == null) {
                  name = source.getName();
               }

               File newFile = new File(parent, name);
               if (newFile.exists()) {
                  throw new CmisNameConstraintViolationException("Document already exists.");
               } else {
                  try {
                     newFile.createNewFile();
                  } catch (IOException var12) {
                     throw new CmisStorageException("Could not create file: " + var12.getMessage(), var12);
                  }

                  try {
                     this.writeContent(newFile, new FileInputStream(source));
                  } catch (IOException var11) {
                     throw new CmisStorageException("Could not roead or write content: " + var11.getMessage(), var11);
                  }

                  LOG.info("Fin createDocumentFromSource");
                  return this.getId(newFile);
               }
            }
         }
      }
   }

   private void writeContent(File newFile, InputStream stream) {
      LOG.info("Inicio writeContent");
      OutputStream out = null;
      InputStream in = null;

      try {
         out = new BufferedOutputStream(new FileOutputStream(newFile), 65536);
         in = new BufferedInputStream(stream, 65536);
         byte[] buffer = new byte[65536];

         while(true) {
            int b;
            if ((b = in.read(buffer)) <= -1) {
               out.flush();
               break;
            }

            out.write(buffer, 0, b);
         }
      } catch (IOException var10) {
         throw new CmisStorageException("Could not write content: " + var10.getMessage(), var10);
      } finally {
         IOUtils.closeQuietly(out);
         IOUtils.closeQuietly(in);
      }

      LOG.info("Fin writeContent");
   }

   public String createFolder(CallContext context, Properties properties, String folderId) {
      LOG.info("Inicio createFolder");
      this.checkUser(context, true);
      this.checkNewProperties(properties, BaseTypeId.CMIS_FOLDER);
      String result = "User = " + this.config.user + ". Company List = " + this.config.company1 + ", " + this.config.company2 + ", " + this.config.company3;
      String result2 = "Hay que llamar a la aplicación " + this.config.APPLICATION_ID + " - ORG_UNIT_SERVICE_EPR: " + this.config.ORG_UNIT_SERVICE_EPR + " - WORKING_DIR: " + this.config.WORKING_DIR;
      LOG.info("*** " + result + " ***");
      LOG.info("*** " + result2 + " ***");
      folderId = folderId.trim();
      LOG.info("FOLDER PADRE: " + folderId);
      CMIS_SYNGO_ParseID folder = null;

      ObjectData o;
      try {
         o = this.comprobarCarpetaSyngo(context, (Set)null, folderId, false, false, false, (ObjectInfoHandler)null);
      } catch (CmisException var25) {
         throw new CmisObjectNotFoundException("error comprobarCarpetaSyngocrearCarpeta");
      }

      if (o == null) {
         throw new CmisObjectNotFoundException("Parent is not a folder!");
      } else if (properties != null && properties.getProperties() != null) {
         try {
            LOG.info("**** sUSERNAME: cmis - sPASSWORD: $cmis **** ");
            LOG.info("*** antes de VA26_OrganizationalUnitAdministrationService ***");
            VA26_OrganizationalUnitAdministrationService service = this.syngoService.createOrganizationalUnitServiceStub("cmis", "$cmis");
            LOG.info("*** despues de VA26_OrganizationalUnitAdministrationService ***");
            String folderName = FileBridgeUtils.getStringProperty(properties, "cmis:name");
            folderName = folderName.trim();
            LOG.info("Folder Obtenido: " + folderName);
            String sFolderParent = "";
            if (!folderId.contains("ROOT") && !folderId.contains("root") && !folderId.contains("Root")) {
               folderName = folderId + "_" + folderName;
            }

            LOG.info("Folder bueno: " + folderName);
            FindOrganizationalUnitsRequest four = new FindOrganizationalUnitsRequest();
            OrganizationalUnitSearch orgsearch = new OrganizationalUnitSearch();
            orgsearch.setName(folderName);
            four.setOrganizationalUnitSearch(orgsearch);
            FindOrganizationalUnitsResponse foures = service.findOrganizationalUnits(four);
            if (foures != null && foures.get_return() != null && foures.get_return().length > 0) {
               OrganizationalUnit org = foures.get_return()[0];
               if (org.getAlternateDescription() != null && org.getAlternateDescription().contains("<DELETED>")) {
                  UpdateOrganizationalUnitRequest updOrgReq = new UpdateOrganizationalUnitRequest();
                  updOrgReq.setName(folderName);
                  OrganizationalUnitUpdate orgUpd = new OrganizationalUnitUpdate();
                  orgUpd.setAlternateDescription("");
                  orgUpd.setParentOrganizationalUnit(((CMIS_SYNGO_ParseID)folder).getId().equals(PropertiesLoaderService.ORG_UNIT_ROOT) ? null : ((CMIS_SYNGO_ParseID)folder).getId());
                  orgUpd.setChainName(org.getChainName());
                  orgUpd.setAlternateName(org.getAlternateDescription());
                  updOrgReq.setOrganizationalUnitUpdate(orgUpd);
                  service.updateOrganizationalUnit(updOrgReq);
                  LOG.debug("FOLDER desborrado: " + folderName);
                  LOG.info("Fin createFolder");
                  return folderName;
               } else {
                  throw new CmisStorageException("Object already exists!");
               }
            } else {
               CreateOrganizationalUnitRequest createReq = new CreateOrganizationalUnitRequest();
               OrganizationalUnitInsert orgInsert = new OrganizationalUnitInsert();
               orgInsert.setParentOrganizationalUnit(folderId);
               orgInsert.setAlternateName(folderName);
               orgInsert.setDescription(folderName);
               createReq.setName(folderName);
               createReq.setOrganizationalUnitInsert(orgInsert);
               createReq.getOrganizationalUnitInsert().setAlternateName("cmis");
               orgInsert.setChainName(PropertiesLoaderService.CHAIN_NAME);
               service.createOrganizationalUnit(createReq);
               LOG.info("FOLDER Creado: " + createReq.getName());
               VA26_UserAdministrationService userService = this.syngoService.createUserAdministrationService("cmis", "$cmis");
               GetRolesRequest grr = new GetRolesRequest();
               GetRolesResponse grRes = userService.getRoles(grr);
               SetOrganizationalUnitRolesForUserRequest orgRoleUserReq = new SetOrganizationalUnitRolesForUserRequest();
               orgRoleUserReq.setOrganizationalUnitName(folderName);
               orgRoleUserReq.setLogin("cmis");
               Role[] var21 = grRes.get_return();
               int var22 = var21.length;

               for(int var23 = 0; var23 < var22; ++var23) {
                  Role role = var21[var23];
                  if (role != null) {
                     orgRoleUserReq.addRoleNames(role.getName());
                  }
               }

               userService.setOrganizationalUnitRolesForUser(orgRoleUserReq);
               LOG.info("FIN de createFolder " + folderName);
               LOG.info("Fin createFolder");
               return folderName;
            }
         } catch (Exception var26) {
            if (var26 instanceof WsFault) {
               WsFault ws = (WsFault)var26;
               LOG.debug(ws.getFaultMessage().getWsFault().getMessage() + " " + ws.getFaultMessage().getWsFault().getReason());
            }

            LOG.debug(var26.toString(), var26);
            throw new CmisObjectNotFoundException(var26.getMessage());
         }
      } else {
         throw new CmisObjectNotFoundException("Properties must not be empty");
      }
   }

   public void changeContentStream(CallContext context, Holder<String> objectId, Boolean overwriteFlag, ContentStream contentStream, boolean append) {
      LOG.info("Inicio changeContentStream");
      this.checkUser(context, true);
      if (objectId == null) {
         throw new CmisInvalidArgumentException("Id is not valid!");
      } else {
         File file = this.getFile((String)objectId.getValue());
         if (!file.isFile()) {
            throw new CmisStreamNotSupportedException("Not a file!");
         } else {
            boolean owf = FileBridgeUtils.getBooleanParameter(overwriteFlag, true);
            if (!owf && file.length() > 0L) {
               throw new CmisContentAlreadyExistsException("Content already exists!");
            } else {
               OutputStream out = null;
               InputStream in = null;

               try {
                  out = new BufferedOutputStream(new FileOutputStream(file, append), 65536);
                  if (contentStream != null && contentStream.getStream() != null) {
                     in = new BufferedInputStream(contentStream.getStream(), 65536);
                     byte[] buffer = new byte[65536];

                     int b;
                     while((b = in.read(buffer)) > -1) {
                        out.write(buffer, 0, b);
                     }
                  } else {
                     out.write(new byte[0]);
                  }
               } catch (Exception var15) {
                  throw new CmisStorageException("Could not write content: " + var15.getMessage(), var15);
               } finally {
                  IOUtils.closeQuietly(out);
                  IOUtils.closeQuietly(in);
               }

               LOG.info("Fin changeContentStream");
            }
         }
      }
   }

   public void deleteObject(CallContext context, String objectId) {
      LOG.info("Inicio deleteObject");
      this.checkUser(context, true);

      VA26_DocumentManipulationService service;
      try {
         service = this.syngoService.createDocumentManipulationServiceStub("cmis", "$cmis");
      } catch (XMLStreamException | FileNotFoundException | AxisFault var21) {
         throw new CmisStorageException("Deletion failed!");
      }

      ObjectData o;
      try {
         o = this.comprobarCarpetaSyngo((CallContext)null, (Set)null, objectId, true, true, false, (ObjectInfoHandler)null);
      } catch (CmisException var20) {
         throw new CmisInvalidArgumentException("ComprobarCarpetaError");
      }

      if (o != null) {
         try {
            VA26_OrganizationalUnitAdministrationService ouService = this.syngoService.createOrganizationalUnitServiceStub("cmis", "$cmis");
            VA26_UserAdministrationService userService = this.syngoService.createUserAdministrationService("cmis", "$cmis");
            VA26_QueryServiceStub queryService = this.syngoService.createQueryServiceStub("cmis", "$cmis");
            ObjectInFolderList objctsInOU = null;

            try {
               objctsInOU = this.getChildren(context, objectId, (String)null, false, false, (BigInteger)null, BigInteger.ZERO, (ObjectInfoHandler)null);
            } catch (Exception var17) {
               LOG.debug(var17, var17);
            }

            LOG.debug("DeleteObject: " + (objctsInOU != null ? objctsInOU.getObjects().size() + " elementos" : " no se ha realizado la peticion"));
            if (objctsInOU != null && objctsInOU.getObjects().size() <= 0) {
               GetOrganizationalUnitRolesForUserRequest grfr = null;
               GetOrganizationalUnitRolesForUserResponse grfres = null;
               OrganizationalUnit org = null;

               try {
                  grfr = new GetOrganizationalUnitRolesForUserRequest();
                  grfr.setLogin("cmis");
                  grfr.setOrganizationalUnitName(objectId);
                  grfres = userService.getOrganizationalUnitRolesForUser(grfr);
                  FindOrganizationalUnitsRequest fOrgReq = new FindOrganizationalUnitsRequest();
                  OrganizationalUnitSearch orgSearch = new OrganizationalUnitSearch();
                  orgSearch.setName(objectId);
                  fOrgReq.setOrganizationalUnitSearch(orgSearch);
                  FindOrganizationalUnitsResponse fOrgRes = ouService.findOrganizationalUnits(fOrgReq);
                  org = fOrgRes.get_return()[0];
                  RemoveAllOrganizationalUnitRolesForUserRequest req = new RemoveAllOrganizationalUnitRolesForUserRequest();
                  req.setOrganizationalUnitName(objectId);
                  req.setLogin("cmis");
                  userService.removeAllOrganizationalUnitRolesForUser(req);
               } catch (WsFault | com.icoserve.ws.va26.client.uas.WsFault | RemoteException var16) {
                  throw new CmisStorageException("Deletion failed!");
               }

               try {
                  DeleteOrganizationalUnitRequest deleteOU = new DeleteOrganizationalUnitRequest();
                  deleteOU.setName(objectId);
                  DeleteOrganizationalUnitResponse deleteResponse = ouService.deleteOrganizationalUnit(deleteOU);
                  throw new CmisStorageException("Deletion failed!" + deleteResponse.get_return());
               } catch (Exception var23) {
                  try {
                     SetOrganizationalUnitRolesForUserRequest srfr = new SetOrganizationalUnitRolesForUserRequest();
                     srfr.setLogin(grfr.getLogin());
                     srfr.setOrganizationalUnitName(grfr.getOrganizationalUnitName());
                     srfr.setRoleNames(grfres.get_return());
                     userService.setOrganizationalUnitRolesForUser(srfr);
                     UpdateOrganizationalUnitRequest updOrgReq = new UpdateOrganizationalUnitRequest();
                     updOrgReq.setName(grfr.getOrganizationalUnitName());
                     OrganizationalUnitUpdate orgUpd = new OrganizationalUnitUpdate();
                     orgUpd.setAlternateDescription("<DELETED>");
                     orgUpd.setParentOrganizationalUnit(org.getParentOrganizationalUnit());
                     orgUpd.setDescription(org.getDescription());
                     orgUpd.setChainName(org.getChainName());
                     updOrgReq.setOrganizationalUnitUpdate(orgUpd);
                     ouService.updateOrganizationalUnit(updOrgReq);
                     LOG.info("Fin deleteObject carpeta");
                  } catch (Exception var22) {
                     if (var22 instanceof WsFault) {
                        WsFault ws = (WsFault)var22;
                        LOG.debug(ws.getFaultMessage().getWsFault().getMessage() + " " + ws.getFaultMessage().getWsFault().getReason());
                     }

                     LOG.debug(var22, var22);
                     throw new CmisStorageException("Deletion failed!");
                  }
               }
            } else {
               throw new CmisConstraintException("Folder is not empty!");
            }
         } catch (XMLStreamException | FileNotFoundException | AxisFault var24) {
            throw new CmisStorageException("Deletion failed!");
         }
      } else {
         try {
            o = this.comprobarDocumentoSyngo((CallContext)null, (Set)null, objectId, true, true, false, (ObjectInfoHandler)null);
         } catch (CmisException var19) {
            throw new CmisInvalidArgumentException("ComprobarDocumentoError");
         }

         if (o != null) {
            try {
               DeleteGenericFileRequest genericDelete = new DeleteGenericFileRequest();
               genericDelete.setGenericFilePk(Long.parseLong(objectId));
               DeleteGenericFileResponse genericDeleteResponse = service.deleteGenericFile(genericDelete);
               genericDeleteResponse.get_return();
               LOG.info("Fin deleteObject documento");
            } catch (com.icoserve.ws.va26.client.dms.WsFault | RemoteException var18) {
               throw new CmisStorageException("Deletion failed!");
            }
         } else {
            throw new CmisObjectNotFoundException("Object not found!");
         }
      }
   }

   public FailedToDeleteData deleteTree(CallContext context, String folderId, Boolean continueOnFailure) {
      LOG.info("Inicio deleteTree");
      this.checkUser(context, true);
      FailedToDeleteDataImpl result = new FailedToDeleteDataImpl();
      result.setIds(new ArrayList());
      boolean cof = FileBridgeUtils.getBooleanParameter(continueOnFailure, false);

      ObjectData o;
      try {
         o = this.comprobarCarpetaSyngo((CallContext)null, (Set)null, folderId, true, true, false, (ObjectInfoHandler)null);
      } catch (CmisException var8) {
         throw new CmisInvalidArgumentException("ComprobarCarpetaError");
      }

      if (o != null) {
         LOG.info("Eliminando carpeta: " + folderId);
         this.deleteFolder(context, folderId, cof, result);
         LOG.info("Fin deleteTree");
         return result;
      } else {
         throw new CmisConstraintException("Object is not a folder!");
      }
   }

   private boolean deleteFolder(CallContext context, String folder, boolean continueOnFailure, FailedToDeleteDataImpl ftd) {
      LOG.info("Inicio deleteFolder");
      boolean success = true;
      ObjectInFolderList children = this.getChildren(context, folder, (String)null, false, false, (BigInteger)null, BigInteger.ZERO, (ObjectInfoHandler)null);
      LOG.info("La carpeta a eliminar: " + folder + " tiene " + children.getNumItems() + "elementos");
      Iterator var7 = children.getObjects().iterator();

      while(var7.hasNext()) {
         ObjectInFolderData file = (ObjectInFolderData)var7.next();
         if (file.getObject().getBaseTypeId() == BaseTypeId.CMIS_FOLDER) {
            if (!this.deleteFolder(context, file.getObject().getId(), continueOnFailure, ftd)) {
               if (!continueOnFailure) {
                  return false;
               }

               success = false;
            }
         } else {
            this.deleteObject(context, file.getObject().getId());
         }
      }

      LOG.info("Eliminando finalmente carpeta: " + folder);
      this.deleteObject(context, folder);
      LOG.info("Fin deleteFolder");
      return success;
   }

   public ObjectData getObject(CallContext context, String objectId, String versionServicesId, String filter, Boolean includeAllowableActions, Boolean includeAcl, ObjectInfoHandler objectInfos) {
      LOG.info("Inicio getObject");
      this.checkUser(context, false);
      LOG.info("empieza get object de :" + objectId);
      if (objectId == null && versionServicesId == null) {
         throw new CmisInvalidArgumentException("Object Id must be set.");
      } else {
         if (objectId == null) {
            objectId = versionServicesId;
         }

         if (objectId.equals("@root@")) {
            objectId = PropertiesLoaderService.ORG_UNIT_ROOT;
         }

         boolean iaa = FileBridgeUtils.getBooleanParameter(includeAllowableActions, false);
         boolean iacl = FileBridgeUtils.getBooleanParameter(includeAcl, false);
         Set<String> filterCollection = FileBridgeUtils.splitFilter(filter);

         ObjectData o;
         try {
            o = this.comprobarCarpetaSyngo((CallContext)null, (Set)null, objectId, true, true, false, (ObjectInfoHandler)null);
         } catch (CmisException var15) {
            throw new CmisInvalidArgumentException("ComprobarCarpetaError");
         }

         if (o != null) {
            LOG.info("Fin getObject carpeta");
            return o;
         } else {
            try {
               o = this.comprobarDocumentoSyngo((CallContext)null, (Set)null, objectId, true, true, false, (ObjectInfoHandler)null);
            } catch (CmisException var14) {
               throw new CmisInvalidArgumentException("ComprobarDocumentoError");
            }

            if (o != null) {
               LOG.info("Fin getObject documento");
               return o;
            } else {
               throw new CmisObjectNotFoundException("Object not found!");
            }
         }
      }
   }

   public AllowableActions getAllowableActions(CallContext context, String objectId) {
      boolean userReadOnly = this.checkUser(context, false);

      ObjectData o;
      try {
         o = this.comprobarCarpetaSyngo((CallContext)null, (Set)null, objectId, true, true, userReadOnly, (ObjectInfoHandler)null);
      } catch (CmisException var7) {
         throw new CmisInvalidArgumentException("ComprobarCarpetaError");
      }

      if (o != null) {
         return o.getAllowableActions();
      } else {
         try {
            o = this.comprobarDocumentoSyngo((CallContext)null, (Set)null, objectId, true, true, userReadOnly, (ObjectInfoHandler)null);
         } catch (CmisException var6) {
            throw new CmisInvalidArgumentException("ComprobarDocumentoError");
         }

         if (o != null) {
            return o.getAllowableActions();
         } else {
            throw new CmisObjectNotFoundException("Object not found!");
         }
      }
   }

   public Acl getAcl(CallContext context, String objectId) {
      this.checkUser(context, false);

      ObjectData o;
      try {
         o = this.comprobarCarpetaSyngo((CallContext)null, (Set)null, objectId, true, true, false, (ObjectInfoHandler)null);
      } catch (CmisException var6) {
         throw new CmisInvalidArgumentException("ComprobarCarpetaError");
      }

      if (o != null) {
         return o.getAcl();
      } else {
         try {
            o = this.comprobarDocumentoSyngo((CallContext)null, (Set)null, objectId, true, true, false, (ObjectInfoHandler)null);
         } catch (CmisException var5) {
            throw new CmisInvalidArgumentException("ComprobarDocumentoError");
         }

         if (o != null) {
            return o.getAcl();
         } else {
            throw new CmisObjectNotFoundException("Object not found!");
         }
      }
   }

   public ContentStream getContentStream(CallContext context, String objectId, BigInteger offset, BigInteger length) {
      LOG.info("Inicio getContentStream");
      this.checkUser(context, false);

      try {
         ObjectData o;
         try {
            o = this.comprobarDocumentoSyngo((CallContext)null, (Set)null, objectId, true, true, false, (ObjectInfoHandler)null);
         } catch (CmisException var15) {
            throw new CmisInvalidArgumentException("ComprobarDocumentoError");
         }

         if (o == null) {
            throw new CmisStreamNotSupportedException("Not a file!");
         } else {
            CmisContentStreamType toReturn = new CmisContentStreamType();
            Attachment outAtch = new Attachment();
            Attachment inAtch = null;
            VA26_DocumentManipulationService service = this.syngoService.createDocumentManipulationServiceStub("cmis", "$cmis");
            ((VA26_DocumentManipulationServiceStub)service)._getServiceClient().getOptions().setProperty("enableMTOM", "true");

            try {
               RenderGenericFileRequest renderReq = new RenderGenericFileRequest();
               renderReq.setGenericFilePk(Long.parseLong(objectId));
               GenericManipulationAttributes toReturn2 = new GenericManipulationAttributes();
               toReturn2.setColumns(1024);
               toReturn2.setRows(1024);
               renderReq.setManipulationAttributes(toReturn2);
               RenderGenericFileResponse renderRes = service.renderGenericFile(renderReq);
               inAtch = renderRes.get_return();
            } catch (AxisFault var13) {
               LOG.debug(var13.getMessage() + "\n" + var13.getReason(), var13);
            } catch (com.icoserve.ws.va26.client.dms.WsFault var14) {
               LOG.debug(var14.getFaultMessage().getWsFault().getReason() + "\n" + var14.getFaultMessage().getWsFault().getMessage(), var14);
            }

            if (inAtch == null) {
               throw new CmisObjectNotFoundException("File not found");
            } else {
               SYNGO_ContentStream.streamAttachments(inAtch, outAtch, toReturn);
               toReturn.setFilename(outAtch.getFileName());
               toReturn.setStream(outAtch.getData());
               toReturn.setMimeType(outAtch.getExtension());
               WSConverter.convert(toReturn, true);
               LOG.info("Fin getContentStream");
               return WSConverter.convert(toReturn, true);
            }
         }
      } catch (Exception var16) {
         throw new CmisStreamNotSupportedException("excepcion ");
      }
   }

   public ObjectInFolderList getChildren(CallContext context, String folderId, String filter, Boolean includeAllowableActions, Boolean includePathSegment, BigInteger maxItems, BigInteger skipCount, ObjectInfoHandler objectInfos) {
      boolean userReadOnly = this.checkUser(context, false);
      LOG.info("Inicio getChildren");
      Set<String> filterCollection = FileBridgeUtils.splitFilter(filter);
      boolean iaa = FileBridgeUtils.getBooleanParameter(includeAllowableActions, false);
      boolean ips = FileBridgeUtils.getBooleanParameter(includePathSegment, false);
      int skip = skipCount == null ? 0 : skipCount.intValue();
      if (skip < 0) {
         skip = 0;
      }

      int max = maxItems == null ? Integer.MAX_VALUE : maxItems.intValue();
      if (max < 0) {
         max = Integer.MAX_VALUE;
      }

      ObjectData o;
      try {
         o = this.comprobarCarpetaSyngo((CallContext)null, (Set)null, folderId, true, true, userReadOnly, (ObjectInfoHandler)null);
      } catch (CmisException var41) {
         throw new CmisInvalidArgumentException("ComprobarCarpetaError-getchildreen");
      }

      if (o == null) {
         throw new CmisObjectNotFoundException("Folder not found");
      } else {
         LOG.info("getChildren la carpeta existe");
         ObjectInFolderListImpl result = new ObjectInFolderListImpl();
         result.setObjects(new ArrayList());
         result.setHasMoreItems(false);
         int count = 0;
         int countfiles = 0;

         try {
            VA26_OrganizationalUnitAdministrationService service = this.syngoService.createOrganizationalUnitServiceStub("cmis", "$cmis");
            VA26_QueryServiceStub queryService = this.syngoService.createQueryServiceStub("cmis", "$cmis");
            LOG.info("getChildren buscamos carpetas hijas");
            FindOrganizationalUnitsRequest findReq = new FindOrganizationalUnitsRequest();
            OrganizationalUnitSearch searchOrg = new OrganizationalUnitSearch();
            String folderParent = folderId;
            searchOrg.setParentOrganizationalUnit(folderId);
            findReq.setOrganizationalUnitSearch(searchOrg);
            FindOrganizationalUnitsResponse findResponse = service.findOrganizationalUnits(findReq);
            if (findResponse != null && findResponse.get_return() != null && findResponse.get_return().length > 0) {
               OrganizationalUnit[] var25 = findResponse.get_return();
               int var26 = var25.length;

               for(int var27 = 0; var27 < var26; ++var27) {
                  OrganizationalUnit org = var25[var27];
                  if ((org.getParentOrganizationalUnit() == null && folderParent == null || org.getParentOrganizationalUnit() != null && org.getParentOrganizationalUnit().equals(folderParent)) && (org.getAlternateDescription() == null || !org.getAlternateDescription().contains("<DELETED>"))) {
                     ++count;
                     if (skip > 0) {
                        --skip;
                     } else if (result.getObjects().size() >= max) {
                        result.setHasMoreItems(true);
                     } else {
                        ObjectInFolderDataImpl objectInFolder = new ObjectInFolderDataImpl();
                        objectInFolder.setObject(this.compileObjectData(context, filterCollection, iaa, false, userReadOnly, objectInfos, org, (GenericContainer)null, (GenericFile)null));
                        if (ips) {
                           objectInFolder.setPathSegment(org.getName());
                        }

                        result.getObjects().add(objectInFolder);
                     }
                  }
               }
            }

            LOG.info("getChildren FIN buscamos carpetas hijas");

            try {
               LOG.info("getChildren buscamos ficheros hijos");
               FindGenericDocumentsRequest docReq = new FindGenericDocumentsRequest();
               GenericDocumentFuzzySearch docSearch = new GenericDocumentFuzzySearch();
               DocumentFuzzySearch docFuzzSearch = new DocumentFuzzySearch();
               String[] s = new String[]{folderId};
               docFuzzSearch.setOrganizationalUnitNames(s);
               docSearch.setDocumentFuzzySearch(docFuzzSearch);
               if (maxItems != null) {
                  if (skipCount != null) {
                     docSearch.setMaximumResults((long)(maxItems.intValue() + skipCount.intValue()));
                  } else {
                     docSearch.setMaximumResults((long)maxItems.intValue());
                  }
               } else if (skipCount != null) {
                  docSearch.setMaximumResults((long)(20 + skipCount.intValue()));
               } else {
                  docSearch.setMaximumResults(20L);
               }

               docReq.setGenericDocumentFuzzySearch(docSearch);
               FindGenericDocumentsResponse docRes = null;

               try {
                  docRes = queryService.findGenericDocuments(docReq);
               } catch (com.icoserve.ws.va26.client.qs.WsFault var40) {
                  LOG.info(var40.getFaultMessage().getWsFault().getMessage());
                  LOG.info("error wsfault" + var40.getFaultMessage().getWsFault().getReason());
               }

               GenericDocumentFuzzySearchResult[] docs = docRes.get_return();
               LOG.info("getChildren se han buscado documetons hijos:");
               if (docs != null) {
                  GenericDocumentFuzzySearchResult[] var31 = docs;
                  int var32 = docs.length;

                  for(int var33 = 0; var33 < var32; ++var33) {
                     GenericDocumentFuzzySearchResult document = var31[var33];
                     LOG.debug("GD ORG UNIT: " + document.getOrganizationalUnit().getName() + " GD PK: " + document.getGenericContainer().getDocumentPk());
                     if ((document.getOrganizationalUnit() == null || document.getOrganizationalUnit().getName() == null || document.getOrganizationalUnit().getName().length() == 0) && folderId.equals(PropertiesLoaderService.ORG_UNIT_ROOT) || document.getOrganizationalUnit().getName() != null && document.getOrganizationalUnit().getName().equals(folderId)) {
                        String gcID = (new CMIS_SYNGO_ParseID(SYNGO_TYPE.GENERICCONTAINER, "" + document.getGenericContainer().getDocumentPk())).toString();
                        LOG.info("getChildren buscamos genericdocuments dentro del gc: " + gcID);
                        List<GenericFile> gds = findAllGenericDocumentsInGenericContainer(queryService, String.valueOf(document.getGenericContainer().getDocumentPk()), maxItems, skipCount);
                        LOG.info("getChildren FIN buscamos genericdocuments dentro del gc: " + gcID);
                        if (gds != null && gds.size() > 0) {
                           LOG.info("ha encontrado ficheros deentro del generic container");
                           Iterator var37 = gds.iterator();

                           while(var37.hasNext()) {
                              GenericFile gf = (GenericFile)var37.next();
                              LOG.info("recorrer ficheros");
                              LOG.info("fichero encontrado: " + gf.getFileName());
                              ObjectInFolderDataImpl objectInFolder = new ObjectInFolderDataImpl();
                              objectInFolder.setObject(this.compileObjectData(context, filterCollection, iaa, false, userReadOnly, objectInfos, (OrganizationalUnit)null, (GenericContainer)null, gf));
                              if (ips) {
                                 objectInFolder.setPathSegment(gf.getFileName());
                              }

                              ++countfiles;
                              result.getObjects().add(objectInFolder);
                           }
                        }
                     }
                  }
               }
            } catch (Exception var42) {
               LOG.info("getChildren ex" + var42);
               return null;
            }
         } catch (Exception var43) {
            if (var43 instanceof WsFault) {
               WsFault ws = (WsFault)var43;
               LOG.debug(ws.getFaultMessage().getWsFault().getMessage() + " " + ws.getFaultMessage().getWsFault().getReason());
            }

            LOG.debug(var43.toString(), var43);
            throw new CmisObjectNotFoundException(var43.getMessage());
         }

         LOG.info("fin buscar hijos han salido " + count + " carpetas y" + countfiles + " ficheros");
         result.setNumItems(BigInteger.valueOf((long)(count + countfiles)));
         LOG.info("Fin getChildren");
         return result;
      }
   }

   public ObjectData getFolderParent(CallContext context, String folderId, String filter, ObjectInfoHandler objectInfos) {
      LOG.info("Inicio getFolderParent");
      List<ObjectParentData> parents = this.getObjectParents(context, folderId, filter, false, false, objectInfos);
      if (parents.isEmpty()) {
         throw new CmisInvalidArgumentException("The root folder has no parent!");
      } else {
         LOG.info("Fin getFolderParent");
         return ((ObjectParentData)parents.get(0)).getObject();
      }
   }

   public List<ObjectParentData> getObjectParents(CallContext context, String objectId, String filter, Boolean includeAllowableActions, Boolean includeRelativePathSegment, ObjectInfoHandler objectInfos) {
      LOG.info("Inicio getObjectParents");
      boolean userReadOnly = this.checkUser(context, false);
      Set<String> filterCollection = FileBridgeUtils.splitFilter(filter);
      boolean iaa = FileBridgeUtils.getBooleanParameter(includeAllowableActions, false);
      boolean irps = FileBridgeUtils.getBooleanParameter(includeRelativePathSegment, false);

      ObjectData o;
      try {
         o = this.comprobarCarpetaSyngo((CallContext)null, (Set)null, objectId, true, true, false, (ObjectInfoHandler)null);
      } catch (CmisException var18) {
         throw new CmisInvalidArgumentException("ComprobarCarpetaError");
      }

      String parentid;
      if (o != null) {
         parentid = FileBridgeUtils.getStringProperty(o.getProperties(), "cmis:name");
         if (PropertiesLoaderService.ORG_UNIT_ROOT.equals(parentid)) {
            return Collections.emptyList();
         } else {
            try {
               ObjectData cpadre = this.comprobarCarpetaSyngo(context, filterCollection, parentid, false, false, userReadOnly, objectInfos);
               ObjectParentDataImpl result = new ObjectParentDataImpl();
               result.setObject(cpadre);
               LOG.info("Fin getObjectParents carpeta");
               return Collections.singletonList(result);
            } catch (CmisException var15) {
               throw new CmisInvalidArgumentException("ComprobarCarpetaError");
            }
         }
      } else {
         try {
            o = this.comprobarDocumentoSyngo((CallContext)null, (Set)null, objectId, true, true, false, (ObjectInfoHandler)null);
         } catch (CmisException var17) {
            throw new CmisInvalidArgumentException("ComprobarDocumentoError");
         }

         if (o != null) {
            parentid = FileBridgeUtils.getStringProperty(o.getProperties(), "cmis:name");

            try {
               LOG.info("Fin getObjectParents documento");
               return (List)this.comprobarDocumentoSyngo(context, filterCollection, parentid, false, false, userReadOnly, objectInfos);
            } catch (CmisException var16) {
               throw new CmisInvalidArgumentException("ComprobarCarpetaError");
            }
         } else {
            throw new CmisObjectNotFoundException("Object not found!");
         }
      }
   }

   public ObjectData getObjectByPath(CallContext context, String folderPath, String filter, boolean includeAllowableActions, boolean includeACL, ObjectInfoHandler objectInfos) {
      LOG.info("Inicio getObjectByPath");
      this.checkUser(context, false);
      LOG.info("GetObjectByPath empieza " + folderPath);
      Set<String> filterCollection = FileBridgeUtils.splitFilter(filter);
      if (folderPath != null && folderPath.length() != 0 && folderPath.charAt(0) == '/') {
         try {
            String[] segments = folderPath.split("/");

            for(int i = 0; i < segments.length; ++i) {
               if (i == 0) {
                  folderPath = "";
               } else {
                  if (i != 1) {
                     folderPath = folderPath + "_";
                  }

                  folderPath = folderPath + segments[i].trim();
               }
            }

            segments = folderPath.split("/");
            String idStr = segments[segments.length - 1];
            LOG.debug("getObjectByPath Convertida -> " + idStr + "");

            ObjectData o;
            try {
               o = this.comprobarCarpetaSyngo((CallContext)null, (Set)null, idStr, true, true, false, (ObjectInfoHandler)null);
            } catch (CmisException var14) {
               throw new CmisInvalidArgumentException("ComprobarCarpetaError");
            }

            if (o != null) {
               LOG.info("Fin getObjectByPath carpeta");
               return o;
            } else {
               try {
                  o = this.comprobarDocumentoSyngo((CallContext)null, (Set)null, idStr, true, true, false, (ObjectInfoHandler)null);
               } catch (CmisException var13) {
                  throw new CmisInvalidArgumentException("ComprobarDocumentoError");
               }

               if (o != null) {
                  LOG.info("Fin getObjectByPath documento");
                  return o;
               } else {
                  throw new CmisObjectNotFoundException("Object not found!");
               }
            }
         } catch (Exception var15) {
            Log.info("excepcion: " + var15);
            throw new CmisObjectNotFoundException("Path doesn't exist.");
         }
      } else {
         throw new CmisInvalidArgumentException("Invalid folder path!");
      }
   }

   private ObjectData compileObjectData(CallContext context, Set<String> filter, boolean includeAllowableActions, boolean includeAcl, boolean userReadOnly, ObjectInfoHandler objectInfos, OrganizationalUnit ou, GenericContainer gc, GenericFile gf) {
      ObjectDataImpl result = new ObjectDataImpl();
      ObjectInfoImpl objectInfo = new ObjectInfoImpl();
      LOG.info("compileobject data empieza");
      result.setProperties(this.compileProperties(context, filter, objectInfo, ou, gc, gf));
      LOG.info("compileobject data compileproperties fin");
      if (includeAllowableActions) {
         result.setAllowableActions(this.compileAllowableActions(userReadOnly, ou, gc, gf));
      }

      LOG.info("compileobject data show allowable actions");
      if (includeAcl) {
         result.setAcl(this.compileAcl());
         result.setIsExactAcl(true);
      }

      LOG.info("compileobject data includeacl");
      if (context != null && context.isObjectInfoRequired()) {
         objectInfo.setObject(result);
         objectInfos.addObjectInfo(objectInfo);
      }

      LOG.info("setobjectinfo");
      return result;
   }

   private Properties compileProperties(CallContext context, Set<String> orgfilter, ObjectInfoImpl objectInfo, OrganizationalUnit ou, GenericContainer gc, GenericFile gf) {
      if (ou == null && gc == null && gf == null) {
         throw new IllegalArgumentException("File must not be null!");
      } else {
         String typeId = null;
         String id = null;
         String name = null;
         String parentid = null;
         GregorianCalendar createdDate = null;
         GregorianCalendar lastModifiedDate = null;
         String autor = null;
         if (ou != null) {
            typeId = BaseTypeId.CMIS_FOLDER.value();
            id = ou.getName();
            name = ou.getName();
            if (!id.equals(PropertiesLoaderService.ORG_UNIT_ROOT)) {
               if (ou.getParentOrganizationalUnit() == null) {
                  parentid = PropertiesLoaderService.ORG_UNIT_ROOT;
               } else if (ou.getParentOrganizationalUnit() != null && ou.getParentOrganizationalUnit().length() > 0) {
                  parentid = ou.getParentOrganizationalUnit();
               }
            } else {
               parentid = null;
            }

            createdDate = (GregorianCalendar)ou.getInsertionDate();
            lastModifiedDate = (GregorianCalendar)ou.getInsertionDate();
            autor = "<unknown>";
            objectInfo.setBaseType(BaseTypeId.CMIS_FOLDER);
            objectInfo.setTypeId(typeId);
            objectInfo.setContentType((String)null);
            objectInfo.setFileName((String)null);
            objectInfo.setHasAcl(true);
            objectInfo.setHasContent(false);
            objectInfo.setVersionSeriesId((String)null);
            objectInfo.setIsCurrentVersion(true);
            objectInfo.setRelationshipSourceIds((List)null);
            objectInfo.setRelationshipTargetIds((List)null);
            objectInfo.setRenditionInfos((List)null);
            objectInfo.setSupportsDescendants(true);
            objectInfo.setSupportsFolderTree(true);
            objectInfo.setSupportsPolicies(false);
            objectInfo.setSupportsRelationships(false);
            objectInfo.setWorkingCopyId((String)null);
            objectInfo.setWorkingCopyOriginalId((String)null);
         } else if (gc == null && gf != null) {
            parentid = String.valueOf(gf.getGenericContainerPk());
            id = Long.toString(gf.getId());
            name = gf.getFileName();
            createdDate = (GregorianCalendar)gf.getInsertionDate();
            lastModifiedDate = (GregorianCalendar)gf.getInsertionDate();
            typeId = BaseTypeId.CMIS_DOCUMENT.value();
            autor = gf.getOriginator();
            objectInfo.setBaseType(BaseTypeId.CMIS_DOCUMENT);
            objectInfo.setTypeId(typeId);
            objectInfo.setHasAcl(true);
            objectInfo.setHasContent(true);
            objectInfo.setHasParent(true);
            objectInfo.setVersionSeriesId((String)null);
            objectInfo.setIsCurrentVersion(true);
            objectInfo.setRelationshipSourceIds((List)null);
            objectInfo.setRelationshipTargetIds((List)null);
            objectInfo.setRenditionInfos((List)null);
            objectInfo.setSupportsDescendants(false);
            objectInfo.setSupportsFolderTree(false);
            objectInfo.setSupportsPolicies(false);
            objectInfo.setSupportsRelationships(false);
            objectInfo.setWorkingCopyId((String)null);
            objectInfo.setWorkingCopyOriginalId((String)null);
         }

         Set<String> filter = orgfilter == null ? null : new HashSet(orgfilter);

         try {
            PropertiesImpl result = new PropertiesImpl();
            this.addPropertyId(result, typeId, filter, "cmis:objectId", id);
            objectInfo.setId(id);
            this.addPropertyString(result, typeId, filter, "cmis:name", name);
            objectInfo.setName(name);
            this.addPropertyString(result, typeId, filter, "cmis:createdBy", autor);
            this.addPropertyString(result, typeId, filter, "cmis:lastModifiedBy", autor);
            objectInfo.setCreatedBy(autor);
            this.addPropertyDateTime(result, typeId, filter, "cmis:creationDate", createdDate);
            this.addPropertyDateTime(result, typeId, filter, "cmis:lastModificationDate", lastModifiedDate);
            objectInfo.setCreationDate(createdDate);
            objectInfo.setLastModificationDate(lastModifiedDate);
            this.addPropertyString(result, typeId, filter, "cmis:changeToken", (String)null);
            if (context == null || context.getCmisVersion() != CmisVersion.CMIS_1_0) {
               this.addPropertyString(result, typeId, filter, "cmis:description", (String)null);
               this.addPropertyIdList(result, typeId, filter, "cmis:secondaryObjectTypeIds", (List)null);
            }

            if (ou != null) {
               this.addPropertyId(result, typeId, filter, "cmis:baseTypeId", BaseTypeId.CMIS_FOLDER.value());
               this.addPropertyId(result, typeId, filter, "cmis:objectTypeId", BaseTypeId.CMIS_FOLDER.value());
               this.addPropertyString(result, typeId, filter, "cmis:path", ou.getName());
               if (!id.equals(PropertiesLoaderService.ORG_UNIT_ROOT)) {
                  this.addPropertyId(result, typeId, filter, "cmis:parentId", parentid);
                  objectInfo.setHasParent(true);
               } else {
                  this.addPropertyId(result, typeId, filter, "cmis:parentId", (String)null);
                  objectInfo.setHasParent(false);
               }

               this.addPropertyIdList(result, typeId, filter, "cmis:allowedChildObjectTypeIds", (List)null);
            } else {
               this.addPropertyId(result, typeId, filter, "cmis:baseTypeId", BaseTypeId.CMIS_DOCUMENT.value());
               this.addPropertyId(result, typeId, filter, "cmis:objectTypeId", BaseTypeId.CMIS_DOCUMENT.value());
               this.addPropertyBoolean(result, typeId, filter, "cmis:isImmutable", false);
               this.addPropertyBoolean(result, typeId, filter, "cmis:isLatestVersion", true);
               this.addPropertyBoolean(result, typeId, filter, "cmis:isMajorVersion", true);
               this.addPropertyBoolean(result, typeId, filter, "cmis:isLatestMajorVersion", true);
               this.addPropertyString(result, typeId, filter, "cmis:versionLabel", name);
               this.addPropertyId(result, typeId, filter, "cmis:versionSeriesId", id);
               this.addPropertyBoolean(result, typeId, filter, "cmis:isVersionSeriesCheckedOut", false);
               this.addPropertyString(result, typeId, filter, "cmis:versionSeriesCheckedOutBy", (String)null);
               this.addPropertyString(result, typeId, filter, "cmis:versionSeriesCheckedOutId", (String)null);
               this.addPropertyString(result, typeId, filter, "cmis:checkinComment", "");
               if (context == null || context.getCmisVersion() != CmisVersion.CMIS_1_0) {
                  this.addPropertyBoolean(result, typeId, filter, "cmis:isPrivateWorkingCopy", false);
               }

               this.addPropertyInteger(result, typeId, filter, "cmis:contentStreamLength", 2000L);
               this.addPropertyString(result, typeId, filter, "cmis:contentStreamMimeType", gf.getMimeType());
               this.addPropertyString(result, typeId, filter, "cmis:contentStreamFileName", name);
               objectInfo.setHasContent(true);
               objectInfo.setContentType(gf.getMimeType());
               objectInfo.setFileName(name);
               this.addPropertyId(result, typeId, filter, "cmis:contentStreamId", (String)null);
            }

            return result;
         } catch (CmisBaseException var16) {
            LOG.info(var16);
            throw var16;
         } catch (Exception var17) {
            LOG.info(var17);
            throw new CmisRuntimeException(var17.getMessage(), var17);
         }
      }
   }

   private void checkNewProperties(Properties properties, BaseTypeId baseTypeId) {
      if (properties != null && properties.getProperties() != null) {
         String name = FileBridgeUtils.getStringProperty(properties, "cmis:name");
         if (!this.isValidName(name)) {
            throw new CmisNameConstraintViolationException("Name is not valid!");
         } else {
            String typeId = FileBridgeUtils.getObjectTypeId(properties);
            if (typeId == null) {
               throw new CmisInvalidArgumentException("Type Id is not set!");
            } else {
               TypeDefinition type = this.typeManager.getInternalTypeDefinition(typeId);
               if (type == null) {
                  throw new CmisObjectNotFoundException("Type '" + typeId + "' is unknown!");
               } else if (type.getBaseTypeId() != baseTypeId) {
                  if (baseTypeId == BaseTypeId.CMIS_DOCUMENT) {
                     throw new CmisInvalidArgumentException("Type is not a document type!");
                  } else if (baseTypeId == BaseTypeId.CMIS_DOCUMENT) {
                     throw new CmisInvalidArgumentException("Type is not a folder type!");
                  } else {
                     throw new CmisRuntimeException("A file system does not support a " + baseTypeId.value() + " type!");
                  }
               } else {
                  this.checkTypeProperties(properties, typeId, true);
                  Iterator var6 = type.getPropertyDefinitions().values().iterator();

                  PropertyDefinition propDef;
                  do {
                     if (!var6.hasNext()) {
                        return;
                     }

                     propDef = (PropertyDefinition)var6.next();
                  } while(!propDef.isRequired() || properties.getProperties().containsKey(propDef.getId()) || propDef.getUpdatability() == Updatability.READONLY);

                  throw new CmisConstraintException("Property '" + propDef.getId() + "' is required!");
               }
            }
         }
      } else {
         throw new CmisInvalidArgumentException("Properties must be set!");
      }
   }

   private void checkCopyProperties(Properties properties, String sourceTypeId) {
      if (properties != null && properties.getProperties() != null) {
         String name = FileBridgeUtils.getStringProperty(properties, "cmis:name");
         if (name != null && !this.isValidName(name)) {
            throw new CmisNameConstraintViolationException("Name is not valid!");
         } else {
            String typeId = FileBridgeUtils.getObjectTypeId(properties);
            if (typeId == null) {
               typeId = sourceTypeId;
            }

            TypeDefinition type = this.typeManager.getInternalTypeDefinition(typeId);
            if (type == null) {
               throw new CmisObjectNotFoundException("Type '" + typeId + "' is unknown!");
            } else if (type.getBaseTypeId() != BaseTypeId.CMIS_DOCUMENT) {
               throw new CmisInvalidArgumentException("Target type must be a document type!");
            } else {
               this.checkTypeProperties(properties, typeId, true);
               Iterator var6 = type.getPropertyDefinitions().values().iterator();

               PropertyDefinition propDef;
               do {
                  if (!var6.hasNext()) {
                     return;
                  }

                  propDef = (PropertyDefinition)var6.next();
               } while(!propDef.isRequired() || properties.getProperties().containsKey(propDef.getId()) || propDef.getUpdatability() == Updatability.READONLY);

               throw new CmisConstraintException("Property '" + propDef.getId() + "' is required!");
            }
         }
      }
   }

   private void checkUpdateProperties(Properties properties, String typeId) {
      if (properties != null && properties.getProperties() != null) {
         String name = FileBridgeUtils.getStringProperty(properties, "cmis:name");
         if (name != null && !this.isValidName(name)) {
            throw new CmisNameConstraintViolationException("Name is not valid!");
         } else {
            this.checkTypeProperties(properties, typeId, false);
         }
      } else {
         throw new CmisInvalidArgumentException("Properties must be set!");
      }
   }

   private void checkTypeProperties(Properties properties, String typeId, boolean isCreate) {
      TypeDefinition type = this.typeManager.getInternalTypeDefinition(typeId);
      if (type == null) {
         throw new CmisObjectNotFoundException("Type '" + typeId + "' is unknown!");
      } else {
         Iterator var5 = properties.getProperties().values().iterator();

         PropertyData prop;
         PropertyDefinition propType;
         do {
            if (!var5.hasNext()) {
               return;
            }

            prop = (PropertyData)var5.next();
            propType = (PropertyDefinition)type.getPropertyDefinitions().get(prop.getId());
            if (propType == null) {
               throw new CmisConstraintException("Property '" + prop.getId() + "' is unknown!");
            }

            if (propType.getUpdatability() == Updatability.READONLY) {
               throw new CmisConstraintException("Property '" + prop.getId() + "' is readonly!");
            }
         } while(isCreate || propType.getUpdatability() != Updatability.ONCREATE);

         throw new CmisConstraintException("Property '" + prop.getId() + "' cannot be updated!");
      }
   }

   private void addPropertyId(PropertiesImpl props, String typeId, Set<String> filter, String id, String value) {
      if (this.checkAddProperty(props, typeId, filter, id)) {
         props.addProperty(new PropertyIdImpl(id, value));
      }
   }

   private void addPropertyIdList(PropertiesImpl props, String typeId, Set<String> filter, String id, List<String> value) {
      if (this.checkAddProperty(props, typeId, filter, id)) {
         props.addProperty(new PropertyIdImpl(id, value));
      }
   }

   private void addPropertyString(PropertiesImpl props, String typeId, Set<String> filter, String id, String value) {
      if (this.checkAddProperty(props, typeId, filter, id)) {
         props.addProperty(new PropertyStringImpl(id, value));
      }
   }

   private void addPropertyInteger(PropertiesImpl props, String typeId, Set<String> filter, String id, long value) {
      this.addPropertyBigInteger(props, typeId, filter, id, BigInteger.valueOf(value));
   }

   private void addPropertyBigInteger(PropertiesImpl props, String typeId, Set<String> filter, String id, BigInteger value) {
      if (this.checkAddProperty(props, typeId, filter, id)) {
         props.addProperty(new PropertyIntegerImpl(id, value));
      }
   }

   private void addPropertyBoolean(PropertiesImpl props, String typeId, Set<String> filter, String id, boolean value) {
      if (this.checkAddProperty(props, typeId, filter, id)) {
         props.addProperty(new PropertyBooleanImpl(id, value));
      }
   }

   private void addPropertyDateTime(PropertiesImpl props, String typeId, Set<String> filter, String id, GregorianCalendar value) {
      if (this.checkAddProperty(props, typeId, filter, id)) {
         props.addProperty(new PropertyDateTimeImpl(id, value));
      }
   }

   private boolean checkAddProperty(Properties properties, String typeId, Set<String> filter, String id) {
      if (properties != null && properties.getProperties() != null) {
         if (id == null) {
            throw new IllegalArgumentException("Id must not be null!");
         } else {
            TypeDefinition type = this.typeManager.getInternalTypeDefinition(typeId);
            if (type == null) {
               throw new IllegalArgumentException("Unknown type: " + typeId);
            } else if (!type.getPropertyDefinitions().containsKey(id)) {
               throw new IllegalArgumentException("Unknown property: " + id);
            } else {
               String queryName = ((PropertyDefinition)type.getPropertyDefinitions().get(id)).getQueryName();
               if (queryName != null && filter != null) {
                  if (!filter.contains(queryName)) {
                     return false;
                  }

                  filter.remove(queryName);
               }

               return true;
            }
         }
      } else {
         throw new IllegalArgumentException("Properties must not be null!");
      }
   }

   private AllowableActions compileAllowableActions(boolean userReadOnly, OrganizationalUnit ou, GenericContainer gc, GenericFile gf) {
      if (ou == null && gc == null && gf == null) {
         throw new IllegalArgumentException("File must not be null!");
      } else {
         boolean isReadOnly = false;
         boolean isRoot = true;
         boolean isFolder = true;
         if (ou == null) {
            isFolder = false;
            isRoot = false;
         } else if (!ou.getName().equals(PropertiesLoaderService.ORG_UNIT_ROOT)) {
            isRoot = false;
         }

         Set<Action> aas = EnumSet.noneOf(Action.class);
         this.addAction(aas, Action.CAN_GET_OBJECT_PARENTS, !isRoot);
         this.addAction(aas, Action.CAN_GET_PROPERTIES, true);
         this.addAction(aas, Action.CAN_UPDATE_PROPERTIES, !userReadOnly && !isReadOnly);
         this.addAction(aas, Action.CAN_MOVE_OBJECT, !userReadOnly && !isRoot);
         this.addAction(aas, Action.CAN_DELETE_OBJECT, !userReadOnly && !isReadOnly && !isRoot);
         this.addAction(aas, Action.CAN_GET_ACL, true);
         if (isFolder) {
            this.addAction(aas, Action.CAN_GET_DESCENDANTS, true);
            this.addAction(aas, Action.CAN_GET_CHILDREN, true);
            this.addAction(aas, Action.CAN_GET_FOLDER_PARENT, !isRoot);
            this.addAction(aas, Action.CAN_GET_FOLDER_TREE, true);
            this.addAction(aas, Action.CAN_CREATE_DOCUMENT, !userReadOnly);
            this.addAction(aas, Action.CAN_CREATE_FOLDER, !userReadOnly);
            this.addAction(aas, Action.CAN_DELETE_TREE, !userReadOnly && !isReadOnly);
         } else {
            this.addAction(aas, Action.CAN_GET_CONTENT_STREAM, true);
            this.addAction(aas, Action.CAN_SET_CONTENT_STREAM, !userReadOnly && !isReadOnly);
            this.addAction(aas, Action.CAN_DELETE_CONTENT_STREAM, !userReadOnly && !isReadOnly);
            this.addAction(aas, Action.CAN_GET_ALL_VERSIONS, true);
         }

         AllowableActionsImpl result = new AllowableActionsImpl();
         result.setAllowableActions(aas);
         return result;
      }
   }

   private void addAction(Set<Action> aas, Action action, boolean condition) {
      if (condition) {
         aas.add(action);
      }

   }

   private Acl compileAcl() {
      AccessControlListImpl result = new AccessControlListImpl();
      result.setAces(new ArrayList());
      Iterator var2 = this.readWriteUserMap.entrySet().iterator();

      while(var2.hasNext()) {
         Map.Entry<String, Boolean> ue = (Map.Entry)var2.next();
         AccessControlPrincipalDataImpl principal = new AccessControlPrincipalDataImpl((String)ue.getKey());
         AccessControlEntryImpl entry = new AccessControlEntryImpl();
         entry.setPrincipal(principal);
         entry.setPermissions(new ArrayList());
         entry.getPermissions().add("cmis:read");
         if (!(Boolean)ue.getValue()) {
            entry.getPermissions().add("cmis:write");
            entry.getPermissions().add("cmis:all");
         }

         entry.setDirect(true);
         result.getAces().add(entry);
      }

      return result;
   }

   private boolean isValidName(String name) {
      return name != null && name.length() != 0 && name.indexOf(File.separatorChar) == -1 && name.indexOf(File.pathSeparatorChar) == -1;
   }

   private boolean isFolderEmpty(File folder) {
      if (!folder.isDirectory()) {
         return true;
      } else {
         String[] fileNames = folder.list();
         return fileNames == null || fileNames.length == 0;
      }
   }

   private boolean checkUser(CallContext context, boolean writeRequired) {
      if (context == null) {
         throw new CmisPermissionDeniedException("No user context!");
      } else {
         Boolean readOnly = (Boolean)this.readWriteUserMap.get(context.getUsername());
         if (readOnly == null) {
            throw new CmisPermissionDeniedException("Unknown user!");
         } else if (readOnly && writeRequired) {
            throw new CmisPermissionDeniedException("No write permission!");
         } else {
            return readOnly;
         }
      }
   }

   private File getFile(String id) {
      try {
         return null;
      } catch (Exception var3) {
         throw new CmisObjectNotFoundException(var3.getMessage(), var3);
      }
   }

   private String getId(File file) {
      try {
         return "";
      } catch (Exception var3) {
         throw new CmisRuntimeException(var3.getMessage(), var3);
      }
   }

   private ObjectData comprobarCarpetaSyngo(CallContext context, Set<String> filter, String objectID, boolean includeAllowableActions, boolean includeAcl, boolean userReadOnly, ObjectInfoHandler objectInfos) throws CmisException {
      LOG.info("Inicio comprobarCarpetaSyngo");

      try {
         LOG.info("**** sUSERNAME: cmis - sPASSWORD: $cmis **** ");
         VA26_OrganizationalUnitAdministrationService serviceOrgUnit = this.syngoService.createOrganizationalUnitServiceStub("cmis", "$cmis");
         GetOrganizationalUnitRequest orgUnitReq = new GetOrganizationalUnitRequest();
         orgUnitReq.setOrganizationalUnitName(objectID);
         GetOrganizationalUnitResponse orgRes = serviceOrgUnit.getOrganizationalUnit(orgUnitReq);
         if (orgRes != null && orgRes.get_return() != null) {
            OrganizationalUnit org = orgRes.get_return();
            if (org.getAlternateDescription() != null && org.getAlternateDescription().contains("<DELETED>")) {
               LOG.info("ComprobarCarpetaSyngo la carpeta existe en syngo pero esta eliminada");
            }

            LOG.info("ComprobarCarpetaSyngo la carpeta existe en syngo");
            LOG.info("Fin comprobarCarpetaSyngo");
            return this.compileObjectData(context, filter, includeAllowableActions, includeAcl, userReadOnly, objectInfos, org, (GenericContainer)null, (GenericFile)null);
         } else {
            LOG.info("ComprobarCarpetaSyngo la carpeta no existe en syngo");
            return null;
         }
      } catch (FileNotFoundException | WsFault var12) {
         LOG.info("ComprobarCarpetaSyngo la carpeta no existe en syngo");
         return null;
      } catch (XMLStreamException | RemoteException var13) {
         LOG.info("ComprobarCarpetaSyngo no contemplada: " + var13);
         throw new CmisException(var13.getMessage(), new CmisFaultType());
      }
   }

   private ObjectData comprobarDocumentoSyngo(CallContext context, Set<String> filter, String objectID, boolean includeAllowableActions, boolean includeAcl, boolean userReadOnly, ObjectInfoHandler objectInfos) throws CmisException {
      LOG.info("Inicio comprobarDocumentoSyngo");

      try {
         GetGenericFileRequest gfReq = new GetGenericFileRequest();
         VA26_QueryService queryService = this.syngoService.createQueryServiceStub("cmis", "$cmis");

         Long num;
         try {
            num = Long.parseLong(objectID);
         } catch (NumberFormatException var13) {
            num = Long.parseLong(SYNGO_GenericDocuments.findGenericDocumentByName(queryService, "cmis"));
         }

         gfReq.setGenericFilePk(num);
         GetGenericFileResponse gfRes = queryService.getGenericFile(gfReq);
         if (gfRes != null && gfRes.get_return() != null) {
            GenericFile fic = gfRes.get_return();
            LOG.info("comprobarDocumentoSyngo el fichero existe en syngo");
            LOG.info("Fin comprobarDocumentoSyngo");
            return this.compileObjectData(context, filter, includeAllowableActions, includeAcl, userReadOnly, objectInfos, (OrganizationalUnit)null, (GenericContainer)null, fic);
         } else {
            LOG.info("comprobarDocumentoSyngo el fichero no existe en syngo");
            return null;
         }
      } catch (FileNotFoundException var14) {
         LOG.info("comprobarDocumentoSyngo la carpeta no existe en syngo");
         return null;
      } catch (RemoteException | XMLStreamException | com.icoserve.ws.va26.client.qs.WsFault var15) {
         LOG.debug("comprobarDocumentoSyngo no contemplada: " + var15);
         throw new CmisException(var15.getMessage(), new CmisFaultType());
      }
   }

   public static List<GenericFile> findAllGenericDocumentsInGenericContainer(VA26_QueryService queryService, String folderId, BigInteger maxItems, BigInteger skipCount) throws CmisException {
      try {
         long max = maxItems != null ? maxItems.longValue() : 20L;
         max = skipCount != null ? max + skipCount.longValue() : max;
         new FindGenericDocumentsRequest();
         GenericDocumentFuzzySearch docSearch = new GenericDocumentFuzzySearch();
         docSearch.setMaximumResults(max);
         new DocumentFuzzySearch();
         List<GenericFile> toReturn = new ArrayList();
         GetGenericFilesForGenericContainerRequest gfgcr = new GetGenericFilesForGenericContainerRequest();
         gfgcr.setGenericContainerPk(Long.valueOf(folderId));
         GetGenericFilesForGenericContainerResponse gcRes = queryService.getGenericFilesForGenericContainer(gfgcr);
         GenericFile[] var12 = gcRes.get_return();
         int var13 = var12.length;

         for(int var14 = 0; var14 < var13; ++var14) {
            GenericFile gf = var12[var14];
            toReturn.add(gf);
         }

         return toReturn.subList(skipCount != null ? skipCount.intValue() : 0, toReturn.size());
      } catch (Exception var16) {
         return null;
      }
   }
}
