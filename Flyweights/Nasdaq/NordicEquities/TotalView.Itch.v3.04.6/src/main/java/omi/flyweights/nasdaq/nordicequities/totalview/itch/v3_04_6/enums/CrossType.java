package omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_6.enums;

/**
 * The cross session the message is generated for
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CrossType {

    /**
     * Opening Cross
     */
    OPENING_CROSS('O'),

    /**
     * Scheduled Intraday Cross
     */
    SCHEDULED_INTRADAY_CROSS('I'),

    /**
     * Closing Cross
     */
    CLOSING_CROSS('C'),

    /**
     * Cross For Halted Securities
     */
    CROSS_FOR_HALTED_SECURITIES('H'),

    /**
     * Auction On Demand
     */
    AUCTION_ON_DEMAND('A');

    private static final CrossType[] BY_WIRE = new CrossType[256];

    static {
        for (CrossType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CrossType(char wire) {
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
    public static CrossType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
