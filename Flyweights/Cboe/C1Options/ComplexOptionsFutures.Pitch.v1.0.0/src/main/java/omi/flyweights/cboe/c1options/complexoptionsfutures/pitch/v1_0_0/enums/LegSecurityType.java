package omi.flyweights.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.enums;

/**
 * O=Leg is an Option instrument F=Leg is an Futures instrument
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LegSecurityType {

    /**
     * Leg Is An Option Instrument
     */
    LEG_IS_AN_OPTION_INSTRUMENT('O'),

    /**
     * Leg Is An Futures Instrument
     */
    LEG_IS_AN_FUTURES_INSTRUMENT('F');

    private static final LegSecurityType[] BY_WIRE = new LegSecurityType[256];

    static {
        for (LegSecurityType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LegSecurityType(char wire) {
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
    public static LegSecurityType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
