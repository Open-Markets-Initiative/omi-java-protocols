package omi.flyweights.aquis.aquisstockexchange.realtime.amd.v1_2_3.messages.application;

import omi.flyweights.aquis.aquisstockexchange.realtime.amd.v1_2_3.enums.TradeType;
import omi.flyweights.aquis.aquisstockexchange.realtime.amd.v1_2_3.types.Codec;
import omi.flyweights.aquis.aquisstockexchange.realtime.amd.v1_2_3.types.Flyweight;
import omi.flyweights.aquis.aquisstockexchange.realtime.amd.v1_2_3.types.Message;

/**
 * Represents the TradeReportModifyMessage message from the RealTime protocol.
 *
 * <p>
 * Whenever a previously published trade report is modified, a Trade Report Modify message is published. Members can modify trades for up to five business days from the day on which the trade was reported.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeReportModifyMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Report Modify Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 51;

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
     * Where {@link #tradeRef()} starts, from the message's start.
     */
    public static final int TRADE_REF_OFFSET = 15;

    /**
     * Where {@link #receivedTimestamp()} starts, from the message's start.
     */
    public static final int RECEIVED_TIMESTAMP_OFFSET = 19;

    /**
     * Where {@link #binaryMmt()} starts, from the message's start.
     */
    public static final int BINARY_MMT_OFFSET = 27;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 31;

    /**
     * Where {@link #origTradeRef()} starts, from the message's start.
     */
    public static final int ORIG_TRADE_REF_OFFSET = 39;

    /**
     * Where {@link #origTimestamp()} starts, from the message's start.
     */
    public static final int ORIG_TIMESTAMP_OFFSET = 43;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeReportModifyMessage() {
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
     * Code identifying type of trade
     *
     * @return the value, or null when the protocol declares none for {@link #tradeTypeRaw()}
     */
    public TradeType tradeType() {
        return TradeType.get(tradeTypeRaw());
    }

    /**
     * Code identifying type of trade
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
     * Trade reference number
     *
     * @return the value
     */
    public long tradeRef() {
        return Codec.getIntLE(buffer, offset + TRADE_REF_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * System received timestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long receivedTimestamp() {
        return Codec.getLongLE(buffer, offset + RECEIVED_TIMESTAMP_OFFSET);
    }

    /**
     * 4-byte field representing the applicable MMT flags on Trade messages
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
     * Date and time when the transaction occurred
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * Previous accepted trade report message (not necessarily the initial trade report message) reference number
     *
     * @return the value
     */
    public long origTradeRef() {
        return Codec.getIntLE(buffer, offset + ORIG_TRADE_REF_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Previous accepted trade report message (not necessarily the initial trade report message) timestamp of market data event
     *
     * @return nanoseconds since the Unix epoch
     */
    public long origTimestamp() {
        return Codec.getLongLE(buffer, offset + ORIG_TIMESTAMP_OFFSET);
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
        builder.append(", tradeRef=").append(tradeRef());
        builder.append(", receivedTimestamp=").append(receivedTimestamp());
        builder.append(", binaryMmt=").append(binaryMmt());
        builder.append(", transactTime=").append(transactTime());
        builder.append(", origTradeRef=").append(origTradeRef());
        builder.append(", origTimestamp=").append(origTimestamp());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
