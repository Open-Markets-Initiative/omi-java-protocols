package omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.enums;

/**
 * Trade indicators use the OPRA Code. Refer to Section 5.2 for description of Trade Indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeIndicatorOpraCode {

    /**
     * Auto
     */
    AUTO('I'),

    /**
     * Canc
     */
    CANC('A'),

    /**
     * Oseq
     */
    OSEQ('B'),

    /**
     * Isoi
     */
    ISOI('S'),

    /**
     * Slan
     */
    SLAN('a'),

    /**
     * Slcn
     */
    SLCN('c'),

    /**
     * Slft
     */
    SLFT('e'),

    /**
     * Mlet
     */
    MLET('f'),

    /**
     * Mlat
     */
    MLAT('g'),

    /**
     * Mlct
     */
    MLCT('h'),

    /**
     * Mlft
     */
    MLFT('i'),

    /**
     * Mesl
     */
    MESL('j'),

    /**
     * Masl
     */
    MASL('l'),

    /**
     * Mfsl
     */
    MFSL('m');

    private static final TradeIndicatorOpraCode[] BY_WIRE = new TradeIndicatorOpraCode[256];

    static {
        for (TradeIndicatorOpraCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradeIndicatorOpraCode(char wire) {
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
    public static TradeIndicatorOpraCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
