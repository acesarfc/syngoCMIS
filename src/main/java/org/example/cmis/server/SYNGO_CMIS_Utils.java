// Source code is decompiled from a .class file using FernFlower decompiler.
package org.example.cmis.server;

public class SYNGO_CMIS_Utils {
   public SYNGO_CMIS_Utils() {
   }

   public static CMIS_SYNGO_ParseID validFolderId(String folderId) {
      if (folderId != null && folderId.length() > 3) {
         CMIS_SYNGO_ParseID folder = new CMIS_SYNGO_ParseID(folderId);
         if (folder.getType() == SYNGO_TYPE.FOLDER) {
            return folder;
         }
      }

      return null;
   }
}
