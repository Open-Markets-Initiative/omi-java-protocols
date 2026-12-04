package omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.enums;

/**
 * Defines the PrevPriceHhiIndicator values.
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum PrevPriceHhiIndicator {

    /**
     * No Update
     */
    NO_UPDATE((byte) -1),

    /**
     * No Value
     */
    NO_VALUE((byte) -128);

    private static final PrevPriceHhiIndicator[] BY_WIRE = new PrevPriceHhiIndicator[256];

    static {
        for (PrevPriceHhiIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    PrevPriceHhiIndicator(byte wire) {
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
    public static PrevPriceHhiIndicator get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
