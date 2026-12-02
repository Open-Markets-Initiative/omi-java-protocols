package omi.flyweights.nasdaq.ntxoptions.cti.itch.v1_3.enums;

/**
 * Contra side capacity
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ContraCapacity {

    /**
     * Customer
     */
    CUSTOMER('C'),

    /**
     * Broker Dealer
     */
    BROKER_DEALER('Y'),

    /**
     * Professional Customer
     */
    PROFESSIONAL_CUSTOMER('P'),

    /**
     * Firm
     */
    FIRM('F'),

    /**
     * On-Floor Specialist, SQT or ROT (PHLX) or NOM/BX Options Market maker (NOM/BX Options)
     */
    MARKET_MAKER('M'),

    /**
     * Non-PHLX Registered Market Maker (PHLX) or Non-NOM/BX Options Registered Market Maker (NOM/BX Options)
     */
    NON_REGISTERED_MARKET_MAKER('O'),

    /**
     * Not Applicable (stock leg execution or routed away execution)
     */
    NOT_APPLICABLE(' '),

    /**
     * Joint BackOffice (JBO)
     */
    JOINT_BACK_OFFICE('J');

    private static final ContraCapacity[] BY_WIRE = new ContraCapacity[256];

    static {
        for (ContraCapacity value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ContraCapacity(char wire) {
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
    public static ContraCapacity get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
