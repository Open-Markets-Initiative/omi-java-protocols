package omi.flyweights.txse.txseequities.feed.rake.v1_0.enums;

/**
 * Enum SymbolStatusOperationalHaltReason. Operational and technical reasons for trading halts initiated by the Exchange.
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum SymbolStatusOperationalHaltReason {

    /**
     * Administrative or technical halt initiated by the Exchange.
     */
    ADMINISTRATIVE((byte) 0);

    private static final SymbolStatusOperationalHaltReason[] BY_WIRE = new SymbolStatusOperationalHaltReason[256];

    static {
        for (SymbolStatusOperationalHaltReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    SymbolStatusOperationalHaltReason(byte wire) {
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
    public static SymbolStatusOperationalHaltReason get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
