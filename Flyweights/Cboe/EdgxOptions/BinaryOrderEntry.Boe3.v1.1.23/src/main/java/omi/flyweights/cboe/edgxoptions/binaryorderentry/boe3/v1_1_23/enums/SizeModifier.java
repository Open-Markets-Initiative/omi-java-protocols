package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_23.enums;

/**
 * Controls the behavior of the quote OrderQty field
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SizeModifier {

    /**
     * Reduce Outstanding Size Of Quote By The Order Qty Provided
     */
    REDUCE_OUTSTANDING_SIZE_OF_QUOTE_BY_THE_ORDER_QTY_PROVIDED('R'),

    /**
     * NULL (0x00), New Quote Size
     */
    NEW_QUOTE_SIZE('0');

    private static final SizeModifier[] BY_WIRE = new SizeModifier[256];

    static {
        for (SizeModifier value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SizeModifier(char wire) {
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
    public static SizeModifier get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
