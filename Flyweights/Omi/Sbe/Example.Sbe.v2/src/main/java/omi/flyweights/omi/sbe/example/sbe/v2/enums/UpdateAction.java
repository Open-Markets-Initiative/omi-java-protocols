package omi.flyweights.omi.sbe.example.sbe.v2.enums;

/**
 * UpdateAction
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum UpdateAction {

    /**
     * Insert a level at the price level; the levels at and below it move down.
     */
    NEW('0'),

    /**
     * Change the level at the price level in place.
     */
    CHANGE('1'),

    /**
     * Remove the level at the price level; the levels below it move up.
     */
    DELETE('2'),

    /**
     * Remove every level from the top through the price level.
     */
    DELETE_THRU('3'),

    /**
     * Remove every level from the price level to the bottom.
     */
    DELETE_FROM('4'),

    /**
     * Replace the level at the price level without moving the others.
     */
    OVERLAY('5'),

    /**
     * Not set: no source has given a value.
     */
    UNSET('U');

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
