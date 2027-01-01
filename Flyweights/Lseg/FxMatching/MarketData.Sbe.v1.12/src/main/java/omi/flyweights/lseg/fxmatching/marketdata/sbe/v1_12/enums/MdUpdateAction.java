package omi.flyweights.lseg.fxmatching.marketdata.sbe.v1_12.enums;

/**
 * Market Data update action
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum MdUpdateAction {

    /**
     * New
     */
    NEW((byte) 0),

    /**
     * Change
     */
    CHANGE((byte) 1),

    /**
     * Delete
     */
    DELETE((byte) 2);

    private static final MdUpdateAction[] BY_WIRE = new MdUpdateAction[256];

    static {
        for (MdUpdateAction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    MdUpdateAction(byte wire) {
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
    public static MdUpdateAction get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
