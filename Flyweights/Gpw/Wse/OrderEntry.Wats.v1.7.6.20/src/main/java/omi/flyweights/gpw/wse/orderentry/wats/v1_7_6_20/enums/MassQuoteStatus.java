package omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums;

/**
 * Status of the given mass quote order
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MassQuoteStatus {

    /**
     * Mass quote acknowledged by system
     */
    ACCEPTED((short) 1),

    /**
     * Mass quote rejected
     */
    REJECTED((short) 2);

    private static final MassQuoteStatus[] BY_WIRE = new MassQuoteStatus[256];

    static {
        for (MassQuoteStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MassQuoteStatus(short wire) {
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
    public static MassQuoteStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
