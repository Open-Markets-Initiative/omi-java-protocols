package omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.enums;

/**
 * Legacy field that supports all single character trade types on ICE. The new 3-character “OffMarketTradeType” field replaces this field. In the future (no earlier than 2015), ICE anticipates the introduction of 3 character trade types that will only be available in the new field. Trade types that are longer than a single character will be represented with “#” in this field.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OffMarketTradeIndicator {

    /**
     * Regular
     */
    REGULAR(' '),

    /**
     * Block
     */
    BLOCK('K'),

    /**
     * Efs
     */
    EFS('S'),

    /**
     * Efp
     */
    EFP('E'),

    /**
     * Efp Efs
     */
    EFP_EFS('O'),

    /**
     * Eoo
     */
    EOO('Q'),

    /**
     * Efm
     */
    EFM('I'),

    /**
     * Guaranteed Cross
     */
    GUARANTEED_CROSS('5'),

    /**
     * Basis
     */
    BASIS('4');

    private static final OffMarketTradeIndicator[] BY_WIRE = new OffMarketTradeIndicator[256];

    static {
        for (OffMarketTradeIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OffMarketTradeIndicator(char wire) {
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
    public static OffMarketTradeIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
