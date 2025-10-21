// Source code is decompiled from a .class file using FernFlower decompiler.
package org.example.cmis.server;

import com.icoserve.ws.va26.client.qs.VA26_QueryService;
import com.icoserve.ws.va26.client.qs.WsFault;
import com.icoserve.ws.va26.client.types.FindPatientsRequest;
import com.icoserve.ws.va26.client.types.FindPatientsResponse;
import com.icoserve.ws.va26.client.types.Patient;
import com.icoserve.ws.va26.client.types.PatientFuzzySearch;
import com.icoserve.ws.va26.client.types.PatientSearch;
import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.apache.chemistry.opencmis.commons.impl.jaxb.CmisPropertiesType;
import org.apache.chemistry.opencmis.commons.impl.jaxb.CmisProperty;
import org.apache.chemistry.opencmis.commons.impl.jaxb.CmisPropertyId;
import org.apache.chemistry.opencmis.commons.impl.jaxb.CmisPropertyString;


public class SYNGO_Patients {
   public static PatientSearch globalpatient = new PatientSearch();

   public SYNGO_Patients() {
   }

   public static PatientSearch extractPatientSearch(CmisPropertiesType properties) throws CmisException {
      return extractPatientSearch(properties, false);
   }

   public static PatientSearch extractPatientSearch(CmisPropertiesType properties, boolean createNew) throws CmisException {
      PatientSearch patSearch = new PatientSearch();
      if (properties != null && properties.getProperty() != null) {
         Iterator var3 = properties.getProperty().iterator();

         while(var3.hasNext()) {
            CmisProperty prop = (CmisProperty)var3.next();
            if (prop.getPropertyDefinitionId().equals("ico:patientFirstName")) {
               patSearch.setFirstName((String)((CmisPropertyString)prop).getValue().get(0));
            }

            if (prop.getPropertyDefinitionId().equals("ico:patientLastName")) {
               patSearch.setLastName((String)((CmisPropertyString)prop).getValue().get(0));
            }

            if (prop.getPropertyDefinitionId().equals("ico:patientID")) {
               try {
                  CMIS_SYNGO_ParseID patientID = new CMIS_SYNGO_ParseID((String)((CmisPropertyId)prop).getValue().get(0));
                  if (patientID.getType() == SYNGO_TYPE.PATIENT) {
                     patSearch.setPatientId(patientID.getId());
                  }
               } catch (NumberFormatException var6) {
                  patSearch.setPatientId((String)((CmisPropertyString)prop).getValue().get(0));
               }
            }

            if (prop.getPropertyDefinitionId().equals("ico:patientBirth")) {
            }

            if (prop.getPropertyDefinitionId().equals("ico:patientSex")) {
               patSearch.setSex((String)((CmisPropertyString)prop).getValue().get(0));
            }
         }

         if ((patSearch.getPatientId() == null || patSearch.getPatientId().length() < 1) && createNew) {
            patSearch = globalpatient;
         }

         return patSearch;
      } else {
         throw new CmisException("Properties must not be empty", new CmisFaultType());
      }
   }

   public static List<Patient> searchPatientsInOU(VA26_QueryService queryService, CMIS_SYNGO_ParseID folder, long maxItems, long skipCount) throws CmisException {
      try {
         if (folder.getType() == SYNGO_TYPE.FOLDER && !folder.getId().equals(PropertiesLoaderService.ORG_UNIT_ROOT)) {
         }

         PatientFuzzySearch patFuzSearch = new PatientFuzzySearch();
         patFuzSearch.setPatientId("%");
         FindPatientsRequest patsReq = new FindPatientsRequest();
         patsReq.setPatientFuzzySearch(patFuzSearch);
         FindPatientsResponse patsRes = queryService.findPatients(patsReq);
         List<Patient> toReturn = new ArrayList();
         if (patsRes != null && patsRes.get_return() != null) {
            int i = 0;
            Patient[] var11 = patsRes.get_return();
            int var12 = var11.length;

            for(int var13 = 0; var13 < var12; ++var13) {
               Patient pat = var11[var13];
               if ((long)i >= skipCount) {
                  if (maxItems > 0L && (long)toReturn.size() >= maxItems) {
                     break;
                  }

                  toReturn.add(pat);
                  ++i;
               }
            }
         }

         return toReturn;
      } catch (WsFault | RemoteException var15) {
         throw new CmisException(var15 instanceof WsFault ? ((WsFault)var15).getFaultMessage().getWsFault().getMessage() : var15.getMessage(), new CmisFaultType());
      } catch (Exception var16) {
         throw new CmisException(var16.getMessage(), new CmisFaultType());
      }
   }

   static {
      globalpatient.setFirstName("Paciente0");
      globalpatient.setLastName("Paciente0");
      globalpatient.setPatientId("0");
   }
}
