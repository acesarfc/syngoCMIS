// Source code is decompiled from a .class file using FernFlower decompiler.
package org.example.cmis.server;

import java.math.BigInteger;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.chemistry.opencmis.commons.definitions.MutableDocumentTypeDefinition;
import org.apache.chemistry.opencmis.commons.definitions.MutableFolderTypeDefinition;
import org.apache.chemistry.opencmis.commons.definitions.MutablePropertyDefinition;
import org.apache.chemistry.opencmis.commons.definitions.MutableTypeDefinition;
import org.apache.chemistry.opencmis.commons.definitions.PropertyDefinition;
import org.apache.chemistry.opencmis.commons.definitions.TypeDefinition;
import org.apache.chemistry.opencmis.commons.definitions.TypeDefinitionContainer;
import org.apache.chemistry.opencmis.commons.definitions.TypeDefinitionList;
import org.apache.chemistry.opencmis.commons.enums.CmisVersion;
import org.apache.chemistry.opencmis.commons.exceptions.CmisObjectNotFoundException;
import org.apache.chemistry.opencmis.commons.server.CallContext;
import org.apache.chemistry.opencmis.server.support.TypeDefinitionFactory;
import org.apache.log4j.Logger;

public class FileBridgeTypeManager {
   private static final Logger LOG = Logger.getLogger(FileBridgeTypeManager.class);
   private static final String NAMESPACE = "http://chemistry.apache.org/opencmis/fileshare";
   private final TypeDefinitionFactory typeDefinitionFactory = TypeDefinitionFactory.newInstance();
   private final Map<String, TypeDefinition> typeDefinitions;

   public FileBridgeTypeManager() {
      this.typeDefinitionFactory.setDefaultNamespace("http://chemistry.apache.org/opencmis/fileshare");
      this.typeDefinitionFactory.setDefaultControllableAcl(false);
      this.typeDefinitionFactory.setDefaultControllablePolicy(false);
      this.typeDefinitionFactory.setDefaultQueryable(false);
      this.typeDefinitionFactory.setDefaultFulltextIndexed(false);
      this.typeDefinitionFactory.setDefaultTypeMutability(this.typeDefinitionFactory.createTypeMutability(false, false, false));
      this.typeDefinitions = new HashMap();
      MutableFolderTypeDefinition folderType = this.typeDefinitionFactory.createBaseFolderTypeDefinition(CmisVersion.CMIS_1_1);
      this.removeQueryableAndOrderableFlags(folderType);
      this.typeDefinitions.put(folderType.getId(), folderType);
      MutableDocumentTypeDefinition documentType = this.typeDefinitionFactory.createBaseDocumentTypeDefinition(CmisVersion.CMIS_1_1);
      this.removeQueryableAndOrderableFlags(documentType);
      this.typeDefinitions.put(documentType.getId(), documentType);
   }

   public synchronized void addTypeDefinition(TypeDefinition type) {
      if (type == null) {
         throw new IllegalArgumentException("Type must be set!");
      } else if (type.getId() != null && type.getId().trim().length() != 0) {
         if (type.getParentTypeId() != null && type.getParentTypeId().trim().length() != 0) {
            TypeDefinition parentType = (TypeDefinition)this.typeDefinitions.get(type.getParentTypeId());
            if (parentType == null) {
               throw new IllegalArgumentException("Parent type doesn't exist!");
            } else {
               MutableTypeDefinition newType = this.typeDefinitionFactory.copy(type, true);
               Iterator var4 = parentType.getPropertyDefinitions().values().iterator();

               while(var4.hasNext()) {
                  PropertyDefinition<?> propDef = (PropertyDefinition)var4.next();
                  MutablePropertyDefinition<?> basePropDef = this.typeDefinitionFactory.copy(propDef);
                  basePropDef.setIsInherited(true);
                  newType.addPropertyDefinition(basePropDef);
               }

               this.typeDefinitions.put(newType.getId(), newType);
               if (LOG.isDebugEnabled()) {
               }

            }
         } else {
            throw new IllegalArgumentException("Type must have a valid parent id!");
         }
      } else {
         throw new IllegalArgumentException("Type must have a valid id!");
      }
   }

   private void removeQueryableAndOrderableFlags(MutableTypeDefinition type) {
      Iterator var2 = type.getPropertyDefinitions().values().iterator();

      while(var2.hasNext()) {
         PropertyDefinition<?> propDef = (PropertyDefinition)var2.next();
         MutablePropertyDefinition<?> mutablePropDef = (MutablePropertyDefinition)propDef;
         mutablePropDef.setIsQueryable(false);
         mutablePropDef.setIsOrderable(false);
      }

   }

   public synchronized TypeDefinition getInternalTypeDefinition(String typeId) {
      return (TypeDefinition)this.typeDefinitions.get(typeId);
   }

   public synchronized Collection<TypeDefinition> getInternalTypeDefinitions() {
      return this.typeDefinitions.values();
   }

   public TypeDefinition getTypeDefinition(CallContext context, String typeId) {
      TypeDefinition type = (TypeDefinition)this.typeDefinitions.get(typeId);
      if (type == null) {
         throw new CmisObjectNotFoundException("Type '" + typeId + "' is unknown!");
      } else {
         return this.typeDefinitionFactory.copy(type, true, context.getCmisVersion());
      }
   }

   public TypeDefinitionList getTypeChildren(CallContext context, String typeId, Boolean includePropertyDefinitions, BigInteger maxItems, BigInteger skipCount) {
      return this.typeDefinitionFactory.createTypeDefinitionList(this.typeDefinitions, typeId, includePropertyDefinitions, maxItems, skipCount, context.getCmisVersion());
   }

   public List<TypeDefinitionContainer> getTypeDescendants(CallContext context, String typeId, BigInteger depth, Boolean includePropertyDefinitions) {
      return this.typeDefinitionFactory.createTypeDescendants(this.typeDefinitions, typeId, depth, includePropertyDefinitions, context.getCmisVersion());
   }

   public String toString() {
      StringBuilder sb = new StringBuilder();
      Iterator var2 = this.typeDefinitions.values().iterator();

      while(var2.hasNext()) {
         TypeDefinition type = (TypeDefinition)var2.next();
         sb.append('[');
         sb.append(type.getId());
         sb.append(" (");
         sb.append(type.getBaseTypeId().value());
         sb.append(")]");
      }

      return sb.toString();
   }
}
