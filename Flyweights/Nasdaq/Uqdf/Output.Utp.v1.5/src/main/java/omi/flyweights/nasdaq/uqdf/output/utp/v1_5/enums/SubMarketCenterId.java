package omi.flyweights.nasdaq.uqdf.output.utp.v1_5.enums;

/**
 * Sub Market Center ID
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SubMarketCenterId {

    /**
     * NYSE TRF
     */
    NYSE_TRF('N'),

    /**
     * Nasdaq TRF Carteret
     */
    NASDAQ_TRF_CARTERET('Q'),

    /**
     * Nasdaq TRF Chicago
     */
    NASDAQ_TRF_CHICAGO('B'),

    /**
     * FINRA Alternative Display Facility
     */
    FINRA_ALTERNATIVE_DISPLAY_FACILITY(' ');

    private static final SubMarketCenterId[] BY_WIRE = new SubMarketCenterId[256];

    static {
        for (SubMarketCenterId value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SubMarketCenterId(char wire) {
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
    public static SubMarketCenterId get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
