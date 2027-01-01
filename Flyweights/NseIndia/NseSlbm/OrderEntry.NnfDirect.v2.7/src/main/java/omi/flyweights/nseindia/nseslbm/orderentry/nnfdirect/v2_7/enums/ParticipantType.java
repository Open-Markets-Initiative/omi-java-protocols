package omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.enums;

/**
 * C for a competitor order and S for a solicitor order
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ParticipantType {

    /**
     * Competitor order
     */
    COMPETITOR('C'),

    /**
     * Solicitor order
     */
    SOLICITOR('S'),

    /**
     * Initiator, which only the exchange may set
     */
    INITIATOR('I');

    private static final ParticipantType[] BY_WIRE = new ParticipantType[256];

    static {
        for (ParticipantType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ParticipantType(char wire) {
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
    public static ParticipantType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
