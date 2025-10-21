// Source code is decompiled from a .class file using FernFlower decompiler.
package org.example.cmis.server;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.apache.chemistry.opencmis.commons.exceptions.CmisObjectNotFoundException;

public class FileBridgeRepositoryManager {
   private final Map<String, FileBridgeRepository> repositories = new HashMap();

   public FileBridgeRepositoryManager() {
   }

   public void addRepository(FileBridgeRepository fsr) {
      if (fsr != null && fsr.getRepositoryId() != null) {
         this.repositories.put(fsr.getRepositoryId(), fsr);
      }
   }

   public FileBridgeRepository getRepository(String repositoryId) {
      FileBridgeRepository result = (FileBridgeRepository)this.repositories.get(repositoryId);
      if (result == null) {
         throw new CmisObjectNotFoundException("Unknown repository '" + repositoryId + "'!");
      } else {
         return result;
      }
   }

   public Collection<FileBridgeRepository> getRepositories() {
      return this.repositories.values();
   }

   public String toString() {
      StringBuilder sb = new StringBuilder();
      Iterator var2 = this.repositories.values().iterator();

      while(var2.hasNext()) {
         FileBridgeRepository repository = (FileBridgeRepository)var2.next();
         sb.append('[');
         sb.append(repository.getRepositoryId());
         sb.append(" -> ");
         sb.append(']');
      }

      return sb.toString();
   }
}
