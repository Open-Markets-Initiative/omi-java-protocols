package omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.messages.application;

import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums.TypeOfCancellation;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.Codec;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.Flyweight;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.Message;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.TextView;

/**
 * Represents the UserGlobalCancellation message from the SolaOrderEntry protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class UserGlobalCancellation extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "User Global Cancellation";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 37;

    /**
     * Where {@link #userTimestampLocalHhmmss()} starts, from the message's start.
     */
    public static final int USER_TIMESTAMP_LOCAL_HHMMSS_OFFSET = 0;

    /**
     * Where {@link #traderId()} starts, from the message's start.
     */
    public static final int TRADER_ID_OFFSET = 6;

    /**
     * Where {@link #userSequenceId()} starts, from the message's start.
     */
    public static final int USER_SEQUENCE_ID_OFFSET = 14;

    /**
     * Where {@link #groupFilter()} starts, from the message's start.
     */
    public static final int GROUP_FILTER_OFFSET = 22;

    /**
     * Where {@link #instrumentFilter()} starts, from the message's start.
     */
    public static final int INSTRUMENT_FILTER_OFFSET = 24;

    /**
     * Where {@link #typeOfCancellation()} starts, from the message's start.
     */
    public static final int TYPE_OF_CANCELLATION_OFFSET = 28;

    /**
     * Where {@link #accountTypeFilter()} starts, from the message's start.
     */
    public static final int ACCOUNT_TYPE_FILTER_OFFSET = 29;

    private final TextView traderIdView = new TextView(8, (byte) '0', true, false);

    private final TextView groupFilterView = new TextView(2, (byte) '0', true, false);

    private final TextView instrumentFilterView = new TextView(4, (byte) '0', true, false);

    private final TextView accountTypeFilterView = new TextView(8, (byte) '0', true, false);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public UserGlobalCancellation() {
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
    public long userTimestampLocalHhmmss() {
        return Codec.getClock(buffer, offset + USER_TIMESTAMP_LOCAL_HHMMSS_OFFSET, 6, "hhiiss");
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
     * Identifies all the incoming business messages for one connection. Must be sequential and start at 1 at the beginning of the day. Used by SOLA® to track gaps in message sequence.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long userSequenceId() {
        return Codec.getDigits(buffer, offset + USER_SEQUENCE_ID_OFFSET, 8);
    }

    /**
     * Group identification within the system. A group is composed of instruments.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView groupFilter() {
        return groupFilterView.wrap(buffer, offset + GROUP_FILTER_OFFSET);
    }

    /**
     * Group identification within the system. A group is composed of instruments.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long groupFilterRaw() {
        return (Codec.getShortBE(buffer, offset + GROUP_FILTER_OFFSET) & 0xFFFFL);
    }

    /**
     * Instrument identification within a group
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrumentFilter() {
        return instrumentFilterView.wrap(buffer, offset + INSTRUMENT_FILTER_OFFSET);
    }

    /**
     * Instrument identification within a group
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long instrumentFilterRaw() {
        return (Codec.getIntBE(buffer, offset + INSTRUMENT_FILTER_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Type of cancellation: A = All Q = QuotesOnly O = OrdersOnly S = StopOrdersOnly M = MarketOrdersOnly
     *
     * @return the value, or null when the protocol declares none for {@link #typeOfCancellationRaw()}
     */
    public TypeOfCancellation typeOfCancellation() {
        return TypeOfCancellation.get(typeOfCancellationRaw());
    }

    /**
     * Type of cancellation: A = All Q = QuotesOnly O = OrdersOnly S = StopOrdersOnly M = MarketOrdersOnly
     *
     * @return the value as it was sent
     */
    public char typeOfCancellationRaw() {
        return (char) (buffer.getByte(offset + TYPE_OF_CANCELLATION_OFFSET) & 0xFF);
    }

    /**
     * List of account types: ‘24’ for both House and Pro ‘12’ for both Customer and House
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView accountTypeFilter() {
        return accountTypeFilterView.wrap(buffer, offset + ACCOUNT_TYPE_FILTER_OFFSET);
    }

    /**
     * List of account types: ‘24’ for both House and Pro ‘12’ for both Customer and House
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long accountTypeFilterRaw() {
        return Codec.getLongBE(buffer, offset + ACCOUNT_TYPE_FILTER_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("userTimestampLocalHhmmss=");
        Codec.appendText(builder, buffer, offset + USER_TIMESTAMP_LOCAL_HHMMSS_OFFSET, 6);
        builder.append(", traderId=").append(traderId());
        builder.append(", userSequenceId=");
        Codec.appendText(builder, buffer, offset + USER_SEQUENCE_ID_OFFSET, 8);
        builder.append(", groupFilter=").append(groupFilter());
        builder.append(", instrumentFilter=").append(instrumentFilter());
        TypeOfCancellation typeOfCancellation = typeOfCancellation();
        if (typeOfCancellation == null) {
            builder.append(", typeOfCancellation=").append(typeOfCancellationRaw());
        }
        else {
            builder.append(", typeOfCancellation=").append(typeOfCancellation.name());
        }
        builder.append(", accountTypeFilter=").append(accountTypeFilter());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
