package omi.flyweights.jpx.sseequities.marketbyorder.flex.v1_1.enums;

/**
 * Indicates application of the Short Selling Regulation
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ShortSellingStatus {

    /**
     * Short Selling Regulation Is Not Applied
     */
    SHORT_SELLING_REGULATION_IS_NOT_APPLIED((short) 0),

    /**
     * Short Selling Regulation Is Applied
     */
    SHORT_SELLING_REGULATION_IS_APPLIED((short) 1);

    private static final ShortSellingStatus[] BY_WIRE = new ShortSellingStatus[256];

    static {
        for (ShortSellingStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ShortSellingStatus(short wire) {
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
    public static ShortSellingStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
