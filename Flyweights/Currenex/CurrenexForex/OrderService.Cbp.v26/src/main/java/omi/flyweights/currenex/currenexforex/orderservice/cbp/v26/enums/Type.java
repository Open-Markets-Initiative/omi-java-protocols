package omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.enums;

/**
 * Type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Type {

    /**
     * User
     */
    USER((short) 0),

    /**
     * System
     */
    SYSTEM((short) 1),

    /**
     * Below Min
     */
    BELOW_MIN((short) 2);

    private static final Type[] VALUES = values();

    private final short wire;

    Type(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static Type get(short wire) {
        for (Type value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
