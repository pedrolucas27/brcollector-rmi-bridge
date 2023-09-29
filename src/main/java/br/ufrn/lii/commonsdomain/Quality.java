package br.ufrn.lii.commonsdomain;

import java.io.Serializable;

/**
 * Representa a qualidade de um ítem recuperado do servidor.
 *
 * @author Rivaldo
 */
public class Quality implements Serializable {

    //<editor-fold defaultstate="collapsed" desc="Constantes de Máscara">
    private static final short MASK_QUALITY = Short.parseShort("0000000011111111", 2);
    private static final short MASK_STATE = Short.parseShort("0000000011000000", 2);
    private static final short MASK_SUBSTATE = Short.parseShort("0000000000111100", 2);

    private static final short MASK_GOOD = Short.parseShort("11000000", 2);
    private static final short MASK_BAD = Short.parseShort("00000000", 2);
    private static final short MASK_UNCERTAIN = Short.parseShort("01000000", 2);

    private static final short MASK_NON_SPECIFIC = Short.parseShort("000000", 2);
    private static final short MASK_CONFIGURATION_ERROR = Short.parseShort("000100", 2);
    private static final short MASK_NOT_CONNECTED = Short.parseShort("001000", 2);
    private static final short MASK_DEVICE_FAILURE = Short.parseShort("001100", 2);
    private static final short MASK_SENSOR_FAILURE = Short.parseShort("010000", 2);
    private static final short MASK_LAST_KNOWN_VALUE = Short.parseShort("010100", 2);
    private static final short MASK_COMM_FAILURE = Short.parseShort("011000", 2);
    private static final short MASK_OUT_OF_SERVICE = Short.parseShort("011100", 2);
    private static final short MASK_WAITING_FOR_INITIAL_DATA = Short.parseShort("100000", 2);

    private static final short MASK_LAST_USABLE_VALUE = Short.parseShort("000100", 2);
    private static final short MASK_SENSOR_NOT_ACCURATE = Short.parseShort("010000", 2);
    private static final short MASK_ENGINNERING_UNITS_EXCEEDED = Short.parseShort("010100", 2);
    private static final short MASK_SUB_NORMAL = Short.parseShort("011000", 2);

    private static final short MASK_LOCAL_OVERRIDE = Short.parseShort("011000", 2);
    //</editor-fold>

    public enum State {

        BAD(0, "BAD"),
        UNCERTAIN(1, "UNCERTAIN"),
        GOOD(3, "GOOD"),
        UNKNOWN(-1, "Unknown");

        private int code;
        private String description;

        private State(int code, String description) {
            this.code = code;
            this.description = description;
        }

        public int getCode() {
            return code;
        }

        public String getDescription() {
            return description;
        }
    }

    public enum Substate {

        UNKNOWN(-1, "Unknown"),
        NON_SPECIFIC(0, "Non-specific"),
        CONFIGURATION_ERROR(1, "Configuration Error"),
        NOT_CONNECTED(2, "Not Connected"),
        DEVICE_FAILURE(3, "Device Failure"),
        SENSOR_FAILURE(4, "Sensor Failure"),
        LAST_KNOWN_VALUE(5, "Last Known Value "),
        COMM_FAILURE(6, "Comm Failure"),
        OUT_OF_SERVICE(7, "Out of Service"),
        WAITING_FOR_INITIAL_DATA(8, "Waiting for Initial Data"),
        LAST_USABLE_VALUE(1, "Last Usable Value"),
        SENSOR_NOT_ACCURATE(3, "Sensor Not Accurate"),
        ENGINNERING_UNITS_EXCEEDED(5, "Engineering Units Exceeded"),
        SUB_NORMAL(6, "Sub-Normal"),
        LOCAL_OVERRIDE(6, "Local Override");

        private int code;
        private String description;

        private Substate(int code, String description) {
            this.code = code;
            this.description = description;
        }

        public int getCode() {
            return code;
        }

        public String getDescription() {
            return description;
        }
    }

    private State state;
    private Substate substate;

    public Quality(short value) {
        state = getQualityState(value);
        substate = getQualitySubstate(state, value);
    }

    public State getState() {
        return state;
    }

    public Substate getSubstate() {
        return substate;
    }

    private State getQualityState(short qual) {

        State state = State.UNKNOWN;

        if ((qual & MASK_STATE) == MASK_GOOD) {
            state = State.GOOD;
        } else if ((qual & MASK_STATE) == MASK_BAD) {
            state = State.BAD;
        } else if ((qual & MASK_STATE) == MASK_UNCERTAIN) {
            state = State.UNCERTAIN;
        }

        return state;
    }

    private Substate getQualitySubstate(State state, short qual) {

        Substate substate = Substate.UNKNOWN;

        switch (state) {
            case GOOD:
                substate = getGoodSubstate(qual);
                break;
            case BAD:
                substate = getBadSubstate(qual);
                break;
            case UNCERTAIN:
                substate = getUncertainSubstate(qual);
                break;
        }

        return substate;
    }

    private Substate getGoodSubstate(short qual) {

        Substate substate = null;

        if ((qual & MASK_SUBSTATE) == MASK_NON_SPECIFIC) {
            substate = Substate.NON_SPECIFIC;
        } else if ((qual & MASK_SUBSTATE) == MASK_LOCAL_OVERRIDE) {
            substate = Substate.LOCAL_OVERRIDE;
        }

        return substate;
    }

    private Substate getUncertainSubstate(short qual) {

        Substate substate = null;

        if ((qual & MASK_SUBSTATE) == MASK_NON_SPECIFIC) {
            substate = Substate.NON_SPECIFIC;
        } else if ((qual & MASK_SUBSTATE) == MASK_LAST_USABLE_VALUE) {
            substate = Substate.LAST_USABLE_VALUE;
        } else if ((qual & MASK_SUBSTATE) == MASK_SENSOR_NOT_ACCURATE) {
            substate = Substate.SENSOR_NOT_ACCURATE;
        } else if ((qual & MASK_SUBSTATE) == MASK_ENGINNERING_UNITS_EXCEEDED) {
            substate = Substate.ENGINNERING_UNITS_EXCEEDED;
        } else if ((qual & MASK_SUBSTATE) == MASK_SUB_NORMAL) {
            substate = Substate.SUB_NORMAL;
        }

        return substate;
    }

    private Substate getBadSubstate(short qual) {

        Substate substate = null;

        if ((qual & MASK_SUBSTATE) == MASK_NON_SPECIFIC) {
            substate = Substate.NON_SPECIFIC;
        } else if ((qual & MASK_SUBSTATE) == MASK_CONFIGURATION_ERROR) {
            substate = Substate.CONFIGURATION_ERROR;
        } else if ((qual & MASK_SUBSTATE) == MASK_NOT_CONNECTED) {
            substate = Substate.NOT_CONNECTED;
        } else if ((qual & MASK_SUBSTATE) == MASK_DEVICE_FAILURE) {
            substate = Substate.DEVICE_FAILURE;
        } else if ((qual & MASK_SUBSTATE) == MASK_SENSOR_FAILURE) {
            substate = Substate.SENSOR_FAILURE;
        } else if ((qual & MASK_SUBSTATE) == MASK_LAST_KNOWN_VALUE) {
            substate = Substate.LAST_KNOWN_VALUE;
        } else if ((qual & MASK_SUBSTATE) == MASK_COMM_FAILURE) {
            substate = Substate.COMM_FAILURE;
        } else if ((qual & MASK_SUBSTATE) == MASK_OUT_OF_SERVICE) {
            substate = Substate.OUT_OF_SERVICE;
        } else if ((qual & MASK_SUBSTATE) == MASK_WAITING_FOR_INITIAL_DATA) {
            substate = Substate.WAITING_FOR_INITIAL_DATA;
        }

        return substate;
    }

    public boolean isGoodQuality() {
        return getState() == State.GOOD;
    }

    public boolean isBadQuality() {
        return getState() == State.BAD;
    }

    public boolean isUncertainQuality() {
        return getState() == State.UNCERTAIN;
    }

    @Override
    public String toString() {

        StringBuilder builder = new StringBuilder("");

        if (state == null) {
            builder.append(super.toString());
        } else {
            builder.append(state.getDescription());

            if (getSubstate() != null) {
                builder.append(" (");
                builder.append(getSubstate().getDescription());
                builder.append(")");
            }
        }

        return builder.toString();
    }
}
