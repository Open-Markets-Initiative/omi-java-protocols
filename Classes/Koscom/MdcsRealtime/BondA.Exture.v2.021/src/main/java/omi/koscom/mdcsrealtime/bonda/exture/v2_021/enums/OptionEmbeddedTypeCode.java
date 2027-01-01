package omi.koscom.mdcsrealtime.bonda.exture.v2_021.enums;

import java.util.Optional;

/**
 * Option-embedded_Type Code 1:Call(Call) 2:Put(Put) 3:CallandPut(Call and Put)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OptionEmbeddedTypeCode {

    /**
     * Call(Call)
     */
    CALL('1', "Call(Call)"),

    /**
     * Put(Put)
     */
    PUT('2', "Put(Put)"),

    /**
     * Call&amp;Put(Call &amp; Put)
     */
    CALL_AND_PUT('3', "Call&Put(Call & Put)");

    private final char wire;

    private final String description;

    OptionEmbeddedTypeCode(char wire, String description) {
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
    public static Optional<OptionEmbeddedTypeCode> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(CALL);
            case '2' -> Optional.of(PUT);
            case '3' -> Optional.of(CALL_AND_PUT);
            default -> Optional.empty();
        };
    }
}
