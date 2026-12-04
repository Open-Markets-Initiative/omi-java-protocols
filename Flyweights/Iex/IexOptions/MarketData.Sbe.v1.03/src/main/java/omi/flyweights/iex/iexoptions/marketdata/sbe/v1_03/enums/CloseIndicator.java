package omi.flyweights.iex.iexoptions.marketdata.sbe.v1_03.enums;

/**
 * closeIndicator
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum CloseIndicator {

    /**
     * Default
     */
    DEFAULT((byte) 0),

    /**
     * UnderlyingClosed
     */
    UNDERLYING_CLOSED((byte) 1);

    private static final CloseIndicator[] BY_WIRE = new CloseIndicator[256];

    static {
        for (CloseIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    CloseIndicator(byte wire) {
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
    public static CloseIndicator get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
