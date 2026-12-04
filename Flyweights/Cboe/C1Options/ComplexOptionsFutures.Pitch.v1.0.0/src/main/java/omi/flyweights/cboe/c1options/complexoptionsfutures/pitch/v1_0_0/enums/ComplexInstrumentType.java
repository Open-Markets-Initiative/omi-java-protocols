package omi.flyweights.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.enums;

/**
 * Complex Option Type F = One leg is a futures leg
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ComplexInstrumentType {

    /**
     * One Leg Is A Futures Leg
     */
    ONE_LEG_IS_A_FUTURES_LEG('F');

    private static final ComplexInstrumentType[] BY_WIRE = new ComplexInstrumentType[256];

    static {
        for (ComplexInstrumentType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ComplexInstrumentType(char wire) {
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
    public static ComplexInstrumentType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
