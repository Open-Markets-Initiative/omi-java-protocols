package omi.flyweights.aquis.aquisequities.realtime.amd.v4_2.messages.application;

import omi.flyweights.aquis.aquisequities.realtime.amd.v4_2.enums.TradeType;
import omi.flyweights.aquis.aquisequities.realtime.amd.v4_2.types.Codec;
import omi.flyweights.aquis.aquisequities.realtime.amd.v4_2.types.Flyweight;
import omi.flyweights.aquis.aquisequities.realtime.amd.v4_2.types.Message;
import omi.flyweights.aquis.aquisequities.realtime.amd.v4_2.types.TextView;

/**
 * Represents the TradeMessage message from the RealTime protocol.
 *
 * <p>
 * Whenever an order trades, partially or fully, a Trade message is published.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 48;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 0;

    /**
     * Where {@link #tradeType()} starts, from the message's start.
     */
    public static final int TRADE_TYPE_OFFSET = 2;

    /**
     * Where {@link #tradedQuantity()} starts, from the message's start.
     */
    public static final int TRADED_QUANTITY_OFFSET = 3;

    /**
     * Where {@link #executionPrice()} starts, from the message's start.
     */
    public static final int EXECUTION_PRICE_OFFSET = 7;

    /**
     * The decimal places of {@link #executionPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int EXECUTION_PRICE_DECIMALS = 5;

    /**
     * Where {@link #orderRef()} starts, from the message's start.
     */
    public static final int ORDER_REF_OFFSET = 15;

    /**
     * Where {@link #tradeRef()} starts, from the message's start.
     */
    public static final int TRADE_REF_OFFSET = 19;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 23;

    /**
     * Where {@link #segmentMic()} starts, from the message's start.
     */
    public static final int SEGMENT_MIC_OFFSET = 31;

    /**
     * Where {@link #binaryMmt()} starts, from the message's start.
     */
    public static final int BINARY_MMT_OFFSET = 35;

    /**
     * Where {@link #mdFlags()} starts, from the message's start.
     */
    public static final int MD_FLAGS_OFFSET = 39;

    /**
     * Where {@link #pubTimestamp()} starts, from the message's start.
     */
    public static final int PUB_TIMESTAMP_OFFSET = 40;

    private final TextView segmentMicView = new TextView(4, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeMessage() {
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
     * Numeric identifier of the relevant security
     *
     * @return the value
     */
    public int securityId() {
        return Codec.getShortLE(buffer, offset + SECURITY_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Code identifying type of trade (see below)
     *
     * @return the value, or null when the protocol declares none for {@link #tradeTypeRaw()}
     */
    public TradeType tradeType() {
        return TradeType.get(tradeTypeRaw());
    }

    /**
     * Code identifying type of trade (see below)
     *
     * @return the value as it was sent
     */
    public short tradeTypeRaw() {
        return (short) (buffer.getByte(offset + TRADE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Number of shares traded
     *
     * @return the value
     */
    public long tradedQuantity() {
        return Codec.getIntLE(buffer, offset + TRADED_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The execution price
     *
     * @return the raw integer, the value times ten to the power of EXECUTION_PRICE_DECIMALS
     */
    public long executionPrice() {
        return Codec.getLongLE(buffer, offset + EXECUTION_PRICE_OFFSET);
    }

    /**
     * Unique order reference number for the day
     *
     * @return the value
     */
    public long orderRef() {
        return Codec.getIntLE(buffer, offset + ORDER_REF_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Trade reference number
     *
     * @return the value
     */
    public long tradeRef() {
        return Codec.getIntLE(buffer, offset + TRADE_REF_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Timestamp of this market data event
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Segment MIC
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView segmentMic() {
        return segmentMicView.wrap(buffer, offset + SEGMENT_MIC_OFFSET);
    }

    /**
     * Segment MIC
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long segmentMicRaw() {
        return (Codec.getIntBE(buffer, offset + SEGMENT_MIC_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Post-trade regulatory flags (MMT)
     *
     * @return the whole container; prefer the named bit accessors
     */
    public int binaryMmt() {
        return Codec.getIntLE(buffer, offset + BINARY_MMT_OFFSET);
    }

    /**
     * Market mechanism
     *
     * @return bits 0 through 2 of {@link #binaryMmt()}
     */
    public int binaryMmtMarketMechanism() {
        return (int) (binaryMmt() & 0x7L);
    }

    /**
     * Trading mode
     *
     * @return bits 3 through 6 of {@link #binaryMmt()}
     */
    public int binaryMmtTradingMode() {
        return (int) ((binaryMmt() >>> 3) & 0xFL);
    }

    /**
     * Transaction category
     *
     * @return bits 7 through 9 of {@link #binaryMmt()}
     */
    public int binaryMmtTransactionCategory() {
        return (int) ((binaryMmt() >>> 7) & 0x7L);
    }

    /**
     * Negotiation indicator or pre-trade transparency waiver
     *
     * @return bits 10 through 12 of {@link #binaryMmt()}
     */
    public int binaryMmtNegotiationIndicatorOrPreTradeTransparencyWaiver() {
        return (int) ((binaryMmt() >>> 10) & 0x7L);
    }

    /**
     * Crossing trade
     *
     * @return bit 13 of {@link #binaryMmt()}
     */
    public boolean binaryMmtCrossingTrade() {
        return ((binaryMmt() >>> 13) & 1L) != 0L;
    }

    /**
     * Modification indicator
     *
     * @return bits 14 through 15 of {@link #binaryMmt()}
     */
    public int binaryMmtModificationIndicator() {
        return (int) ((binaryMmt() >>> 14) & 0x3L);
    }

    /**
     * Benchmark or reference price indicator
     *
     * @return bits 16 through 17 of {@link #binaryMmt()}
     */
    public int binaryMmtBenchmarkReferencePriceIndicator() {
        return (int) ((binaryMmt() >>> 16) & 0x3L);
    }

    /**
     * Dividend
     *
     * @return bit 18 of {@link #binaryMmt()}
     */
    public boolean binaryMmtDividend() {
        return ((binaryMmt() >>> 18) & 1L) != 0L;
    }

    /**
     * Off book automation
     *
     * @return bits 19 through 20 of {@link #binaryMmt()}
     */
    public int binaryMmtOffBookAutomation() {
        return (int) ((binaryMmt() >>> 19) & 0x3L);
    }

    /**
     * Price formation or discovery process
     *
     * @return bits 21 through 23 of {@link #binaryMmt()}
     */
    public int binaryMmtPriceFormationDiscoveryProcess() {
        return (int) ((binaryMmt() >>> 21) & 0x7L);
    }

    /**
     * Algorithmic indicator
     *
     * @return bit 24 of {@link #binaryMmt()}
     */
    public boolean binaryMmtAlgorithmicIndicator() {
        return ((binaryMmt() >>> 24) & 1L) != 0L;
    }

    /**
     * Publication mode or post-trade deferral
     *
     * @return bits 25 through 27 of {@link #binaryMmt()}
     */
    public int binaryMmtPublicationModePostTradeDeferral() {
        return (int) ((binaryMmt() >>> 25) & 0x7L);
    }

    /**
     * Deferral type
     *
     * @return bit 28 of {@link #binaryMmt()}
     */
    public boolean binaryMmtDeferralType() {
        return ((binaryMmt() >>> 28) & 1L) != 0L;
    }

    /**
     * Duplicative indicator
     *
     * @return bit 29 of {@link #binaryMmt()}
     */
    public boolean binaryMmtDuplicativeIndicator() {
        return ((binaryMmt() >>> 29) & 1L) != 0L;
    }

    /**
     * Spare
     *
     * @return bits 30 through 31 of {@link #binaryMmt()}
     */
    public int binaryMmtUnused() {
        return (int) ((binaryMmt() >>> 30) & 0x3L);
    }

    /**
     * Market data flags
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte mdFlags() {
        return buffer.getByte(offset + MD_FLAGS_OFFSET);
    }

    /**
     * Flag to indicate whether there is unrestricted liquidity available at the top of the book. For order messages: Refers to the side indicated in the order. For trade messages: Refers to the passive side of the trade.
     *
     * @return bit 0 of {@link #mdFlags()}
     */
    public boolean mdFlagsUnrestrictedLiquidity() {
        return (mdFlags() & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bits 1 through 7 of {@link #mdFlags()}
     */
    public int mdFlagsUnused() {
        return (int) ((mdFlags() >>> 1) & 0x7FL);
    }

    /**
     * Timestamp that the market data event was published
     *
     * @return nanoseconds since the Unix epoch
     */
    public long pubTimestamp() {
        return Codec.getLongLE(buffer, offset + PUB_TIMESTAMP_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securityId=").append(securityId());
        TradeType tradeType = tradeType();
        if (tradeType == null) {
            builder.append(", tradeType=").append(tradeTypeRaw());
        }
        else {
            builder.append(", tradeType=").append(tradeType.name());
        }
        builder.append(", tradedQuantity=").append(tradedQuantity());
        builder.append(", executionPrice=").append(Long.toUnsignedString(executionPrice()));
        builder.append(", orderRef=").append(orderRef());
        builder.append(", tradeRef=").append(tradeRef());
        builder.append(", timestamp=").append(timestamp());
        builder.append(", segmentMic=").append(segmentMic());
        builder.append(", binaryMmt=").append(binaryMmt());
        builder.append(", mdFlags=").append(mdFlags());
        builder.append(", pubTimestamp=").append(pubTimestamp());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
