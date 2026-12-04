package omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums;

/**
 * Transaction Category
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TransactionCategory {

    /**
     * Normal Category
     */
    NORMAL_CATEGORY(' '),

    /**
     * Exchange For Physicals Xfph
     */
    EXCHANGE_FOR_PHYSICALS_XFPH('Y'),

    /**
     * Package Trade Excluding Exchange For Physicals Tpac
     */
    PACKAGE_TRADE_EXCLUDING_EXCHANGE_FOR_PHYSICALS_TPAC('Z');

    private static final TransactionCategory[] BY_WIRE = new TransactionCategory[256];

    static {
        for (TransactionCategory value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TransactionCategory(char wire) {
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
    public static TransactionCategory get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
