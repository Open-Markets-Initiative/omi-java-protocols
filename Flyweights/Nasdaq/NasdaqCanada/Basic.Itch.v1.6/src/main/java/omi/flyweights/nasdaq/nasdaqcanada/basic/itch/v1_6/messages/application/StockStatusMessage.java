package omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.messages.application;

import omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.enums.Market;
import omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.enums.SystemStatus;
import omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.types.Codec;
import omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.types.Flyweight;
import omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.types.Message;
import omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.types.TextView;

/**
 * Represents the StockStatusMessage message from the Basic protocol.
 *
 * <p>
 * Indicates the current trading status of a stock.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class StockStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Stock Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 20;

    /**
     * Where {@link #timeStamp()} starts, from the message's start.
     */
    public static final int TIME_STAMP_OFFSET = 0;

    /**
     * Where {@link #stockSymbol()} starts, from the message's start.
     */
    public static final int STOCK_SYMBOL_OFFSET = 8;

    /**
     * Where {@link #market()} starts, from the message's start.
     */
    public static final int MARKET_OFFSET = 18;

    /**
     * Where {@link #systemStatus()} starts, from the message's start.
     */
    public static final int SYSTEM_STATUS_OFFSET = 19;

    private final TextView stockSymbolView = new TextView(10, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public StockStatusMessage() {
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
     * Denotes the Nasdaq Canada trading book that generated the message.
     *
     * @return the value, or null when the protocol declares none for {@link #marketRaw()}
     */
    public Market market() {
        return Market.get(marketRaw());
    }

    /**
     * Denotes the Nasdaq Canada trading book that generated the message.
     *
     * @return the value as it was sent
     */
    public char marketRaw() {
        return (char) (buffer.getByte(offset + MARKET_OFFSET) & 0xFF);
    }

    /**
     * Denotes whether the trading state of the Canada trading books is currently halted.
     *
     * @return the value, or null when the protocol declares none for {@link #systemStatusRaw()}
     */
    public SystemStatus systemStatus() {
        return SystemStatus.get(systemStatusRaw());
    }

    /**
     * Denotes whether the trading state of the Canada trading books is currently halted.
     *
     * @return the value as it was sent
     */
    public char systemStatusRaw() {
        return (char) (buffer.getByte(offset + SYSTEM_STATUS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeStamp=").append(Long.toUnsignedString(timeStamp()));
        builder.append(", stockSymbol=").append(stockSymbol());
        Market market = market();
        if (market == null) {
            builder.append(", market=").append(marketRaw());
        }
        else {
            builder.append(", market=").append(market.name());
        }
        SystemStatus systemStatus = systemStatus();
        if (systemStatus == null) {
            builder.append(", systemStatus=").append(systemStatusRaw());
        }
        else {
            builder.append(", systemStatus=").append(systemStatus.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
