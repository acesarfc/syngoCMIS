// Source code is decompiled from a .class file using FernFlower decompiler.
package org.example.cmis.server;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.apache.chemistry.opencmis.commons.exceptions.CmisPermissionDeniedException;
import org.apache.chemistry.opencmis.commons.server.CallContext;

public class FileBridgeUserManager {
   private final Map<String, String> logins = new HashMap();

   public FileBridgeUserManager() {
   }

   public synchronized Collection<String> getLogins() {
      return this.logins.keySet();
   }

   public synchronized void addLogin(String username, String password) {
      if (username != null && password != null) {
         this.logins.put(username.trim(), password);
      }
   }

   public synchronized String authenticate(CallContext context) {
      if (!this.authenticate(context.getUsername(), context.getPassword())) {
         throw new CmisPermissionDeniedException("Invalid username or password.");
      } else {
         return context.getUsername();
      }
   }

   private synchronized boolean authenticate(String username, String password) {
      String pwd = (String)this.logins.get(username);
      return pwd == null ? false : pwd.equals(password);
   }

   public String toString() {
      StringBuilder sb = new StringBuilder();
      Iterator var2 = this.logins.keySet().iterator();

      while(var2.hasNext()) {
         String user = (String)var2.next();
         sb.append('[');
         sb.append(user);
         sb.append(']');
      }

      return sb.toString();
   }
}
