package omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_92.enums;

/**
 * Indicates if order is All or None Order:
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AllOrNone {

    /**
     * All or None Order
     */
    ALL_OR_NONE_ORDER('Y'),

    /**
     * Not All or None Order
     */
    NOT_ALL_OR_NONE_ORDER('N');

    private static final AllOrNone[] BY_WIRE = new AllOrNone[256];

    static {
        for (AllOrNone value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AllOrNone(char wire) {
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
    public static AllOrNone get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
