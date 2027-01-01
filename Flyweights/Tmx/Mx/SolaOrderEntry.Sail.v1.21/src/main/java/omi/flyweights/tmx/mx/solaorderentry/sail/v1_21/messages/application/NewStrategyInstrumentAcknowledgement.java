package omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.messages.application;

import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums.CreationStatus;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.groups.NewStrategyInstrumentAcknowledgementLegDefinitionRepeatingBlockEntry;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.groups.NewStrategyInstrumentAcknowledgementLegDefinitionRepeatingBlockList;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.Codec;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.DecodeException;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.Flyweight;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.Message;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.TextView;

/**
 * Represents the NewStrategyInstrumentAcknowledgement message from the SolaOrderEntry protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NewStrategyInstrumentAcknowledgement extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "New Strategy Instrument Acknowledgement";

    /**
     * The least length of the message in bytes, with no New Strategy Instrument Acknowledgement Leg Definition Repeating Block entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 31;

    /**
     * Where {@link #tradingEngineTimestampLocalHhmmss()} starts, from the message's start.
     */
    public static final int TRADING_ENGINE_TIMESTAMP_LOCAL_HHMMSS_OFFSET = 0;

    /**
     * Where {@link #userSequenceId()} starts, from the message's start.
     */
    public static final int USER_SEQUENCE_ID_OFFSET = 6;

    /**
     * Where {@link #exchangeMessageId()} starts, from the message's start.
     */
    public static final int EXCHANGE_MESSAGE_ID_OFFSET = 14;

    /**
     * Where {@link #gapSequenceId()} starts, from the message's start.
     */
    public static final int GAP_SEQUENCE_ID_OFFSET = 20;

    /**
     * Where {@link #strategyGroup()} starts, from the message's start.
     */
    public static final int STRATEGY_GROUP_OFFSET = 22;

    /**
     * Where {@link #strategyInstrument()} starts, from the message's start.
     */
    public static final int STRATEGY_INSTRUMENT_OFFSET = 24;

    /**
     * Where {@link #creationStatus()} starts, from the message's start.
     */
    public static final int CREATION_STATUS_OFFSET = 28;

    /**
     * Where {@link #numberOfLegs()} starts, from the message's start.
     */
    public static final int NUMBER_OF_LEGS_OFFSET = 29;

    /**
     * Where {@link #newStrategyInstrumentAcknowledgementLegDefinitionRepeatingBlock()} starts, from the message's start.
     */
    public static final int NEW_STRATEGY_INSTRUMENT_ACKNOWLEDGEMENT_LEG_DEFINITION_REPEATING_BLOCK_OFFSET = 31;

    private final TextView exchangeMessageIdView = new TextView(6, (byte) '0', true, false);

    private final TextView strategyGroupView = new TextView(2, (byte) '0', true, false);

    private final TextView strategyInstrumentView = new TextView(4, (byte) '0', true, false);

    private final NewStrategyInstrumentAcknowledgementLegDefinitionRepeatingBlockList newStrategyInstrumentAcknowledgementLegDefinitionRepeatingBlockList = new NewStrategyInstrumentAcknowledgementLegDefinitionRepeatingBlockList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NewStrategyInstrumentAcknowledgement() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many New Strategy Instrument Acknowledgement Leg Definition Repeating Block entries as {@link #numberOfLegs()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     * @throws DecodeException when the count is not digits
     */
    @Override
    public int byteLength() {
        long length = NEW_STRATEGY_INSTRUMENT_ACKNOWLEDGEMENT_LEG_DEFINITION_REPEATING_BLOCK_OFFSET + newStrategyInstrumentAcknowledgementLegDefinitionRepeatingBlockCount() * NewStrategyInstrumentAcknowledgementLegDefinitionRepeatingBlockEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    private long newStrategyInstrumentAcknowledgementLegDefinitionRepeatingBlockCount() {
        long count = numberOfLegs();
        if (count < 0) {
            throw new DecodeException("New Strategy Instrument Acknowledgement counts its New Strategy Instrument Acknowledgement Leg Definition Repeating Block entries in characters that are not digits");
        }
        return count;
    }

    /**
     * User message or trading engine timestamp, Local, HHMMSS
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long tradingEngineTimestampLocalHhmmss() {
        return Codec.getClock(buffer, offset + TRADING_ENGINE_TIMESTAMP_LOCAL_HHMMSS_OFFSET, 6, "hhiiss");
    }

    /**
     * Identifies all the incoming business messages for one connection. Must be sequential and start at 1 at the beginning of the day. Used by SOLA® to track gaps in message sequence.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long userSequenceId() {
        return Codec.getDigits(buffer, offset + USER_SEQUENCE_ID_OFFSET, 8);
    }

    /**
     * Identifies a message sent by the exchange for a Participant connection. It represents the exchange identifier of the message for the current session. It is used in a connection message as a retransmission starting point. • Zeroes = start from 1st message of the session • Blanks = start from next message for Participant • Valid Exchange Message ID = start at this message ID or the next message for the Participant • Contains spaces = it means that this field is not subject to re-transmission
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView exchangeMessageId() {
        return exchangeMessageIdView.wrap(buffer, offset + EXCHANGE_MESSAGE_ID_OFFSET);
    }

    /**
     * Identifies a message sent by the exchange for a Participant connection. It represents the exchange identifier of the message for the current session. It is used in a connection message as a retransmission starting point. • Zeroes = start from 1st message of the session • Blanks = start from next message for Participant • Valid Exchange Message ID = start at this message ID or the next message for the Participant • Contains spaces = it means that this field is not subject to re-transmission
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long exchangeMessageIdRaw() {
        return Codec.getUnsigned6BE(buffer, offset + EXCHANGE_MESSAGE_ID_OFFSET);
    }

    /**
     * A numeric sequence (base 10) used to track gaps, running from 0 to 99 over and over. If the Participant detects a gap, they must reconnect with a Trader Connection message.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long gapSequenceId() {
        return Codec.getDigits(buffer, offset + GAP_SEQUENCE_ID_OFFSET, 2);
    }

    /**
     * Group identification within the system. A group is composed of instruments.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView strategyGroup() {
        return strategyGroupView.wrap(buffer, offset + STRATEGY_GROUP_OFFSET);
    }

    /**
     * Group identification within the system. A group is composed of instruments.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long strategyGroupRaw() {
        return (Codec.getShortBE(buffer, offset + STRATEGY_GROUP_OFFSET) & 0xFFFFL);
    }

    /**
     * Instrument identification within a group
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView strategyInstrument() {
        return strategyInstrumentView.wrap(buffer, offset + STRATEGY_INSTRUMENT_OFFSET);
    }

    /**
     * Instrument identification within a group
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long strategyInstrumentRaw() {
        return (Codec.getIntBE(buffer, offset + STRATEGY_INSTRUMENT_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Stated inline as String (1)
     *
     * @return the value, or null when the protocol declares none for {@link #creationStatusRaw()}
     */
    public CreationStatus creationStatus() {
        return CreationStatus.get(creationStatusRaw());
    }

    /**
     * Stated inline as String (1)
     *
     * @return the value as it was sent
     */
    public char creationStatusRaw() {
        return (char) (buffer.getByte(offset + CREATION_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Stated inline as Numeric (2)
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long numberOfLegs() {
        return Codec.getDigits(buffer, offset + NUMBER_OF_LEGS_OFFSET, 2);
    }

    /**
     * The guide states this block as (2 to 4 occurrences).
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #numberOfLegs()} counts
     */
    public NewStrategyInstrumentAcknowledgementLegDefinitionRepeatingBlockList newStrategyInstrumentAcknowledgementLegDefinitionRepeatingBlock() {
        return newStrategyInstrumentAcknowledgementLegDefinitionRepeatingBlockList.wrap(buffer, offset + NEW_STRATEGY_INSTRUMENT_ACKNOWLEDGEMENT_LEG_DEFINITION_REPEATING_BLOCK_OFFSET, (int) newStrategyInstrumentAcknowledgementLegDefinitionRepeatingBlockCount());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("tradingEngineTimestampLocalHhmmss=");
        Codec.appendText(builder, buffer, offset + TRADING_ENGINE_TIMESTAMP_LOCAL_HHMMSS_OFFSET, 6);
        builder.append(", userSequenceId=");
        Codec.appendText(builder, buffer, offset + USER_SEQUENCE_ID_OFFSET, 8);
        builder.append(", exchangeMessageId=").append(exchangeMessageId());
        builder.append(", gapSequenceId=");
        Codec.appendText(builder, buffer, offset + GAP_SEQUENCE_ID_OFFSET, 2);
        builder.append(", strategyGroup=").append(strategyGroup());
        builder.append(", strategyInstrument=").append(strategyInstrument());
        CreationStatus creationStatus = creationStatus();
        if (creationStatus == null) {
            builder.append(", creationStatus=").append(creationStatusRaw());
        }
        else {
            builder.append(", creationStatus=").append(creationStatus.name());
        }
        builder.append(", numberOfLegs=");
        Codec.appendText(builder, buffer, offset + NUMBER_OF_LEGS_OFFSET, 2);
        builder.append(", newStrategyInstrumentAcknowledgementLegDefinitionRepeatingBlock=[");
        NewStrategyInstrumentAcknowledgementLegDefinitionRepeatingBlockList entries = newStrategyInstrumentAcknowledgementLegDefinitionRepeatingBlock();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
