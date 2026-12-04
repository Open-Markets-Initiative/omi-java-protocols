package omi.flyweights.miax.miaxoptions.expressinterface.mei.v2_12.enums;

/**
 * Trading Status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradingStatus {

    /**
     * MIAX has halted trading for this Product ID / Underlying Symbol
     */
    HALTED('H'),

    /**
     * MIAX has initiated Closing rotation for this Product ID / MIAX has closed trading for this Underlying Symbol
     */
    CLOSING('C'),

    /**
     * MIAX will resume trading (reopen) for this Product ID / Underlying Symbol
     */
    RESUME('R'),

    /**
     * MIAX will open trading for this Underlying Symbol
     */
    OPEN('O');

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
