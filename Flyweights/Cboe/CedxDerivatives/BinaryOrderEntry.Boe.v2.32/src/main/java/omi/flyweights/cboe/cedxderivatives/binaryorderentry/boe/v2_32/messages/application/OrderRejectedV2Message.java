package omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.messages.application;

import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.enums.AccountType;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.enums.AlgorithmicIndicator;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.enums.Capacity;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.enums.ClientId;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.enums.CustOrderHandlingInst;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.enums.ExtExecInst;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.enums.LiquidityProvision;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.enums.OpenClose;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.enums.OrdType;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.enums.OrderOrigination;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.enums.OrderRejectReason;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.enums.Side;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.enums.Subreason;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.enums.TimeInForce;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.types.Codec;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.types.Flyweight;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.types.Message;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.types.TextView;

/**
 * Represents the OrderRejectedV2Message message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Order Rejected V2 Message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderRejectedV2Message extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Rejected V 2 Message";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 91;

    /**
     * Where {@link #transactionTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_TIME_OFFSET = 0;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 8;

    /**
     * Where {@link #orderRejectReason()} starts, from the message's start.
     */
    public static final int ORDER_REJECT_REASON_OFFSET = 28;

    /**
     * Where {@link #text()} starts, from the message's start.
     */
    public static final int TEXT_OFFSET = 29;

    /**
     * Where {@link #numberOfReturnBitfields()} starts, from the message's start.
     */
    public static final int NUMBER_OF_RETURN_BITFIELDS_OFFSET = 90;

    /**
     * Where {@link #orderRejectedV2ReturnBitfield1()} starts, from the message's start.
     */
    public static final int ORDER_REJECTED_V2_RETURN_BITFIELD_1_OFFSET = 91;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * The decimal places of {@link #stopPx()}: its raw integer is the value times ten to this power.
     */
    public static final int STOP_PX_DECIMALS = 4;

    private final TextView clOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView textView = new TextView(60, (byte) '\u0000', false, true);

    private final TextView symbolLongView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView securityIdView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView accountView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView clearingFirmView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView clearingAccountView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView preventMatchView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView routingInstView = new TextView(4, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderRejectedV2Message() {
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
        if (hasOrderRejectedV2ReturnBitfield1()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRejectedV2ReturnBitfield2()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRejectedV2ReturnBitfield3()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRejectedV2ReturnBitfield4()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRejectedV2ReturnBitfield5()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRejectedV2ReturnBitfield6()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRejectedV2ReturnBitfield7()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRejectedV2ReturnBitfield8()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRejectedV2ReturnBitfield9()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRejectedV2ReturnBitfield10()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRejectedV2ReturnBitfield11()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRejectedV2ReturnBitfield12()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRejectedV2ReturnBitfield13()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRejectedV2ReturnBitfield14()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRejectedV2ReturnBitfield15()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRejectedV2ReturnBitfield16()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRejectedV2ReturnBitfield17()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRejectedV2ReturnBitfield18()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRejectedV2ReturnBitfield19()) {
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
        if (hasPrice()) {
            length += 8;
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
        if (hasSymbolLong()) {
            length += 8;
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
        if (hasOpenClose()) {
            length += 1;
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
        if (hasStopPx()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasRoutingInst()) {
            length += 4;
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
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCustOrderHandlingInst()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasAccountType()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasSubreason()) {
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
     * Corresponds to ClOrdID (11) in Cboe FIX. Day-unique ID chosen by the client. Characters in the ASCII range 33–126 are allowed, except for comma, semicolon, and pipe (—). A leading tilde (˜) cannot be sent on any ClOrdID and will result in a reject. These are reserved for internal use by Cboe and could be received as a result of a system-generated ClOrdID. If the ClOrdID matches a live order, the order will be rejected as a duplicate. Note: Cboe only enforces uniqueness of ClOrdID values among currently live or- ders. However, we strongly recommend that you keep your ClOrdID values at least day- unique.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clOrdId() {
        return clOrdIdView.wrap(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * Reason for an order rejection. See Reason Codes (§ 7.1, p. 196) for a list of possible reasons.
     *
     * @return the value, or null when the protocol declares none for {@link #orderRejectReasonRaw()}
     */
    public OrderRejectReason orderRejectReason() {
        return OrderRejectReason.get(orderRejectReasonRaw());
    }

    /**
     * Reason for an order rejection. See Reason Codes (§ 7.1, p. 196) for a list of possible reasons.
     *
     * @return the value as it was sent
     */
    public char orderRejectReasonRaw() {
        return (char) (buffer.getByte(offset + ORDER_REJECT_REASON_OFFSET) & 0xFF);
    }

    /**
     * Human readable text with more information about the reject reason.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView text() {
        return textView.wrap(buffer, offset + TEXT_OFFSET);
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
     * Gets whether {@link #orderRejectedV2ReturnBitfield1()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRejectedV2ReturnBitfield1() {
        return numberOfReturnBitfields() >= 1L;
    }

    /**
     * BitSet OrderRejectedV2 byte 1.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRejectedV2ReturnBitfield1()} says it is not on the wire
     */
    public byte orderRejectedV2ReturnBitfield1() {
        if (!hasOrderRejectedV2ReturnBitfield1()) {
            throw new IllegalStateException("Order Rejected V 2 Return Bitfield 1 is not on the wire");
        }
        return buffer.getByte(offset + ORDER_REJECTED_V2_RETURN_BITFIELD_1_OFFSET);
    }

    /**
     * Order Rejected V 2 Return Bitfield 1 Side
     *
     * @return bit 0 of {@link #orderRejectedV2ReturnBitfield1()}
     */
    public boolean orderRejectedV2ReturnBitfield1OrderRejectedV2ReturnBitfield1Side() {
        return (orderRejectedV2ReturnBitfield1() & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 1 Peg Difference
     *
     * @return bit 1 of {@link #orderRejectedV2ReturnBitfield1()}
     */
    public boolean orderRejectedV2ReturnBitfield1OrderRejectedV2ReturnBitfield1PegDifference() {
        return ((orderRejectedV2ReturnBitfield1() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 1 Price
     *
     * @return bit 2 of {@link #orderRejectedV2ReturnBitfield1()}
     */
    public boolean orderRejectedV2ReturnBitfield1OrderRejectedV2ReturnBitfield1Price() {
        return ((orderRejectedV2ReturnBitfield1() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 1 Exec Inst
     *
     * @return bit 3 of {@link #orderRejectedV2ReturnBitfield1()}
     */
    public boolean orderRejectedV2ReturnBitfield1OrderRejectedV2ReturnBitfield1ExecInst() {
        return ((orderRejectedV2ReturnBitfield1() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 1 Ord Type
     *
     * @return bit 4 of {@link #orderRejectedV2ReturnBitfield1()}
     */
    public boolean orderRejectedV2ReturnBitfield1OrderRejectedV2ReturnBitfield1OrdType() {
        return ((orderRejectedV2ReturnBitfield1() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 1 Time In Force
     *
     * @return bit 5 of {@link #orderRejectedV2ReturnBitfield1()}
     */
    public boolean orderRejectedV2ReturnBitfield1OrderRejectedV2ReturnBitfield1TimeInForce() {
        return ((orderRejectedV2ReturnBitfield1() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 1 Min Qty
     *
     * @return bit 6 of {@link #orderRejectedV2ReturnBitfield1()}
     */
    public boolean orderRejectedV2ReturnBitfield1OrderRejectedV2ReturnBitfield1MinQty() {
        return ((orderRejectedV2ReturnBitfield1() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 1 Max Remove Pct
     *
     * @return bit 7 of {@link #orderRejectedV2ReturnBitfield1()}
     */
    public boolean orderRejectedV2ReturnBitfield1OrderRejectedV2ReturnBitfield1MaxRemovePct() {
        return ((orderRejectedV2ReturnBitfield1() >>> 7) & 1L) != 0L;
    }

    /**
     * Gets whether {@link #orderRejectedV2ReturnBitfield2()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRejectedV2ReturnBitfield2() {
        return numberOfReturnBitfields() >= 2L;
    }

    /**
     * BitSet OrderRejectedV2 byte 2.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRejectedV2ReturnBitfield2()} says it is not on the wire
     */
    public byte orderRejectedV2ReturnBitfield2() {
        if (!hasOrderRejectedV2ReturnBitfield2()) {
            throw new IllegalStateException("Order Rejected V 2 Return Bitfield 2 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRejectedV2ReturnBitfield2());
    }

    /**
     * Order Rejected V 2 Return Bitfield 2 Symbol
     *
     * @return bit 0 of {@link #orderRejectedV2ReturnBitfield2()}
     */
    public boolean orderRejectedV2ReturnBitfield2OrderRejectedV2ReturnBitfield2Symbol() {
        return (orderRejectedV2ReturnBitfield2() & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 2 Symbol Sfx
     *
     * @return bit 1 of {@link #orderRejectedV2ReturnBitfield2()}
     */
    public boolean orderRejectedV2ReturnBitfield2OrderRejectedV2ReturnBitfield2SymbolSfx() {
        return ((orderRejectedV2ReturnBitfield2() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 2 Currency
     *
     * @return bit 2 of {@link #orderRejectedV2ReturnBitfield2()}
     */
    public boolean orderRejectedV2ReturnBitfield2OrderRejectedV2ReturnBitfield2Currency() {
        return ((orderRejectedV2ReturnBitfield2() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 2 Id Source
     *
     * @return bit 3 of {@link #orderRejectedV2ReturnBitfield2()}
     */
    public boolean orderRejectedV2ReturnBitfield2OrderRejectedV2ReturnBitfield2IdSource() {
        return ((orderRejectedV2ReturnBitfield2() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 2 Security Id
     *
     * @return bit 4 of {@link #orderRejectedV2ReturnBitfield2()}
     */
    public boolean orderRejectedV2ReturnBitfield2OrderRejectedV2ReturnBitfield2SecurityId() {
        return ((orderRejectedV2ReturnBitfield2() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 2 Security Exchange
     *
     * @return bit 5 of {@link #orderRejectedV2ReturnBitfield2()}
     */
    public boolean orderRejectedV2ReturnBitfield2OrderRejectedV2ReturnBitfield2SecurityExchange() {
        return ((orderRejectedV2ReturnBitfield2() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 2 Capacity
     *
     * @return bit 6 of {@link #orderRejectedV2ReturnBitfield2()}
     */
    public boolean orderRejectedV2ReturnBitfield2OrderRejectedV2ReturnBitfield2Capacity() {
        return ((orderRejectedV2ReturnBitfield2() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 2 Contra Trader
     *
     * @return bit 7 of {@link #orderRejectedV2ReturnBitfield2()}
     */
    public boolean orderRejectedV2ReturnBitfield2OrderRejectedV2ReturnBitfield2ContraTrader() {
        return ((orderRejectedV2ReturnBitfield2() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRejectedV2ReturnBitfield2() {
        return 91 + (hasOrderRejectedV2ReturnBitfield1() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRejectedV2ReturnBitfield3()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRejectedV2ReturnBitfield3() {
        return numberOfReturnBitfields() >= 3L;
    }

    /**
     * BitSet OrderRejectedV2 byte 3.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRejectedV2ReturnBitfield3()} says it is not on the wire
     */
    public byte orderRejectedV2ReturnBitfield3() {
        if (!hasOrderRejectedV2ReturnBitfield3()) {
            throw new IllegalStateException("Order Rejected V 2 Return Bitfield 3 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRejectedV2ReturnBitfield3());
    }

    /**
     * Order Rejected V 2 Return Bitfield 3 Account
     *
     * @return bit 0 of {@link #orderRejectedV2ReturnBitfield3()}
     */
    public boolean orderRejectedV2ReturnBitfield3OrderRejectedV2ReturnBitfield3Account() {
        return (orderRejectedV2ReturnBitfield3() & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 3 Clearing Firm
     *
     * @return bit 1 of {@link #orderRejectedV2ReturnBitfield3()}
     */
    public boolean orderRejectedV2ReturnBitfield3OrderRejectedV2ReturnBitfield3ClearingFirm() {
        return ((orderRejectedV2ReturnBitfield3() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 3 Clearing Account
     *
     * @return bit 2 of {@link #orderRejectedV2ReturnBitfield3()}
     */
    public boolean orderRejectedV2ReturnBitfield3OrderRejectedV2ReturnBitfield3ClearingAccount() {
        return ((orderRejectedV2ReturnBitfield3() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 3 Display Indicator
     *
     * @return bit 3 of {@link #orderRejectedV2ReturnBitfield3()}
     */
    public boolean orderRejectedV2ReturnBitfield3OrderRejectedV2ReturnBitfield3DisplayIndicator() {
        return ((orderRejectedV2ReturnBitfield3() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 3 Max Floor
     *
     * @return bit 4 of {@link #orderRejectedV2ReturnBitfield3()}
     */
    public boolean orderRejectedV2ReturnBitfield3OrderRejectedV2ReturnBitfield3MaxFloor() {
        return ((orderRejectedV2ReturnBitfield3() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 3 Discretion Amount
     *
     * @return bit 5 of {@link #orderRejectedV2ReturnBitfield3()}
     */
    public boolean orderRejectedV2ReturnBitfield3OrderRejectedV2ReturnBitfield3DiscretionAmount() {
        return ((orderRejectedV2ReturnBitfield3() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 3 Order Qty
     *
     * @return bit 6 of {@link #orderRejectedV2ReturnBitfield3()}
     */
    public boolean orderRejectedV2ReturnBitfield3OrderRejectedV2ReturnBitfield3OrderQty() {
        return ((orderRejectedV2ReturnBitfield3() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 3 Prevent Match
     *
     * @return bit 7 of {@link #orderRejectedV2ReturnBitfield3()}
     */
    public boolean orderRejectedV2ReturnBitfield3OrderRejectedV2ReturnBitfield3PreventMatch() {
        return ((orderRejectedV2ReturnBitfield3() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRejectedV2ReturnBitfield3() {
        return 91 + (hasOrderRejectedV2ReturnBitfield1() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield2() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRejectedV2ReturnBitfield4()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRejectedV2ReturnBitfield4() {
        return numberOfReturnBitfields() >= 4L;
    }

    /**
     * BitSet OrderRejectedV2 byte 4.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRejectedV2ReturnBitfield4()} says it is not on the wire
     */
    public byte orderRejectedV2ReturnBitfield4() {
        if (!hasOrderRejectedV2ReturnBitfield4()) {
            throw new IllegalStateException("Order Rejected V 2 Return Bitfield 4 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRejectedV2ReturnBitfield4());
    }

    /**
     * Order Rejected V 2 Return Bitfield 4 Maturity Date
     *
     * @return bit 0 of {@link #orderRejectedV2ReturnBitfield4()}
     */
    public boolean orderRejectedV2ReturnBitfield4OrderRejectedV2ReturnBitfield4MaturityDate() {
        return (orderRejectedV2ReturnBitfield4() & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 4 Strike Price
     *
     * @return bit 1 of {@link #orderRejectedV2ReturnBitfield4()}
     */
    public boolean orderRejectedV2ReturnBitfield4OrderRejectedV2ReturnBitfield4StrikePrice() {
        return ((orderRejectedV2ReturnBitfield4() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 4 Put Or Call
     *
     * @return bit 2 of {@link #orderRejectedV2ReturnBitfield4()}
     */
    public boolean orderRejectedV2ReturnBitfield4OrderRejectedV2ReturnBitfield4PutOrCall() {
        return ((orderRejectedV2ReturnBitfield4() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 4 Open Close
     *
     * @return bit 3 of {@link #orderRejectedV2ReturnBitfield4()}
     */
    public boolean orderRejectedV2ReturnBitfield4OrderRejectedV2ReturnBitfield4OpenClose() {
        return ((orderRejectedV2ReturnBitfield4() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 4 Cl Ord Id Batch
     *
     * @return bit 4 of {@link #orderRejectedV2ReturnBitfield4()}
     */
    public boolean orderRejectedV2ReturnBitfield4OrderRejectedV2ReturnBitfield4ClOrdIdBatch() {
        return ((orderRejectedV2ReturnBitfield4() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 4 Corrected Size
     *
     * @return bit 5 of {@link #orderRejectedV2ReturnBitfield4()}
     */
    public boolean orderRejectedV2ReturnBitfield4OrderRejectedV2ReturnBitfield4CorrectedSize() {
        return ((orderRejectedV2ReturnBitfield4() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 4 Party Id
     *
     * @return bit 6 of {@link #orderRejectedV2ReturnBitfield4()}
     */
    public boolean orderRejectedV2ReturnBitfield4OrderRejectedV2ReturnBitfield4PartyId() {
        return ((orderRejectedV2ReturnBitfield4() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 4 Access Fee
     *
     * @return bit 7 of {@link #orderRejectedV2ReturnBitfield4()}
     */
    public boolean orderRejectedV2ReturnBitfield4OrderRejectedV2ReturnBitfield4AccessFee() {
        return ((orderRejectedV2ReturnBitfield4() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRejectedV2ReturnBitfield4() {
        return 91 + (hasOrderRejectedV2ReturnBitfield1() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield2() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield3() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRejectedV2ReturnBitfield5()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRejectedV2ReturnBitfield5() {
        return numberOfReturnBitfields() >= 5L;
    }

    /**
     * BitSet OrderRejectedV2 byte 5.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRejectedV2ReturnBitfield5()} says it is not on the wire
     */
    public byte orderRejectedV2ReturnBitfield5() {
        if (!hasOrderRejectedV2ReturnBitfield5()) {
            throw new IllegalStateException("Order Rejected V 2 Return Bitfield 5 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRejectedV2ReturnBitfield5());
    }

    /**
     * Order Rejected V 2 Return Bitfield 5 Orig Cl Ord Id
     *
     * @return bit 0 of {@link #orderRejectedV2ReturnBitfield5()}
     */
    public boolean orderRejectedV2ReturnBitfield5OrderRejectedV2ReturnBitfield5OrigClOrdId() {
        return (orderRejectedV2ReturnBitfield5() & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 5 Leaves Qty
     *
     * @return bit 1 of {@link #orderRejectedV2ReturnBitfield5()}
     */
    public boolean orderRejectedV2ReturnBitfield5OrderRejectedV2ReturnBitfield5LeavesQty() {
        return ((orderRejectedV2ReturnBitfield5() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 5 Last Shares
     *
     * @return bit 2 of {@link #orderRejectedV2ReturnBitfield5()}
     */
    public boolean orderRejectedV2ReturnBitfield5OrderRejectedV2ReturnBitfield5LastShares() {
        return ((orderRejectedV2ReturnBitfield5() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 5 Last Price
     *
     * @return bit 3 of {@link #orderRejectedV2ReturnBitfield5()}
     */
    public boolean orderRejectedV2ReturnBitfield5OrderRejectedV2ReturnBitfield5LastPrice() {
        return ((orderRejectedV2ReturnBitfield5() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 5 Display Price
     *
     * @return bit 4 of {@link #orderRejectedV2ReturnBitfield5()}
     */
    public boolean orderRejectedV2ReturnBitfield5OrderRejectedV2ReturnBitfield5DisplayPrice() {
        return ((orderRejectedV2ReturnBitfield5() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 5 Working Price
     *
     * @return bit 5 of {@link #orderRejectedV2ReturnBitfield5()}
     */
    public boolean orderRejectedV2ReturnBitfield5OrderRejectedV2ReturnBitfield5WorkingPrice() {
        return ((orderRejectedV2ReturnBitfield5() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 5 Base Liquidity Indicator
     *
     * @return bit 6 of {@link #orderRejectedV2ReturnBitfield5()}
     */
    public boolean orderRejectedV2ReturnBitfield5OrderRejectedV2ReturnBitfield5BaseLiquidityIndicator() {
        return ((orderRejectedV2ReturnBitfield5() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 5 Expire Time
     *
     * @return bit 7 of {@link #orderRejectedV2ReturnBitfield5()}
     */
    public boolean orderRejectedV2ReturnBitfield5OrderRejectedV2ReturnBitfield5ExpireTime() {
        return ((orderRejectedV2ReturnBitfield5() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRejectedV2ReturnBitfield5() {
        return 91 + (hasOrderRejectedV2ReturnBitfield1() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield2() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield3() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield4() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRejectedV2ReturnBitfield6()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRejectedV2ReturnBitfield6() {
        return numberOfReturnBitfields() >= 6L;
    }

    /**
     * BitSet OrderRejectedV2 byte 6.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRejectedV2ReturnBitfield6()} says it is not on the wire
     */
    public byte orderRejectedV2ReturnBitfield6() {
        if (!hasOrderRejectedV2ReturnBitfield6()) {
            throw new IllegalStateException("Order Rejected V 2 Return Bitfield 6 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRejectedV2ReturnBitfield6());
    }

    /**
     * Order Rejected V 2 Return Bitfield 6 Secondary Order Id
     *
     * @return bit 0 of {@link #orderRejectedV2ReturnBitfield6()}
     */
    public boolean orderRejectedV2ReturnBitfield6OrderRejectedV2ReturnBitfield6SecondaryOrderId() {
        return (orderRejectedV2ReturnBitfield6() & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 6 Ccp
     *
     * @return bit 1 of {@link #orderRejectedV2ReturnBitfield6()}
     */
    public boolean orderRejectedV2ReturnBitfield6OrderRejectedV2ReturnBitfield6Ccp() {
        return ((orderRejectedV2ReturnBitfield6() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 6 Contra Capacity
     *
     * @return bit 2 of {@link #orderRejectedV2ReturnBitfield6()}
     */
    public boolean orderRejectedV2ReturnBitfield6OrderRejectedV2ReturnBitfield6ContraCapacity() {
        return ((orderRejectedV2ReturnBitfield6() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 6 Attributed Quote
     *
     * @return bit 3 of {@link #orderRejectedV2ReturnBitfield6()}
     */
    public boolean orderRejectedV2ReturnBitfield6OrderRejectedV2ReturnBitfield6AttributedQuote() {
        return ((orderRejectedV2ReturnBitfield6() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 6 Ext Exec Inst
     *
     * @return bit 4 of {@link #orderRejectedV2ReturnBitfield6()}
     */
    public boolean orderRejectedV2ReturnBitfield6OrderRejectedV2ReturnBitfield6ExtExecInst() {
        return ((orderRejectedV2ReturnBitfield6() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 6 Bulk Order Ids
     *
     * @return bit 5 of {@link #orderRejectedV2ReturnBitfield6()}
     */
    public boolean orderRejectedV2ReturnBitfield6OrderRejectedV2ReturnBitfield6BulkOrderIds() {
        return ((orderRejectedV2ReturnBitfield6() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 6 Bulk Reject Reasons
     *
     * @return bit 6 of {@link #orderRejectedV2ReturnBitfield6()}
     */
    public boolean orderRejectedV2ReturnBitfield6OrderRejectedV2ReturnBitfield6BulkRejectReasons() {
        return ((orderRejectedV2ReturnBitfield6() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 6 Party Role
     *
     * @return bit 7 of {@link #orderRejectedV2ReturnBitfield6()}
     */
    public boolean orderRejectedV2ReturnBitfield6OrderRejectedV2ReturnBitfield6PartyRole() {
        return ((orderRejectedV2ReturnBitfield6() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRejectedV2ReturnBitfield6() {
        return 91 + (hasOrderRejectedV2ReturnBitfield1() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield2() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield3() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield4() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield5() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRejectedV2ReturnBitfield7()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRejectedV2ReturnBitfield7() {
        return numberOfReturnBitfields() >= 7L;
    }

    /**
     * BitSet OrderRejectedV2 byte 7.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRejectedV2ReturnBitfield7()} says it is not on the wire
     */
    public byte orderRejectedV2ReturnBitfield7() {
        if (!hasOrderRejectedV2ReturnBitfield7()) {
            throw new IllegalStateException("Order Rejected V 2 Return Bitfield 7 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRejectedV2ReturnBitfield7());
    }

    /**
     * Order Rejected V 2 Return Bitfield 7 Sub Liquidity Indicator
     *
     * @return bit 0 of {@link #orderRejectedV2ReturnBitfield7()}
     */
    public boolean orderRejectedV2ReturnBitfield7OrderRejectedV2ReturnBitfield7SubLiquidityIndicator() {
        return (orderRejectedV2ReturnBitfield7() & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 7 Trade Report Type Return
     *
     * @return bit 1 of {@link #orderRejectedV2ReturnBitfield7()}
     */
    public boolean orderRejectedV2ReturnBitfield7OrderRejectedV2ReturnBitfield7TradeReportTypeReturn() {
        return ((orderRejectedV2ReturnBitfield7() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 7 Trade Publish Ind Return
     *
     * @return bit 2 of {@link #orderRejectedV2ReturnBitfield7()}
     */
    public boolean orderRejectedV2ReturnBitfield7OrderRejectedV2ReturnBitfield7TradePublishIndReturn() {
        return ((orderRejectedV2ReturnBitfield7() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 7 Text
     *
     * @return bit 3 of {@link #orderRejectedV2ReturnBitfield7()}
     */
    public boolean orderRejectedV2ReturnBitfield7OrderRejectedV2ReturnBitfield7Text() {
        return ((orderRejectedV2ReturnBitfield7() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 7 Bid
     *
     * @return bit 4 of {@link #orderRejectedV2ReturnBitfield7()}
     */
    public boolean orderRejectedV2ReturnBitfield7OrderRejectedV2ReturnBitfield7Bid() {
        return ((orderRejectedV2ReturnBitfield7() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 7 Offer
     *
     * @return bit 5 of {@link #orderRejectedV2ReturnBitfield7()}
     */
    public boolean orderRejectedV2ReturnBitfield7OrderRejectedV2ReturnBitfield7Offer() {
        return ((orderRejectedV2ReturnBitfield7() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 7 Large Size
     *
     * @return bit 6 of {@link #orderRejectedV2ReturnBitfield7()}
     */
    public boolean orderRejectedV2ReturnBitfield7OrderRejectedV2ReturnBitfield7LargeSize() {
        return ((orderRejectedV2ReturnBitfield7() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 7 Last Mkt
     *
     * @return bit 7 of {@link #orderRejectedV2ReturnBitfield7()}
     */
    public boolean orderRejectedV2ReturnBitfield7OrderRejectedV2ReturnBitfield7LastMkt() {
        return ((orderRejectedV2ReturnBitfield7() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRejectedV2ReturnBitfield7() {
        return 91 + (hasOrderRejectedV2ReturnBitfield1() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield2() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield3() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield4() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield5() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield6() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRejectedV2ReturnBitfield8()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRejectedV2ReturnBitfield8() {
        return numberOfReturnBitfields() >= 8L;
    }

    /**
     * BitSet OrderRejectedV2 byte 8.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRejectedV2ReturnBitfield8()} says it is not on the wire
     */
    public byte orderRejectedV2ReturnBitfield8() {
        if (!hasOrderRejectedV2ReturnBitfield8()) {
            throw new IllegalStateException("Order Rejected V 2 Return Bitfield 8 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRejectedV2ReturnBitfield8());
    }

    /**
     * Order Rejected V 2 Return Bitfield 8 Fee Code
     *
     * @return bit 0 of {@link #orderRejectedV2ReturnBitfield8()}
     */
    public boolean orderRejectedV2ReturnBitfield8OrderRejectedV2ReturnBitfield8FeeCode() {
        return (orderRejectedV2ReturnBitfield8() & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 8 Echo Text
     *
     * @return bit 1 of {@link #orderRejectedV2ReturnBitfield8()}
     */
    public boolean orderRejectedV2ReturnBitfield8OrderRejectedV2ReturnBitfield8EchoText() {
        return ((orderRejectedV2ReturnBitfield8() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 8 Stop Px
     *
     * @return bit 2 of {@link #orderRejectedV2ReturnBitfield8()}
     */
    public boolean orderRejectedV2ReturnBitfield8OrderRejectedV2ReturnBitfield8StopPx() {
        return ((orderRejectedV2ReturnBitfield8() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 8 Routing Inst
     *
     * @return bit 3 of {@link #orderRejectedV2ReturnBitfield8()}
     */
    public boolean orderRejectedV2ReturnBitfield8OrderRejectedV2ReturnBitfield8RoutingInst() {
        return ((orderRejectedV2ReturnBitfield8() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 8 Rout Strategy
     *
     * @return bit 4 of {@link #orderRejectedV2ReturnBitfield8()}
     */
    public boolean orderRejectedV2ReturnBitfield8OrderRejectedV2ReturnBitfield8RoutStrategy() {
        return ((orderRejectedV2ReturnBitfield8() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 8 Route Delivery Method
     *
     * @return bit 5 of {@link #orderRejectedV2ReturnBitfield8()}
     */
    public boolean orderRejectedV2ReturnBitfield8OrderRejectedV2ReturnBitfield8RouteDeliveryMethod() {
        return ((orderRejectedV2ReturnBitfield8() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 8 Ex Destination
     *
     * @return bit 6 of {@link #orderRejectedV2ReturnBitfield8()}
     */
    public boolean orderRejectedV2ReturnBitfield8OrderRejectedV2ReturnBitfield8ExDestination() {
        return ((orderRejectedV2ReturnBitfield8() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 8 Trade Report Ref Id
     *
     * @return bit 7 of {@link #orderRejectedV2ReturnBitfield8()}
     */
    public boolean orderRejectedV2ReturnBitfield8OrderRejectedV2ReturnBitfield8TradeReportRefId() {
        return ((orderRejectedV2ReturnBitfield8() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRejectedV2ReturnBitfield8() {
        return 91 + (hasOrderRejectedV2ReturnBitfield1() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield2() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield3() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield4() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield5() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield6() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield7() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRejectedV2ReturnBitfield9()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRejectedV2ReturnBitfield9() {
        return numberOfReturnBitfields() >= 9L;
    }

    /**
     * BitSet OrderRejectedV2 byte 9.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRejectedV2ReturnBitfield9()} says it is not on the wire
     */
    public byte orderRejectedV2ReturnBitfield9() {
        if (!hasOrderRejectedV2ReturnBitfield9()) {
            throw new IllegalStateException("Order Rejected V 2 Return Bitfield 9 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRejectedV2ReturnBitfield9());
    }

    /**
     * Order Rejected V 2 Return Bitfield 9 Marketing Fee Code
     *
     * @return bit 0 of {@link #orderRejectedV2ReturnBitfield9()}
     */
    public boolean orderRejectedV2ReturnBitfield9OrderRejectedV2ReturnBitfield9MarketingFeeCode() {
        return (orderRejectedV2ReturnBitfield9() & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 9 Target Party Id
     *
     * @return bit 1 of {@link #orderRejectedV2ReturnBitfield9()}
     */
    public boolean orderRejectedV2ReturnBitfield9OrderRejectedV2ReturnBitfield9TargetPartyId() {
        return ((orderRejectedV2ReturnBitfield9() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 9 Auction Id
     *
     * @return bit 2 of {@link #orderRejectedV2ReturnBitfield9()}
     */
    public boolean orderRejectedV2ReturnBitfield9OrderRejectedV2ReturnBitfield9AuctionId() {
        return ((orderRejectedV2ReturnBitfield9() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 9 Order Category
     *
     * @return bit 3 of {@link #orderRejectedV2ReturnBitfield9()}
     */
    public boolean orderRejectedV2ReturnBitfield9OrderRejectedV2ReturnBitfield9OrderCategory() {
        return ((orderRejectedV2ReturnBitfield9() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 9 Liquidity Provision
     *
     * @return bit 4 of {@link #orderRejectedV2ReturnBitfield9()}
     */
    public boolean orderRejectedV2ReturnBitfield9OrderRejectedV2ReturnBitfield9LiquidityProvision() {
        return ((orderRejectedV2ReturnBitfield9() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 9 Cmta Number
     *
     * @return bit 5 of {@link #orderRejectedV2ReturnBitfield9()}
     */
    public boolean orderRejectedV2ReturnBitfield9OrderRejectedV2ReturnBitfield9CmtaNumber() {
        return ((orderRejectedV2ReturnBitfield9() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 9 Cross Type
     *
     * @return bit 6 of {@link #orderRejectedV2ReturnBitfield9()}
     */
    public boolean orderRejectedV2ReturnBitfield9OrderRejectedV2ReturnBitfield9CrossType() {
        return ((orderRejectedV2ReturnBitfield9() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 9 Cross Prioritization
     *
     * @return bit 7 of {@link #orderRejectedV2ReturnBitfield9()}
     */
    public boolean orderRejectedV2ReturnBitfield9OrderRejectedV2ReturnBitfield9CrossPrioritization() {
        return ((orderRejectedV2ReturnBitfield9() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRejectedV2ReturnBitfield9() {
        return 91 + (hasOrderRejectedV2ReturnBitfield1() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield2() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield3() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield4() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield5() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield6() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield7() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield8() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRejectedV2ReturnBitfield10()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRejectedV2ReturnBitfield10() {
        return numberOfReturnBitfields() >= 10L;
    }

    /**
     * BitSet OrderRejectedV2 byte 10.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRejectedV2ReturnBitfield10()} says it is not on the wire
     */
    public byte orderRejectedV2ReturnBitfield10() {
        if (!hasOrderRejectedV2ReturnBitfield10()) {
            throw new IllegalStateException("Order Rejected V 2 Return Bitfield 10 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRejectedV2ReturnBitfield10());
    }

    /**
     * Order Rejected V 2 Return Bitfield 10 Cross Id
     *
     * @return bit 0 of {@link #orderRejectedV2ReturnBitfield10()}
     */
    public boolean orderRejectedV2ReturnBitfield10OrderRejectedV2ReturnBitfield10CrossId() {
        return (orderRejectedV2ReturnBitfield10() & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 10 Alloc Qty
     *
     * @return bit 1 of {@link #orderRejectedV2ReturnBitfield10()}
     */
    public boolean orderRejectedV2ReturnBitfield10OrderRejectedV2ReturnBitfield10AllocQty() {
        return ((orderRejectedV2ReturnBitfield10() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 10 Give Up Firm Id
     *
     * @return bit 2 of {@link #orderRejectedV2ReturnBitfield10()}
     */
    public boolean orderRejectedV2ReturnBitfield10OrderRejectedV2ReturnBitfield10GiveUpFirmId() {
        return ((orderRejectedV2ReturnBitfield10() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 10 Routing Firm Id
     *
     * @return bit 3 of {@link #orderRejectedV2ReturnBitfield10()}
     */
    public boolean orderRejectedV2ReturnBitfield10OrderRejectedV2ReturnBitfield10RoutingFirmId() {
        return ((orderRejectedV2ReturnBitfield10() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 10 Waiver Type
     *
     * @return bit 4 of {@link #orderRejectedV2ReturnBitfield10()}
     */
    public boolean orderRejectedV2ReturnBitfield10OrderRejectedV2ReturnBitfield10WaiverType() {
        return ((orderRejectedV2ReturnBitfield10() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 10 Cross Exclusion Indicator
     *
     * @return bit 5 of {@link #orderRejectedV2ReturnBitfield10()}
     */
    public boolean orderRejectedV2ReturnBitfield10OrderRejectedV2ReturnBitfield10CrossExclusionIndicator() {
        return ((orderRejectedV2ReturnBitfield10() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 10 Price Formation
     *
     * @return bit 6 of {@link #orderRejectedV2ReturnBitfield10()}
     */
    public boolean orderRejectedV2ReturnBitfield10OrderRejectedV2ReturnBitfield10PriceFormation() {
        return ((orderRejectedV2ReturnBitfield10() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 10 Client Qualified Role
     *
     * @return bit 7 of {@link #orderRejectedV2ReturnBitfield10()}
     */
    public boolean orderRejectedV2ReturnBitfield10OrderRejectedV2ReturnBitfield10ClientQualifiedRole() {
        return ((orderRejectedV2ReturnBitfield10() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRejectedV2ReturnBitfield10() {
        return 91 + (hasOrderRejectedV2ReturnBitfield1() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield2() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield3() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield4() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield5() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield6() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield7() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield8() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield9() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRejectedV2ReturnBitfield11()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRejectedV2ReturnBitfield11() {
        return numberOfReturnBitfields() >= 11L;
    }

    /**
     * BitSet OrderRejectedV2 byte 11.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRejectedV2ReturnBitfield11()} says it is not on the wire
     */
    public byte orderRejectedV2ReturnBitfield11() {
        if (!hasOrderRejectedV2ReturnBitfield11()) {
            throw new IllegalStateException("Order Rejected V 2 Return Bitfield 11 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRejectedV2ReturnBitfield11());
    }

    /**
     * Order Rejected V 2 Return Bitfield 11 Client Id
     *
     * @return bit 0 of {@link #orderRejectedV2ReturnBitfield11()}
     */
    public boolean orderRejectedV2ReturnBitfield11OrderRejectedV2ReturnBitfield11ClientId() {
        return (orderRejectedV2ReturnBitfield11() & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 11 Investor Id
     *
     * @return bit 1 of {@link #orderRejectedV2ReturnBitfield11()}
     */
    public boolean orderRejectedV2ReturnBitfield11OrderRejectedV2ReturnBitfield11InvestorId() {
        return ((orderRejectedV2ReturnBitfield11() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 11 Executor Id
     *
     * @return bit 2 of {@link #orderRejectedV2ReturnBitfield11()}
     */
    public boolean orderRejectedV2ReturnBitfield11OrderRejectedV2ReturnBitfield11ExecutorId() {
        return ((orderRejectedV2ReturnBitfield11() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 11 Order Origination
     *
     * @return bit 3 of {@link #orderRejectedV2ReturnBitfield11()}
     */
    public boolean orderRejectedV2ReturnBitfield11OrderRejectedV2ReturnBitfield11OrderOrigination() {
        return ((orderRejectedV2ReturnBitfield11() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 11 Algorithmic Indicator
     *
     * @return bit 4 of {@link #orderRejectedV2ReturnBitfield11()}
     */
    public boolean orderRejectedV2ReturnBitfield11OrderRejectedV2ReturnBitfield11AlgorithmicIndicator() {
        return ((orderRejectedV2ReturnBitfield11() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 11 Deferral Reason
     *
     * @return bit 5 of {@link #orderRejectedV2ReturnBitfield11()}
     */
    public boolean orderRejectedV2ReturnBitfield11OrderRejectedV2ReturnBitfield11DeferralReason() {
        return ((orderRejectedV2ReturnBitfield11() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 11 Investor Qualified Role
     *
     * @return bit 6 of {@link #orderRejectedV2ReturnBitfield11()}
     */
    public boolean orderRejectedV2ReturnBitfield11OrderRejectedV2ReturnBitfield11InvestorQualifiedRole() {
        return ((orderRejectedV2ReturnBitfield11() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 11 Executor Qualified Role
     *
     * @return bit 7 of {@link #orderRejectedV2ReturnBitfield11()}
     */
    public boolean orderRejectedV2ReturnBitfield11OrderRejectedV2ReturnBitfield11ExecutorQualifiedRole() {
        return ((orderRejectedV2ReturnBitfield11() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRejectedV2ReturnBitfield11() {
        return 91 + (hasOrderRejectedV2ReturnBitfield1() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield2() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield3() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield4() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield5() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield6() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield7() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield8() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield9() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield10() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRejectedV2ReturnBitfield12()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRejectedV2ReturnBitfield12() {
        return numberOfReturnBitfields() >= 12L;
    }

    /**
     * BitSet OrderRejectedV2 byte 12.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRejectedV2ReturnBitfield12()} says it is not on the wire
     */
    public byte orderRejectedV2ReturnBitfield12() {
        if (!hasOrderRejectedV2ReturnBitfield12()) {
            throw new IllegalStateException("Order Rejected V 2 Return Bitfield 12 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRejectedV2ReturnBitfield12());
    }

    /**
     * Order Rejected V 2 Return Bitfield 12 Cti Code
     *
     * @return bit 0 of {@link #orderRejectedV2ReturnBitfield12()}
     */
    public boolean orderRejectedV2ReturnBitfield12OrderRejectedV2ReturnBitfield12CtiCode() {
        return (orderRejectedV2ReturnBitfield12() & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 12 Manual Order Indicator
     *
     * @return bit 1 of {@link #orderRejectedV2ReturnBitfield12()}
     */
    public boolean orderRejectedV2ReturnBitfield12OrderRejectedV2ReturnBitfield12ManualOrderIndicator() {
        return ((orderRejectedV2ReturnBitfield12() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 12 Operator Id
     *
     * @return bit 2 of {@link #orderRejectedV2ReturnBitfield12()}
     */
    public boolean orderRejectedV2ReturnBitfield12OrderRejectedV2ReturnBitfield12OperatorId() {
        return ((orderRejectedV2ReturnBitfield12() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 12 Trade Date
     *
     * @return bit 3 of {@link #orderRejectedV2ReturnBitfield12()}
     */
    public boolean orderRejectedV2ReturnBitfield12OrderRejectedV2ReturnBitfield12TradeDate() {
        return ((orderRejectedV2ReturnBitfield12() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 12 Clearing Price
     *
     * @return bit 4 of {@link #orderRejectedV2ReturnBitfield12()}
     */
    public boolean orderRejectedV2ReturnBitfield12OrderRejectedV2ReturnBitfield12ClearingPrice() {
        return ((orderRejectedV2ReturnBitfield12() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 12 Clearing Size
     *
     * @return bit 5 of {@link #orderRejectedV2ReturnBitfield12()}
     */
    public boolean orderRejectedV2ReturnBitfield12OrderRejectedV2ReturnBitfield12ClearingSize() {
        return ((orderRejectedV2ReturnBitfield12() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 12 Clearing Symbol
     *
     * @return bit 6 of {@link #orderRejectedV2ReturnBitfield12()}
     */
    public boolean orderRejectedV2ReturnBitfield12OrderRejectedV2ReturnBitfield12ClearingSymbol() {
        return ((orderRejectedV2ReturnBitfield12() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 12 Clearing Optional Data
     *
     * @return bit 7 of {@link #orderRejectedV2ReturnBitfield12()}
     */
    public boolean orderRejectedV2ReturnBitfield12OrderRejectedV2ReturnBitfield12ClearingOptionalData() {
        return ((orderRejectedV2ReturnBitfield12() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRejectedV2ReturnBitfield12() {
        return 91 + (hasOrderRejectedV2ReturnBitfield1() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield2() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield3() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield4() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield5() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield6() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield7() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield8() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield9() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield10() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield11() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRejectedV2ReturnBitfield13()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRejectedV2ReturnBitfield13() {
        return numberOfReturnBitfields() >= 13L;
    }

    /**
     * BitSet OrderRejectedV2 byte 13.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRejectedV2ReturnBitfield13()} says it is not on the wire
     */
    public byte orderRejectedV2ReturnBitfield13() {
        if (!hasOrderRejectedV2ReturnBitfield13()) {
            throw new IllegalStateException("Order Rejected V 2 Return Bitfield 13 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRejectedV2ReturnBitfield13());
    }

    /**
     * Order Rejected V 2 Return Bitfield 13 Cum Qty
     *
     * @return bit 0 of {@link #orderRejectedV2ReturnBitfield13()}
     */
    public boolean orderRejectedV2ReturnBitfield13OrderRejectedV2ReturnBitfield13CumQty() {
        return (orderRejectedV2ReturnBitfield13() & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 13 Day Order Qty
     *
     * @return bit 1 of {@link #orderRejectedV2ReturnBitfield13()}
     */
    public boolean orderRejectedV2ReturnBitfield13OrderRejectedV2ReturnBitfield13DayOrderQty() {
        return ((orderRejectedV2ReturnBitfield13() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 13 Day Cum Qty
     *
     * @return bit 2 of {@link #orderRejectedV2ReturnBitfield13()}
     */
    public boolean orderRejectedV2ReturnBitfield13OrderRejectedV2ReturnBitfield13DayCumQty() {
        return ((orderRejectedV2ReturnBitfield13() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 13 Avg Px
     *
     * @return bit 3 of {@link #orderRejectedV2ReturnBitfield13()}
     */
    public boolean orderRejectedV2ReturnBitfield13OrderRejectedV2ReturnBitfield13AvgPx() {
        return ((orderRejectedV2ReturnBitfield13() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 13 Day Avg Px
     *
     * @return bit 4 of {@link #orderRejectedV2ReturnBitfield13()}
     */
    public boolean orderRejectedV2ReturnBitfield13OrderRejectedV2ReturnBitfield13DayAvgPx() {
        return ((orderRejectedV2ReturnBitfield13() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 13 Pending Status
     *
     * @return bit 5 of {@link #orderRejectedV2ReturnBitfield13()}
     */
    public boolean orderRejectedV2ReturnBitfield13OrderRejectedV2ReturnBitfield13PendingStatus() {
        return ((orderRejectedV2ReturnBitfield13() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 13 Drill Thru Protection
     *
     * @return bit 6 of {@link #orderRejectedV2ReturnBitfield13()}
     */
    public boolean orderRejectedV2ReturnBitfield13OrderRejectedV2ReturnBitfield13DrillThruProtection() {
        return ((orderRejectedV2ReturnBitfield13() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 13 Multileg Reporting Type
     *
     * @return bit 7 of {@link #orderRejectedV2ReturnBitfield13()}
     */
    public boolean orderRejectedV2ReturnBitfield13OrderRejectedV2ReturnBitfield13MultilegReportingType() {
        return ((orderRejectedV2ReturnBitfield13() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRejectedV2ReturnBitfield13() {
        return 91 + (hasOrderRejectedV2ReturnBitfield1() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield2() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield3() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield4() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield5() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield6() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield7() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield8() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield9() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield10() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield11() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield12() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRejectedV2ReturnBitfield14()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRejectedV2ReturnBitfield14() {
        return numberOfReturnBitfields() >= 14L;
    }

    /**
     * BitSet OrderRejectedV2 byte 14.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRejectedV2ReturnBitfield14()} says it is not on the wire
     */
    public byte orderRejectedV2ReturnBitfield14() {
        if (!hasOrderRejectedV2ReturnBitfield14()) {
            throw new IllegalStateException("Order Rejected V 2 Return Bitfield 14 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRejectedV2ReturnBitfield14());
    }

    /**
     * Order Rejected V 2 Return Bitfield 14 Leg Cfi Code
     *
     * @return bit 0 of {@link #orderRejectedV2ReturnBitfield14()}
     */
    public boolean orderRejectedV2ReturnBitfield14OrderRejectedV2ReturnBitfield14LegCfiCode() {
        return (orderRejectedV2ReturnBitfield14() & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 14 Leg Maturity Date
     *
     * @return bit 1 of {@link #orderRejectedV2ReturnBitfield14()}
     */
    public boolean orderRejectedV2ReturnBitfield14OrderRejectedV2ReturnBitfield14LegMaturityDate() {
        return ((orderRejectedV2ReturnBitfield14() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 14 Leg Strike Price
     *
     * @return bit 2 of {@link #orderRejectedV2ReturnBitfield14()}
     */
    public boolean orderRejectedV2ReturnBitfield14OrderRejectedV2ReturnBitfield14LegStrikePrice() {
        return ((orderRejectedV2ReturnBitfield14() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 14 Quote Room Id
     *
     * @return bit 3 of {@link #orderRejectedV2ReturnBitfield14()}
     */
    public boolean orderRejectedV2ReturnBitfield14OrderRejectedV2ReturnBitfield14QuoteRoomId() {
        return ((orderRejectedV2ReturnBitfield14() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 14 Secondary Exec Id
     *
     * @return bit 4 of {@link #orderRejectedV2ReturnBitfield14()}
     */
    public boolean orderRejectedV2ReturnBitfield14OrderRejectedV2ReturnBitfield14SecondaryExecId() {
        return ((orderRejectedV2ReturnBitfield14() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 14 User Request Id
     *
     * @return bit 5 of {@link #orderRejectedV2ReturnBitfield14()}
     */
    public boolean orderRejectedV2ReturnBitfield14OrderRejectedV2ReturnBitfield14UserRequestId() {
        return ((orderRejectedV2ReturnBitfield14() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 14 Username
     *
     * @return bit 6 of {@link #orderRejectedV2ReturnBitfield14()}
     */
    public boolean orderRejectedV2ReturnBitfield14OrderRejectedV2ReturnBitfield14Username() {
        return ((orderRejectedV2ReturnBitfield14() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 14 User Status
     *
     * @return bit 7 of {@link #orderRejectedV2ReturnBitfield14()}
     */
    public boolean orderRejectedV2ReturnBitfield14OrderRejectedV2ReturnBitfield14UserStatus() {
        return ((orderRejectedV2ReturnBitfield14() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRejectedV2ReturnBitfield14() {
        return 91 + (hasOrderRejectedV2ReturnBitfield1() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield2() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield3() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield4() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield5() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield6() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield7() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield8() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield9() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield10() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield11() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield12() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield13() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRejectedV2ReturnBitfield15()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRejectedV2ReturnBitfield15() {
        return numberOfReturnBitfields() >= 15L;
    }

    /**
     * BitSet OrderRejectedV2 byte 15.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRejectedV2ReturnBitfield15()} says it is not on the wire
     */
    public byte orderRejectedV2ReturnBitfield15() {
        if (!hasOrderRejectedV2ReturnBitfield15()) {
            throw new IllegalStateException("Order Rejected V 2 Return Bitfield 15 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRejectedV2ReturnBitfield15());
    }

    /**
     * Order Rejected V 2 Return Bitfield 15 Trade Reporting Indicator
     *
     * @return bit 0 of {@link #orderRejectedV2ReturnBitfield15()}
     */
    public boolean orderRejectedV2ReturnBitfield15OrderRejectedV2ReturnBitfield15TradeReportingIndicator() {
        return (orderRejectedV2ReturnBitfield15() & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 15 Equity Party Id
     *
     * @return bit 1 of {@link #orderRejectedV2ReturnBitfield15()}
     */
    public boolean orderRejectedV2ReturnBitfield15OrderRejectedV2ReturnBitfield15EquityPartyId() {
        return ((orderRejectedV2ReturnBitfield15() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 15 Equity Nbbo Protect
     *
     * @return bit 2 of {@link #orderRejectedV2ReturnBitfield15()}
     */
    public boolean orderRejectedV2ReturnBitfield15OrderRejectedV2ReturnBitfield15EquityNbboProtect() {
        return ((orderRejectedV2ReturnBitfield15() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 15 Mass Cancel Id
     *
     * @return bit 3 of {@link #orderRejectedV2ReturnBitfield15()}
     */
    public boolean orderRejectedV2ReturnBitfield15OrderRejectedV2ReturnBitfield15MassCancelId() {
        return ((orderRejectedV2ReturnBitfield15() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 15 Trade Publish Ind
     *
     * @return bit 4 of {@link #orderRejectedV2ReturnBitfield15()}
     */
    public boolean orderRejectedV2ReturnBitfield15OrderRejectedV2ReturnBitfield15TradePublishInd() {
        return ((orderRejectedV2ReturnBitfield15() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 15 Report Time
     *
     * @return bit 5 of {@link #orderRejectedV2ReturnBitfield15()}
     */
    public boolean orderRejectedV2ReturnBitfield15OrderRejectedV2ReturnBitfield15ReportTime() {
        return ((orderRejectedV2ReturnBitfield15() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 15 Leg Symbol Sfx
     *
     * @return bit 6 of {@link #orderRejectedV2ReturnBitfield15()}
     */
    public boolean orderRejectedV2ReturnBitfield15OrderRejectedV2ReturnBitfield15LegSymbolSfx() {
        return ((orderRejectedV2ReturnBitfield15() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 15 Client Id Attr
     *
     * @return bit 7 of {@link #orderRejectedV2ReturnBitfield15()}
     */
    public boolean orderRejectedV2ReturnBitfield15OrderRejectedV2ReturnBitfield15ClientIdAttr() {
        return ((orderRejectedV2ReturnBitfield15() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRejectedV2ReturnBitfield15() {
        return 91 + (hasOrderRejectedV2ReturnBitfield1() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield2() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield3() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield4() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield5() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield6() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield7() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield8() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield9() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield10() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield11() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield12() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield13() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield14() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRejectedV2ReturnBitfield16()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRejectedV2ReturnBitfield16() {
        return numberOfReturnBitfields() >= 16L;
    }

    /**
     * BitSet OrderRejectedV2 byte 16.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRejectedV2ReturnBitfield16()} says it is not on the wire
     */
    public byte orderRejectedV2ReturnBitfield16() {
        if (!hasOrderRejectedV2ReturnBitfield16()) {
            throw new IllegalStateException("Order Rejected V 2 Return Bitfield 16 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRejectedV2ReturnBitfield16());
    }

    /**
     * Order Rejected V 2 Return Bitfield 16 Frequent Trader Id
     *
     * @return bit 0 of {@link #orderRejectedV2ReturnBitfield16()}
     */
    public boolean orderRejectedV2ReturnBitfield16OrderRejectedV2ReturnBitfield16FrequentTraderId() {
        return (orderRejectedV2ReturnBitfield16() & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 16 Session Eligibility
     *
     * @return bit 1 of {@link #orderRejectedV2ReturnBitfield16()}
     */
    public boolean orderRejectedV2ReturnBitfield16OrderRejectedV2ReturnBitfield16SessionEligibility() {
        return ((orderRejectedV2ReturnBitfield16() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 16 Combo Order
     *
     * @return bit 2 of {@link #orderRejectedV2ReturnBitfield16()}
     */
    public boolean orderRejectedV2ReturnBitfield16OrderRejectedV2ReturnBitfield16ComboOrder() {
        return ((orderRejectedV2ReturnBitfield16() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 16 Compression
     *
     * @return bit 3 of {@link #orderRejectedV2ReturnBitfield16()}
     */
    public boolean orderRejectedV2ReturnBitfield16OrderRejectedV2ReturnBitfield16Compression() {
        return ((orderRejectedV2ReturnBitfield16() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 16 Floor Destination
     *
     * @return bit 4 of {@link #orderRejectedV2ReturnBitfield16()}
     */
    public boolean orderRejectedV2ReturnBitfield16OrderRejectedV2ReturnBitfield16FloorDestination() {
        return ((orderRejectedV2ReturnBitfield16() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 16 Floor Routing Inst
     *
     * @return bit 5 of {@link #orderRejectedV2ReturnBitfield16()}
     */
    public boolean orderRejectedV2ReturnBitfield16OrderRejectedV2ReturnBitfield16FloorRoutingInst() {
        return ((orderRejectedV2ReturnBitfield16() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 16 Multi Class Spread
     *
     * @return bit 6 of {@link #orderRejectedV2ReturnBitfield16()}
     */
    public boolean orderRejectedV2ReturnBitfield16OrderRejectedV2ReturnBitfield16MultiClassSpread() {
        return ((orderRejectedV2ReturnBitfield16() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 16 Order Origin
     *
     * @return bit 7 of {@link #orderRejectedV2ReturnBitfield16()}
     */
    public boolean orderRejectedV2ReturnBitfield16OrderRejectedV2ReturnBitfield16OrderOrigin() {
        return ((orderRejectedV2ReturnBitfield16() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRejectedV2ReturnBitfield16() {
        return 91 + (hasOrderRejectedV2ReturnBitfield1() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield2() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield3() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield4() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield5() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield6() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield7() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield8() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield9() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield10() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield11() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield12() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield13() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield14() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield15() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRejectedV2ReturnBitfield17()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRejectedV2ReturnBitfield17() {
        return numberOfReturnBitfields() >= 17L;
    }

    /**
     * BitSet OrderRejectedV2 byte 17.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRejectedV2ReturnBitfield17()} says it is not on the wire
     */
    public byte orderRejectedV2ReturnBitfield17() {
        if (!hasOrderRejectedV2ReturnBitfield17()) {
            throw new IllegalStateException("Order Rejected V 2 Return Bitfield 17 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRejectedV2ReturnBitfield17());
    }

    /**
     * Order Rejected V 2 Return Bitfield 17 Price Type
     *
     * @return bit 0 of {@link #orderRejectedV2ReturnBitfield17()}
     */
    public boolean orderRejectedV2ReturnBitfield17OrderRejectedV2ReturnBitfield17PriceType() {
        return (orderRejectedV2ReturnBitfield17() & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 17 Strategy Id
     *
     * @return bit 1 of {@link #orderRejectedV2ReturnBitfield17()}
     */
    public boolean orderRejectedV2ReturnBitfield17OrderRejectedV2ReturnBitfield17StrategyId() {
        return ((orderRejectedV2ReturnBitfield17() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 17 Trading Session Id
     *
     * @return bit 2 of {@link #orderRejectedV2ReturnBitfield17()}
     */
    public boolean orderRejectedV2ReturnBitfield17OrderRejectedV2ReturnBitfield17TradingSessionId() {
        return ((orderRejectedV2ReturnBitfield17() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 17 Trade Through Alert Type
     *
     * @return bit 3 of {@link #orderRejectedV2ReturnBitfield17()}
     */
    public boolean orderRejectedV2ReturnBitfield17OrderRejectedV2ReturnBitfield17TradeThroughAlertType() {
        return ((orderRejectedV2ReturnBitfield17() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 17 Sender Location Id
     *
     * @return bit 4 of {@link #orderRejectedV2ReturnBitfield17()}
     */
    public boolean orderRejectedV2ReturnBitfield17OrderRejectedV2ReturnBitfield17SenderLocationId() {
        return ((orderRejectedV2ReturnBitfield17() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 17 Floor Trader Acronym
     *
     * @return bit 5 of {@link #orderRejectedV2ReturnBitfield17()}
     */
    public boolean orderRejectedV2ReturnBitfield17OrderRejectedV2ReturnBitfield17FloorTraderAcronym() {
        return ((orderRejectedV2ReturnBitfield17() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 17 Exec Leg Cfi Code
     *
     * @return bit 6 of {@link #orderRejectedV2ReturnBitfield17()}
     */
    public boolean orderRejectedV2ReturnBitfield17OrderRejectedV2ReturnBitfield17ExecLegCfiCode() {
        return ((orderRejectedV2ReturnBitfield17() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 17 Cust Order Handling Inst
     *
     * @return bit 7 of {@link #orderRejectedV2ReturnBitfield17()}
     */
    public boolean orderRejectedV2ReturnBitfield17OrderRejectedV2ReturnBitfield17CustOrderHandlingInst() {
        return ((orderRejectedV2ReturnBitfield17() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRejectedV2ReturnBitfield17() {
        return 91 + (hasOrderRejectedV2ReturnBitfield1() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield2() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield3() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield4() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield5() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield6() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield7() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield8() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield9() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield10() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield11() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield12() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield13() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield14() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield15() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield16() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRejectedV2ReturnBitfield18()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRejectedV2ReturnBitfield18() {
        return numberOfReturnBitfields() >= 18L;
    }

    /**
     * BitSet OrderRejectedV2 byte 18.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRejectedV2ReturnBitfield18()} says it is not on the wire
     */
    public byte orderRejectedV2ReturnBitfield18() {
        if (!hasOrderRejectedV2ReturnBitfield18()) {
            throw new IllegalStateException("Order Rejected V 2 Return Bitfield 18 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRejectedV2ReturnBitfield18());
    }

    /**
     * Order Rejected V 2 Return Bitfield 18 Account Type
     *
     * @return bit 0 of {@link #orderRejectedV2ReturnBitfield18()}
     */
    public boolean orderRejectedV2ReturnBitfield18OrderRejectedV2ReturnBitfield18AccountType() {
        return (orderRejectedV2ReturnBitfield18() & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 18 Cross Initiator
     *
     * @return bit 1 of {@link #orderRejectedV2ReturnBitfield18()}
     */
    public boolean orderRejectedV2ReturnBitfield18OrderRejectedV2ReturnBitfield18CrossInitiator() {
        return ((orderRejectedV2ReturnBitfield18() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 18 Subreason
     *
     * @return bit 2 of {@link #orderRejectedV2ReturnBitfield18()}
     */
    public boolean orderRejectedV2ReturnBitfield18OrderRejectedV2ReturnBitfield18Subreason() {
        return ((orderRejectedV2ReturnBitfield18() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 18 Cross Trade Flag
     *
     * @return bit 3 of {@link #orderRejectedV2ReturnBitfield18()}
     */
    public boolean orderRejectedV2ReturnBitfield18OrderRejectedV2ReturnBitfield18CrossTradeFlag() {
        return ((orderRejectedV2ReturnBitfield18() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 18 Leg Price
     *
     * @return bit 4 of {@link #orderRejectedV2ReturnBitfield18()}
     */
    public boolean orderRejectedV2ReturnBitfield18OrderRejectedV2ReturnBitfield18LegPrice() {
        return ((orderRejectedV2ReturnBitfield18() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 18 Held Indicator
     *
     * @return bit 5 of {@link #orderRejectedV2ReturnBitfield18()}
     */
    public boolean orderRejectedV2ReturnBitfield18OrderRejectedV2ReturnBitfield18HeldIndicator() {
        return ((orderRejectedV2ReturnBitfield18() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 18 Locate Broker
     *
     * @return bit 6 of {@link #orderRejectedV2ReturnBitfield18()}
     */
    public boolean orderRejectedV2ReturnBitfield18OrderRejectedV2ReturnBitfield18LocateBroker() {
        return ((orderRejectedV2ReturnBitfield18() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 18 Multi Juris Reporting Ind
     *
     * @return bit 7 of {@link #orderRejectedV2ReturnBitfield18()}
     */
    public boolean orderRejectedV2ReturnBitfield18OrderRejectedV2ReturnBitfield18MultiJurisReportingInd() {
        return ((orderRejectedV2ReturnBitfield18() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRejectedV2ReturnBitfield18() {
        return 91 + (hasOrderRejectedV2ReturnBitfield1() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield2() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield3() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield4() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield5() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield6() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield7() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield8() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield9() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield10() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield11() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield12() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield13() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield14() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield15() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield16() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield17() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRejectedV2ReturnBitfield19()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRejectedV2ReturnBitfield19() {
        return numberOfReturnBitfields() >= 19L;
    }

    /**
     * BitSet OrderRejectedV2 byte 19.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRejectedV2ReturnBitfield19()} says it is not on the wire
     */
    public byte orderRejectedV2ReturnBitfield19() {
        if (!hasOrderRejectedV2ReturnBitfield19()) {
            throw new IllegalStateException("Order Rejected V 2 Return Bitfield 19 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRejectedV2ReturnBitfield19());
    }

    /**
     * Order Rejected V 2 Return Bitfield 19 Reserved 1
     *
     * @return bit 0 of {@link #orderRejectedV2ReturnBitfield19()}
     */
    public boolean orderRejectedV2ReturnBitfield19OrderRejectedV2ReturnBitfield19Reserved1() {
        return (orderRejectedV2ReturnBitfield19() & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 19 Reserved 2
     *
     * @return bit 1 of {@link #orderRejectedV2ReturnBitfield19()}
     */
    public boolean orderRejectedV2ReturnBitfield19OrderRejectedV2ReturnBitfield19Reserved2() {
        return ((orderRejectedV2ReturnBitfield19() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 19 Reserved 4
     *
     * @return bit 2 of {@link #orderRejectedV2ReturnBitfield19()}
     */
    public boolean orderRejectedV2ReturnBitfield19OrderRejectedV2ReturnBitfield19Reserved4() {
        return ((orderRejectedV2ReturnBitfield19() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 19 Reserved 8
     *
     * @return bit 3 of {@link #orderRejectedV2ReturnBitfield19()}
     */
    public boolean orderRejectedV2ReturnBitfield19OrderRejectedV2ReturnBitfield19Reserved8() {
        return ((orderRejectedV2ReturnBitfield19() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 19 Intra Firm Trade Ind
     *
     * @return bit 4 of {@link #orderRejectedV2ReturnBitfield19()}
     */
    public boolean orderRejectedV2ReturnBitfield19OrderRejectedV2ReturnBitfield19IntraFirmTradeInd() {
        return ((orderRejectedV2ReturnBitfield19() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 19 Reserved 32
     *
     * @return bit 5 of {@link #orderRejectedV2ReturnBitfield19()}
     */
    public boolean orderRejectedV2ReturnBitfield19OrderRejectedV2ReturnBitfield19Reserved32() {
        return ((orderRejectedV2ReturnBitfield19() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 19 Reserved 64
     *
     * @return bit 6 of {@link #orderRejectedV2ReturnBitfield19()}
     */
    public boolean orderRejectedV2ReturnBitfield19OrderRejectedV2ReturnBitfield19Reserved64() {
        return ((orderRejectedV2ReturnBitfield19() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Rejected V 2 Return Bitfield 19 Reserved 128
     *
     * @return bit 7 of {@link #orderRejectedV2ReturnBitfield19()}
     */
    public boolean orderRejectedV2ReturnBitfield19OrderRejectedV2ReturnBitfield19Reserved128() {
        return ((orderRejectedV2ReturnBitfield19() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRejectedV2ReturnBitfield19() {
        return 91 + (hasOrderRejectedV2ReturnBitfield1() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield2() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield3() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield4() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield5() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield6() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield7() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield8() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield9() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield10() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield11() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield12() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield13() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield14() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield15() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield16() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield17() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield18() ? 1 : 0);
    }

    /**
     * Gets whether {@link #side()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSide() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderRejectedV2ReturnBitfield1() && orderRejectedV2ReturnBitfield1OrderRejectedV2ReturnBitfield1Side());
    }

    /**
     * Corresponds to Side (54) in Cboe FIX. 1 = Buy 2 = Sell
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     * @throws IllegalStateException when {@link #hasSide()} says it is not on the wire
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Corresponds to Side (54) in Cboe FIX. 1 = Buy 2 = Sell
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
        return 91 + (hasOrderRejectedV2ReturnBitfield1() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield2() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield3() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield4() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield5() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield6() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield7() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield8() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield9() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield10() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield11() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield12() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield13() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield14() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield15() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield16() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield17() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield18() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield19() ? 1 : 0);
    }

    /**
     * Gets whether {@link #price()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPrice() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderRejectedV2ReturnBitfield1() && orderRejectedV2ReturnBitfield1OrderRejectedV2ReturnBitfield1Price());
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
        return 91 + (hasOrderRejectedV2ReturnBitfield1() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield2() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield3() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield4() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield5() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield6() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield7() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield8() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield9() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield10() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield11() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield12() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield13() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield14() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield15() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield16() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield17() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield18() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0);
    }

    /**
     * Gets whether {@link #ordType()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrdType() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderRejectedV2ReturnBitfield1() && orderRejectedV2ReturnBitfield1OrderRejectedV2ReturnBitfield1OrdType());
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
        return 91 + (hasOrderRejectedV2ReturnBitfield1() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield2() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield3() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield4() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield5() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield6() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield7() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield8() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield9() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield10() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield11() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield12() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield13() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield14() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield15() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield16() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield17() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield18() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0);
    }

    /**
     * Gets whether {@link #timeInForce()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTimeInForce() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderRejectedV2ReturnBitfield1() && orderRejectedV2ReturnBitfield1OrderRejectedV2ReturnBitfield1TimeInForce());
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
        return 91 + (hasOrderRejectedV2ReturnBitfield1() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield2() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield3() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield4() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield5() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield6() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield7() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield8() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield9() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield10() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield11() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield12() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield13() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield14() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield15() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield16() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield17() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield18() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0);
    }

    /**
     * Gets whether {@link #minQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMinQty() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderRejectedV2ReturnBitfield1() && orderRejectedV2ReturnBitfield1OrderRejectedV2ReturnBitfield1MinQty());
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
        return 91 + (hasOrderRejectedV2ReturnBitfield1() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield2() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield3() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield4() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield5() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield6() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield7() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield8() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield9() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield10() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield11() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield12() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield13() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield14() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield15() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield16() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield17() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield18() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0);
    }

    /**
     * Gets whether {@link #symbolLong()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSymbolLong() {
        return (numberOfReturnBitfields() >= 2L) && (hasOrderRejectedV2ReturnBitfield2() && orderRejectedV2ReturnBitfield2OrderRejectedV2ReturnBitfield2Symbol());
    }

    /**
     * Symbol Long
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasSymbolLong()} says it is not on the wire
     */
    public TextView symbolLong() {
        if (!hasSymbolLong()) {
            throw new IllegalStateException("Symbol Long is not on the wire");
        }
        return symbolLongView.wrap(buffer, offset + offsetOfSymbolLong());
    }

    /**
     * Symbol Long
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasSymbolLong()} says it is not on the wire
     */
    public long symbolLongRaw() {
        if (!hasSymbolLong()) {
            throw new IllegalStateException("Symbol Long is not on the wire");
        }
        return Codec.getLongBE(buffer, offset + offsetOfSymbolLong());
    }

    private int offsetOfSymbolLong() {
        return 91 + (hasOrderRejectedV2ReturnBitfield1() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield2() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield3() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield4() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield5() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield6() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield7() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield8() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield9() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield10() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield11() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield12() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield13() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield14() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield15() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield16() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield17() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield18() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0);
    }

    /**
     * Gets whether {@link #idSource()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasIdSource() {
        return (numberOfReturnBitfields() >= 2L) && (hasOrderRejectedV2ReturnBitfield2() && orderRejectedV2ReturnBitfield2OrderRejectedV2ReturnBitfield2IdSource());
    }

    /**
     * Id Source
     *
     * @return the character
     * @throws IllegalStateException when {@link #hasIdSource()} says it is not on the wire
     */
    public char idSource() {
        if (!hasIdSource()) {
            throw new IllegalStateException("Id Source is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfIdSource()) & 0xFF);
    }

    private int offsetOfIdSource() {
        return 91 + (hasOrderRejectedV2ReturnBitfield1() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield2() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield3() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield4() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield5() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield6() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield7() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield8() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield9() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield10() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield11() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield12() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield13() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield14() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield15() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield16() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield17() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield18() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0);
    }

    /**
     * Gets whether {@link #securityId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSecurityId() {
        return (numberOfReturnBitfields() >= 2L) && (hasOrderRejectedV2ReturnBitfield2() && orderRejectedV2ReturnBitfield2OrderRejectedV2ReturnBitfield2SecurityId());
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
        return 91 + (hasOrderRejectedV2ReturnBitfield1() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield2() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield3() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield4() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield5() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield6() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield7() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield8() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield9() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield10() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield11() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield12() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield13() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield14() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield15() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield16() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield17() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield18() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0);
    }

    /**
     * Gets whether {@link #capacity()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCapacity() {
        return (numberOfReturnBitfields() >= 2L) && (hasOrderRejectedV2ReturnBitfield2() && orderRejectedV2ReturnBitfield2OrderRejectedV2ReturnBitfield2Capacity());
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
        return 91 + (hasOrderRejectedV2ReturnBitfield1() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield2() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield3() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield4() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield5() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield6() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield7() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield8() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield9() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield10() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield11() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield12() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield13() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield14() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield15() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield16() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield17() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield18() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0);
    }

    /**
     * Gets whether {@link #account()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAccount() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderRejectedV2ReturnBitfield3() && orderRejectedV2ReturnBitfield3OrderRejectedV2ReturnBitfield3Account());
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
        return 91 + (hasOrderRejectedV2ReturnBitfield1() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield2() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield3() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield4() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield5() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield6() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield7() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield8() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield9() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield10() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield11() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield12() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield13() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield14() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield15() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield16() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield17() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield18() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0);
    }

    /**
     * Gets whether {@link #clearingFirm()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClearingFirm() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderRejectedV2ReturnBitfield3() && orderRejectedV2ReturnBitfield3OrderRejectedV2ReturnBitfield3ClearingFirm());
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
        return 91 + (hasOrderRejectedV2ReturnBitfield1() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield2() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield3() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield4() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield5() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield6() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield7() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield8() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield9() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield10() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield11() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield12() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield13() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield14() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield15() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield16() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield17() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield18() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0);
    }

    /**
     * Gets whether {@link #clearingAccount()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClearingAccount() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderRejectedV2ReturnBitfield3() && orderRejectedV2ReturnBitfield3OrderRejectedV2ReturnBitfield3ClearingAccount());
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
        return 91 + (hasOrderRejectedV2ReturnBitfield1() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield2() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield3() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield4() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield5() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield6() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield7() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield8() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield9() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield10() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield11() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield12() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield13() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield14() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield15() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield16() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield17() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield18() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0);
    }

    /**
     * Gets whether {@link #displayIndicator()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasDisplayIndicator() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderRejectedV2ReturnBitfield3() && orderRejectedV2ReturnBitfield3OrderRejectedV2ReturnBitfield3DisplayIndicator());
    }

    /**
     * Display Indicator
     *
     * @return the character
     * @throws IllegalStateException when {@link #hasDisplayIndicator()} says it is not on the wire
     */
    public char displayIndicator() {
        if (!hasDisplayIndicator()) {
            throw new IllegalStateException("Display Indicator is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfDisplayIndicator()) & 0xFF);
    }

    private int offsetOfDisplayIndicator() {
        return 91 + (hasOrderRejectedV2ReturnBitfield1() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield2() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield3() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield4() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield5() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield6() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield7() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield8() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield9() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield10() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield11() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield12() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield13() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield14() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield15() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield16() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield17() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield18() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0);
    }

    /**
     * Gets whether {@link #orderQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderQty() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderRejectedV2ReturnBitfield3() && orderRejectedV2ReturnBitfield3OrderRejectedV2ReturnBitfield3OrderQty());
    }

    /**
     * Corresponds to OrderQty (38) in Cboe FIX. Order quantity. System limit is 999,999 con- tracts.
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
        return 91 + (hasOrderRejectedV2ReturnBitfield1() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield2() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield3() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield4() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield5() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield6() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield7() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield8() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield9() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield10() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield11() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield12() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield13() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield14() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield15() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield16() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield17() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield18() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0);
    }

    /**
     * Gets whether {@link #preventMatch()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPreventMatch() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderRejectedV2ReturnBitfield3() && orderRejectedV2ReturnBitfield3OrderRejectedV2ReturnBitfield3PreventMatch());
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
        return 91 + (hasOrderRejectedV2ReturnBitfield1() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield2() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield3() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield4() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield5() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield6() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield7() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield8() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield9() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield10() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield11() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield12() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield13() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield14() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield15() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield16() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield17() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield18() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasOrderQty() ? 4 : 0);
    }

    /**
     * Gets whether {@link #openClose()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOpenClose() {
        return (numberOfReturnBitfields() >= 4L) && (hasOrderRejectedV2ReturnBitfield4() && orderRejectedV2ReturnBitfield4OrderRejectedV2ReturnBitfield4OpenClose());
    }

    /**
     * Open Close
     *
     * @return the value, or null when the protocol declares none for {@link #openCloseRaw()}
     * @throws IllegalStateException when {@link #hasOpenClose()} says it is not on the wire
     */
    public OpenClose openClose() {
        return OpenClose.get(openCloseRaw());
    }

    /**
     * Open Close
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasOpenClose()} says it is not on the wire
     */
    public char openCloseRaw() {
        if (!hasOpenClose()) {
            throw new IllegalStateException("Open Close is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfOpenClose()) & 0xFF);
    }

    private int offsetOfOpenClose() {
        return 91 + (hasOrderRejectedV2ReturnBitfield1() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield2() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield3() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield4() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield5() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield6() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield7() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield8() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield9() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield10() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield11() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield12() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield13() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield14() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield15() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield16() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield17() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield18() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0);
    }

    /**
     * Gets whether {@link #secondaryOrderId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSecondaryOrderId() {
        return (numberOfReturnBitfields() >= 6L) && (hasOrderRejectedV2ReturnBitfield6() && orderRejectedV2ReturnBitfield6OrderRejectedV2ReturnBitfield6SecondaryOrderId());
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
        return 91 + (hasOrderRejectedV2ReturnBitfield1() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield2() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield3() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield4() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield5() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield6() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield7() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield8() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield9() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield10() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield11() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield12() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield13() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield14() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield15() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield16() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield17() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield18() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOpenClose() ? 1 : 0);
    }

    /**
     * Gets whether {@link #extExecInst()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasExtExecInst() {
        return (numberOfReturnBitfields() >= 6L) && (hasOrderRejectedV2ReturnBitfield6() && orderRejectedV2ReturnBitfield6OrderRejectedV2ReturnBitfield6ExtExecInst());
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
        return 91 + (hasOrderRejectedV2ReturnBitfield1() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield2() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield3() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield4() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield5() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield6() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield7() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield8() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield9() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield10() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield11() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield12() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield13() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield14() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield15() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield16() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield17() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield18() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOpenClose() ? 1 : 0) + (hasSecondaryOrderId() ? 8 : 0);
    }

    /**
     * Gets whether {@link #stopPx()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasStopPx() {
        return (numberOfReturnBitfields() >= 8L) && (hasOrderRejectedV2ReturnBitfield8() && orderRejectedV2ReturnBitfield8OrderRejectedV2ReturnBitfield8StopPx());
    }

    /**
     * Stop Px
     *
     * @return the raw integer, the value times ten to the power of STOP_PX_DECIMALS
     * @throws IllegalStateException when {@link #hasStopPx()} says it is not on the wire
     */
    public long stopPx() {
        if (!hasStopPx()) {
            throw new IllegalStateException("Stop Px is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfStopPx());
    }

    private int offsetOfStopPx() {
        return 91 + (hasOrderRejectedV2ReturnBitfield1() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield2() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield3() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield4() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield5() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield6() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield7() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield8() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield9() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield10() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield11() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield12() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield13() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield14() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield15() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield16() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield17() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield18() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOpenClose() ? 1 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasExtExecInst() ? 1 : 0);
    }

    /**
     * Gets whether {@link #routingInst()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasRoutingInst() {
        return (numberOfReturnBitfields() >= 8L) && (hasOrderRejectedV2ReturnBitfield8() && orderRejectedV2ReturnBitfield8OrderRejectedV2ReturnBitfield8RoutingInst());
    }

    /**
     * Routing Inst
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasRoutingInst()} says it is not on the wire
     */
    public TextView routingInst() {
        if (!hasRoutingInst()) {
            throw new IllegalStateException("Routing Inst is not on the wire");
        }
        return routingInstView.wrap(buffer, offset + offsetOfRoutingInst());
    }

    /**
     * Routing Inst
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasRoutingInst()} says it is not on the wire
     */
    public long routingInstRaw() {
        if (!hasRoutingInst()) {
            throw new IllegalStateException("Routing Inst is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfRoutingInst()) & 0xFFFFFFFFL);
    }

    private int offsetOfRoutingInst() {
        return 91 + (hasOrderRejectedV2ReturnBitfield1() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield2() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield3() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield4() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield5() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield6() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield7() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield8() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield9() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield10() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield11() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield12() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield13() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield14() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield15() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield16() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield17() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield18() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOpenClose() ? 1 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasExtExecInst() ? 1 : 0) + (hasStopPx() ? 8 : 0);
    }

    /**
     * Gets whether {@link #liquidityProvision()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLiquidityProvision() {
        return (numberOfReturnBitfields() >= 9L) && (hasOrderRejectedV2ReturnBitfield9() && orderRejectedV2ReturnBitfield9OrderRejectedV2ReturnBitfield9LiquidityProvision());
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
        return 91 + (hasOrderRejectedV2ReturnBitfield1() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield2() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield3() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield4() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield5() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield6() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield7() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield8() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield9() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield10() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield11() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield12() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield13() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield14() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield15() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield16() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield17() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield18() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOpenClose() ? 1 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasExtExecInst() ? 1 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0);
    }

    /**
     * Gets whether {@link #clientQualifiedRole()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClientQualifiedRole() {
        return (numberOfReturnBitfields() >= 10L) && (hasOrderRejectedV2ReturnBitfield10() && orderRejectedV2ReturnBitfield10OrderRejectedV2ReturnBitfield10ClientQualifiedRole());
    }

    /**
     * Client Qualified Role
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasClientQualifiedRole()} says it is not on the wire
     */
    public short clientQualifiedRole() {
        if (!hasClientQualifiedRole()) {
            throw new IllegalStateException("Client Qualified Role is not on the wire");
        }
        return (short) (buffer.getByte(offset + offsetOfClientQualifiedRole()) & 0xFF);
    }

    private int offsetOfClientQualifiedRole() {
        return 91 + (hasOrderRejectedV2ReturnBitfield1() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield2() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield3() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield4() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield5() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield6() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield7() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield8() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield9() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield10() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield11() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield12() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield13() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield14() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield15() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield16() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield17() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield18() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOpenClose() ? 1 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasExtExecInst() ? 1 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasLiquidityProvision() ? 1 : 0);
    }

    /**
     * Gets whether {@link #clientId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClientId() {
        return (numberOfReturnBitfields() >= 11L) && (hasOrderRejectedV2ReturnBitfield11() && orderRejectedV2ReturnBitfield11OrderRejectedV2ReturnBitfield11ClientId());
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
        return 91 + (hasOrderRejectedV2ReturnBitfield1() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield2() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield3() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield4() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield5() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield6() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield7() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield8() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield9() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield10() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield11() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield12() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield13() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield14() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield15() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield16() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield17() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield18() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOpenClose() ? 1 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasExtExecInst() ? 1 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasLiquidityProvision() ? 1 : 0) + (hasClientQualifiedRole() ? 1 : 0);
    }

    /**
     * Gets whether {@link #investorId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasInvestorId() {
        return (numberOfReturnBitfields() >= 11L) && (hasOrderRejectedV2ReturnBitfield11() && orderRejectedV2ReturnBitfield11OrderRejectedV2ReturnBitfield11InvestorId());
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
        return 91 + (hasOrderRejectedV2ReturnBitfield1() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield2() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield3() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield4() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield5() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield6() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield7() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield8() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield9() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield10() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield11() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield12() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield13() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield14() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield15() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield16() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield17() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield18() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOpenClose() ? 1 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasExtExecInst() ? 1 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasLiquidityProvision() ? 1 : 0) + (hasClientQualifiedRole() ? 1 : 0) + (hasClientId() ? 4 : 0);
    }

    /**
     * Gets whether {@link #executorId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasExecutorId() {
        return (numberOfReturnBitfields() >= 11L) && (hasOrderRejectedV2ReturnBitfield11() && orderRejectedV2ReturnBitfield11OrderRejectedV2ReturnBitfield11ExecutorId());
    }

    /**
     * Executor Id
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasExecutorId()} says it is not on the wire
     */
    public long executorId() {
        if (!hasExecutorId()) {
            throw new IllegalStateException("Executor Id is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfExecutorId()) & 0xFFFFFFFFL;
    }

    private int offsetOfExecutorId() {
        return 91 + (hasOrderRejectedV2ReturnBitfield1() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield2() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield3() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield4() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield5() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield6() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield7() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield8() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield9() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield10() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield11() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield12() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield13() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield14() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield15() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield16() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield17() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield18() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOpenClose() ? 1 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasExtExecInst() ? 1 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasLiquidityProvision() ? 1 : 0) + (hasClientQualifiedRole() ? 1 : 0) + (hasClientId() ? 4 : 0) + (hasInvestorId() ? 4 : 0);
    }

    /**
     * Gets whether {@link #orderOrigination()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderOrigination() {
        return (numberOfReturnBitfields() >= 11L) && (hasOrderRejectedV2ReturnBitfield11() && orderRejectedV2ReturnBitfield11OrderRejectedV2ReturnBitfield11OrderOrigination());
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
        return 91 + (hasOrderRejectedV2ReturnBitfield1() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield2() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield3() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield4() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield5() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield6() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield7() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield8() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield9() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield10() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield11() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield12() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield13() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield14() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield15() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield16() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield17() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield18() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOpenClose() ? 1 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasExtExecInst() ? 1 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasLiquidityProvision() ? 1 : 0) + (hasClientQualifiedRole() ? 1 : 0) + (hasClientId() ? 4 : 0) + (hasInvestorId() ? 4 : 0) + (hasExecutorId() ? 4 : 0);
    }

    /**
     * Gets whether {@link #algorithmicIndicator()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAlgorithmicIndicator() {
        return (numberOfReturnBitfields() >= 11L) && (hasOrderRejectedV2ReturnBitfield11() && orderRejectedV2ReturnBitfield11OrderRejectedV2ReturnBitfield11AlgorithmicIndicator());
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
        return 91 + (hasOrderRejectedV2ReturnBitfield1() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield2() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield3() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield4() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield5() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield6() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield7() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield8() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield9() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield10() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield11() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield12() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield13() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield14() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield15() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield16() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield17() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield18() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOpenClose() ? 1 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasExtExecInst() ? 1 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasLiquidityProvision() ? 1 : 0) + (hasClientQualifiedRole() ? 1 : 0) + (hasClientId() ? 4 : 0) + (hasInvestorId() ? 4 : 0) + (hasExecutorId() ? 4 : 0) + (hasOrderOrigination() ? 1 : 0);
    }

    /**
     * Gets whether {@link #investorQualifiedRole()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasInvestorQualifiedRole() {
        return (numberOfReturnBitfields() >= 11L) && (hasOrderRejectedV2ReturnBitfield11() && orderRejectedV2ReturnBitfield11OrderRejectedV2ReturnBitfield11InvestorQualifiedRole());
    }

    /**
     * Investor Qualified Role
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasInvestorQualifiedRole()} says it is not on the wire
     */
    public short investorQualifiedRole() {
        if (!hasInvestorQualifiedRole()) {
            throw new IllegalStateException("Investor Qualified Role is not on the wire");
        }
        return (short) (buffer.getByte(offset + offsetOfInvestorQualifiedRole()) & 0xFF);
    }

    private int offsetOfInvestorQualifiedRole() {
        return 91 + (hasOrderRejectedV2ReturnBitfield1() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield2() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield3() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield4() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield5() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield6() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield7() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield8() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield9() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield10() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield11() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield12() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield13() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield14() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield15() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield16() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield17() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield18() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOpenClose() ? 1 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasExtExecInst() ? 1 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasLiquidityProvision() ? 1 : 0) + (hasClientQualifiedRole() ? 1 : 0) + (hasClientId() ? 4 : 0) + (hasInvestorId() ? 4 : 0) + (hasExecutorId() ? 4 : 0) + (hasOrderOrigination() ? 1 : 0) + (hasAlgorithmicIndicator() ? 1 : 0);
    }

    /**
     * Gets whether {@link #executorQualifiedRole()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasExecutorQualifiedRole() {
        return (numberOfReturnBitfields() >= 11L) && (hasOrderRejectedV2ReturnBitfield11() && orderRejectedV2ReturnBitfield11OrderRejectedV2ReturnBitfield11ExecutorQualifiedRole());
    }

    /**
     * Executor Qualified Role
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasExecutorQualifiedRole()} says it is not on the wire
     */
    public short executorQualifiedRole() {
        if (!hasExecutorQualifiedRole()) {
            throw new IllegalStateException("Executor Qualified Role is not on the wire");
        }
        return (short) (buffer.getByte(offset + offsetOfExecutorQualifiedRole()) & 0xFF);
    }

    private int offsetOfExecutorQualifiedRole() {
        return 91 + (hasOrderRejectedV2ReturnBitfield1() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield2() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield3() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield4() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield5() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield6() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield7() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield8() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield9() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield10() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield11() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield12() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield13() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield14() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield15() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield16() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield17() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield18() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOpenClose() ? 1 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasExtExecInst() ? 1 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasLiquidityProvision() ? 1 : 0) + (hasClientQualifiedRole() ? 1 : 0) + (hasClientId() ? 4 : 0) + (hasInvestorId() ? 4 : 0) + (hasExecutorId() ? 4 : 0) + (hasOrderOrigination() ? 1 : 0) + (hasAlgorithmicIndicator() ? 1 : 0) + (hasInvestorQualifiedRole() ? 1 : 0);
    }

    /**
     * Gets whether {@link #custOrderHandlingInst()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCustOrderHandlingInst() {
        return (numberOfReturnBitfields() >= 17L) && (hasOrderRejectedV2ReturnBitfield17() && orderRejectedV2ReturnBitfield17OrderRejectedV2ReturnBitfield17CustOrderHandlingInst());
    }

    /**
     * Cust Order Handling Inst
     *
     * @return the value, or null when the protocol declares none for {@link #custOrderHandlingInstRaw()}
     * @throws IllegalStateException when {@link #hasCustOrderHandlingInst()} says it is not on the wire
     */
    public CustOrderHandlingInst custOrderHandlingInst() {
        return CustOrderHandlingInst.get(custOrderHandlingInstRaw());
    }

    /**
     * Cust Order Handling Inst
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasCustOrderHandlingInst()} says it is not on the wire
     */
    public char custOrderHandlingInstRaw() {
        if (!hasCustOrderHandlingInst()) {
            throw new IllegalStateException("Cust Order Handling Inst is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfCustOrderHandlingInst()) & 0xFF);
    }

    private int offsetOfCustOrderHandlingInst() {
        return 91 + (hasOrderRejectedV2ReturnBitfield1() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield2() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield3() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield4() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield5() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield6() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield7() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield8() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield9() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield10() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield11() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield12() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield13() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield14() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield15() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield16() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield17() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield18() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOpenClose() ? 1 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasExtExecInst() ? 1 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasLiquidityProvision() ? 1 : 0) + (hasClientQualifiedRole() ? 1 : 0) + (hasClientId() ? 4 : 0) + (hasInvestorId() ? 4 : 0) + (hasExecutorId() ? 4 : 0) + (hasOrderOrigination() ? 1 : 0) + (hasAlgorithmicIndicator() ? 1 : 0) + (hasInvestorQualifiedRole() ? 1 : 0) + (hasExecutorQualifiedRole() ? 1 : 0);
    }

    /**
     * Gets whether {@link #accountType()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAccountType() {
        return (numberOfReturnBitfields() >= 18L) && (hasOrderRejectedV2ReturnBitfield18() && orderRejectedV2ReturnBitfield18OrderRejectedV2ReturnBitfield18AccountType());
    }

    /**
     * Account Type
     *
     * @return the value, or null when the protocol declares none for {@link #accountTypeRaw()}
     * @throws IllegalStateException when {@link #hasAccountType()} says it is not on the wire
     */
    public AccountType accountType() {
        return AccountType.get(accountTypeRaw());
    }

    /**
     * Account Type
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasAccountType()} says it is not on the wire
     */
    public char accountTypeRaw() {
        if (!hasAccountType()) {
            throw new IllegalStateException("Account Type is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfAccountType()) & 0xFF);
    }

    private int offsetOfAccountType() {
        return 91 + (hasOrderRejectedV2ReturnBitfield1() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield2() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield3() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield4() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield5() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield6() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield7() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield8() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield9() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield10() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield11() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield12() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield13() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield14() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield15() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield16() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield17() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield18() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOpenClose() ? 1 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasExtExecInst() ? 1 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasLiquidityProvision() ? 1 : 0) + (hasClientQualifiedRole() ? 1 : 0) + (hasClientId() ? 4 : 0) + (hasInvestorId() ? 4 : 0) + (hasExecutorId() ? 4 : 0) + (hasOrderOrigination() ? 1 : 0) + (hasAlgorithmicIndicator() ? 1 : 0) + (hasInvestorQualifiedRole() ? 1 : 0) + (hasExecutorQualifiedRole() ? 1 : 0) + (hasCustOrderHandlingInst() ? 1 : 0);
    }

    /**
     * Gets whether {@link #subreason()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSubreason() {
        return (numberOfReturnBitfields() >= 18L) && (hasOrderRejectedV2ReturnBitfield18() && orderRejectedV2ReturnBitfield18OrderRejectedV2ReturnBitfield18Subreason());
    }

    /**
     * Subreason
     *
     * @return the value, or null when the protocol declares none for {@link #subreasonRaw()}
     * @throws IllegalStateException when {@link #hasSubreason()} says it is not on the wire
     */
    public Subreason subreason() {
        return Subreason.get(subreasonRaw());
    }

    /**
     * Subreason
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasSubreason()} says it is not on the wire
     */
    public char subreasonRaw() {
        if (!hasSubreason()) {
            throw new IllegalStateException("Subreason is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfSubreason()) & 0xFF);
    }

    private int offsetOfSubreason() {
        return 91 + (hasOrderRejectedV2ReturnBitfield1() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield2() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield3() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield4() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield5() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield6() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield7() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield8() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield9() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield10() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield11() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield12() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield13() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield14() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield15() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield16() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield17() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield18() ? 1 : 0) + (hasOrderRejectedV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOpenClose() ? 1 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasExtExecInst() ? 1 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasLiquidityProvision() ? 1 : 0) + (hasClientQualifiedRole() ? 1 : 0) + (hasClientId() ? 4 : 0) + (hasInvestorId() ? 4 : 0) + (hasExecutorId() ? 4 : 0) + (hasOrderOrigination() ? 1 : 0) + (hasAlgorithmicIndicator() ? 1 : 0) + (hasInvestorQualifiedRole() ? 1 : 0) + (hasExecutorQualifiedRole() ? 1 : 0) + (hasCustOrderHandlingInst() ? 1 : 0) + (hasAccountType() ? 1 : 0);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactionTime=").append(transactionTime());
        builder.append(", clOrdId=").append(clOrdId());
        OrderRejectReason orderRejectReason = orderRejectReason();
        if (orderRejectReason == null) {
            builder.append(", orderRejectReason=").append(orderRejectReasonRaw());
        }
        else {
            builder.append(", orderRejectReason=").append(orderRejectReason.name());
        }
        builder.append(", text=").append(text());
        builder.append(", numberOfReturnBitfields=").append(numberOfReturnBitfields());
        if (hasOrderRejectedV2ReturnBitfield1()) {
            builder.append(", orderRejectedV2ReturnBitfield1=").append(orderRejectedV2ReturnBitfield1());
        }
        if (hasOrderRejectedV2ReturnBitfield2()) {
            builder.append(", orderRejectedV2ReturnBitfield2=").append(orderRejectedV2ReturnBitfield2());
        }
        if (hasOrderRejectedV2ReturnBitfield3()) {
            builder.append(", orderRejectedV2ReturnBitfield3=").append(orderRejectedV2ReturnBitfield3());
        }
        if (hasOrderRejectedV2ReturnBitfield4()) {
            builder.append(", orderRejectedV2ReturnBitfield4=").append(orderRejectedV2ReturnBitfield4());
        }
        if (hasOrderRejectedV2ReturnBitfield5()) {
            builder.append(", orderRejectedV2ReturnBitfield5=").append(orderRejectedV2ReturnBitfield5());
        }
        if (hasOrderRejectedV2ReturnBitfield6()) {
            builder.append(", orderRejectedV2ReturnBitfield6=").append(orderRejectedV2ReturnBitfield6());
        }
        if (hasOrderRejectedV2ReturnBitfield7()) {
            builder.append(", orderRejectedV2ReturnBitfield7=").append(orderRejectedV2ReturnBitfield7());
        }
        if (hasOrderRejectedV2ReturnBitfield8()) {
            builder.append(", orderRejectedV2ReturnBitfield8=").append(orderRejectedV2ReturnBitfield8());
        }
        if (hasOrderRejectedV2ReturnBitfield9()) {
            builder.append(", orderRejectedV2ReturnBitfield9=").append(orderRejectedV2ReturnBitfield9());
        }
        if (hasOrderRejectedV2ReturnBitfield10()) {
            builder.append(", orderRejectedV2ReturnBitfield10=").append(orderRejectedV2ReturnBitfield10());
        }
        if (hasOrderRejectedV2ReturnBitfield11()) {
            builder.append(", orderRejectedV2ReturnBitfield11=").append(orderRejectedV2ReturnBitfield11());
        }
        if (hasOrderRejectedV2ReturnBitfield12()) {
            builder.append(", orderRejectedV2ReturnBitfield12=").append(orderRejectedV2ReturnBitfield12());
        }
        if (hasOrderRejectedV2ReturnBitfield13()) {
            builder.append(", orderRejectedV2ReturnBitfield13=").append(orderRejectedV2ReturnBitfield13());
        }
        if (hasOrderRejectedV2ReturnBitfield14()) {
            builder.append(", orderRejectedV2ReturnBitfield14=").append(orderRejectedV2ReturnBitfield14());
        }
        if (hasOrderRejectedV2ReturnBitfield15()) {
            builder.append(", orderRejectedV2ReturnBitfield15=").append(orderRejectedV2ReturnBitfield15());
        }
        if (hasOrderRejectedV2ReturnBitfield16()) {
            builder.append(", orderRejectedV2ReturnBitfield16=").append(orderRejectedV2ReturnBitfield16());
        }
        if (hasOrderRejectedV2ReturnBitfield17()) {
            builder.append(", orderRejectedV2ReturnBitfield17=").append(orderRejectedV2ReturnBitfield17());
        }
        if (hasOrderRejectedV2ReturnBitfield18()) {
            builder.append(", orderRejectedV2ReturnBitfield18=").append(orderRejectedV2ReturnBitfield18());
        }
        if (hasOrderRejectedV2ReturnBitfield19()) {
            builder.append(", orderRejectedV2ReturnBitfield19=").append(orderRejectedV2ReturnBitfield19());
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
        if (hasPrice()) {
            builder.append(", price=").append(price());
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
        if (hasSymbolLong()) {
            builder.append(", symbolLong=").append(symbolLong());
        }
        if (hasIdSource()) {
            builder.append(", idSource=").append(idSource());
        }
        if (hasSecurityId()) {
            builder.append(", securityId=").append(securityId());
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
            builder.append(", displayIndicator=").append(displayIndicator());
        }
        if (hasOrderQty()) {
            builder.append(", orderQty=").append(orderQty());
        }
        if (hasPreventMatch()) {
            builder.append(", preventMatch=").append(preventMatch());
        }
        if (hasOpenClose()) {
            OpenClose openClose = openClose();
            if (openClose == null) {
                builder.append(", openClose=").append(openCloseRaw());
            }
            else {
                builder.append(", openClose=").append(openClose.name());
            }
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
        if (hasStopPx()) {
            builder.append(", stopPx=").append(stopPx());
        }
        if (hasRoutingInst()) {
            builder.append(", routingInst=").append(routingInst());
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
        if (hasClientQualifiedRole()) {
            builder.append(", clientQualifiedRole=").append(clientQualifiedRole());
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
            builder.append(", executorId=").append(executorId());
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
            builder.append(", investorQualifiedRole=").append(investorQualifiedRole());
        }
        if (hasExecutorQualifiedRole()) {
            builder.append(", executorQualifiedRole=").append(executorQualifiedRole());
        }
        if (hasCustOrderHandlingInst()) {
            CustOrderHandlingInst custOrderHandlingInst = custOrderHandlingInst();
            if (custOrderHandlingInst == null) {
                builder.append(", custOrderHandlingInst=").append(custOrderHandlingInstRaw());
            }
            else {
                builder.append(", custOrderHandlingInst=").append(custOrderHandlingInst.name());
            }
        }
        if (hasAccountType()) {
            AccountType accountType = accountType();
            if (accountType == null) {
                builder.append(", accountType=").append(accountTypeRaw());
            }
            else {
                builder.append(", accountType=").append(accountType.name());
            }
        }
        if (hasSubreason()) {
            Subreason subreason = subreason();
            if (subreason == null) {
                builder.append(", subreason=").append(subreasonRaw());
            }
            else {
                builder.append(", subreason=").append(subreason.name());
            }
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
