package omi.flyweights.jpx.nseequities.marketbyorder.flex.v1_1.enums;

/**
 * Indicates the side whose order triggered the execution
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TriggeredSide {

    /**
     * Sell Order
     */
    SELL_ORDER('S'),

    /**
     * Buy Order
     */
    BUY_ORDER('B'),

    /**
     * Itayose Execution
     */
    ITAYOSE_EXECUTION(' ');

    private static final TriggeredSide[] BY_WIRE = new TriggeredSide[256];

    static {
        for (TriggeredSide value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TriggeredSide(char wire) {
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
    public static TriggeredSide get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
