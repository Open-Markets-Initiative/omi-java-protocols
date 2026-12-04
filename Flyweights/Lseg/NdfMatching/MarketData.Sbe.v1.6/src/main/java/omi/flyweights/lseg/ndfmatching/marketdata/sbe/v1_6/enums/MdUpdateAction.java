package omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.enums;

/**
 * MDUpdateAction
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MdUpdateAction {

    /**
     * New
     */
    NEW('0'),

    /**
     * Change
     */
    CHANGE('1'),

    /**
     * Delete
     */
    DELETE('2');

    private static final MdUpdateAction[] BY_WIRE = new MdUpdateAction[256];

    static {
        for (MdUpdateAction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MdUpdateAction(char wire) {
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
    public static MdUpdateAction get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
