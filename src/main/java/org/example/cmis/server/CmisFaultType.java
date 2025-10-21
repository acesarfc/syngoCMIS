// Source code is decompiled from a .class file using FernFlower decompiler.
package org.example.cmis.server;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAnyElement;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "cmisFaultType",
   propOrder = {"type", "code", "message", "any"}
)
public class CmisFaultType {
   @XmlElement(
      required = true
   )
   protected EnumServiceException type;
   @XmlElement(
      required = true
   )
   protected BigInteger code;
   @XmlElement(
      required = true
   )
   protected String message;
   @XmlAnyElement(
      lax = true
   )
   protected List<Object> any;

   public CmisFaultType() {
   }

   public EnumServiceException getType() {
      return this.type;
   }

   public void setType(EnumServiceException value) {
      this.type = value;
   }

   public BigInteger getCode() {
      return this.code;
   }

   public void setCode(BigInteger value) {
      this.code = value;
   }

   public String getMessage() {
      return this.message;
   }

   public void setMessage(String value) {
      this.message = value;
   }

   public List<Object> getAny() {
      if (this.any == null) {
         this.any = new ArrayList();
      }

      return this.any;
   }
}
