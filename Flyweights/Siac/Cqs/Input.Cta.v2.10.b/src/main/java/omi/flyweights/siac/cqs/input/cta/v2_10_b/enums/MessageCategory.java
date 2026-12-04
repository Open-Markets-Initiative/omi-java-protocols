package omi.flyweights.siac.cqs.input.cta.v2_10_b.enums;

/**
 * Message classification (Administrative, Control, Index, Market Status, Prior Day, Trade)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageCategory {

    /**
     * Administrative Category Sent From Cqs To Participant
     */
    ADMINISTRATIVE('A'),

    /**
     * Control Category Source May Be Either Participant Or Cqs Processor
     */
    CONTROL('C'),

    /**
     * Quote Category Reports Cta Eligible Equity Local Issue Or Bond Quote Information Including Round Lot And Odd Lot Bids And Offers
     */
    QUOTE('Q'),

    /**
     * Trade Category Reports Trading Status Events For Cta Eligible Equity Local Issue Or Bond Information
     */
    TRADE('T');

    private static final MessageCategory[] BY_WIRE = new MessageCategory[256];

    static {
        for (MessageCategory value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MessageCategory(char wire) {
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
    public static MessageCategory get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
