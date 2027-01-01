package omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_83.messages.application;

import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_83.enums.AlgorithmicIndicator;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_83.enums.BaseLiquidityIndicator;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_83.enums.CancelReason;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_83.enums.Capacity;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_83.enums.ClientId;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_83.enums.ClientQualifiedRole;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_83.enums.DisplayIndicator;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_83.enums.ExecInst;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_83.enums.ExecutorId;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_83.enums.ExecutorQualifiedRole;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_83.enums.ExtExecInst;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_83.enums.IdSource;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_83.enums.InvestorQualifiedRole;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_83.enums.LiquidityProvision;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_83.enums.OrdType;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_83.enums.OrderOrigination;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_83.enums.Side;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_83.enums.TimeInForce;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_83.enums.WaiverType;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_83.types.Codec;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_83.types.Flyweight;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_83.types.Message;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_83.types.TextView;

/**
 * Represents the OrderCancelledV2Message message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Order Cancelled V2 Message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderCancelledV2Message extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Cancelled V 2 Message";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 31;

    /**
     * Where {@link #transactionTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_TIME_OFFSET = 0;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 8;

    /**
     * Where {@link #cancelReason()} starts, from the message's start.
     */
    public static final int CANCEL_REASON_OFFSET = 28;

    /**
     * Where {@link #numberOfReturnBitfields()} starts, from the message's start.
     */
    public static final int NUMBER_OF_RETURN_BITFIELDS_OFFSET = 30;

    /**
     * Where {@link #orderCancelledV2ReturnBitfield1()} starts, from the message's start.
     */
    public static final int ORDER_CANCELLED_V2_RETURN_BITFIELD_1_OFFSET = 31;

    /**
     * The decimal places of {@link #pegDifference()}: its raw integer is the value times ten to this power.
     */
    public static final int PEG_DIFFERENCE_DECIMALS = 4;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * The decimal places of {@link #lastPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PX_DECIMALS = 4;

    /**
     * The decimal places of {@link #displayPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int DISPLAY_PRICE_DECIMALS = 4;

    /**
     * The decimal places of {@link #workingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int WORKING_PRICE_DECIMALS = 4;

    private final TextView clOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView symbolView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView currencyView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView securityIdView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView securityExchangeView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView accountView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView clearingFirmView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView clearingAccountView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView preventMatchView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView origClOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderCancelledV2Message() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire, its optional members that are on it.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     */
    @Override
    public int byteLength() {
        long length = MINIMUM_BYTE_LENGTH;
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderCancelledV2ReturnBitfield1()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderCancelledV2ReturnBitfield2()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderCancelledV2ReturnBitfield3()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderCancelledV2ReturnBitfield4()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderCancelledV2ReturnBitfield5()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderCancelledV2ReturnBitfield6()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderCancelledV2ReturnBitfield7()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderCancelledV2ReturnBitfield8()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderCancelledV2ReturnBitfield9()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderCancelledV2ReturnBitfield10()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderCancelledV2ReturnBitfield11()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderCancelledV2ReturnBitfield12()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderCancelledV2ReturnBitfield13()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderCancelledV2ReturnBitfield14()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderCancelledV2ReturnBitfield15()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderCancelledV2ReturnBitfield16()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderCancelledV2ReturnBitfield17()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderCancelledV2ReturnBitfield18()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderCancelledV2ReturnBitfield19()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasSide()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasPegDifference()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasPrice()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasExecInst()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrdType()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTimeInForce()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasMinQty()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasSymbol()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCurrency()) {
            length += 3;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasIdSource()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasSecurityId()) {
            length += 16;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasSecurityExchange()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCapacity()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasAccount()) {
            length += 16;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasClearingFirm()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasClearingAccount()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasDisplayIndicator()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasMaxFloor()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderQty()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasPreventMatch()) {
            length += 3;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrigClOrdId()) {
            length += 20;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasLeavesQty()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasLastShares()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasLastPx()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasDisplayPrice()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasWorkingPrice()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasBaseLiquidityIndicator()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasExpireTime()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasSecondaryOrderId()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasExtExecInst()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasLiquidityProvision()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasWaiverType()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasClientQualifiedRole()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasClientId()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasInvestorId()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasExecutorId()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderOrigination()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasAlgorithmicIndicator()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasInvestorQualifiedRole()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasExecutorQualifiedRole()) {
            length += 1;
        }
        return (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * The time the event occurred in the Cboe match- ing engine (not the time the message was sent). Nanosecond precision.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactionTime() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_TIME_OFFSET);
    }

    /**
     * Corresponds to ClOrdID (11) in Cboe FIX. Day-unique ID chosen by the client. Characters in the ASCII range 33–126 are allowed, except for comma, semicolon, and pipe (—). A leading tilde (˜) cannot be sent on any ClOrdID and will result in a reject. These are reserved for internal use by Cboe and could be received as a result of a system-generated ClOrdID. If the ClOrdID matches a live order, the order will be rejected as a duplicate. Note: Cboe only enforces uniqueness of ClOrdID values among currently live or- ders, which includes long-lived persisting GTC/GTD orders. However, we strongly recommend that you keep your ClOrdID val- ues at least day-unique.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clOrdId() {
        return clOrdIdView.wrap(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * Reason for the order cancellation. See Reason Codes (§ 8, p. 128) for a list of possible reasons.
     *
     * @return the value, or null when the protocol declares none for {@link #cancelReasonRaw()}
     */
    public CancelReason cancelReason() {
        return CancelReason.get(cancelReasonRaw());
    }

    /**
     * Reason for the order cancellation. See Reason Codes (§ 8, p. 128) for a list of possible reasons.
     *
     * @return the value as it was sent
     */
    public char cancelReasonRaw() {
        return (char) (buffer.getByte(offset + CANCEL_REASON_OFFSET) & 0xFF);
    }

    /**
     * Number of bitfields that follow; the fields they gate are appended.
     *
     * @return the value
     */
    public short numberOfReturnBitfields() {
        return (short) (buffer.getByte(offset + NUMBER_OF_RETURN_BITFIELDS_OFFSET) & 0xFF);
    }

    /**
     * Gets whether {@link #orderCancelledV2ReturnBitfield1()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderCancelledV2ReturnBitfield1() {
        return numberOfReturnBitfields() >= 1L;
    }

    /**
     * BitSet OrderCancelledV2 byte 1.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderCancelledV2ReturnBitfield1()} says it is not on the wire
     */
    public byte orderCancelledV2ReturnBitfield1() {
        if (!hasOrderCancelledV2ReturnBitfield1()) {
            throw new IllegalStateException("Order Cancelled V 2 Return Bitfield 1 is not on the wire");
        }
        return buffer.getByte(offset + ORDER_CANCELLED_V2_RETURN_BITFIELD_1_OFFSET);
    }

    /**
     * Order Cancelled V 2 Return Bitfield 1 Side
     *
     * @return bit 0 of {@link #orderCancelledV2ReturnBitfield1()}
     */
    public boolean orderCancelledV2ReturnBitfield1OrderCancelledV2ReturnBitfield1Side() {
        return (orderCancelledV2ReturnBitfield1() & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 1 Peg Difference
     *
     * @return bit 1 of {@link #orderCancelledV2ReturnBitfield1()}
     */
    public boolean orderCancelledV2ReturnBitfield1OrderCancelledV2ReturnBitfield1PegDifference() {
        return ((orderCancelledV2ReturnBitfield1() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 1 Price
     *
     * @return bit 2 of {@link #orderCancelledV2ReturnBitfield1()}
     */
    public boolean orderCancelledV2ReturnBitfield1OrderCancelledV2ReturnBitfield1Price() {
        return ((orderCancelledV2ReturnBitfield1() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 1 Exec Inst
     *
     * @return bit 3 of {@link #orderCancelledV2ReturnBitfield1()}
     */
    public boolean orderCancelledV2ReturnBitfield1OrderCancelledV2ReturnBitfield1ExecInst() {
        return ((orderCancelledV2ReturnBitfield1() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 1 Ord Type
     *
     * @return bit 4 of {@link #orderCancelledV2ReturnBitfield1()}
     */
    public boolean orderCancelledV2ReturnBitfield1OrderCancelledV2ReturnBitfield1OrdType() {
        return ((orderCancelledV2ReturnBitfield1() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 1 Time In Force
     *
     * @return bit 5 of {@link #orderCancelledV2ReturnBitfield1()}
     */
    public boolean orderCancelledV2ReturnBitfield1OrderCancelledV2ReturnBitfield1TimeInForce() {
        return ((orderCancelledV2ReturnBitfield1() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 1 Min Qty
     *
     * @return bit 6 of {@link #orderCancelledV2ReturnBitfield1()}
     */
    public boolean orderCancelledV2ReturnBitfield1OrderCancelledV2ReturnBitfield1MinQty() {
        return ((orderCancelledV2ReturnBitfield1() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 1 Max Remove Pct
     *
     * @return bit 7 of {@link #orderCancelledV2ReturnBitfield1()}
     */
    public boolean orderCancelledV2ReturnBitfield1OrderCancelledV2ReturnBitfield1MaxRemovePct() {
        return ((orderCancelledV2ReturnBitfield1() >>> 7) & 1L) != 0L;
    }

    /**
     * Gets whether {@link #orderCancelledV2ReturnBitfield2()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderCancelledV2ReturnBitfield2() {
        return numberOfReturnBitfields() >= 2L;
    }

    /**
     * BitSet OrderCancelledV2 byte 2.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderCancelledV2ReturnBitfield2()} says it is not on the wire
     */
    public byte orderCancelledV2ReturnBitfield2() {
        if (!hasOrderCancelledV2ReturnBitfield2()) {
            throw new IllegalStateException("Order Cancelled V 2 Return Bitfield 2 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderCancelledV2ReturnBitfield2());
    }

    /**
     * Order Cancelled V 2 Return Bitfield 2 Symbol
     *
     * @return bit 0 of {@link #orderCancelledV2ReturnBitfield2()}
     */
    public boolean orderCancelledV2ReturnBitfield2OrderCancelledV2ReturnBitfield2Symbol() {
        return (orderCancelledV2ReturnBitfield2() & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 2 Symbol Sfx
     *
     * @return bit 1 of {@link #orderCancelledV2ReturnBitfield2()}
     */
    public boolean orderCancelledV2ReturnBitfield2OrderCancelledV2ReturnBitfield2SymbolSfx() {
        return ((orderCancelledV2ReturnBitfield2() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 2 Currency
     *
     * @return bit 2 of {@link #orderCancelledV2ReturnBitfield2()}
     */
    public boolean orderCancelledV2ReturnBitfield2OrderCancelledV2ReturnBitfield2Currency() {
        return ((orderCancelledV2ReturnBitfield2() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 2 Id Source
     *
     * @return bit 3 of {@link #orderCancelledV2ReturnBitfield2()}
     */
    public boolean orderCancelledV2ReturnBitfield2OrderCancelledV2ReturnBitfield2IdSource() {
        return ((orderCancelledV2ReturnBitfield2() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 2 Security Id
     *
     * @return bit 4 of {@link #orderCancelledV2ReturnBitfield2()}
     */
    public boolean orderCancelledV2ReturnBitfield2OrderCancelledV2ReturnBitfield2SecurityId() {
        return ((orderCancelledV2ReturnBitfield2() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 2 Security Exchange
     *
     * @return bit 5 of {@link #orderCancelledV2ReturnBitfield2()}
     */
    public boolean orderCancelledV2ReturnBitfield2OrderCancelledV2ReturnBitfield2SecurityExchange() {
        return ((orderCancelledV2ReturnBitfield2() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 2 Capacity
     *
     * @return bit 6 of {@link #orderCancelledV2ReturnBitfield2()}
     */
    public boolean orderCancelledV2ReturnBitfield2OrderCancelledV2ReturnBitfield2Capacity() {
        return ((orderCancelledV2ReturnBitfield2() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 2 Contra Trader
     *
     * @return bit 7 of {@link #orderCancelledV2ReturnBitfield2()}
     */
    public boolean orderCancelledV2ReturnBitfield2OrderCancelledV2ReturnBitfield2ContraTrader() {
        return ((orderCancelledV2ReturnBitfield2() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderCancelledV2ReturnBitfield2() {
        return 31 + (hasOrderCancelledV2ReturnBitfield1() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderCancelledV2ReturnBitfield3()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderCancelledV2ReturnBitfield3() {
        return numberOfReturnBitfields() >= 3L;
    }

    /**
     * BitSet OrderCancelledV2 byte 3.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderCancelledV2ReturnBitfield3()} says it is not on the wire
     */
    public byte orderCancelledV2ReturnBitfield3() {
        if (!hasOrderCancelledV2ReturnBitfield3()) {
            throw new IllegalStateException("Order Cancelled V 2 Return Bitfield 3 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderCancelledV2ReturnBitfield3());
    }

    /**
     * Order Cancelled V 2 Return Bitfield 3 Account
     *
     * @return bit 0 of {@link #orderCancelledV2ReturnBitfield3()}
     */
    public boolean orderCancelledV2ReturnBitfield3OrderCancelledV2ReturnBitfield3Account() {
        return (orderCancelledV2ReturnBitfield3() & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 3 Clearing Firm
     *
     * @return bit 1 of {@link #orderCancelledV2ReturnBitfield3()}
     */
    public boolean orderCancelledV2ReturnBitfield3OrderCancelledV2ReturnBitfield3ClearingFirm() {
        return ((orderCancelledV2ReturnBitfield3() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 3 Clearing Account
     *
     * @return bit 2 of {@link #orderCancelledV2ReturnBitfield3()}
     */
    public boolean orderCancelledV2ReturnBitfield3OrderCancelledV2ReturnBitfield3ClearingAccount() {
        return ((orderCancelledV2ReturnBitfield3() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 3 Display Indicator
     *
     * @return bit 3 of {@link #orderCancelledV2ReturnBitfield3()}
     */
    public boolean orderCancelledV2ReturnBitfield3OrderCancelledV2ReturnBitfield3DisplayIndicator() {
        return ((orderCancelledV2ReturnBitfield3() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 3 Max Floor
     *
     * @return bit 4 of {@link #orderCancelledV2ReturnBitfield3()}
     */
    public boolean orderCancelledV2ReturnBitfield3OrderCancelledV2ReturnBitfield3MaxFloor() {
        return ((orderCancelledV2ReturnBitfield3() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 3 Discretion Amount
     *
     * @return bit 5 of {@link #orderCancelledV2ReturnBitfield3()}
     */
    public boolean orderCancelledV2ReturnBitfield3OrderCancelledV2ReturnBitfield3DiscretionAmount() {
        return ((orderCancelledV2ReturnBitfield3() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 3 Order Qty
     *
     * @return bit 6 of {@link #orderCancelledV2ReturnBitfield3()}
     */
    public boolean orderCancelledV2ReturnBitfield3OrderCancelledV2ReturnBitfield3OrderQty() {
        return ((orderCancelledV2ReturnBitfield3() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 3 Prevent Match
     *
     * @return bit 7 of {@link #orderCancelledV2ReturnBitfield3()}
     */
    public boolean orderCancelledV2ReturnBitfield3OrderCancelledV2ReturnBitfield3PreventMatch() {
        return ((orderCancelledV2ReturnBitfield3() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderCancelledV2ReturnBitfield3() {
        return 31 + (hasOrderCancelledV2ReturnBitfield1() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield2() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderCancelledV2ReturnBitfield4()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderCancelledV2ReturnBitfield4() {
        return numberOfReturnBitfields() >= 4L;
    }

    /**
     * BitSet OrderCancelledV2 byte 4.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderCancelledV2ReturnBitfield4()} says it is not on the wire
     */
    public byte orderCancelledV2ReturnBitfield4() {
        if (!hasOrderCancelledV2ReturnBitfield4()) {
            throw new IllegalStateException("Order Cancelled V 2 Return Bitfield 4 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderCancelledV2ReturnBitfield4());
    }

    /**
     * Order Cancelled V 2 Return Bitfield 4 Maturity Date
     *
     * @return bit 0 of {@link #orderCancelledV2ReturnBitfield4()}
     */
    public boolean orderCancelledV2ReturnBitfield4OrderCancelledV2ReturnBitfield4MaturityDate() {
        return (orderCancelledV2ReturnBitfield4() & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 4 Strike Price
     *
     * @return bit 1 of {@link #orderCancelledV2ReturnBitfield4()}
     */
    public boolean orderCancelledV2ReturnBitfield4OrderCancelledV2ReturnBitfield4StrikePrice() {
        return ((orderCancelledV2ReturnBitfield4() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 4 Put Or Call
     *
     * @return bit 2 of {@link #orderCancelledV2ReturnBitfield4()}
     */
    public boolean orderCancelledV2ReturnBitfield4OrderCancelledV2ReturnBitfield4PutOrCall() {
        return ((orderCancelledV2ReturnBitfield4() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 4 Open Close
     *
     * @return bit 3 of {@link #orderCancelledV2ReturnBitfield4()}
     */
    public boolean orderCancelledV2ReturnBitfield4OrderCancelledV2ReturnBitfield4OpenClose() {
        return ((orderCancelledV2ReturnBitfield4() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 4 Cl Ord Id Batch
     *
     * @return bit 4 of {@link #orderCancelledV2ReturnBitfield4()}
     */
    public boolean orderCancelledV2ReturnBitfield4OrderCancelledV2ReturnBitfield4ClOrdIdBatch() {
        return ((orderCancelledV2ReturnBitfield4() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 4 Corrected Size
     *
     * @return bit 5 of {@link #orderCancelledV2ReturnBitfield4()}
     */
    public boolean orderCancelledV2ReturnBitfield4OrderCancelledV2ReturnBitfield4CorrectedSize() {
        return ((orderCancelledV2ReturnBitfield4() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 4 Party Id
     *
     * @return bit 6 of {@link #orderCancelledV2ReturnBitfield4()}
     */
    public boolean orderCancelledV2ReturnBitfield4OrderCancelledV2ReturnBitfield4PartyId() {
        return ((orderCancelledV2ReturnBitfield4() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 4 Access Fee
     *
     * @return bit 7 of {@link #orderCancelledV2ReturnBitfield4()}
     */
    public boolean orderCancelledV2ReturnBitfield4OrderCancelledV2ReturnBitfield4AccessFee() {
        return ((orderCancelledV2ReturnBitfield4() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderCancelledV2ReturnBitfield4() {
        return 31 + (hasOrderCancelledV2ReturnBitfield1() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield2() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield3() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderCancelledV2ReturnBitfield5()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderCancelledV2ReturnBitfield5() {
        return numberOfReturnBitfields() >= 5L;
    }

    /**
     * BitSet OrderCancelledV2 byte 5.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderCancelledV2ReturnBitfield5()} says it is not on the wire
     */
    public byte orderCancelledV2ReturnBitfield5() {
        if (!hasOrderCancelledV2ReturnBitfield5()) {
            throw new IllegalStateException("Order Cancelled V 2 Return Bitfield 5 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderCancelledV2ReturnBitfield5());
    }

    /**
     * Order Cancelled V 2 Return Bitfield 5 Orig Cl Ord Id
     *
     * @return bit 0 of {@link #orderCancelledV2ReturnBitfield5()}
     */
    public boolean orderCancelledV2ReturnBitfield5OrderCancelledV2ReturnBitfield5OrigClOrdId() {
        return (orderCancelledV2ReturnBitfield5() & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 5 Leaves Qty
     *
     * @return bit 1 of {@link #orderCancelledV2ReturnBitfield5()}
     */
    public boolean orderCancelledV2ReturnBitfield5OrderCancelledV2ReturnBitfield5LeavesQty() {
        return ((orderCancelledV2ReturnBitfield5() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 5 Last Shares
     *
     * @return bit 2 of {@link #orderCancelledV2ReturnBitfield5()}
     */
    public boolean orderCancelledV2ReturnBitfield5OrderCancelledV2ReturnBitfield5LastShares() {
        return ((orderCancelledV2ReturnBitfield5() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 5 Last Px
     *
     * @return bit 3 of {@link #orderCancelledV2ReturnBitfield5()}
     */
    public boolean orderCancelledV2ReturnBitfield5OrderCancelledV2ReturnBitfield5LastPx() {
        return ((orderCancelledV2ReturnBitfield5() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 5 Display Price
     *
     * @return bit 4 of {@link #orderCancelledV2ReturnBitfield5()}
     */
    public boolean orderCancelledV2ReturnBitfield5OrderCancelledV2ReturnBitfield5DisplayPrice() {
        return ((orderCancelledV2ReturnBitfield5() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 5 Working Price
     *
     * @return bit 5 of {@link #orderCancelledV2ReturnBitfield5()}
     */
    public boolean orderCancelledV2ReturnBitfield5OrderCancelledV2ReturnBitfield5WorkingPrice() {
        return ((orderCancelledV2ReturnBitfield5() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 5 Base Liquidity Indicator
     *
     * @return bit 6 of {@link #orderCancelledV2ReturnBitfield5()}
     */
    public boolean orderCancelledV2ReturnBitfield5OrderCancelledV2ReturnBitfield5BaseLiquidityIndicator() {
        return ((orderCancelledV2ReturnBitfield5() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 5 Expire Time
     *
     * @return bit 7 of {@link #orderCancelledV2ReturnBitfield5()}
     */
    public boolean orderCancelledV2ReturnBitfield5OrderCancelledV2ReturnBitfield5ExpireTime() {
        return ((orderCancelledV2ReturnBitfield5() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderCancelledV2ReturnBitfield5() {
        return 31 + (hasOrderCancelledV2ReturnBitfield1() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield2() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield3() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield4() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderCancelledV2ReturnBitfield6()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderCancelledV2ReturnBitfield6() {
        return numberOfReturnBitfields() >= 6L;
    }

    /**
     * BitSet OrderCancelledV2 byte 6.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderCancelledV2ReturnBitfield6()} says it is not on the wire
     */
    public byte orderCancelledV2ReturnBitfield6() {
        if (!hasOrderCancelledV2ReturnBitfield6()) {
            throw new IllegalStateException("Order Cancelled V 2 Return Bitfield 6 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderCancelledV2ReturnBitfield6());
    }

    /**
     * Order Cancelled V 2 Return Bitfield 6 Secondary Order Id
     *
     * @return bit 0 of {@link #orderCancelledV2ReturnBitfield6()}
     */
    public boolean orderCancelledV2ReturnBitfield6OrderCancelledV2ReturnBitfield6SecondaryOrderId() {
        return (orderCancelledV2ReturnBitfield6() & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 6 Ccp
     *
     * @return bit 1 of {@link #orderCancelledV2ReturnBitfield6()}
     */
    public boolean orderCancelledV2ReturnBitfield6OrderCancelledV2ReturnBitfield6Ccp() {
        return ((orderCancelledV2ReturnBitfield6() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 6 Contra Capacity
     *
     * @return bit 2 of {@link #orderCancelledV2ReturnBitfield6()}
     */
    public boolean orderCancelledV2ReturnBitfield6OrderCancelledV2ReturnBitfield6ContraCapacity() {
        return ((orderCancelledV2ReturnBitfield6() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 6 Attributed Quote
     *
     * @return bit 3 of {@link #orderCancelledV2ReturnBitfield6()}
     */
    public boolean orderCancelledV2ReturnBitfield6OrderCancelledV2ReturnBitfield6AttributedQuote() {
        return ((orderCancelledV2ReturnBitfield6() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 6 Ext Exec Inst
     *
     * @return bit 4 of {@link #orderCancelledV2ReturnBitfield6()}
     */
    public boolean orderCancelledV2ReturnBitfield6OrderCancelledV2ReturnBitfield6ExtExecInst() {
        return ((orderCancelledV2ReturnBitfield6() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 6 Bulk Order Ids
     *
     * @return bit 5 of {@link #orderCancelledV2ReturnBitfield6()}
     */
    public boolean orderCancelledV2ReturnBitfield6OrderCancelledV2ReturnBitfield6BulkOrderIds() {
        return ((orderCancelledV2ReturnBitfield6() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 6 Bulk Reject Reasons
     *
     * @return bit 6 of {@link #orderCancelledV2ReturnBitfield6()}
     */
    public boolean orderCancelledV2ReturnBitfield6OrderCancelledV2ReturnBitfield6BulkRejectReasons() {
        return ((orderCancelledV2ReturnBitfield6() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 6 Party Role
     *
     * @return bit 7 of {@link #orderCancelledV2ReturnBitfield6()}
     */
    public boolean orderCancelledV2ReturnBitfield6OrderCancelledV2ReturnBitfield6PartyRole() {
        return ((orderCancelledV2ReturnBitfield6() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderCancelledV2ReturnBitfield6() {
        return 31 + (hasOrderCancelledV2ReturnBitfield1() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield2() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield3() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield4() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield5() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderCancelledV2ReturnBitfield7()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderCancelledV2ReturnBitfield7() {
        return numberOfReturnBitfields() >= 7L;
    }

    /**
     * BitSet OrderCancelledV2 byte 7.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderCancelledV2ReturnBitfield7()} says it is not on the wire
     */
    public byte orderCancelledV2ReturnBitfield7() {
        if (!hasOrderCancelledV2ReturnBitfield7()) {
            throw new IllegalStateException("Order Cancelled V 2 Return Bitfield 7 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderCancelledV2ReturnBitfield7());
    }

    /**
     * Order Cancelled V 2 Return Bitfield 7 Sub Liquidity Indicator
     *
     * @return bit 0 of {@link #orderCancelledV2ReturnBitfield7()}
     */
    public boolean orderCancelledV2ReturnBitfield7OrderCancelledV2ReturnBitfield7SubLiquidityIndicator() {
        return (orderCancelledV2ReturnBitfield7() & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 7 Trade Report Type Return
     *
     * @return bit 1 of {@link #orderCancelledV2ReturnBitfield7()}
     */
    public boolean orderCancelledV2ReturnBitfield7OrderCancelledV2ReturnBitfield7TradeReportTypeReturn() {
        return ((orderCancelledV2ReturnBitfield7() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 7 Trade Publish Ind Return
     *
     * @return bit 2 of {@link #orderCancelledV2ReturnBitfield7()}
     */
    public boolean orderCancelledV2ReturnBitfield7OrderCancelledV2ReturnBitfield7TradePublishIndReturn() {
        return ((orderCancelledV2ReturnBitfield7() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 7 Text
     *
     * @return bit 3 of {@link #orderCancelledV2ReturnBitfield7()}
     */
    public boolean orderCancelledV2ReturnBitfield7OrderCancelledV2ReturnBitfield7Text() {
        return ((orderCancelledV2ReturnBitfield7() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 7 Bid
     *
     * @return bit 4 of {@link #orderCancelledV2ReturnBitfield7()}
     */
    public boolean orderCancelledV2ReturnBitfield7OrderCancelledV2ReturnBitfield7Bid() {
        return ((orderCancelledV2ReturnBitfield7() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 7 Offer
     *
     * @return bit 5 of {@link #orderCancelledV2ReturnBitfield7()}
     */
    public boolean orderCancelledV2ReturnBitfield7OrderCancelledV2ReturnBitfield7Offer() {
        return ((orderCancelledV2ReturnBitfield7() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 7 Large Size
     *
     * @return bit 6 of {@link #orderCancelledV2ReturnBitfield7()}
     */
    public boolean orderCancelledV2ReturnBitfield7OrderCancelledV2ReturnBitfield7LargeSize() {
        return ((orderCancelledV2ReturnBitfield7() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 7 Last Mkt
     *
     * @return bit 7 of {@link #orderCancelledV2ReturnBitfield7()}
     */
    public boolean orderCancelledV2ReturnBitfield7OrderCancelledV2ReturnBitfield7LastMkt() {
        return ((orderCancelledV2ReturnBitfield7() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderCancelledV2ReturnBitfield7() {
        return 31 + (hasOrderCancelledV2ReturnBitfield1() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield2() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield3() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield4() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield5() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield6() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderCancelledV2ReturnBitfield8()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderCancelledV2ReturnBitfield8() {
        return numberOfReturnBitfields() >= 8L;
    }

    /**
     * BitSet OrderCancelledV2 byte 8.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderCancelledV2ReturnBitfield8()} says it is not on the wire
     */
    public byte orderCancelledV2ReturnBitfield8() {
        if (!hasOrderCancelledV2ReturnBitfield8()) {
            throw new IllegalStateException("Order Cancelled V 2 Return Bitfield 8 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderCancelledV2ReturnBitfield8());
    }

    /**
     * Order Cancelled V 2 Return Bitfield 8 Fee Code
     *
     * @return bit 0 of {@link #orderCancelledV2ReturnBitfield8()}
     */
    public boolean orderCancelledV2ReturnBitfield8OrderCancelledV2ReturnBitfield8FeeCode() {
        return (orderCancelledV2ReturnBitfield8() & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 8 Echo Text
     *
     * @return bit 1 of {@link #orderCancelledV2ReturnBitfield8()}
     */
    public boolean orderCancelledV2ReturnBitfield8OrderCancelledV2ReturnBitfield8EchoText() {
        return ((orderCancelledV2ReturnBitfield8() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 8 Stop Px
     *
     * @return bit 2 of {@link #orderCancelledV2ReturnBitfield8()}
     */
    public boolean orderCancelledV2ReturnBitfield8OrderCancelledV2ReturnBitfield8StopPx() {
        return ((orderCancelledV2ReturnBitfield8() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 8 Routing Inst
     *
     * @return bit 3 of {@link #orderCancelledV2ReturnBitfield8()}
     */
    public boolean orderCancelledV2ReturnBitfield8OrderCancelledV2ReturnBitfield8RoutingInst() {
        return ((orderCancelledV2ReturnBitfield8() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 8 Rout Strategy
     *
     * @return bit 4 of {@link #orderCancelledV2ReturnBitfield8()}
     */
    public boolean orderCancelledV2ReturnBitfield8OrderCancelledV2ReturnBitfield8RoutStrategy() {
        return ((orderCancelledV2ReturnBitfield8() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 8 Route Delivery Method
     *
     * @return bit 5 of {@link #orderCancelledV2ReturnBitfield8()}
     */
    public boolean orderCancelledV2ReturnBitfield8OrderCancelledV2ReturnBitfield8RouteDeliveryMethod() {
        return ((orderCancelledV2ReturnBitfield8() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 8 Ex Destination
     *
     * @return bit 6 of {@link #orderCancelledV2ReturnBitfield8()}
     */
    public boolean orderCancelledV2ReturnBitfield8OrderCancelledV2ReturnBitfield8ExDestination() {
        return ((orderCancelledV2ReturnBitfield8() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 8 Trade Report Ref Id
     *
     * @return bit 7 of {@link #orderCancelledV2ReturnBitfield8()}
     */
    public boolean orderCancelledV2ReturnBitfield8OrderCancelledV2ReturnBitfield8TradeReportRefId() {
        return ((orderCancelledV2ReturnBitfield8() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderCancelledV2ReturnBitfield8() {
        return 31 + (hasOrderCancelledV2ReturnBitfield1() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield2() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield3() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield4() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield5() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield6() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield7() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderCancelledV2ReturnBitfield9()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderCancelledV2ReturnBitfield9() {
        return numberOfReturnBitfields() >= 9L;
    }

    /**
     * BitSet OrderCancelledV2 byte 9.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderCancelledV2ReturnBitfield9()} says it is not on the wire
     */
    public byte orderCancelledV2ReturnBitfield9() {
        if (!hasOrderCancelledV2ReturnBitfield9()) {
            throw new IllegalStateException("Order Cancelled V 2 Return Bitfield 9 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderCancelledV2ReturnBitfield9());
    }

    /**
     * Order Cancelled V 2 Return Bitfield 9 Marketing Fee Code
     *
     * @return bit 0 of {@link #orderCancelledV2ReturnBitfield9()}
     */
    public boolean orderCancelledV2ReturnBitfield9OrderCancelledV2ReturnBitfield9MarketingFeeCode() {
        return (orderCancelledV2ReturnBitfield9() & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 9 Target Party Id
     *
     * @return bit 1 of {@link #orderCancelledV2ReturnBitfield9()}
     */
    public boolean orderCancelledV2ReturnBitfield9OrderCancelledV2ReturnBitfield9TargetPartyId() {
        return ((orderCancelledV2ReturnBitfield9() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 9 Auction Id
     *
     * @return bit 2 of {@link #orderCancelledV2ReturnBitfield9()}
     */
    public boolean orderCancelledV2ReturnBitfield9OrderCancelledV2ReturnBitfield9AuctionId() {
        return ((orderCancelledV2ReturnBitfield9() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 9 Order Category
     *
     * @return bit 3 of {@link #orderCancelledV2ReturnBitfield9()}
     */
    public boolean orderCancelledV2ReturnBitfield9OrderCancelledV2ReturnBitfield9OrderCategory() {
        return ((orderCancelledV2ReturnBitfield9() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 9 Liquidity Provision
     *
     * @return bit 4 of {@link #orderCancelledV2ReturnBitfield9()}
     */
    public boolean orderCancelledV2ReturnBitfield9OrderCancelledV2ReturnBitfield9LiquidityProvision() {
        return ((orderCancelledV2ReturnBitfield9() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 9 Cmta Number
     *
     * @return bit 5 of {@link #orderCancelledV2ReturnBitfield9()}
     */
    public boolean orderCancelledV2ReturnBitfield9OrderCancelledV2ReturnBitfield9CmtaNumber() {
        return ((orderCancelledV2ReturnBitfield9() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 9 Cross Type
     *
     * @return bit 6 of {@link #orderCancelledV2ReturnBitfield9()}
     */
    public boolean orderCancelledV2ReturnBitfield9OrderCancelledV2ReturnBitfield9CrossType() {
        return ((orderCancelledV2ReturnBitfield9() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 9 Cross Prioritization
     *
     * @return bit 7 of {@link #orderCancelledV2ReturnBitfield9()}
     */
    public boolean orderCancelledV2ReturnBitfield9OrderCancelledV2ReturnBitfield9CrossPrioritization() {
        return ((orderCancelledV2ReturnBitfield9() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderCancelledV2ReturnBitfield9() {
        return 31 + (hasOrderCancelledV2ReturnBitfield1() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield2() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield3() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield4() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield5() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield6() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield7() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield8() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderCancelledV2ReturnBitfield10()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderCancelledV2ReturnBitfield10() {
        return numberOfReturnBitfields() >= 10L;
    }

    /**
     * BitSet OrderCancelledV2 byte 10.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderCancelledV2ReturnBitfield10()} says it is not on the wire
     */
    public byte orderCancelledV2ReturnBitfield10() {
        if (!hasOrderCancelledV2ReturnBitfield10()) {
            throw new IllegalStateException("Order Cancelled V 2 Return Bitfield 10 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderCancelledV2ReturnBitfield10());
    }

    /**
     * Order Cancelled V 2 Return Bitfield 10 Cross Id
     *
     * @return bit 0 of {@link #orderCancelledV2ReturnBitfield10()}
     */
    public boolean orderCancelledV2ReturnBitfield10OrderCancelledV2ReturnBitfield10CrossId() {
        return (orderCancelledV2ReturnBitfield10() & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 10 Alloc Qty
     *
     * @return bit 1 of {@link #orderCancelledV2ReturnBitfield10()}
     */
    public boolean orderCancelledV2ReturnBitfield10OrderCancelledV2ReturnBitfield10AllocQty() {
        return ((orderCancelledV2ReturnBitfield10() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 10 Give Up Firm Id
     *
     * @return bit 2 of {@link #orderCancelledV2ReturnBitfield10()}
     */
    public boolean orderCancelledV2ReturnBitfield10OrderCancelledV2ReturnBitfield10GiveUpFirmId() {
        return ((orderCancelledV2ReturnBitfield10() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 10 Routing Firm Id
     *
     * @return bit 3 of {@link #orderCancelledV2ReturnBitfield10()}
     */
    public boolean orderCancelledV2ReturnBitfield10OrderCancelledV2ReturnBitfield10RoutingFirmId() {
        return ((orderCancelledV2ReturnBitfield10() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 10 Waiver Type
     *
     * @return bit 4 of {@link #orderCancelledV2ReturnBitfield10()}
     */
    public boolean orderCancelledV2ReturnBitfield10OrderCancelledV2ReturnBitfield10WaiverType() {
        return ((orderCancelledV2ReturnBitfield10() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 10 Cross Exclusion Indicator
     *
     * @return bit 5 of {@link #orderCancelledV2ReturnBitfield10()}
     */
    public boolean orderCancelledV2ReturnBitfield10OrderCancelledV2ReturnBitfield10CrossExclusionIndicator() {
        return ((orderCancelledV2ReturnBitfield10() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 10 Price Formation
     *
     * @return bit 6 of {@link #orderCancelledV2ReturnBitfield10()}
     */
    public boolean orderCancelledV2ReturnBitfield10OrderCancelledV2ReturnBitfield10PriceFormation() {
        return ((orderCancelledV2ReturnBitfield10() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 10 Client Qualified Role
     *
     * @return bit 7 of {@link #orderCancelledV2ReturnBitfield10()}
     */
    public boolean orderCancelledV2ReturnBitfield10OrderCancelledV2ReturnBitfield10ClientQualifiedRole() {
        return ((orderCancelledV2ReturnBitfield10() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderCancelledV2ReturnBitfield10() {
        return 31 + (hasOrderCancelledV2ReturnBitfield1() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield2() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield3() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield4() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield5() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield6() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield7() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield8() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield9() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderCancelledV2ReturnBitfield11()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderCancelledV2ReturnBitfield11() {
        return numberOfReturnBitfields() >= 11L;
    }

    /**
     * BitSet OrderCancelledV2 byte 11.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderCancelledV2ReturnBitfield11()} says it is not on the wire
     */
    public byte orderCancelledV2ReturnBitfield11() {
        if (!hasOrderCancelledV2ReturnBitfield11()) {
            throw new IllegalStateException("Order Cancelled V 2 Return Bitfield 11 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderCancelledV2ReturnBitfield11());
    }

    /**
     * Order Cancelled V 2 Return Bitfield 11 Client Id
     *
     * @return bit 0 of {@link #orderCancelledV2ReturnBitfield11()}
     */
    public boolean orderCancelledV2ReturnBitfield11OrderCancelledV2ReturnBitfield11ClientId() {
        return (orderCancelledV2ReturnBitfield11() & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 11 Investor Id
     *
     * @return bit 1 of {@link #orderCancelledV2ReturnBitfield11()}
     */
    public boolean orderCancelledV2ReturnBitfield11OrderCancelledV2ReturnBitfield11InvestorId() {
        return ((orderCancelledV2ReturnBitfield11() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 11 Executor Id
     *
     * @return bit 2 of {@link #orderCancelledV2ReturnBitfield11()}
     */
    public boolean orderCancelledV2ReturnBitfield11OrderCancelledV2ReturnBitfield11ExecutorId() {
        return ((orderCancelledV2ReturnBitfield11() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 11 Order Origination
     *
     * @return bit 3 of {@link #orderCancelledV2ReturnBitfield11()}
     */
    public boolean orderCancelledV2ReturnBitfield11OrderCancelledV2ReturnBitfield11OrderOrigination() {
        return ((orderCancelledV2ReturnBitfield11() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 11 Algorithmic Indicator
     *
     * @return bit 4 of {@link #orderCancelledV2ReturnBitfield11()}
     */
    public boolean orderCancelledV2ReturnBitfield11OrderCancelledV2ReturnBitfield11AlgorithmicIndicator() {
        return ((orderCancelledV2ReturnBitfield11() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 11 Deferral Reason
     *
     * @return bit 5 of {@link #orderCancelledV2ReturnBitfield11()}
     */
    public boolean orderCancelledV2ReturnBitfield11OrderCancelledV2ReturnBitfield11DeferralReason() {
        return ((orderCancelledV2ReturnBitfield11() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 11 Investor Qualified Role
     *
     * @return bit 6 of {@link #orderCancelledV2ReturnBitfield11()}
     */
    public boolean orderCancelledV2ReturnBitfield11OrderCancelledV2ReturnBitfield11InvestorQualifiedRole() {
        return ((orderCancelledV2ReturnBitfield11() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 11 Executor Qualified Role
     *
     * @return bit 7 of {@link #orderCancelledV2ReturnBitfield11()}
     */
    public boolean orderCancelledV2ReturnBitfield11OrderCancelledV2ReturnBitfield11ExecutorQualifiedRole() {
        return ((orderCancelledV2ReturnBitfield11() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderCancelledV2ReturnBitfield11() {
        return 31 + (hasOrderCancelledV2ReturnBitfield1() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield2() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield3() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield4() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield5() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield6() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield7() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield8() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield9() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield10() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderCancelledV2ReturnBitfield12()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderCancelledV2ReturnBitfield12() {
        return numberOfReturnBitfields() >= 12L;
    }

    /**
     * BitSet OrderCancelledV2 byte 12.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderCancelledV2ReturnBitfield12()} says it is not on the wire
     */
    public byte orderCancelledV2ReturnBitfield12() {
        if (!hasOrderCancelledV2ReturnBitfield12()) {
            throw new IllegalStateException("Order Cancelled V 2 Return Bitfield 12 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderCancelledV2ReturnBitfield12());
    }

    /**
     * Order Cancelled V 2 Return Bitfield 12 Cti Code
     *
     * @return bit 0 of {@link #orderCancelledV2ReturnBitfield12()}
     */
    public boolean orderCancelledV2ReturnBitfield12OrderCancelledV2ReturnBitfield12CtiCode() {
        return (orderCancelledV2ReturnBitfield12() & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 12 Manual Order Indicator
     *
     * @return bit 1 of {@link #orderCancelledV2ReturnBitfield12()}
     */
    public boolean orderCancelledV2ReturnBitfield12OrderCancelledV2ReturnBitfield12ManualOrderIndicator() {
        return ((orderCancelledV2ReturnBitfield12() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 12 Operator Id
     *
     * @return bit 2 of {@link #orderCancelledV2ReturnBitfield12()}
     */
    public boolean orderCancelledV2ReturnBitfield12OrderCancelledV2ReturnBitfield12OperatorId() {
        return ((orderCancelledV2ReturnBitfield12() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 12 Trade Date
     *
     * @return bit 3 of {@link #orderCancelledV2ReturnBitfield12()}
     */
    public boolean orderCancelledV2ReturnBitfield12OrderCancelledV2ReturnBitfield12TradeDate() {
        return ((orderCancelledV2ReturnBitfield12() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 12 Clearing Price
     *
     * @return bit 4 of {@link #orderCancelledV2ReturnBitfield12()}
     */
    public boolean orderCancelledV2ReturnBitfield12OrderCancelledV2ReturnBitfield12ClearingPrice() {
        return ((orderCancelledV2ReturnBitfield12() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 12 Clearing Size
     *
     * @return bit 5 of {@link #orderCancelledV2ReturnBitfield12()}
     */
    public boolean orderCancelledV2ReturnBitfield12OrderCancelledV2ReturnBitfield12ClearingSize() {
        return ((orderCancelledV2ReturnBitfield12() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 12 Clearing Symbol
     *
     * @return bit 6 of {@link #orderCancelledV2ReturnBitfield12()}
     */
    public boolean orderCancelledV2ReturnBitfield12OrderCancelledV2ReturnBitfield12ClearingSymbol() {
        return ((orderCancelledV2ReturnBitfield12() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 12 Clearing Optional Data
     *
     * @return bit 7 of {@link #orderCancelledV2ReturnBitfield12()}
     */
    public boolean orderCancelledV2ReturnBitfield12OrderCancelledV2ReturnBitfield12ClearingOptionalData() {
        return ((orderCancelledV2ReturnBitfield12() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderCancelledV2ReturnBitfield12() {
        return 31 + (hasOrderCancelledV2ReturnBitfield1() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield2() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield3() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield4() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield5() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield6() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield7() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield8() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield9() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield10() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield11() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderCancelledV2ReturnBitfield13()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderCancelledV2ReturnBitfield13() {
        return numberOfReturnBitfields() >= 13L;
    }

    /**
     * BitSet OrderCancelledV2 byte 13.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderCancelledV2ReturnBitfield13()} says it is not on the wire
     */
    public byte orderCancelledV2ReturnBitfield13() {
        if (!hasOrderCancelledV2ReturnBitfield13()) {
            throw new IllegalStateException("Order Cancelled V 2 Return Bitfield 13 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderCancelledV2ReturnBitfield13());
    }

    /**
     * Order Cancelled V 2 Return Bitfield 13 Cum Qty
     *
     * @return bit 0 of {@link #orderCancelledV2ReturnBitfield13()}
     */
    public boolean orderCancelledV2ReturnBitfield13OrderCancelledV2ReturnBitfield13CumQty() {
        return (orderCancelledV2ReturnBitfield13() & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 13 Day Order Qty
     *
     * @return bit 1 of {@link #orderCancelledV2ReturnBitfield13()}
     */
    public boolean orderCancelledV2ReturnBitfield13OrderCancelledV2ReturnBitfield13DayOrderQty() {
        return ((orderCancelledV2ReturnBitfield13() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 13 Day Cum Qty
     *
     * @return bit 2 of {@link #orderCancelledV2ReturnBitfield13()}
     */
    public boolean orderCancelledV2ReturnBitfield13OrderCancelledV2ReturnBitfield13DayCumQty() {
        return ((orderCancelledV2ReturnBitfield13() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 13 Avg Px
     *
     * @return bit 3 of {@link #orderCancelledV2ReturnBitfield13()}
     */
    public boolean orderCancelledV2ReturnBitfield13OrderCancelledV2ReturnBitfield13AvgPx() {
        return ((orderCancelledV2ReturnBitfield13() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 13 Day Avg Px
     *
     * @return bit 4 of {@link #orderCancelledV2ReturnBitfield13()}
     */
    public boolean orderCancelledV2ReturnBitfield13OrderCancelledV2ReturnBitfield13DayAvgPx() {
        return ((orderCancelledV2ReturnBitfield13() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 13 Pending Status
     *
     * @return bit 5 of {@link #orderCancelledV2ReturnBitfield13()}
     */
    public boolean orderCancelledV2ReturnBitfield13OrderCancelledV2ReturnBitfield13PendingStatus() {
        return ((orderCancelledV2ReturnBitfield13() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 13 Drill Thru Protection
     *
     * @return bit 6 of {@link #orderCancelledV2ReturnBitfield13()}
     */
    public boolean orderCancelledV2ReturnBitfield13OrderCancelledV2ReturnBitfield13DrillThruProtection() {
        return ((orderCancelledV2ReturnBitfield13() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 13 Multileg Reporting Type
     *
     * @return bit 7 of {@link #orderCancelledV2ReturnBitfield13()}
     */
    public boolean orderCancelledV2ReturnBitfield13OrderCancelledV2ReturnBitfield13MultilegReportingType() {
        return ((orderCancelledV2ReturnBitfield13() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderCancelledV2ReturnBitfield13() {
        return 31 + (hasOrderCancelledV2ReturnBitfield1() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield2() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield3() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield4() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield5() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield6() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield7() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield8() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield9() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield10() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield11() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield12() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderCancelledV2ReturnBitfield14()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderCancelledV2ReturnBitfield14() {
        return numberOfReturnBitfields() >= 14L;
    }

    /**
     * BitSet OrderCancelledV2 byte 14.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderCancelledV2ReturnBitfield14()} says it is not on the wire
     */
    public byte orderCancelledV2ReturnBitfield14() {
        if (!hasOrderCancelledV2ReturnBitfield14()) {
            throw new IllegalStateException("Order Cancelled V 2 Return Bitfield 14 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderCancelledV2ReturnBitfield14());
    }

    /**
     * Order Cancelled V 2 Return Bitfield 14 Leg Cfi Code
     *
     * @return bit 0 of {@link #orderCancelledV2ReturnBitfield14()}
     */
    public boolean orderCancelledV2ReturnBitfield14OrderCancelledV2ReturnBitfield14LegCfiCode() {
        return (orderCancelledV2ReturnBitfield14() & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 14 Leg Maturity Date
     *
     * @return bit 1 of {@link #orderCancelledV2ReturnBitfield14()}
     */
    public boolean orderCancelledV2ReturnBitfield14OrderCancelledV2ReturnBitfield14LegMaturityDate() {
        return ((orderCancelledV2ReturnBitfield14() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 14 Leg Strike Price
     *
     * @return bit 2 of {@link #orderCancelledV2ReturnBitfield14()}
     */
    public boolean orderCancelledV2ReturnBitfield14OrderCancelledV2ReturnBitfield14LegStrikePrice() {
        return ((orderCancelledV2ReturnBitfield14() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 14 Quote Room Id
     *
     * @return bit 3 of {@link #orderCancelledV2ReturnBitfield14()}
     */
    public boolean orderCancelledV2ReturnBitfield14OrderCancelledV2ReturnBitfield14QuoteRoomId() {
        return ((orderCancelledV2ReturnBitfield14() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 14 Secondary Exec Id
     *
     * @return bit 4 of {@link #orderCancelledV2ReturnBitfield14()}
     */
    public boolean orderCancelledV2ReturnBitfield14OrderCancelledV2ReturnBitfield14SecondaryExecId() {
        return ((orderCancelledV2ReturnBitfield14() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 14 User Request Id
     *
     * @return bit 5 of {@link #orderCancelledV2ReturnBitfield14()}
     */
    public boolean orderCancelledV2ReturnBitfield14OrderCancelledV2ReturnBitfield14UserRequestId() {
        return ((orderCancelledV2ReturnBitfield14() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 14 Username
     *
     * @return bit 6 of {@link #orderCancelledV2ReturnBitfield14()}
     */
    public boolean orderCancelledV2ReturnBitfield14OrderCancelledV2ReturnBitfield14Username() {
        return ((orderCancelledV2ReturnBitfield14() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 14 User Status
     *
     * @return bit 7 of {@link #orderCancelledV2ReturnBitfield14()}
     */
    public boolean orderCancelledV2ReturnBitfield14OrderCancelledV2ReturnBitfield14UserStatus() {
        return ((orderCancelledV2ReturnBitfield14() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderCancelledV2ReturnBitfield14() {
        return 31 + (hasOrderCancelledV2ReturnBitfield1() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield2() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield3() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield4() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield5() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield6() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield7() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield8() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield9() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield10() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield11() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield12() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield13() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderCancelledV2ReturnBitfield15()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderCancelledV2ReturnBitfield15() {
        return numberOfReturnBitfields() >= 15L;
    }

    /**
     * BitSet OrderCancelledV2 byte 15.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderCancelledV2ReturnBitfield15()} says it is not on the wire
     */
    public byte orderCancelledV2ReturnBitfield15() {
        if (!hasOrderCancelledV2ReturnBitfield15()) {
            throw new IllegalStateException("Order Cancelled V 2 Return Bitfield 15 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderCancelledV2ReturnBitfield15());
    }

    /**
     * Order Cancelled V 2 Return Bitfield 15 Trade Reporting Indicator
     *
     * @return bit 0 of {@link #orderCancelledV2ReturnBitfield15()}
     */
    public boolean orderCancelledV2ReturnBitfield15OrderCancelledV2ReturnBitfield15TradeReportingIndicator() {
        return (orderCancelledV2ReturnBitfield15() & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 15 Equity Party Id
     *
     * @return bit 1 of {@link #orderCancelledV2ReturnBitfield15()}
     */
    public boolean orderCancelledV2ReturnBitfield15OrderCancelledV2ReturnBitfield15EquityPartyId() {
        return ((orderCancelledV2ReturnBitfield15() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 15 Equity Nbbo Protect
     *
     * @return bit 2 of {@link #orderCancelledV2ReturnBitfield15()}
     */
    public boolean orderCancelledV2ReturnBitfield15OrderCancelledV2ReturnBitfield15EquityNbboProtect() {
        return ((orderCancelledV2ReturnBitfield15() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 15 Mass Cancel Id
     *
     * @return bit 3 of {@link #orderCancelledV2ReturnBitfield15()}
     */
    public boolean orderCancelledV2ReturnBitfield15OrderCancelledV2ReturnBitfield15MassCancelId() {
        return ((orderCancelledV2ReturnBitfield15() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 15 Trade Publish Ind
     *
     * @return bit 4 of {@link #orderCancelledV2ReturnBitfield15()}
     */
    public boolean orderCancelledV2ReturnBitfield15OrderCancelledV2ReturnBitfield15TradePublishInd() {
        return ((orderCancelledV2ReturnBitfield15() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 15 Report Time
     *
     * @return bit 5 of {@link #orderCancelledV2ReturnBitfield15()}
     */
    public boolean orderCancelledV2ReturnBitfield15OrderCancelledV2ReturnBitfield15ReportTime() {
        return ((orderCancelledV2ReturnBitfield15() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 15 Leg Symbol Sfx
     *
     * @return bit 6 of {@link #orderCancelledV2ReturnBitfield15()}
     */
    public boolean orderCancelledV2ReturnBitfield15OrderCancelledV2ReturnBitfield15LegSymbolSfx() {
        return ((orderCancelledV2ReturnBitfield15() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 15 Client Id Attr
     *
     * @return bit 7 of {@link #orderCancelledV2ReturnBitfield15()}
     */
    public boolean orderCancelledV2ReturnBitfield15OrderCancelledV2ReturnBitfield15ClientIdAttr() {
        return ((orderCancelledV2ReturnBitfield15() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderCancelledV2ReturnBitfield15() {
        return 31 + (hasOrderCancelledV2ReturnBitfield1() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield2() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield3() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield4() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield5() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield6() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield7() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield8() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield9() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield10() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield11() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield12() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield13() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield14() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderCancelledV2ReturnBitfield16()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderCancelledV2ReturnBitfield16() {
        return numberOfReturnBitfields() >= 16L;
    }

    /**
     * BitSet OrderCancelledV2 byte 16.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderCancelledV2ReturnBitfield16()} says it is not on the wire
     */
    public byte orderCancelledV2ReturnBitfield16() {
        if (!hasOrderCancelledV2ReturnBitfield16()) {
            throw new IllegalStateException("Order Cancelled V 2 Return Bitfield 16 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderCancelledV2ReturnBitfield16());
    }

    /**
     * Order Cancelled V 2 Return Bitfield 16 Frequent Trader Id
     *
     * @return bit 0 of {@link #orderCancelledV2ReturnBitfield16()}
     */
    public boolean orderCancelledV2ReturnBitfield16OrderCancelledV2ReturnBitfield16FrequentTraderId() {
        return (orderCancelledV2ReturnBitfield16() & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 16 Session Eligibility
     *
     * @return bit 1 of {@link #orderCancelledV2ReturnBitfield16()}
     */
    public boolean orderCancelledV2ReturnBitfield16OrderCancelledV2ReturnBitfield16SessionEligibility() {
        return ((orderCancelledV2ReturnBitfield16() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 16 Combo Order
     *
     * @return bit 2 of {@link #orderCancelledV2ReturnBitfield16()}
     */
    public boolean orderCancelledV2ReturnBitfield16OrderCancelledV2ReturnBitfield16ComboOrder() {
        return ((orderCancelledV2ReturnBitfield16() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 16 Compression
     *
     * @return bit 3 of {@link #orderCancelledV2ReturnBitfield16()}
     */
    public boolean orderCancelledV2ReturnBitfield16OrderCancelledV2ReturnBitfield16Compression() {
        return ((orderCancelledV2ReturnBitfield16() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 16 Floor Destination
     *
     * @return bit 4 of {@link #orderCancelledV2ReturnBitfield16()}
     */
    public boolean orderCancelledV2ReturnBitfield16OrderCancelledV2ReturnBitfield16FloorDestination() {
        return ((orderCancelledV2ReturnBitfield16() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 16 Floor Routing Inst
     *
     * @return bit 5 of {@link #orderCancelledV2ReturnBitfield16()}
     */
    public boolean orderCancelledV2ReturnBitfield16OrderCancelledV2ReturnBitfield16FloorRoutingInst() {
        return ((orderCancelledV2ReturnBitfield16() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 16 Multi Class Spread
     *
     * @return bit 6 of {@link #orderCancelledV2ReturnBitfield16()}
     */
    public boolean orderCancelledV2ReturnBitfield16OrderCancelledV2ReturnBitfield16MultiClassSpread() {
        return ((orderCancelledV2ReturnBitfield16() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 16 Order Origin
     *
     * @return bit 7 of {@link #orderCancelledV2ReturnBitfield16()}
     */
    public boolean orderCancelledV2ReturnBitfield16OrderCancelledV2ReturnBitfield16OrderOrigin() {
        return ((orderCancelledV2ReturnBitfield16() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderCancelledV2ReturnBitfield16() {
        return 31 + (hasOrderCancelledV2ReturnBitfield1() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield2() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield3() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield4() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield5() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield6() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield7() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield8() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield9() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield10() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield11() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield12() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield13() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield14() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield15() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderCancelledV2ReturnBitfield17()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderCancelledV2ReturnBitfield17() {
        return numberOfReturnBitfields() >= 17L;
    }

    /**
     * BitSet OrderCancelledV2 byte 17.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderCancelledV2ReturnBitfield17()} says it is not on the wire
     */
    public byte orderCancelledV2ReturnBitfield17() {
        if (!hasOrderCancelledV2ReturnBitfield17()) {
            throw new IllegalStateException("Order Cancelled V 2 Return Bitfield 17 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderCancelledV2ReturnBitfield17());
    }

    /**
     * Order Cancelled V 2 Return Bitfield 17 Price Type
     *
     * @return bit 0 of {@link #orderCancelledV2ReturnBitfield17()}
     */
    public boolean orderCancelledV2ReturnBitfield17OrderCancelledV2ReturnBitfield17PriceType() {
        return (orderCancelledV2ReturnBitfield17() & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 17 Strategy Id
     *
     * @return bit 1 of {@link #orderCancelledV2ReturnBitfield17()}
     */
    public boolean orderCancelledV2ReturnBitfield17OrderCancelledV2ReturnBitfield17StrategyId() {
        return ((orderCancelledV2ReturnBitfield17() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 17 Trading Session Id
     *
     * @return bit 2 of {@link #orderCancelledV2ReturnBitfield17()}
     */
    public boolean orderCancelledV2ReturnBitfield17OrderCancelledV2ReturnBitfield17TradingSessionId() {
        return ((orderCancelledV2ReturnBitfield17() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 17 Trade Through Alert Type
     *
     * @return bit 3 of {@link #orderCancelledV2ReturnBitfield17()}
     */
    public boolean orderCancelledV2ReturnBitfield17OrderCancelledV2ReturnBitfield17TradeThroughAlertType() {
        return ((orderCancelledV2ReturnBitfield17() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 17 Sender Location Id
     *
     * @return bit 4 of {@link #orderCancelledV2ReturnBitfield17()}
     */
    public boolean orderCancelledV2ReturnBitfield17OrderCancelledV2ReturnBitfield17SenderLocationId() {
        return ((orderCancelledV2ReturnBitfield17() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 17 Floor Trader Acronym
     *
     * @return bit 5 of {@link #orderCancelledV2ReturnBitfield17()}
     */
    public boolean orderCancelledV2ReturnBitfield17OrderCancelledV2ReturnBitfield17FloorTraderAcronym() {
        return ((orderCancelledV2ReturnBitfield17() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 17 Exec Leg Cfi Code
     *
     * @return bit 6 of {@link #orderCancelledV2ReturnBitfield17()}
     */
    public boolean orderCancelledV2ReturnBitfield17OrderCancelledV2ReturnBitfield17ExecLegCfiCode() {
        return ((orderCancelledV2ReturnBitfield17() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 17 Cust Order Handling Inst
     *
     * @return bit 7 of {@link #orderCancelledV2ReturnBitfield17()}
     */
    public boolean orderCancelledV2ReturnBitfield17OrderCancelledV2ReturnBitfield17CustOrderHandlingInst() {
        return ((orderCancelledV2ReturnBitfield17() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderCancelledV2ReturnBitfield17() {
        return 31 + (hasOrderCancelledV2ReturnBitfield1() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield2() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield3() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield4() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield5() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield6() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield7() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield8() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield9() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield10() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield11() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield12() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield13() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield14() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield15() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield16() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderCancelledV2ReturnBitfield18()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderCancelledV2ReturnBitfield18() {
        return numberOfReturnBitfields() >= 18L;
    }

    /**
     * BitSet OrderCancelledV2 byte 18.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderCancelledV2ReturnBitfield18()} says it is not on the wire
     */
    public byte orderCancelledV2ReturnBitfield18() {
        if (!hasOrderCancelledV2ReturnBitfield18()) {
            throw new IllegalStateException("Order Cancelled V 2 Return Bitfield 18 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderCancelledV2ReturnBitfield18());
    }

    /**
     * Order Cancelled V 2 Return Bitfield 18 Account Type
     *
     * @return bit 0 of {@link #orderCancelledV2ReturnBitfield18()}
     */
    public boolean orderCancelledV2ReturnBitfield18OrderCancelledV2ReturnBitfield18AccountType() {
        return (orderCancelledV2ReturnBitfield18() & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 18 Cross Initiator
     *
     * @return bit 1 of {@link #orderCancelledV2ReturnBitfield18()}
     */
    public boolean orderCancelledV2ReturnBitfield18OrderCancelledV2ReturnBitfield18CrossInitiator() {
        return ((orderCancelledV2ReturnBitfield18() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 18 Subreason
     *
     * @return bit 2 of {@link #orderCancelledV2ReturnBitfield18()}
     */
    public boolean orderCancelledV2ReturnBitfield18OrderCancelledV2ReturnBitfield18Subreason() {
        return ((orderCancelledV2ReturnBitfield18() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 18 Cross Trade Flag
     *
     * @return bit 3 of {@link #orderCancelledV2ReturnBitfield18()}
     */
    public boolean orderCancelledV2ReturnBitfield18OrderCancelledV2ReturnBitfield18CrossTradeFlag() {
        return ((orderCancelledV2ReturnBitfield18() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 18 Leg Price
     *
     * @return bit 4 of {@link #orderCancelledV2ReturnBitfield18()}
     */
    public boolean orderCancelledV2ReturnBitfield18OrderCancelledV2ReturnBitfield18LegPrice() {
        return ((orderCancelledV2ReturnBitfield18() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 18 Held Indicator
     *
     * @return bit 5 of {@link #orderCancelledV2ReturnBitfield18()}
     */
    public boolean orderCancelledV2ReturnBitfield18OrderCancelledV2ReturnBitfield18HeldIndicator() {
        return ((orderCancelledV2ReturnBitfield18() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 18 Locate Broker
     *
     * @return bit 6 of {@link #orderCancelledV2ReturnBitfield18()}
     */
    public boolean orderCancelledV2ReturnBitfield18OrderCancelledV2ReturnBitfield18LocateBroker() {
        return ((orderCancelledV2ReturnBitfield18() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 18 Multi Juris Reporting Ind
     *
     * @return bit 7 of {@link #orderCancelledV2ReturnBitfield18()}
     */
    public boolean orderCancelledV2ReturnBitfield18OrderCancelledV2ReturnBitfield18MultiJurisReportingInd() {
        return ((orderCancelledV2ReturnBitfield18() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderCancelledV2ReturnBitfield18() {
        return 31 + (hasOrderCancelledV2ReturnBitfield1() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield2() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield3() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield4() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield5() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield6() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield7() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield8() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield9() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield10() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield11() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield12() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield13() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield14() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield15() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield16() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield17() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderCancelledV2ReturnBitfield19()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderCancelledV2ReturnBitfield19() {
        return numberOfReturnBitfields() >= 19L;
    }

    /**
     * BitSet OrderCancelledV2 byte 19.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderCancelledV2ReturnBitfield19()} says it is not on the wire
     */
    public byte orderCancelledV2ReturnBitfield19() {
        if (!hasOrderCancelledV2ReturnBitfield19()) {
            throw new IllegalStateException("Order Cancelled V 2 Return Bitfield 19 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderCancelledV2ReturnBitfield19());
    }

    /**
     * Order Cancelled V 2 Return Bitfield 19 Reserved 1
     *
     * @return bit 0 of {@link #orderCancelledV2ReturnBitfield19()}
     */
    public boolean orderCancelledV2ReturnBitfield19OrderCancelledV2ReturnBitfield19Reserved1() {
        return (orderCancelledV2ReturnBitfield19() & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 19 Reserved 2
     *
     * @return bit 1 of {@link #orderCancelledV2ReturnBitfield19()}
     */
    public boolean orderCancelledV2ReturnBitfield19OrderCancelledV2ReturnBitfield19Reserved2() {
        return ((orderCancelledV2ReturnBitfield19() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 19 Reserved 4
     *
     * @return bit 2 of {@link #orderCancelledV2ReturnBitfield19()}
     */
    public boolean orderCancelledV2ReturnBitfield19OrderCancelledV2ReturnBitfield19Reserved4() {
        return ((orderCancelledV2ReturnBitfield19() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 19 Reserved 8
     *
     * @return bit 3 of {@link #orderCancelledV2ReturnBitfield19()}
     */
    public boolean orderCancelledV2ReturnBitfield19OrderCancelledV2ReturnBitfield19Reserved8() {
        return ((orderCancelledV2ReturnBitfield19() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 19 Intra Firm Trade Ind
     *
     * @return bit 4 of {@link #orderCancelledV2ReturnBitfield19()}
     */
    public boolean orderCancelledV2ReturnBitfield19OrderCancelledV2ReturnBitfield19IntraFirmTradeInd() {
        return ((orderCancelledV2ReturnBitfield19() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 19 Reserved 32
     *
     * @return bit 5 of {@link #orderCancelledV2ReturnBitfield19()}
     */
    public boolean orderCancelledV2ReturnBitfield19OrderCancelledV2ReturnBitfield19Reserved32() {
        return ((orderCancelledV2ReturnBitfield19() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 19 Reserved 64
     *
     * @return bit 6 of {@link #orderCancelledV2ReturnBitfield19()}
     */
    public boolean orderCancelledV2ReturnBitfield19OrderCancelledV2ReturnBitfield19Reserved64() {
        return ((orderCancelledV2ReturnBitfield19() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Cancelled V 2 Return Bitfield 19 Reserved 128
     *
     * @return bit 7 of {@link #orderCancelledV2ReturnBitfield19()}
     */
    public boolean orderCancelledV2ReturnBitfield19OrderCancelledV2ReturnBitfield19Reserved128() {
        return ((orderCancelledV2ReturnBitfield19() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderCancelledV2ReturnBitfield19() {
        return 31 + (hasOrderCancelledV2ReturnBitfield1() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield2() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield3() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield4() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield5() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield6() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield7() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield8() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield9() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield10() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield11() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield12() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield13() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield14() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield15() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield16() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield17() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield18() ? 1 : 0);
    }

    /**
     * Gets whether {@link #side()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSide() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderCancelledV2ReturnBitfield1() && orderCancelledV2ReturnBitfield1OrderCancelledV2ReturnBitfield1Side());
    }

    /**
     * Corresponds to Side (54) in Cboe FIX. 1 = Buy 2 = Sell 5 = Sell Short 6 = Sell Short Exempt H = Sell Undisclosed
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     * @throws IllegalStateException when {@link #hasSide()} says it is not on the wire
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Corresponds to Side (54) in Cboe FIX. 1 = Buy 2 = Sell 5 = Sell Short 6 = Sell Short Exempt H = Sell Undisclosed
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasSide()} says it is not on the wire
     */
    public char sideRaw() {
        if (!hasSide()) {
            throw new IllegalStateException("Side is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfSide()) & 0xFF);
    }

    private int offsetOfSide() {
        return 31 + (hasOrderCancelledV2ReturnBitfield1() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield2() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield3() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield4() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield5() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield6() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield7() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield8() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield9() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield10() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield11() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield12() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield13() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield14() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield15() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield16() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield17() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield18() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield19() ? 1 : 0);
    }

    /**
     * Gets whether {@link #pegDifference()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPegDifference() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderCancelledV2ReturnBitfield1() && orderCancelledV2ReturnBitfield1OrderCancelledV2ReturnBitfield1PegDifference());
    }

    /**
     * Peg Difference
     *
     * @return the raw integer, the value times ten to the power of PEG_DIFFERENCE_DECIMALS
     * @throws IllegalStateException when {@link #hasPegDifference()} says it is not on the wire
     */
    public long pegDifference() {
        if (!hasPegDifference()) {
            throw new IllegalStateException("Peg Difference is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfPegDifference());
    }

    private int offsetOfPegDifference() {
        return 31 + (hasOrderCancelledV2ReturnBitfield1() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield2() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield3() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield4() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield5() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield6() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield7() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield8() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield9() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield10() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield11() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield12() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield13() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield14() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield15() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield16() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield17() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield18() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0);
    }

    /**
     * Gets whether {@link #price()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPrice() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderCancelledV2ReturnBitfield1() && orderCancelledV2ReturnBitfield1OrderCancelledV2ReturnBitfield1Price());
    }

    /**
     * Price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     * @throws IllegalStateException when {@link #hasPrice()} says it is not on the wire
     */
    public long price() {
        if (!hasPrice()) {
            throw new IllegalStateException("Price is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfPrice());
    }

    private int offsetOfPrice() {
        return 31 + (hasOrderCancelledV2ReturnBitfield1() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield2() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield3() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield4() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield5() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield6() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield7() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield8() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield9() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield10() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield11() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield12() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield13() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield14() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield15() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield16() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield17() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield18() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0);
    }

    /**
     * Gets whether {@link #execInst()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasExecInst() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderCancelledV2ReturnBitfield1() && orderCancelledV2ReturnBitfield1OrderCancelledV2ReturnBitfield1ExecInst());
    }

    /**
     * Exec Inst
     *
     * @return the value, or null when the protocol declares none for {@link #execInstRaw()}
     * @throws IllegalStateException when {@link #hasExecInst()} says it is not on the wire
     */
    public ExecInst execInst() {
        return ExecInst.get(execInstRaw());
    }

    /**
     * Exec Inst
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasExecInst()} says it is not on the wire
     */
    public char execInstRaw() {
        if (!hasExecInst()) {
            throw new IllegalStateException("Exec Inst is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfExecInst()) & 0xFF);
    }

    private int offsetOfExecInst() {
        return 31 + (hasOrderCancelledV2ReturnBitfield1() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield2() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield3() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield4() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield5() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield6() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield7() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield8() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield9() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield10() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield11() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield12() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield13() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield14() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield15() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield16() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield17() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield18() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0);
    }

    /**
     * Gets whether {@link #ordType()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrdType() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderCancelledV2ReturnBitfield1() && orderCancelledV2ReturnBitfield1OrderCancelledV2ReturnBitfield1OrdType());
    }

    /**
     * Ord Type
     *
     * @return the value, or null when the protocol declares none for {@link #ordTypeRaw()}
     * @throws IllegalStateException when {@link #hasOrdType()} says it is not on the wire
     */
    public OrdType ordType() {
        return OrdType.get(ordTypeRaw());
    }

    /**
     * Ord Type
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasOrdType()} says it is not on the wire
     */
    public char ordTypeRaw() {
        if (!hasOrdType()) {
            throw new IllegalStateException("Ord Type is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfOrdType()) & 0xFF);
    }

    private int offsetOfOrdType() {
        return 31 + (hasOrderCancelledV2ReturnBitfield1() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield2() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield3() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield4() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield5() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield6() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield7() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield8() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield9() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield10() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield11() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield12() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield13() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield14() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield15() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield16() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield17() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield18() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0);
    }

    /**
     * Gets whether {@link #timeInForce()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTimeInForce() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderCancelledV2ReturnBitfield1() && orderCancelledV2ReturnBitfield1OrderCancelledV2ReturnBitfield1TimeInForce());
    }

    /**
     * Time In Force
     *
     * @return the value, or null when the protocol declares none for {@link #timeInForceRaw()}
     * @throws IllegalStateException when {@link #hasTimeInForce()} says it is not on the wire
     */
    public TimeInForce timeInForce() {
        return TimeInForce.get(timeInForceRaw());
    }

    /**
     * Time In Force
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasTimeInForce()} says it is not on the wire
     */
    public char timeInForceRaw() {
        if (!hasTimeInForce()) {
            throw new IllegalStateException("Time In Force is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfTimeInForce()) & 0xFF);
    }

    private int offsetOfTimeInForce() {
        return 31 + (hasOrderCancelledV2ReturnBitfield1() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield2() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield3() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield4() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield5() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield6() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield7() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield8() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield9() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield10() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield11() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield12() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield13() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield14() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield15() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield16() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield17() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield18() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0);
    }

    /**
     * Gets whether {@link #minQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMinQty() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderCancelledV2ReturnBitfield1() && orderCancelledV2ReturnBitfield1OrderCancelledV2ReturnBitfield1MinQty());
    }

    /**
     * Min Qty
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasMinQty()} says it is not on the wire
     */
    public long minQty() {
        if (!hasMinQty()) {
            throw new IllegalStateException("Min Qty is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfMinQty()) & 0xFFFFFFFFL;
    }

    private int offsetOfMinQty() {
        return 31 + (hasOrderCancelledV2ReturnBitfield1() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield2() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield3() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield4() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield5() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield6() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield7() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield8() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield9() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield10() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield11() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield12() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield13() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield14() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield15() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield16() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield17() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield18() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0);
    }

    /**
     * Gets whether {@link #symbol()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSymbol() {
        return (numberOfReturnBitfields() >= 2L) && (hasOrderCancelledV2ReturnBitfield2() && orderCancelledV2ReturnBitfield2OrderCancelledV2ReturnBitfield2Symbol());
    }

    /**
     * Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasSymbol()} says it is not on the wire
     */
    public TextView symbol() {
        if (!hasSymbol()) {
            throw new IllegalStateException("Symbol is not on the wire");
        }
        return symbolView.wrap(buffer, offset + offsetOfSymbol());
    }

    /**
     * Symbol
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasSymbol()} says it is not on the wire
     */
    public long symbolRaw() {
        if (!hasSymbol()) {
            throw new IllegalStateException("Symbol is not on the wire");
        }
        return Codec.getLongBE(buffer, offset + offsetOfSymbol());
    }

    private int offsetOfSymbol() {
        return 31 + (hasOrderCancelledV2ReturnBitfield1() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield2() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield3() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield4() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield5() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield6() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield7() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield8() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield9() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield10() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield11() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield12() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield13() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield14() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield15() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield16() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield17() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield18() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0);
    }

    /**
     * Gets whether {@link #currency()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCurrency() {
        return (numberOfReturnBitfields() >= 2L) && (hasOrderCancelledV2ReturnBitfield2() && orderCancelledV2ReturnBitfield2OrderCancelledV2ReturnBitfield2Currency());
    }

    /**
     * Currency
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasCurrency()} says it is not on the wire
     */
    public TextView currency() {
        if (!hasCurrency()) {
            throw new IllegalStateException("Currency is not on the wire");
        }
        return currencyView.wrap(buffer, offset + offsetOfCurrency());
    }

    /**
     * Currency
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasCurrency()} says it is not on the wire
     */
    public long currencyRaw() {
        if (!hasCurrency()) {
            throw new IllegalStateException("Currency is not on the wire");
        }
        return Codec.getUnsigned3BE(buffer, offset + offsetOfCurrency());
    }

    private int offsetOfCurrency() {
        return 31 + (hasOrderCancelledV2ReturnBitfield1() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield2() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield3() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield4() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield5() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield6() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield7() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield8() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield9() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield10() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield11() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield12() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield13() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield14() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield15() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield16() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield17() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield18() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0);
    }

    /**
     * Gets whether {@link #idSource()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasIdSource() {
        return (numberOfReturnBitfields() >= 2L) && (hasOrderCancelledV2ReturnBitfield2() && orderCancelledV2ReturnBitfield2OrderCancelledV2ReturnBitfield2IdSource());
    }

    /**
     * Id Source
     *
     * @return the value, or null when the protocol declares none for {@link #idSourceRaw()}
     * @throws IllegalStateException when {@link #hasIdSource()} says it is not on the wire
     */
    public IdSource idSource() {
        return IdSource.get(idSourceRaw());
    }

    /**
     * Id Source
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasIdSource()} says it is not on the wire
     */
    public char idSourceRaw() {
        if (!hasIdSource()) {
            throw new IllegalStateException("Id Source is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfIdSource()) & 0xFF);
    }

    private int offsetOfIdSource() {
        return 31 + (hasOrderCancelledV2ReturnBitfield1() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield2() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield3() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield4() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield5() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield6() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield7() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield8() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield9() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield10() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield11() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield12() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield13() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield14() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield15() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield16() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield17() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield18() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0);
    }

    /**
     * Gets whether {@link #securityId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSecurityId() {
        return (numberOfReturnBitfields() >= 2L) && (hasOrderCancelledV2ReturnBitfield2() && orderCancelledV2ReturnBitfield2OrderCancelledV2ReturnBitfield2SecurityId());
    }

    /**
     * Security Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasSecurityId()} says it is not on the wire
     */
    public TextView securityId() {
        if (!hasSecurityId()) {
            throw new IllegalStateException("Security Id is not on the wire");
        }
        return securityIdView.wrap(buffer, offset + offsetOfSecurityId());
    }

    private int offsetOfSecurityId() {
        return 31 + (hasOrderCancelledV2ReturnBitfield1() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield2() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield3() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield4() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield5() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield6() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield7() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield8() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield9() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield10() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield11() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield12() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield13() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield14() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield15() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield16() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield17() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield18() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0);
    }

    /**
     * Gets whether {@link #securityExchange()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSecurityExchange() {
        return (numberOfReturnBitfields() >= 2L) && (hasOrderCancelledV2ReturnBitfield2() && orderCancelledV2ReturnBitfield2OrderCancelledV2ReturnBitfield2SecurityExchange());
    }

    /**
     * Security Exchange
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasSecurityExchange()} says it is not on the wire
     */
    public TextView securityExchange() {
        if (!hasSecurityExchange()) {
            throw new IllegalStateException("Security Exchange is not on the wire");
        }
        return securityExchangeView.wrap(buffer, offset + offsetOfSecurityExchange());
    }

    /**
     * Security Exchange
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasSecurityExchange()} says it is not on the wire
     */
    public long securityExchangeRaw() {
        if (!hasSecurityExchange()) {
            throw new IllegalStateException("Security Exchange is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfSecurityExchange()) & 0xFFFFFFFFL);
    }

    private int offsetOfSecurityExchange() {
        return 31 + (hasOrderCancelledV2ReturnBitfield1() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield2() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield3() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield4() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield5() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield6() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield7() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield8() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield9() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield10() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield11() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield12() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield13() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield14() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield15() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield16() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield17() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield18() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0);
    }

    /**
     * Gets whether {@link #capacity()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCapacity() {
        return (numberOfReturnBitfields() >= 2L) && (hasOrderCancelledV2ReturnBitfield2() && orderCancelledV2ReturnBitfield2OrderCancelledV2ReturnBitfield2Capacity());
    }

    /**
     * Capacity
     *
     * @return the value, or null when the protocol declares none for {@link #capacityRaw()}
     * @throws IllegalStateException when {@link #hasCapacity()} says it is not on the wire
     */
    public Capacity capacity() {
        return Capacity.get(capacityRaw());
    }

    /**
     * Capacity
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasCapacity()} says it is not on the wire
     */
    public char capacityRaw() {
        if (!hasCapacity()) {
            throw new IllegalStateException("Capacity is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfCapacity()) & 0xFF);
    }

    private int offsetOfCapacity() {
        return 31 + (hasOrderCancelledV2ReturnBitfield1() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield2() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield3() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield4() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield5() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield6() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield7() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield8() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield9() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield10() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield11() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield12() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield13() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield14() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield15() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield16() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield17() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield18() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasSecurityExchange() ? 4 : 0);
    }

    /**
     * Gets whether {@link #account()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAccount() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderCancelledV2ReturnBitfield3() && orderCancelledV2ReturnBitfield3OrderCancelledV2ReturnBitfield3Account());
    }

    /**
     * Account
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasAccount()} says it is not on the wire
     */
    public TextView account() {
        if (!hasAccount()) {
            throw new IllegalStateException("Account is not on the wire");
        }
        return accountView.wrap(buffer, offset + offsetOfAccount());
    }

    private int offsetOfAccount() {
        return 31 + (hasOrderCancelledV2ReturnBitfield1() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield2() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield3() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield4() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield5() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield6() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield7() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield8() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield9() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield10() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield11() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield12() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield13() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield14() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield15() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield16() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield17() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield18() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasSecurityExchange() ? 4 : 0) + (hasCapacity() ? 1 : 0);
    }

    /**
     * Gets whether {@link #clearingFirm()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClearingFirm() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderCancelledV2ReturnBitfield3() && orderCancelledV2ReturnBitfield3OrderCancelledV2ReturnBitfield3ClearingFirm());
    }

    /**
     * Clearing Firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasClearingFirm()} says it is not on the wire
     */
    public TextView clearingFirm() {
        if (!hasClearingFirm()) {
            throw new IllegalStateException("Clearing Firm is not on the wire");
        }
        return clearingFirmView.wrap(buffer, offset + offsetOfClearingFirm());
    }

    /**
     * Clearing Firm
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasClearingFirm()} says it is not on the wire
     */
    public long clearingFirmRaw() {
        if (!hasClearingFirm()) {
            throw new IllegalStateException("Clearing Firm is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfClearingFirm()) & 0xFFFFFFFFL);
    }

    private int offsetOfClearingFirm() {
        return 31 + (hasOrderCancelledV2ReturnBitfield1() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield2() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield3() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield4() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield5() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield6() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield7() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield8() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield9() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield10() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield11() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield12() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield13() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield14() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield15() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield16() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield17() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield18() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasSecurityExchange() ? 4 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0);
    }

    /**
     * Gets whether {@link #clearingAccount()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClearingAccount() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderCancelledV2ReturnBitfield3() && orderCancelledV2ReturnBitfield3OrderCancelledV2ReturnBitfield3ClearingAccount());
    }

    /**
     * Clearing Account
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasClearingAccount()} says it is not on the wire
     */
    public TextView clearingAccount() {
        if (!hasClearingAccount()) {
            throw new IllegalStateException("Clearing Account is not on the wire");
        }
        return clearingAccountView.wrap(buffer, offset + offsetOfClearingAccount());
    }

    /**
     * Clearing Account
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasClearingAccount()} says it is not on the wire
     */
    public long clearingAccountRaw() {
        if (!hasClearingAccount()) {
            throw new IllegalStateException("Clearing Account is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfClearingAccount()) & 0xFFFFFFFFL);
    }

    private int offsetOfClearingAccount() {
        return 31 + (hasOrderCancelledV2ReturnBitfield1() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield2() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield3() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield4() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield5() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield6() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield7() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield8() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield9() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield10() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield11() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield12() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield13() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield14() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield15() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield16() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield17() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield18() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasSecurityExchange() ? 4 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0);
    }

    /**
     * Gets whether {@link #displayIndicator()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasDisplayIndicator() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderCancelledV2ReturnBitfield3() && orderCancelledV2ReturnBitfield3OrderCancelledV2ReturnBitfield3DisplayIndicator());
    }

    /**
     * Display Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #displayIndicatorRaw()}
     * @throws IllegalStateException when {@link #hasDisplayIndicator()} says it is not on the wire
     */
    public DisplayIndicator displayIndicator() {
        return DisplayIndicator.get(displayIndicatorRaw());
    }

    /**
     * Display Indicator
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasDisplayIndicator()} says it is not on the wire
     */
    public char displayIndicatorRaw() {
        if (!hasDisplayIndicator()) {
            throw new IllegalStateException("Display Indicator is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfDisplayIndicator()) & 0xFF);
    }

    private int offsetOfDisplayIndicator() {
        return 31 + (hasOrderCancelledV2ReturnBitfield1() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield2() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield3() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield4() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield5() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield6() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield7() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield8() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield9() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield10() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield11() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield12() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield13() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield14() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield15() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield16() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield17() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield18() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasSecurityExchange() ? 4 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0);
    }

    /**
     * Gets whether {@link #maxFloor()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMaxFloor() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderCancelledV2ReturnBitfield3() && orderCancelledV2ReturnBitfield3OrderCancelledV2ReturnBitfield3MaxFloor());
    }

    /**
     * Max Floor
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasMaxFloor()} says it is not on the wire
     */
    public long maxFloor() {
        if (!hasMaxFloor()) {
            throw new IllegalStateException("Max Floor is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfMaxFloor()) & 0xFFFFFFFFL;
    }

    private int offsetOfMaxFloor() {
        return 31 + (hasOrderCancelledV2ReturnBitfield1() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield2() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield3() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield4() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield5() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield6() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield7() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield8() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield9() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield10() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield11() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield12() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield13() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield14() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield15() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield16() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield17() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield18() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasSecurityExchange() ? 4 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderQty() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderCancelledV2ReturnBitfield3() && orderCancelledV2ReturnBitfield3OrderCancelledV2ReturnBitfield3OrderQty());
    }

    /**
     * Corresponds to OrderQty (38) in Cboe FIX. Order quantity. System limit is 99,999,999 shares.
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasOrderQty()} says it is not on the wire
     */
    public long orderQty() {
        if (!hasOrderQty()) {
            throw new IllegalStateException("Order Qty is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfOrderQty()) & 0xFFFFFFFFL;
    }

    private int offsetOfOrderQty() {
        return 31 + (hasOrderCancelledV2ReturnBitfield1() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield2() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield3() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield4() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield5() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield6() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield7() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield8() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield9() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield10() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield11() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield12() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield13() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield14() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield15() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield16() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield17() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield18() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasSecurityExchange() ? 4 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0);
    }

    /**
     * Gets whether {@link #preventMatch()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPreventMatch() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderCancelledV2ReturnBitfield3() && orderCancelledV2ReturnBitfield3OrderCancelledV2ReturnBitfield3PreventMatch());
    }

    /**
     * Prevent Match
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasPreventMatch()} says it is not on the wire
     */
    public TextView preventMatch() {
        if (!hasPreventMatch()) {
            throw new IllegalStateException("Prevent Match is not on the wire");
        }
        return preventMatchView.wrap(buffer, offset + offsetOfPreventMatch());
    }

    /**
     * Prevent Match
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasPreventMatch()} says it is not on the wire
     */
    public long preventMatchRaw() {
        if (!hasPreventMatch()) {
            throw new IllegalStateException("Prevent Match is not on the wire");
        }
        return Codec.getUnsigned3BE(buffer, offset + offsetOfPreventMatch());
    }

    private int offsetOfPreventMatch() {
        return 31 + (hasOrderCancelledV2ReturnBitfield1() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield2() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield3() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield4() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield5() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield6() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield7() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield8() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield9() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield10() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield11() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield12() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield13() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield14() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield15() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield16() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield17() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield18() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasSecurityExchange() ? 4 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQty() ? 4 : 0);
    }

    /**
     * Gets whether {@link #origClOrdId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrigClOrdId() {
        return (numberOfReturnBitfields() >= 5L) && (hasOrderCancelledV2ReturnBitfield5() && orderCancelledV2ReturnBitfield5OrderCancelledV2ReturnBitfield5OrigClOrdId());
    }

    /**
     * Corresponds to OrigClOrdID (41) in Cboe FIX. ClOrdID of the order to cancel.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasOrigClOrdId()} says it is not on the wire
     */
    public TextView origClOrdId() {
        if (!hasOrigClOrdId()) {
            throw new IllegalStateException("Orig Cl Ord Id is not on the wire");
        }
        return origClOrdIdView.wrap(buffer, offset + offsetOfOrigClOrdId());
    }

    private int offsetOfOrigClOrdId() {
        return 31 + (hasOrderCancelledV2ReturnBitfield1() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield2() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield3() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield4() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield5() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield6() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield7() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield8() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield9() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield10() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield11() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield12() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield13() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield14() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield15() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield16() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield17() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield18() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasSecurityExchange() ? 4 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0);
    }

    /**
     * Gets whether {@link #leavesQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLeavesQty() {
        return (numberOfReturnBitfields() >= 5L) && (hasOrderCancelledV2ReturnBitfield5() && orderCancelledV2ReturnBitfield5OrderCancelledV2ReturnBitfield5LeavesQty());
    }

    /**
     * Leaves Qty
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasLeavesQty()} says it is not on the wire
     */
    public long leavesQty() {
        if (!hasLeavesQty()) {
            throw new IllegalStateException("Leaves Qty is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfLeavesQty()) & 0xFFFFFFFFL;
    }

    private int offsetOfLeavesQty() {
        return 31 + (hasOrderCancelledV2ReturnBitfield1() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield2() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield3() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield4() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield5() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield6() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield7() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield8() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield9() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield10() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield11() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield12() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield13() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield14() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield15() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield16() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield17() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield18() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasSecurityExchange() ? 4 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0);
    }

    /**
     * Gets whether {@link #lastShares()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLastShares() {
        return (numberOfReturnBitfields() >= 5L) && (hasOrderCancelledV2ReturnBitfield5() && orderCancelledV2ReturnBitfield5OrderCancelledV2ReturnBitfield5LastShares());
    }

    /**
     * Corresponds to LastShares (32) in Cboe FIX. Executed share quantity. If the LargeSize op- tional field is specified, that value holds pre- cedance over this field.
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasLastShares()} says it is not on the wire
     */
    public long lastShares() {
        if (!hasLastShares()) {
            throw new IllegalStateException("Last Shares is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfLastShares()) & 0xFFFFFFFFL;
    }

    private int offsetOfLastShares() {
        return 31 + (hasOrderCancelledV2ReturnBitfield1() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield2() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield3() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield4() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield5() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield6() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield7() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield8() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield9() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield10() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield11() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield12() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield13() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield14() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield15() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield16() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield17() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield18() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasSecurityExchange() ? 4 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0);
    }

    /**
     * Gets whether {@link #lastPx()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLastPx() {
        return (numberOfReturnBitfields() >= 5L) && (hasOrderCancelledV2ReturnBitfield5() && orderCancelledV2ReturnBitfield5OrderCancelledV2ReturnBitfield5LastPx());
    }

    /**
     * Last Px
     *
     * @return the raw integer, the value times ten to the power of LAST_PX_DECIMALS
     * @throws IllegalStateException when {@link #hasLastPx()} says it is not on the wire
     */
    public long lastPx() {
        if (!hasLastPx()) {
            throw new IllegalStateException("Last Px is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfLastPx());
    }

    private int offsetOfLastPx() {
        return 31 + (hasOrderCancelledV2ReturnBitfield1() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield2() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield3() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield4() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield5() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield6() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield7() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield8() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield9() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield10() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield11() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield12() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield13() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield14() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield15() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield16() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield17() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield18() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasSecurityExchange() ? 4 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0);
    }

    /**
     * Gets whether {@link #displayPrice()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasDisplayPrice() {
        return (numberOfReturnBitfields() >= 5L) && (hasOrderCancelledV2ReturnBitfield5() && orderCancelledV2ReturnBitfield5OrderCancelledV2ReturnBitfield5DisplayPrice());
    }

    /**
     * Display Price
     *
     * @return the raw integer, the value times ten to the power of DISPLAY_PRICE_DECIMALS
     * @throws IllegalStateException when {@link #hasDisplayPrice()} says it is not on the wire
     */
    public long displayPrice() {
        if (!hasDisplayPrice()) {
            throw new IllegalStateException("Display Price is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfDisplayPrice());
    }

    private int offsetOfDisplayPrice() {
        return 31 + (hasOrderCancelledV2ReturnBitfield1() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield2() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield3() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield4() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield5() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield6() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield7() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield8() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield9() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield10() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield11() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield12() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield13() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield14() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield15() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield16() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield17() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield18() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasSecurityExchange() ? 4 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0);
    }

    /**
     * Gets whether {@link #workingPrice()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasWorkingPrice() {
        return (numberOfReturnBitfields() >= 5L) && (hasOrderCancelledV2ReturnBitfield5() && orderCancelledV2ReturnBitfield5OrderCancelledV2ReturnBitfield5WorkingPrice());
    }

    /**
     * Working Price
     *
     * @return the raw integer, the value times ten to the power of WORKING_PRICE_DECIMALS
     * @throws IllegalStateException when {@link #hasWorkingPrice()} says it is not on the wire
     */
    public long workingPrice() {
        if (!hasWorkingPrice()) {
            throw new IllegalStateException("Working Price is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfWorkingPrice());
    }

    private int offsetOfWorkingPrice() {
        return 31 + (hasOrderCancelledV2ReturnBitfield1() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield2() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield3() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield4() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield5() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield6() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield7() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield8() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield9() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield10() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield11() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield12() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield13() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield14() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield15() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield16() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield17() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield18() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasSecurityExchange() ? 4 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0);
    }

    /**
     * Gets whether {@link #baseLiquidityIndicator()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasBaseLiquidityIndicator() {
        return (numberOfReturnBitfields() >= 5L) && (hasOrderCancelledV2ReturnBitfield5() && orderCancelledV2ReturnBitfield5OrderCancelledV2ReturnBitfield5BaseLiquidityIndicator());
    }

    /**
     * Base Liquidity Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #baseLiquidityIndicatorRaw()}
     * @throws IllegalStateException when {@link #hasBaseLiquidityIndicator()} says it is not on the wire
     */
    public BaseLiquidityIndicator baseLiquidityIndicator() {
        return BaseLiquidityIndicator.get(baseLiquidityIndicatorRaw());
    }

    /**
     * Base Liquidity Indicator
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasBaseLiquidityIndicator()} says it is not on the wire
     */
    public char baseLiquidityIndicatorRaw() {
        if (!hasBaseLiquidityIndicator()) {
            throw new IllegalStateException("Base Liquidity Indicator is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfBaseLiquidityIndicator()) & 0xFF);
    }

    private int offsetOfBaseLiquidityIndicator() {
        return 31 + (hasOrderCancelledV2ReturnBitfield1() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield2() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield3() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield4() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield5() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield6() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield7() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield8() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield9() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield10() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield11() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield12() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield13() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield14() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield15() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield16() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield17() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield18() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasSecurityExchange() ? 4 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0);
    }

    /**
     * Gets whether {@link #expireTime()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasExpireTime() {
        return (numberOfReturnBitfields() >= 5L) && (hasOrderCancelledV2ReturnBitfield5() && orderCancelledV2ReturnBitfield5OrderCancelledV2ReturnBitfield5ExpireTime());
    }

    /**
     * Expire Time
     *
     * @return nanoseconds since the Unix epoch
     * @throws IllegalStateException when {@link #hasExpireTime()} says it is not on the wire
     */
    public long expireTime() {
        if (!hasExpireTime()) {
            throw new IllegalStateException("Expire Time is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfExpireTime());
    }

    private int offsetOfExpireTime() {
        return 31 + (hasOrderCancelledV2ReturnBitfield1() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield2() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield3() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield4() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield5() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield6() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield7() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield8() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield9() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield10() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield11() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield12() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield13() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield14() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield15() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield16() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield17() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield18() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasSecurityExchange() ? 4 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0);
    }

    /**
     * Gets whether {@link #secondaryOrderId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSecondaryOrderId() {
        return (numberOfReturnBitfields() >= 6L) && (hasOrderCancelledV2ReturnBitfield6() && orderCancelledV2ReturnBitfield6OrderCancelledV2ReturnBitfield6SecondaryOrderId());
    }

    /**
     * Secondary Order Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     * @throws IllegalStateException when {@link #hasSecondaryOrderId()} says it is not on the wire
     */
    public long secondaryOrderId() {
        if (!hasSecondaryOrderId()) {
            throw new IllegalStateException("Secondary Order Id is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfSecondaryOrderId());
    }

    private int offsetOfSecondaryOrderId() {
        return 31 + (hasOrderCancelledV2ReturnBitfield1() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield2() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield3() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield4() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield5() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield6() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield7() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield8() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield9() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield10() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield11() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield12() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield13() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield14() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield15() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield16() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield17() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield18() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasSecurityExchange() ? 4 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0);
    }

    /**
     * Gets whether {@link #extExecInst()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasExtExecInst() {
        return (numberOfReturnBitfields() >= 6L) && (hasOrderCancelledV2ReturnBitfield6() && orderCancelledV2ReturnBitfield6OrderCancelledV2ReturnBitfield6ExtExecInst());
    }

    /**
     * Ext Exec Inst
     *
     * @return the value, or null when the protocol declares none for {@link #extExecInstRaw()}
     * @throws IllegalStateException when {@link #hasExtExecInst()} says it is not on the wire
     */
    public ExtExecInst extExecInst() {
        return ExtExecInst.get(extExecInstRaw());
    }

    /**
     * Ext Exec Inst
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasExtExecInst()} says it is not on the wire
     */
    public char extExecInstRaw() {
        if (!hasExtExecInst()) {
            throw new IllegalStateException("Ext Exec Inst is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfExtExecInst()) & 0xFF);
    }

    private int offsetOfExtExecInst() {
        return 31 + (hasOrderCancelledV2ReturnBitfield1() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield2() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield3() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield4() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield5() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield6() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield7() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield8() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield9() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield10() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield11() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield12() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield13() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield14() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield15() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield16() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield17() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield18() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasSecurityExchange() ? 4 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0);
    }

    /**
     * Gets whether {@link #liquidityProvision()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLiquidityProvision() {
        return (numberOfReturnBitfields() >= 9L) && (hasOrderCancelledV2ReturnBitfield9() && orderCancelledV2ReturnBitfield9OrderCancelledV2ReturnBitfield9LiquidityProvision());
    }

    /**
     * Liquidity Provision
     *
     * @return the value, or null when the protocol declares none for {@link #liquidityProvisionRaw()}
     * @throws IllegalStateException when {@link #hasLiquidityProvision()} says it is not on the wire
     */
    public LiquidityProvision liquidityProvision() {
        return LiquidityProvision.get(liquidityProvisionRaw());
    }

    /**
     * Liquidity Provision
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasLiquidityProvision()} says it is not on the wire
     */
    public char liquidityProvisionRaw() {
        if (!hasLiquidityProvision()) {
            throw new IllegalStateException("Liquidity Provision is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfLiquidityProvision()) & 0xFF);
    }

    private int offsetOfLiquidityProvision() {
        return 31 + (hasOrderCancelledV2ReturnBitfield1() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield2() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield3() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield4() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield5() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield6() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield7() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield8() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield9() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield10() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield11() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield12() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield13() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield14() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield15() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield16() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield17() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield18() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasSecurityExchange() ? 4 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasExtExecInst() ? 1 : 0);
    }

    /**
     * Gets whether {@link #waiverType()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasWaiverType() {
        return (numberOfReturnBitfields() >= 10L) && (hasOrderCancelledV2ReturnBitfield10() && orderCancelledV2ReturnBitfield10OrderCancelledV2ReturnBitfield10WaiverType());
    }

    /**
     * Waiver Type
     *
     * @return the value, or null when the protocol declares none for {@link #waiverTypeRaw()}
     * @throws IllegalStateException when {@link #hasWaiverType()} says it is not on the wire
     */
    public WaiverType waiverType() {
        return WaiverType.get(waiverTypeRaw());
    }

    /**
     * Waiver Type
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasWaiverType()} says it is not on the wire
     */
    public char waiverTypeRaw() {
        if (!hasWaiverType()) {
            throw new IllegalStateException("Waiver Type is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfWaiverType()) & 0xFF);
    }

    private int offsetOfWaiverType() {
        return 31 + (hasOrderCancelledV2ReturnBitfield1() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield2() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield3() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield4() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield5() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield6() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield7() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield8() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield9() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield10() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield11() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield12() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield13() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield14() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield15() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield16() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield17() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield18() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasSecurityExchange() ? 4 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasExtExecInst() ? 1 : 0) + (hasLiquidityProvision() ? 1 : 0);
    }

    /**
     * Gets whether {@link #clientQualifiedRole()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClientQualifiedRole() {
        return (numberOfReturnBitfields() >= 10L) && (hasOrderCancelledV2ReturnBitfield10() && orderCancelledV2ReturnBitfield10OrderCancelledV2ReturnBitfield10ClientQualifiedRole());
    }

    /**
     * Client Qualified Role
     *
     * @return the value, or null when the protocol declares none for {@link #clientQualifiedRoleRaw()}
     * @throws IllegalStateException when {@link #hasClientQualifiedRole()} says it is not on the wire
     */
    public ClientQualifiedRole clientQualifiedRole() {
        return ClientQualifiedRole.get(clientQualifiedRoleRaw());
    }

    /**
     * Client Qualified Role
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasClientQualifiedRole()} says it is not on the wire
     */
    public short clientQualifiedRoleRaw() {
        if (!hasClientQualifiedRole()) {
            throw new IllegalStateException("Client Qualified Role is not on the wire");
        }
        return (short) (buffer.getByte(offset + offsetOfClientQualifiedRole()) & 0xFF);
    }

    private int offsetOfClientQualifiedRole() {
        return 31 + (hasOrderCancelledV2ReturnBitfield1() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield2() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield3() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield4() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield5() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield6() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield7() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield8() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield9() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield10() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield11() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield12() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield13() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield14() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield15() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield16() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield17() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield18() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasSecurityExchange() ? 4 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasExtExecInst() ? 1 : 0) + (hasLiquidityProvision() ? 1 : 0) + (hasWaiverType() ? 1 : 0);
    }

    /**
     * Gets whether {@link #clientId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClientId() {
        return (numberOfReturnBitfields() >= 11L) && (hasOrderCancelledV2ReturnBitfield11() && orderCancelledV2ReturnBitfield11OrderCancelledV2ReturnBitfield11ClientId());
    }

    /**
     * Client Id
     *
     * @return the value, or null when the protocol declares none for {@link #clientIdRaw()}
     * @throws IllegalStateException when {@link #hasClientId()} says it is not on the wire
     */
    public ClientId clientId() {
        return ClientId.get(clientIdRaw());
    }

    /**
     * Client Id
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasClientId()} says it is not on the wire
     */
    public long clientIdRaw() {
        if (!hasClientId()) {
            throw new IllegalStateException("Client Id is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfClientId()) & 0xFFFFFFFFL;
    }

    private int offsetOfClientId() {
        return 31 + (hasOrderCancelledV2ReturnBitfield1() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield2() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield3() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield4() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield5() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield6() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield7() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield8() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield9() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield10() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield11() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield12() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield13() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield14() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield15() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield16() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield17() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield18() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasSecurityExchange() ? 4 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasExtExecInst() ? 1 : 0) + (hasLiquidityProvision() ? 1 : 0) + (hasWaiverType() ? 1 : 0) + (hasClientQualifiedRole() ? 1 : 0);
    }

    /**
     * Gets whether {@link #investorId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasInvestorId() {
        return (numberOfReturnBitfields() >= 11L) && (hasOrderCancelledV2ReturnBitfield11() && orderCancelledV2ReturnBitfield11OrderCancelledV2ReturnBitfield11InvestorId());
    }

    /**
     * Investor Id
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasInvestorId()} says it is not on the wire
     */
    public long investorId() {
        if (!hasInvestorId()) {
            throw new IllegalStateException("Investor Id is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfInvestorId()) & 0xFFFFFFFFL;
    }

    private int offsetOfInvestorId() {
        return 31 + (hasOrderCancelledV2ReturnBitfield1() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield2() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield3() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield4() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield5() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield6() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield7() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield8() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield9() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield10() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield11() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield12() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield13() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield14() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield15() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield16() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield17() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield18() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasSecurityExchange() ? 4 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasExtExecInst() ? 1 : 0) + (hasLiquidityProvision() ? 1 : 0) + (hasWaiverType() ? 1 : 0) + (hasClientQualifiedRole() ? 1 : 0) + (hasClientId() ? 4 : 0);
    }

    /**
     * Gets whether {@link #executorId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasExecutorId() {
        return (numberOfReturnBitfields() >= 11L) && (hasOrderCancelledV2ReturnBitfield11() && orderCancelledV2ReturnBitfield11OrderCancelledV2ReturnBitfield11ExecutorId());
    }

    /**
     * Executor Id
     *
     * @return the value, or null when the protocol declares none for {@link #executorIdRaw()}
     * @throws IllegalStateException when {@link #hasExecutorId()} says it is not on the wire
     */
    public ExecutorId executorId() {
        return ExecutorId.get(executorIdRaw());
    }

    /**
     * Executor Id
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasExecutorId()} says it is not on the wire
     */
    public long executorIdRaw() {
        if (!hasExecutorId()) {
            throw new IllegalStateException("Executor Id is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfExecutorId()) & 0xFFFFFFFFL;
    }

    private int offsetOfExecutorId() {
        return 31 + (hasOrderCancelledV2ReturnBitfield1() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield2() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield3() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield4() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield5() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield6() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield7() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield8() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield9() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield10() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield11() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield12() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield13() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield14() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield15() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield16() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield17() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield18() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasSecurityExchange() ? 4 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasExtExecInst() ? 1 : 0) + (hasLiquidityProvision() ? 1 : 0) + (hasWaiverType() ? 1 : 0) + (hasClientQualifiedRole() ? 1 : 0) + (hasClientId() ? 4 : 0) + (hasInvestorId() ? 4 : 0);
    }

    /**
     * Gets whether {@link #orderOrigination()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderOrigination() {
        return (numberOfReturnBitfields() >= 11L) && (hasOrderCancelledV2ReturnBitfield11() && orderCancelledV2ReturnBitfield11OrderCancelledV2ReturnBitfield11OrderOrigination());
    }

    /**
     * Order Origination
     *
     * @return the value, or null when the protocol declares none for {@link #orderOriginationRaw()}
     * @throws IllegalStateException when {@link #hasOrderOrigination()} says it is not on the wire
     */
    public OrderOrigination orderOrigination() {
        return OrderOrigination.get(orderOriginationRaw());
    }

    /**
     * Order Origination
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasOrderOrigination()} says it is not on the wire
     */
    public char orderOriginationRaw() {
        if (!hasOrderOrigination()) {
            throw new IllegalStateException("Order Origination is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfOrderOrigination()) & 0xFF);
    }

    private int offsetOfOrderOrigination() {
        return 31 + (hasOrderCancelledV2ReturnBitfield1() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield2() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield3() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield4() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield5() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield6() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield7() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield8() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield9() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield10() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield11() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield12() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield13() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield14() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield15() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield16() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield17() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield18() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasSecurityExchange() ? 4 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasExtExecInst() ? 1 : 0) + (hasLiquidityProvision() ? 1 : 0) + (hasWaiverType() ? 1 : 0) + (hasClientQualifiedRole() ? 1 : 0) + (hasClientId() ? 4 : 0) + (hasInvestorId() ? 4 : 0) + (hasExecutorId() ? 4 : 0);
    }

    /**
     * Gets whether {@link #algorithmicIndicator()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAlgorithmicIndicator() {
        return (numberOfReturnBitfields() >= 11L) && (hasOrderCancelledV2ReturnBitfield11() && orderCancelledV2ReturnBitfield11OrderCancelledV2ReturnBitfield11AlgorithmicIndicator());
    }

    /**
     * Algorithmic Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #algorithmicIndicatorRaw()}
     * @throws IllegalStateException when {@link #hasAlgorithmicIndicator()} says it is not on the wire
     */
    public AlgorithmicIndicator algorithmicIndicator() {
        return AlgorithmicIndicator.get(algorithmicIndicatorRaw());
    }

    /**
     * Algorithmic Indicator
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasAlgorithmicIndicator()} says it is not on the wire
     */
    public char algorithmicIndicatorRaw() {
        if (!hasAlgorithmicIndicator()) {
            throw new IllegalStateException("Algorithmic Indicator is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfAlgorithmicIndicator()) & 0xFF);
    }

    private int offsetOfAlgorithmicIndicator() {
        return 31 + (hasOrderCancelledV2ReturnBitfield1() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield2() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield3() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield4() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield5() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield6() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield7() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield8() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield9() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield10() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield11() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield12() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield13() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield14() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield15() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield16() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield17() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield18() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasSecurityExchange() ? 4 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasExtExecInst() ? 1 : 0) + (hasLiquidityProvision() ? 1 : 0) + (hasWaiverType() ? 1 : 0) + (hasClientQualifiedRole() ? 1 : 0) + (hasClientId() ? 4 : 0) + (hasInvestorId() ? 4 : 0) + (hasExecutorId() ? 4 : 0) + (hasOrderOrigination() ? 1 : 0);
    }

    /**
     * Gets whether {@link #investorQualifiedRole()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasInvestorQualifiedRole() {
        return (numberOfReturnBitfields() >= 11L) && (hasOrderCancelledV2ReturnBitfield11() && orderCancelledV2ReturnBitfield11OrderCancelledV2ReturnBitfield11InvestorQualifiedRole());
    }

    /**
     * Investor Qualified Role
     *
     * @return the value, or null when the protocol declares none for {@link #investorQualifiedRoleRaw()}
     * @throws IllegalStateException when {@link #hasInvestorQualifiedRole()} says it is not on the wire
     */
    public InvestorQualifiedRole investorQualifiedRole() {
        return InvestorQualifiedRole.get(investorQualifiedRoleRaw());
    }

    /**
     * Investor Qualified Role
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasInvestorQualifiedRole()} says it is not on the wire
     */
    public short investorQualifiedRoleRaw() {
        if (!hasInvestorQualifiedRole()) {
            throw new IllegalStateException("Investor Qualified Role is not on the wire");
        }
        return (short) (buffer.getByte(offset + offsetOfInvestorQualifiedRole()) & 0xFF);
    }

    private int offsetOfInvestorQualifiedRole() {
        return 31 + (hasOrderCancelledV2ReturnBitfield1() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield2() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield3() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield4() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield5() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield6() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield7() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield8() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield9() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield10() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield11() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield12() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield13() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield14() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield15() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield16() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield17() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield18() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasSecurityExchange() ? 4 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasExtExecInst() ? 1 : 0) + (hasLiquidityProvision() ? 1 : 0) + (hasWaiverType() ? 1 : 0) + (hasClientQualifiedRole() ? 1 : 0) + (hasClientId() ? 4 : 0) + (hasInvestorId() ? 4 : 0) + (hasExecutorId() ? 4 : 0) + (hasOrderOrigination() ? 1 : 0) + (hasAlgorithmicIndicator() ? 1 : 0);
    }

    /**
     * Gets whether {@link #executorQualifiedRole()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasExecutorQualifiedRole() {
        return (numberOfReturnBitfields() >= 11L) && (hasOrderCancelledV2ReturnBitfield11() && orderCancelledV2ReturnBitfield11OrderCancelledV2ReturnBitfield11ExecutorQualifiedRole());
    }

    /**
     * Executor Qualified Role
     *
     * @return the value, or null when the protocol declares none for {@link #executorQualifiedRoleRaw()}
     * @throws IllegalStateException when {@link #hasExecutorQualifiedRole()} says it is not on the wire
     */
    public ExecutorQualifiedRole executorQualifiedRole() {
        return ExecutorQualifiedRole.get(executorQualifiedRoleRaw());
    }

    /**
     * Executor Qualified Role
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasExecutorQualifiedRole()} says it is not on the wire
     */
    public short executorQualifiedRoleRaw() {
        if (!hasExecutorQualifiedRole()) {
            throw new IllegalStateException("Executor Qualified Role is not on the wire");
        }
        return (short) (buffer.getByte(offset + offsetOfExecutorQualifiedRole()) & 0xFF);
    }

    private int offsetOfExecutorQualifiedRole() {
        return 31 + (hasOrderCancelledV2ReturnBitfield1() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield2() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield3() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield4() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield5() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield6() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield7() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield8() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield9() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield10() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield11() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield12() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield13() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield14() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield15() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield16() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield17() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield18() ? 1 : 0) + (hasOrderCancelledV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasCurrency() ? 3 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasSecurityExchange() ? 4 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasExtExecInst() ? 1 : 0) + (hasLiquidityProvision() ? 1 : 0) + (hasWaiverType() ? 1 : 0) + (hasClientQualifiedRole() ? 1 : 0) + (hasClientId() ? 4 : 0) + (hasInvestorId() ? 4 : 0) + (hasExecutorId() ? 4 : 0) + (hasOrderOrigination() ? 1 : 0) + (hasAlgorithmicIndicator() ? 1 : 0) + (hasInvestorQualifiedRole() ? 1 : 0);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactionTime=").append(transactionTime());
        builder.append(", clOrdId=").append(clOrdId());
        CancelReason cancelReason = cancelReason();
        if (cancelReason == null) {
            builder.append(", cancelReason=").append(cancelReasonRaw());
        }
        else {
            builder.append(", cancelReason=").append(cancelReason.name());
        }
        builder.append(", numberOfReturnBitfields=").append(numberOfReturnBitfields());
        if (hasOrderCancelledV2ReturnBitfield1()) {
            builder.append(", orderCancelledV2ReturnBitfield1=").append(orderCancelledV2ReturnBitfield1());
        }
        if (hasOrderCancelledV2ReturnBitfield2()) {
            builder.append(", orderCancelledV2ReturnBitfield2=").append(orderCancelledV2ReturnBitfield2());
        }
        if (hasOrderCancelledV2ReturnBitfield3()) {
            builder.append(", orderCancelledV2ReturnBitfield3=").append(orderCancelledV2ReturnBitfield3());
        }
        if (hasOrderCancelledV2ReturnBitfield4()) {
            builder.append(", orderCancelledV2ReturnBitfield4=").append(orderCancelledV2ReturnBitfield4());
        }
        if (hasOrderCancelledV2ReturnBitfield5()) {
            builder.append(", orderCancelledV2ReturnBitfield5=").append(orderCancelledV2ReturnBitfield5());
        }
        if (hasOrderCancelledV2ReturnBitfield6()) {
            builder.append(", orderCancelledV2ReturnBitfield6=").append(orderCancelledV2ReturnBitfield6());
        }
        if (hasOrderCancelledV2ReturnBitfield7()) {
            builder.append(", orderCancelledV2ReturnBitfield7=").append(orderCancelledV2ReturnBitfield7());
        }
        if (hasOrderCancelledV2ReturnBitfield8()) {
            builder.append(", orderCancelledV2ReturnBitfield8=").append(orderCancelledV2ReturnBitfield8());
        }
        if (hasOrderCancelledV2ReturnBitfield9()) {
            builder.append(", orderCancelledV2ReturnBitfield9=").append(orderCancelledV2ReturnBitfield9());
        }
        if (hasOrderCancelledV2ReturnBitfield10()) {
            builder.append(", orderCancelledV2ReturnBitfield10=").append(orderCancelledV2ReturnBitfield10());
        }
        if (hasOrderCancelledV2ReturnBitfield11()) {
            builder.append(", orderCancelledV2ReturnBitfield11=").append(orderCancelledV2ReturnBitfield11());
        }
        if (hasOrderCancelledV2ReturnBitfield12()) {
            builder.append(", orderCancelledV2ReturnBitfield12=").append(orderCancelledV2ReturnBitfield12());
        }
        if (hasOrderCancelledV2ReturnBitfield13()) {
            builder.append(", orderCancelledV2ReturnBitfield13=").append(orderCancelledV2ReturnBitfield13());
        }
        if (hasOrderCancelledV2ReturnBitfield14()) {
            builder.append(", orderCancelledV2ReturnBitfield14=").append(orderCancelledV2ReturnBitfield14());
        }
        if (hasOrderCancelledV2ReturnBitfield15()) {
            builder.append(", orderCancelledV2ReturnBitfield15=").append(orderCancelledV2ReturnBitfield15());
        }
        if (hasOrderCancelledV2ReturnBitfield16()) {
            builder.append(", orderCancelledV2ReturnBitfield16=").append(orderCancelledV2ReturnBitfield16());
        }
        if (hasOrderCancelledV2ReturnBitfield17()) {
            builder.append(", orderCancelledV2ReturnBitfield17=").append(orderCancelledV2ReturnBitfield17());
        }
        if (hasOrderCancelledV2ReturnBitfield18()) {
            builder.append(", orderCancelledV2ReturnBitfield18=").append(orderCancelledV2ReturnBitfield18());
        }
        if (hasOrderCancelledV2ReturnBitfield19()) {
            builder.append(", orderCancelledV2ReturnBitfield19=").append(orderCancelledV2ReturnBitfield19());
        }
        if (hasSide()) {
            Side side = side();
            if (side == null) {
                builder.append(", side=").append(sideRaw());
            }
            else {
                builder.append(", side=").append(side.name());
            }
        }
        if (hasPegDifference()) {
            builder.append(", pegDifference=").append(pegDifference());
        }
        if (hasPrice()) {
            builder.append(", price=").append(price());
        }
        if (hasExecInst()) {
            ExecInst execInst = execInst();
            if (execInst == null) {
                builder.append(", execInst=").append(execInstRaw());
            }
            else {
                builder.append(", execInst=").append(execInst.name());
            }
        }
        if (hasOrdType()) {
            OrdType ordType = ordType();
            if (ordType == null) {
                builder.append(", ordType=").append(ordTypeRaw());
            }
            else {
                builder.append(", ordType=").append(ordType.name());
            }
        }
        if (hasTimeInForce()) {
            TimeInForce timeInForce = timeInForce();
            if (timeInForce == null) {
                builder.append(", timeInForce=").append(timeInForceRaw());
            }
            else {
                builder.append(", timeInForce=").append(timeInForce.name());
            }
        }
        if (hasMinQty()) {
            builder.append(", minQty=").append(minQty());
        }
        if (hasSymbol()) {
            builder.append(", symbol=").append(symbol());
        }
        if (hasCurrency()) {
            builder.append(", currency=").append(currency());
        }
        if (hasIdSource()) {
            IdSource idSource = idSource();
            if (idSource == null) {
                builder.append(", idSource=").append(idSourceRaw());
            }
            else {
                builder.append(", idSource=").append(idSource.name());
            }
        }
        if (hasSecurityId()) {
            builder.append(", securityId=").append(securityId());
        }
        if (hasSecurityExchange()) {
            builder.append(", securityExchange=").append(securityExchange());
        }
        if (hasCapacity()) {
            Capacity capacity = capacity();
            if (capacity == null) {
                builder.append(", capacity=").append(capacityRaw());
            }
            else {
                builder.append(", capacity=").append(capacity.name());
            }
        }
        if (hasAccount()) {
            builder.append(", account=").append(account());
        }
        if (hasClearingFirm()) {
            builder.append(", clearingFirm=").append(clearingFirm());
        }
        if (hasClearingAccount()) {
            builder.append(", clearingAccount=").append(clearingAccount());
        }
        if (hasDisplayIndicator()) {
            DisplayIndicator displayIndicator = displayIndicator();
            if (displayIndicator == null) {
                builder.append(", displayIndicator=").append(displayIndicatorRaw());
            }
            else {
                builder.append(", displayIndicator=").append(displayIndicator.name());
            }
        }
        if (hasMaxFloor()) {
            builder.append(", maxFloor=").append(maxFloor());
        }
        if (hasOrderQty()) {
            builder.append(", orderQty=").append(orderQty());
        }
        if (hasPreventMatch()) {
            builder.append(", preventMatch=").append(preventMatch());
        }
        if (hasOrigClOrdId()) {
            builder.append(", origClOrdId=").append(origClOrdId());
        }
        if (hasLeavesQty()) {
            builder.append(", leavesQty=").append(leavesQty());
        }
        if (hasLastShares()) {
            builder.append(", lastShares=").append(lastShares());
        }
        if (hasLastPx()) {
            builder.append(", lastPx=").append(lastPx());
        }
        if (hasDisplayPrice()) {
            builder.append(", displayPrice=").append(displayPrice());
        }
        if (hasWorkingPrice()) {
            builder.append(", workingPrice=").append(workingPrice());
        }
        if (hasBaseLiquidityIndicator()) {
            BaseLiquidityIndicator baseLiquidityIndicator = baseLiquidityIndicator();
            if (baseLiquidityIndicator == null) {
                builder.append(", baseLiquidityIndicator=").append(baseLiquidityIndicatorRaw());
            }
            else {
                builder.append(", baseLiquidityIndicator=").append(baseLiquidityIndicator.name());
            }
        }
        if (hasExpireTime()) {
            builder.append(", expireTime=").append(expireTime());
        }
        if (hasSecondaryOrderId()) {
            builder.append(", secondaryOrderId=").append(Long.toUnsignedString(secondaryOrderId()));
        }
        if (hasExtExecInst()) {
            ExtExecInst extExecInst = extExecInst();
            if (extExecInst == null) {
                builder.append(", extExecInst=").append(extExecInstRaw());
            }
            else {
                builder.append(", extExecInst=").append(extExecInst.name());
            }
        }
        if (hasLiquidityProvision()) {
            LiquidityProvision liquidityProvision = liquidityProvision();
            if (liquidityProvision == null) {
                builder.append(", liquidityProvision=").append(liquidityProvisionRaw());
            }
            else {
                builder.append(", liquidityProvision=").append(liquidityProvision.name());
            }
        }
        if (hasWaiverType()) {
            WaiverType waiverType = waiverType();
            if (waiverType == null) {
                builder.append(", waiverType=").append(waiverTypeRaw());
            }
            else {
                builder.append(", waiverType=").append(waiverType.name());
            }
        }
        if (hasClientQualifiedRole()) {
            ClientQualifiedRole clientQualifiedRole = clientQualifiedRole();
            if (clientQualifiedRole == null) {
                builder.append(", clientQualifiedRole=").append(clientQualifiedRoleRaw());
            }
            else {
                builder.append(", clientQualifiedRole=").append(clientQualifiedRole.name());
            }
        }
        if (hasClientId()) {
            ClientId clientId = clientId();
            if (clientId == null) {
                builder.append(", clientId=").append(clientIdRaw());
            }
            else {
                builder.append(", clientId=").append(clientId.name());
            }
        }
        if (hasInvestorId()) {
            builder.append(", investorId=").append(investorId());
        }
        if (hasExecutorId()) {
            ExecutorId executorId = executorId();
            if (executorId == null) {
                builder.append(", executorId=").append(executorIdRaw());
            }
            else {
                builder.append(", executorId=").append(executorId.name());
            }
        }
        if (hasOrderOrigination()) {
            OrderOrigination orderOrigination = orderOrigination();
            if (orderOrigination == null) {
                builder.append(", orderOrigination=").append(orderOriginationRaw());
            }
            else {
                builder.append(", orderOrigination=").append(orderOrigination.name());
            }
        }
        if (hasAlgorithmicIndicator()) {
            AlgorithmicIndicator algorithmicIndicator = algorithmicIndicator();
            if (algorithmicIndicator == null) {
                builder.append(", algorithmicIndicator=").append(algorithmicIndicatorRaw());
            }
            else {
                builder.append(", algorithmicIndicator=").append(algorithmicIndicator.name());
            }
        }
        if (hasInvestorQualifiedRole()) {
            InvestorQualifiedRole investorQualifiedRole = investorQualifiedRole();
            if (investorQualifiedRole == null) {
                builder.append(", investorQualifiedRole=").append(investorQualifiedRoleRaw());
            }
            else {
                builder.append(", investorQualifiedRole=").append(investorQualifiedRole.name());
            }
        }
        if (hasExecutorQualifiedRole()) {
            ExecutorQualifiedRole executorQualifiedRole = executorQualifiedRole();
            if (executorQualifiedRole == null) {
                builder.append(", executorQualifiedRole=").append(executorQualifiedRoleRaw());
            }
            else {
                builder.append(", executorQualifiedRole=").append(executorQualifiedRole.name());
            }
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
