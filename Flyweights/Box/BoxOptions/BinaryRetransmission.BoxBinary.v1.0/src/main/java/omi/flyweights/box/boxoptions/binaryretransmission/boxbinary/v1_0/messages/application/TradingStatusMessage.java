package omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application;

import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.enums.CurrentTradingSession;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.enums.OpeningType;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.enums.QuotingWidthType;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.enums.Status;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Codec;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Flyweight;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Message;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.TextView;

/**
 * Represents the TradingStatusMessage message from the BinaryRetransmission protocol.
 *
 * <p>
 * The trading status of Options on a given Underlying.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradingStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trading Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 40;

    /**
     * Where {@link #group()} starts, from the message's start.
     */
    public static final int GROUP_OFFSET = 0;

    /**
     * Where {@link #uniqueGroupId()} starts, from the message's start.
     */
    public static final int UNIQUE_GROUP_ID_OFFSET = 2;

    /**
     * Where {@link #underlyingSymbol()} starts, from the message's start.
     */
    public static final int UNDERLYING_SYMBOL_OFFSET = 4;

    /**
     * Where {@link #status()} starts, from the message's start.
     */
    public static final int STATUS_OFFSET = 14;

    /**
     * Where {@link #openingType()} starts, from the message's start.
     */
    public static final int OPENING_TYPE_OFFSET = 15;

    /**
     * Where {@link #groupTradingEligibility()} starts, from the message's start.
     */
    public static final int GROUP_TRADING_ELIGIBILITY_OFFSET = 16;

    /**
     * Where {@link #currentTradingSession()} starts, from the message's start.
     */
    public static final int CURRENT_TRADING_SESSION_OFFSET = 17;

    /**
     * Where {@link #scheduledOpeningTime()} starts, from the message's start.
     */
    public static final int SCHEDULED_OPENING_TIME_OFFSET = 24;

    /**
     * Where {@link #quotingWidth()} starts, from the message's start.
     */
    public static final int QUOTING_WIDTH_OFFSET = 32;

    /**
     * The decimal places of {@link #quotingWidth()}: its raw integer is the value times ten to this power.
     */
    public static final int QUOTING_WIDTH_DECIMALS = 2;

    /**
     * Where {@link #quotingWidthType()} starts, from the message's start.
     */
    public static final int QUOTING_WIDTH_TYPE_OFFSET = 34;

    private final TextView groupView = new TextView(2, (byte) '0', true, false);

    private final TextView underlyingSymbolView = new TextView(10, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradingStatusMessage() {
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
     * Group identification within the Trading Slice
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView group() {
        return groupView.wrap(buffer, offset + GROUP_OFFSET);
    }

    /**
     * Group identification within the Trading Slice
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
     * System-wide unique identifier of an Option Group related to an Underlying
     *
     * @return the value
     */
    public int uniqueGroupId() {
        return Codec.getShortLE(buffer, offset + UNIQUE_GROUP_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Underlying symbol represented by the Root Symbol of the option
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingSymbol() {
        return underlyingSymbolView.wrap(buffer, offset + UNDERLYING_SYMBOL_OFFSET);
    }

    /**
     * Defines the Trading state of the Instrument (refer to Section 5.4 for status definitions)
     *
     * @return the value, or null when the protocol declares none for {@link #statusRaw()}
     */
    public Status status() {
        return Status.get(statusRaw());
    }

    /**
     * Defines the Trading state of the Instrument (refer to Section 5.4 for status definitions)
     *
     * @return the value as it was sent
     */
    public short statusRaw() {
        return (short) (buffer.getByte(offset + STATUS_OFFSET) & 0xFF);
    }

    /**
     * Opening Type
     *
     * @return the value, or null when the protocol declares none for {@link #openingTypeRaw()}
     */
    public OpeningType openingType() {
        return OpeningType.get(openingTypeRaw());
    }

    /**
     * Opening Type
     *
     * @return the value as it was sent
     */
    public short openingTypeRaw() {
        return (short) (buffer.getByte(offset + OPENING_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Group Trading Eligibility, Bit 0 first
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte groupTradingEligibility() {
        return buffer.getByte(offset + GROUP_TRADING_ELIGIBILITY_OFFSET);
    }

    /**
     * 1: Eligible for Regular Trading Hours (RTH)
     *
     * @return bit 0 of {@link #groupTradingEligibility()}
     */
    public boolean groupTradingEligibilityRth() {
        return (groupTradingEligibility() & 1L) != 0L;
    }

    /**
     * Future Use
     *
     * @return bits 1 through 7 of {@link #groupTradingEligibility()}
     */
    public int groupTradingEligibilityReserved() {
        return (int) ((groupTradingEligibility() >>> 1) & 0x7FL);
    }

    /**
     * Identifies the current trading session.
     *
     * @return the value, or null when the protocol declares none for {@link #currentTradingSessionRaw()}
     */
    public CurrentTradingSession currentTradingSession() {
        return CurrentTradingSession.get(currentTradingSessionRaw());
    }

    /**
     * Identifies the current trading session.
     *
     * @return the value as it was sent
     */
    public short currentTradingSessionRaw() {
        return (short) (buffer.getByte(offset + CURRENT_TRADING_SESSION_OFFSET) & 0xFF);
    }

    /**
     * Opening Time in Nanoseconds (if Opening Type is 1:Scheduled) otherwise will be zero-filled. Time is number of nano seconds from epoch 1/1/1970, 00:00:00 UTC.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long scheduledOpeningTime() {
        return Codec.getLongLE(buffer, offset + SCHEDULED_OPENING_TIME_OFFSET);
    }

    /**
     * Maximum Quote Width (in $) allowed for this Group.
     *
     * @return the raw integer, the value times ten to the power of QUOTING_WIDTH_DECIMALS
     */
    public int quotingWidth() {
        return Codec.getShortLE(buffer, offset + QUOTING_WIDTH_OFFSET) & 0xFFFF;
    }

    /**
     * Quoting Width Type
     *
     * @return the value, or null when the protocol declares none for {@link #quotingWidthTypeRaw()}
     */
    public QuotingWidthType quotingWidthType() {
        return QuotingWidthType.get(quotingWidthTypeRaw());
    }

    /**
     * Quoting Width Type
     *
     * @return the value as it was sent
     */
    public short quotingWidthTypeRaw() {
        return (short) (buffer.getByte(offset + QUOTING_WIDTH_TYPE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("group=").append(group());
        builder.append(", uniqueGroupId=").append(uniqueGroupId());
        builder.append(", underlyingSymbol=").append(underlyingSymbol());
        Status status = status();
        if (status == null) {
            builder.append(", status=").append(statusRaw());
        }
        else {
            builder.append(", status=").append(status.name());
        }
        OpeningType openingType = openingType();
        if (openingType == null) {
            builder.append(", openingType=").append(openingTypeRaw());
        }
        else {
            builder.append(", openingType=").append(openingType.name());
        }
        builder.append(", groupTradingEligibility=").append(groupTradingEligibility());
        CurrentTradingSession currentTradingSession = currentTradingSession();
        if (currentTradingSession == null) {
            builder.append(", currentTradingSession=").append(currentTradingSessionRaw());
        }
        else {
            builder.append(", currentTradingSession=").append(currentTradingSession.name());
        }
        builder.append(", scheduledOpeningTime=").append(scheduledOpeningTime());
        builder.append(", quotingWidth=").append(quotingWidth());
        QuotingWidthType quotingWidthType = quotingWidthType();
        if (quotingWidthType == null) {
            builder.append(", quotingWidthType=").append(quotingWidthTypeRaw());
        }
        else {
            builder.append(", quotingWidthType=").append(quotingWidthType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
