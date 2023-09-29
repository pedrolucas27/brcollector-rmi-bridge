package br.ufrn.lii.commonsdomain.process.history;

import br.ufrn.lii.commonsdomain.util.Serial;

import java.io.Serializable;
import java.util.List;

/**
 * Armazena as informacoes sobre uma determinada <i>tag</i>.
 *
 * @author Marcelo
 */
public class TagInfo implements Serializable {

    public static final long serialVersionUID = Serial.TAG_INFO.getSerialID();

    public ValueType getValueType() {
        return valueType;
    }

    public enum ValueType {

        DATE, FLOAT, SHORT, DOUBLE, STRING, BOOLEAN, INTEGER, CHARACTER, LONG;
    }
    private ValueType valueType;
    private String description;
    private String type;
    private String engUnit;
    private String tag;
    private String rangeMin;
    private String rangeMax;
    private List<String> digitalStates;

    private boolean canRead;
    private boolean canWrite;

    public TagInfo(String tag) {
        this.tag = tag;
        this.canRead = true;
        this.canWrite = false;
    }

    /**
     * Retorna a descricao deste <i>tag</i>.
     *
     * @return A descricao deste <i>tag</i>.
     */
    public String getDescription() {
        return description;
    }

    /**
     * Seta a descricao deste <i>tag</i>.
     *
     * @param description A nova descricao deste <i>tag</i>.
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Retorna a unidade de engenharia deste <i>tag</i>.
     *
     * @return A unidade de engenharia deste <i>tag</i>.
     */
    public String getEngUnit() {
        return engUnit;
    }

    /**
     * Seta a unidade de engenharia deste <i>tag</i>.
     *
     * @param engUnit A nova unidade de engenharia deste <i>tag</i>.
     */
    public void setEngUnit(String engUnit) {
        this.engUnit = engUnit;
    }

    /**
     * Retonra o tipo deste <i>tag</i>.
     *
     * @return O tipo deste <i>tag</i>.
     */
    public String getType() {
        return type;
    }

    /**
     * Seta o tipo deste <i>tag</i>.
     *
     * @param type O novo tipo deste <i>tag</i>.
     */
    public void setType(String type) {
        this.type = type;
    }

    /**
     * Retorna o nome do <i>tag</i>.
     *
     * @return O nome deste <i>tag</i>.
     */
    public String getTag() {
        return tag;
    }

    /**
     * Seta o tipo deste <i>tag</i>.
     */
    public void setValueType(ValueType valueType) {
        this.valueType = valueType;
    }

    public String getRangeMin() {
        return rangeMin;
    }

    public void setRangeMin(String rangeMin) {
        this.rangeMin = rangeMin;
    }

    public String getRangeMax() {
        return rangeMax;
    }

    public void setRangeMax(String rangeMax) {
        this.rangeMax = rangeMax;
    }

    public List<String> getDigitalStates() {
        return digitalStates;
    }

    public void setDigitalStates(List<String> digitalStates) {
        this.digitalStates = digitalStates;
    }

    /**
     * Verifica se a tag tem permissão de leitura
     *
     * @return <code>true</code> caso tenha permissão e <code>false</code> caso
     * contrário.
     */
    public boolean isReadable() {
        return canRead;
    }

    public void setCanRead(boolean canRead) {
        this.canRead = canRead;
    }

    /**
     * Verifica se a tag tem permissão de esrita
     *
     * @return <code>true</code> caso tenha permissão e <code>false</code> caso
     * contrário.
     */
    public boolean isWriteble() {
        return canWrite;
    }

    public void setCanWrite(boolean canWrite) {
        this.canWrite = canWrite;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final TagInfo other = (TagInfo) obj;
        if ((this.tag == null) ? (other.tag != null) : !this.tag.equals(other.tag)) {
            return false;
        }
        return true;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 17 * hash + (this.tag != null ? this.tag.hashCode() : 0);
        return hash;
    }

    @Override
    public String toString() {
        return tag == null ? super.toString() : tag;
    }
}
