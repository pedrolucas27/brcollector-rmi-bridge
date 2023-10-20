package br.ufrn.lii.client.utils;

import br.ufrn.lii.commonsdomain.GenericData;
import br.ufrn.lii.commonsdomain.process.ProcessData;
import br.ufrn.lii.commonsdomain.process.history.TagInfo;

public class Output {

    public static void printProcessData(ProcessData processData){
        GenericData value = processData.getValue();
        String output = String.format("Data: %s | Qualidade: %s | Valor: %s", processData.getTimeStamp(), processData.getQuality(), value.getStringValue());
        System.out.println(output);
    }

    public static void printTagInfo(TagInfo tagInfo){
        String output = String.format("Tag: %s | Descrição: %s | Tipo: %s", tagInfo.getTag(), tagInfo.getDescription(), tagInfo.getType());
        System.out.println(output);
    }

}
