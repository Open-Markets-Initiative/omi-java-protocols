package omi.flyweights.ice.icefutures.mdf.impact.v1_1_24.enums;

/**
 * Indicate if the SettlementPrice is official, ‘Y’ or ‘N’.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum IsSettlePriceOfficial {

    /**
     * Settle Price Is Official
     */
    YES('Y'),

    /**
     * Settle Price Is Not Official
     */
    NO('N');

    private static final IsSettlePriceOfficial[] BY_WIRE = new IsSettlePriceOfficial[256];

    static {
        for (IsSettlePriceOfficial value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    IsSettlePriceOfficial(char wire) {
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
    public static IsSettlePriceOfficial get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
