package omi.flyweights.nasdaq.nordicequities.lastsale.itch.v1_2_12.enums;

/**
 * Fixed or floating legs of the underlying asset
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum UnderlyingAssetType {

    /**
     * Fixed Float
     */
    FIXED_FLOAT('F'),

    /**
     * Fixed Fixed
     */
    FIXED_FIXED('X'),

    /**
     * Float Float
     */
    FLOAT_FLOAT('B');

    private static final UnderlyingAssetType[] BY_WIRE = new UnderlyingAssetType[256];

    static {
        for (UnderlyingAssetType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    UnderlyingAssetType(char wire) {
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
    public static UnderlyingAssetType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
