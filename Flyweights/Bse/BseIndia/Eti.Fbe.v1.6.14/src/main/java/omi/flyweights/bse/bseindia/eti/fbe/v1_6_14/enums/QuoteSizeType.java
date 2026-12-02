package omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums;

/**
 * Defines the QuoteSizeType values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum QuoteSizeType {

    /**
     * Total Size (Quote Modification)
     */
    TOTAL_SIZE((short) 1),

    /**
     * Open Size(Quote Entry)
     */
    OPEN_SIZE((short) 2),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final QuoteSizeType[] BY_WIRE = new QuoteSizeType[256];

    static {
        for (QuoteSizeType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    QuoteSizeType(short wire) {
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
    public static QuoteSizeType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
