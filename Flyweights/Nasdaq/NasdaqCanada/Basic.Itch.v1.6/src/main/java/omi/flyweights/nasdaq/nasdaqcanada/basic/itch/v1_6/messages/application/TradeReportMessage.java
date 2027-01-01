package omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.messages.application;

import omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.enums.OriginatingMarketCenterIdentifier;
import omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.enums.SaleConditionModifierLevel;
import omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.enums.SalesConditionModifierLevel2;
import omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.enums.SalesConditionModifierLevel3;
import omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.enums.SalesConditionModifierLevel4;
import omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.types.Codec;
import omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.types.Flyweight;
import omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.types.Message;
import omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.types.TextView;

/**
 * Represents the TradeReportMessage message from the Basic protocol.
 *
 * <p>
 * Relays all transactions available from or reported by the three Nasdaq Canada Trading Books for the current business day.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeReportMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Report Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 53;

    /**
     * Where {@link #timeStamp()} starts, from the message's start.
     */
    public static final int TIME_STAMP_OFFSET = 0;

    /**
     * Where {@link #originatingMarketCenterIdentifier()} starts, from the message's start.
     */
    public static final int ORIGINATING_MARKET_CENTER_IDENTIFIER_OFFSET = 8;

    /**
     * Where {@link #stockSymbol()} starts, from the message's start.
     */
    public static final int STOCK_SYMBOL_OFFSET = 9;

    /**
     * Where {@link #tradeNumber()} starts, from the message's start.
     */
    public static final int TRADE_NUMBER_OFFSET = 19;

    /**
     * Where {@link #tradePrice()} starts, from the message's start.
     */
    public static final int TRADE_PRICE_OFFSET = 23;

    /**
     * The decimal places of {@link #tradePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int TRADE_PRICE_DECIMALS = 8;

    /**
     * Where {@link #tradeSize()} starts, from the message's start.
     */
    public static final int TRADE_SIZE_OFFSET = 31;

    /**
     * Where {@link #broker()} starts, from the message's start.
     */
    public static final int BROKER_OFFSET = 35;

    /**
     * Where {@link #contraBroker()} starts, from the message's start.
     */
    public static final int CONTRA_BROKER_OFFSET = 38;

    /**
     * Where {@link #saleConditionModifierLevel()} starts, from the message's start.
     */
    public static final int SALE_CONDITION_MODIFIER_LEVEL_OFFSET = 41;

    /**
     * Where {@link #salesConditionModifierLevel2()} starts, from the message's start.
     */
    public static final int SALES_CONDITION_MODIFIER_LEVEL_2_OFFSET = 42;

    /**
     * Where {@link #salesConditionModifierLevel3()} starts, from the message's start.
     */
    public static final int SALES_CONDITION_MODIFIER_LEVEL_3_OFFSET = 43;

    /**
     * Where {@link #salesConditionModifierLevel4()} starts, from the message's start.
     */
    public static final int SALES_CONDITION_MODIFIER_LEVEL_4_OFFSET = 44;

    /**
     * Where {@link #consolidatedTradeVolume()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_TRADE_VOLUME_OFFSET = 45;

    private final TextView stockSymbolView = new TextView(10, (byte) ' ', false, true);

    private final TextView brokerView = new TextView(3, (byte) ' ', false, true);

    private final TextView contraBrokerView = new TextView(3, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeReportMessage() {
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
     * Denotes the time stamp of the Nasdaq Canada trading book that generated the quote message.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long timeStamp() {
        return Codec.getLongBE(buffer, offset + TIME_STAMP_OFFSET);
    }

    /**
     * Denotes the Nasdaq Canada trading book that generated the trade message.
     *
     * @return the value, or null when the protocol declares none for {@link #originatingMarketCenterIdentifierRaw()}
     */
    public OriginatingMarketCenterIdentifier originatingMarketCenterIdentifier() {
        return OriginatingMarketCenterIdentifier.get(originatingMarketCenterIdentifierRaw());
    }

    /**
     * Denotes the Nasdaq Canada trading book that generated the trade message.
     *
     * @return the value as it was sent
     */
    public char originatingMarketCenterIdentifierRaw() {
        return (char) (buffer.getByte(offset + ORIGINATING_MARKET_CENTER_IDENTIFIER_OFFSET) & 0xFF);
    }

    /**
     * Denotes the Nasdaq Canada stock identifier for which the QBBO quotation message is being generated.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView stockSymbol() {
        return stockSymbolView.wrap(buffer, offset + STOCK_SYMBOL_OFFSET);
    }

    /**
     * Indicates the source's internal number associated with the given trade transaction.
     *
     * @return the value
     */
    public long tradeNumber() {
        return Codec.getIntBE(buffer, offset + TRADE_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The price associated with the trade transaction being reported.
     *
     * @return the raw integer, the value times ten to the power of TRADE_PRICE_DECIMALS
     */
    public long tradePrice() {
        return Codec.getLongBE(buffer, offset + TRADE_PRICE_OFFSET);
    }

    /**
     * Indicates the reported number of shares on the trade transaction.
     *
     * @return the value
     */
    public long tradeSize() {
        return Codec.getIntBE(buffer, offset + TRADE_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The three digit numeric Broker Number of the buyer, or 001 for anonymous.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView broker() {
        return brokerView.wrap(buffer, offset + BROKER_OFFSET);
    }

    /**
     * The three digit numeric Broker Number of the buyer, or 001 for anonymous.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long brokerRaw() {
        return Codec.getUnsigned3BE(buffer, offset + BROKER_OFFSET);
    }

    /**
     * The three digit numeric Broker Number of the seller, or 001 for anonymous.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView contraBroker() {
        return contraBrokerView.wrap(buffer, offset + CONTRA_BROKER_OFFSET);
    }

    /**
     * The three digit numeric Broker Number of the seller, or 001 for anonymous.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long contraBrokerRaw() {
        return Codec.getUnsigned3BE(buffer, offset + CONTRA_BROKER_OFFSET);
    }

    /**
     * Used for Trade Attribute Information
     *
     * @return the value, or null when the protocol declares none for {@link #saleConditionModifierLevelRaw()}
     */
    public SaleConditionModifierLevel saleConditionModifierLevel() {
        return SaleConditionModifierLevel.get(saleConditionModifierLevelRaw());
    }

    /**
     * Used for Trade Attribute Information
     *
     * @return the value as it was sent
     */
    public char saleConditionModifierLevelRaw() {
        return (char) (buffer.getByte(offset + SALE_CONDITION_MODIFIER_LEVEL_OFFSET) & 0xFF);
    }

    /**
     * Used for Cross Type Information
     *
     * @return the value, or null when the protocol declares none for {@link #salesConditionModifierLevel2Raw()}
     */
    public SalesConditionModifierLevel2 salesConditionModifierLevel2() {
        return SalesConditionModifierLevel2.get(salesConditionModifierLevel2Raw());
    }

    /**
     * Used for Cross Type Information
     *
     * @return the value as it was sent
     */
    public char salesConditionModifierLevel2Raw() {
        return (char) (buffer.getByte(offset + SALES_CONDITION_MODIFIER_LEVEL_2_OFFSET) & 0xFF);
    }

    /**
     * Used for Settlement Terms Information
     *
     * @return the value, or null when the protocol declares none for {@link #salesConditionModifierLevel3Raw()}
     */
    public SalesConditionModifierLevel3 salesConditionModifierLevel3() {
        return SalesConditionModifierLevel3.get(salesConditionModifierLevel3Raw());
    }

    /**
     * Used for Settlement Terms Information
     *
     * @return the value as it was sent
     */
    public char salesConditionModifierLevel3Raw() {
        return (char) (buffer.getByte(offset + SALES_CONDITION_MODIFIER_LEVEL_3_OFFSET) & 0xFF);
    }

    /**
     * Used for Board Lot Eligibility Information
     *
     * @return the value, or null when the protocol declares none for {@link #salesConditionModifierLevel4Raw()}
     */
    public SalesConditionModifierLevel4 salesConditionModifierLevel4() {
        return SalesConditionModifierLevel4.get(salesConditionModifierLevel4Raw());
    }

    /**
     * Used for Board Lot Eligibility Information
     *
     * @return the value as it was sent
     */
    public char salesConditionModifierLevel4Raw() {
        return (char) (buffer.getByte(offset + SALES_CONDITION_MODIFIER_LEVEL_4_OFFSET) & 0xFF);
    }

    /**
     * Reflects the volume for the Stock Symbol as reported by each exchange at the time that the trade message was generated.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long consolidatedTradeVolume() {
        return Codec.getLongBE(buffer, offset + CONSOLIDATED_TRADE_VOLUME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeStamp=").append(Long.toUnsignedString(timeStamp()));
        OriginatingMarketCenterIdentifier originatingMarketCenterIdentifier = originatingMarketCenterIdentifier();
        if (originatingMarketCenterIdentifier == null) {
            builder.append(", originatingMarketCenterIdentifier=").append(originatingMarketCenterIdentifierRaw());
        }
        else {
            builder.append(", originatingMarketCenterIdentifier=").append(originatingMarketCenterIdentifier.name());
        }
        builder.append(", stockSymbol=").append(stockSymbol());
        builder.append(", tradeNumber=").append(tradeNumber());
        builder.append(", tradePrice=").append(Long.toUnsignedString(tradePrice()));
        builder.append(", tradeSize=").append(tradeSize());
        builder.append(", broker=").append(broker());
        builder.append(", contraBroker=").append(contraBroker());
        SaleConditionModifierLevel saleConditionModifierLevel = saleConditionModifierLevel();
        if (saleConditionModifierLevel == null) {
            builder.append(", saleConditionModifierLevel=").append(saleConditionModifierLevelRaw());
        }
        else {
            builder.append(", saleConditionModifierLevel=").append(saleConditionModifierLevel.name());
        }
        SalesConditionModifierLevel2 salesConditionModifierLevel2 = salesConditionModifierLevel2();
        if (salesConditionModifierLevel2 == null) {
            builder.append(", salesConditionModifierLevel2=").append(salesConditionModifierLevel2Raw());
        }
        else {
            builder.append(", salesConditionModifierLevel2=").append(salesConditionModifierLevel2.name());
        }
        SalesConditionModifierLevel3 salesConditionModifierLevel3 = salesConditionModifierLevel3();
        if (salesConditionModifierLevel3 == null) {
            builder.append(", salesConditionModifierLevel3=").append(salesConditionModifierLevel3Raw());
        }
        else {
            builder.append(", salesConditionModifierLevel3=").append(salesConditionModifierLevel3.name());
        }
        SalesConditionModifierLevel4 salesConditionModifierLevel4 = salesConditionModifierLevel4();
        if (salesConditionModifierLevel4 == null) {
            builder.append(", salesConditionModifierLevel4=").append(salesConditionModifierLevel4Raw());
        }
        else {
            builder.append(", salesConditionModifierLevel4=").append(salesConditionModifierLevel4.name());
        }
        builder.append(", consolidatedTradeVolume=").append(Long.toUnsignedString(consolidatedTradeVolume()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
