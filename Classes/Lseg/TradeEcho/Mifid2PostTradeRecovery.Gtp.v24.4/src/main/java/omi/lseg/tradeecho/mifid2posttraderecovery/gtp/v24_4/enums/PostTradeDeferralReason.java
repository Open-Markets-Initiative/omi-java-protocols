package omi.lseg.tradeecho.mifid2posttraderecovery.gtp.v24_4.enums;

import java.util.Optional;

/**
 * Post-Trade Deferral Reason
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PostTradeDeferralReason {

    /**
     * Non Immediate Publication Deferral For Large In Scale Lrgs
     */
    NON_IMMEDIATE_PUBLICATION_DEFERRAL_FOR_LARGE_IN_SCALE_LRGS('2', "Non Immediate Publication Deferral For Large In Scale Lrgs"),

    /**
     * Non Immediate Publication Deferral For Illiquid Instrument Ilqd
     */
    NON_IMMEDIATE_PUBLICATION_DEFERRAL_FOR_ILLIQUID_INSTRUMENT_ILQD('3', "Non Immediate Publication Deferral For Illiquid Instrument Ilqd"),

    /**
     * Non Immediate Publication Deferral For Size Specific Size
     */
    NON_IMMEDIATE_PUBLICATION_DEFERRAL_FOR_SIZE_SPECIFIC_SIZE('4', "Non Immediate Publication Deferral For Size Specific Size"),

    /**
     * Non Immediate Publication Deferrals Of Ilqd And Size
     */
    NON_IMMEDIATE_PUBLICATION_DEFERRALS_OF_ILQD_AND_SIZE('5', "Non Immediate Publication Deferrals Of Ilqd And Size"),

    /**
     * Non Immediate Publication Deferrals Of Ilqd And Lrgs
     */
    NON_IMMEDIATE_PUBLICATION_DEFERRALS_OF_ILQD_AND_LRGS('6', "Non Immediate Publication Deferrals Of Ilqd And Lrgs"),

    /**
     * Immediate Publication
     */
    IMMEDIATE_PUBLICATION('-', "Immediate Publication");

    private final char wire;

    private final String description;

    PostTradeDeferralReason(char wire, String description) {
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
    public static Optional<PostTradeDeferralReason> fromWire(char wire) {
        return switch (wire) {
            case '2' -> Optional.of(NON_IMMEDIATE_PUBLICATION_DEFERRAL_FOR_LARGE_IN_SCALE_LRGS);
            case '3' -> Optional.of(NON_IMMEDIATE_PUBLICATION_DEFERRAL_FOR_ILLIQUID_INSTRUMENT_ILQD);
            case '4' -> Optional.of(NON_IMMEDIATE_PUBLICATION_DEFERRAL_FOR_SIZE_SPECIFIC_SIZE);
            case '5' -> Optional.of(NON_IMMEDIATE_PUBLICATION_DEFERRALS_OF_ILQD_AND_SIZE);
            case '6' -> Optional.of(NON_IMMEDIATE_PUBLICATION_DEFERRALS_OF_ILQD_AND_LRGS);
            case '-' -> Optional.of(IMMEDIATE_PUBLICATION);
            default -> Optional.empty();
        };
    }
}
