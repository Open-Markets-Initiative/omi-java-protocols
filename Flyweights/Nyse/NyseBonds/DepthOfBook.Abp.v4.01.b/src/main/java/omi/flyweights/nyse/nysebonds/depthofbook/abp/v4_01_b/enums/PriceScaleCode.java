package omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.enums;

/**
 * The power of ten dividing the price fields in this message.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PriceScaleCode {

    /**
     * No Division
     */
    NO_DIVISION('0'),

    /**
     * Ten
     */
    TEN('1'),

    /**
     * One Hundred
     */
    ONE_HUNDRED('2'),

    /**
     * One Thousand
     */
    ONE_THOUSAND('3'),

    /**
     * Ten Thousand
     */
    TEN_THOUSAND('4'),

    /**
     * One Hundred Thousand
     */
    ONE_HUNDRED_THOUSAND('5'),

    /**
     * One Million
     */
    ONE_MILLION('6');

    private static final PriceScaleCode[] BY_WIRE = new PriceScaleCode[256];

    static {
        for (PriceScaleCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PriceScaleCode(char wire) {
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
    public static PriceScaleCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
