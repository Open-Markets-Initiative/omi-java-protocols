package omi.flyweights.lme.lmeselect.referencepricessnapshot.lmesource.v4_18.enums;

/**
 * Identifies the ATM strike, one, or delta point, zero.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Atm {

    /**
     * Delta Point
     */
    DELTA_POINT((short) 0),

    /**
     * Atm Strike
     */
    ATM_STRIKE((short) 1);

    private static final Atm[] BY_WIRE = new Atm[256];

    static {
        for (Atm value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    Atm(short wire) {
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
    public static Atm get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
