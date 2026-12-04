package omi.flyweights.nasdaq.uqdf.output.utp.v3_0_hft.enums;

/**
 * Special Condition
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SpecialCondition {

    /**
     * One Sided National Bbo At Market Close
     */
    ONE_SIDED_NATIONAL_BBO_AT_MARKET_CLOSE('O'),

    /**
     * Trading Halt In Effect At Market Close
     */
    TRADING_HALT_IN_EFFECT_AT_MARKET_CLOSE('H'),

    /**
     * No Eligible Market Participant Quotes In Issue At Market Close
     */
    NO_ELIGIBLE_MARKET_PARTICIPANT_QUOTES_IN_ISSUE_AT_MARKET_CLOSE('M'),

    /**
     * No Special Condition Exists
     */
    NO_SPECIAL_CONDITION_EXISTS(' ');

    private static final SpecialCondition[] BY_WIRE = new SpecialCondition[256];

    static {
        for (SpecialCondition value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SpecialCondition(char wire) {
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
    public static SpecialCondition get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
