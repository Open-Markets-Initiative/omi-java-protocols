package omi.flyweights.nseindia.nsefo.dropcopy.nnfdc.v3_0.enums;

/**
 * Initiator, competitor or solicitor order, applicable for the Capital Market segment only
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ParticipantType {

    /**
     * Initiator
     */
    INITIATOR('I'),

    /**
     * Competitor Order
     */
    COMPETITOR_ORDER('C'),

    /**
     * Solicitor Order
     */
    SOLICITOR_ORDER('S');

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
