package omi.flyweights.finra.finraotc.bbds.dfi.v2018_1a.enums;

/**
 * Quotation message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum QuotationMessageType {

    /**
     * The following message format will be used to disseminate the best-priced quotation for all OTCBB quoting participants and the Inside Quote in each issue
     */
    MARKET_PARTICIPANT_QUOTE_UPDATE_MESSAGE('1');

    private static final QuotationMessageType[] BY_WIRE = new QuotationMessageType[256];

    static {
        for (QuotationMessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    QuotationMessageType(char wire) {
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
    public static QuotationMessageType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
