package omi.flyweights.nasdaq.ntxoptions.cti.itch.v2_1.enums;

/**
 * Away execution market id for options, space for trades that are not away. The document types this field Integer; its option market values are characters.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ExecutionMarket {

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
     * BATS
     */
    BATS('Z'),

    /**
     * PHLX
     */
    PHLX('X'),

    /**
     * BX Options
     */
    BX_OPTIONS('T'),

    /**
     * MIAX
     */
    MIAX('M'),

    /**
     * MIAX Pearl
     */
    MIAX_PEARL('P'),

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
     * Not away trade
     */
    NOT_AWAY_TRADE(' ');

    private static final ExecutionMarket[] BY_WIRE = new ExecutionMarket[256];

    static {
        for (ExecutionMarket value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ExecutionMarket(char wire) {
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
    public static ExecutionMarket get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
