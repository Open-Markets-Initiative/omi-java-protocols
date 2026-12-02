package omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums;

/**
 * Broker executed a Principal trade indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PrincipalTrade {

    /**
     * Broker Executed A Principal Trade
     */
    BROKER_EXECUTED_A_PRINCIPAL_TRADE('Y'),

    /**
     * All Other Cases
     */
    ALL_OTHER_CASES('N');

    private static final PrincipalTrade[] BY_WIRE = new PrincipalTrade[256];

    static {
        for (PrincipalTrade value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PrincipalTrade(char wire) {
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
    public static PrincipalTrade get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
