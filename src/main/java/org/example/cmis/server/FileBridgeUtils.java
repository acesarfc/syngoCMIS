// Source code is decompiled from a .class file using FernFlower decompiler.
package org.example.cmis.server;

import java.util.GregorianCalendar;
import java.util.HashSet;
import java.util.Set;
import java.util.TimeZone;
import org.apache.chemistry.opencmis.commons.data.Properties;
import org.apache.chemistry.opencmis.commons.data.PropertyData;
import org.apache.chemistry.opencmis.commons.data.PropertyDateTime;
import org.apache.chemistry.opencmis.commons.data.PropertyId;
import org.apache.chemistry.opencmis.commons.data.PropertyString;
import org.apache.chemistry.opencmis.commons.exceptions.CmisInvalidArgumentException;

public final class FileBridgeUtils {
   private FileBridgeUtils() {
   }

   public static boolean getBooleanParameter(Boolean value, boolean def) {
      return value == null ? def : value;
   }

   public static GregorianCalendar millisToCalendar(long millis) {
      GregorianCalendar result = new GregorianCalendar();
      result.setTimeZone(TimeZone.getTimeZone("GMT"));
      result.setTimeInMillis((long)(Math.ceil((double)millis / 1000.0) * 1000.0));
      return result;
   }

   public static Set<String> splitFilter(String filter) {
      if (filter == null) {
         return null;
      } else if (filter.trim().length() == 0) {
         return null;
      } else {
         Set<String> result = new HashSet();
         String[] var2 = filter.split(",");
         int var3 = var2.length;

         for(int var4 = 0; var4 < var3; ++var4) {
            String s = var2[var4];
            s = s.trim();
            if (s.equals("*")) {
               return null;
            }

            if (s.length() > 0) {
               result.add(s);
            }
         }

         result.add("cmis:objectId");
         result.add("cmis:objectTypeId");
         result.add("cmis:baseTypeId");
         return result;
      }
   }

   public static String getObjectTypeId(Properties properties) {
      PropertyData<?> typeProperty = (PropertyData)properties.getProperties().get("cmis:objectTypeId");
      if (!(typeProperty instanceof PropertyId)) {
         throw new CmisInvalidArgumentException("Type Id must be set!");
      } else {
         String typeId = (String)((PropertyId)typeProperty).getFirstValue();
         if (typeId == null) {
            throw new CmisInvalidArgumentException("Type Id must be set!");
         } else {
            return typeId;
         }
      }
   }

   public static String getIdProperty(Properties properties, String name) {
      PropertyData<?> property = (PropertyData)properties.getProperties().get(name);
      return !(property instanceof PropertyId) ? null : (String)((PropertyId)property).getFirstValue();
   }

   public static String getStringProperty(Properties properties, String name) {
      PropertyData<?> property = (PropertyData)properties.getProperties().get(name);
      return !(property instanceof PropertyString) ? null : (String)((PropertyString)property).getFirstValue();
   }

   public static GregorianCalendar getDateTimeProperty(Properties properties, String name) {
      PropertyData<?> property = (PropertyData)properties.getProperties().get(name);
      return !(property instanceof PropertyDateTime) ? null : (GregorianCalendar)((PropertyDateTime)property).getFirstValue();
   }
}
