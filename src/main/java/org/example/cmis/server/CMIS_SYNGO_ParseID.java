// Source code is decompiled from a .class file using FernFlower decompiler.
package org.example.cmis.server;

public class CMIS_SYNGO_ParseID {
   private String id;
   private SYNGO_TYPE type;

   public CMIS_SYNGO_ParseID(String id) {
      int pos = id.indexOf(95);
      if (id.contains("root")) {
         this.type = SYNGO_TYPE.FOLDER;
         this.id = PropertiesLoaderService.ORG_UNIT_ROOT;
      } else {
         if (pos <= 0) {
            throw new NumberFormatException("Not valid SYNGO ID: " + id);
         }

         String typ = id.substring(0, pos);
         this.type = SYNGO_TYPE.valueOf(typ);
         this.id = id.substring(pos + 1);
      }

   }

   public CMIS_SYNGO_ParseID(SYNGO_TYPE type, String id) {
      this.type = type;
      this.id = id;
   }

   public String toString() {
      return this.type.name() + "_" + this.id;
   }

   public String getId() {
      return this.id;
   }

   public void setId(String id) {
      this.id = id;
   }

   public SYNGO_TYPE getType() {
      return this.type;
   }

   public void setType(SYNGO_TYPE type) {
      this.type = type;
   }
}
