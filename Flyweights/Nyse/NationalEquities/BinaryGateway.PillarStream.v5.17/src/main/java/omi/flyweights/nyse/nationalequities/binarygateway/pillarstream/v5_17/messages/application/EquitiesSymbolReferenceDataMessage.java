package omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.messages.application;

import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums.TestSymbolIndicator;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.types.Codec;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.types.Flyweight;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.types.Message;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.types.TextView;

/**
 * Represents the EquitiesSymbolReferenceDataMessage message from the BinaryGateway protocol.
 *
 * <p>
 * This message is published for each security traded on the market for which a gateway session is configured to trade and provides the information needed to enter orders for those securities.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EquitiesSymbolReferenceDataMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Equities Symbol Reference Data Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 52;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 0;

    /**
     * Where {@link #symbolId()} starts, from the message's start.
     */
    public static final int SYMBOL_ID_OFFSET = 8;

    /**
     * Where {@link #nyseSymbol()} starts, from the message's start.
     */
    public static final int NYSE_SYMBOL_OFFSET = 12;

    /**
     * Where {@link #listedMic()} starts, from the message's start.
     */
    public static final int LISTED_MIC_OFFSET = 36;

    /**
     * Where {@link #roundLotSize()} starts, from the message's start.
     */
    public static final int ROUND_LOT_SIZE_OFFSET = 40;

    /**
     * Where {@link #advRiskRangeId()} starts, from the message's start.
     */
    public static final int ADV_RISK_RANGE_ID_OFFSET = 41;

    /**
     * Where {@link #mpvClassId()} starts, from the message's start.
     */
    public static final int MPV_CLASS_ID_OFFSET = 49;

    /**
     * Where {@link #testSymbolIndicator()} starts, from the message's start.
     */
    public static final int TEST_SYMBOL_INDICATOR_OFFSET = 51;

    private final TextView nyseSymbolView = new TextView(24, (byte) ' ', false, true);

    private final TextView listedMicView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EquitiesSymbolReferenceDataMessage() {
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
     * Exchange application time.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * Identification number assigned to the security
     *
     * @return the value
     */
    public long symbolId() {
        return Codec.getIntLE(buffer, offset + SYMBOL_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * NYSE/XDP Market Data symbology.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView nyseSymbol() {
        return nyseSymbolView.wrap(buffer, offset + NYSE_SYMBOL_OFFSET);
    }

    /**
     * Market Identifier Code (MIC) of primary market.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView listedMic() {
        return listedMicView.wrap(buffer, offset + LISTED_MIC_OFFSET);
    }

    /**
     * Market Identifier Code (MIC) of primary market.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long listedMicRaw() {
        return (Codec.getIntBE(buffer, offset + LISTED_MIC_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Round lot size.
     *
     * @return the value
     */
    public short roundLotSize() {
        return (short) (buffer.getByte(offset + ROUND_LOT_SIZE_OFFSET) & 0xFF);
    }

    /**
     * ADV risk range identifier used for the Single Order Maximum Quantity as Percentage of Symbol ADV risk control.
     *
     * @return the value
     */
    public short advRiskRangeId() {
        return (short) (buffer.getByte(offset + ADV_RISK_RANGE_ID_OFFSET) & 0xFF);
    }

    /**
     * Identification number assigned to the MPV class.
     *
     * @return the value
     */
    public int mpvClassId() {
        return Codec.getShortLE(buffer, offset + MPV_CLASS_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Test Symbol Indicator enum
     *
     * @return the value, or null when the protocol declares none for {@link #testSymbolIndicatorRaw()}
     */
    public TestSymbolIndicator testSymbolIndicator() {
        return TestSymbolIndicator.get(testSymbolIndicatorRaw());
    }

    /**
     * Test Symbol Indicator enum
     *
     * @return the value as it was sent
     */
    public short testSymbolIndicatorRaw() {
        return (short) (buffer.getByte(offset + TEST_SYMBOL_INDICATOR_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactTime=").append(transactTime());
        builder.append(", symbolId=").append(symbolId());
        builder.append(", nyseSymbol=").append(nyseSymbol());
        builder.append(", listedMic=").append(listedMic());
        builder.append(", roundLotSize=").append(roundLotSize());
        builder.append(", advRiskRangeId=").append(advRiskRangeId());
        builder.append(", mpvClassId=").append(mpvClassId());
        TestSymbolIndicator testSymbolIndicator = testSymbolIndicator();
        if (testSymbolIndicator == null) {
            builder.append(", testSymbolIndicator=").append(testSymbolIndicatorRaw());
        }
        else {
            builder.append(", testSymbolIndicator=").append(testSymbolIndicator.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
