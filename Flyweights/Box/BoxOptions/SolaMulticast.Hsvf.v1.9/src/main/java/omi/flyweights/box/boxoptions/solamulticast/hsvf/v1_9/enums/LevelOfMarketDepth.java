package omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_9.enums;

/**
 * Level of market depth
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LevelOfMarketDepth {

    /**
     * Level 1
     */
    LEVEL_1('1'),

    /**
     * Level 2
     */
    LEVEL_2('2'),

    /**
     * Level 3
     */
    LEVEL_3('3'),

    /**
     * Level 4
     */
    LEVEL_4('4'),

    /**
     * Level 5
     */
    LEVEL_5('5'),

    /**
     * Level 6
     */
    LEVEL_6('6'),

    /**
     * Implied Price
     */
    IMPLIED_PRICE('A'),

    /**
     * Public Customer Volume
     */
    PUBLIC_CUSTOMER_VOLUME('P');

    private static final LevelOfMarketDepth[] BY_WIRE = new LevelOfMarketDepth[256];

    static {
        for (LevelOfMarketDepth value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LevelOfMarketDepth(char wire) {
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
    public static LevelOfMarketDepth get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
