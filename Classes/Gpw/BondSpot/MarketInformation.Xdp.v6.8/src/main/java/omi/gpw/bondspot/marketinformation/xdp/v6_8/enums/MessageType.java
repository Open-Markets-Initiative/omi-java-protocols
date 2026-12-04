package omi.gpw.bondspot.marketinformation.xdp.v6_8.enums;

import java.util.Optional;

/**
 * The type of this message
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * The Class State Change message indicates a change in the state of a class
     */
    CLASS_STATE_CHANGE_MESSAGE(516, "The Class State Change message indicates a change in the state of a class"),

    /**
     * This message supplies a part or a complete electronic message (E-mail), in order to inform members and rebroadcasting members about quotation conditions on a given listed instrument or a set of listed instruments or otherwise about a technical problem
     */
    MAIL_MESSAGE(523, "This message supplies a part or a complete electronic message (E-mail), in order to inform members and rebroadcasting members about quotation conditions on a given listed instrument or a set of listed instruments or otherwise about a technical problem"),

    /**
     * A Collars message informs Clients of modifications in authorized price fluctuations for an instrument
     */
    COLLARS_MESSAGE(537, "A Collars message informs Clients of modifications in authorized price fluctuations for an instrument"),

    /**
     * The session timetable message indicates the timetable listing all the states changes of a Class for the current trading day
     */
    SESSION_TIMETABLE_MESSAGE(539, "The session timetable message indicates the timetable listing all the states changes of a Class for the current trading day"),

    /**
     * The Start referential message is sent to signal the start of transmission of the Instrument Reference Data Flow
     */
    START_REFERENTIAL_MESSAGE(550, "The Start referential message is sent to signal the start of transmission of the Instrument Reference Data Flow"),

    /**
     * The End referential message is sent to signal the end of transmission of the Instrument Reference Data Flow
     */
    END_REFERENTIAL_MESSAGE(551, "The End referential message is sent to signal the end of transmission of the Instrument Reference Data Flow"),

    /**
     * The referential message indicates the main characteristics of a listed instrument:  Characteristics of the instrument itself  Trading characteristics of the instrument  Previous trading day price
     */
    REFERENTIAL_MESSAGE(556, "The referential message indicates the main characteristics of a listed instrument: \uF0B7 Characteristics of the instrument itself \uF0B7 Trading characteristics of the instrument \uF0B7 Previous trading day price"),

    /**
     * This message contains statistical data
     */
    SESSION_SUMMARY_MESSAGE(561, "This message contains statistical data");

    private final int wire;

    private final String description;

    MessageType(int wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public int wire() {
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
    public static Optional<MessageType> fromWire(int wire) {
        return switch (wire) {
            case 516 -> Optional.of(CLASS_STATE_CHANGE_MESSAGE);
            case 523 -> Optional.of(MAIL_MESSAGE);
            case 537 -> Optional.of(COLLARS_MESSAGE);
            case 539 -> Optional.of(SESSION_TIMETABLE_MESSAGE);
            case 550 -> Optional.of(START_REFERENTIAL_MESSAGE);
            case 551 -> Optional.of(END_REFERENTIAL_MESSAGE);
            case 556 -> Optional.of(REFERENTIAL_MESSAGE);
            case 561 -> Optional.of(SESSION_SUMMARY_MESSAGE);
            default -> Optional.empty();
        };
    }
}
