package omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_65.enums;

/**
 * shortCodeRoleQualifier
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ShortCodeRoleQualifier {

    /**
     * Algorithm
     */
    ALGORITHM((short) 22),

    /**
     * Firm_or_Legal_Entity
     */
    FIRM_OR_LEGAL_ENTITY((short) 23),

    /**
     * Natural_Person
     */
    NATURAL_PERSON((short) 24),

    /**
     * shortCodeRoleQualifier
     */
    NO_VALUE((short) 255);

    private static final ShortCodeRoleQualifier[] BY_WIRE = new ShortCodeRoleQualifier[256];

    static {
        for (ShortCodeRoleQualifier value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ShortCodeRoleQualifier(short wire) {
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
    public static ShortCodeRoleQualifier get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
