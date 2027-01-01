package omi.flyweights.finra.finraotc.bbds.dfi.v2018_1a.enums;

/**
 * The Market Participant Quote Condition field indicates the current quotation state for a Market Participant in a given OTCBB issue
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarketParticipantQuoteCondition {

    /**
     * Open
     */
    OPEN('O'),

    /**
     * Closed
     */
    CLOSED('C'),

    /**
     * Periodic Indicative Other Securities
     */
    PERIODIC_INDICATIVE_OTHER_SECURITIES('I'),

    /**
     * Real-time quotes
     */
    REAL_TIME_QUOTES('K'),

    /**
     * Periodic, indicative quotes
     */
    PERIODIC_INDICATIVE_QUOTES('L');

    private static final MarketParticipantQuoteCondition[] BY_WIRE = new MarketParticipantQuoteCondition[256];

    static {
        for (MarketParticipantQuoteCondition value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MarketParticipantQuoteCondition(char wire) {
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
    public static MarketParticipantQuoteCondition get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
