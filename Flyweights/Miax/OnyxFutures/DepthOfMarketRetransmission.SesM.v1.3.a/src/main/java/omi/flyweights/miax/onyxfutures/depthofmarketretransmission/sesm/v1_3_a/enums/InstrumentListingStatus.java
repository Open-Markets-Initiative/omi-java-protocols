package omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_3_a.enums;

/**
 * Defines the InstrumentListingStatus values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum InstrumentListingStatus {

    /**
     * Active
     */
    ACTIVE('A'),

    /**
     * Inactive
     */
    INACTIVE('I');

    private static final InstrumentListingStatus[] BY_WIRE = new InstrumentListingStatus[256];

    static {
        for (InstrumentListingStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    InstrumentListingStatus(char wire) {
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
    public static InstrumentListingStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
