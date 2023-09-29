package br.ufrn.lii.commonsdomain.process;

import br.ufrn.lii.commonsdomain.util.Serial;

import java.io.Serializable;

/**
 *
 * @author Marcelo
 */
public class TagItem implements Serializable, Comparable<TagItem> {

    public static final long serialVersionUID = Serial.TAG_ITEM.getSerialID();

    private Integer id;
    private String idStr;
    private String name;
    private String description;
    private boolean children;
    private boolean node;

    /**
     *
     * @deprecated Esta informacao esta inclusa na classe
     */
    @Deprecated
    private boolean canRead;
    /**
     *
     * @deprecated Esta informacao esta inclusa na classe
     */
    @Deprecated
    private boolean canWrite;

    public TagItem() {
        this.canRead = true;
        this.canWrite = false;
    }

    public String getIdStr() {
        return idStr;
    }

    public void setIdStr(String idStr) {
        this.idStr = idStr;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        if (this.id == null) {
            this.id = id;
        }
    }
    /*
     public void setWriteOrReadAble(int dwAcessRigths) {
     if ((dwAcessRigths & READABLE) == READABLE) {
     canRead = true;
     }

     if ((dwAcessRigths & WRITEABLE) == WRITEABLE) {
     canWrite = true;
     }
     }
     */

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean hasChildren() {
        return children;
    }

    public void setHasChildren(boolean hasChildren) {
        this.children = hasChildren;
    }

    public boolean isNode() {
        return node;
    }

    public void setNode(boolean isNode) {
        this.node = isNode;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final TagItem other = (TagItem) obj;
        if (this.id != other.id && (this.id == null || !this.id.equals(other.id))) {
            return false;
        }
        if ((this.idStr == null) ? (other.idStr != null) : !this.idStr.equals(other.idStr)) {
            return false;
        }
        if ((this.name == null) ? (other.name != null) : !this.name.equals(other.name)) {
            return false;
        }
        return true;
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 59 * hash + (this.id != null ? this.id.hashCode() : 0);
        hash = 59 * hash + (this.idStr != null ? this.idStr.hashCode() : 0);
        hash = 59 * hash + (this.name != null ? this.name.hashCode() : 0);
        return hash;
    }

    @Override
    public String toString() {
        return name == null ? super.toString() : name;
    }

    public int compareTo(TagItem o) {
        if (o == null || o.getId() == null) {
            return 1;
        }

        if (id == null) {
            return -1;
        }

        return id.compareTo(o.getId());
    }

    /**
     * Verifica se a tag tem permissão de leitura
     *
     * @return <code>true</code> caso tenha permissão e <code>false</code> caso
     * contrário.
     * @deprecated Esta funcionalidade foi removida para a classe
     */
    @Deprecated
    public boolean isReadable() {
        return canRead;
    }

    /**
     * Define a propriedade de leitura da tag.
     *
     * @param canRead
     * @deprecated Esta funcionalidade foi removida para a classe
     */
    @Deprecated
    public void setCanRead(boolean canRead) {
        this.canRead = canRead;
    }

    /**
     * Verifica se a tag tem permissão de esrita
     *
     * @return <code>true</code> caso tenha permissão e <code>false</code> caso
     * contrário.
     * @deprecated Esta funcionalidade foi removida para a classe
     */
    @Deprecated
    public boolean isWriteble() {
        return canWrite;
    }

    /**
     * Define a propriedade de escrita da tag.
     *
     * @param canWrite
     * @deprecated Esta funcionalidade foi removida para a classe
     */
    @Deprecated
    public void setCanWrite(boolean canWrite) {
        this.canWrite = canWrite;
    }
}
