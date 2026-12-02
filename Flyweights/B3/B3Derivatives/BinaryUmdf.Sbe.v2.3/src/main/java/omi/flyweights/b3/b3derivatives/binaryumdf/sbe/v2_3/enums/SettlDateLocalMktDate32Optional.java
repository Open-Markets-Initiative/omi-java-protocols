package omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_3.enums;

/**
 * settlDate
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum SettlDateLocalMktDate32Optional {

    /**
     * settlDate
     */
    NO_VALUE(0),

    /**
     * 9999-12-31
     */
    NO_END_DATE(2932896);

    private static final SettlDateLocalMktDate32Optional[] VALUES = values();

    private final int wire;

    SettlDateLocalMktDate32Optional(int wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static SettlDateLocalMktDate32Optional get(int wire) {
        for (SettlDateLocalMktDate32Optional value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
