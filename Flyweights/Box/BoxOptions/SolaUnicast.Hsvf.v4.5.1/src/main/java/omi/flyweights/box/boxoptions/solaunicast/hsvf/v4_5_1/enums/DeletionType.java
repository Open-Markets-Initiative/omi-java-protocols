package omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.enums;

/**
 * Deletion Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DeletionType {

    /**
     * Precise Order
     */
    PRECISE_ORDER('1'),

    /**
     * All Previous Orders In The Specified Side
     */
    ALL_PREVIOUS_ORDERS_IN_THE_SPECIFIED_SIDE('2'),

    /**
     * All Orders
     */
    ALL_ORDERS('3');

    private static final DeletionType[] BY_WIRE = new DeletionType[256];

    static {
        for (DeletionType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    DeletionType(char wire) {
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
    public static DeletionType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
