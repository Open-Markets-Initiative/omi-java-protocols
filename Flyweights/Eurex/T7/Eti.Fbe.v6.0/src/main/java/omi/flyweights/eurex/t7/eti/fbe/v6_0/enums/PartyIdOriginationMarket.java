package omi.flyweights.eurex.t7.eti.fbe.v6_0.enums;

/**
 * Defines the PartyIdOriginationMarket values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PartyIdOriginationMarket {

    /**
     * Korea Exchange
     */
    XKFE((short) 1),

    /**
     * Taiwan Futures Exchange
     */
    XTAF((short) 2),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final PartyIdOriginationMarket[] BY_WIRE = new PartyIdOriginationMarket[256];

    static {
        for (PartyIdOriginationMarket value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    PartyIdOriginationMarket(short wire) {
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
    public static PartyIdOriginationMarket get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
