package omi.flyweights.tmx.tsx.quantumfeedlevel2.xmt.v2_10.enums;

/**
 * Type Of Crosses Originating From A Participating Organization Between Managed Accounts That Have The Same Manager
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CrossType {

    /**
     * Internal
     */
    INTERNAL('I'),

    /**
     * Basis
     */
    BASIS('B'),

    /**
     * Tsx Only
     */
    CONTINGENT('C'),

    /**
     * Tsx Only
     */
    SPECIAL_TRADING_SESSION('S'),

    /**
     * Tsx Only
     */
    VOLUME_WEIGHTED_AVERAGE_PRICE('V');

    private static final CrossType[] BY_WIRE = new CrossType[256];

    static {
        for (CrossType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CrossType(char wire) {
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
    public static CrossType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
