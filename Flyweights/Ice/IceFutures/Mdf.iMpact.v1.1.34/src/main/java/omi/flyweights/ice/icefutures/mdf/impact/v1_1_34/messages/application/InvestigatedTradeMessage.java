package omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.messages.application;

import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.enums.InvestigationStatus;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.enums.OffMarketTradeIndicator;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.types.Codec;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.types.Flyweight;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.types.Message;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.types.TextView;

/**
 * Represents the InvestigatedTradeMessage message from the Mdf protocol.
 *
 * <p>
 * This message is sent when a trade is put under investigation or the investigation is completed. Client can use the market ID and order ID to find and flag the original trade if needed.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class InvestigatedTradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Investigated Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 37;

    /**
     * Where {@link #marketId()} starts, from the message's start.
     */
    public static final int MARKET_ID_OFFSET = 0;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 4;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 12;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 20;

    /**
     * Where {@link #offMarketTradeIndicator()} starts, from the message's start.
     */
    public static final int OFF_MARKET_TRADE_INDICATOR_OFFSET = 24;

    /**
     * Where {@link #messageDateTime()} starts, from the message's start.
     */
    public static final int MESSAGE_DATE_TIME_OFFSET = 25;

    /**
     * Where {@link #investigationStatus()} starts, from the message's start.
     */
    public static final int INVESTIGATION_STATUS_OFFSET = 33;

    /**
     * Where {@link #offMarketTradeType()} starts, from the message's start.
     */
    public static final int OFF_MARKET_TRADE_TYPE_OFFSET = 34;

    private final TextView offMarketTradeTypeView = new TextView(3, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public InvestigatedTradeMessage() {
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
     * Market Id
     *
     * @return the value
     */
    public int marketId() {
        return Codec.getIntBE(buffer, offset + MARKET_ID_OFFSET);
    }

    /**
     * Unique identifier of the trade message, unique per market.
     *
     * @return the value
     */
    public long tradeId() {
        return Codec.getLongBE(buffer, offset + TRADE_ID_OFFSET);
    }

    /**
     * DealPriceDenominator for the market should be applied to get the real price.
     *
     * @return the value
     */
    public long price() {
        return Codec.getLongBE(buffer, offset + PRICE_OFFSET);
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
     * Legacy field that supports all single character trade types on ICE. The new 3-character “OffMarketTradeType” field replaces this field. In the future (no earlier than 2015), ICE anticipates the introduction of 3 character trade types that will only be available in the new field. Trade types that are longer than a single character will be represented with “#” in this field.
     *
     * @return the value, or null when the protocol declares none for {@link #offMarketTradeIndicatorRaw()}
     */
    public OffMarketTradeIndicator offMarketTradeIndicator() {
        return OffMarketTradeIndicator.get(offMarketTradeIndicatorRaw());
    }

    /**
     * Legacy field that supports all single character trade types on ICE. The new 3-character “OffMarketTradeType” field replaces this field. In the future (no earlier than 2015), ICE anticipates the introduction of 3 character trade types that will only be available in the new field. Trade types that are longer than a single character will be represented with “#” in this field.
     *
     * @return the value as it was sent
     */
    public char offMarketTradeIndicatorRaw() {
        return (char) (buffer.getByte(offset + OFF_MARKET_TRADE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Date time the trade was investigated
     *
     * @return the value
     */
    public long messageDateTime() {
        return Codec.getLongBE(buffer, offset + MESSAGE_DATE_TIME_OFFSET);
    }

    /**
     * ‘1’ – Under Investigation, ‘2’ – Investigation Completed
     *
     * @return the value, or null when the protocol declares none for {@link #investigationStatusRaw()}
     */
    public InvestigationStatus investigationStatus() {
        return InvestigationStatus.get(investigationStatusRaw());
    }

    /**
     * ‘1’ – Under Investigation, ‘2’ – Investigation Completed
     *
     * @return the value as it was sent
     */
    public char investigationStatusRaw() {
        return (char) (buffer.getByte(offset + INVESTIGATION_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Only for off market trade. The first character is ‘ ‘ when it is a regular trade. One or two null characters (‘\0’) will be appended to the end of this field when applicable.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView offMarketTradeType() {
        return offMarketTradeTypeView.wrap(buffer, offset + OFF_MARKET_TRADE_TYPE_OFFSET);
    }

    /**
     * Only for off market trade. The first character is ‘ ‘ when it is a regular trade. One or two null characters (‘\0’) will be appended to the end of this field when applicable.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long offMarketTradeTypeRaw() {
        return Codec.getUnsigned3BE(buffer, offset + OFF_MARKET_TRADE_TYPE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("marketId=").append(marketId());
        builder.append(", tradeId=").append(tradeId());
        builder.append(", price=").append(price());
        builder.append(", quantity=").append(quantity());
        OffMarketTradeIndicator offMarketTradeIndicator = offMarketTradeIndicator();
        if (offMarketTradeIndicator == null) {
            builder.append(", offMarketTradeIndicator=").append(offMarketTradeIndicatorRaw());
        }
        else {
            builder.append(", offMarketTradeIndicator=").append(offMarketTradeIndicator.name());
        }
        builder.append(", messageDateTime=").append(messageDateTime());
        InvestigationStatus investigationStatus = investigationStatus();
        if (investigationStatus == null) {
            builder.append(", investigationStatus=").append(investigationStatusRaw());
        }
        else {
            builder.append(", investigationStatus=").append(investigationStatus.name());
        }
        builder.append(", offMarketTradeType=").append(offMarketTradeType());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
