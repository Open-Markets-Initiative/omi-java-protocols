package omi.flyweights.nasdaq.nsmequities.drop.asciidrop.v2_2.enums;

/**
 * For cancel messages, the cancel reason value.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CancelReason {

    /**
     * U = User cancel
     */
    USER_CANCEL('U'),

    /**
     * I = IOC cancel
     */
    IOC_CANCEL('I'),

    /**
     * T = Timeout
     */
    TIMEOUT('T'),

    /**
     * S = Supervisory cancel
     */
    SUPERVISORY_CANCEL('S'),

    /**
     * D = Regulatory cancel
     */
    REGULATORY_CANCEL('D'),

    /**
     * Q = Self Match Prevention
     */
    SELF_MATCH_PREVENTION('Q'),

    /**
     * Z = System cancel
     */
    SYSTEM_CANCEL('Z'),

    /**
     * C = Cross cancel
     */
    CROSS_CANCEL('C'),

    /**
     * Halted. The on-open order was canceled because the symbol remained halted after the opening cross completed.
     */
    HALTED('H'),

    /**
     * Open Protection. Orders that are cancelled as a result of the Opening Price Protection Threshold.
     */
    OPEN_PROTECTION('X');

    private static final CancelReason[] BY_WIRE = new CancelReason[256];

    static {
        for (CancelReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CancelReason(char wire) {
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
    public static CancelReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
