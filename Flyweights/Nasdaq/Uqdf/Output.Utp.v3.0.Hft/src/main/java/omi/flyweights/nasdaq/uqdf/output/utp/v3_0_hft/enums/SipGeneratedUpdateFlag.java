package omi.flyweights.nasdaq.uqdf.output.utp.v3_0_hft.enums;

/**
 * Indicates if the message is the result of a SIP-generated transaction
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SipGeneratedUpdateFlag {

    /**
     * Transaction Originated From Market Participant
     */
    TRANSACTION_ORIGINATED_FROM_MARKET_PARTICIPANT(' '),

    /**
     * Sip Generated Transaction Eg Price Band Change
     */
    SIP_GENERATED_TRANSACTION_EG_PRICE_BAND_CHANGE('E');

    private static final SipGeneratedUpdateFlag[] BY_WIRE = new SipGeneratedUpdateFlag[256];

    static {
        for (SipGeneratedUpdateFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SipGeneratedUpdateFlag(char wire) {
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
    public static SipGeneratedUpdateFlag get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
