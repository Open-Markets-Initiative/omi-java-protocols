package omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.enums;

/**
 * Identifies the financial product whose information is conveyed and imposes a second level of categorization upon it. The Ids sends one space when the packet's category is not directly related to a specific financial product
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageSubcategory {

    /**
     * Generic, applicable mainly to category K and P messages
     */
    GENERIC(' '),

    /**
     * Bond
     */
    BOND('B'),

    /**
     * ETF
     */
    ETF('E'),

    /**
     * Stock Index
     */
    STOCK_INDEX('I'),

    /**
     * ETF Indicative Net Asset Value (INAV)
     */
    ETF_INDICATIVE_NET_ASSET_VALUE('N'),

    /**
     * Stock/Rights
     */
    STOCK_RIGHTS('S'),

    /**
     * Warrant
     */
    WARRANT('W'),

    /**
     * Option
     */
    OPTION('O'),

    /**
     * Future
     */
    FUTURE('F'),

    /**
     * Repos
     */
    REPOS('R'),

    /**
     * Standard Combinations
     */
    STANDARD_COMBINATIONS('V');

    private static final MessageSubcategory[] BY_WIRE = new MessageSubcategory[256];

    static {
        for (MessageSubcategory value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MessageSubcategory(char wire) {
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
    public static MessageSubcategory get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
