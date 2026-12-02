package omi.flyweights.ice.icefutures.mdf.impact.v1_1_33.enums;

/**
 * ‘1’ – Under Investigation, ‘2’ – Investigation Completed
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum InvestigationStatus {

    /**
     * Under Investigation
     */
    UNDER_INVESTIGATION('1'),

    /**
     * Investigation Completed
     */
    INVESTIGATION_COMPLETED('2');

    private static final InvestigationStatus[] BY_WIRE = new InvestigationStatus[256];

    static {
        for (InvestigationStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    InvestigationStatus(char wire) {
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
    public static InvestigationStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
