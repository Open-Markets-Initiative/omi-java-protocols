package omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.enums;

/**
 * ComplianceID
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ComplianceId {

    /**
     * NotAvailable
     */
    NOT_AVAILABLE(' '),

    /**
     * Manual
     */
    MANUAL('M'),

    /**
     * StopLoss
     */
    STOP_LOSS('S'),

    /**
     * Algorithm
     */
    ALGORITHM('R'),

    /**
     * Autofollow
     */
    AUTOFOLLOW('A'),

    /**
     * MarginCall
     */
    MARGIN_CALL('D');

    private static final ComplianceId[] BY_WIRE = new ComplianceId[256];

    static {
        for (ComplianceId value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ComplianceId(char wire) {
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
    public static ComplianceId get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
