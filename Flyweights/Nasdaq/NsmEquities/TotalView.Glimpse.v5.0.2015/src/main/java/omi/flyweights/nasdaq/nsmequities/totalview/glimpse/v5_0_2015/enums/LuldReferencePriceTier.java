package omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v5_0_2015.enums;

/**
 * Indicates which Limit Up / Limit Down price band calculation parameter is to be used for the instrument. Refer to LULD Rule for details.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LuldReferencePriceTier {

    /**
     * Tier 1 NMS Stocks and select ETPs
     */
    TIER_1_NMS_STOCKS_AND_SELECT_ET_PS('1'),

    /**
     * Tier 2 NMS Stocks
     */
    TIER_2_NMS_STOCKS('2'),

    /**
     * Not applicable
     */
    NOT_APPLICABLE(' ');

    private static final LuldReferencePriceTier[] BY_WIRE = new LuldReferencePriceTier[256];

    static {
        for (LuldReferencePriceTier value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LuldReferencePriceTier(char wire) {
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
    public static LuldReferencePriceTier get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
