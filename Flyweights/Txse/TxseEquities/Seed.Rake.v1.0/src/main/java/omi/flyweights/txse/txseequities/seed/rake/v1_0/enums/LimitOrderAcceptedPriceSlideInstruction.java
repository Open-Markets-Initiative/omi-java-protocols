package omi.flyweights.txse.txseequities.seed.rake.v1_0.enums;

/**
 * Enum LimitOrderAcceptedPriceSlideInstruction.
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum LimitOrderAcceptedPriceSlideInstruction {

    /**
     * No Display-Price Slide instruction.
     */
    NO_PRICE_SLIDE((byte) 0),

    /**
     * Single price slide applied to both locking and crossing quotations.
     */
    SINGLE_PRICE_SLIDE_ON_LOCK_AND_CROSS((byte) 1),

    /**
     * Multiple price slides applied to both locking and crossing quotations.
     */
    MULTIPLE_PRICE_SLIDES_ON_LOCK_AND_CROSS((byte) 2),

    /**
     * Single price slide applied only to locking quotations.
     */
    SINGLE_PRICE_SLIDE_LOCK_ONLY((byte) 3);

    private static final LimitOrderAcceptedPriceSlideInstruction[] BY_WIRE = new LimitOrderAcceptedPriceSlideInstruction[256];

    static {
        for (LimitOrderAcceptedPriceSlideInstruction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    LimitOrderAcceptedPriceSlideInstruction(byte wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public byte wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static LimitOrderAcceptedPriceSlideInstruction get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
