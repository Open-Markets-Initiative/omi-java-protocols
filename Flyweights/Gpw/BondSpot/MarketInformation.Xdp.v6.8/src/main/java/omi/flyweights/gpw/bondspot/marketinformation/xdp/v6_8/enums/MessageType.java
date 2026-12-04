package omi.flyweights.gpw.bondspot.marketinformation.xdp.v6_8.enums;

/**
 * The type of this message
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * The Class State Change message indicates a change in the state of a class
     */
    CLASS_STATE_CHANGE_MESSAGE(516),

    /**
     * This message supplies a part or a complete electronic message (E-mail), in order to inform members and rebroadcasting members about quotation conditions on a given listed instrument or a set of listed instruments or otherwise about a technical problem
     */
    MAIL_MESSAGE(523),

    /**
     * A Collars message informs Clients of modifications in authorized price fluctuations for an instrument
     */
    COLLARS_MESSAGE(537),

    /**
     * The session timetable message indicates the timetable listing all the states changes of a Class for the current trading day
     */
    SESSION_TIMETABLE_MESSAGE(539),

    /**
     * The Start referential message is sent to signal the start of transmission of the Instrument Reference Data Flow
     */
    START_REFERENTIAL_MESSAGE(550),

    /**
     * The End referential message is sent to signal the end of transmission of the Instrument Reference Data Flow
     */
    END_REFERENTIAL_MESSAGE(551),

    /**
     * The referential message indicates the main characteristics of a listed instrument:  Characteristics of the instrument itself  Trading characteristics of the instrument  Previous trading day price
     */
    REFERENTIAL_MESSAGE(556),

    /**
     * This message contains statistical data
     */
    SESSION_SUMMARY_MESSAGE(561);

    private static final MessageType[] VALUES = values();

    private final int wire;

    MessageType(int wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static MessageType get(int wire) {
        for (MessageType value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
