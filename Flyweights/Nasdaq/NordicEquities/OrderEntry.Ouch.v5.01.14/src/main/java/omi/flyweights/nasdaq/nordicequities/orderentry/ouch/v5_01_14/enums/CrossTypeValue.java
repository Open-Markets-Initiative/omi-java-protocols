package omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_01_14.enums;

/**
 * The cross the order is intended for
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CrossTypeValue {

    /**
     * Closing Cross
     */
    CLOSING_CROSS('C'),

    /**
     * Opening Cross
     */
    OPENING_CROSS('O'),

    /**
     * Scheduled Intraday Cross
     */
    SCHEDULED_INTRADAY_CROSS('I'),

    /**
     * Halt Cross
     */
    HALT_CROSS('H'),

    /**
     * Auction On Demand
     */
    AUCTION_ON_DEMAND('A');

    private static final CrossTypeValue[] BY_WIRE = new CrossTypeValue[256];

    static {
        for (CrossTypeValue value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CrossTypeValue(char wire) {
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
    public static CrossTypeValue get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
