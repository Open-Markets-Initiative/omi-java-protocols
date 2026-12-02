package omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_8.enums;

/**
 * Value is O
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum GroupStatus {

    /**
     * Preopening Phase
     */
    PREOPENING_PHASE('Y'),

    /**
     * Opening Phase
     */
    OPENING_PHASE('O'),

    /**
     * Opened For Trading
     */
    OPENED_FOR_TRADING('T'),

    /**
     * Forbidden Phase
     */
    FORBIDDEN_PHASE('F'),

    /**
     * Trading Halted
     */
    TRADING_HALTED('H'),

    /**
     * Surveillance Intervention Phase
     */
    SURVEILLANCE_INTERVENTION_PHASE('A'),

    /**
     * Closed
     */
    CLOSED('C'),

    /**
     * Beginning Of Day Inquiries
     */
    BEGINNING_OF_DAY_INQUIRIES('B');

    private static final GroupStatus[] BY_WIRE = new GroupStatus[256];

    static {
        for (GroupStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    GroupStatus(char wire) {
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
    public static GroupStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
