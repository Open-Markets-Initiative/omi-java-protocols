package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_28.enums;

/**
 * grossOfCDSCIndicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum GrossOfCdscIndicator {

    /**
     * No
     */
    NO('N'),

    /**
     * Yes
     */
    YES('Y'),

    /**
     * grossOfCDSCIndicator
     */
    NO_VALUE('0');

    private static final GrossOfCdscIndicator[] BY_WIRE = new GrossOfCdscIndicator[256];

    static {
        for (GrossOfCdscIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    GrossOfCdscIndicator(char wire) {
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
    public static GrossOfCdscIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
