package omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.messages.application;

import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums.TcrRejectionReason;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums.TcrStatus;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.types.Codec;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.types.Flyweight;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.types.Message;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.types.TextView;

/**
 * Represents the TradeCaptureReportResponse message from the OrderEntry protocol.
 *
 * <p>
 * The message is a response to an Trade Capture Report message, containing the state of TCR execution
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeCaptureReportResponse extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Capture Report Response";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 40;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 0;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 4;

    /**
     * Where {@link #tradeReportId()} starts, from the message's start.
     */
    public static final int TRADE_REPORT_ID_OFFSET = 8;

    /**
     * Where {@link #secondaryTradeReportId()} starts, from the message's start.
     */
    public static final int SECONDARY_TRADE_REPORT_ID_OFFSET = 29;

    /**
     * Where {@link #tcrStatus()} starts, from the message's start.
     */
    public static final int TCR_STATUS_OFFSET = 37;

    /**
     * Where {@link #tcrRejectionReason()} starts, from the message's start.
     */
    public static final int TCR_REJECTION_REASON_OFFSET = 38;

    private final TextView tradeReportIdView = new TextView(21, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeCaptureReportResponse() {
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
     * ID of the instrument being traded
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * ID of the trade
     *
     * @return the value
     */
    public long tradeId() {
        return Codec.getIntLE(buffer, offset + TRADE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Unique identifier of the trade capture report
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradeReportId() {
        return tradeReportIdView.wrap(buffer, offset + TRADE_REPORT_ID_OFFSET);
    }

    /**
     * Unique for each trading day order identifier based on the sequence number of order message, bulk sequence number, session ID and connection ID
     *
     * @return the whole container; prefer the named bit accessors
     */
    public long secondaryTradeReportId() {
        return Codec.getLongLE(buffer, offset + SECONDARY_TRADE_REPORT_ID_OFFSET);
    }

    /**
     * A sequence number of the OrderAdd message
     *
     * @return bits 0 through 27 of {@link #secondaryTradeReportId()}
     */
    public int secondaryTradeReportIdSeqNum() {
        return (int) (secondaryTradeReportId() & 0xFFFFFFFL);
    }

    /**
     * Zero for single orders, for example Market and Limit, and the value of subsequent orders for messages carrying several orders or quotes, for example MassQuote
     *
     * @return bits 28 through 35 of {@link #secondaryTradeReportId()}
     */
    public int secondaryTradeReportIdBulkSeqNum() {
        return (int) ((secondaryTradeReportId() >>> 28) & 0xFFL);
    }

    /**
     * A session number received during the login process
     *
     * @return bits 36 through 49 of {@link #secondaryTradeReportId()}
     */
    public int secondaryTradeReportIdSessionIdOrderId() {
        return (int) ((secondaryTradeReportId() >>> 36) & 0x3FFFL);
    }

    /**
     * A connection number, a connectivity parameter provided by GPW
     *
     * @return bits 50 through 63 of {@link #secondaryTradeReportId()}
     */
    public int secondaryTradeReportIdConnectionIdOrderId() {
        return (int) ((secondaryTradeReportId() >>> 50) & 0x3FFFL);
    }

    /**
     * Status of the given order
     *
     * @return the value, or null when the protocol declares none for {@link #tcrStatusRaw()}
     */
    public TcrStatus tcrStatus() {
        return TcrStatus.get(tcrStatusRaw());
    }

    /**
     * Status of the given order
     *
     * @return the value as it was sent
     */
    public short tcrStatusRaw() {
        return (short) (buffer.getByte(offset + TCR_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Reason for rejecting the given TCR
     *
     * @return the value, or null when the protocol declares none for {@link #tcrRejectionReasonRaw()}
     */
    public TcrRejectionReason tcrRejectionReason() {
        return TcrRejectionReason.get(tcrRejectionReasonRaw());
    }

    /**
     * Reason for rejecting the given TCR
     *
     * @return the value as it was sent
     */
    public int tcrRejectionReasonRaw() {
        return Codec.getShortLE(buffer, offset + TCR_REJECTION_REASON_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentId=").append(instrumentId());
        builder.append(", tradeId=").append(tradeId());
        builder.append(", tradeReportId=").append(tradeReportId());
        builder.append(", secondaryTradeReportId=").append(secondaryTradeReportId());
        TcrStatus tcrStatus = tcrStatus();
        if (tcrStatus == null) {
            builder.append(", tcrStatus=").append(tcrStatusRaw());
        }
        else {
            builder.append(", tcrStatus=").append(tcrStatus.name());
        }
        TcrRejectionReason tcrRejectionReason = tcrRejectionReason();
        if (tcrRejectionReason == null) {
            builder.append(", tcrRejectionReason=").append(tcrRejectionReasonRaw());
        }
        else {
            builder.append(", tcrRejectionReason=").append(tcrRejectionReason.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
