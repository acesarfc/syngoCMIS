// Source code is decompiled from a .class file using FernFlower decompiler.
package org.example.cmis.server;

import java.util.GregorianCalendar;
import org.apache.chemistry.opencmis.commons.server.CallContext;
import org.apache.chemistry.opencmis.server.support.CallContextWrapper;

public class FileBridgeCallContext extends CallContextWrapper {
   public static final String REQUEST_TIMESTAMP_KEY = "request.timestamp";
   private GregorianCalendar requestTimestamp;

   public FileBridgeCallContext(CallContext context) {
      super(context);
   }

   public Object get(String key) {
      return "request.timestamp".equals(key) ? this.requestTimestamp : super.get(key);
   }

   public void setRequestTimestamp(GregorianCalendar requestTimestamp) {
      this.requestTimestamp = requestTimestamp;
   }

   public GregorianCalendar getRequestTimestamp() {
      return this.requestTimestamp;
   }
}
