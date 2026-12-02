package omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.enums;

/**
 * Type of cross the trade resulted from.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CrossType {

    /**
     * Regular
     */
    REGULAR('R'),

    /**
     * Internal
     */
    INTERNAL('I'),

    /**
     * Contingent
     */
    CONTINGENT('C'),

    /**
     * Basis
     */
    BASIS('B'),

    /**
     * Vwap
     */
    VWAP('V'),

    /**
     * Derivative Related
     */
    DERIVATIVE_RELATED('D'),

    /**
     * Otherwise Empty String Not Specified
     */
    OTHERWISE_EMPTY_STRING_NOT_SPECIFIED(' '),

    /**
     * Ccp Closing Price
     */
    CCP_CLOSING_PRICE('S'),

    /**
     * Net Asset Value Nav
     */
    NET_ASSET_VALUE_NAV('N');

    private static final CrossType[] BY_WIRE = new CrossType[256];

    static {
        for (CrossType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CrossType(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static CrossType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
