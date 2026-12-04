package omi.flyweights.nasdaq.utdf.output.utp.v3_0_hft.enums;

/**
 * Sub-Market Center ID
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SubMarketCenterId {

    /**
     * Finra Nyse Trf
     */
    FINRA_NYSE_TRF('N'),

    /**
     * Finra Nasdaq Trf Carteret
     */
    FINRA_NASDAQ_TRF_CARTERET('Q'),

    /**
     * Finra Nasdaq Trf Chicago
     */
    FINRA_NASDAQ_TRF_CHICAGO('B'),

    /**
     * Trade Originates From Finra Alternative Display Facility
     */
    TRADE_ORIGINATES_FROM_FINRA_ALTERNATIVE_DISPLAY_FACILITY(' ');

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
