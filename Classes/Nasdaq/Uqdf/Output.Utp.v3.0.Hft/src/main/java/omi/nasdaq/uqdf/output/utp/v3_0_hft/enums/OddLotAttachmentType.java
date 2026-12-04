package omi.nasdaq.uqdf.output.utp.v3_0_hft.enums;

import java.util.Optional;

/**
 * Odd Lot Attachment Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OddLotAttachmentType {

    /**
     * No Odd Lot Price Levels Attached
     */
    NO_ODD_LOT_PRICE_LEVELS_ATTACHED('0', "No Odd Lot Price Levels Attached"),

    /**
     * Short Form Odd Lot Price Levels Attached
     */
    SHORT_FORM_ODD_LOT_PRICE_LEVELS_ATTACHED('2', "Short Form Odd Lot Price Levels Attached"),

    /**
     * Long Form Odd Lot Price Levels Attached
     */
    LONG_FORM_ODD_LOT_PRICE_LEVELS_ATTACHED('3', "Long Form Odd Lot Price Levels Attached"),

    /**
     * Mpid Form Odd Lot Price Levels Attached
     */
    MPID_FORM_ODD_LOT_PRICE_LEVELS_ATTACHED('5', "Mpid Form Odd Lot Price Levels Attached");

    private final char wire;

    private final String description;

    OddLotAttachmentType(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<OddLotAttachmentType> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(NO_ODD_LOT_PRICE_LEVELS_ATTACHED);
            case '2' -> Optional.of(SHORT_FORM_ODD_LOT_PRICE_LEVELS_ATTACHED);
            case '3' -> Optional.of(LONG_FORM_ODD_LOT_PRICE_LEVELS_ATTACHED);
            case '5' -> Optional.of(MPID_FORM_ODD_LOT_PRICE_LEVELS_ATTACHED);
            default -> Optional.empty();
        };
    }
}
