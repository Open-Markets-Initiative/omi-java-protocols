package omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.messages.application;

import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums.LocateReqdU;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums.ManualResponseType;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums.SelfTradeTypeBits;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.types.Codec;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.types.Flyweight;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.types.Message;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.types.TextView;

/**
 * Represents the ManualActionResponseMessage message from the BinaryGateway protocol.
 *
 * <p>
 * Response message used by a DMM to approve or reject a Manual Action Request. Depending on the ManualResponseType, this message may result in order creation or rejection with an optional reject reason.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ManualActionResponseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Manual Action Response Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 65;

    /**
     * Where {@link #symbolId()} starts, from the message's start.
     */
    public static final int SYMBOL_ID_OFFSET = 0;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 4;

    /**
     * Where {@link #sess()} starts, from the message's start.
     */
    public static final int SESS_OFFSET = 12;

    /**
     * Where {@link #value()} starts, from the message's start.
     */
    public static final int VALUE_OFFSET = 16;

    /**
     * Where {@link #seq()} starts, from the message's start.
     */
    public static final int SEQ_OFFSET = 20;

    /**
     * Where {@link #sellIndicator()} starts, from the message's start.
     */
    public static final int SELL_INDICATOR_OFFSET = 28;

    /**
     * Where {@link #intradaySellShortQty()} starts, from the message's start.
     */
    public static final int INTRADAY_SELL_SHORT_QTY_OFFSET = 29;

    /**
     * Where {@link #mpsubid()} starts, from the message's start.
     */
    public static final int MPSUBID_OFFSET = 33;

    /**
     * Where {@link #locateReqdU()} starts, from the message's start.
     */
    public static final int LOCATE_REQD_U_OFFSET = 34;

    /**
     * Where {@link #selfTradeTypeBits()} starts, from the message's start.
     */
    public static final int SELF_TRADE_TYPE_BITS_OFFSET = 35;

    /**
     * Where {@link #userData()} starts, from the message's start.
     */
    public static final int USER_DATA_OFFSET = 36;

    /**
     * Where {@link #manualResponseType()} starts, from the message's start.
     */
    public static final int MANUAL_RESPONSE_TYPE_OFFSET = 44;

    /**
     * Where {@link #dmmRejectReason()} starts, from the message's start.
     */
    public static final int DMM_REJECT_REASON_OFFSET = 45;

    private final TextView userDataView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView dmmRejectReasonView = new TextView(20, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ManualActionResponseMessage() {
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
     * Identification number assigned to the security
     *
     * @return the value
     */
    public long symbolId() {
        return Codec.getIntLE(buffer, offset + SYMBOL_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Unique ID of the new Order, Cancel/Replace, Cancel, Modify, or Bulk Cancel request as assigned by the firm.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long clOrdId() {
        return Codec.getLongLE(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * 32 bit session id (env_id[31:24], sess_num[23:0])
     *
     * @return the value
     */
    public long sess() {
        return Codec.getIntLE(buffer, offset + SESS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Stream identifier value (stream_type[31:24], user_id[23:8], sub_id[7:0])
     *
     * @return the value
     */
    public long value() {
        return Codec.getIntLE(buffer, offset + VALUE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Message sequence number
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long seq() {
        return Codec.getLongLE(buffer, offset + SEQ_OFFSET);
    }

    /**
     * Sets the side for DMM requested quantity: 0=Not applicable, 2=Sell, 3=Sell Short, 4=Sell Short Exempt. Applicability depends on ManualActionType and request side.
     *
     * @return the value
     */
    public short sellIndicator() {
        return (short) (buffer.getByte(offset + SELL_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Number of shares to mark as Sell Short for applicable ManualActionTypes. Populate 0 when not applicable.
     *
     * @return the value
     */
    public long intradaySellShortQty() {
        return Codec.getIntLE(buffer, offset + INTRADAY_SELL_SHORT_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Customer defined – identifies specific entity/trading desk of customer firm.
     *
     * @return the character
     */
    public char mpsubid() {
        return (char) (buffer.getByte(offset + MPSUBID_OFFSET) & 0xFF);
    }

    /**
     * 0 = No LocateReqd or not applicable. Orders with Side of Sell Short, Sell Short Exempt, Cross Short, or Cross Short Exempt must be entered with LocateReqd = 0 or will be rejected.
     *
     * @return the value, or null when the protocol declares none for {@link #locateReqdURaw()}
     */
    public LocateReqdU locateReqdU() {
        return LocateReqdU.get(locateReqdURaw());
    }

    /**
     * 0 = No LocateReqd or not applicable. Orders with Side of Sell Short, Sell Short Exempt, Cross Short, or Cross Short Exempt must be entered with LocateReqd = 0 or will be rejected.
     *
     * @return the value as it was sent
     */
    public short locateReqdURaw() {
        return (short) (buffer.getByte(offset + LOCATE_REQD_U_OFFSET) & 0xFF);
    }

    /**
     * Self-trade prevention setting: 0=Use default/Cancel Newest, 1=No STP, 2=Cancel Newest, 3=Cancel Oldest, 4=Cancel Both, 5=Cancel Decrement.
     *
     * @return the value, or null when the protocol declares none for {@link #selfTradeTypeBitsRaw()}
     */
    public SelfTradeTypeBits selfTradeTypeBits() {
        return SelfTradeTypeBits.get(selfTradeTypeBitsRaw());
    }

    /**
     * Self-trade prevention setting: 0=Use default/Cancel Newest, 1=No STP, 2=Cancel Newest, 3=Cancel Oldest, 4=Cancel Both, 5=Cancel Decrement.
     *
     * @return the value as it was sent
     */
    public short selfTradeTypeBitsRaw() {
        return (short) (buffer.getByte(offset + SELF_TRADE_TYPE_BITS_OFFSET) & 0xFF);
    }

    /**
     * Customer defined up to 8 characters; only printable ASCII characters allowed, excluding comma, semicolon, pipe delimiter, “at” symbol, greater than/less than, ampersand (&amp;) and single/double quotation mark..
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView userData() {
        return userDataView.wrap(buffer, offset + USER_DATA_OFFSET);
    }

    /**
     * Customer defined up to 8 characters; only printable ASCII characters allowed, excluding comma, semicolon, pipe delimiter, “at” symbol, greater than/less than, ampersand (&amp;) and single/double quotation mark..
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long userDataRaw() {
        return Codec.getLongBE(buffer, offset + USER_DATA_OFFSET);
    }

    /**
     * Response type: 1=Approve Manual Action Request, 2=Reject Manual Action Request.
     *
     * @return the value, or null when the protocol declares none for {@link #manualResponseTypeRaw()}
     */
    public ManualResponseType manualResponseType() {
        return ManualResponseType.get(manualResponseTypeRaw());
    }

    /**
     * Response type: 1=Approve Manual Action Request, 2=Reject Manual Action Request.
     *
     * @return the value as it was sent
     */
    public short manualResponseTypeRaw() {
        return (short) (buffer.getByte(offset + MANUAL_RESPONSE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Optional reject reason displayed on DBK GUI when ManualResponseType=2. Printable ASCII only.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView dmmRejectReason() {
        return dmmRejectReasonView.wrap(buffer, offset + DMM_REJECT_REASON_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbolId=").append(symbolId());
        builder.append(", clOrdId=").append(Long.toUnsignedString(clOrdId()));
        builder.append(", sess=").append(sess());
        builder.append(", value=").append(value());
        builder.append(", seq=").append(Long.toUnsignedString(seq()));
        builder.append(", sellIndicator=").append(sellIndicator());
        builder.append(", intradaySellShortQty=").append(intradaySellShortQty());
        builder.append(", mpsubid=").append(mpsubid());
        LocateReqdU locateReqdU = locateReqdU();
        if (locateReqdU == null) {
            builder.append(", locateReqdU=").append(locateReqdURaw());
        }
        else {
            builder.append(", locateReqdU=").append(locateReqdU.name());
        }
        SelfTradeTypeBits selfTradeTypeBits = selfTradeTypeBits();
        if (selfTradeTypeBits == null) {
            builder.append(", selfTradeTypeBits=").append(selfTradeTypeBitsRaw());
        }
        else {
            builder.append(", selfTradeTypeBits=").append(selfTradeTypeBits.name());
        }
        builder.append(", userData=").append(userData());
        ManualResponseType manualResponseType = manualResponseType();
        if (manualResponseType == null) {
            builder.append(", manualResponseType=").append(manualResponseTypeRaw());
        }
        else {
            builder.append(", manualResponseType=").append(manualResponseType.name());
        }
        builder.append(", dmmRejectReason=").append(dmmRejectReason());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
