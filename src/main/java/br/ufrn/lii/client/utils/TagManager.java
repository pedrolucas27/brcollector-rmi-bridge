package br.ufrn.lii.client.utils;

import br.ufrn.lii.commonsdomain.process.TagItem;

public class TagManager {

    public static TagItem createTagItem(String idStr, String name) {
        TagItem tagItem = new TagItem();
        tagItem.setIdStr(idStr);
        tagItem.setName(name);
        return tagItem;
    }
}
