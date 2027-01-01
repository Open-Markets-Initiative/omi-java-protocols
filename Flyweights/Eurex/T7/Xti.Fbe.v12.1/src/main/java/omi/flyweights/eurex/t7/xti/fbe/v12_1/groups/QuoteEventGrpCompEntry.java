package omi.flyweights.eurex.t7.xti.fbe.v12_1.groups;

import omi.flyweights.eurex.t7.xti.fbe.v12_1.enums.BboSetting;
import omi.flyweights.eurex.t7.xti.fbe.v12_1.enums.QuoteEventLiquidityInd;
import omi.flyweights.eurex.t7.xti.fbe.v12_1.enums.QuoteEventReason;
import omi.flyweights.eurex.t7.xti.fbe.v12_1.enums.QuoteEventSide;
import omi.flyweights.eurex.t7.xti.fbe.v12_1.enums.QuoteEventType;
import omi.flyweights.eurex.t7.xti.fbe.v12_1.types.Codec;
import omi.flyweights.eurex.t7.xti.fbe.v12_1.types.Flyweight;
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
    public static final int BYTE_LENGTH = 48;

    /**
     * Where {@link #securityId()} starts, from the entry's start.
     */
    public static final int SECURITY_ID_OFFSET = 0;

    /**
     * Where {@link #quoteEventPx()} starts, from the entry's start.
     */
    public static final int QUOTE_EVENT_PX_OFFSET = 8;

    /**
     * The decimal places of {@link #quoteEventPx()}: its raw integer is the value times ten to this power.
     */
    public static final int QUOTE_EVENT_PX_DECIMALS = 8;

    /**
     * Where {@link #quoteEventQty()} starts, from the entry's start.
     */
    public static final int QUOTE_EVENT_QTY_OFFSET = 16;

    /**
     * The decimal places of {@link #quoteEventQty()}: its raw integer is the value times ten to this power.
     */
    public static final int QUOTE_EVENT_QTY_DECIMALS = 4;

    /**
     * Where {@link #quoteMsgId()} starts, from the entry's start.
     */
    public static final int QUOTE_MSG_ID_OFFSET = 24;

    /**
     * Where {@link #quoteEventMatchId()} starts, from the entry's start.
     */
    public static final int QUOTE_EVENT_MATCH_ID_OFFSET = 32;

    /**
     * Where {@link #quoteEventExecId()} starts, from the entry's start.
     */
    public static final int QUOTE_EVENT_EXEC_ID_OFFSET = 36;

    /**
     * Where {@link #quoteEventType()} starts, from the entry's start.
     */
    public static final int QUOTE_EVENT_TYPE_OFFSET = 40;

    /**
     * Where {@link #quoteEventSide()} starts, from the entry's start.
     */
    public static final int QUOTE_EVENT_SIDE_OFFSET = 41;

    /**
     * Where {@link #quoteEventLiquidityInd()} starts, from the entry's start.
     */
    public static final int QUOTE_EVENT_LIQUIDITY_IND_OFFSET = 42;

    /**
     * Where {@link #bboSetting()} starts, from the entry's start.
     */
    public static final int BBO_SETTING_OFFSET = 43;

    /**
     * Where {@link #quoteEventReason()} starts, from the entry's start.
     */
    public static final int QUOTE_EVENT_REASON_OFFSET = 44;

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
     * Quote Event Qty
     *
     * @return the raw integer, the value times ten to the power of QUOTE_EVENT_QTY_DECIMALS
     */
    public long quoteEventQty() {
        return Codec.getLongLE(buffer, offset + QUOTE_EVENT_QTY_OFFSET);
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
     * Quote Event Exec Id
     *
     * @return the value
     */
    public int quoteEventExecId() {
        return Codec.getIntLE(buffer, offset + QUOTE_EVENT_EXEC_ID_OFFSET);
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
     * Bbo Setting
     *
     * @return the value, or null when the protocol declares none for {@link #bboSettingRaw()}
     */
    public BboSetting bboSetting() {
        return BboSetting.get(bboSettingRaw());
    }

    /**
     * Bbo Setting
     *
     * @return the value as it was sent
     */
    public short bboSettingRaw() {
        return (short) (buffer.getByte(offset + BBO_SETTING_OFFSET) & 0xFF);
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
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("securityId=").append(securityId());
        builder.append(", quoteEventPx=").append(quoteEventPx());
        builder.append(", quoteEventQty=").append(quoteEventQty());
        builder.append(", quoteMsgId=").append(Long.toUnsignedString(quoteMsgId()));
        builder.append(", quoteEventMatchId=").append(quoteEventMatchId());
        builder.append(", quoteEventExecId=").append(quoteEventExecId());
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
        BboSetting bboSetting = bboSetting();
        if (bboSetting == null) {
            builder.append(", bboSetting=").append(bboSettingRaw());
        }
        else {
            builder.append(", bboSetting=").append(bboSetting.name());
        }
        QuoteEventReason quoteEventReason = quoteEventReason();
        if (quoteEventReason == null) {
            builder.append(", quoteEventReason=").append(quoteEventReasonRaw());
        }
        else {
            builder.append(", quoteEventReason=").append(quoteEventReason.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
