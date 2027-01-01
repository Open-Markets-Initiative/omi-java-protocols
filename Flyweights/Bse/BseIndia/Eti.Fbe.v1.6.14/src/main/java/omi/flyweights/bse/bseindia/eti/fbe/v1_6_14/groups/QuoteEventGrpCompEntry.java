package omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.groups;

import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.AccountType;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.QuoteEventLiquidityInd;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.QuoteEventReason;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.QuoteEventSide;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.QuoteEventType;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Codec;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Flyweight;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Quote Event Grp Comp.
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class QuoteEventGrpCompEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 104;

    /**
     * Where {@link #orderId()} starts, from the entry's start.
     */
    public static final int ORDER_ID_OFFSET = 0;

    /**
     * Where {@link #senderLocationId()} starts, from the entry's start.
     */
    public static final int SENDER_LOCATION_ID_OFFSET = 8;

    /**
     * Where {@link #securityId()} starts, from the entry's start.
     */
    public static final int SECURITY_ID_OFFSET = 16;

    /**
     * Where {@link #quoteEventPx()} starts, from the entry's start.
     */
    public static final int QUOTE_EVENT_PX_OFFSET = 24;

    /**
     * The decimal places of {@link #quoteEventPx()}: its raw integer is the value times ten to this power.
     */
    public static final int QUOTE_EVENT_PX_DECIMALS = 8;

    /**
     * Where {@link #quoteMsgId()} starts, from the entry's start.
     */
    public static final int QUOTE_MSG_ID_OFFSET = 32;

    /**
     * Where {@link #quoteEventMatchId()} starts, from the entry's start.
     */
    public static final int QUOTE_EVENT_MATCH_ID_OFFSET = 40;

    /**
     * Where {@link #messageTag()} starts, from the entry's start.
     */
    public static final int MESSAGE_TAG_OFFSET = 44;

    /**
     * Where {@link #quoteEventExecId()} starts, from the entry's start.
     */
    public static final int QUOTE_EVENT_EXEC_ID_OFFSET = 48;

    /**
     * Where {@link #quoteEventQty()} starts, from the entry's start.
     */
    public static final int QUOTE_EVENT_QTY_OFFSET = 52;

    /**
     * Where {@link #quoteEventType()} starts, from the entry's start.
     */
    public static final int QUOTE_EVENT_TYPE_OFFSET = 56;

    /**
     * Where {@link #quoteEventSide()} starts, from the entry's start.
     */
    public static final int QUOTE_EVENT_SIDE_OFFSET = 57;

    /**
     * Where {@link #quoteEventLiquidityInd()} starts, from the entry's start.
     */
    public static final int QUOTE_EVENT_LIQUIDITY_IND_OFFSET = 58;

    /**
     * Where {@link #quoteEventReason()} starts, from the entry's start.
     */
    public static final int QUOTE_EVENT_REASON_OFFSET = 59;

    /**
     * Where {@link #accountType()} starts, from the entry's start.
     */
    public static final int ACCOUNT_TYPE_OFFSET = 60;

    /**
     * Where {@link #algoId()} starts, from the entry's start.
     */
    public static final int ALGO_ID_OFFSET = 61;

    /**
     * Where {@link #clientCode()} starts, from the entry's start.
     */
    public static final int CLIENT_CODE_OFFSET = 77;

    /**
     * Where {@link #cpCode()} starts, from the entry's start.
     */
    public static final int CP_CODE_OFFSET = 89;

    private final TextView algoIdView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView clientCodeView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView cpCodeView = new TextView(12, (byte) '\u0000', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public QuoteEventGrpCompEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Points the entry at the bytes its list holds, before the list steps it from entry to entry.
     *
     * @param buffer the bytes holding the entries
     */
    void attach(DirectBuffer buffer) {
        if (this.buffer != buffer) {
            this.buffer = buffer;
        }
    }

    /**
     * Points the entry at the next one its list walks, in the bytes {@link #attach} gave it, without the checks of
     * {@link #wrap(DirectBuffer, int, int)}: the list checked that every entry lies inside the bytes when it was wrapped.
     *
     * @param offset where the entry starts
     */
    void step(int offset) {
        this.offset = offset;
        this.end = offset + BYTE_LENGTH;
    }

    /**
     * Order Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Sender Location Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long senderLocationId() {
        return Codec.getLongLE(buffer, offset + SENDER_LOCATION_ID_OFFSET);
    }

    /**
     * Security Id
     *
     * @return the value
     */
    public long securityId() {
        return Codec.getLongLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Quote Event Px
     *
     * @return the raw integer, the value times ten to the power of QUOTE_EVENT_PX_DECIMALS
     */
    public long quoteEventPx() {
        return Codec.getLongLE(buffer, offset + QUOTE_EVENT_PX_OFFSET);
    }

    /**
     * Quote Msg Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quoteMsgId() {
        return Codec.getLongLE(buffer, offset + QUOTE_MSG_ID_OFFSET);
    }

    /**
     * Quote Event Match Id
     *
     * @return the value
     */
    public long quoteEventMatchId() {
        return Codec.getIntLE(buffer, offset + QUOTE_EVENT_MATCH_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Message Tag
     *
     * @return the value
     */
    public int messageTag() {
        return Codec.getIntLE(buffer, offset + MESSAGE_TAG_OFFSET);
    }

    /**
     * Quote Event Exec Id
     *
     * @return the value
     */
    public int quoteEventExecId() {
        return Codec.getIntLE(buffer, offset + QUOTE_EVENT_EXEC_ID_OFFSET);
    }

    /**
     * Quote Event Qty
     *
     * @return the value
     */
    public int quoteEventQty() {
        return Codec.getIntLE(buffer, offset + QUOTE_EVENT_QTY_OFFSET);
    }

    /**
     * Quote Event Type
     *
     * @return the value, or null when the protocol declares none for {@link #quoteEventTypeRaw()}
     */
    public QuoteEventType quoteEventType() {
        return QuoteEventType.get(quoteEventTypeRaw());
    }

    /**
     * Quote Event Type
     *
     * @return the value as it was sent
     */
    public short quoteEventTypeRaw() {
        return (short) (buffer.getByte(offset + QUOTE_EVENT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Quote Event Side
     *
     * @return the value, or null when the protocol declares none for {@link #quoteEventSideRaw()}
     */
    public QuoteEventSide quoteEventSide() {
        return QuoteEventSide.get(quoteEventSideRaw());
    }

    /**
     * Quote Event Side
     *
     * @return the value as it was sent
     */
    public short quoteEventSideRaw() {
        return (short) (buffer.getByte(offset + QUOTE_EVENT_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Quote Event Liquidity Ind
     *
     * @return the value, or null when the protocol declares none for {@link #quoteEventLiquidityIndRaw()}
     */
    public QuoteEventLiquidityInd quoteEventLiquidityInd() {
        return QuoteEventLiquidityInd.get(quoteEventLiquidityIndRaw());
    }

    /**
     * Quote Event Liquidity Ind
     *
     * @return the value as it was sent
     */
    public short quoteEventLiquidityIndRaw() {
        return (short) (buffer.getByte(offset + QUOTE_EVENT_LIQUIDITY_IND_OFFSET) & 0xFF);
    }

    /**
     * Quote Event Reason
     *
     * @return the value, or null when the protocol declares none for {@link #quoteEventReasonRaw()}
     */
    public QuoteEventReason quoteEventReason() {
        return QuoteEventReason.get(quoteEventReasonRaw());
    }

    /**
     * Quote Event Reason
     *
     * @return the value as it was sent
     */
    public short quoteEventReasonRaw() {
        return (short) (buffer.getByte(offset + QUOTE_EVENT_REASON_OFFSET) & 0xFF);
    }

    /**
     * Account Type
     *
     * @return the value, or null when the protocol declares none for {@link #accountTypeRaw()}
     */
    public AccountType accountType() {
        return AccountType.get(accountTypeRaw());
    }

    /**
     * Account Type
     *
     * @return the value as it was sent
     */
    public short accountTypeRaw() {
        return (short) (buffer.getByte(offset + ACCOUNT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Algo Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView algoId() {
        return algoIdView.wrap(buffer, offset + ALGO_ID_OFFSET);
    }

    /**
     * Client Code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clientCode() {
        return clientCodeView.wrap(buffer, offset + CLIENT_CODE_OFFSET);
    }

    /**
     * Cp Code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView cpCode() {
        return cpCodeView.wrap(buffer, offset + CP_CODE_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", senderLocationId=").append(Long.toUnsignedString(senderLocationId()));
        builder.append(", securityId=").append(securityId());
        builder.append(", quoteEventPx=").append(quoteEventPx());
        builder.append(", quoteMsgId=").append(Long.toUnsignedString(quoteMsgId()));
        builder.append(", quoteEventMatchId=").append(quoteEventMatchId());
        builder.append(", messageTag=").append(messageTag());
        builder.append(", quoteEventExecId=").append(quoteEventExecId());
        builder.append(", quoteEventQty=").append(quoteEventQty());
        QuoteEventType quoteEventType = quoteEventType();
        if (quoteEventType == null) {
            builder.append(", quoteEventType=").append(quoteEventTypeRaw());
        }
        else {
            builder.append(", quoteEventType=").append(quoteEventType.name());
        }
        QuoteEventSide quoteEventSide = quoteEventSide();
        if (quoteEventSide == null) {
            builder.append(", quoteEventSide=").append(quoteEventSideRaw());
        }
        else {
            builder.append(", quoteEventSide=").append(quoteEventSide.name());
        }
        QuoteEventLiquidityInd quoteEventLiquidityInd = quoteEventLiquidityInd();
        if (quoteEventLiquidityInd == null) {
            builder.append(", quoteEventLiquidityInd=").append(quoteEventLiquidityIndRaw());
        }
        else {
            builder.append(", quoteEventLiquidityInd=").append(quoteEventLiquidityInd.name());
        }
        QuoteEventReason quoteEventReason = quoteEventReason();
        if (quoteEventReason == null) {
            builder.append(", quoteEventReason=").append(quoteEventReasonRaw());
        }
        else {
            builder.append(", quoteEventReason=").append(quoteEventReason.name());
        }
        AccountType accountType = accountType();
        if (accountType == null) {
            builder.append(", accountType=").append(accountTypeRaw());
        }
        else {
            builder.append(", accountType=").append(accountType.name());
        }
        builder.append(", algoId=").append(algoId());
        builder.append(", clientCode=").append(clientCode());
        builder.append(", cpCode=").append(cpCode());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
