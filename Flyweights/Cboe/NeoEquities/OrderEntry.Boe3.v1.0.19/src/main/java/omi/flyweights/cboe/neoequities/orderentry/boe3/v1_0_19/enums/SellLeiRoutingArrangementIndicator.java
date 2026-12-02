package omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums;

/**
 * LEIRoutingArrangementIndicator for Sell side
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SellLeiRoutingArrangementIndicator {

    /**
     * No
     */
    NO('N'),

    /**
     * Yes
     */
    YES('Y');

    private static final SellLeiRoutingArrangementIndicator[] BY_WIRE = new SellLeiRoutingArrangementIndicator[256];

    static {
        for (SellLeiRoutingArrangementIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SellLeiRoutingArrangementIndicator(char wire) {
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
    public static SellLeiRoutingArrangementIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
