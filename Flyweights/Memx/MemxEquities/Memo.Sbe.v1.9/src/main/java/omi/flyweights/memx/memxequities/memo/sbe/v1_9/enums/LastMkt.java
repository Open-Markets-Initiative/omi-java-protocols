package omi.flyweights.memx.memxequities.memo.sbe.v1_9.enums;

/**
 * Market of execution for last fill, or an indication of the market where an order was routed.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LastMkt {

    /**
     * MEMX
     */
    MEMX('U'),

    /**
     * Nasdaq
     */
    NASDAQ('Q'),

    /**
     * NasdaqBX
     */
    NASDAQ_BX('B'),

    /**
     * NasdaqPSX
     */
    NASDAQ_PSX('X'),

    /**
     * NYSE
     */
    NYSE('N'),

    /**
     * ARCA
     */
    ARCA('P'),

    /**
     * NYSEAmerican
     */
    NYSE_AMERICAN('A'),

    /**
     * NYSEChicago
     */
    NYSE_CHICAGO('M'),

    /**
     * NYSENational
     */
    NYSE_NATIONAL('C'),

    /**
     * EDGX
     */
    EDGX('K'),

    /**
     * EDGA
     */
    EDGA('J'),

    /**
     * BATS
     */
    BATS('Z'),

    /**
     * BATSY
     */
    BATSY('Y'),

    /**
     * IEX
     */
    IEX('V'),

    /**
     * LTSE
     */
    LTSE('L'),

    /**
     * EPRL
     */
    EPRL('H'),

    /**
     * NullValue
     */
    NULL_VALUE(' ');

    private static final LastMkt[] BY_WIRE = new LastMkt[256];

    static {
        for (LastMkt value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LastMkt(char wire) {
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
    public static LastMkt get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
