package omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.messages.application;

import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.enums.CancelOrigOnReject;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.enums.ExecInst;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.types.Codec;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.types.Flyweight;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.types.Message;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.types.TextView;

/**
 * Represents the ModifyOrderAuEquitiesV2 message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Request to modify an order, with ExpireDate for multi-day orders
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ModifyOrderAuEquitiesV2 extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Modify Order Au Equities V 2";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 80;

    /**
     * Where {@link #tradingParticipantId()} starts, from the message's start.
     */
    public static final int TRADING_PARTICIPANT_ID_OFFSET = 0;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 2;

    /**
     * Where {@link #execInst()} starts, from the message's start.
     */
    public static final int EXEC_INST_OFFSET = 22;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 23;

    /**
     * Where {@link #origClOrdId()} starts, from the message's start.
     */
    public static final int ORIG_CL_ORD_ID_OFFSET = 27;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 47;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * Where {@link #minQty()} starts, from the message's start.
     */
    public static final int MIN_QTY_OFFSET = 55;

    /**
     * Where {@link #maxFloor()} starts, from the message's start.
     */
    public static final int MAX_FLOOR_OFFSET = 59;

    /**
     * Where {@link #shortSellNakedQty()} starts, from the message's start.
     */
    public static final int SHORT_SELL_NAKED_QTY_OFFSET = 63;

    /**
     * Where {@link #shortSellCoveredQty()} starts, from the message's start.
     */
    public static final int SHORT_SELL_COVERED_QTY_OFFSET = 67;

    /**
     * Where {@link #shortSellLongQty()} starts, from the message's start.
     */
    public static final int SHORT_SELL_LONG_QTY_OFFSET = 71;

    /**
     * Where {@link #cancelOrigOnReject()} starts, from the message's start.
     */
    public static final int CANCEL_ORIG_ON_REJECT_OFFSET = 75;

    /**
     * Where {@link #expireDate()} starts, from the message's start.
     */
    public static final int EXPIRE_DATE_OFFSET = 76;

    private final TextView clOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView origClOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ModifyOrderAuEquitiesV2() {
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
     * The (4 digit) trading participant identifier
     *
     * @return the value
     */
    public int tradingParticipantId() {
        return Codec.getShortLE(buffer, offset + TRADING_PARTICIPANT_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Unique Id chosen by the participant
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clOrdId() {
        return clOrdIdView.wrap(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * All values not defined below are rejected. Ignored if blank (0x00)
     *
     * @return the value, or null when the protocol declares none for {@link #execInstRaw()}
     */
    public ExecInst execInst() {
        return ExecInst.get(execInstRaw());
    }

    /**
     * All values not defined below are rejected. Ignored if blank (0x00)
     *
     * @return the value as it was sent
     */
    public char execInstRaw() {
        return (char) (buffer.getByte(offset + EXEC_INST_OFFSET) & 0xFF);
    }

    /**
     * Order quantity. System limit is 999,999,999
     *
     * @return the value
     */
    public long orderQty() {
        return Codec.getIntLE(buffer, offset + ORDER_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The ClOrdID of the original order
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView origClOrdId() {
        return origClOrdIdView.wrap(buffer, offset + ORIG_CL_ORD_ID_OFFSET);
    }

    /**
     * Price of the order
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Minimum fill quantity for orders
     *
     * @return the value
     */
    public long minQty() {
        return Codec.getIntLE(buffer, offset + MIN_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Portion of OrderQty to display. Used for iceberg orders and hidden orders
     *
     * @return the value
     */
    public long maxFloor() {
        return Codec.getIntLE(buffer, offset + MAX_FLOOR_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Defines the portion of OrderQty (38) that is naked
     *
     * @return the value
     */
    public long shortSellNakedQty() {
        return Codec.getIntLE(buffer, offset + SHORT_SELL_NAKED_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Defines the portion of OrderQty (38) that is covered
     *
     * @return the value
     */
    public long shortSellCoveredQty() {
        return Codec.getIntLE(buffer, offset + SHORT_SELL_COVERED_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Defines the portion of OrderQty (38) that is owned by the participant who placed the order
     *
     * @return the value
     */
    public long shortSellLongQty() {
        return Codec.getIntLE(buffer, offset + SHORT_SELL_LONG_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Cancel original order if modification fails
     *
     * @return the value, or null when the protocol declares none for {@link #cancelOrigOnRejectRaw()}
     */
    public CancelOrigOnReject cancelOrigOnReject() {
        return CancelOrigOnReject.get(cancelOrigOnRejectRaw());
    }

    /**
     * Cancel original order if modification fails
     *
     * @return the value as it was sent
     */
    public char cancelOrigOnRejectRaw() {
        return (char) (buffer.getByte(offset + CANCEL_ORIG_ON_REJECT_OFFSET) & 0xFF);
    }

    /**
     * Only applicable for TimeInForce (59) = 6 (GTD) orders. Specifies the date on which a GTD order will expire
     *
     * @return the value
     */
    public long expireDate() {
        return Codec.getIntLE(buffer, offset + EXPIRE_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("tradingParticipantId=").append(tradingParticipantId());
        builder.append(", clOrdId=").append(clOrdId());
        ExecInst execInst = execInst();
        if (execInst == null) {
            builder.append(", execInst=").append(execInstRaw());
        }
        else {
            builder.append(", execInst=").append(execInst.name());
        }
        builder.append(", orderQty=").append(orderQty());
        builder.append(", origClOrdId=").append(origClOrdId());
        builder.append(", price=").append(price());
        builder.append(", minQty=").append(minQty());
        builder.append(", maxFloor=").append(maxFloor());
        builder.append(", shortSellNakedQty=").append(shortSellNakedQty());
        builder.append(", shortSellCoveredQty=").append(shortSellCoveredQty());
        builder.append(", shortSellLongQty=").append(shortSellLongQty());
        CancelOrigOnReject cancelOrigOnReject = cancelOrigOnReject();
        if (cancelOrigOnReject == null) {
            builder.append(", cancelOrigOnReject=").append(cancelOrigOnRejectRaw());
        }
        else {
            builder.append(", cancelOrigOnReject=").append(cancelOrigOnReject.name());
        }
        builder.append(", expireDate=").append(expireDate());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
