// Source code is decompiled from a .class file using FernFlower decompiler.
package org.example.cmis.server;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.GregorianCalendar;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.chemistry.opencmis.commons.impl.server.AbstractServiceFactory;
import org.apache.chemistry.opencmis.commons.server.CallContext;
import org.apache.chemistry.opencmis.commons.server.CmisService;
import org.apache.chemistry.opencmis.server.support.wrapper.CallContextAwareCmisService;
import org.apache.chemistry.opencmis.server.support.wrapper.CmisServiceWrapperManager;
import org.apache.chemistry.opencmis.server.support.wrapper.ConformanceCmisServiceWrapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FileBridgeCmisServiceFactory extends AbstractServiceFactory {
   private static final Logger LOG = LoggerFactory.getLogger(FileBridgeCmisServiceFactory.class);
   private static final String PREFIX_LOGIN = "login.";
   private static final String PREFIX_REPOSITORY = "repository.";
   private static final String SUFFIX_READWRITE = ".readwrite";
   private static final String SUFFIX_READONLY = ".readonly";
   private static final BigInteger DEFAULT_MAX_ITEMS_TYPES = BigInteger.valueOf(50L);
   private static final BigInteger DEFAULT_DEPTH_TYPES = BigInteger.valueOf(-1L);
   private static final BigInteger DEFAULT_MAX_ITEMS_OBJECTS = BigInteger.valueOf(200L);
   private static final BigInteger DEFAULT_DEPTH_OBJECTS = BigInteger.valueOf(10L);
   private ThreadLocal<CallContextAwareCmisService> threadLocalService = new ThreadLocal();
   private CmisServiceWrapperManager wrapperManager;
   private FileBridgeRepositoryManager repositoryManager;
   private FileBridgeUserManager userManager;
   private FileBridgeTypeManager typeManager;

   public FileBridgeCmisServiceFactory() {
   }

   public void init(Map<String, String> parameters) {
      LOG.debug("[FileBridgeCmisServiceFactory] init");
      this.wrapperManager = new CmisServiceWrapperManager();
      this.wrapperManager.addWrappersFromServiceFactoryParameters(parameters);
      this.wrapperManager.addOuterWrapper(ConformanceCmisServiceWrapper.class, new Object[]{DEFAULT_MAX_ITEMS_TYPES, DEFAULT_DEPTH_TYPES, DEFAULT_MAX_ITEMS_OBJECTS, DEFAULT_DEPTH_OBJECTS});
      Iterator var2 = parameters.keySet().iterator();

      while(var2.hasNext()) {
         String currentKey = (String)var2.next();
         LOG.debug("[FileBridgeCmisServiceFactory]Key: " + currentKey + " ->Value:" + (String)parameters.get(currentKey));
      }

      this.repositoryManager = new FileBridgeRepositoryManager();
      this.userManager = new FileBridgeUserManager();
      this.typeManager = new FileBridgeTypeManager();
      this.readConfiguration(parameters);
   }

   public void destroy() {
      this.threadLocalService = null;
   }

   public CmisService getService(CallContext context) {
      this.userManager.authenticate(context);
      CallContextAwareCmisService service = (CallContextAwareCmisService)this.threadLocalService.get();
      if (service == null) {
         FileBridgeCmisService fileShareService = new FileBridgeCmisService(this.repositoryManager);
         service = (CallContextAwareCmisService)this.wrapperManager.wrap(fileShareService);
         this.threadLocalService.set(service);
      }

      FileBridgeCallContext fileBridgeCallContext = new FileBridgeCallContext(context);
      fileBridgeCallContext.setRequestTimestamp(new GregorianCalendar());
      service.setCallContext(fileBridgeCallContext);
      return service;
   }

   private void readConfiguration(Map<String, String> parameters) {
      List<String> keys = new ArrayList(parameters.keySet());
      Collections.sort(keys);
      Iterator var3 = keys.iterator();

      while(true) {
         while(var3.hasNext()) {
            String key = (String)var3.next();
            String repositoryId;
            String root;
            if (key.startsWith("login.")) {
               repositoryId = (String)parameters.get(key);
               if (repositoryId != null) {
                  String username = repositoryId;
                  root = "";
                  int x = repositoryId.indexOf(58);
                  if (x > -1) {
                     username = repositoryId.substring(0, x);
                     root = repositoryId.substring(x + 1);
                  }

                  LOG.info("Adding login '{}'.", username);
                  this.userManager.addLogin(username, root);
               }
            } else if (key.startsWith("repository.")) {
               repositoryId = key.substring("repository.".length()).trim();
               int x = repositoryId.lastIndexOf(46);
               if (x > 0) {
                  repositoryId = repositoryId.substring(0, x);
               }

               if (repositoryId.length() == 0) {
                  throw new IllegalArgumentException("No repository id!");
               }

               String user;
               FileBridgeRepository fsr;
               Iterator var12;
               if (key.endsWith(".readwrite")) {
                  fsr = this.repositoryManager.getRepository(repositoryId);
                  var12 = this.split((String)parameters.get(key)).iterator();

                  while(var12.hasNext()) {
                     user = (String)var12.next();
                     fsr.setUserReadWrite(user);
                  }
               } else if (key.endsWith(".readonly")) {
                  fsr = this.repositoryManager.getRepository(repositoryId);
                  var12 = this.split((String)parameters.get(key)).iterator();

                  while(var12.hasNext()) {
                     user = (String)var12.next();
                     fsr.setUserReadOnly(user);
                  }
               } else {
                  root = (String)parameters.get(key);
                  LOG.info("Adding repository '{}': {}", repositoryId, root);
                  fsr = new FileBridgeRepository(repositoryId, root, this.typeManager);
                  this.repositoryManager.addRepository(fsr);
               }
            }
         }

         return;
      }
   }

   private List<String> split(String csl) {
      if (csl == null) {
         return Collections.emptyList();
      } else {
         List<String> result = new ArrayList();
         String[] var3 = csl.split(",");
         int var4 = var3.length;

         for(int var5 = 0; var5 < var4; ++var5) {
            String s = var3[var5];
            result.add(s.trim());
         }

         return result;
      }
   }
}
