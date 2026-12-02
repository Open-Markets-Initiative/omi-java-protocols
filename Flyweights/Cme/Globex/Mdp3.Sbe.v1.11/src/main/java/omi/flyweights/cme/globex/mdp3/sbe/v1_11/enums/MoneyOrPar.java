package omi.flyweights.cme.globex.mdp3.sbe.v1_11.enums;

/**
 * Money or Par indicates if the GC is filled by par amount or by money amount
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MoneyOrPar {

    /**
     * Money or Par indicates if the GC is filled by par amount or by money amount
     */
    NO_VALUE((short) 255),

    /**
     * Money Filled
     */
    MONEY((short) 1),

    /**
     * Par Filled
     */
    PAR((short) 2);

    private static final MoneyOrPar[] BY_WIRE = new MoneyOrPar[256];

    static {
        for (MoneyOrPar value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MoneyOrPar(short wire) {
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
    public static MoneyOrPar get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
