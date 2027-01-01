package omi.flyweights.nasdaq.uqdf.output.utp.v1_5.enums;

/**
 * SIP Generated Update
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SipGeneratedUpdate {

    /**
     * Originated from the market participant
     */
    ORIGINATED_FROM_THE_MARKET_PARTICIPANT(' '),

    /**
     * SIP-generated transaction
     */
    SIP_GENERATED_TRANSACTION('E');

    private static final SipGeneratedUpdate[] BY_WIRE = new SipGeneratedUpdate[256];

    static {
        for (SipGeneratedUpdate value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SipGeneratedUpdate(char wire) {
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
    public static SipGeneratedUpdate get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
