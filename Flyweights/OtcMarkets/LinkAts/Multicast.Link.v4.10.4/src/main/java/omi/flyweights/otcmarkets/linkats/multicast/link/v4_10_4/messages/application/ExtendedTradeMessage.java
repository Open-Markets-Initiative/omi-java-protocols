package omi.flyweights.otcmarkets.linkats.multicast.link.v4_10_4.messages.application;

import omi.flyweights.otcmarkets.linkats.multicast.link.v4_10_4.enums.TradeAction;
import omi.flyweights.otcmarkets.linkats.multicast.link.v4_10_4.types.Codec;
import omi.flyweights.otcmarkets.linkats.multicast.link.v4_10_4.types.Flyweight;
import omi.flyweights.otcmarkets.linkats.multicast.link.v4_10_4.types.Message;
import omi.flyweights.otcmarkets.linkats.multicast.link.v4_10_4.types.TextView;

/**
 * Represents the ExtendedTradeMessage message from the Multicast protocol.
 *
 * <p>
 * Extended Trade Channel message. Created for every trade that occurs on OTC Markets OTC Link ATS, OTC Link ECN, and OTC Link NQB platforms. Differs from Trade in that TradeID is 8 bytes, and TradeSize and TradePrice are 8 bytes with 8 decimal places assumed for fractional shares.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ExtendedTradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Extended Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 51;

    /**
     * Where {@link #channelSeqNum()} starts, from the message's start.
     */
    public static final int CHANNEL_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #tradeIdUnsignedInteger()} starts, from the message's start.
     */
    public static final int TRADE_ID_UNSIGNED_INTEGER_OFFSET = 4;

    /**
     * Where {@link #tradeAction()} starts, from the message's start.
     */
    public static final int TRADE_ACTION_OFFSET = 12;

    /**
     * Where {@link #tradeFlags()} starts, from the message's start.
     */
    public static final int TRADE_FLAGS_OFFSET = 13;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 14;

    /**
     * Where {@link #tradeStatus()} starts, from the message's start.
     */
    public static final int TRADE_STATUS_OFFSET = 18;

    /**
     * Where {@link #venue()} starts, from the message's start.
     */
    public static final int VENUE_OFFSET = 19;

    /**
     * Where {@link #deprecatedUtf()} starts, from the message's start.
     */
    public static final int DEPRECATED_UTF_OFFSET = 22;

    /**
     * Where {@link #extendedTradePrice()} starts, from the message's start.
     */
    public static final int EXTENDED_TRADE_PRICE_OFFSET = 27;

    /**
     * The decimal places of {@link #extendedTradePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int EXTENDED_TRADE_PRICE_DECIMALS = 8;

    /**
     * Where {@link #tradeSizeUnsignedInteger()} starts, from the message's start.
     */
    public static final int TRADE_SIZE_UNSIGNED_INTEGER_OFFSET = 35;

    /**
     * The decimal places of {@link #tradeSizeUnsignedInteger()}: its raw integer is the value times ten to this power.
     */
    public static final int TRADE_SIZE_UNSIGNED_INTEGER_DECIMALS = 8;

    /**
     * Where {@link #tradeTimeMilli()} starts, from the message's start.
     */
    public static final int TRADE_TIME_MILLI_OFFSET = 43;

    private final TextView venueView = new TextView(3, (byte) ' ', false, true);

    private final TextView deprecatedUtfView = new TextView(5, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ExtendedTradeMessage() {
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
     * Monotonically increasing message sequence number at the channel level.
     *
     * @return the value
     */
    public long channelSeqNum() {
        return Codec.getIntBE(buffer, offset + CHANNEL_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Unique Trade ID.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradeIdUnsignedInteger() {
        return Codec.getLongBE(buffer, offset + TRADE_ID_UNSIGNED_INTEGER_OFFSET);
    }

    /**
     * Trade action indicator.
     *
     * @return the value, or null when the protocol declares none for {@link #tradeActionRaw()}
     */
    public TradeAction tradeAction() {
        return TradeAction.get(tradeActionRaw());
    }

    /**
     * Trade action indicator.
     *
     * @return the value as it was sent
     */
    public short tradeActionRaw() {
        return (short) (buffer.getByte(offset + TRADE_ACTION_OFFSET) & 0xFF);
    }

    /**
     * Trade flags. See TradeFlag definition.
     *
     * @return the value
     */
    public short tradeFlags() {
        return (short) (buffer.getByte(offset + TRADE_FLAGS_OFFSET) & 0xFF);
    }

    /**
     * Unique security ID issued by OTC Markets.
     *
     * @return the value
     */
    public long securityId() {
        return Codec.getIntBE(buffer, offset + SECURITY_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Trade Status Information
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte tradeStatus() {
        return buffer.getByte(offset + TRADE_STATUS_OFFSET);
    }

    /**
     * Indicates irregular trade
     *
     * @return bit 0 of {@link #tradeStatus()}
     */
    public boolean tradeStatusIrregular() {
        return (tradeStatus() & 1L) != 0L;
    }

    /**
     * Reserved Trade Flag bits.
     *
     * @return bits 1 through 7 of {@link #tradeStatus()}
     */
    public int tradeStatusReserved() {
        return (int) ((tradeStatus() >>> 1) & 0x7FL);
    }

    /**
     * Executing venue. For the Trade Channel this is always ATS.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView venue() {
        return venueView.wrap(buffer, offset + VENUE_OFFSET);
    }

    /**
     * Executing venue. For the Trade Channel this is always ATS.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long venueRaw() {
        return Codec.getUnsigned3BE(buffer, offset + VENUE_OFFSET);
    }

    /**
     * Deprecated field. Spaces will be sent in message.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView deprecatedUtf() {
        return deprecatedUtfView.wrap(buffer, offset + DEPRECATED_UTF_OFFSET);
    }

    /**
     * Deprecated field. Spaces will be sent in message.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long deprecatedUtfRaw() {
        return Codec.getUnsigned5BE(buffer, offset + DEPRECATED_UTF_OFFSET);
    }

    /**
     * Trade price. Eight decimal places assumed.
     *
     * @return the raw integer, the value times ten to the power of EXTENDED_TRADE_PRICE_DECIMALS
     */
    public long extendedTradePrice() {
        return Codec.getLongBE(buffer, offset + EXTENDED_TRADE_PRICE_OFFSET);
    }

    /**
     * Number of shares. Eight decimal places assumed for fractional shares.
     *
     * @return the raw integer, the value times ten to the power of TRADE_SIZE_UNSIGNED_INTEGER_DECIMALS
     */
    public long tradeSizeUnsignedInteger() {
        return Codec.getLongBE(buffer, offset + TRADE_SIZE_UNSIGNED_INTEGER_OFFSET);
    }

    /**
     * Milliseconds from UTC epoch.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradeTimeMilli() {
        return Codec.getLongBE(buffer, offset + TRADE_TIME_MILLI_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("channelSeqNum=").append(channelSeqNum());
        builder.append(", tradeIdUnsignedInteger=").append(Long.toUnsignedString(tradeIdUnsignedInteger()));
        TradeAction tradeAction = tradeAction();
        if (tradeAction == null) {
            builder.append(", tradeAction=").append(tradeActionRaw());
        }
        else {
            builder.append(", tradeAction=").append(tradeAction.name());
        }
        builder.append(", tradeFlags=").append(tradeFlags());
        builder.append(", securityId=").append(securityId());
        builder.append(", tradeStatus=").append(tradeStatus());
        builder.append(", venue=").append(venue());
        builder.append(", deprecatedUtf=").append(deprecatedUtf());
        builder.append(", extendedTradePrice=").append(Long.toUnsignedString(extendedTradePrice()));
        builder.append(", tradeSizeUnsignedInteger=").append(Long.toUnsignedString(tradeSizeUnsignedInteger()));
        builder.append(", tradeTimeMilli=").append(Long.toUnsignedString(tradeTimeMilli()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
