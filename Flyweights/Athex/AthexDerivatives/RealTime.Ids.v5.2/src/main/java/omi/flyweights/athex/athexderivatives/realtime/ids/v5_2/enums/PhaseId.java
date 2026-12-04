package omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.enums;

/**
 * The Instrument's trading phase
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PhaseId {

    /**
     * Start Phase, sent when an instrument cannot enter any of the listed trading phases
     */
    START_PHASE(' '),

    /**
     * Pre-Call
     */
    PRE_CALL('P'),

    /**
     * Continuous
     */
    CONTINUOUS('T'),

    /**
     * Phase where the ATC Orders are released in Order Book
     */
    ATC_ORDERS_RELEASED('A'),

    /**
     * Closing Price Trading
     */
    CLOSING_PRICE_TRADING('C'),

    /**
     * Stop, which applies only to instruments traded through Call-Auctions and signals the conclusion of the Auction's opening
     */
    STOP('S');

    private static final PhaseId[] BY_WIRE = new PhaseId[256];

    static {
        for (PhaseId value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PhaseId(char wire) {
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
    public static PhaseId get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
