package omi.eurex.t7.xti.fbe.v12_1.enums;

import java.util.Optional;

/**
 * Defines the QuoteRequestRejectReason values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum QuoteRequestRejectReason {

    /**
     * Exchange (Security) Closed
     */
    EXCHANGE_CLOSED((short) 2, "Exchange (Security) Closed"),

    /**
     * Other
     */
    OTHER((short) 99, "Other"),

    /**
     * Requested size too small
     */
    REQUESTED_SIZE_TOO_SMALL((short) 100, "Requested size too small"),

    /**
     * Requested size too big
     */
    REQUESTED_SIZE_TOO_BIG((short) 101, "Requested size too big"),

    /**
     * No valid quote from issuer
     */
    NO_VALID_QUOTE_FROM_ISSUER((short) 102, "No valid quote from issuer"),

    /**
     * Sold out
     */
    SOLD_OUT((short) 103, "Sold out"),

    /**
     * Trading restriction
     */
    TRADING_RESTRICTION((short) 104, "Trading restriction"),

    /**
     * RequestForQuote request timed out
     */
    PENDING_REQUEST_TIMED_OUT((short) 105, "RequestForQuote request timed out"),

    /**
     * No Value
     */
    NO_VALUE((short) 255, "No Value");

    private final short wire;

    private final String description;

    QuoteRequestRejectReason(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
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
    public static Optional<QuoteRequestRejectReason> fromWire(short wire) {
        return switch (wire) {
            case 2 -> Optional.of(EXCHANGE_CLOSED);
            case 99 -> Optional.of(OTHER);
            case 100 -> Optional.of(REQUESTED_SIZE_TOO_SMALL);
            case 101 -> Optional.of(REQUESTED_SIZE_TOO_BIG);
            case 102 -> Optional.of(NO_VALID_QUOTE_FROM_ISSUER);
            case 103 -> Optional.of(SOLD_OUT);
            case 104 -> Optional.of(TRADING_RESTRICTION);
            case 105 -> Optional.of(PENDING_REQUEST_TIMED_OUT);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
