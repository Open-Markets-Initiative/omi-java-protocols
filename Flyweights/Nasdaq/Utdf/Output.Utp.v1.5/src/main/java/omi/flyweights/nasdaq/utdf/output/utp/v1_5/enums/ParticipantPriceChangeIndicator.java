package omi.flyweights.nasdaq.utdf.output.utp.v1_5.enums;

/**
 * Participant Price Change Indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ParticipantPriceChangeIndicator {

    /**
     * No prices changed
     */
    NO_PRICES_CHANGED('0'),

    /**
     * Participant Last price changed
     */
    PARTICIPANT_LAST_PRICE_CHANGED('1'),

    /**
     * Participant Low price changed
     */
    PARTICIPANT_LOW_PRICE_CHANGED('2'),

    /**
     * Participant Last and Low prices changed
     */
    PARTICIPANT_LAST_AND_LOW_PRICES_CHANGED('3'),

    /**
     * Participant High price changed
     */
    PARTICIPANT_HIGH_PRICE_CHANGED('4'),

    /**
     * Participant Last and High prices changed
     */
    PARTICIPANT_LAST_AND_HIGH_PRICES_CHANGED('5'),

    /**
     * Participant High and Low prices changed
     */
    PARTICIPANT_HIGH_AND_LOW_PRICES_CHANGED('6'),

    /**
     * All Participant prices changed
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
