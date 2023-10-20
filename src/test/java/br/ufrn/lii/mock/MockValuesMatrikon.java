package br.ufrn.lii.mock;

import br.ufrn.lii.commonsdomain.process.history.TagInfo;

import java.util.List;

public class MockValuesMatrikon {

    public static final List<String> readItemsIds = List.of("Random.Int1", "Random.Real4", "Random.Boolean");
    public static final String readItemId = "Random.Int4";
    public static final List<String> idsWritingItems = List.of("Bucket Brigade.Boolean", "Bucket Brigade.Int4");
    public static final String idWritingItem = "Bucket Brigade.Int4";

    public static TagInfo getDefaultTagInfo(){
        TagInfo tagInfo = new TagInfo("Random.Int4");
        tagInfo.setDescription("Random value.");
        tagInfo.setType("VT_I4");
        return tagInfo;
    }

    public static List<TagInfo> getMultipleDefaultInfoTags(){
        TagInfo tagInfo0 = new TagInfo("Random.Int4");
        tagInfo0.setDescription("Random value.");
        tagInfo0.setType("VT_I4");

        TagInfo tagInfo1 = new TagInfo("Random.Real4");
        tagInfo1.setDescription("Random value.");
        tagInfo1.setType("VT_R4");

        TagInfo tagInfo2 = new TagInfo("Random.Boolean");
        tagInfo1.setDescription("Random value.");
        tagInfo1.setType("VT_BOOL");

        return List.of(tagInfo0, tagInfo1, tagInfo2);
    }

}
