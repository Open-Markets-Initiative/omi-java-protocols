package omi.flyweights.eurex.t7.eti.fbe.v13_1.enums;

/**
 * Defines the RespondentType values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RespondentType {

    /**
     * Respondents are known during a negotiation
     */
    ALL_MARKET_PARTICIPANTS((short) 1),

    /**
     * Respondents are anonymized after negotiation start, Requester will remain anonymous from start
     */
    ANONYMOUS((short) 102),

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
