package omi.nasdaq.utp.input.utp.v4_0_c.enums;

import java.util.Optional;

/**
 * Odd Lot Attachment Type (2=Short form, 3=Long form, 5=ADF MPID form)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OlAttachmenType {

    /**
     * Short Form Odd Lot Price Levels Attached
     */
    SHORT_FORM_ODD_LOT_PRICE_LEVELS_ATTACHED('2', "Short Form Odd Lot Price Levels Attached"),

    /**
     * Long Form Odd Lot Price Levels Attached
     */
    LONG_FORM_ODD_LOT_PRICE_LEVELS_ATTACHED('3', "Long Form Odd Lot Price Levels Attached"),

    /**
     * Adf Mpid Odd Lot Price Levels Attached
     */
    ADF_MPID_ODD_LOT_PRICE_LEVELS_ATTACHED('5', "Adf Mpid Odd Lot Price Levels Attached");

    private final char wire;

    private final String description;

    OlAttachmenType(char wire, String description) {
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
    public static Optional<OlAttachmenType> fromWire(char wire) {
        return switch (wire) {
            case '2' -> Optional.of(SHORT_FORM_ODD_LOT_PRICE_LEVELS_ATTACHED);
            case '3' -> Optional.of(LONG_FORM_ODD_LOT_PRICE_LEVELS_ATTACHED);
            case '5' -> Optional.of(ADF_MPID_ODD_LOT_PRICE_LEVELS_ATTACHED);
            default -> Optional.empty();
        };
    }
}
