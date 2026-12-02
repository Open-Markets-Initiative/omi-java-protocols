package omi.flyweights.tadawul.saudiexchange.orderentry.ouch.v0_7.enums;

/**
 * Added if the order was the passive (resting) order in the execution. Removed if the order was the aggressor (incoming) order. Uncross for all auction executions
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LiquidityFlag {

    /**
     * Added Passive Resting Order In The Execution
     */
    ADDED_PASSIVE_RESTING_ORDER_IN_THE_EXECUTION('A'),

    /**
     * Removed Aggressor Incoming Order In The Execution
     */
    REMOVED_AGGRESSOR_INCOMING_ORDER_IN_THE_EXECUTION('R'),

    /**
     * Uncross For All Auction Executions
     */
    UNCROSS_FOR_ALL_AUCTION_EXECUTIONS('U');

    private static final LiquidityFlag[] BY_WIRE = new LiquidityFlag[256];

    static {
        for (LiquidityFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LiquidityFlag(char wire) {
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
    public static LiquidityFlag get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
