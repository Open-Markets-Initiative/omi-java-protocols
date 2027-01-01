package omi.flyweights.koscom.mdcsrealtime.securitiesc.exture.v2_021.enums;

/**
 * A code to show triggering or removal of VI 1: VI triggered 2: VI removed.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ViStatusCode {

    /**
     * Vi Triggered
     */
    VI_TRIGGERED('1'),

    /**
     * Vi Removed
     */
    VI_REMOVED('2');

    private static final ViStatusCode[] BY_WIRE = new ViStatusCode[256];

    static {
        for (ViStatusCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ViStatusCode(char wire) {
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
    public static ViStatusCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
