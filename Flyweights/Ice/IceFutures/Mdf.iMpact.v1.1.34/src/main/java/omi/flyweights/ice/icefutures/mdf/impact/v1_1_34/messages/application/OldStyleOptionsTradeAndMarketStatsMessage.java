package omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.messages.application;

import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.enums.EventCode;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.enums.OldStyleOffMarketTradeType;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.enums.OldStyleOptionType;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.types.Codec;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.types.Flyweight;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.types.Message;

/**
 * Represents the OldStyleOptionsTradeAndMarketStatsMessage message from the Mdf protocol.
 *
 * <p>
 * Old style options markets are not pre-defined and do not have their own market IDs. Deals and market statistics for old style options will be sent out via this message type. These messages can be ignored if clients are not interested in old style options. Currently it is only used for OTC options (except Henry Hub).
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OldStyleOptionsTradeAndMarketStatsMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Old Style Options Trade And Market Stats Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 83;

    /**
     * Where {@link #oldStyleUnderlyingMarketId()} starts, from the message's start.
     */
    public static final int OLD_STYLE_UNDERLYING_MARKET_ID_OFFSET = 0;

    /**
     * Where {@link #oldStyleTradeId()} starts, from the message's start.
     */
    public static final int OLD_STYLE_TRADE_ID_OFFSET = 4;

    /**
     * Where {@link #oldStylePrice()} starts, from the message's start.
     */
    public static final int OLD_STYLE_PRICE_OFFSET = 12;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 20;

    /**
     * Where {@link #oldStyleOffMarketTradeType()} starts, from the message's start.
     */
    public static final int OLD_STYLE_OFF_MARKET_TRADE_TYPE_OFFSET = 24;

    /**
     * Where {@link #transactDateTime()} starts, from the message's start.
     */
    public static final int TRANSACT_DATE_TIME_OFFSET = 25;

    /**
     * Where {@link #oldStyleOptionType()} starts, from the message's start.
     */
    public static final int OLD_STYLE_OPTION_TYPE_OFFSET = 33;

    /**
     * Where {@link #oldStyleStrikePrice()} starts, from the message's start.
     */
    public static final int OLD_STYLE_STRIKE_PRICE_OFFSET = 34;

    /**
     * Where {@link #eventCode()} starts, from the message's start.
     */
    public static final int EVENT_CODE_OFFSET = 42;

    /**
     * Where {@link #totalVolume()} starts, from the message's start.
     */
    public static final int TOTAL_VOLUME_OFFSET = 43;

    /**
     * Where {@link #oldStyleBlockVolume()} starts, from the message's start.
     */
    public static final int OLD_STYLE_BLOCK_VOLUME_OFFSET = 47;

    /**
     * Where {@link #oldStyleEfsVolume()} starts, from the message's start.
     */
    public static final int OLD_STYLE_EFS_VOLUME_OFFSET = 51;

    /**
     * Where {@link #oldStyleEfpVolume()} starts, from the message's start.
     */
    public static final int OLD_STYLE_EFP_VOLUME_OFFSET = 55;

    /**
     * Where {@link #oldStyleHigh()} starts, from the message's start.
     */
    public static final int OLD_STYLE_HIGH_OFFSET = 59;

    /**
     * Where {@link #oldStyleLow()} starts, from the message's start.
     */
    public static final int OLD_STYLE_LOW_OFFSET = 67;

    /**
     * Where {@link #oldStyleVwap()} starts, from the message's start.
     */
    public static final int OLD_STYLE_VWAP_OFFSET = 75;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OldStyleOptionsTradeAndMarketStatsMessage() {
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
     * The underlying market ID of this options market
     *
     * @return the value
     */
    public int oldStyleUnderlyingMarketId() {
        return Codec.getIntBE(buffer, offset + OLD_STYLE_UNDERLYING_MARKET_ID_OFFSET);
    }

    /**
     * Old Style Trade Id
     *
     * @return the value
     */
    public long oldStyleTradeId() {
        return Codec.getLongBE(buffer, offset + OLD_STYLE_TRADE_ID_OFFSET);
    }

    /**
     * NumDecimalsOptionsPrice from the underlying market should be applied to get the real price.
     *
     * @return the value
     */
    public long oldStylePrice() {
        return Codec.getLongBE(buffer, offset + OLD_STYLE_PRICE_OFFSET);
    }

    /**
     * Quantity
     *
     * @return the value
     */
    public int quantity() {
        return Codec.getIntBE(buffer, offset + QUANTITY_OFFSET);
    }

    /**
     * Only for off market trade. The value is ‘ ‘ when it is a regular trade. See Appendix B for the codes and descriptions.
     *
     * @return the value, or null when the protocol declares none for {@link #oldStyleOffMarketTradeTypeRaw()}
     */
    public OldStyleOffMarketTradeType oldStyleOffMarketTradeType() {
        return OldStyleOffMarketTradeType.get(oldStyleOffMarketTradeTypeRaw());
    }

    /**
     * Only for off market trade. The value is ‘ ‘ when it is a regular trade. See Appendix B for the codes and descriptions.
     *
     * @return the value as it was sent
     */
    public char oldStyleOffMarketTradeTypeRaw() {
        return (char) (buffer.getByte(offset + OLD_STYLE_OFF_MARKET_TRADE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Deal date time
     *
     * @return the value
     */
    public long transactDateTime() {
        return Codec.getLongBE(buffer, offset + TRANSACT_DATE_TIME_OFFSET);
    }

    /**
     * ‘1’ – Call, ‘2’ – Put
     *
     * @return the value, or null when the protocol declares none for {@link #oldStyleOptionTypeRaw()}
     */
    public OldStyleOptionType oldStyleOptionType() {
        return OldStyleOptionType.get(oldStyleOptionTypeRaw());
    }

    /**
     * ‘1’ – Call, ‘2’ – Put
     *
     * @return the value as it was sent
     */
    public char oldStyleOptionTypeRaw() {
        return (char) (buffer.getByte(offset + OLD_STYLE_OPTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * NumDecimalsStrikePrice from the underlying market should be applied to get the real strike price
     *
     * @return the value
     */
    public long oldStyleStrikePrice() {
        return Codec.getLongBE(buffer, offset + OLD_STYLE_STRIKE_PRICE_OFFSET);
    }

    /**
     * ‘0’ – Normal trade, ‘1’ – Cancelled trade, ‘2’ – Adjusted trade
     *
     * @return the value, or null when the protocol declares none for {@link #eventCodeRaw()}
     */
    public EventCode eventCode() {
        return EventCode.get(eventCodeRaw());
    }

    /**
     * ‘0’ – Normal trade, ‘1’ – Cancelled trade, ‘2’ – Adjusted trade
     *
     * @return the value as it was sent
     */
    public char eventCodeRaw() {
        return (char) (buffer.getByte(offset + EVENT_CODE_OFFSET) & 0xFF);
    }

    /**
     * N/A if set to -1
     *
     * @return the value
     */
    public int totalVolume() {
        return Codec.getIntBE(buffer, offset + TOTAL_VOLUME_OFFSET);
    }

    /**
     * N/A if set to -1
     *
     * @return the value
     */
    public int oldStyleBlockVolume() {
        return Codec.getIntBE(buffer, offset + OLD_STYLE_BLOCK_VOLUME_OFFSET);
    }

    /**
     * N/A if set to -1
     *
     * @return the value
     */
    public int oldStyleEfsVolume() {
        return Codec.getIntBE(buffer, offset + OLD_STYLE_EFS_VOLUME_OFFSET);
    }

    /**
     * N/A if set to -1
     *
     * @return the value
     */
    public int oldStyleEfpVolume() {
        return Codec.getIntBE(buffer, offset + OLD_STYLE_EFP_VOLUME_OFFSET);
    }

    /**
     * NumDecimalsOptionsPrice from the underlying market should be applied to get the real price. N/A if set to -1
     *
     * @return the value
     */
    public long oldStyleHigh() {
        return Codec.getLongBE(buffer, offset + OLD_STYLE_HIGH_OFFSET);
    }

    /**
     * NumDecimalsOptionsPrice from the underlying market should be applied to get the real price. N/A if set to -1
     *
     * @return the value
     */
    public long oldStyleLow() {
        return Codec.getLongBE(buffer, offset + OLD_STYLE_LOW_OFFSET);
    }

    /**
     * NumDecimalsOptionsPrice from the underlying market should be applied to get the real price. N/A if set to -1
     *
     * @return the value
     */
    public long oldStyleVwap() {
        return Codec.getLongBE(buffer, offset + OLD_STYLE_VWAP_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("oldStyleUnderlyingMarketId=").append(oldStyleUnderlyingMarketId());
        builder.append(", oldStyleTradeId=").append(oldStyleTradeId());
        builder.append(", oldStylePrice=").append(oldStylePrice());
        builder.append(", quantity=").append(quantity());
        OldStyleOffMarketTradeType oldStyleOffMarketTradeType = oldStyleOffMarketTradeType();
        if (oldStyleOffMarketTradeType == null) {
            builder.append(", oldStyleOffMarketTradeType=").append(oldStyleOffMarketTradeTypeRaw());
        }
        else {
            builder.append(", oldStyleOffMarketTradeType=").append(oldStyleOffMarketTradeType.name());
        }
        builder.append(", transactDateTime=").append(transactDateTime());
        OldStyleOptionType oldStyleOptionType = oldStyleOptionType();
        if (oldStyleOptionType == null) {
            builder.append(", oldStyleOptionType=").append(oldStyleOptionTypeRaw());
        }
        else {
            builder.append(", oldStyleOptionType=").append(oldStyleOptionType.name());
        }
        builder.append(", oldStyleStrikePrice=").append(oldStyleStrikePrice());
        EventCode eventCode = eventCode();
        if (eventCode == null) {
            builder.append(", eventCode=").append(eventCodeRaw());
        }
        else {
            builder.append(", eventCode=").append(eventCode.name());
        }
        builder.append(", totalVolume=").append(totalVolume());
        builder.append(", oldStyleBlockVolume=").append(oldStyleBlockVolume());
        builder.append(", oldStyleEfsVolume=").append(oldStyleEfsVolume());
        builder.append(", oldStyleEfpVolume=").append(oldStyleEfpVolume());
        builder.append(", oldStyleHigh=").append(oldStyleHigh());
        builder.append(", oldStyleLow=").append(oldStyleLow());
        builder.append(", oldStyleVwap=").append(oldStyleVwap());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
