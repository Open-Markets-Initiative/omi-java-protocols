package omi.flyweights.nyse.arcaoptions.complexfeed.pillar.v1_0_d.enums;

/**
 * Order Type of CUBE/Bold/COA
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Type {

    /**
     * Price Improvement
     */
    PRICE_IMPROVEMENT('P'),

    /**
     * Facilitation
     */
    FACILITATION('F'),

    /**
     * Solicitation
     */
    SOLICITATION('S'),

    /**
     * Bold
     */
    BOLD('B'),

    /**
     * Coa
     */
    COA('C');

    private static final Type[] BY_WIRE = new Type[256];

    static {
        for (Type value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Type(char wire) {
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
    public static Type get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
