package omi.finra.finraotc.bbds.dfi.v2018_1a.enums;

import java.util.Optional;

/**
 * Quotation message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum QuotationMessageType {

    /**
     * The following message format will be used to disseminate the best-priced quotation for all OTCBB quoting participants and the Inside Quote in each issue
     */
    MARKET_PARTICIPANT_QUOTE_UPDATE_MESSAGE('1', "The following message format will be used to disseminate the best-priced quotation for all OTCBB quoting participants and the Inside Quote in each issue");

    private final char wire;

    private final String description;

    QuotationMessageType(char wire, String description) {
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
    public static Optional<QuotationMessageType> fromWire(char wire) {
        return wire == '1' ? Optional.of(MARKET_PARTICIPANT_QUOTE_UPDATE_MESSAGE) : Optional.empty();
    }
}
