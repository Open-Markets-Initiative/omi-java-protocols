package omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.enums;

/**
 * Asset type code. Blank if not applicable.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AssetType {

    /**
     * Debt
     */
    DEBT('D'),

    /**
     * Equity
     */
    EQUITY('E'),

    /**
     * Index
     */
    INDEX('I');

    private static final AssetType[] BY_WIRE = new AssetType[256];

    static {
        for (AssetType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AssetType(char wire) {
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
    public static AssetType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
