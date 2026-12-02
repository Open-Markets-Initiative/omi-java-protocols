package omi.flyweights.cboe.bxeequities.multicastdepthofbook.pitch.v6_2.enums;

/**
 * MMT Level n/a
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BatsTransactionSubCategory {

    /**
     * Not Defined Note This Flag Is Not Defined By Mmt And Is Reserved For Future Use
     */
    NOT_DEFINED_NOTE_THIS_FLAG_IS_NOT_DEFINED_BY_MMT_AND_IS_RESERVED_FOR_FUTURE_USE('-');

    private static final BatsTransactionSubCategory[] BY_WIRE = new BatsTransactionSubCategory[256];

    static {
        for (BatsTransactionSubCategory value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    BatsTransactionSubCategory(char wire) {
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
    public static BatsTransactionSubCategory get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
