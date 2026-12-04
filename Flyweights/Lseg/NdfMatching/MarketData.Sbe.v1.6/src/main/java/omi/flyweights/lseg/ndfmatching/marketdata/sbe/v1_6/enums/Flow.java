package omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.enums;

/**
 * Flow
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Flow {

    /**
     * Recoverable
     */
    RECOVERABLE('R'),

    /**
     * Unsequenced
     */
    UNSEQUENCED('U'),

    /**
     * Idempotent
     */
    IDEMPOTENT('I'),

    /**
     * None
     */
    NONE('N');

    private static final Flow[] BY_WIRE = new Flow[256];

    static {
        for (Flow value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Flow(char wire) {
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
    public static Flow get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
