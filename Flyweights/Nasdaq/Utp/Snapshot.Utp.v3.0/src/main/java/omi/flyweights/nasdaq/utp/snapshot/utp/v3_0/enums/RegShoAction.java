package omi.flyweights.nasdaq.utp.snapshot.utp.v3_0.enums;

/**
 * Reg SHO Action (SEC Rule 201)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RegShoAction {

    /**
     * No Price Test In Effect
     */
    NO_PRICE_TEST_IN_EFFECT('0'),

    /**
     * Reg Sho In Effect Due To An Intra Day Price Drop In Security
     */
    REG_SHO_IN_EFFECT_DUE_TO_AN_INTRA_DAY_PRICE_DROP_IN_SECURITY('1'),

    /**
     * Reg Sho Restriction Remains In Effect
     */
    REG_SHO_RESTRICTION_REMAINS_IN_EFFECT('2');

    private static final RegShoAction[] BY_WIRE = new RegShoAction[256];

    static {
        for (RegShoAction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RegShoAction(char wire) {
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
    public static RegShoAction get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
