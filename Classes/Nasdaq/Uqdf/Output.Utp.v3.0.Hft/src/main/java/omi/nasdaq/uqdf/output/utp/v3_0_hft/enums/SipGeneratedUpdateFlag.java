package omi.nasdaq.uqdf.output.utp.v3_0_hft.enums;

import java.util.Optional;

/**
 * Indicates if the message is the result of a SIP-generated transaction
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SipGeneratedUpdateFlag {

    /**
     * Transaction Originated From Market Participant
     */
    TRANSACTION_ORIGINATED_FROM_MARKET_PARTICIPANT(' ', "Transaction Originated From Market Participant"),

    /**
     * Sip Generated Transaction Eg Price Band Change
     */
    SIP_GENERATED_TRANSACTION_EG_PRICE_BAND_CHANGE('E', "Sip Generated Transaction Eg Price Band Change");

    private final char wire;

    private final String description;

    SipGeneratedUpdateFlag(char wire, String description) {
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
    public static Optional<SipGeneratedUpdateFlag> fromWire(char wire) {
        return switch (wire) {
            case ' ' -> Optional.of(TRANSACTION_ORIGINATED_FROM_MARKET_PARTICIPANT);
            case 'E' -> Optional.of(SIP_GENERATED_TRANSACTION_EG_PRICE_BAND_CHANGE);
            default -> Optional.empty();
        };
    }
}
