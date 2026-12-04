package omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_3.enums;

/**
 * Instructs the system whether to disclose the side of the request as stated in the Side field to the market makers or not.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RfqDiscloseSide {

    /**
     * Do Not Disclose
     */
    DO_NOT_DISCLOSE((short) 0),

    /**
     * Disclose
     */
    DISCLOSE((short) 1);

    private static final RfqDiscloseSide[] BY_WIRE = new RfqDiscloseSide[256];

    static {
        for (RfqDiscloseSide value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    RfqDiscloseSide(short wire) {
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
    public static RfqDiscloseSide get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
