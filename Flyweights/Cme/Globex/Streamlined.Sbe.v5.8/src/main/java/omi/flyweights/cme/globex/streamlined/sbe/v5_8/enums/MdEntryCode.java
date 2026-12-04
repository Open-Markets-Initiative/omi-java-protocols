package omi.flyweights.cme.globex.streamlined.sbe.v5_8.enums;

/**
 * List of conditions describing a index value
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MdEntryCode {

    /**
     * List of conditions describing a index value
     */
    NO_VALUE((short) 255),

    /**
     * Indicative
     */
    INDICATIVE((short) 1),

    /**
     * PreMarket
     */
    PRE_MARKET((short) 2),

    /**
     * PreliminaryClose
     */
    PRELIMINARY_CLOSE((short) 3),

    /**
     * SessionClose
     */
    SESSION_CLOSE((short) 4),

    /**
     * Close
     */
    CLOSE((short) 5);

    private static final MdEntryCode[] BY_WIRE = new MdEntryCode[256];

    static {
        for (MdEntryCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MdEntryCode(short wire) {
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
    public static MdEntryCode get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
