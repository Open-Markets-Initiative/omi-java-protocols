package omi.flyweights.otcmarkets.linkats.referencedatanocusip.link.v4_10_4.enums;

/**
 * Asset class of the security.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum AssetClass {

    /**
     * Equity
     */
    EQUITY((short) 1),

    /**
     * Fixed Income
     */
    FIXED_INCOME((short) 2);

    private static final AssetClass[] BY_WIRE = new AssetClass[256];

    static {
        for (AssetClass value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    AssetClass(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static AssetClass get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
