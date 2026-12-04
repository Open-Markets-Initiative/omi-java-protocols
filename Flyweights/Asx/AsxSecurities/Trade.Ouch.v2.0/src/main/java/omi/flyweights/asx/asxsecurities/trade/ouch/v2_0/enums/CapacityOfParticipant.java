package omi.flyweights.asx.asxsecurities.trade.ouch.v2_0.enums;

/**
 * Capacity of the participant.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CapacityOfParticipant {

    /**
     * Agency
     */
    AGENCY('A'),

    /**
     * Principal
     */
    PRINCIPAL('P'),

    /**
     * Mixed Agency and Principal
     */
    MIXED_AGENCY_AND_PRINCIPAL('M');

    private static final CapacityOfParticipant[] BY_WIRE = new CapacityOfParticipant[256];

    static {
        for (CapacityOfParticipant value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CapacityOfParticipant(char wire) {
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
    public static CapacityOfParticipant get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
