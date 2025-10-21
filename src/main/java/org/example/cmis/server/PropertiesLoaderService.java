// Source code is decompiled from a .class file using FernFlower decompiler.
package org.example.cmis.server;

import java.util.Properties;

public class PropertiesLoaderService {
   public static Properties properties;
   public static Properties propertiesRepository;
   public static String APP_FILE = "application.properties";
   public static String REPOSITORY_FILE = "repositories.properties";
   public static String ORG_UNIT_ROOT = "ROOTWALQA";
   public static String HASH_PASS = "HASH_PASS";
   public static String LOCALE_FILE_CACHING_DIR = "C:\\\\var\\tmp";
   public static String KEYSTORE_PATH = "C:\\\\var\\resources\\webservice_api.jks";
   public static String KEYSTORE_PASSWORD = "changeit";
   public static String WORKING_DIR = System.getProperty("catalina.base");
   public static int CLIENT_TIMEOUT_MILLIS = 12000;
   public static String APPLICATION_ID = "SyngoCMIS";
   public static String CHAIN_NAME = "gda_default_archive_rule";
   public static boolean DEBUG = false;
   public static String KEYWORD_SERVICE_EPR = "https://10.181.2.50/ws_api/services/GDASHARE/VA28/KeywordService";
   public static String QUERY_SERVICE_EPR = "https://10.181.2.50/ws_api/services/GDASHARE/VA28/QueryService";
   public static String ORG_UNIT_SERVICE_EPR = "https://10.181.2.50/ws_api/services/GDASHARE/VA28/OrganizationalUnitAdministrationService";
   public static String DOC_SERVICE_EPR = "https://10.181.2.50/ws_api/services/GDASHARE/VA28/DocumentManipulationService";
   public static String USR_ADM_SERVICE_EPR = "https://10.181.2.50/ws_api/services/GDASHARE/VA28/UserAdministrationService";
   public static String UTIL_SERVICE_EPR = "https://10.181.2.50/ws_api/services/GDASHARE/VA28/UtilityService";
   public static final String ACCESSION_NUMBER = "ico:accessionNumber";
   public static final String ORGANIZATIONAL_UNIT = "ico:ou";
   public static final String GENERIC_FILE = "ico:genericFile";
   public static final String GENERIC_CONTAINER = "ico:genericContainer";
   public static final String DICOM_IMAGE = "ico:dicomImage";
   public static final String DICOM_SERIES = "ico:dicomSeries";
   public static final String DICOM_STUDY = "ico:dicomStudy";
   public static final String DOCUMENT_TYPE = "ico:documentType";
   public static final String DOCUMENT_DESCRIPTION = "ico:documentDescription";
   public static final String CONTAINER_ID = "ico:containerID";
   public static final String CONTAINER_PK = "ico:containerPK";
   public static final String CONTAINER_UID = "ico:containerUID";
   public static final String STUDY_ID = "ico:studyID";
   public static final String IMAGE_ID = "ico:imageID";
   public static final String STUDY_PK = "ico:studyPK";
   public static final String STUDY_UID = "ico:studyUID";
   public static final String SERIES_ID = "ico:seriesID";
   public static final String SERIES_PK = "ico:seriesPK";
   public static final String SERIES_UID = "ico:seriesUID";
   public static final String PATIENT = "ico:patient";
   public static final String PATIENT_ID = "ico:patientID";
   public static final String PATIENT_FIRSTNAME = "ico:patientFirstName";
   public static final String PATIENT_LASTNAME = "ico:patientLastName";
   public static final String PATIENT_SEX = "ico:patientSex";
   public static final String PATIENT_BIRTH = "ico:patientBirth";
   public static final String DESCRIPTION = "ico:description";
   public static final String FILE_UID = "ico:fileUID";
   public static final String FILE_PK = "ico:filePK";
   public static final String FILE_ID = "ico:fileID";
   public static final String IMAGE_TYPE = "ico:imageType";
   public static final String IMAGE_FRAME_NUMBER = "ico:imageFrameNumber";
   public static final String ORGANIZATIONAL_UNIT_NAME = "ico:ouName";
   public static final String REFERRING_PHYSICIAN_NAME = "ico:referringPhysicianName";
   public static final String STUDY_MODALITIES = "ico:studyModalities";

   public PropertiesLoaderService() {
   }
}
