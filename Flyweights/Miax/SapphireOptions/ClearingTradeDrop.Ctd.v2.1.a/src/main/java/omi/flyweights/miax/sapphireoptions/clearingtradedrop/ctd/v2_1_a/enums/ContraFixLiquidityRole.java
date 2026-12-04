package omi.flyweights.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums;

/**
 * Contra FIX Liquidity Role
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ContraFixLiquidityRole {

    /**
     * Single Order
     */
    SINGLE_ORDER('R'),

    /**
     * Qcc Agency Order
     */
    QCC_AGENCY_ORDER('Q'),

    /**
     * Qcc Contra Order
     */
    QCC_CONTRA_ORDER('Z'),

    /**
     * Multileg Order
     */
    MULTILEG_ORDER('@'),

    /**
     * C Qcc Agency Order
     */
    C_QCC_AGENCY_ORDER('F'),

    /**
     * C Qcc Contra Order
     */
    C_QCC_CONTRA_ORDER('G'),

    /**
     * Qfo Initiator Order
     */
    QFO_INITIATOR_ORDER('A'),

    /**
     * Qfo Contra Order
     */
    QFO_CONTRA_ORDER('B'),

    /**
     * C Qfo Initiator Order
     */
    C_QFO_INITIATOR_ORDER('C'),

    /**
     * C Qfo Contra Order
     */
    C_QFO_CONTRA_ORDER('D'),

    /**
     * C 2 C Initiator Order
     */
    C2C_INITIATOR_ORDER('H'),

    /**
     * C 2 C Contra Order
     */
    C2C_CONTRA_ORDER('I'),

    /**
     * C C 2 C Initiator Order
     */
    CC2C_INITIATOR_ORDER('J'),

    /**
     * C C 2 C Contra Order
     */
    CC2C_CONTRA_ORDER('K'),

    /**
     * ‘ ‘ (space) – Not Applicable
     */
    NOT_APPLICABLE(' '),

    /**
     * ‘*’ (asterisk) = downgraded for older version
     */
    DOWNGRADED_FOR_OLDER_VERSION('*');

    private static final ContraFixLiquidityRole[] BY_WIRE = new ContraFixLiquidityRole[256];

    static {
        for (ContraFixLiquidityRole value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ContraFixLiquidityRole(char wire) {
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
    public static ContraFixLiquidityRole get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
