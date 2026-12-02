package omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums;

/**
 * Self-trade indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum IsSelfTrade {

    /**
     * Broker Executed A Self Trade Using No Trade Feat T Suppress From Tape
     */
    BROKER_EXECUTED_A_SELF_TRADE_USING_NO_TRADE_FEAT_T_SUPPRESS_FROM_TAPE('Y'),

    /**
     * All Other Cases
     */
    ALL_OTHER_CASES('N');

    private static final IsSelfTrade[] BY_WIRE = new IsSelfTrade[256];

    static {
        for (IsSelfTrade value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    IsSelfTrade(char wire) {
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
    public static IsSelfTrade get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
