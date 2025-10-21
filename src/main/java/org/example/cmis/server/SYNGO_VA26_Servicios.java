// Source code is decompiled from a .class file using FernFlower decompiler.
package org.example.cmis.server;

import com.icoserve.ws.va26.client.dms.VA26_DocumentManipulationService;
import com.icoserve.ws.va26.client.dms.VA26_DocumentManipulationServiceStub;
import com.icoserve.ws.va26.client.ks.VA26_KeywordServiceStub;
import com.icoserve.ws.va26.client.oas.VA26_OrganizationalUnitAdministrationService;
import com.icoserve.ws.va26.client.oas.VA26_OrganizationalUnitAdministrationServiceStub;
import com.icoserve.ws.va26.client.ps.VA26_PermissionService;
import com.icoserve.ws.va26.client.ps.VA26_PermissionServiceStub;
import com.icoserve.ws.va26.client.qs.VA26_QueryServiceStub;
import com.icoserve.ws.va26.client.uas.VA26_UserAdministrationService;
import com.icoserve.ws.va26.client.uas.VA26_UserAdministrationServiceStub;
import com.icoserve.ws.va26.client.us.VA26_UtilityService;
import com.icoserve.ws.va26.client.us.VA26_UtilityServiceStub;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Map;
import javax.xml.stream.XMLStreamException;
import org.apache.axiom.om.impl.builder.StAXOMBuilder;
import org.apache.axis2.AxisFault;
import org.apache.axis2.client.Options;
import org.apache.axis2.client.ServiceClient;
import org.apache.axis2.client.Stub;
import org.apache.axis2.context.ConfigurationContext;
import org.apache.axis2.context.ConfigurationContextFactory;
import org.apache.axis2.description.AxisService;
import org.apache.neethi.Policy;
import org.apache.neethi.PolicyEngine;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SYNGO_VA26_Servicios {
   private static final Logger LOG = LoggerFactory.getLogger(SYNGO_VA26_Servicios.class);
   private String repositoryId;
   private SyngoGetPropertyValues config_syngo = new SyngoGetPropertyValues();
   private static SYNGO_VA26_Servicios instance;
   private static Map<String, SYNGO_VA26_Servicios> repository_instances = new HashMap();

   public SYNGO_VA26_Servicios() {
   }

   public SYNGO_VA26_Servicios(String repositoryId) {
      this.repositoryId = repositoryId;
   }

   public void agregarFicheroConfiguracion(SyngoGetPropertyValues _config) {
      this.config_syngo = _config;
   }

   private static SYNGO_VA26_Servicios generateInstanceForRepository(String repositoryId) {
      SYNGO_VA26_Servicios service = new SYNGO_VA26_Servicios(repositoryId);
      repository_instances.put(repositoryId, service);
      return service;
   }

   public VA26_KeywordServiceStub createKeywordServiceStub(String username, String password) throws AxisFault, FileNotFoundException, XMLStreamException {
      ConfigurationContext configContext = ConfigurationContextFactory.createConfigurationContextFromFileSystem(PropertiesLoaderService.WORKING_DIR);
      VA26_KeywordServiceStub keywordService = new VA26_KeywordServiceStub(configContext, PropertiesLoaderService.KEYWORD_SERVICE_EPR);
      this.addStubOptions(keywordService, username, password);
      return keywordService;
   }

   public VA26_QueryServiceStub createQueryServiceStub(String username, String password) throws AxisFault, XMLStreamException, FileNotFoundException {
      ConfigurationContext configContext = ConfigurationContextFactory.createConfigurationContextFromFileSystem(PropertiesLoaderService.WORKING_DIR);
      VA26_QueryServiceStub queryService = new VA26_QueryServiceStub(configContext, PropertiesLoaderService.QUERY_SERVICE_EPR);
      this.addStubOptions(queryService, username, password);
      return queryService;
   }

   public VA26_UtilityService createUtilityServiceStub(String username, String password) throws AxisFault, XMLStreamException, FileNotFoundException {
      ConfigurationContext configContext = ConfigurationContextFactory.createConfigurationContextFromFileSystem(PropertiesLoaderService.WORKING_DIR);
      VA26_UtilityServiceStub queryService = new VA26_UtilityServiceStub(configContext, PropertiesLoaderService.UTIL_SERVICE_EPR);
      this.addStubOptions(queryService, username, password);
      return queryService;
   }

   public VA26_PermissionService createPermissionServiceStub(String username, String password) throws AxisFault, XMLStreamException, FileNotFoundException {
      ConfigurationContext configContext = ConfigurationContextFactory.createConfigurationContextFromFileSystem(PropertiesLoaderService.WORKING_DIR);
      VA26_PermissionServiceStub service = new VA26_PermissionServiceStub(configContext, PropertiesLoaderService.QUERY_SERVICE_EPR);
      this.addStubOptions(service, username, password);
      return service;
   }

   public VA26_UserAdministrationService createUserAdministrationService(String username, String password) throws AxisFault, XMLStreamException, FileNotFoundException {
      ConfigurationContext configContext = ConfigurationContextFactory.createConfigurationContextFromFileSystem(PropertiesLoaderService.WORKING_DIR);
      VA26_UserAdministrationServiceStub service = new VA26_UserAdministrationServiceStub(configContext, PropertiesLoaderService.USR_ADM_SERVICE_EPR);
      this.addStubOptions(service, username, password);
      return service;
   }

   public VA26_OrganizationalUnitAdministrationService createOrganizationalUnitServiceStub(String username, String password) throws AxisFault, XMLStreamException, FileNotFoundException {
      ConfigurationContext configContext = ConfigurationContextFactory.createConfigurationContextFromFileSystem(PropertiesLoaderService.WORKING_DIR);
      VA26_OrganizationalUnitAdministrationServiceStub service = new VA26_OrganizationalUnitAdministrationServiceStub(configContext, PropertiesLoaderService.ORG_UNIT_SERVICE_EPR);
      this.addStubOptions(service, username, password);
      return service;
   }

   public VA26_DocumentManipulationService createDocumentManipulationServiceStub(String username, String password) throws AxisFault, XMLStreamException, FileNotFoundException {
      ConfigurationContext configContext = ConfigurationContextFactory.createConfigurationContextFromFileSystem(PropertiesLoaderService.WORKING_DIR);
      VA26_DocumentManipulationServiceStub service = new VA26_DocumentManipulationServiceStub(configContext, PropertiesLoaderService.DOC_SERVICE_EPR);
      this.addStubOptions(service, username, password);
      return service;
   }

   private void addStubOptions(Stub stub, String username, String password) throws AxisFault, XMLStreamException, FileNotFoundException {
      StAXOMBuilder builder = new StAXOMBuilder(this.config_syngo.WORKING_DIR + "/policy/UsernameTokenPolicy.xml");
      Policy rampartPolicy = PolicyEngine.getPolicy(builder.getDocumentElement());
      ServiceClient serviceClient = stub._getServiceClient();
      AxisService axisService = serviceClient.getAxisService();
      serviceClient.engageModule("rampart");
      axisService.applyPolicy(rampartPolicy);
      Options options = serviceClient.getOptions();
      options.setUserName(username);
      options.setPassword(password);
      options.setProperty("enableMTOM", "true");
      options.setProperty("cacheAttachments", "true");
      options.setProperty("attachmentDIR", this.config_syngo.LOCALE_FILE_CACHING_DIR);
      options.setProperty("sizeThreshold", "400000");
      options.setTimeOutInMilliSeconds((long)this.config_syngo.CLIENT_TIMEOUT_MILLIS);
      options.setProperty("SO_TIMEOUT", this.config_syngo.CLIENT_TIMEOUT_MILLIS);
      options.setProperty("CONNECTION_TIMEOUT", this.config_syngo.CLIENT_TIMEOUT_MILLIS);
      options.setProperty("__CHUNKED__", Boolean.FALSE);
      System.setProperty("javax.net.ssl.trustStore", this.config_syngo.KEYSTORE_PATH);
      System.setProperty("javax.net.ssl.trustStorePassword", this.config_syngo.KEYSTORE_PASSWORD);
   }
}
