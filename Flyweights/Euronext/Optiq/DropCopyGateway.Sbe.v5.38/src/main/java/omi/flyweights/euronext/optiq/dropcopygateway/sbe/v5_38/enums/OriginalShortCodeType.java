package omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.enums;

/**
 * originalShortCodeType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OriginalShortCodeType {

    /**
     * Original_EWFSC
     */
    ORIGINAL_EWFSC((short) 1),

    /**
     * Original_CISC
     */
    ORIGINAL_CISC((short) 2),

    /**
     * Original_INVSC
     */
    ORIGINAL_INVSC((short) 3),

    /**
     * Original_NBSC
     */
    ORIGINAL_NBSC((short) 4),

    /**
     * originalShortCodeType
     */
    NO_VALUE((short) 255);

    private static final OriginalShortCodeType[] BY_WIRE = new OriginalShortCodeType[256];

    static {
        for (OriginalShortCodeType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    OriginalShortCodeType(short wire) {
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
    public static OriginalShortCodeType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
