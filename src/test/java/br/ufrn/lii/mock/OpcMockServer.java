package br.ufrn.lii.mock;

import br.ufrn.lii.commonsdomain.process.TagItem;
import br.ufrn.lii.commonsdomain.process.history.TagInfo;

import java.util.List;
import java.util.Objects;

public class OpcMockServer {

    public static List<String> getItemIdsReadable(String serverName){
        if(Objects.equals(serverName, "Matrikon.OPC.Simulation.1")){
            return MockValuesMatrikon.readItemsIds;
        }else if(Objects.equals(serverName, "Graybox.Simulator.1")){
            return MockValuesGraybox.readItemsIds;
        }else {
            throw new UnsupportedOperationException();
        }
    }

    public static String getItemIdReadable(String serverName){
        if(Objects.equals(serverName, "Matrikon.OPC.Simulation.1")){
            return MockValuesMatrikon.readItemId;
        }else if(Objects.equals(serverName, "Graybox.Simulator.1")){
            return MockValuesGraybox.readItemId;
        }else {
            throw new UnsupportedOperationException();
        }
    }

    public static List<String> getItemIdsWriting(String serverName){
        if(Objects.equals(serverName, "Matrikon.OPC.Simulation.1")){
            return MockValuesMatrikon.idsWritingItems;
        }else if(Objects.equals(serverName, "Graybox.Simulator.1")){
            return MockValuesGraybox.idsWritingItems;
        }else {
            throw new UnsupportedOperationException();
        }
    }

    public static String getItemIdWriting(String serverName){
        if(Objects.equals(serverName, "Matrikon.OPC.Simulation.1")){
            return MockValuesMatrikon.idWritingItem;
        }else if(Objects.equals(serverName, "Graybox.Simulator.1")){
            return MockValuesGraybox.idWritingItem;
        }else {
            throw new UnsupportedOperationException();
        }
    }

    public static TagInfo getTagInfo(String serverName){
        if(Objects.equals(serverName, "Matrikon.OPC.Simulation.1")){
            return MockValuesMatrikon.getDefaultTagInfo();
        }else if(Objects.equals(serverName, "Graybox.Simulator.1")){
            return MockValuesGraybox.getDefaultTagInfo();
        }else {
            throw new UnsupportedOperationException();
        }
    }

    public static List<TagInfo> getDefaultInfoTags(String serverName){
        if(Objects.equals(serverName, "Matrikon.OPC.Simulation.1")){
            return MockValuesMatrikon.getMultipleDefaultInfoTags();
        }else if(Objects.equals(serverName, "Graybox.Simulator.1")){
            return MockValuesGraybox.getMultipleDefaultInfoTags();
        }else {
            throw new UnsupportedOperationException();
        }
    }

    public static TagItem mockTag(String idStr){
        TagItem tagItem = new TagItem();
        tagItem.setIdStr(idStr);
        tagItem.setName(idStr);
        return tagItem;
    }



}


