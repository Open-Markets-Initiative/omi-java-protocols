package omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_3.enums;

/**
 * Attribute value appropriate to the InstrAttribType (871) field.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum InstrAttribValue {

    /**
     * Electronic Match Eligible (871=24) or GTD/GTC Eligible (871=34) or test instrument indicator (871=35).
     */
    ELECTRONIC_MATCH_OR_GTD_GTC_ELIGIBLE((short) 1),

    /**
     * Order Cross Eligible (871=24).
     */
    ORDER_CROSS_ELIGIBLE((short) 2),

    /**
     * Block Trade Eligible (871=24).
     */
    BLOCK_TRADE_ELIGIBLE((short) 3),

    /**
     * Request for Quote (RFQ) for Cross Eligible (871=24).
     */
    FLAG_RFQ_FOR_CROSS_ELIGIBLE((short) 14),

    /**
     * Negotiated Quote Eligible (871=24).
     */
    NEGOTIATED_QUOTE_ELIGIBLE((short) 17);

    private static final InstrAttribValue[] BY_WIRE = new InstrAttribValue[256];

    static {
        for (InstrAttribValue value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    InstrAttribValue(short wire) {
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
    public static InstrAttribValue get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
