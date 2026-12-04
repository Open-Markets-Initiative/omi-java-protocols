package omi.flyweights.miax.emeraldoptions.complextopofmarket.mach.v1_0_b.enums;

/**
 * Trading Status value
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradingStatus {

    /**
     * Emerald has halted trading for this Underlying Symbol
     */
    HALTED('H'),

    /**
     * Emerald will resume trading (reopen) for this Underlying Symbol
     */
    RESUMED('R'),

    /**
     * Emerald will open trading for this Underlying Symbol
     */
    OPENED('O'),

    /**
     * Emerald has closed trading for this Underlying Symbol
     */
    CLOSED('C');

    private static final TradingStatus[] BY_WIRE = new TradingStatus[256];

    static {
        for (TradingStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradingStatus(char wire) {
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
    public static TradingStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
