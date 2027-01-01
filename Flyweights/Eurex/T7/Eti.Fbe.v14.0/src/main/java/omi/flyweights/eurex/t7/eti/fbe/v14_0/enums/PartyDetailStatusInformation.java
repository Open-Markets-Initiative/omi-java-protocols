package omi.flyweights.eurex.t7.eti.fbe.v14_0.enums;

/**
 * Defines the PartyDetailStatusInformation values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PartyDetailStatusInformation {

    /**
     * High TRR (TradeToRequestRatio) threshold
     */
    TRR_THRESHOLD_TOO_BIG((short) 1),

    /**
     * Anonymous negotiation blocked by responder
     */
    BLOCK_ALL_ANONYMOUS((short) 2),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final PartyDetailStatusInformation[] BY_WIRE = new PartyDetailStatusInformation[256];

    static {
        for (PartyDetailStatusInformation value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    PartyDetailStatusInformation(short wire) {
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
    public static PartyDetailStatusInformation get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
