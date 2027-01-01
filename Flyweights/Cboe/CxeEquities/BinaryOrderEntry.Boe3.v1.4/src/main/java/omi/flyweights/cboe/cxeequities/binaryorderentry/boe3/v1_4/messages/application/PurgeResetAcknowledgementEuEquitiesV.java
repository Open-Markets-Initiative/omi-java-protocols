package omi.flyweights.cboe.cxeequities.binaryorderentry.boe3.v1_4.messages.application;

import omi.flyweights.cboe.cxeequities.binaryorderentry.boe3.v1_4.enums.PurgeResetResult;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe3.v1_4.types.Codec;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe3.v1_4.types.Flyweight;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe3.v1_4.types.Message;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe3.v1_4.types.TextView;

/**
 * Represents the PurgeResetAcknowledgementEuEquitiesV message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Sent in response to every Purge Reset message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class PurgeResetAcknowledgementEuEquitiesV extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Purge Reset Acknowledgement Eu Equities V";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 19;

    /**
     * Where {@link #inFlight()} starts, from the message's start.
     */
    public static final int IN_FLIGHT_OFFSET = 0;

    /**
     * Where {@link #purgeResetId()} starts, from the message's start.
     */
    public static final int PURGE_RESET_ID_OFFSET = 2;

    /**
     * Where {@link #purgeResetResult()} starts, from the message's start.
     */
    public static final int PURGE_RESET_RESULT_OFFSET = 18;

    private final TextView purgeResetIdView = new TextView(16, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public PurgeResetAcknowledgementEuEquitiesV() {
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Total number of messages received by the order handler which have not yet been acknowledged by the matching engine
     *
     * @return the value
     */
    public int inFlight() {
        return Codec.getShortLE(buffer, offset + IN_FLIGHT_OFFSET) & 0xFFFF;
    }

    /**
     * Identifier for a Purge Reset request, returned on the Purge Reset Acknowledgement
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView purgeResetId() {
        return purgeResetIdView.wrap(buffer, offset + PURGE_RESET_ID_OFFSET);
    }

    /**
     * Result of a Purge Reset request
     *
     * @return the value, or null when the protocol declares none for {@link #purgeResetResultRaw()}
     */
    public PurgeResetResult purgeResetResult() {
        return PurgeResetResult.get(purgeResetResultRaw());
    }

    /**
     * Result of a Purge Reset request
     *
     * @return the value as it was sent
     */
    public char purgeResetResultRaw() {
        return (char) (buffer.getByte(offset + PURGE_RESET_RESULT_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("inFlight=").append(inFlight());
        builder.append(", purgeResetId=").append(purgeResetId());
        PurgeResetResult purgeResetResult = purgeResetResult();
        if (purgeResetResult == null) {
            builder.append(", purgeResetResult=").append(purgeResetResultRaw());
        }
        else {
            builder.append(", purgeResetResult=").append(purgeResetResult.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
