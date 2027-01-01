package omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.enums;

/**
 * Indicates the unit of the turnover.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum FourthTradingVolumeturnoverUnitFlag {

    /**
     * 10^0 = 1
     */
    ONE('0'),

    /**
     * 10^1 = 10
     */
    TEN('1'),

    /**
     * 10^2 = 100
     */
    HUNDRED('2'),

    /**
     * 10^3 = 1000
     */
    THOUSAND('3'),

    /**
     * 10^4 = 10000
     */
    TEN_THOUSAND('4'),

    /**
     * 10^5 = 100000
     */
    HUNDRED_THOUSAND('5'),

    /**
     * 10^6 = 1000000
     */
    MILLION('6'),

    /**
     * 10^7 = 10000000
     */
    TEN_MILLION('7'),

    /**
     * 10^8 = 100000000
     */
    HUNDRED_MILLION('8'),

    /**
     * 10^9 = 1000000000
     */
    BILLION('9'),

    /**
     * Spaces will be set if the numerical part are spaces.
     */
    NO_NUMERICAL_VALUE(' ');

    private static final FourthTradingVolumeturnoverUnitFlag[] BY_WIRE = new FourthTradingVolumeturnoverUnitFlag[256];

    static {
        for (FourthTradingVolumeturnoverUnitFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    FourthTradingVolumeturnoverUnitFlag(char wire) {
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
    public static FourthTradingVolumeturnoverUnitFlag get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
