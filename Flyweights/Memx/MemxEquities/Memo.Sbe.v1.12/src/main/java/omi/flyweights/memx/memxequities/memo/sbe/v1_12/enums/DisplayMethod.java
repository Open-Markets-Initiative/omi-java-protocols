package omi.flyweights.memx.memxequities.memo.sbe.v1_12.enums;

/**
 * Defines the replenishment size behavior for a reserve order. This should be MEMO SBE v1.12 COPYRIGHT MEMX LLC 2023. ALL RIGHTS RESERVED. 26 Field Offset Length Type Tag Ref Num Req'd Description null for a fully displayed order.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DisplayMethod {

    /**
     * Initial
     */
    INITIAL('1'),

    /**
     * Random
     */
    RANDOM('3'),

    /**
     * Undisclosed
     */
    UNDISCLOSED('4'),

    /**
     * DisplayMethod
     */
    NO_VALUE('0');

    private static final DisplayMethod[] BY_WIRE = new DisplayMethod[256];

    static {
        for (DisplayMethod value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    DisplayMethod(char wire) {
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
    public static DisplayMethod get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
