package omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_47.enums;

/**
 * Warrant type of the warrant.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum WarrantType {

    /**
     * Normal Instrument
     */
    NORMAL_INSTRUMENT('N'),

    /**
     * Exotic Instrument
     */
    EXOTIC_INSTRUMENT('X'),

    /**
     * Not Available
     */
    NOT_AVAILABLE('0');

    private static final WarrantType[] BY_WIRE = new WarrantType[256];

    static {
        for (WarrantType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    WarrantType(char wire) {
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
    public static WarrantType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
