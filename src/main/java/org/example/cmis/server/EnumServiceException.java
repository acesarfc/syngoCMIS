// Source code is decompiled from a .class file using FernFlower decompiler.
package org.example.cmis.server;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "enumServiceException"
)
@XmlEnum
public enum EnumServiceException {
   @XmlEnumValue("constraint")
   CONSTRAINT("constraint"),
   @XmlEnumValue("nameConstraintViolation")
   NAME_CONSTRAINT_VIOLATION("nameConstraintViolation"),
   @XmlEnumValue("contentAlreadyExists")
   CONTENT_ALREADY_EXISTS("contentAlreadyExists"),
   @XmlEnumValue("filterNotValid")
   FILTER_NOT_VALID("filterNotValid"),
   @XmlEnumValue("invalidArgument")
   INVALID_ARGUMENT("invalidArgument"),
   @XmlEnumValue("notSupported")
   NOT_SUPPORTED("notSupported"),
   @XmlEnumValue("objectNotFound")
   OBJECT_NOT_FOUND("objectNotFound"),
   @XmlEnumValue("permissionDenied")
   PERMISSION_DENIED("permissionDenied"),
   @XmlEnumValue("runtime")
   RUNTIME("runtime"),
   @XmlEnumValue("storage")
   STORAGE("storage"),
   @XmlEnumValue("streamNotSupported")
   STREAM_NOT_SUPPORTED("streamNotSupported"),
   @XmlEnumValue("updateConflict")
   UPDATE_CONFLICT("updateConflict"),
   @XmlEnumValue("versioning")
   VERSIONING("versioning");

   private final String value;

   private EnumServiceException(String v) {
      this.value = v;
   }

   public String value() {
      return this.value;
   }

   public static EnumServiceException fromValue(String v) {
      EnumServiceException[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         EnumServiceException c = var1[var3];
         if (c.value.equals(v)) {
            return c;
         }
      }

      throw new IllegalArgumentException(v);
   }
}
