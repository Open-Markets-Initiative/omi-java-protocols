package omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.enums;

/**
 * 1:trading halt 2: lift after trading halt.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Type {

    /**
     * Trading Halt
     */
    TRADING_HALT('1'),

    /**
     * Lift After Trading Halt
     */
    LIFT_AFTER_TRADING_HALT('2');

    private static final Type[] BY_WIRE = new Type[256];

    static {
        for (Type value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Type(char wire) {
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
    public static Type get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
