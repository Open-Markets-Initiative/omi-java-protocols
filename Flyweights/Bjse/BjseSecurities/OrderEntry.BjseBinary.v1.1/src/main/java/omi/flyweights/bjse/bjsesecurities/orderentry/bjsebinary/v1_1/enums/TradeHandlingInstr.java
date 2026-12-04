package omi.flyweights.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.enums;

/**
 * Trade report mode
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeHandlingInstr {

    /**
     * Trade Confirm
     */
    TRADE_CONFIRM('0'),

    /**
     * Two Party Report
     */
    TWO_PARTY_REPORT('1'),

    /**
     * One Party Report For Matching
     */
    ONE_PARTY_REPORT_FOR_MATCHING('2'),

    /**
     * One Party Report For Pass Through
     */
    ONE_PARTY_REPORT_FOR_PASS_THROUGH('3'),

    /**
     * Two Party Report For Claim
     */
    TWO_PARTY_REPORT_FOR_CLAIM('5');

    private static final TradeHandlingInstr[] BY_WIRE = new TradeHandlingInstr[256];

    static {
        for (TradeHandlingInstr value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradeHandlingInstr(char wire) {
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
    public static TradeHandlingInstr get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
