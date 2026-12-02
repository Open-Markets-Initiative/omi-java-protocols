package omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.enums;

/**
 * "N" = Not MOC Eligible.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MocEligible {

    /**
     * Not Moc Eligible
     */
    NOT_MOC_ELIGIBLE('N');

    private static final MocEligible[] BY_WIRE = new MocEligible[256];

    static {
        for (MocEligible value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MocEligible(char wire) {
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
    public static MocEligible get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
