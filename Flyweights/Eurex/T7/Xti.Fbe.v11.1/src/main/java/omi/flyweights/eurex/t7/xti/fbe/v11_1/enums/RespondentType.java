package omi.flyweights.eurex.t7.xti.fbe.v11_1.enums;

/**
 * Defines the RespondentType values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RespondentType {

    /**
     * Respondents specified by requestor
     */
    SPECIFIED_MARKET_PARTICIPANTS((short) 2),

    /**
     * Respondents specified by requestor and SmartRfQ processing
     */
    SPECIFIED_AND_SMART_RFQ_SELECTED_PARTICIPANTS((short) 100),

    /**
     * Respondents specified by SmartRfQ processing
     */
    SMART_RFQ_SELECTED_PARTICIPANTS((short) 101),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final RespondentType[] BY_WIRE = new RespondentType[256];

    static {
        for (RespondentType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    RespondentType(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static RespondentType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
