package omi.flyweights.miax.miaxoptions.clearingtradedrop.ctd.v1_3_a.enums;

/**
 * When the liquidity is involved in a trade that occurred in an auction/timer event, this field contains the role of the liquidity in that timer.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LiquidityTimerRole {

    /**
     * Initiator
     */
    INITIATOR('I'),

    /**
     * Joiner on same side as Initiator
     */
    JOINER('J'),

    /**
     * Liquidity received before timer on same side as Initiator
     */
    RECEIVED_BEFORE_ON_SAME_SIDE('T'),

    /**
     * Received on opposite side of Initiator before event started
     */
    RECEIVED_ON_OPPOSITE_SIDE_BEFORE('B'),

    /**
     * Received on opposite side of Initiator after event started
     */
    RECEIVED_ON_OPPOSITE_SIDE_AFTER('A'),

    /**
     * Received as a response to the event on opposite side of Initiator after event started
     */
    RESPONSE('R'),

    /**
     * ‘ ‘ (space) = N/A (Not Applicable)
     */
    NOT_APPLICABLE(' ');

    private static final LiquidityTimerRole[] BY_WIRE = new LiquidityTimerRole[256];

    static {
        for (LiquidityTimerRole value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LiquidityTimerRole(char wire) {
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
    public static LiquidityTimerRole get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
