package omi.flyweights.nyse.arcaoptions.complexfeed.pillar.v1_0_h.enums;

/**
 * Order Type of CUBE/COA/BOLD
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Type {

    /**
     * Bold Outright Only
     */
    BOLD_OUTRIGHT_ONLY('B'),

    /**
     * Coa Complex Only
     */
    COA_COMPLEX_ONLY('C'),

    /**
     * Flex Price Improvement Cube
     */
    FLEX_PRICE_IMPROVEMENT_CUBE('F'),

    /**
     * Flex Aon Solicitation Cube
     */
    FLEX_AON_SOLICITATION_CUBE('L'),

    /**
     * Price Improvement Cube
     */
    PRICE_IMPROVEMENT_CUBE('P'),

    /**
     * Aon Solicitation Cube
     */
    AON_SOLICITATION_CUBE('S');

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
