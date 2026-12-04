package omi.flyweights.txse.txseequities.feed.rake.v1_1.enums;

/**
 * Enum SymbolTradingState. Symbol-specific trading state indicating current availability.
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum SymbolTradingState {

    /**
     * Symbol is open and available for trading.
     */
    TRADING((byte) 1),

    /**
     * Trading suspended.
     */
    HALTED((byte) 2),

    /**
     * Applies only when a symbol is in a non-trading state with an auction cross pending to bring it back into trading.
     */
    RESUME_PENDING((byte) 3);

    private static final SymbolTradingState[] BY_WIRE = new SymbolTradingState[256];

    static {
        for (SymbolTradingState value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    SymbolTradingState(byte wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public byte wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static SymbolTradingState get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
