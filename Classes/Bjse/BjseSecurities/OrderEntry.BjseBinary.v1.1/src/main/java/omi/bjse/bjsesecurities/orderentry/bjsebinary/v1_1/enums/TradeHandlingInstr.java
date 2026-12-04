package omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.enums;

import java.util.Optional;

/**
 * Trade report mode
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeHandlingInstr {

    /**
     * Trade Confirm
     */
    TRADE_CONFIRM('0', "Trade Confirm"),

    /**
     * Two Party Report
     */
    TWO_PARTY_REPORT('1', "Two Party Report"),

    /**
     * One Party Report For Matching
     */
    ONE_PARTY_REPORT_FOR_MATCHING('2', "One Party Report For Matching"),

    /**
     * One Party Report For Pass Through
     */
    ONE_PARTY_REPORT_FOR_PASS_THROUGH('3', "One Party Report For Pass Through"),

    /**
     * Two Party Report For Claim
     */
    TWO_PARTY_REPORT_FOR_CLAIM('5', "Two Party Report For Claim");

    private final char wire;

    private final String description;

    TradeHandlingInstr(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<TradeHandlingInstr> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(TRADE_CONFIRM);
            case '1' -> Optional.of(TWO_PARTY_REPORT);
            case '2' -> Optional.of(ONE_PARTY_REPORT_FOR_MATCHING);
            case '3' -> Optional.of(ONE_PARTY_REPORT_FOR_PASS_THROUGH);
            case '5' -> Optional.of(TWO_PARTY_REPORT_FOR_CLAIM);
            default -> Optional.empty();
        };
    }
}
