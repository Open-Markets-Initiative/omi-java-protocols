package omi.flyweights.siac.cts.output.cta.v2_11_hft.enums;

/**
 * Denotes whether the referenced transaction is to be cancelled or errored
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CancelErrorAction {

    /**
     * Cancel
     */
    CANCEL('1'),

    /**
     * Error
     */
    ERROR('2');

    private static final CancelErrorAction[] BY_WIRE = new CancelErrorAction[256];

    static {
        for (CancelErrorAction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CancelErrorAction(char wire) {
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
    public static CancelErrorAction get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
