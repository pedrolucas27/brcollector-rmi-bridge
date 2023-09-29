package br.ufrn.lii.commonsdomain.process;

import br.ufrn.lii.commonsdomain.util.Serial;
import br.ufrn.lii.commonsdomain.GenericData;
import br.ufrn.lii.commonsdomain.Quality;

import java.io.Serializable;
import java.util.Date;

public class ProcessData implements Serializable {

    public static final long serialVersionUID = Serial.PROCESS_DATA.getSerialID();

    private final GenericData value;
    private final Quality quality;
    private final Date timeStamp;

    public ProcessData(Date timeStamp, GenericData value, Quality quality) {
        this.timeStamp = timeStamp;
        this.value = value;
        this.quality = quality;
    }

    public GenericData getValue() {
        return value;
    }

    public Quality getQuality() {
        return quality;
    }

    public Date getTimeStamp() {
        return timeStamp;
    }

    @Override
    public String toString() {
        String retorno;
        if(isNull(value) || isNull(quality) || isNull(timeStamp)){
            retorno = super.toString();
        }else{
            StringBuilder builder = new StringBuilder();
            builder.append("ProcessData:[");
            builder.append(value).append(",");
            builder.append(quality).append(",");
            builder.append(timeStamp).append("]");
            retorno = builder.toString();
        }
        return retorno;
    }

    private boolean isNull(Object obj){
        return obj == null;
    }
}