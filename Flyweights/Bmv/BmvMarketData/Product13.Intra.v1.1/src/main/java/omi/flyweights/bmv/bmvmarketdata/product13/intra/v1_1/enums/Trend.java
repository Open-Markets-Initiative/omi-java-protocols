package omi.flyweights.bmv.bmvmarketdata.product13.intra.v1_1.enums;

/**
 * See Trend Catalog on the Connections and Appendix document
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Trend {

    /**
     * Increase
     */
    INCREASE('A'),

    /**
     * Decrease
     */
    DECREASE('B'),

    /**
     * Without Change
     */
    WITHOUT_CHANGE('S'),

    /**
     * Without Operation
     */
    WITHOUT_OPERATION(' ');

    private static final Trend[] BY_WIRE = new Trend[256];

    static {
        for (Trend value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Trend(char wire) {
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
    public static Trend get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
