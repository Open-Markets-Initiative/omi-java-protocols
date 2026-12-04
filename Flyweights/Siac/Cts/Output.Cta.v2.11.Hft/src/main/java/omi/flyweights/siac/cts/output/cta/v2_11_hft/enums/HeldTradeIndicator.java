package omi.flyweights.siac.cts.output.cta.v2_11_hft.enums;

/**
 * Reflects whether a held trade qualifies for the Participant or Consolidated Last Price at the time it is disseminated
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum HeldTradeIndicator {

    /**
     * Held Trade Indicator Not Applicable
     */
    HELD_TRADE_INDICATOR_NOT_APPLICABLE(' '),

    /**
     * Held Trade Not A Last Sale For Participant Or Consolidated
     */
    HELD_TRADE_NOT_A_LAST_SALE_FOR_PARTICIPANT_OR_CONSOLIDATED('A'),

    /**
     * Held Trade Last Sale For Participant But Not Consolidated
     */
    HELD_TRADE_LAST_SALE_FOR_PARTICIPANT_BUT_NOT_CONSOLIDATED('B'),

    /**
     * Held Trade Last Sale For Participant And Consolidated
     */
    HELD_TRADE_LAST_SALE_FOR_PARTICIPANT_AND_CONSOLIDATED('C');

    private static final HeldTradeIndicator[] BY_WIRE = new HeldTradeIndicator[256];

    static {
        for (HeldTradeIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    HeldTradeIndicator(char wire) {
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
    public static HeldTradeIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
