package br.ufrn.lii.mock;

import br.ufrn.lii.commonsdomain.process.history.TagInfo;

import java.util.List;

public class MockValuesGraybox {

    public static final List<String> readItemsIds = List.of("numeric.random.double", "numeric.random.float", "numeric.random.bool");
    public static String readItemId = "numeric.random.double";
    public static List<String> idsWritingItems = List.of("storage.bool.reg20", "storage.numeric.reg20");
    public static String idWritingItem = "storage.numeric.reg20";

    public static TagInfo getDefaultTagInfo(){
        TagInfo tagInfo = new TagInfo("numeric.random.double");
        tagInfo.setDescription("Random number");
        tagInfo.setType("VT_R8");
        return tagInfo;
    }

    public static List<TagInfo> getMultipleDefaultInfoTags(){
        TagInfo tagInfo0 = new TagInfo("numeric.random.double");
        tagInfo0.setDescription("Random number");
        tagInfo0.setType("VT_R8");

        TagInfo tagInfo1 = new TagInfo("numeric.random.float");
        tagInfo1.setDescription("Random number");
        tagInfo1.setType("VT_R4");

        TagInfo tagInfo2 = new TagInfo("numeric.random.bool");
        tagInfo1.setDescription("Random number");
        tagInfo1.setType("VT_BOOL");

        return List.of(tagInfo0, tagInfo1, tagInfo2);
    }
}
