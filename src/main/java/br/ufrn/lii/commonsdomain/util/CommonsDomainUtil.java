package br.ufrn.lii.commonsdomain.util;

/**
 *
 * @author Tiago
 */
public class CommonsDomainUtil {

    public static String fromMatrixDoubleToString(Double[][] matrix) {
        StringBuilder builder = new StringBuilder();
        for (Double[] array : matrix) {
            builder.append("[");
            for (Double elemento : array) {
                builder.append(elemento).append(",");
            }
            builder.deleteCharAt(builder.length() - 1);
            builder.append("]\n");
        }
        return builder.toString();
    }

    public static String fromMatrixIntegerToString(Integer[][] matrix) {
        StringBuilder builder = new StringBuilder();
        for (Integer[] array : matrix) {
            builder.append("[");
            for (Integer elemento : array) {
                builder.append(elemento).append(",");
            }
            builder.deleteCharAt(builder.length() - 1);
            builder.append("]\n");
        }
        return builder.toString();
    }

    public static String fromMatrixFloatToString(Float[][] matrix) {
        StringBuilder builder = new StringBuilder();
        for (Float[] array : matrix) {
            builder.append("[");
            for (Float elemento : array) {
                builder.append(elemento).append(",");
            }
            builder.deleteCharAt(builder.length() - 1);
            builder.append("]\n");
        }
        return builder.toString();
    }
}