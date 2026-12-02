package omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums;

/**
 * Broker executed a Wash trade indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum WashTrade {

    /**
     * Broker Executed A Wash Trade
     */
    BROKER_EXECUTED_A_WASH_TRADE('Y'),

    /**
     * All Other Cases
     */
    ALL_OTHER_CASES('N');

    private static final WashTrade[] BY_WIRE = new WashTrade[256];

    static {
        for (WashTrade value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    WashTrade(char wire) {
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
    public static WashTrade get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
