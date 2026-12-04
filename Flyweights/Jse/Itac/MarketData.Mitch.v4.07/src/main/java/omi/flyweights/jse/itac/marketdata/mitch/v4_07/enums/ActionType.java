package omi.flyweights.jse.itac.marketdata.mitch.v4_07.enums;

/**
 * Whether the message reports a trade or the cancellation of one.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ActionType {

    /**
     * Cancelled Trade
     */
    CANCELLED_TRADE('C'),

    /**
     * Trade
     */
    TRADE('N');

    private static final ActionType[] BY_WIRE = new ActionType[256];

    static {
        for (ActionType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ActionType(char wire) {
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
    public static ActionType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
