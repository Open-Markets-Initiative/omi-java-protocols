package omi.hkex.hkexderivatives.standardrefresh.omd.v2_3.enums;

import java.util.Optional;

/**
 * Financial Product
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum FinancialProduct {

    /**
     * Options
     */
    OPTIONS('O', "Options"),

    /**
     * Forward
     */
    FORWARD('F', "Forward"),

    /**
     * Futures
     */
    FUTURES('U', "Futures"),

    /**
     * Fra
     */
    FRA('A', "Fra"),

    /**
     * Cash
     */
    CASH('C', "Cash"),

    /**
     * Payment
     */
    PAYMENT('P', "Payment"),

    /**
     * Exchange Rate
     */
    EXCHANGE_RATE('E', "Exchange Rate"),

    /**
     * Interest Rate Swap
     */
    INTEREST_RATE_SWAP('S', "Interest Rate Swap"),

    /**
     * Not Available
     */
    NOT_AVAILABLE(' ', "Not Available");

    private final char wire;

    private final String description;

    FinancialProduct(char wire, String description) {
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
    public static Optional<FinancialProduct> fromWire(char wire) {
        return switch (wire) {
            case 'O' -> Optional.of(OPTIONS);
            case 'F' -> Optional.of(FORWARD);
            case 'U' -> Optional.of(FUTURES);
            case 'A' -> Optional.of(FRA);
            case 'C' -> Optional.of(CASH);
            case 'P' -> Optional.of(PAYMENT);
            case 'E' -> Optional.of(EXCHANGE_RATE);
            case 'S' -> Optional.of(INTEREST_RATE_SWAP);
            case ' ' -> Optional.of(NOT_AVAILABLE);
            default -> Optional.empty();
        };
    }
}
