package omi.flyweights.nasdaq.utdf.output.utp.v3_0_hft.enums;

/**
 * Participant Price Change Indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ParticipantPriceChangeIndicator {

    /**
     * No Prices Changed
     */
    NO_PRICES_CHANGED('0'),

    /**
     * Participant Last Price Changed
     */
    PARTICIPANT_LAST_PRICE_CHANGED('1'),

    /**
     * Participant Low Price Changed
     */
    PARTICIPANT_LOW_PRICE_CHANGED('2'),

    /**
     * Participant Last And Low Prices Changed
     */
    PARTICIPANT_LAST_AND_LOW_PRICES_CHANGED('3'),

    /**
     * Participant High Price Changed
     */
    PARTICIPANT_HIGH_PRICE_CHANGED('4'),

    /**
     * Participant Last And High Prices Changed
     */
    PARTICIPANT_LAST_AND_HIGH_PRICES_CHANGED('5'),

    /**
     * Participant High And Low Prices Changed
     */
    PARTICIPANT_HIGH_AND_LOW_PRICES_CHANGED('6'),

    /**
     * All Participant Prices Changed
     */
    ALL_PARTICIPANT_PRICES_CHANGED('7');

    private static final ParticipantPriceChangeIndicator[] BY_WIRE = new ParticipantPriceChangeIndicator[256];

    static {
        for (ParticipantPriceChangeIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ParticipantPriceChangeIndicator(char wire) {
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
    public static ParticipantPriceChangeIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
