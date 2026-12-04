package omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_19.enums;

/**
 * C=CTA U=UTP
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DataSource {

    /**
     * Cta
     */
    CTA('C'),

    /**
     * Utp
     */
    UTP('U');

    private static final DataSource[] BY_WIRE = new DataSource[256];

    static {
        for (DataSource value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    DataSource(char wire) {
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
    public static DataSource get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
