package omi.flyweights.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums;

/**
 * Note that New trades and Trade Cancel messages can also be generated due to a Clearing changing correction. See Correction Type field for details.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeAction {

    /**
     * New Trade
     */
    NEW_TRADE('N'),

    /**
     * Trade Correction
     */
    TRADE_CORRECTION('C'),

    /**
     * Trade Cancel
     */
    TRADE_CANCEL('X');

    private static final TradeAction[] BY_WIRE = new TradeAction[256];

    static {
        for (TradeAction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradeAction(char wire) {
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
    public static TradeAction get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
