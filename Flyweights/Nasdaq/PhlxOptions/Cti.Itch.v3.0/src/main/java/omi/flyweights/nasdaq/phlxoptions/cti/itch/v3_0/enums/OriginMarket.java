package omi.flyweights.nasdaq.phlxoptions.cti.itch.v3_0.enums;

/**
 * Originating market of the order for market makers (FIX tag 207 Security Exchange); space when the capacity of this side of the trade is not O
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OriginMarket {

    /**
     * AMEX
     */
    AMEX('A'),

    /**
     * BOX
     */
    BOX('B'),

    /**
     * CBOE
     */
    CBOE('C'),

    /**
     * MIAX Emerald
     */
    MIAX_EMERALD('D'),

    /**
     * ISE
     */
    ISE('I'),

    /**
     * NYSE
     */
    NYSE('N'),

    /**
     * NASDAQ
     */
    NASDAQ('Q'),

    /**
     * C2
     */
    C2('W'),

    /**
     * PHLX
     */
    PHLX('X'),

    /**
     * NTX Options
     */
    NTX_OPTIONS('T'),

    /**
     * MIAX
     */
    MIAX('M'),

    /**
     * GEMX
     */
    GEMX('H'),

    /**
     * BATS EDGX
     */
    BATS_EDGX('E'),

    /**
     * MRX
     */
    MRX('J'),

    /**
     * MEMX
     */
    MEMX('U'),

    /**
     * MIAX Sapphire
     */
    MIAX_SAPPHIRE('S'),

    /**
     * IEX
     */
    IEX('V'),

    /**
     * MX2
     */
    MX_2('G'),

    /**
     * Not Applicable (the capacity of this side of trade is not O)
     */
    NOT_APPLICABLE(' ');

    private static final OriginMarket[] BY_WIRE = new OriginMarket[256];

    static {
        for (OriginMarket value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OriginMarket(char wire) {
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
    public static OriginMarket get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
