package omi.flyweights.gpw.wse.pricesandtrades.xdp.v6_8.messages.application;

import omi.flyweights.gpw.wse.pricesandtrades.xdp.v6_8.enums.InstrumentValuationPrice;
import omi.flyweights.gpw.wse.pricesandtrades.xdp.v6_8.enums.SystemId;
import omi.flyweights.gpw.wse.pricesandtrades.xdp.v6_8.enums.TickDirection;
import omi.flyweights.gpw.wse.pricesandtrades.xdp.v6_8.enums.TypeOfLastPrice;
import omi.flyweights.gpw.wse.pricesandtrades.xdp.v6_8.types.Codec;
import omi.flyweights.gpw.wse.pricesandtrades.xdp.v6_8.types.Flyweight;
import omi.flyweights.gpw.wse.pricesandtrades.xdp.v6_8.types.Message;

/**
 * Represents the AuctionSummaryMessage message from the PricesAndTrades protocol.
 *
 * <p>
 * An Auction Summary message summarizes an instrument's opening or auction trades
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AuctionSummaryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Auction Summary Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 48;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 0;

    /**
     * Where {@link #sourceTime()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_OFFSET = 4;

    /**
     * Where {@link #sourceSeqNum()} starts, from the message's start.
     */
    public static final int SOURCE_SEQ_NUM_OFFSET = 8;

    /**
     * Where {@link #firstPrice()} starts, from the message's start.
     */
    public static final int FIRST_PRICE_OFFSET = 12;

    /**
     * Where {@link #lastPrice()} starts, from the message's start.
     */
    public static final int LAST_PRICE_OFFSET = 16;

    /**
     * Where {@link #highestPrice()} starts, from the message's start.
     */
    public static final int HIGHEST_PRICE_OFFSET = 20;

    /**
     * Where {@link #lowestPrice()} starts, from the message's start.
     */
    public static final int LOWEST_PRICE_OFFSET = 24;

    /**
     * Where {@link #cumulativeQuantity()} starts, from the message's start.
     */
    public static final int CUMULATIVE_QUANTITY_OFFSET = 28;

    /**
     * Where {@link #variation()} starts, from the message's start.
     */
    public static final int VARIATION_OFFSET = 32;

    /**
     * Where {@link #systemId()} starts, from the message's start.
     */
    public static final int SYSTEM_ID_OFFSET = 36;

    /**
     * Where {@link #sourceTimeMicroSecs()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_MICRO_SECS_OFFSET = 40;

    /**
     * Where {@link #typeOfLastPrice()} starts, from the message's start.
     */
    public static final int TYPE_OF_LAST_PRICE_OFFSET = 42;

    /**
     * Where {@link #tickDirection()} starts, from the message's start.
     */
    public static final int TICK_DIRECTION_OFFSET = 44;

    /**
     * Where {@link #instrumentValuationPrice()} starts, from the message's start.
     */
    public static final int INSTRUMENT_VALUATION_PRICE_OFFSET = 45;

    /**
     * Where {@link #priceScaleCode()} starts, from the message's start.
     */
    public static final int PRICE_SCALE_CODE_OFFSET = 46;

    /**
     * Where {@link #variationScaleCode()} starts, from the message's start.
     */
    public static final int VARIATION_SCALE_CODE_OFFSET = 47;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AuctionSummaryMessage() {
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
     * UTP-MD proprietary identification of the instrument
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntBE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * This field specifies the Trade generation time
     *
     * @return the value
     */
    public long sourceTime() {
        return Codec.getIntBE(buffer, offset + SOURCE_TIME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * This field specifies the sequence number assigned by the source system to this message
     *
     * @return the value
     */
    public long sourceSeqNum() {
        return Codec.getIntBE(buffer, offset + SOURCE_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * First traded price for the current trading day (To be calculated with the PriceScaleCode)
     *
     * @return the value
     */
    public long firstPrice() {
        return Codec.getIntBE(buffer, offset + FIRST_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Most recent traded price for the current trading day (until the message is sent)
     *
     * @return the value
     */
    public long lastPrice() {
        return Codec.getIntBE(buffer, offset + LAST_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Highest Price traded during the day(To be calculated with the PriceScaleCode)
     *
     * @return the value
     */
    public long highestPrice() {
        return Codec.getIntBE(buffer, offset + HIGHEST_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Lowest Price traded during the day(To be calculated with the PriceScaleCode)
     *
     * @return the value
     */
    public long lowestPrice() {
        return Codec.getIntBE(buffer, offset + LOWEST_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Cumulative number of securities traded on UTP since the start of the current trading session Note: Value accumulated within the individual segments
     *
     * @return the value
     */
    public long cumulativeQuantity() {
        return Codec.getIntBE(buffer, offset + CUMULATIVE_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Percentage variation of the last trade price against the previous day's reference price for the instrument (signed) concerned, ie the last known price or the last price indication (variation price).(To be calculated with the VariationScaleCode)
     *
     * @return the value
     */
    public int variation() {
        return Codec.getIntBE(buffer, offset + VARIATION_OFFSET);
    }

    /**
     * The ID of the originating Exchange/System of the message
     *
     * @return the value, or null when the protocol declares none for {@link #systemIdRaw()}
     */
    public SystemId systemId() {
        return SystemId.get(systemIdRaw());
    }

    /**
     * The ID of the originating Exchange/System of the message
     *
     * @return the value as it was sent
     */
    public long systemIdRaw() {
        return Codec.getIntBE(buffer, offset + SYSTEM_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of micro seconds
     *
     * @return the value
     */
    public int sourceTimeMicroSecs() {
        return Codec.getShortBE(buffer, offset + SOURCE_TIME_MICRO_SECS_OFFSET) & 0xFFFF;
    }

    /**
     * Indicates the message trade type
     *
     * @return the value, or null when the protocol declares none for {@link #typeOfLastPriceRaw()}
     */
    public TypeOfLastPrice typeOfLastPrice() {
        return TypeOfLastPrice.get(typeOfLastPriceRaw());
    }

    /**
     * Indicates the message trade type
     *
     * @return the value as it was sent
     */
    public int typeOfLastPriceRaw() {
        return Codec.getShortBE(buffer, offset + TYPE_OF_LAST_PRICE_OFFSET) & 0xFFFF;
    }

    /**
     * Symbol of the variation of the price versus the previous (traded or reference) price
     *
     * @return the value, or null when the protocol declares none for {@link #tickDirectionRaw()}
     */
    public TickDirection tickDirection() {
        return TickDirection.get(tickDirectionRaw());
    }

    /**
     * Symbol of the variation of the price versus the previous (traded or reference) price
     *
     * @return the value as it was sent
     */
    public char tickDirectionRaw() {
        return (char) (buffer.getByte(offset + TICK_DIRECTION_OFFSET) & 0xFF);
    }

    /**
     * Indicates whether the data item "last price" is a valuation price following a valuation trade
     *
     * @return the value, or null when the protocol declares none for {@link #instrumentValuationPriceRaw()}
     */
    public InstrumentValuationPrice instrumentValuationPrice() {
        return InstrumentValuationPrice.get(instrumentValuationPriceRaw());
    }

    /**
     * Indicates whether the data item "last price" is a valuation price following a valuation trade
     *
     * @return the value as it was sent
     */
    public char instrumentValuationPriceRaw() {
        return (char) (buffer.getByte(offset + INSTRUMENT_VALUATION_PRICE_OFFSET) & 0xFF);
    }

    /**
     * Applicable to all prices in the message except for the field "Price"
     *
     * @return the value
     */
    public short priceScaleCode() {
        return (short) (buffer.getByte(offset + PRICE_SCALE_CODE_OFFSET) & 0xFF);
    }

    /**
     * To be combined with VariationLastPrice
     *
     * @return the value
     */
    public short variationScaleCode() {
        return (short) (buffer.getByte(offset + VARIATION_SCALE_CODE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbolIndex=").append(symbolIndex());
        builder.append(", sourceTime=").append(sourceTime());
        builder.append(", sourceSeqNum=").append(sourceSeqNum());
        builder.append(", firstPrice=").append(firstPrice());
        builder.append(", lastPrice=").append(lastPrice());
        builder.append(", highestPrice=").append(highestPrice());
        builder.append(", lowestPrice=").append(lowestPrice());
        builder.append(", cumulativeQuantity=").append(cumulativeQuantity());
        builder.append(", variation=").append(variation());
        SystemId systemId = systemId();
        if (systemId == null) {
            builder.append(", systemId=").append(systemIdRaw());
        }
        else {
            builder.append(", systemId=").append(systemId.name());
        }
        builder.append(", sourceTimeMicroSecs=").append(sourceTimeMicroSecs());
        TypeOfLastPrice typeOfLastPrice = typeOfLastPrice();
        if (typeOfLastPrice == null) {
            builder.append(", typeOfLastPrice=").append(typeOfLastPriceRaw());
        }
        else {
            builder.append(", typeOfLastPrice=").append(typeOfLastPrice.name());
        }
        TickDirection tickDirection = tickDirection();
        if (tickDirection == null) {
            builder.append(", tickDirection=").append(tickDirectionRaw());
        }
        else {
            builder.append(", tickDirection=").append(tickDirection.name());
        }
        InstrumentValuationPrice instrumentValuationPrice = instrumentValuationPrice();
        if (instrumentValuationPrice == null) {
            builder.append(", instrumentValuationPrice=").append(instrumentValuationPriceRaw());
        }
        else {
            builder.append(", instrumentValuationPrice=").append(instrumentValuationPrice.name());
        }
        builder.append(", priceScaleCode=").append(priceScaleCode());
        builder.append(", variationScaleCode=").append(variationScaleCode());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
