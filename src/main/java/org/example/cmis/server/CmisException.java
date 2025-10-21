// Source code is decompiled from a .class file using FernFlower decompiler.
package org.example.cmis.server;

import javax.xml.ws.WebFault;

@WebFault(
   name = "cmisFault",
   targetNamespace = "http://docs.oasis-open.org/ns/cmis/messaging/200908/"
)
public class CmisException extends Exception {
   /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
   private CmisFaultType faultInfo;

   public CmisException(String message, CmisFaultType faultInfo) {
      super(message);
      this.faultInfo = faultInfo;
   }

   public CmisException(String message, CmisFaultType faultInfo, Throwable cause) {
      super(message, cause);
      this.faultInfo = faultInfo;
   }

   public CmisFaultType getFaultInfo() {
      return this.faultInfo;
   }
}
