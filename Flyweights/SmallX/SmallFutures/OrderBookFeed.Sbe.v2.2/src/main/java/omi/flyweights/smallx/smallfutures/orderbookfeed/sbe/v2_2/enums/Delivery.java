package omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.enums;

/**
 * Delivery style
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Delivery {

    /**
     * CASH
     */
    CASH('C'),

    /**
     * PHYSICAL
     */
    PHYSICAL('P');

    private static final Delivery[] BY_WIRE = new Delivery[256];

    static {
        for (Delivery value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Delivery(char wire) {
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
    public static Delivery get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
