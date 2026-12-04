package omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.enums;

/**
 * Option Type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OptionType {

    /**
     * American Standard Option
     */
    AMERICAN_STANDARD_OPTION((short) 0),

    /**
     * American Flex Option Physical Delivery
     */
    AMERICAN_FLEX_OPTION_PHYSICAL_DELIVERY((short) 1),

    /**
     * European Flex Option Physical Delivery
     */
    EUROPEAN_FLEX_OPTION_PHYSICAL_DELIVERY((short) 2),

    /**
     * American Flex Option Cash Delivery
     */
    AMERICAN_FLEX_OPTION_CASH_DELIVERY((short) 3),

    /**
     * European Flex Option Cash Delivery
     */
    EUROPEAN_FLEX_OPTION_CASH_DELIVERY((short) 4);

    private static final OptionType[] BY_WIRE = new OptionType[256];

    static {
        for (OptionType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    OptionType(short wire) {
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
    public static OptionType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
