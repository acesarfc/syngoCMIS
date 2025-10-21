// Source code is decompiled from a .class file using FernFlower decompiler.
package org.example.cmis.server;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SyngoGetPropertyValues {
   private static final Logger LOG = LoggerFactory.getLogger(SyngoGetPropertyValues.class);
   InputStream inputStream;
   public static String FILE_CONFIG = "syngo_config.properties";
   public String user;
   public String company1;
   public String company2;
   public String company3;
   public String ORG_UNIT_ROOT;
   public String HASH_PASS;
   public String LOCALE_FILE_CACHING_DIR;
   public String KEYSTORE_PATH;
   public String KEYSTORE_PASSWORD;
   public String WORKING_DIR;
   public int CLIENT_TIMEOUT_MILLIS;
   public String APPLICATION_ID;
   public String CHAIN_NAME;
   public boolean DEBUG = false;
   public String KEYWORD_SERVICE_EPR;
   public String QUERY_SERVICE_EPR;
   public String ORG_UNIT_SERVICE_EPR;
   public String DOC_SERVICE_EPR;
   public String USR_ADM_SERVICE_EPR;
   public String UTIL_SERVICE_EPR;

   public SyngoGetPropertyValues() {
   }

   public void cargarProperties() throws IOException {
      try {
         Properties prop = new Properties();
         this.inputStream = this.getClass().getClassLoader().getResourceAsStream(FILE_CONFIG);
         if (this.inputStream == null) {
            throw new FileNotFoundException("property file '" + FILE_CONFIG + "' not found in the classpath");
         }

         prop.load(this.inputStream);
         this.user = prop.getProperty("user");
         this.company1 = prop.getProperty("company1");
         this.company2 = prop.getProperty("company2");
         this.company3 = prop.getProperty("company3");
         this.WORKING_DIR = prop.getProperty("WORKING_DIR");
         this.LOCALE_FILE_CACHING_DIR = prop.getProperty("LOCALE_FILE_CACHING_DIR");
         this.CLIENT_TIMEOUT_MILLIS = Integer.parseInt(prop.getProperty("CLIENT_TIMEOUT_MILLIS"));
         this.ORG_UNIT_ROOT = prop.getProperty("ORG_UNIT_ROOT");
         this.HASH_PASS = prop.getProperty("HASH_PASS");
         this.KEYWORD_SERVICE_EPR = prop.getProperty("KEYWORD_SERVICE_EPR");
         this.QUERY_SERVICE_EPR = prop.getProperty("QUERY_SERVICE_EPR");
         this.ORG_UNIT_SERVICE_EPR = prop.getProperty("ORG_UNIT_SERVICE_EPR");
         this.UTIL_SERVICE_EPR = prop.getProperty("UTIL_SERVICE_EPR");
         this.DOC_SERVICE_EPR = prop.getProperty("DOC_SERVICE_EPR");
         this.USR_ADM_SERVICE_EPR = prop.getProperty("USR_ADM_SERVICE_EPR");
         this.DEBUG = Boolean.parseBoolean(prop.getProperty("DEBUG"));
         this.KEYSTORE_PATH = prop.getProperty("KEYSTORE_PATH");
         this.KEYSTORE_PASSWORD = prop.getProperty("KEYSTORE_PASSWORD");
         this.APPLICATION_ID = prop.getProperty("APPLICATION_ID");
         this.CHAIN_NAME = prop.getProperty("CHAIN_NAME");
      } catch (Exception var5) {
         LOG.info("Exception: " + var5.getMessage());
      } finally {
         this.inputStream.close();
      }

   }
}
