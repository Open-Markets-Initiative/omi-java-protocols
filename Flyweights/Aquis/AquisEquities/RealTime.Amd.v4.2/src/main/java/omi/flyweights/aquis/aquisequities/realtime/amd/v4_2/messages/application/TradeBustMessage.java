package omi.flyweights.aquis.aquisequities.realtime.amd.v4_2.messages.application;

import omi.flyweights.aquis.aquisequities.realtime.amd.v4_2.types.Codec;
import omi.flyweights.aquis.aquisequities.realtime.amd.v4_2.types.Flyweight;
import omi.flyweights.aquis.aquisequities.realtime.amd.v4_2.types.Message;

/**
 * Represents the TradeBustMessage message from the RealTime protocol.
 *
 * <p>
 * If a trade has been declared erroneous by Aquis then a Trade Bust message is published.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeBustMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Bust Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 38;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 0;

    /**
     * Where {@link #tradedQuantity()} starts, from the message's start.
     */
    public static final int TRADED_QUANTITY_OFFSET = 2;

    /**
     * Where {@link #executionPrice()} starts, from the message's start.
     */
    public static final int EXECUTION_PRICE_OFFSET = 6;

    /**
     * The decimal places of {@link #executionPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int EXECUTION_PRICE_DECIMALS = 5;

    /**
     * Where {@link #tradeRef()} starts, from the message's start.
     */
    public static final int TRADE_REF_OFFSET = 14;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 18;

    /**
     * Where {@link #binaryMmt()} starts, from the message's start.
     */
    public static final int BINARY_MMT_OFFSET = 26;

    /**
     * Where {@link #pubTimestamp()} starts, from the message's start.
     */
    public static final int PUB_TIMESTAMP_OFFSET = 30;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeBustMessage() {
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
        builder.append(", tradedQuantity=").append(tradedQuantity());
        builder.append(", executionPrice=").append(Long.toUnsignedString(executionPrice()));
        builder.append(", tradeRef=").append(tradeRef());
        builder.append(", timestamp=").append(timestamp());
        builder.append(", binaryMmt=").append(binaryMmt());
        builder.append(", pubTimestamp=").append(pubTimestamp());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
