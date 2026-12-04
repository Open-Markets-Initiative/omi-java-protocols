package omi.flyweights.siac.cqs.output.cta.v2_10_hft.enums;

/**
 * Identifies CQS as the originator of a message
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SipGeneratedMessageIdentifier {

    /**
     * Sip Generated Message Not Applicable
     */
    SIP_GENERATED_MESSAGE_NOT_APPLICABLE(' '),

    /**
     * Consolidated Quotation System
     */
    CONSOLIDATED_QUOTATION_SYSTEM('S');

    private static final SipGeneratedMessageIdentifier[] BY_WIRE = new SipGeneratedMessageIdentifier[256];

    static {
        for (SipGeneratedMessageIdentifier value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SipGeneratedMessageIdentifier(char wire) {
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
    public static SipGeneratedMessageIdentifier get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
