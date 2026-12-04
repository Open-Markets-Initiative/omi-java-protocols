package omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.enums;

/**
 * R-Rollover E-Engrapado(Chain of forwards) F-Forward(Foreign currency strategy)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TypeOfStrategy {

    /**
     * Rollover
     */
    ROLLOVER('R'),

    /**
     * Engrapado (Chain of forwards)
     */
    ENGRAPADO('E'),

    /**
     * Forward (Foreign currency strategy)
     */
    FORWARD('F');

    private static final TypeOfStrategy[] BY_WIRE = new TypeOfStrategy[256];

    static {
        for (TypeOfStrategy value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TypeOfStrategy(char wire) {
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
    public static TypeOfStrategy get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
