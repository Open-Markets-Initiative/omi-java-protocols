package omi.flyweights.miax.emeraldoptions.clearingtradedrop.ctd.v1_2_d.enums;

/**
 * Status of directed order flow.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DirectedStatus {

    /**
     * Directed: Directed to DLMM assigned to Underlying
     */
    DIRECTED_TO_DLMM_ASSIGNED_TO_UNDERLYING('E'),

    /**
     * Directed: Directed to DLMM not assigned to Underlying
     */
    DIRECTED_TO_DLMM_NOT_ASSIGNED_TO_UNDERLYING('U'),

    /**
     * Not Directed: Non-directed Order (NDO)
     */
    NON_DIRECTED_ORDER('N'),

    /**
     * Not Directed: DFC invalid
     */
    DFC_INVALID('X'),

    /**
     * Not Directed: Not directed due to Order origin (Origin not Priority Customer)
     */
    NOT_DIRECTED_DUE_TO_ORDER_ORIGIN('I');

    private static final DirectedStatus[] BY_WIRE = new DirectedStatus[256];

    static {
        for (DirectedStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    DirectedStatus(char wire) {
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
    public static DirectedStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
