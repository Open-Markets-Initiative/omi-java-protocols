package omi.flyweights.nasdaq.iseoptions.depthcombofeed.itch.v1_0.enums;

/**
 * What the update does to the price level
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum UpdateAction {

    /**
     * New price level, to be inserted at the specified price level
     */
    NEW('N'),

    /**
     * Change at the given price level
     */
    CHANGE('C'),

    /**
     * The indicated price level is to be deleted
     */
    DELETE('D'),

    /**
     * All price levels starting at the indicated price level are to be deleted
     */
    DELETE_FROM('F');

    private static final UpdateAction[] BY_WIRE = new UpdateAction[256];

    static {
        for (UpdateAction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    UpdateAction(char wire) {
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
    public static UpdateAction get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
