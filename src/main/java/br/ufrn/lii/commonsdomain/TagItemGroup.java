package br.ufrn.lii.commonsdomain;

import br.ufrn.lii.commonsdomain.process.TagItem;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/**
 *
 * @author Marcelo
 */
public class TagItemGroup implements Serializable {

    private Integer id;
    private String groupName;
    private List<TagItem> tagList;

    public TagItemGroup(String groupName) {
        this.groupName = groupName;
        this.tagList = new ArrayList<TagItem>();
    }

    public TagItemGroup(String groupName, TagItem tag) {
        this.groupName = groupName;
        this.tagList = new ArrayList<TagItem>();
        tagList.add(tag);
    }

    public TagItemGroup(String groupName, Collection<TagItem> tags) {
        this.groupName = groupName;
        this.tagList = new ArrayList<TagItem>(tags);
    }

    public void setID(Integer id) {
        if (this.id == null) {
            this.id = id;
        }
    }

    public Integer getId() {
        return id;
    }

    public String getGroupName() {
        return groupName;
    }

    public boolean addTag(TagItem tag) {
        return tagList.add(tag);
    }

    public boolean removeTag(TagItem tag) {
        return tagList.remove(tag);
    }

    public int getTagGroupSize() {
        return tagList.size();
    }

    public TagItem getTag(int index) {
        return tagList.get(index);
    }

    public boolean contains(TagItem tag) {
        return tagList.contains(tag);
    }

    public Iterator<TagItem> getIterator() {
        return new Iterator<TagItem>() {
            private int cursor = 0;

            public boolean hasNext() {
                return cursor != tagList.size();
            }

            public TagItem next() {
                return tagList.get(cursor++);
            }

            public void remove() {
                throw new IllegalAccessError("Nao e permitido alterar o grupo apos criado");
            }
        };
    }

    @Override
    public boolean equals(Object obj) {
        boolean equal = false;

        if (obj != null && getClass() == obj.getClass()) {

            final TagItemGroup other = (TagItemGroup) obj;

            if ((this.groupName == null) ? (other.groupName != null) : this.groupName.equals(other.groupName)) {
                equal = true;
            }
        }

        return equal;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 37 * hash + (this.groupName != null ? this.groupName.hashCode() : 0);
        return hash;
    }

    @Override
    public String toString() {
        return groupName == null ? super.toString() : groupName;
    }
}
