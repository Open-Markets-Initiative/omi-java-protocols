package omi.flyweights.jpx.sseequities.standard.flex.v19_5.enums;

/**
 * Indicates whether short selling regulation applies or not.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ShortSellingRegulationFlag {

    /**
     * Short Selling Regulation Does Not Apply
     */
    SHORT_SELLING_REGULATION_DOES_NOT_APPLY('0'),

    /**
     * Short Selling Regulation Is Applied
     */
    SHORT_SELLING_REGULATION_IS_APPLIED('1');

    private static final ShortSellingRegulationFlag[] BY_WIRE = new ShortSellingRegulationFlag[256];

    static {
        for (ShortSellingRegulationFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ShortSellingRegulationFlag(char wire) {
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
    public static ShortSellingRegulationFlag get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
