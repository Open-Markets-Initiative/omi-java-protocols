package omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_4.enums;

/**
 * N=Not ALO, R=Re-price, C=Cancel
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AloInst {

    /**
     * Not ALO
     */
    NOT_ALO('N'),

    /**
     * Re-price
     */
    RE_PRICE('R'),

    /**
     * Cancel
     */
    CANCEL('C');

    private static final AloInst[] BY_WIRE = new AloInst[256];

    static {
        for (AloInst value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AloInst(char wire) {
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
    public static AloInst get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
