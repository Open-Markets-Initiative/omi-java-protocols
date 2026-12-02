package omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_a.messages.application;

import omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_a.enums.PrimaryMarketCode;
import omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_a.enums.TestSecurityIndicator;
import omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_a.types.Codec;
import omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_a.types.Flyweight;
import omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_a.types.Message;
import omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_a.types.TextView;

/**
 * Represents the SymbolUpdateMessage message from the DepthOfMarket protocol.
 *
 * <p>
 * This is the message format that will be used to disseminate all security symbols traded on MIAX PEARL Equities for the current trading session. The Symbol ID sent in this message will be disseminated in Top of Market and Last Sale messages.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SymbolUpdateMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Symbol Update Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 41;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #symbolId()} starts, from the message's start.
     */
    public static final int SYMBOL_ID_OFFSET = 4;

    /**
     * Where {@link #tickerSymbol()} starts, from the message's start.
     */
    public static final int TICKER_SYMBOL_OFFSET = 8;

    /**
     * Where {@link #testSecurityIndicator()} starts, from the message's start.
     */
    public static final int TEST_SECURITY_INDICATOR_OFFSET = 20;

    /**
     * Where {@link #spare()} starts, from the message's start.
     */
    public static final int SPARE_OFFSET = 21;

    /**
     * Where {@link #lotSize()} starts, from the message's start.
     */
    public static final int LOT_SIZE_OFFSET = 22;

    /**
     * Where {@link #openingTime()} starts, from the message's start.
     */
    public static final int OPENING_TIME_OFFSET = 24;

    /**
     * Where {@link #closingTime()} starts, from the message's start.
     */
    public static final int CLOSING_TIME_OFFSET = 32;

    /**
     * Where {@link #primaryMarketCode()} starts, from the message's start.
     */
    public static final int PRIMARY_MARKET_CODE_OFFSET = 40;

    private final TextView tickerSymbolView = new TextView(11, (byte) ' ', false, true);

    private final TextView openingTimeView = new TextView(8, (byte) ' ', false, true);

    private final TextView closingTimeView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SymbolUpdateMessage() {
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
     * Nanoseconds part of the time that applies to this message.
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntLE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Symbol ID mapped to a given symbol. It is assigned per trading session and is valid for that session.
     *
     * @return the value
     */
    public long symbolId() {
        return Codec.getIntLE(buffer, offset + SYMBOL_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Ticker symbol for the security in NASDAQ Integrated Platform format.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tickerSymbol() {
        return tickerSymbolView.wrap(buffer, offset + TICKER_SYMBOL_OFFSET);
    }

    /**
     * 'Y' – Yes, 'N' – No
     *
     * @return the value, or null when the protocol declares none for {@link #testSecurityIndicatorRaw()}
     */
    public TestSecurityIndicator testSecurityIndicator() {
        return TestSecurityIndicator.get(testSecurityIndicatorRaw());
    }

    /**
     * 'Y' – Yes, 'N' – No
     *
     * @return the value as it was sent
     */
    public char testSecurityIndicatorRaw() {
        return (char) (buffer.getByte(offset + TEST_SECURITY_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Reserved for future use
     *
     * @return the value
     */
    public short spare() {
        return (short) (buffer.getByte(offset + SPARE_OFFSET) & 0xFF);
    }

    /**
     * Round Lot size in shares.
     *
     * @return the value
     */
    public int lotSize() {
        return Codec.getShortLE(buffer, offset + LOT_SIZE_OFFSET) & 0xFFFF;
    }

    /**
     * Expressed in HH:MM:SS format. Eg: 09:30:00
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView openingTime() {
        return openingTimeView.wrap(buffer, offset + OPENING_TIME_OFFSET);
    }

    /**
     * Expressed in HH:MM:SS format. Eg: 16:00:00
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView closingTime() {
        return closingTimeView.wrap(buffer, offset + CLOSING_TIME_OFFSET);
    }

    /**
     * Primary Market Code Enum
     *
     * @return the value, or null when the protocol declares none for {@link #primaryMarketCodeRaw()}
     */
    public PrimaryMarketCode primaryMarketCode() {
        return PrimaryMarketCode.get(primaryMarketCodeRaw());
    }

    /**
     * Primary Market Code Enum
     *
     * @return the value as it was sent
     */
    public char primaryMarketCodeRaw() {
        return (char) (buffer.getByte(offset + PRIMARY_MARKET_CODE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", symbolId=").append(symbolId());
        builder.append(", tickerSymbol=").append(tickerSymbol());
        TestSecurityIndicator testSecurityIndicator = testSecurityIndicator();
        if (testSecurityIndicator == null) {
            builder.append(", testSecurityIndicator=").append(testSecurityIndicatorRaw());
        }
        else {
            builder.append(", testSecurityIndicator=").append(testSecurityIndicator.name());
        }
        builder.append(", spare=").append(spare());
        builder.append(", lotSize=").append(lotSize());
        builder.append(", openingTime=").append(openingTime());
        builder.append(", closingTime=").append(closingTime());
        PrimaryMarketCode primaryMarketCode = primaryMarketCode();
        if (primaryMarketCode == null) {
            builder.append(", primaryMarketCode=").append(primaryMarketCodeRaw());
        }
        else {
            builder.append(", primaryMarketCode=").append(primaryMarketCode.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
