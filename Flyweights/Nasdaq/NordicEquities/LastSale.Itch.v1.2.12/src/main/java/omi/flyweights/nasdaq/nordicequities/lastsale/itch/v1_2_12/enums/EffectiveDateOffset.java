package omi.flyweights.nasdaq.nordicequities.lastsale.itch.v1_2_12.enums;

/**
 * Whether the effective date is spot or forward
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EffectiveDateOffset {

    /**
     * Spot
     */
    SPOT('S'),

    /**
     * Forward
     */
    FORWARD('F');

    private static final EffectiveDateOffset[] BY_WIRE = new EffectiveDateOffset[256];

    static {
        for (EffectiveDateOffset value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    EffectiveDateOffset(char wire) {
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
    public static EffectiveDateOffset get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
