package br.ufrn.lii.commonsdomain;

import br.ufrn.lii.commonsdomain.util.CommonsDomainUtil;
import br.ufrn.lii.commonsdomain.util.Serial;

import java.io.Serializable;
import java.util.Date;

/**
 * Classe responsável por armazenar um dado, este dado pode ser tipado de acordo
 * com {@link ValueType}.
 *
 * @author LS
 */
public class GenericData implements Serializable {

    public static final long serialVersionUID = Serial.GENERIC_DATA.getSerialID();

    /**
     * Enum que especifica os possiveis tipos de {@link GenericData}
     */
    public enum ValueType {

        DATE, FLOAT, SHORT, DOUBLE, STRING, BOOLEAN, INTEGER, CHARACTER, LONG,
        MATRIZ_DOUBLE, MATRIZ_INTEGER, MATRIZ_FLOAT;
    }

    private final ValueType valueType;
    private final Date dateValue;
    private final Float floatValue;
    private final Short shortValue;
    private final Double doubleValue;
    private final String stringValue;
    private final Boolean booleanValue;
    private final Integer integerValue;
    private final int characterValue;
    private final Long longValue;

    private final Double[][] matrizDouble;
    private final Integer[][] matrizInteger;
    private final Float[][] matrizFloat;

    //<editor-fold defaultstate="collapsed" desc="Metodos geradores estaticos">
    /**
     * Através deste método é possivel gerar uma instancia de
     * {@link GenericData} a partir da matriz de <code>Double</code> repassada.
     *
     * @param matriz Matriz de Double a ser inserida no {@link GenericData}
     * @return Instancia do {@link GenericData} do tipo
     * {@link ValueType#MATRIZ_DOUBLE}
     */
    public static GenericData fromMatrizDouble(Double[][] matriz) {
        return new GenericData(matriz);
    }

    /**
     * Através deste método é possivel gerar uma instancia de
     * {@link GenericData} a partir do vetor de <code>Double</code> repassado.
     *
     * @param array Vetor de Double a ser inserido no {@link GenericData}
     * @return Instancia do {@link GenericData} do tipo
     * {@link ValueType#MATRIZ_DOUBLE}
     */
    public static GenericData fromArrayDouble(Double[] array) {
        Double[][] matriz = {array};
        return new GenericData(matriz);
    }

    /**
     * Através deste método é possivel gerar uma instancia de
     * {@link GenericData} a partir da matriz de <code>Integer</code> repassada.
     *
     * @param matriz Matriz de Integer a ser inserida no {@link GenericData}
     * @return Instancia do {@link GenericData} do tipo
     * {@link ValueType#MATRIZ_INTEGER}
     */
    public static GenericData fromMatrizInteger(Integer[][] matriz) {
        return new GenericData(matriz);
    }

    /**
     * Através deste método é possivel gerar uma instancia de
     * {@link GenericData} a partir do vetor de <code>Integer</code> repassado.
     *
     * @param array Vetor de Integer a ser inserido no {@link GenericData}
     * @return Instancia do {@link GenericData} do tipo
     * {@link ValueType#MATRIZ_INTEGER}
     */
    public static GenericData fromArrayInteger(Integer[] array) {
        Integer[][] matriz = {array};
        return new GenericData(matriz);
    }

    /**
     * Através deste método é possivel gerar uma instancia de
     * {@link GenericData} a partir da matriz de <code>Float</code> repassada.
     *
     * @param matriz Matriz de Float a ser inserida no {@link GenericData}
     * @return Instancia do {@link GenericData} do tipo
     * {@link ValueType#MATRIZ_FLOAT}
     */
    public static GenericData fromMatrizFloat(Float[][] matriz) {
        return new GenericData(matriz);
    }

    /**
     * Através deste método é possivel gerar uma instancia de
     * {@link GenericData} a partir do vetor de <code>Float</code> repassado.
     *
     * @param array Vetor de Float a ser inserido no {@link GenericData}
     * @return Instancia do {@link GenericData} do tipo
     * {@link ValueType#MATRIZ_FLOAT}
     */
    public static GenericData fromArrayFloat(Float[] array) {
        Float[][] matriz = {array};
        return new GenericData(matriz);
    }

    /**
     * Cria uma instancia do {@link GenericData} do tipo {@link ValueType#DATE}.
     *
     * @param valor Valor a ser armazenado no objeto.
     * @return Instancia do {@link GenericData} do tipo
     * {@link ValueType#DATE}
     */
    public static GenericData fromDateValue(Date valor) {
        return new GenericData(valor);
    }

    /**
     * Cria uma instancia do {@link GenericData} do tipo
     * {@link ValueType#DOUBLE}.
     *
     * @param valor Valor a ser armazenado no objeto.
     * @return Instancia do {@link GenericData} do tipo
     * {@link ValueType#DOUBLE}
     */
    public static GenericData fromDoubleValue(Double valor) {
        return new GenericData(valor);
    }

    /**
     * Cria uma instancia do {@link GenericData} do tipo
     * {@link ValueType#INTEGER}.
     *
     * @param valor Valor a ser armazenado no objeto.
     * @return Instancia do {@link GenericData} do tipo
     * {@link ValueType#INTEGER}
     */
    public static GenericData fromIntegerValue(Integer valor) {
        return new GenericData(valor);
    }

    /**
     * Cria uma instancia do {@link GenericData} do tipo
     * {@link ValueType#FLOAT}.
     *
     * @param valor Valor a ser armazenado no objeto.
     * @return Instancia do {@link GenericData} do tipo
     * {@link ValueType#FLOAT}
     */
    public static GenericData fromFloatValue(Float valor) {
        return new GenericData(valor);
    }

    /**
     * Cria uma instancia do {@link GenericData} do tipo {@link ValueType#LONG}.
     *
     * @param valor Valor a ser armazenado no objeto.
     * @return Instancia do {@link GenericData} do tipo
     * {@link ValueType#LONG}
     */
    public static GenericData fromLongValue(Long valor) {
        return new GenericData(valor);
    }

    /**
     * Cria uma instancia do {@link GenericData} do tipo
     * {@link ValueType#STRING}.
     *
     * @param valor Valor a ser armazenado no objeto.
     * @return Instancia do {@link GenericData} do tipo
     * {@link ValueType#STRING}
     */
    public static GenericData fromStringValue(String valor) {
        return new GenericData(valor);
    }

    /**
     * Cria uma instancia do {@link GenericData} do tipo
     * {@link ValueType#BOOLEAN}.
     *
     * @param valor Valor a ser armazenado no objeto.
     * @return Instancia do {@link GenericData} do tipo
     * {@link ValueType#BOOLEAN}
     */
    public static GenericData fromBooleanValue(Boolean valor) {
        return new GenericData(valor);
    }

    /**
     * Cria uma instancia do {@link GenericData} do tipo
     * {@link ValueType#CHARACTER}.
     *
     * @param valor Valor a ser armazenado no objeto.
     * @return Instancia do {@link GenericData} do tipo
     * {@link ValueType#CHARACTER}
     */
    public static GenericData fromCharacterValue(Character valor) {
        return new GenericData(valor);
    }

    /**
     * Cria uma instancia do {@link GenericData} do tipo
     * {@link ValueType#SHORT}.
     *
     * @param valor Valor a ser armazenado no objeto.
     * @return Instancia do {@link GenericData} do tipo
     * {@link ValueType#SHORT}
     */
    public static GenericData fromShortValue(Short valor) {
        return new GenericData(valor);
    }
    //</editor-fold>

    //<editor-fold defaultstate="collapsed" desc="Construtores privados">
    private GenericData(Double[][] matriz) {
        valueType = ValueType.MATRIZ_DOUBLE;

        this.matrizDouble = matriz;
        this.matrizInteger = null;
        this.matrizFloat = null;
        this.dateValue = null;
        this.floatValue = null;
        this.shortValue = null;
        this.doubleValue = null;
        this.stringValue = CommonsDomainUtil.fromMatrixDoubleToString(matriz);
        this.booleanValue = null;
        this.integerValue = null;
        this.characterValue = 0;
        this.longValue = null;

    }

    private GenericData(Integer[][] matriz) {
        valueType = ValueType.MATRIZ_INTEGER;

        this.matrizInteger = matriz;
        this.matrizDouble = null;
        this.matrizFloat = null;
        this.dateValue = null;
        this.floatValue = null;
        this.shortValue = null;
        this.doubleValue = null;
        this.stringValue = CommonsDomainUtil.fromMatrixIntegerToString(matriz);
        this.booleanValue = null;
        this.integerValue = null;
        this.characterValue = 0;
        this.longValue = null;
    }

    private GenericData(Float[][] matriz) {
        valueType = ValueType.MATRIZ_FLOAT;

        this.matrizFloat = matriz;
        this.matrizInteger = null;
        this.matrizDouble = null;
        this.dateValue = null;
        this.floatValue = null;
        this.shortValue = null;
        this.doubleValue = null;
        this.stringValue = CommonsDomainUtil.fromMatrixFloatToString(matriz);
        this.booleanValue = null;
        this.integerValue = null;
        this.characterValue = 0;
        this.longValue = null;
    }
    //</editor-fold>

    //<editor-fold defaultstate="collapsed" desc="Constrututores antigos depreciados">
    /**
     * Cria uma instancia do {@link GenericData} do tipo {@link ValueType#DATE}.
     *
     * @param dateValue Valor a ser armazenado no objeto.
     * @deprecated Utilize o metodo gerador estatico
     * {@link GenericData#fromDateValue(Date)}
     */
    @Deprecated
    public GenericData(Date dateValue) {
        valueType = ValueType.DATE;

        this.dateValue = dateValue;
        this.floatValue = ((Long) dateValue.getTime()).floatValue();
        this.shortValue = ((Long) dateValue.getTime()).shortValue();
        this.doubleValue = ((Long) dateValue.getTime()).doubleValue();
        this.stringValue = dateValue.toString();
        this.booleanValue = null;
        this.integerValue = ((Long) dateValue.getTime()).intValue();
        this.characterValue = 0;
        this.longValue = dateValue.getTime();
        this.matrizDouble = null;
        this.matrizInteger = null;
        this.matrizFloat = null;
    }

    /**
     * Cria uma instancia do {@link GenericData} do tipo
     * {@link ValueType#FLOAT}.
     *
     * @param floatValue Valor a ser armazenado no objeto.
     * @deprecated Utilize o metodo gerador estatico
     * {@link GenericData#fromFloatValue(Float)}
     */
    @Deprecated
    public GenericData(Float floatValue) {
        valueType = ValueType.FLOAT;

        this.dateValue = null;
        this.floatValue = floatValue;
        this.shortValue = floatValue.shortValue();
        this.doubleValue = floatValue.doubleValue();
        this.stringValue = floatValue.toString();
        this.booleanValue = Math.abs(floatValue) >= 1;
        this.integerValue = floatValue.intValue();
        this.characterValue = (char) floatValue.intValue();
        this.longValue = floatValue.longValue();
        this.matrizDouble = null;
        this.matrizInteger = null;
        this.matrizFloat = null;
    }

    /**
     * Cria uma instancia do {@link GenericData} do tipo
     * {@link ValueType#SHORT}.
     *
     * @param shortValue Valor a ser armazenado no objeto.
     * @deprecated Utilize o metodo gerador estatico
     * {@link GenericData#fromShortValue(Short)}
     */
    @Deprecated
    public GenericData(Short shortValue) {
        valueType = ValueType.SHORT;

        this.dateValue = null;
        this.floatValue = shortValue.floatValue();
        this.shortValue = shortValue;
        this.doubleValue = shortValue.doubleValue();
        this.stringValue = shortValue.toString();
        this.booleanValue = Math.abs(shortValue) >= 1;
        this.integerValue = shortValue.intValue();
        this.characterValue = (char) shortValue.intValue();
        this.longValue = shortValue.longValue();
        this.matrizDouble = null;
        this.matrizInteger = null;
        this.matrizFloat = null;
    }

    /**
     * Cria uma instancia do {@link GenericData} do tipo
     * {@link ValueType#DOUBLE}.
     *
     * @param doubleValue Valor a ser armazenado no objeto.
     * @deprecated Utilize o metodo gerador estatico
     * {@link GenericData#fromDoubleValue(Double)}
     */
    @Deprecated
    public GenericData(Double doubleValue) {
        valueType = ValueType.DOUBLE;

        this.dateValue = null;
        this.floatValue = doubleValue.floatValue();
        this.shortValue = doubleValue.shortValue();
        this.doubleValue = doubleValue;
        this.stringValue = doubleValue.toString();
        this.booleanValue = Math.abs(doubleValue) >= 1;
        this.integerValue = doubleValue.intValue();
        char c = (char) doubleValue.intValue();
        this.characterValue = c;
        this.longValue = doubleValue.longValue();
        this.matrizDouble = null;
        this.matrizInteger = null;
        this.matrizFloat = null;
    }

    /**
     * Cria uma instancia do {@link GenericData} do tipo
     * {@link ValueType#STRING}.
     *
     * @param stringValue Valor a ser armazenado no objeto.
     * @deprecated Utilize o metodo gerador estatico
     * {@link GenericData#fromStringValue(String)}
     */
    @Deprecated
    public GenericData(String stringValue) {
        valueType = ValueType.STRING;
        this.stringValue = stringValue.toString();

        Character charval;
        try {
            charval = stringValue.charAt(0);
        } catch (Exception ex) {
            charval = '0';
        }

        Double dvalue = null;
        try {
            dvalue = Double.valueOf(stringValue);
        } catch (Exception ex) {
            dvalue = 0d;
        }

        Float fvalue = null;
        try {
            fvalue = Float.valueOf(stringValue);
        } catch (Exception ex) {
            fvalue = 0f;
        }

        Long lvalue = null;

        try {
            lvalue = Long.valueOf(stringValue);
        } catch (Exception ex) {
            lvalue = 0l;
        }

        Integer intvalue = null;
        try {
            intvalue = Integer.valueOf(stringValue);
        } catch (Exception ex) {
            intvalue = 0;
        }

        this.characterValue = charval;
        this.doubleValue = dvalue;
        this.floatValue = fvalue;
        this.longValue = lvalue;
        this.integerValue = intvalue;

        Boolean bvalue = null;

        try {
            bvalue = Math.abs(integerValue) >= 1;
        } catch (Exception ex) {
            bvalue = false;
        }

        Short shortValue = null;

        try {
            shortValue = Short.valueOf(stringValue);
        } catch (Exception ex) {
            shortValue = 0;
        }

        Date date = null;

        try {
            date = new Date(Date.parse(stringValue));
        } catch (Exception ex) {
            date = null;
        }

        this.booleanValue = bvalue;
        this.shortValue = shortValue;
        this.dateValue = date;

        this.matrizDouble = null;
        this.matrizInteger = null;
        this.matrizFloat = null;
    }

    /**
     * Cria uma instancia do {@link GenericData} do tipo
     * {@link ValueType#BOOLEAN}.
     *
     * @param booleanValue Valor a ser armazenado no objeto.
     * @deprecated Utilize o metodo gerador estatico
     * {@link GenericData#fromBooleanValue(Boolean)}
     */
    @Deprecated
    public GenericData(Boolean booleanValue) {
        valueType = ValueType.BOOLEAN;

        this.dateValue = null;
        this.floatValue = booleanValue ? new Float(1) : new Float(0);
        this.shortValue = booleanValue ? new Short("1") : new Short("0");
        this.doubleValue = booleanValue ? new Double(1) : new Double(0);
        this.stringValue = booleanValue.toString();
        this.booleanValue = booleanValue;
        this.integerValue = booleanValue ? new Integer(1) : new Integer(0);
        this.characterValue = booleanValue ? new Character('T') : new Character('F');
        this.longValue = booleanValue ? new Long(1) : new Long(0);

        this.matrizDouble = null;
        this.matrizInteger = null;
        this.matrizFloat = null;
    }

    /**
     * Cria uma instancia do {@link GenericData} do tipo
     * {@link ValueType#INTEGER}.
     *
     * @param integerValue Valor a ser armazenado no objeto.
     * @deprecated Utilize o metodo gerador estatico
     * {@link GenericData#fromIntegerValue(Integer)}
     */
    @Deprecated
    public GenericData(Integer integerValue) {
        valueType = ValueType.INTEGER;

        this.dateValue = null;
        this.floatValue = integerValue.floatValue();
        this.shortValue = integerValue.shortValue();
        this.doubleValue = integerValue.doubleValue();
        this.stringValue = integerValue.toString();
        this.booleanValue = Math.abs(integerValue) >= 1;
        this.integerValue = integerValue;
        this.characterValue = (char) integerValue.intValue();
        this.longValue = integerValue.longValue();

        this.matrizDouble = null;
        this.matrizInteger = null;
        this.matrizFloat = null;
    }

    /**
     * Cria uma instancia do {@link GenericData} do tipo
     * {@link ValueType#CHARACTER}.
     *
     * @param characterValue Valor a ser armazenado no objeto.
     * @deprecated Utilize o metodo gerador estatico
     * {@link GenericData#fromCharacterValue(Character)}
     */
    @Deprecated
    public GenericData(Character characterValue) {

        valueType = ValueType.CHARACTER;

        this.dateValue = null;
        this.characterValue = characterValue;
        this.stringValue = characterValue.toString();
        this.doubleValue = Double.valueOf(characterValue);
        this.floatValue = Float.valueOf(characterValue);
        this.longValue = Long.valueOf(characterValue);
        this.integerValue = Integer.valueOf(characterValue);
        this.booleanValue = Math.abs(integerValue) >= 1;
        this.shortValue = Short.valueOf(stringValue);

        this.matrizDouble = null;
        this.matrizInteger = null;
        this.matrizFloat = null;
    }

    /**
     * Cria uma instancia do {@link GenericData} do tipo {@link ValueType#LONG}.
     *
     * @param longValue Valor a ser armazenado no objeto.
     * @deprecated Utilize o metodo gerador estatico
     * {@link GenericData#fromLongValue(Long)}
     */
    @Deprecated
    public GenericData(Long longValue) {
        valueType = ValueType.LONG;

        this.dateValue = null;
        this.floatValue = longValue.floatValue();
        this.shortValue = longValue.shortValue();
        this.doubleValue = longValue.doubleValue();
        this.stringValue = longValue.toString();
        this.booleanValue = Math.abs(longValue) >= 1;
        this.integerValue = longValue.intValue();
        this.characterValue = (char) longValue.intValue();
        this.longValue = longValue;

        this.matrizDouble = null;
        this.matrizInteger = null;
        this.matrizFloat = null;
    }
    //</editor-fold>

    //<editor-fold defaultstate="collapsed" desc="Metodos gets">
    public Boolean getBooleanValue() {
        return booleanValue;
    }

    public Character getCharacterValue() {
        return (char) characterValue;
    }

    public Date getDateValue() {
        return dateValue;
    }

    public Double getDoubleValue() {
        return doubleValue;
    }

    public Float getFloatValue() {
        return floatValue;
    }

    public Integer getIntegerValue() {
        return integerValue;
    }

    public Long getLongValue() {
        return longValue;
    }

    public Short getShortValue() {
        return shortValue;
    }

    public String getStringValue() {
        return stringValue;
    }

    public Double[][] getMatrizDoubleValue() {
        return matrizDouble;
    }

    public Integer[][] getMatrizIntegerValue() {
        return matrizInteger;
    }

    public Float[][] getMatrizFloatValue() {
        return matrizFloat;
    }

    public ValueType getValueType() {
        return valueType;
    }
    //</editor-fold>

    @Override
    public String toString() {
        return getStringValue();
    }

    @Override
    public boolean equals(Object obj) {
        boolean retorno = false;
        if (obj != null && obj instanceof GenericData) {
            GenericData genericDataObj = (GenericData) obj;
            if (this.valueType != genericDataObj.getValueType()) {
                retorno = false;
            } else {
                retorno = equalsInterno(genericDataObj);
            }
        } else {
            retorno = false;
        }
        return retorno;
    }

    private boolean equalsInterno(GenericData obj) {
        boolean retorno;
        switch (this.valueType) {
            case BOOLEAN: {
                retorno = booleanValue.equals(obj.booleanValue);
                break;
            }
            case CHARACTER: {
                retorno = characterValue == obj.characterValue;
                break;
            }
            case DATE: {
                retorno = dateValue.equals(obj.dateValue);
                break;
            }
            case DOUBLE: {
                retorno = doubleValue.equals(obj.doubleValue);
                break;
            }
            case FLOAT: {
                retorno = floatValue.equals(obj.floatValue);
                break;
            }
            case INTEGER: {
                retorno = integerValue.equals(obj.integerValue);
                break;
            }
            case LONG: {
                retorno = longValue.equals(obj.longValue);
                break;
            }
            case SHORT: {
                retorno = shortValue.equals(obj.shortValue);
                break;
            }
            case STRING: {
                retorno = stringValue.equals(obj.stringValue);
                break;
            }
            case MATRIZ_DOUBLE: {
                retorno = stringValue.equals(obj.stringValue);
                break;
            }
            case MATRIZ_FLOAT: {
                retorno = stringValue.equals(obj.stringValue);
                break;
            }
            case MATRIZ_INTEGER: {
                retorno = stringValue.equals(obj.stringValue);
                break;
            }
            default:
                retorno = false;
        }
        return retorno;
    }

}