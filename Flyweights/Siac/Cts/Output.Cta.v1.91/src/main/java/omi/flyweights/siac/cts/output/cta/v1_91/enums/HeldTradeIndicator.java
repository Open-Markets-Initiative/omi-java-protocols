package omi.flyweights.siac.cts.output.cta.v1_91.enums;

/**
 * The Held Trade Indicator reflects whether this trade qualifies for the Participant or Consolidated Last Price at the time it is disseminated
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum HeldTradeIndicator {

    /**
     * Not Applicable
     */
    NOT_APPLICABLE(' '),

    /**
     * Cannot Be Used As A Last Sale For Both Participant And Consolidated Basis
     */
    CANNOT_BE_USED_AS_A_LAST_SALE_FOR_BOTH_PARTICIPANT_AND_CONSOLIDATED_BASIS('A'),

    /**
     * Can Be Used As A Last Sale For Participant But Not Consolidated Basis
     */
    CAN_BE_USED_AS_A_LAST_SALE_FOR_PARTICIPANT_BUT_NOT_CONSOLIDATED_BASIS('B'),

    /**
     * Can Be Used As A Last Sale For Participant And Consolidated Basis
     */
    CAN_BE_USED_AS_A_LAST_SALE_FOR_PARTICIPANT_AND_CONSOLIDATED_BASIS('C');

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
