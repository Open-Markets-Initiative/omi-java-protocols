package omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.enums;

/**
 * A: Auction or Kill D: Order is Valid until GTD date (GTD) E: Immediate order, cannot be booked (FAK) F: Valid until instrument expiration (GTC) J: Valid for the current Day only (Day) W: Valid for the current session order only
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DurationType {

    /**
     * Auction Or Kill
     */
    AUCTION_OR_KILL('A'),

    /**
     * Order Is Valid Until Gtd Date Gtd
     */
    ORDER_IS_VALID_UNTIL_GTD_DATE_GTD('D'),

    /**
     * Immediate Order Cannot Be Booked Fak
     */
    IMMEDIATE_ORDER_CANNOT_BE_BOOKED_FAK('E'),

    /**
     * Valid Until Instrument Expiration Gtc
     */
    VALID_UNTIL_INSTRUMENT_EXPIRATION_GTC('F'),

    /**
     * Valid For The Current Day Only Day
     */
    VALID_FOR_THE_CURRENT_DAY_ONLY_DAY('J'),

    /**
     * Valid For The Current Session Order Only
     */
    VALID_FOR_THE_CURRENT_SESSION_ORDER_ONLY('W');

    private static final DurationType[] BY_WIRE = new DurationType[256];

    static {
        for (DurationType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    DurationType(char wire) {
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
    public static DurationType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
