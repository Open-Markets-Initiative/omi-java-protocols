package omi.flyweights.gpw.bondspot.bonds.xdp.v6_8.enums;

/**
 * Defines the MaturityIndicator values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MaturityIndicator {

    /**
     * Date Of Maturity In Accordance With A Prospect
     */
    DATE_OF_MATURITY_IN_ACCORDANCE_WITH_A_PROSPECT('0'),

    /**
     * Previously Date Of Maturity
     */
    PREVIOUSLY_DATE_OF_MATURITY('1');

    private static final MaturityIndicator[] BY_WIRE = new MaturityIndicator[256];

    static {
        for (MaturityIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MaturityIndicator(char wire) {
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
    public static MaturityIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
