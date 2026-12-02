package omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums;

/**
 * LEIRoutingArrangementIndicator for Buy side (V1 typo)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BuyLeiRoutingArrangemeantIndicator {

    /**
     * No
     */
    NO('N'),

    /**
     * Yes
     */
    YES('Y');

    private static final BuyLeiRoutingArrangemeantIndicator[] BY_WIRE = new BuyLeiRoutingArrangemeantIndicator[256];

    static {
        for (BuyLeiRoutingArrangemeantIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    BuyLeiRoutingArrangemeantIndicator(char wire) {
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
    public static BuyLeiRoutingArrangemeantIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
