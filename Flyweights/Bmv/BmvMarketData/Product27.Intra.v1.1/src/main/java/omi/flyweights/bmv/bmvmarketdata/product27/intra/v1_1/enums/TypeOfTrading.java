package omi.flyweights.bmv.bmvmarketdata.product27.intra.v1_1.enums;

/**
 * See Catalogue of Type of BIVA operations on the Connections and Appendix document
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TypeOfTrading {

    /**
     * Continuous Electronic Trading
     */
    CONTINUOUS_ELECTRONIC_TRADING('E'),

    /**
     * Market on close (MOC)
     */
    MARKET_ON_CLOSE('C'),

    /**
     * Block Trading
     */
    BLOCK_TRADING('B'),

    /**
     * Debt Trading
     */
    DEBT_TRADING('D'),

    /**
     * Warrants Trading
     */
    WARRANTS_TRADING('W');

    private static final TypeOfTrading[] BY_WIRE = new TypeOfTrading[256];

    static {
        for (TypeOfTrading value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TypeOfTrading(char wire) {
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
    public static TypeOfTrading get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
