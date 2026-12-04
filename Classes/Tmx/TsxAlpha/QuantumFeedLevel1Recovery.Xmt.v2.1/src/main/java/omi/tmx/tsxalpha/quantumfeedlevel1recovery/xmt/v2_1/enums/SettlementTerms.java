package omi.tmx.tsxalpha.quantumfeedlevel1recovery.xmt.v2_1.enums;

import java.util.Optional;

/**
 * Settlement Terms Associated With The Order
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SettlementTerms {

    /**
     * Cash
     */
    CASH('C', "Cash"),

    /**
     * Nn
     */
    NN('N', "Nn"),

    /**
     * Ms Derivatives Related Contingent Equity Trade
     */
    MS_DERIVATIVES_RELATED_CONTINGENT_EQUITY_TRADE('M', "Ms Derivatives Related Contingent Equity Trade"),

    /**
     * Ct Cash Today
     */
    CT_CASH_TODAY('T', "Ct Cash Today"),

    /**
     * If There Is A Valid Settlement Date Associated With The Order
     */
    IF_THERE_IS_A_VALID_SETTLEMENT_DATE_ASSOCIATED_WITH_THE_ORDER('D', "If There Is A Valid Settlement Date Associated With The Order"),

    /**
     * No Settlement Terms
     */
    NO_SETTLEMENT_TERMS(' ', "No Settlement Terms");

    private final char wire;

    private final String description;

    SettlementTerms(char wire, String description) {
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
    public static Optional<SettlementTerms> fromWire(char wire) {
        return switch (wire) {
            case 'C' -> Optional.of(CASH);
            case 'N' -> Optional.of(NN);
            case 'M' -> Optional.of(MS_DERIVATIVES_RELATED_CONTINGENT_EQUITY_TRADE);
            case 'T' -> Optional.of(CT_CASH_TODAY);
            case 'D' -> Optional.of(IF_THERE_IS_A_VALID_SETTLEMENT_DATE_ASSOCIATED_WITH_THE_ORDER);
            case ' ' -> Optional.of(NO_SETTLEMENT_TERMS);
            default -> Optional.empty();
        };
    }
}
