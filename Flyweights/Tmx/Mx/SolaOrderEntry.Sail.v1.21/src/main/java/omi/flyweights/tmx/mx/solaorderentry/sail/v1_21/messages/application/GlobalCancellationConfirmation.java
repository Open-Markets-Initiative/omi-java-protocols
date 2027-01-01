package omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.messages.application;

import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums.TypeOfCancellationOnlyQQuotesOnlyCanBeReturned;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.Codec;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.Flyweight;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.Message;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.TextView;

/**
 * Represents the GlobalCancellationConfirmation message from the SolaOrderEntry protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class GlobalCancellationConfirmation extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Global Cancellation Confirmation";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 33;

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
     * Where {@link #group()} starts, from the message's start.
     */
    public static final int GROUP_OFFSET = 22;

    /**
     * Where {@link #traderId()} starts, from the message's start.
     */
    public static final int TRADER_ID_OFFSET = 24;

    /**
     * Where {@link #typeOfCancellationOnlyQQuotesOnlyCanBeReturned()} starts, from the message's start.
     */
    public static final int TYPE_OF_CANCELLATION_ONLY_Q_QUOTES_ONLY_CAN_BE_RETURNED_OFFSET = 32;

    private final TextView exchangeMessageIdView = new TextView(6, (byte) '0', true, false);

    private final TextView groupView = new TextView(2, (byte) '0', true, false);

    private final TextView traderIdView = new TextView(8, (byte) '0', true, false);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public GlobalCancellationConfirmation() {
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
    public TextView group() {
        return groupView.wrap(buffer, offset + GROUP_OFFSET);
    }

    /**
     * Group identification within the system. A group is composed of instruments.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long groupRaw() {
        return (Codec.getShortBE(buffer, offset + GROUP_OFFSET) & 0xFFFFL);
    }

    /**
     * Identifies the Trader: 4 first characters = Firm identifier 4 last characters = Trader identifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView traderId() {
        return traderIdView.wrap(buffer, offset + TRADER_ID_OFFSET);
    }

    /**
     * Identifies the Trader: 4 first characters = Firm identifier 4 last characters = Trader identifier
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long traderIdRaw() {
        return Codec.getLongBE(buffer, offset + TRADER_ID_OFFSET);
    }

    /**
     * Type of cancellation: A = All Q = QuotesOnly O = OrdersOnly S = StopOrdersOnly M = MarketOrdersOnly
     *
     * @return the value, or null when the protocol declares none for {@link #typeOfCancellationOnlyQQuotesOnlyCanBeReturnedRaw()}
     */
    public TypeOfCancellationOnlyQQuotesOnlyCanBeReturned typeOfCancellationOnlyQQuotesOnlyCanBeReturned() {
        return TypeOfCancellationOnlyQQuotesOnlyCanBeReturned.get(typeOfCancellationOnlyQQuotesOnlyCanBeReturnedRaw());
    }

    /**
     * Type of cancellation: A = All Q = QuotesOnly O = OrdersOnly S = StopOrdersOnly M = MarketOrdersOnly
     *
     * @return the value as it was sent
     */
    public char typeOfCancellationOnlyQQuotesOnlyCanBeReturnedRaw() {
        return (char) (buffer.getByte(offset + TYPE_OF_CANCELLATION_ONLY_Q_QUOTES_ONLY_CAN_BE_RETURNED_OFFSET) & 0xFF);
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
        builder.append(", group=").append(group());
        builder.append(", traderId=").append(traderId());
        TypeOfCancellationOnlyQQuotesOnlyCanBeReturned typeOfCancellationOnlyQQuotesOnlyCanBeReturned = typeOfCancellationOnlyQQuotesOnlyCanBeReturned();
        if (typeOfCancellationOnlyQQuotesOnlyCanBeReturned == null) {
            builder.append(", typeOfCancellationOnlyQQuotesOnlyCanBeReturned=").append(typeOfCancellationOnlyQQuotesOnlyCanBeReturnedRaw());
        }
        else {
            builder.append(", typeOfCancellationOnlyQQuotesOnlyCanBeReturned=").append(typeOfCancellationOnlyQQuotesOnlyCanBeReturned.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
