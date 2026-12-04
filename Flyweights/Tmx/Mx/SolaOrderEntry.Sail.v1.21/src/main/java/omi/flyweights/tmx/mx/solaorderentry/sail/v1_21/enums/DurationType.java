package omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums;

/**
 * Indicates the order validity duration: D = Valid until GTD date (GTD) E = Immediate order, cannot be booked (FAK) F = Valid until Instrument expiration (GTC) J = Valid for the current Day only (Day) P = Valid during current pre-opening W = While Connected
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DurationType {

    /**
     * Valid Until Gtd Date Gtd
     */
    GOOD_TILL_DATE('D'),

    /**
     * Immediate Order Cannot Be Booked Fak
     */
    FILL_AND_KILL('E'),

    /**
     * Valid Until Instrument Expiration Gtc
     */
    GOOD_TILL_CANCEL('F'),

    /**
     * Valid For The Current Day Only Day
     */
    DAY('J'),

    /**
     * Valid During Current Pre Opening
     */
    PRE_OPENING('P'),

    /**
     * While Connected
     */
    WHILE_CONNECTED('W');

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
