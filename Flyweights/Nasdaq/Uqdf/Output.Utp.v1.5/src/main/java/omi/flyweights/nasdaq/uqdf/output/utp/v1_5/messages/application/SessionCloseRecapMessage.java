package omi.flyweights.nasdaq.uqdf.output.utp.v1_5.messages.application;

import omi.flyweights.nasdaq.uqdf.output.utp.v1_5.enums.MarketCenterOriginatorId;
import omi.flyweights.nasdaq.uqdf.output.utp.v1_5.enums.SpecialCondition;
import omi.flyweights.nasdaq.uqdf.output.utp.v1_5.enums.SubMarketCenterId;
import omi.flyweights.nasdaq.uqdf.output.utp.v1_5.groups.MarketCenterCloseRecapEntry;
import omi.flyweights.nasdaq.uqdf.output.utp.v1_5.groups.MarketCenterCloseRecapList;
import omi.flyweights.nasdaq.uqdf.output.utp.v1_5.types.Codec;
import omi.flyweights.nasdaq.uqdf.output.utp.v1_5.types.Flyweight;
import omi.flyweights.nasdaq.uqdf.output.utp.v1_5.types.Message;
import omi.flyweights.nasdaq.uqdf.output.utp.v1_5.types.TextView;

/**
 * Represents the SessionCloseRecapMessage message from the Output protocol.
 *
 * <p>
 * At the request of the market data community, the UTP SIP generates a Session Close Recap message that reflects the National BBO quotation information at the close of the normal market session
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SessionCloseRecapMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Session Close Recap Message";

    /**
     * The least length of the message in bytes, with no Market Center Close Recap entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 74;

    /**
     * Where {@link #marketCenterOriginatorId()} starts, from the message's start.
     */
    public static final int MARKET_CENTER_ORIGINATOR_ID_OFFSET = 0;

    /**
     * Where {@link #subMarketCenterId()} starts, from the message's start.
     */
    public static final int SUB_MARKET_CENTER_ID_OFFSET = 1;

    /**
     * Where {@link #sipTimestamp()} starts, from the message's start.
     */
    public static final int SIP_TIMESTAMP_OFFSET = 2;

    /**
     * Where {@link #participantTimestamp()} starts, from the message's start.
     */
    public static final int PARTICIPANT_TIMESTAMP_OFFSET = 10;

    /**
     * Where {@link #participantToken()} starts, from the message's start.
     */
    public static final int PARTICIPANT_TOKEN_OFFSET = 18;

    /**
     * Where {@link #symbolLong()} starts, from the message's start.
     */
    public static final int SYMBOL_LONG_OFFSET = 26;

    /**
     * Where {@link #nationalBestBidMarketCenter()} starts, from the message's start.
     */
    public static final int NATIONAL_BEST_BID_MARKET_CENTER_OFFSET = 37;

    /**
     * Where {@link #nationalBestBidPrice()} starts, from the message's start.
     */
    public static final int NATIONAL_BEST_BID_PRICE_OFFSET = 38;

    /**
     * The decimal places of {@link #nationalBestBidPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int NATIONAL_BEST_BID_PRICE_DECIMALS = 6;

    /**
     * Where {@link #nationalBestBidSize()} starts, from the message's start.
     */
    public static final int NATIONAL_BEST_BID_SIZE_OFFSET = 46;

    /**
     * Where {@link #nationalBestAskMarketCenter()} starts, from the message's start.
     */
    public static final int NATIONAL_BEST_ASK_MARKET_CENTER_OFFSET = 54;

    /**
     * Where {@link #nationalBestAskPrice()} starts, from the message's start.
     */
    public static final int NATIONAL_BEST_ASK_PRICE_OFFSET = 55;

    /**
     * The decimal places of {@link #nationalBestAskPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int NATIONAL_BEST_ASK_PRICE_DECIMALS = 6;

    /**
     * Where {@link #nationalBestAskSize()} starts, from the message's start.
     */
    public static final int NATIONAL_BEST_ASK_SIZE_OFFSET = 63;

    /**
     * Where {@link #specialCondition()} starts, from the message's start.
     */
    public static final int SPECIAL_CONDITION_OFFSET = 71;

    /**
     * Where {@link #numberOfMarketCenterAttachments()} starts, from the message's start.
     */
    public static final int NUMBER_OF_MARKET_CENTER_ATTACHMENTS_OFFSET = 72;

    /**
     * Where {@link #marketCenterCloseRecap()} starts, from the message's start.
     */
    public static final int MARKET_CENTER_CLOSE_RECAP_OFFSET = 74;

    private final TextView symbolLongView = new TextView(11, (byte) ' ', false, true);

    private final MarketCenterCloseRecapList marketCenterCloseRecapList = new MarketCenterCloseRecapList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SessionCloseRecapMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Market Center Close Recap entries as {@link #numberOfMarketCenterAttachments()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = MARKET_CENTER_CLOSE_RECAP_OFFSET + (long) numberOfMarketCenterAttachments() * MarketCenterCloseRecapEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Market Center Originator ID
     *
     * @return the value, or null when the protocol declares none for {@link #marketCenterOriginatorIdRaw()}
     */
    public MarketCenterOriginatorId marketCenterOriginatorId() {
        return MarketCenterOriginatorId.get(marketCenterOriginatorIdRaw());
    }

    /**
     * Market Center Originator ID
     *
     * @return the value as it was sent
     */
    public char marketCenterOriginatorIdRaw() {
        return (char) (buffer.getByte(offset + MARKET_CENTER_ORIGINATOR_ID_OFFSET) & 0xFF);
    }

    /**
     * Sub Market Center ID
     *
     * @return the value, or null when the protocol declares none for {@link #subMarketCenterIdRaw()}
     */
    public SubMarketCenterId subMarketCenterId() {
        return SubMarketCenterId.get(subMarketCenterIdRaw());
    }

    /**
     * Sub Market Center ID
     *
     * @return the value as it was sent
     */
    public char subMarketCenterIdRaw() {
        return (char) (buffer.getByte(offset + SUB_MARKET_CENTER_ID_OFFSET) & 0xFF);
    }

    /**
     * SIP Timestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sipTimestamp() {
        return Codec.getLongBE(buffer, offset + SIP_TIMESTAMP_OFFSET);
    }

    /**
     * Participant Timestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long participantTimestamp() {
        return Codec.getLongBE(buffer, offset + PARTICIPANT_TIMESTAMP_OFFSET);
    }

    /**
     * Participant Token
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long participantToken() {
        return Codec.getLongBE(buffer, offset + PARTICIPANT_TOKEN_OFFSET);
    }

    /**
     * Security Identifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbolLong() {
        return symbolLongView.wrap(buffer, offset + SYMBOL_LONG_OFFSET);
    }

    /**
     * National Best Bid Market Center
     *
     * @return the character
     */
    public char nationalBestBidMarketCenter() {
        return (char) (buffer.getByte(offset + NATIONAL_BEST_BID_MARKET_CENTER_OFFSET) & 0xFF);
    }

    /**
     * National Best Bid Price
     *
     * @return the raw integer, the value times ten to the power of NATIONAL_BEST_BID_PRICE_DECIMALS
     */
    public long nationalBestBidPrice() {
        return Codec.getLongBE(buffer, offset + NATIONAL_BEST_BID_PRICE_OFFSET);
    }

    /**
     * National Best Bid Size
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long nationalBestBidSize() {
        return Codec.getLongBE(buffer, offset + NATIONAL_BEST_BID_SIZE_OFFSET);
    }

    /**
     * National Best Ask Market Center
     *
     * @return the character
     */
    public char nationalBestAskMarketCenter() {
        return (char) (buffer.getByte(offset + NATIONAL_BEST_ASK_MARKET_CENTER_OFFSET) & 0xFF);
    }

    /**
     * National Best Ask Price
     *
     * @return the raw integer, the value times ten to the power of NATIONAL_BEST_ASK_PRICE_DECIMALS
     */
    public long nationalBestAskPrice() {
        return Codec.getLongBE(buffer, offset + NATIONAL_BEST_ASK_PRICE_OFFSET);
    }

    /**
     * National Best Ask Size
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long nationalBestAskSize() {
        return Codec.getLongBE(buffer, offset + NATIONAL_BEST_ASK_SIZE_OFFSET);
    }

    /**
     * Special Condition
     *
     * @return the value, or null when the protocol declares none for {@link #specialConditionRaw()}
     */
    public SpecialCondition specialCondition() {
        return SpecialCondition.get(specialConditionRaw());
    }

    /**
     * Special Condition
     *
     * @return the value as it was sent
     */
    public char specialConditionRaw() {
        return (char) (buffer.getByte(offset + SPECIAL_CONDITION_OFFSET) & 0xFF);
    }

    /**
     * Number of Market Center Attachments
     *
     * @return the value
     */
    public int numberOfMarketCenterAttachments() {
        return Codec.getShortBE(buffer, offset + NUMBER_OF_MARKET_CENTER_ATTACHMENTS_OFFSET) & 0xFFFF;
    }

    /**
     * At the request of the market data community, the UTP SIP generates a Session Close Recap message that reflects the National BBO quotation information at the close of the normal market session
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #numberOfMarketCenterAttachments()} counts
     */
    public MarketCenterCloseRecapList marketCenterCloseRecap() {
        return marketCenterCloseRecapList.wrap(buffer, offset + MARKET_CENTER_CLOSE_RECAP_OFFSET, numberOfMarketCenterAttachments());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        MarketCenterOriginatorId marketCenterOriginatorId = marketCenterOriginatorId();
        if (marketCenterOriginatorId == null) {
            builder.append("marketCenterOriginatorId=").append(marketCenterOriginatorIdRaw());
        }
        else {
            builder.append("marketCenterOriginatorId=").append(marketCenterOriginatorId.name());
        }
        SubMarketCenterId subMarketCenterId = subMarketCenterId();
        if (subMarketCenterId == null) {
            builder.append(", subMarketCenterId=").append(subMarketCenterIdRaw());
        }
        else {
            builder.append(", subMarketCenterId=").append(subMarketCenterId.name());
        }
        builder.append(", sipTimestamp=").append(sipTimestamp());
        builder.append(", participantTimestamp=").append(participantTimestamp());
        builder.append(", participantToken=").append(Long.toUnsignedString(participantToken()));
        builder.append(", symbolLong=").append(symbolLong());
        builder.append(", nationalBestBidMarketCenter=").append(nationalBestBidMarketCenter());
        builder.append(", nationalBestBidPrice=").append(Long.toUnsignedString(nationalBestBidPrice()));
        builder.append(", nationalBestBidSize=").append(Long.toUnsignedString(nationalBestBidSize()));
        builder.append(", nationalBestAskMarketCenter=").append(nationalBestAskMarketCenter());
        builder.append(", nationalBestAskPrice=").append(Long.toUnsignedString(nationalBestAskPrice()));
        builder.append(", nationalBestAskSize=").append(Long.toUnsignedString(nationalBestAskSize()));
        SpecialCondition specialCondition = specialCondition();
        if (specialCondition == null) {
            builder.append(", specialCondition=").append(specialConditionRaw());
        }
        else {
            builder.append(", specialCondition=").append(specialCondition.name());
        }
        builder.append(", numberOfMarketCenterAttachments=").append(numberOfMarketCenterAttachments());
        builder.append(", marketCenterCloseRecap=[");
        MarketCenterCloseRecapList entries = marketCenterCloseRecap();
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
