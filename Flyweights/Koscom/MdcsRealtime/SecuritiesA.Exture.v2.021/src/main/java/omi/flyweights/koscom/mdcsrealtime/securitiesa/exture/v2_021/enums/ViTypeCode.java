package omi.flyweights.koscom.mdcsrealtime.securitiesa.exture.v2_021.enums;

/**
 * A code to distinguish static VI or dynamic VI 1: Static VI 2: Dynamic VI 3: Static/Dynamic VI.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ViTypeCode {

    /**
     * Static Vi
     */
    STATIC_VI('1'),

    /**
     * Dynamic Vi
     */
    DYNAMIC_VI('2'),

    /**
     * Static/Dynamic VI
     */
    STATIC_AND_DYNAMIC_VI('3');

    private static final ViTypeCode[] BY_WIRE = new ViTypeCode[256];

    static {
        for (ViTypeCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ViTypeCode(char wire) {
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
    public static ViTypeCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
