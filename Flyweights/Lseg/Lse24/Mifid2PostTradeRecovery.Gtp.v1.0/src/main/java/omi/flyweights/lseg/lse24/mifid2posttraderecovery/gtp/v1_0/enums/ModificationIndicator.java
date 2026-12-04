package omi.flyweights.lseg.lse24.mifid2posttraderecovery.gtp.v1_0.enums;

/**
 * Indicates whether the report cancels or amends a previous report.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ModificationIndicator {

    /**
     * Trade Cancellation Canc
     */
    TRADE_CANCELLATION_CANC('C'),

    /**
     * Trade Amendment Amnd
     */
    TRADE_AMENDMENT_AMND('A'),

    /**
     * New Trade
     */
    NEW_TRADE('-');

    private static final ModificationIndicator[] BY_WIRE = new ModificationIndicator[256];

    static {
        for (ModificationIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ModificationIndicator(char wire) {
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
    public static ModificationIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
