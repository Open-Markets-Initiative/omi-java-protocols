package omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.messages.application;

import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.enums.AccountType;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.enums.AlgorithmicIndicator;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.enums.BaseLiquidityIndicator;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.enums.Capacity;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.enums.ClientId;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.enums.CustOrderHandlingInst;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.enums.ExtExecInst;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.enums.LiquidityProvision;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.enums.OpenClose;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.enums.OrdType;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.enums.OrderOrigination;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.enums.Side;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.enums.SubLiquidityIndicator;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.enums.TimeInForce;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.types.Codec;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.types.Flyweight;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.types.Message;
import omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.types.TextView;

/**
 * Represents the OrderAcknowledgmentV2Message message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Order Acknowledgment V2 Message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderAcknowledgmentV2Message extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Acknowledgment V 2 Message";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 38;

    /**
     * Where {@link #transactionTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_TIME_OFFSET = 0;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 8;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 28;

    /**
     * Where {@link #numberOfReturnBitfields()} starts, from the message's start.
     */
    public static final int NUMBER_OF_RETURN_BITFIELDS_OFFSET = 37;

    /**
     * Where {@link #orderAcknowledgmentV2ReturnBitfield1()} starts, from the message's start.
     */
    public static final int ORDER_ACKNOWLEDGMENT_V2_RETURN_BITFIELD_1_OFFSET = 38;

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

    /**
     * The decimal places of {@link #stopPx()}: its raw integer is the value times ten to this power.
     */
    public static final int STOP_PX_DECIMALS = 4;

    /**
     * The decimal places of {@link #drillThruProtection()}: its raw integer is the value times ten to this power.
     */
    public static final int DRILL_THRU_PROTECTION_DECIMALS = 4;

    private final TextView clOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView symbolLongView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView securityIdView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView accountView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView clearingFirmView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView clearingAccountView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView preventMatchView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView origClOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView routingInstView = new TextView(4, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderAcknowledgmentV2Message() {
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
        if (hasOrderAcknowledgmentV2ReturnBitfield1()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderAcknowledgmentV2ReturnBitfield2()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderAcknowledgmentV2ReturnBitfield3()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderAcknowledgmentV2ReturnBitfield4()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderAcknowledgmentV2ReturnBitfield5()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderAcknowledgmentV2ReturnBitfield6()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderAcknowledgmentV2ReturnBitfield7()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderAcknowledgmentV2ReturnBitfield8()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderAcknowledgmentV2ReturnBitfield9()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderAcknowledgmentV2ReturnBitfield10()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderAcknowledgmentV2ReturnBitfield11()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderAcknowledgmentV2ReturnBitfield12()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderAcknowledgmentV2ReturnBitfield13()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderAcknowledgmentV2ReturnBitfield14()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderAcknowledgmentV2ReturnBitfield15()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderAcknowledgmentV2ReturnBitfield16()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderAcknowledgmentV2ReturnBitfield17()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderAcknowledgmentV2ReturnBitfield18()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderAcknowledgmentV2ReturnBitfield19()) {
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
        if (hasSubLiquidityIndicator()) {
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
        if (hasAuctionId()) {
            length += 8;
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
        if (hasDrillThruProtection()) {
            length += 8;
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
     * Corresponds to OrderID (37) in Cboe FIX. Order identifier supplied by Cboe. This identi- fier corresponds to the identifiers used in Cboe market data products.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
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
     * Gets whether {@link #orderAcknowledgmentV2ReturnBitfield1()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderAcknowledgmentV2ReturnBitfield1() {
        return numberOfReturnBitfields() >= 1L;
    }

    /**
     * BitSet OrderAcknowledgmentV2 byte 1.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderAcknowledgmentV2ReturnBitfield1()} says it is not on the wire
     */
    public byte orderAcknowledgmentV2ReturnBitfield1() {
        if (!hasOrderAcknowledgmentV2ReturnBitfield1()) {
            throw new IllegalStateException("Order Acknowledgment V 2 Return Bitfield 1 is not on the wire");
        }
        return buffer.getByte(offset + ORDER_ACKNOWLEDGMENT_V2_RETURN_BITFIELD_1_OFFSET);
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 1 Side
     *
     * @return bit 0 of {@link #orderAcknowledgmentV2ReturnBitfield1()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield1OrderAcknowledgmentV2ReturnBitfield1Side() {
        return (orderAcknowledgmentV2ReturnBitfield1() & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 1 Peg Difference
     *
     * @return bit 1 of {@link #orderAcknowledgmentV2ReturnBitfield1()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield1OrderAcknowledgmentV2ReturnBitfield1PegDifference() {
        return ((orderAcknowledgmentV2ReturnBitfield1() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 1 Price
     *
     * @return bit 2 of {@link #orderAcknowledgmentV2ReturnBitfield1()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield1OrderAcknowledgmentV2ReturnBitfield1Price() {
        return ((orderAcknowledgmentV2ReturnBitfield1() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 1 Exec Inst
     *
     * @return bit 3 of {@link #orderAcknowledgmentV2ReturnBitfield1()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield1OrderAcknowledgmentV2ReturnBitfield1ExecInst() {
        return ((orderAcknowledgmentV2ReturnBitfield1() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 1 Ord Type
     *
     * @return bit 4 of {@link #orderAcknowledgmentV2ReturnBitfield1()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield1OrderAcknowledgmentV2ReturnBitfield1OrdType() {
        return ((orderAcknowledgmentV2ReturnBitfield1() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 1 Time In Force
     *
     * @return bit 5 of {@link #orderAcknowledgmentV2ReturnBitfield1()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield1OrderAcknowledgmentV2ReturnBitfield1TimeInForce() {
        return ((orderAcknowledgmentV2ReturnBitfield1() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 1 Min Qty
     *
     * @return bit 6 of {@link #orderAcknowledgmentV2ReturnBitfield1()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield1OrderAcknowledgmentV2ReturnBitfield1MinQty() {
        return ((orderAcknowledgmentV2ReturnBitfield1() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 1 Max Remove Pct
     *
     * @return bit 7 of {@link #orderAcknowledgmentV2ReturnBitfield1()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield1OrderAcknowledgmentV2ReturnBitfield1MaxRemovePct() {
        return ((orderAcknowledgmentV2ReturnBitfield1() >>> 7) & 1L) != 0L;
    }

    /**
     * Gets whether {@link #orderAcknowledgmentV2ReturnBitfield2()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderAcknowledgmentV2ReturnBitfield2() {
        return numberOfReturnBitfields() >= 2L;
    }

    /**
     * BitSet OrderAcknowledgmentV2 byte 2.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderAcknowledgmentV2ReturnBitfield2()} says it is not on the wire
     */
    public byte orderAcknowledgmentV2ReturnBitfield2() {
        if (!hasOrderAcknowledgmentV2ReturnBitfield2()) {
            throw new IllegalStateException("Order Acknowledgment V 2 Return Bitfield 2 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderAcknowledgmentV2ReturnBitfield2());
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 2 Symbol
     *
     * @return bit 0 of {@link #orderAcknowledgmentV2ReturnBitfield2()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield2OrderAcknowledgmentV2ReturnBitfield2Symbol() {
        return (orderAcknowledgmentV2ReturnBitfield2() & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 2 Symbol Sfx
     *
     * @return bit 1 of {@link #orderAcknowledgmentV2ReturnBitfield2()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield2OrderAcknowledgmentV2ReturnBitfield2SymbolSfx() {
        return ((orderAcknowledgmentV2ReturnBitfield2() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 2 Currency
     *
     * @return bit 2 of {@link #orderAcknowledgmentV2ReturnBitfield2()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield2OrderAcknowledgmentV2ReturnBitfield2Currency() {
        return ((orderAcknowledgmentV2ReturnBitfield2() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 2 Id Source
     *
     * @return bit 3 of {@link #orderAcknowledgmentV2ReturnBitfield2()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield2OrderAcknowledgmentV2ReturnBitfield2IdSource() {
        return ((orderAcknowledgmentV2ReturnBitfield2() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 2 Security Id
     *
     * @return bit 4 of {@link #orderAcknowledgmentV2ReturnBitfield2()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield2OrderAcknowledgmentV2ReturnBitfield2SecurityId() {
        return ((orderAcknowledgmentV2ReturnBitfield2() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 2 Security Exchange
     *
     * @return bit 5 of {@link #orderAcknowledgmentV2ReturnBitfield2()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield2OrderAcknowledgmentV2ReturnBitfield2SecurityExchange() {
        return ((orderAcknowledgmentV2ReturnBitfield2() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 2 Capacity
     *
     * @return bit 6 of {@link #orderAcknowledgmentV2ReturnBitfield2()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield2OrderAcknowledgmentV2ReturnBitfield2Capacity() {
        return ((orderAcknowledgmentV2ReturnBitfield2() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 2 Contra Trader
     *
     * @return bit 7 of {@link #orderAcknowledgmentV2ReturnBitfield2()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield2OrderAcknowledgmentV2ReturnBitfield2ContraTrader() {
        return ((orderAcknowledgmentV2ReturnBitfield2() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderAcknowledgmentV2ReturnBitfield2() {
        return 38 + (hasOrderAcknowledgmentV2ReturnBitfield1() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderAcknowledgmentV2ReturnBitfield3()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderAcknowledgmentV2ReturnBitfield3() {
        return numberOfReturnBitfields() >= 3L;
    }

    /**
     * BitSet OrderAcknowledgmentV2 byte 3.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderAcknowledgmentV2ReturnBitfield3()} says it is not on the wire
     */
    public byte orderAcknowledgmentV2ReturnBitfield3() {
        if (!hasOrderAcknowledgmentV2ReturnBitfield3()) {
            throw new IllegalStateException("Order Acknowledgment V 2 Return Bitfield 3 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderAcknowledgmentV2ReturnBitfield3());
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 3 Account
     *
     * @return bit 0 of {@link #orderAcknowledgmentV2ReturnBitfield3()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield3OrderAcknowledgmentV2ReturnBitfield3Account() {
        return (orderAcknowledgmentV2ReturnBitfield3() & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 3 Clearing Firm
     *
     * @return bit 1 of {@link #orderAcknowledgmentV2ReturnBitfield3()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield3OrderAcknowledgmentV2ReturnBitfield3ClearingFirm() {
        return ((orderAcknowledgmentV2ReturnBitfield3() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 3 Clearing Account
     *
     * @return bit 2 of {@link #orderAcknowledgmentV2ReturnBitfield3()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield3OrderAcknowledgmentV2ReturnBitfield3ClearingAccount() {
        return ((orderAcknowledgmentV2ReturnBitfield3() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 3 Display Indicator
     *
     * @return bit 3 of {@link #orderAcknowledgmentV2ReturnBitfield3()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield3OrderAcknowledgmentV2ReturnBitfield3DisplayIndicator() {
        return ((orderAcknowledgmentV2ReturnBitfield3() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 3 Max Floor
     *
     * @return bit 4 of {@link #orderAcknowledgmentV2ReturnBitfield3()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield3OrderAcknowledgmentV2ReturnBitfield3MaxFloor() {
        return ((orderAcknowledgmentV2ReturnBitfield3() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 3 Discretion Amount
     *
     * @return bit 5 of {@link #orderAcknowledgmentV2ReturnBitfield3()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield3OrderAcknowledgmentV2ReturnBitfield3DiscretionAmount() {
        return ((orderAcknowledgmentV2ReturnBitfield3() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 3 Order Qty
     *
     * @return bit 6 of {@link #orderAcknowledgmentV2ReturnBitfield3()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield3OrderAcknowledgmentV2ReturnBitfield3OrderQty() {
        return ((orderAcknowledgmentV2ReturnBitfield3() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 3 Prevent Match
     *
     * @return bit 7 of {@link #orderAcknowledgmentV2ReturnBitfield3()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield3OrderAcknowledgmentV2ReturnBitfield3PreventMatch() {
        return ((orderAcknowledgmentV2ReturnBitfield3() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderAcknowledgmentV2ReturnBitfield3() {
        return 38 + (hasOrderAcknowledgmentV2ReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield2() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderAcknowledgmentV2ReturnBitfield4()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderAcknowledgmentV2ReturnBitfield4() {
        return numberOfReturnBitfields() >= 4L;
    }

    /**
     * BitSet OrderAcknowledgmentV2 byte 4.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderAcknowledgmentV2ReturnBitfield4()} says it is not on the wire
     */
    public byte orderAcknowledgmentV2ReturnBitfield4() {
        if (!hasOrderAcknowledgmentV2ReturnBitfield4()) {
            throw new IllegalStateException("Order Acknowledgment V 2 Return Bitfield 4 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderAcknowledgmentV2ReturnBitfield4());
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 4 Maturity Date
     *
     * @return bit 0 of {@link #orderAcknowledgmentV2ReturnBitfield4()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield4OrderAcknowledgmentV2ReturnBitfield4MaturityDate() {
        return (orderAcknowledgmentV2ReturnBitfield4() & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 4 Strike Price
     *
     * @return bit 1 of {@link #orderAcknowledgmentV2ReturnBitfield4()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield4OrderAcknowledgmentV2ReturnBitfield4StrikePrice() {
        return ((orderAcknowledgmentV2ReturnBitfield4() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 4 Put Or Call
     *
     * @return bit 2 of {@link #orderAcknowledgmentV2ReturnBitfield4()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield4OrderAcknowledgmentV2ReturnBitfield4PutOrCall() {
        return ((orderAcknowledgmentV2ReturnBitfield4() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 4 Open Close
     *
     * @return bit 3 of {@link #orderAcknowledgmentV2ReturnBitfield4()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield4OrderAcknowledgmentV2ReturnBitfield4OpenClose() {
        return ((orderAcknowledgmentV2ReturnBitfield4() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 4 Cl Ord Id Batch
     *
     * @return bit 4 of {@link #orderAcknowledgmentV2ReturnBitfield4()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield4OrderAcknowledgmentV2ReturnBitfield4ClOrdIdBatch() {
        return ((orderAcknowledgmentV2ReturnBitfield4() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 4 Corrected Size
     *
     * @return bit 5 of {@link #orderAcknowledgmentV2ReturnBitfield4()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield4OrderAcknowledgmentV2ReturnBitfield4CorrectedSize() {
        return ((orderAcknowledgmentV2ReturnBitfield4() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 4 Party Id
     *
     * @return bit 6 of {@link #orderAcknowledgmentV2ReturnBitfield4()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield4OrderAcknowledgmentV2ReturnBitfield4PartyId() {
        return ((orderAcknowledgmentV2ReturnBitfield4() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 4 Access Fee
     *
     * @return bit 7 of {@link #orderAcknowledgmentV2ReturnBitfield4()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield4OrderAcknowledgmentV2ReturnBitfield4AccessFee() {
        return ((orderAcknowledgmentV2ReturnBitfield4() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderAcknowledgmentV2ReturnBitfield4() {
        return 38 + (hasOrderAcknowledgmentV2ReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield3() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderAcknowledgmentV2ReturnBitfield5()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderAcknowledgmentV2ReturnBitfield5() {
        return numberOfReturnBitfields() >= 5L;
    }

    /**
     * BitSet OrderAcknowledgmentV2 byte 5.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderAcknowledgmentV2ReturnBitfield5()} says it is not on the wire
     */
    public byte orderAcknowledgmentV2ReturnBitfield5() {
        if (!hasOrderAcknowledgmentV2ReturnBitfield5()) {
            throw new IllegalStateException("Order Acknowledgment V 2 Return Bitfield 5 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderAcknowledgmentV2ReturnBitfield5());
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 5 Orig Cl Ord Id
     *
     * @return bit 0 of {@link #orderAcknowledgmentV2ReturnBitfield5()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield5OrderAcknowledgmentV2ReturnBitfield5OrigClOrdId() {
        return (orderAcknowledgmentV2ReturnBitfield5() & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 5 Leaves Qty
     *
     * @return bit 1 of {@link #orderAcknowledgmentV2ReturnBitfield5()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield5OrderAcknowledgmentV2ReturnBitfield5LeavesQty() {
        return ((orderAcknowledgmentV2ReturnBitfield5() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 5 Last Shares
     *
     * @return bit 2 of {@link #orderAcknowledgmentV2ReturnBitfield5()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield5OrderAcknowledgmentV2ReturnBitfield5LastShares() {
        return ((orderAcknowledgmentV2ReturnBitfield5() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 5 Last Px
     *
     * @return bit 3 of {@link #orderAcknowledgmentV2ReturnBitfield5()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield5OrderAcknowledgmentV2ReturnBitfield5LastPx() {
        return ((orderAcknowledgmentV2ReturnBitfield5() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 5 Display Price
     *
     * @return bit 4 of {@link #orderAcknowledgmentV2ReturnBitfield5()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield5OrderAcknowledgmentV2ReturnBitfield5DisplayPrice() {
        return ((orderAcknowledgmentV2ReturnBitfield5() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 5 Working Price
     *
     * @return bit 5 of {@link #orderAcknowledgmentV2ReturnBitfield5()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield5OrderAcknowledgmentV2ReturnBitfield5WorkingPrice() {
        return ((orderAcknowledgmentV2ReturnBitfield5() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 5 Base Liquidity Indicator
     *
     * @return bit 6 of {@link #orderAcknowledgmentV2ReturnBitfield5()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield5OrderAcknowledgmentV2ReturnBitfield5BaseLiquidityIndicator() {
        return ((orderAcknowledgmentV2ReturnBitfield5() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 5 Expire Time
     *
     * @return bit 7 of {@link #orderAcknowledgmentV2ReturnBitfield5()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield5OrderAcknowledgmentV2ReturnBitfield5ExpireTime() {
        return ((orderAcknowledgmentV2ReturnBitfield5() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderAcknowledgmentV2ReturnBitfield5() {
        return 38 + (hasOrderAcknowledgmentV2ReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield4() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderAcknowledgmentV2ReturnBitfield6()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderAcknowledgmentV2ReturnBitfield6() {
        return numberOfReturnBitfields() >= 6L;
    }

    /**
     * BitSet OrderAcknowledgmentV2 byte 6.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderAcknowledgmentV2ReturnBitfield6()} says it is not on the wire
     */
    public byte orderAcknowledgmentV2ReturnBitfield6() {
        if (!hasOrderAcknowledgmentV2ReturnBitfield6()) {
            throw new IllegalStateException("Order Acknowledgment V 2 Return Bitfield 6 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderAcknowledgmentV2ReturnBitfield6());
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 6 Secondary Order Id
     *
     * @return bit 0 of {@link #orderAcknowledgmentV2ReturnBitfield6()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield6OrderAcknowledgmentV2ReturnBitfield6SecondaryOrderId() {
        return (orderAcknowledgmentV2ReturnBitfield6() & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 6 Ccp
     *
     * @return bit 1 of {@link #orderAcknowledgmentV2ReturnBitfield6()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield6OrderAcknowledgmentV2ReturnBitfield6Ccp() {
        return ((orderAcknowledgmentV2ReturnBitfield6() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 6 Contra Capacity
     *
     * @return bit 2 of {@link #orderAcknowledgmentV2ReturnBitfield6()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield6OrderAcknowledgmentV2ReturnBitfield6ContraCapacity() {
        return ((orderAcknowledgmentV2ReturnBitfield6() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 6 Attributed Quote
     *
     * @return bit 3 of {@link #orderAcknowledgmentV2ReturnBitfield6()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield6OrderAcknowledgmentV2ReturnBitfield6AttributedQuote() {
        return ((orderAcknowledgmentV2ReturnBitfield6() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 6 Ext Exec Inst
     *
     * @return bit 4 of {@link #orderAcknowledgmentV2ReturnBitfield6()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield6OrderAcknowledgmentV2ReturnBitfield6ExtExecInst() {
        return ((orderAcknowledgmentV2ReturnBitfield6() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 6 Bulk Order Ids
     *
     * @return bit 5 of {@link #orderAcknowledgmentV2ReturnBitfield6()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield6OrderAcknowledgmentV2ReturnBitfield6BulkOrderIds() {
        return ((orderAcknowledgmentV2ReturnBitfield6() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 6 Bulk Reject Reasons
     *
     * @return bit 6 of {@link #orderAcknowledgmentV2ReturnBitfield6()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield6OrderAcknowledgmentV2ReturnBitfield6BulkRejectReasons() {
        return ((orderAcknowledgmentV2ReturnBitfield6() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 6 Party Role
     *
     * @return bit 7 of {@link #orderAcknowledgmentV2ReturnBitfield6()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield6OrderAcknowledgmentV2ReturnBitfield6PartyRole() {
        return ((orderAcknowledgmentV2ReturnBitfield6() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderAcknowledgmentV2ReturnBitfield6() {
        return 38 + (hasOrderAcknowledgmentV2ReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield5() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderAcknowledgmentV2ReturnBitfield7()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderAcknowledgmentV2ReturnBitfield7() {
        return numberOfReturnBitfields() >= 7L;
    }

    /**
     * BitSet OrderAcknowledgmentV2 byte 7.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderAcknowledgmentV2ReturnBitfield7()} says it is not on the wire
     */
    public byte orderAcknowledgmentV2ReturnBitfield7() {
        if (!hasOrderAcknowledgmentV2ReturnBitfield7()) {
            throw new IllegalStateException("Order Acknowledgment V 2 Return Bitfield 7 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderAcknowledgmentV2ReturnBitfield7());
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 7 Sub Liquidity Indicator
     *
     * @return bit 0 of {@link #orderAcknowledgmentV2ReturnBitfield7()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield7OrderAcknowledgmentV2ReturnBitfield7SubLiquidityIndicator() {
        return (orderAcknowledgmentV2ReturnBitfield7() & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 7 Trade Report Type Return
     *
     * @return bit 1 of {@link #orderAcknowledgmentV2ReturnBitfield7()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield7OrderAcknowledgmentV2ReturnBitfield7TradeReportTypeReturn() {
        return ((orderAcknowledgmentV2ReturnBitfield7() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 7 Trade Publish Ind Return
     *
     * @return bit 2 of {@link #orderAcknowledgmentV2ReturnBitfield7()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield7OrderAcknowledgmentV2ReturnBitfield7TradePublishIndReturn() {
        return ((orderAcknowledgmentV2ReturnBitfield7() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 7 Text
     *
     * @return bit 3 of {@link #orderAcknowledgmentV2ReturnBitfield7()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield7OrderAcknowledgmentV2ReturnBitfield7Text() {
        return ((orderAcknowledgmentV2ReturnBitfield7() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 7 Bid
     *
     * @return bit 4 of {@link #orderAcknowledgmentV2ReturnBitfield7()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield7OrderAcknowledgmentV2ReturnBitfield7Bid() {
        return ((orderAcknowledgmentV2ReturnBitfield7() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 7 Offer
     *
     * @return bit 5 of {@link #orderAcknowledgmentV2ReturnBitfield7()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield7OrderAcknowledgmentV2ReturnBitfield7Offer() {
        return ((orderAcknowledgmentV2ReturnBitfield7() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 7 Large Size
     *
     * @return bit 6 of {@link #orderAcknowledgmentV2ReturnBitfield7()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield7OrderAcknowledgmentV2ReturnBitfield7LargeSize() {
        return ((orderAcknowledgmentV2ReturnBitfield7() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 7 Last Mkt
     *
     * @return bit 7 of {@link #orderAcknowledgmentV2ReturnBitfield7()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield7OrderAcknowledgmentV2ReturnBitfield7LastMkt() {
        return ((orderAcknowledgmentV2ReturnBitfield7() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderAcknowledgmentV2ReturnBitfield7() {
        return 38 + (hasOrderAcknowledgmentV2ReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield6() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderAcknowledgmentV2ReturnBitfield8()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderAcknowledgmentV2ReturnBitfield8() {
        return numberOfReturnBitfields() >= 8L;
    }

    /**
     * BitSet OrderAcknowledgmentV2 byte 8.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderAcknowledgmentV2ReturnBitfield8()} says it is not on the wire
     */
    public byte orderAcknowledgmentV2ReturnBitfield8() {
        if (!hasOrderAcknowledgmentV2ReturnBitfield8()) {
            throw new IllegalStateException("Order Acknowledgment V 2 Return Bitfield 8 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderAcknowledgmentV2ReturnBitfield8());
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 8 Fee Code
     *
     * @return bit 0 of {@link #orderAcknowledgmentV2ReturnBitfield8()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield8OrderAcknowledgmentV2ReturnBitfield8FeeCode() {
        return (orderAcknowledgmentV2ReturnBitfield8() & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 8 Echo Text
     *
     * @return bit 1 of {@link #orderAcknowledgmentV2ReturnBitfield8()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield8OrderAcknowledgmentV2ReturnBitfield8EchoText() {
        return ((orderAcknowledgmentV2ReturnBitfield8() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 8 Stop Px
     *
     * @return bit 2 of {@link #orderAcknowledgmentV2ReturnBitfield8()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield8OrderAcknowledgmentV2ReturnBitfield8StopPx() {
        return ((orderAcknowledgmentV2ReturnBitfield8() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 8 Routing Inst
     *
     * @return bit 3 of {@link #orderAcknowledgmentV2ReturnBitfield8()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield8OrderAcknowledgmentV2ReturnBitfield8RoutingInst() {
        return ((orderAcknowledgmentV2ReturnBitfield8() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 8 Rout Strategy
     *
     * @return bit 4 of {@link #orderAcknowledgmentV2ReturnBitfield8()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield8OrderAcknowledgmentV2ReturnBitfield8RoutStrategy() {
        return ((orderAcknowledgmentV2ReturnBitfield8() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 8 Route Delivery Method
     *
     * @return bit 5 of {@link #orderAcknowledgmentV2ReturnBitfield8()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield8OrderAcknowledgmentV2ReturnBitfield8RouteDeliveryMethod() {
        return ((orderAcknowledgmentV2ReturnBitfield8() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 8 Ex Destination
     *
     * @return bit 6 of {@link #orderAcknowledgmentV2ReturnBitfield8()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield8OrderAcknowledgmentV2ReturnBitfield8ExDestination() {
        return ((orderAcknowledgmentV2ReturnBitfield8() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 8 Trade Report Ref Id
     *
     * @return bit 7 of {@link #orderAcknowledgmentV2ReturnBitfield8()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield8OrderAcknowledgmentV2ReturnBitfield8TradeReportRefId() {
        return ((orderAcknowledgmentV2ReturnBitfield8() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderAcknowledgmentV2ReturnBitfield8() {
        return 38 + (hasOrderAcknowledgmentV2ReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield7() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderAcknowledgmentV2ReturnBitfield9()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderAcknowledgmentV2ReturnBitfield9() {
        return numberOfReturnBitfields() >= 9L;
    }

    /**
     * BitSet OrderAcknowledgmentV2 byte 9.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderAcknowledgmentV2ReturnBitfield9()} says it is not on the wire
     */
    public byte orderAcknowledgmentV2ReturnBitfield9() {
        if (!hasOrderAcknowledgmentV2ReturnBitfield9()) {
            throw new IllegalStateException("Order Acknowledgment V 2 Return Bitfield 9 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderAcknowledgmentV2ReturnBitfield9());
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 9 Marketing Fee Code
     *
     * @return bit 0 of {@link #orderAcknowledgmentV2ReturnBitfield9()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield9OrderAcknowledgmentV2ReturnBitfield9MarketingFeeCode() {
        return (orderAcknowledgmentV2ReturnBitfield9() & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 9 Target Party Id
     *
     * @return bit 1 of {@link #orderAcknowledgmentV2ReturnBitfield9()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield9OrderAcknowledgmentV2ReturnBitfield9TargetPartyId() {
        return ((orderAcknowledgmentV2ReturnBitfield9() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 9 Auction Id
     *
     * @return bit 2 of {@link #orderAcknowledgmentV2ReturnBitfield9()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield9OrderAcknowledgmentV2ReturnBitfield9AuctionId() {
        return ((orderAcknowledgmentV2ReturnBitfield9() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 9 Order Category
     *
     * @return bit 3 of {@link #orderAcknowledgmentV2ReturnBitfield9()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield9OrderAcknowledgmentV2ReturnBitfield9OrderCategory() {
        return ((orderAcknowledgmentV2ReturnBitfield9() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 9 Liquidity Provision
     *
     * @return bit 4 of {@link #orderAcknowledgmentV2ReturnBitfield9()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield9OrderAcknowledgmentV2ReturnBitfield9LiquidityProvision() {
        return ((orderAcknowledgmentV2ReturnBitfield9() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 9 Cmta Number
     *
     * @return bit 5 of {@link #orderAcknowledgmentV2ReturnBitfield9()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield9OrderAcknowledgmentV2ReturnBitfield9CmtaNumber() {
        return ((orderAcknowledgmentV2ReturnBitfield9() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 9 Cross Type
     *
     * @return bit 6 of {@link #orderAcknowledgmentV2ReturnBitfield9()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield9OrderAcknowledgmentV2ReturnBitfield9CrossType() {
        return ((orderAcknowledgmentV2ReturnBitfield9() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 9 Cross Prioritization
     *
     * @return bit 7 of {@link #orderAcknowledgmentV2ReturnBitfield9()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield9OrderAcknowledgmentV2ReturnBitfield9CrossPrioritization() {
        return ((orderAcknowledgmentV2ReturnBitfield9() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderAcknowledgmentV2ReturnBitfield9() {
        return 38 + (hasOrderAcknowledgmentV2ReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield8() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderAcknowledgmentV2ReturnBitfield10()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderAcknowledgmentV2ReturnBitfield10() {
        return numberOfReturnBitfields() >= 10L;
    }

    /**
     * BitSet OrderAcknowledgmentV2 byte 10.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderAcknowledgmentV2ReturnBitfield10()} says it is not on the wire
     */
    public byte orderAcknowledgmentV2ReturnBitfield10() {
        if (!hasOrderAcknowledgmentV2ReturnBitfield10()) {
            throw new IllegalStateException("Order Acknowledgment V 2 Return Bitfield 10 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderAcknowledgmentV2ReturnBitfield10());
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 10 Cross Id
     *
     * @return bit 0 of {@link #orderAcknowledgmentV2ReturnBitfield10()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield10OrderAcknowledgmentV2ReturnBitfield10CrossId() {
        return (orderAcknowledgmentV2ReturnBitfield10() & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 10 Alloc Qty
     *
     * @return bit 1 of {@link #orderAcknowledgmentV2ReturnBitfield10()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield10OrderAcknowledgmentV2ReturnBitfield10AllocQty() {
        return ((orderAcknowledgmentV2ReturnBitfield10() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 10 Give Up Firm Id
     *
     * @return bit 2 of {@link #orderAcknowledgmentV2ReturnBitfield10()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield10OrderAcknowledgmentV2ReturnBitfield10GiveUpFirmId() {
        return ((orderAcknowledgmentV2ReturnBitfield10() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 10 Routing Firm Id
     *
     * @return bit 3 of {@link #orderAcknowledgmentV2ReturnBitfield10()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield10OrderAcknowledgmentV2ReturnBitfield10RoutingFirmId() {
        return ((orderAcknowledgmentV2ReturnBitfield10() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 10 Waiver Type
     *
     * @return bit 4 of {@link #orderAcknowledgmentV2ReturnBitfield10()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield10OrderAcknowledgmentV2ReturnBitfield10WaiverType() {
        return ((orderAcknowledgmentV2ReturnBitfield10() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 10 Cross Exclusion Indicator
     *
     * @return bit 5 of {@link #orderAcknowledgmentV2ReturnBitfield10()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield10OrderAcknowledgmentV2ReturnBitfield10CrossExclusionIndicator() {
        return ((orderAcknowledgmentV2ReturnBitfield10() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 10 Price Formation
     *
     * @return bit 6 of {@link #orderAcknowledgmentV2ReturnBitfield10()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield10OrderAcknowledgmentV2ReturnBitfield10PriceFormation() {
        return ((orderAcknowledgmentV2ReturnBitfield10() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 10 Client Qualified Role
     *
     * @return bit 7 of {@link #orderAcknowledgmentV2ReturnBitfield10()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield10OrderAcknowledgmentV2ReturnBitfield10ClientQualifiedRole() {
        return ((orderAcknowledgmentV2ReturnBitfield10() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderAcknowledgmentV2ReturnBitfield10() {
        return 38 + (hasOrderAcknowledgmentV2ReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield9() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderAcknowledgmentV2ReturnBitfield11()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderAcknowledgmentV2ReturnBitfield11() {
        return numberOfReturnBitfields() >= 11L;
    }

    /**
     * BitSet OrderAcknowledgmentV2 byte 11.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderAcknowledgmentV2ReturnBitfield11()} says it is not on the wire
     */
    public byte orderAcknowledgmentV2ReturnBitfield11() {
        if (!hasOrderAcknowledgmentV2ReturnBitfield11()) {
            throw new IllegalStateException("Order Acknowledgment V 2 Return Bitfield 11 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderAcknowledgmentV2ReturnBitfield11());
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 11 Client Id
     *
     * @return bit 0 of {@link #orderAcknowledgmentV2ReturnBitfield11()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield11OrderAcknowledgmentV2ReturnBitfield11ClientId() {
        return (orderAcknowledgmentV2ReturnBitfield11() & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 11 Investor Id
     *
     * @return bit 1 of {@link #orderAcknowledgmentV2ReturnBitfield11()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield11OrderAcknowledgmentV2ReturnBitfield11InvestorId() {
        return ((orderAcknowledgmentV2ReturnBitfield11() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 11 Executor Id
     *
     * @return bit 2 of {@link #orderAcknowledgmentV2ReturnBitfield11()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield11OrderAcknowledgmentV2ReturnBitfield11ExecutorId() {
        return ((orderAcknowledgmentV2ReturnBitfield11() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 11 Order Origination
     *
     * @return bit 3 of {@link #orderAcknowledgmentV2ReturnBitfield11()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield11OrderAcknowledgmentV2ReturnBitfield11OrderOrigination() {
        return ((orderAcknowledgmentV2ReturnBitfield11() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 11 Algorithmic Indicator
     *
     * @return bit 4 of {@link #orderAcknowledgmentV2ReturnBitfield11()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield11OrderAcknowledgmentV2ReturnBitfield11AlgorithmicIndicator() {
        return ((orderAcknowledgmentV2ReturnBitfield11() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 11 Deferral Reason
     *
     * @return bit 5 of {@link #orderAcknowledgmentV2ReturnBitfield11()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield11OrderAcknowledgmentV2ReturnBitfield11DeferralReason() {
        return ((orderAcknowledgmentV2ReturnBitfield11() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 11 Investor Qualified Role
     *
     * @return bit 6 of {@link #orderAcknowledgmentV2ReturnBitfield11()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield11OrderAcknowledgmentV2ReturnBitfield11InvestorQualifiedRole() {
        return ((orderAcknowledgmentV2ReturnBitfield11() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 11 Executor Qualified Role
     *
     * @return bit 7 of {@link #orderAcknowledgmentV2ReturnBitfield11()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield11OrderAcknowledgmentV2ReturnBitfield11ExecutorQualifiedRole() {
        return ((orderAcknowledgmentV2ReturnBitfield11() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderAcknowledgmentV2ReturnBitfield11() {
        return 38 + (hasOrderAcknowledgmentV2ReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield10() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderAcknowledgmentV2ReturnBitfield12()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderAcknowledgmentV2ReturnBitfield12() {
        return numberOfReturnBitfields() >= 12L;
    }

    /**
     * BitSet OrderAcknowledgmentV2 byte 12.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderAcknowledgmentV2ReturnBitfield12()} says it is not on the wire
     */
    public byte orderAcknowledgmentV2ReturnBitfield12() {
        if (!hasOrderAcknowledgmentV2ReturnBitfield12()) {
            throw new IllegalStateException("Order Acknowledgment V 2 Return Bitfield 12 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderAcknowledgmentV2ReturnBitfield12());
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 12 Cti Code
     *
     * @return bit 0 of {@link #orderAcknowledgmentV2ReturnBitfield12()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield12OrderAcknowledgmentV2ReturnBitfield12CtiCode() {
        return (orderAcknowledgmentV2ReturnBitfield12() & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 12 Manual Order Indicator
     *
     * @return bit 1 of {@link #orderAcknowledgmentV2ReturnBitfield12()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield12OrderAcknowledgmentV2ReturnBitfield12ManualOrderIndicator() {
        return ((orderAcknowledgmentV2ReturnBitfield12() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 12 Operator Id
     *
     * @return bit 2 of {@link #orderAcknowledgmentV2ReturnBitfield12()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield12OrderAcknowledgmentV2ReturnBitfield12OperatorId() {
        return ((orderAcknowledgmentV2ReturnBitfield12() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 12 Trade Date
     *
     * @return bit 3 of {@link #orderAcknowledgmentV2ReturnBitfield12()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield12OrderAcknowledgmentV2ReturnBitfield12TradeDate() {
        return ((orderAcknowledgmentV2ReturnBitfield12() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 12 Clearing Price
     *
     * @return bit 4 of {@link #orderAcknowledgmentV2ReturnBitfield12()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield12OrderAcknowledgmentV2ReturnBitfield12ClearingPrice() {
        return ((orderAcknowledgmentV2ReturnBitfield12() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 12 Clearing Size
     *
     * @return bit 5 of {@link #orderAcknowledgmentV2ReturnBitfield12()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield12OrderAcknowledgmentV2ReturnBitfield12ClearingSize() {
        return ((orderAcknowledgmentV2ReturnBitfield12() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 12 Clearing Symbol
     *
     * @return bit 6 of {@link #orderAcknowledgmentV2ReturnBitfield12()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield12OrderAcknowledgmentV2ReturnBitfield12ClearingSymbol() {
        return ((orderAcknowledgmentV2ReturnBitfield12() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 12 Clearing Optional Data
     *
     * @return bit 7 of {@link #orderAcknowledgmentV2ReturnBitfield12()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield12OrderAcknowledgmentV2ReturnBitfield12ClearingOptionalData() {
        return ((orderAcknowledgmentV2ReturnBitfield12() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderAcknowledgmentV2ReturnBitfield12() {
        return 38 + (hasOrderAcknowledgmentV2ReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield11() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderAcknowledgmentV2ReturnBitfield13()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderAcknowledgmentV2ReturnBitfield13() {
        return numberOfReturnBitfields() >= 13L;
    }

    /**
     * BitSet OrderAcknowledgmentV2 byte 13.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderAcknowledgmentV2ReturnBitfield13()} says it is not on the wire
     */
    public byte orderAcknowledgmentV2ReturnBitfield13() {
        if (!hasOrderAcknowledgmentV2ReturnBitfield13()) {
            throw new IllegalStateException("Order Acknowledgment V 2 Return Bitfield 13 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderAcknowledgmentV2ReturnBitfield13());
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 13 Cum Qty
     *
     * @return bit 0 of {@link #orderAcknowledgmentV2ReturnBitfield13()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield13OrderAcknowledgmentV2ReturnBitfield13CumQty() {
        return (orderAcknowledgmentV2ReturnBitfield13() & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 13 Day Order Qty
     *
     * @return bit 1 of {@link #orderAcknowledgmentV2ReturnBitfield13()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield13OrderAcknowledgmentV2ReturnBitfield13DayOrderQty() {
        return ((orderAcknowledgmentV2ReturnBitfield13() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 13 Day Cum Qty
     *
     * @return bit 2 of {@link #orderAcknowledgmentV2ReturnBitfield13()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield13OrderAcknowledgmentV2ReturnBitfield13DayCumQty() {
        return ((orderAcknowledgmentV2ReturnBitfield13() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 13 Avg Px
     *
     * @return bit 3 of {@link #orderAcknowledgmentV2ReturnBitfield13()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield13OrderAcknowledgmentV2ReturnBitfield13AvgPx() {
        return ((orderAcknowledgmentV2ReturnBitfield13() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 13 Day Avg Px
     *
     * @return bit 4 of {@link #orderAcknowledgmentV2ReturnBitfield13()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield13OrderAcknowledgmentV2ReturnBitfield13DayAvgPx() {
        return ((orderAcknowledgmentV2ReturnBitfield13() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 13 Pending Status
     *
     * @return bit 5 of {@link #orderAcknowledgmentV2ReturnBitfield13()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield13OrderAcknowledgmentV2ReturnBitfield13PendingStatus() {
        return ((orderAcknowledgmentV2ReturnBitfield13() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 13 Drill Thru Protection
     *
     * @return bit 6 of {@link #orderAcknowledgmentV2ReturnBitfield13()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield13OrderAcknowledgmentV2ReturnBitfield13DrillThruProtection() {
        return ((orderAcknowledgmentV2ReturnBitfield13() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 13 Multileg Reporting Type
     *
     * @return bit 7 of {@link #orderAcknowledgmentV2ReturnBitfield13()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield13OrderAcknowledgmentV2ReturnBitfield13MultilegReportingType() {
        return ((orderAcknowledgmentV2ReturnBitfield13() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderAcknowledgmentV2ReturnBitfield13() {
        return 38 + (hasOrderAcknowledgmentV2ReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield12() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderAcknowledgmentV2ReturnBitfield14()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderAcknowledgmentV2ReturnBitfield14() {
        return numberOfReturnBitfields() >= 14L;
    }

    /**
     * BitSet OrderAcknowledgmentV2 byte 14.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderAcknowledgmentV2ReturnBitfield14()} says it is not on the wire
     */
    public byte orderAcknowledgmentV2ReturnBitfield14() {
        if (!hasOrderAcknowledgmentV2ReturnBitfield14()) {
            throw new IllegalStateException("Order Acknowledgment V 2 Return Bitfield 14 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderAcknowledgmentV2ReturnBitfield14());
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 14 Leg Cfi Code
     *
     * @return bit 0 of {@link #orderAcknowledgmentV2ReturnBitfield14()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield14OrderAcknowledgmentV2ReturnBitfield14LegCfiCode() {
        return (orderAcknowledgmentV2ReturnBitfield14() & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 14 Leg Maturity Date
     *
     * @return bit 1 of {@link #orderAcknowledgmentV2ReturnBitfield14()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield14OrderAcknowledgmentV2ReturnBitfield14LegMaturityDate() {
        return ((orderAcknowledgmentV2ReturnBitfield14() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 14 Leg Strike Price
     *
     * @return bit 2 of {@link #orderAcknowledgmentV2ReturnBitfield14()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield14OrderAcknowledgmentV2ReturnBitfield14LegStrikePrice() {
        return ((orderAcknowledgmentV2ReturnBitfield14() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 14 Quote Room Id
     *
     * @return bit 3 of {@link #orderAcknowledgmentV2ReturnBitfield14()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield14OrderAcknowledgmentV2ReturnBitfield14QuoteRoomId() {
        return ((orderAcknowledgmentV2ReturnBitfield14() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 14 Secondary Exec Id
     *
     * @return bit 4 of {@link #orderAcknowledgmentV2ReturnBitfield14()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield14OrderAcknowledgmentV2ReturnBitfield14SecondaryExecId() {
        return ((orderAcknowledgmentV2ReturnBitfield14() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 14 User Request Id
     *
     * @return bit 5 of {@link #orderAcknowledgmentV2ReturnBitfield14()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield14OrderAcknowledgmentV2ReturnBitfield14UserRequestId() {
        return ((orderAcknowledgmentV2ReturnBitfield14() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 14 Username
     *
     * @return bit 6 of {@link #orderAcknowledgmentV2ReturnBitfield14()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield14OrderAcknowledgmentV2ReturnBitfield14Username() {
        return ((orderAcknowledgmentV2ReturnBitfield14() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 14 User Status
     *
     * @return bit 7 of {@link #orderAcknowledgmentV2ReturnBitfield14()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield14OrderAcknowledgmentV2ReturnBitfield14UserStatus() {
        return ((orderAcknowledgmentV2ReturnBitfield14() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderAcknowledgmentV2ReturnBitfield14() {
        return 38 + (hasOrderAcknowledgmentV2ReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield13() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderAcknowledgmentV2ReturnBitfield15()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderAcknowledgmentV2ReturnBitfield15() {
        return numberOfReturnBitfields() >= 15L;
    }

    /**
     * BitSet OrderAcknowledgmentV2 byte 15.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderAcknowledgmentV2ReturnBitfield15()} says it is not on the wire
     */
    public byte orderAcknowledgmentV2ReturnBitfield15() {
        if (!hasOrderAcknowledgmentV2ReturnBitfield15()) {
            throw new IllegalStateException("Order Acknowledgment V 2 Return Bitfield 15 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderAcknowledgmentV2ReturnBitfield15());
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 15 Trade Reporting Indicator
     *
     * @return bit 0 of {@link #orderAcknowledgmentV2ReturnBitfield15()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield15OrderAcknowledgmentV2ReturnBitfield15TradeReportingIndicator() {
        return (orderAcknowledgmentV2ReturnBitfield15() & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 15 Equity Party Id
     *
     * @return bit 1 of {@link #orderAcknowledgmentV2ReturnBitfield15()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield15OrderAcknowledgmentV2ReturnBitfield15EquityPartyId() {
        return ((orderAcknowledgmentV2ReturnBitfield15() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 15 Equity Nbbo Protect
     *
     * @return bit 2 of {@link #orderAcknowledgmentV2ReturnBitfield15()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield15OrderAcknowledgmentV2ReturnBitfield15EquityNbboProtect() {
        return ((orderAcknowledgmentV2ReturnBitfield15() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 15 Mass Cancel Id
     *
     * @return bit 3 of {@link #orderAcknowledgmentV2ReturnBitfield15()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield15OrderAcknowledgmentV2ReturnBitfield15MassCancelId() {
        return ((orderAcknowledgmentV2ReturnBitfield15() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 15 Trade Publish Ind
     *
     * @return bit 4 of {@link #orderAcknowledgmentV2ReturnBitfield15()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield15OrderAcknowledgmentV2ReturnBitfield15TradePublishInd() {
        return ((orderAcknowledgmentV2ReturnBitfield15() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 15 Report Time
     *
     * @return bit 5 of {@link #orderAcknowledgmentV2ReturnBitfield15()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield15OrderAcknowledgmentV2ReturnBitfield15ReportTime() {
        return ((orderAcknowledgmentV2ReturnBitfield15() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 15 Leg Symbol Sfx
     *
     * @return bit 6 of {@link #orderAcknowledgmentV2ReturnBitfield15()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield15OrderAcknowledgmentV2ReturnBitfield15LegSymbolSfx() {
        return ((orderAcknowledgmentV2ReturnBitfield15() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 15 Client Id Attr
     *
     * @return bit 7 of {@link #orderAcknowledgmentV2ReturnBitfield15()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield15OrderAcknowledgmentV2ReturnBitfield15ClientIdAttr() {
        return ((orderAcknowledgmentV2ReturnBitfield15() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderAcknowledgmentV2ReturnBitfield15() {
        return 38 + (hasOrderAcknowledgmentV2ReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield14() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderAcknowledgmentV2ReturnBitfield16()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderAcknowledgmentV2ReturnBitfield16() {
        return numberOfReturnBitfields() >= 16L;
    }

    /**
     * BitSet OrderAcknowledgmentV2 byte 16.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderAcknowledgmentV2ReturnBitfield16()} says it is not on the wire
     */
    public byte orderAcknowledgmentV2ReturnBitfield16() {
        if (!hasOrderAcknowledgmentV2ReturnBitfield16()) {
            throw new IllegalStateException("Order Acknowledgment V 2 Return Bitfield 16 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderAcknowledgmentV2ReturnBitfield16());
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 16 Frequent Trader Id
     *
     * @return bit 0 of {@link #orderAcknowledgmentV2ReturnBitfield16()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield16OrderAcknowledgmentV2ReturnBitfield16FrequentTraderId() {
        return (orderAcknowledgmentV2ReturnBitfield16() & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 16 Session Eligibility
     *
     * @return bit 1 of {@link #orderAcknowledgmentV2ReturnBitfield16()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield16OrderAcknowledgmentV2ReturnBitfield16SessionEligibility() {
        return ((orderAcknowledgmentV2ReturnBitfield16() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 16 Combo Order
     *
     * @return bit 2 of {@link #orderAcknowledgmentV2ReturnBitfield16()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield16OrderAcknowledgmentV2ReturnBitfield16ComboOrder() {
        return ((orderAcknowledgmentV2ReturnBitfield16() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 16 Compression
     *
     * @return bit 3 of {@link #orderAcknowledgmentV2ReturnBitfield16()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield16OrderAcknowledgmentV2ReturnBitfield16Compression() {
        return ((orderAcknowledgmentV2ReturnBitfield16() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 16 Floor Destination
     *
     * @return bit 4 of {@link #orderAcknowledgmentV2ReturnBitfield16()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield16OrderAcknowledgmentV2ReturnBitfield16FloorDestination() {
        return ((orderAcknowledgmentV2ReturnBitfield16() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 16 Floor Routing Inst
     *
     * @return bit 5 of {@link #orderAcknowledgmentV2ReturnBitfield16()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield16OrderAcknowledgmentV2ReturnBitfield16FloorRoutingInst() {
        return ((orderAcknowledgmentV2ReturnBitfield16() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 16 Multi Class Spread
     *
     * @return bit 6 of {@link #orderAcknowledgmentV2ReturnBitfield16()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield16OrderAcknowledgmentV2ReturnBitfield16MultiClassSpread() {
        return ((orderAcknowledgmentV2ReturnBitfield16() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 16 Order Origin
     *
     * @return bit 7 of {@link #orderAcknowledgmentV2ReturnBitfield16()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield16OrderAcknowledgmentV2ReturnBitfield16OrderOrigin() {
        return ((orderAcknowledgmentV2ReturnBitfield16() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderAcknowledgmentV2ReturnBitfield16() {
        return 38 + (hasOrderAcknowledgmentV2ReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield15() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderAcknowledgmentV2ReturnBitfield17()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderAcknowledgmentV2ReturnBitfield17() {
        return numberOfReturnBitfields() >= 17L;
    }

    /**
     * BitSet OrderAcknowledgmentV2 byte 17.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderAcknowledgmentV2ReturnBitfield17()} says it is not on the wire
     */
    public byte orderAcknowledgmentV2ReturnBitfield17() {
        if (!hasOrderAcknowledgmentV2ReturnBitfield17()) {
            throw new IllegalStateException("Order Acknowledgment V 2 Return Bitfield 17 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderAcknowledgmentV2ReturnBitfield17());
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 17 Price Type
     *
     * @return bit 0 of {@link #orderAcknowledgmentV2ReturnBitfield17()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield17OrderAcknowledgmentV2ReturnBitfield17PriceType() {
        return (orderAcknowledgmentV2ReturnBitfield17() & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 17 Strategy Id
     *
     * @return bit 1 of {@link #orderAcknowledgmentV2ReturnBitfield17()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield17OrderAcknowledgmentV2ReturnBitfield17StrategyId() {
        return ((orderAcknowledgmentV2ReturnBitfield17() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 17 Trading Session Id
     *
     * @return bit 2 of {@link #orderAcknowledgmentV2ReturnBitfield17()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield17OrderAcknowledgmentV2ReturnBitfield17TradingSessionId() {
        return ((orderAcknowledgmentV2ReturnBitfield17() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 17 Trade Through Alert Type
     *
     * @return bit 3 of {@link #orderAcknowledgmentV2ReturnBitfield17()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield17OrderAcknowledgmentV2ReturnBitfield17TradeThroughAlertType() {
        return ((orderAcknowledgmentV2ReturnBitfield17() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 17 Sender Location Id
     *
     * @return bit 4 of {@link #orderAcknowledgmentV2ReturnBitfield17()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield17OrderAcknowledgmentV2ReturnBitfield17SenderLocationId() {
        return ((orderAcknowledgmentV2ReturnBitfield17() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 17 Floor Trader Acronym
     *
     * @return bit 5 of {@link #orderAcknowledgmentV2ReturnBitfield17()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield17OrderAcknowledgmentV2ReturnBitfield17FloorTraderAcronym() {
        return ((orderAcknowledgmentV2ReturnBitfield17() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 17 Exec Leg Cfi Code
     *
     * @return bit 6 of {@link #orderAcknowledgmentV2ReturnBitfield17()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield17OrderAcknowledgmentV2ReturnBitfield17ExecLegCfiCode() {
        return ((orderAcknowledgmentV2ReturnBitfield17() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 17 Cust Order Handling Inst
     *
     * @return bit 7 of {@link #orderAcknowledgmentV2ReturnBitfield17()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield17OrderAcknowledgmentV2ReturnBitfield17CustOrderHandlingInst() {
        return ((orderAcknowledgmentV2ReturnBitfield17() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderAcknowledgmentV2ReturnBitfield17() {
        return 38 + (hasOrderAcknowledgmentV2ReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield16() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderAcknowledgmentV2ReturnBitfield18()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderAcknowledgmentV2ReturnBitfield18() {
        return numberOfReturnBitfields() >= 18L;
    }

    /**
     * BitSet OrderAcknowledgmentV2 byte 18.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderAcknowledgmentV2ReturnBitfield18()} says it is not on the wire
     */
    public byte orderAcknowledgmentV2ReturnBitfield18() {
        if (!hasOrderAcknowledgmentV2ReturnBitfield18()) {
            throw new IllegalStateException("Order Acknowledgment V 2 Return Bitfield 18 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderAcknowledgmentV2ReturnBitfield18());
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 18 Account Type
     *
     * @return bit 0 of {@link #orderAcknowledgmentV2ReturnBitfield18()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield18OrderAcknowledgmentV2ReturnBitfield18AccountType() {
        return (orderAcknowledgmentV2ReturnBitfield18() & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 18 Cross Initiator
     *
     * @return bit 1 of {@link #orderAcknowledgmentV2ReturnBitfield18()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield18OrderAcknowledgmentV2ReturnBitfield18CrossInitiator() {
        return ((orderAcknowledgmentV2ReturnBitfield18() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 18 Subreason
     *
     * @return bit 2 of {@link #orderAcknowledgmentV2ReturnBitfield18()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield18OrderAcknowledgmentV2ReturnBitfield18Subreason() {
        return ((orderAcknowledgmentV2ReturnBitfield18() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 18 Cross Trade Flag
     *
     * @return bit 3 of {@link #orderAcknowledgmentV2ReturnBitfield18()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield18OrderAcknowledgmentV2ReturnBitfield18CrossTradeFlag() {
        return ((orderAcknowledgmentV2ReturnBitfield18() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 18 Leg Price
     *
     * @return bit 4 of {@link #orderAcknowledgmentV2ReturnBitfield18()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield18OrderAcknowledgmentV2ReturnBitfield18LegPrice() {
        return ((orderAcknowledgmentV2ReturnBitfield18() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 18 Held Indicator
     *
     * @return bit 5 of {@link #orderAcknowledgmentV2ReturnBitfield18()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield18OrderAcknowledgmentV2ReturnBitfield18HeldIndicator() {
        return ((orderAcknowledgmentV2ReturnBitfield18() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 18 Locate Broker
     *
     * @return bit 6 of {@link #orderAcknowledgmentV2ReturnBitfield18()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield18OrderAcknowledgmentV2ReturnBitfield18LocateBroker() {
        return ((orderAcknowledgmentV2ReturnBitfield18() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 18 Multi Juris Reporting Ind
     *
     * @return bit 7 of {@link #orderAcknowledgmentV2ReturnBitfield18()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield18OrderAcknowledgmentV2ReturnBitfield18MultiJurisReportingInd() {
        return ((orderAcknowledgmentV2ReturnBitfield18() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderAcknowledgmentV2ReturnBitfield18() {
        return 38 + (hasOrderAcknowledgmentV2ReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield17() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderAcknowledgmentV2ReturnBitfield19()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderAcknowledgmentV2ReturnBitfield19() {
        return numberOfReturnBitfields() >= 19L;
    }

    /**
     * BitSet OrderAcknowledgmentV2 byte 19.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderAcknowledgmentV2ReturnBitfield19()} says it is not on the wire
     */
    public byte orderAcknowledgmentV2ReturnBitfield19() {
        if (!hasOrderAcknowledgmentV2ReturnBitfield19()) {
            throw new IllegalStateException("Order Acknowledgment V 2 Return Bitfield 19 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderAcknowledgmentV2ReturnBitfield19());
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 19 Reserved 1
     *
     * @return bit 0 of {@link #orderAcknowledgmentV2ReturnBitfield19()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield19OrderAcknowledgmentV2ReturnBitfield19Reserved1() {
        return (orderAcknowledgmentV2ReturnBitfield19() & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 19 Reserved 2
     *
     * @return bit 1 of {@link #orderAcknowledgmentV2ReturnBitfield19()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield19OrderAcknowledgmentV2ReturnBitfield19Reserved2() {
        return ((orderAcknowledgmentV2ReturnBitfield19() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 19 Reserved 4
     *
     * @return bit 2 of {@link #orderAcknowledgmentV2ReturnBitfield19()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield19OrderAcknowledgmentV2ReturnBitfield19Reserved4() {
        return ((orderAcknowledgmentV2ReturnBitfield19() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 19 Reserved 8
     *
     * @return bit 3 of {@link #orderAcknowledgmentV2ReturnBitfield19()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield19OrderAcknowledgmentV2ReturnBitfield19Reserved8() {
        return ((orderAcknowledgmentV2ReturnBitfield19() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 19 Intra Firm Trade Ind
     *
     * @return bit 4 of {@link #orderAcknowledgmentV2ReturnBitfield19()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield19OrderAcknowledgmentV2ReturnBitfield19IntraFirmTradeInd() {
        return ((orderAcknowledgmentV2ReturnBitfield19() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 19 Reserved 32
     *
     * @return bit 5 of {@link #orderAcknowledgmentV2ReturnBitfield19()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield19OrderAcknowledgmentV2ReturnBitfield19Reserved32() {
        return ((orderAcknowledgmentV2ReturnBitfield19() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 19 Reserved 64
     *
     * @return bit 6 of {@link #orderAcknowledgmentV2ReturnBitfield19()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield19OrderAcknowledgmentV2ReturnBitfield19Reserved64() {
        return ((orderAcknowledgmentV2ReturnBitfield19() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment V 2 Return Bitfield 19 Reserved 128
     *
     * @return bit 7 of {@link #orderAcknowledgmentV2ReturnBitfield19()}
     */
    public boolean orderAcknowledgmentV2ReturnBitfield19OrderAcknowledgmentV2ReturnBitfield19Reserved128() {
        return ((orderAcknowledgmentV2ReturnBitfield19() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderAcknowledgmentV2ReturnBitfield19() {
        return 38 + (hasOrderAcknowledgmentV2ReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield18() ? 1 : 0);
    }

    /**
     * Gets whether {@link #side()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSide() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderAcknowledgmentV2ReturnBitfield1() && orderAcknowledgmentV2ReturnBitfield1OrderAcknowledgmentV2ReturnBitfield1Side());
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
        return 38 + (hasOrderAcknowledgmentV2ReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield19() ? 1 : 0);
    }

    /**
     * Gets whether {@link #price()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPrice() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderAcknowledgmentV2ReturnBitfield1() && orderAcknowledgmentV2ReturnBitfield1OrderAcknowledgmentV2ReturnBitfield1Price());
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
        return 38 + (hasOrderAcknowledgmentV2ReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0);
    }

    /**
     * Gets whether {@link #ordType()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrdType() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderAcknowledgmentV2ReturnBitfield1() && orderAcknowledgmentV2ReturnBitfield1OrderAcknowledgmentV2ReturnBitfield1OrdType());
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
        return 38 + (hasOrderAcknowledgmentV2ReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0);
    }

    /**
     * Gets whether {@link #timeInForce()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTimeInForce() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderAcknowledgmentV2ReturnBitfield1() && orderAcknowledgmentV2ReturnBitfield1OrderAcknowledgmentV2ReturnBitfield1TimeInForce());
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
        return 38 + (hasOrderAcknowledgmentV2ReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0);
    }

    /**
     * Gets whether {@link #minQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMinQty() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderAcknowledgmentV2ReturnBitfield1() && orderAcknowledgmentV2ReturnBitfield1OrderAcknowledgmentV2ReturnBitfield1MinQty());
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
        return 38 + (hasOrderAcknowledgmentV2ReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0);
    }

    /**
     * Gets whether {@link #symbolLong()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSymbolLong() {
        return (numberOfReturnBitfields() >= 2L) && (hasOrderAcknowledgmentV2ReturnBitfield2() && orderAcknowledgmentV2ReturnBitfield2OrderAcknowledgmentV2ReturnBitfield2Symbol());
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
        return 38 + (hasOrderAcknowledgmentV2ReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0);
    }

    /**
     * Gets whether {@link #idSource()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasIdSource() {
        return (numberOfReturnBitfields() >= 2L) && (hasOrderAcknowledgmentV2ReturnBitfield2() && orderAcknowledgmentV2ReturnBitfield2OrderAcknowledgmentV2ReturnBitfield2IdSource());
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
        return 38 + (hasOrderAcknowledgmentV2ReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0);
    }

    /**
     * Gets whether {@link #securityId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSecurityId() {
        return (numberOfReturnBitfields() >= 2L) && (hasOrderAcknowledgmentV2ReturnBitfield2() && orderAcknowledgmentV2ReturnBitfield2OrderAcknowledgmentV2ReturnBitfield2SecurityId());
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
        return 38 + (hasOrderAcknowledgmentV2ReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0);
    }

    /**
     * Gets whether {@link #capacity()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCapacity() {
        return (numberOfReturnBitfields() >= 2L) && (hasOrderAcknowledgmentV2ReturnBitfield2() && orderAcknowledgmentV2ReturnBitfield2OrderAcknowledgmentV2ReturnBitfield2Capacity());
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
        return 38 + (hasOrderAcknowledgmentV2ReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0);
    }

    /**
     * Gets whether {@link #account()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAccount() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderAcknowledgmentV2ReturnBitfield3() && orderAcknowledgmentV2ReturnBitfield3OrderAcknowledgmentV2ReturnBitfield3Account());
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
        return 38 + (hasOrderAcknowledgmentV2ReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0);
    }

    /**
     * Gets whether {@link #clearingFirm()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClearingFirm() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderAcknowledgmentV2ReturnBitfield3() && orderAcknowledgmentV2ReturnBitfield3OrderAcknowledgmentV2ReturnBitfield3ClearingFirm());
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
        return 38 + (hasOrderAcknowledgmentV2ReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0);
    }

    /**
     * Gets whether {@link #clearingAccount()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClearingAccount() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderAcknowledgmentV2ReturnBitfield3() && orderAcknowledgmentV2ReturnBitfield3OrderAcknowledgmentV2ReturnBitfield3ClearingAccount());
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
        return 38 + (hasOrderAcknowledgmentV2ReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0);
    }

    /**
     * Gets whether {@link #displayIndicator()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasDisplayIndicator() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderAcknowledgmentV2ReturnBitfield3() && orderAcknowledgmentV2ReturnBitfield3OrderAcknowledgmentV2ReturnBitfield3DisplayIndicator());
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
        return 38 + (hasOrderAcknowledgmentV2ReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0);
    }

    /**
     * Gets whether {@link #orderQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderQty() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderAcknowledgmentV2ReturnBitfield3() && orderAcknowledgmentV2ReturnBitfield3OrderAcknowledgmentV2ReturnBitfield3OrderQty());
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
        return 38 + (hasOrderAcknowledgmentV2ReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0);
    }

    /**
     * Gets whether {@link #preventMatch()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPreventMatch() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderAcknowledgmentV2ReturnBitfield3() && orderAcknowledgmentV2ReturnBitfield3OrderAcknowledgmentV2ReturnBitfield3PreventMatch());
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
        return 38 + (hasOrderAcknowledgmentV2ReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasOrderQty() ? 4 : 0);
    }

    /**
     * Gets whether {@link #openClose()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOpenClose() {
        return (numberOfReturnBitfields() >= 4L) && (hasOrderAcknowledgmentV2ReturnBitfield4() && orderAcknowledgmentV2ReturnBitfield4OrderAcknowledgmentV2ReturnBitfield4OpenClose());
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
        return 38 + (hasOrderAcknowledgmentV2ReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0);
    }

    /**
     * Gets whether {@link #origClOrdId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrigClOrdId() {
        return (numberOfReturnBitfields() >= 5L) && (hasOrderAcknowledgmentV2ReturnBitfield5() && orderAcknowledgmentV2ReturnBitfield5OrderAcknowledgmentV2ReturnBitfield5OrigClOrdId());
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
        return 38 + (hasOrderAcknowledgmentV2ReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOpenClose() ? 1 : 0);
    }

    /**
     * Gets whether {@link #leavesQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLeavesQty() {
        return (numberOfReturnBitfields() >= 5L) && (hasOrderAcknowledgmentV2ReturnBitfield5() && orderAcknowledgmentV2ReturnBitfield5OrderAcknowledgmentV2ReturnBitfield5LeavesQty());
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
        return 38 + (hasOrderAcknowledgmentV2ReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOpenClose() ? 1 : 0) + (hasOrigClOrdId() ? 20 : 0);
    }

    /**
     * Gets whether {@link #lastShares()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLastShares() {
        return (numberOfReturnBitfields() >= 5L) && (hasOrderAcknowledgmentV2ReturnBitfield5() && orderAcknowledgmentV2ReturnBitfield5OrderAcknowledgmentV2ReturnBitfield5LastShares());
    }

    /**
     * Corresponds to LastShares (32) in Cboe FIX. Executed contract quantity. System limit is 999,999 contracts.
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
        return 38 + (hasOrderAcknowledgmentV2ReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOpenClose() ? 1 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0);
    }

    /**
     * Gets whether {@link #lastPx()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLastPx() {
        return (numberOfReturnBitfields() >= 5L) && (hasOrderAcknowledgmentV2ReturnBitfield5() && orderAcknowledgmentV2ReturnBitfield5OrderAcknowledgmentV2ReturnBitfield5LastPx());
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
        return 38 + (hasOrderAcknowledgmentV2ReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOpenClose() ? 1 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0);
    }

    /**
     * Gets whether {@link #displayPrice()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasDisplayPrice() {
        return (numberOfReturnBitfields() >= 5L) && (hasOrderAcknowledgmentV2ReturnBitfield5() && orderAcknowledgmentV2ReturnBitfield5OrderAcknowledgmentV2ReturnBitfield5DisplayPrice());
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
        return 38 + (hasOrderAcknowledgmentV2ReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOpenClose() ? 1 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0);
    }

    /**
     * Gets whether {@link #workingPrice()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasWorkingPrice() {
        return (numberOfReturnBitfields() >= 5L) && (hasOrderAcknowledgmentV2ReturnBitfield5() && orderAcknowledgmentV2ReturnBitfield5OrderAcknowledgmentV2ReturnBitfield5WorkingPrice());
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
        return 38 + (hasOrderAcknowledgmentV2ReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOpenClose() ? 1 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0);
    }

    /**
     * Gets whether {@link #baseLiquidityIndicator()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasBaseLiquidityIndicator() {
        return (numberOfReturnBitfields() >= 5L) && (hasOrderAcknowledgmentV2ReturnBitfield5() && orderAcknowledgmentV2ReturnBitfield5OrderAcknowledgmentV2ReturnBitfield5BaseLiquidityIndicator());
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
        return 38 + (hasOrderAcknowledgmentV2ReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOpenClose() ? 1 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0);
    }

    /**
     * Gets whether {@link #expireTime()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasExpireTime() {
        return (numberOfReturnBitfields() >= 5L) && (hasOrderAcknowledgmentV2ReturnBitfield5() && orderAcknowledgmentV2ReturnBitfield5OrderAcknowledgmentV2ReturnBitfield5ExpireTime());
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
        return 38 + (hasOrderAcknowledgmentV2ReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOpenClose() ? 1 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0);
    }

    /**
     * Gets whether {@link #secondaryOrderId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSecondaryOrderId() {
        return (numberOfReturnBitfields() >= 6L) && (hasOrderAcknowledgmentV2ReturnBitfield6() && orderAcknowledgmentV2ReturnBitfield6OrderAcknowledgmentV2ReturnBitfield6SecondaryOrderId());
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
        return 38 + (hasOrderAcknowledgmentV2ReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOpenClose() ? 1 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0);
    }

    /**
     * Gets whether {@link #extExecInst()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasExtExecInst() {
        return (numberOfReturnBitfields() >= 6L) && (hasOrderAcknowledgmentV2ReturnBitfield6() && orderAcknowledgmentV2ReturnBitfield6OrderAcknowledgmentV2ReturnBitfield6ExtExecInst());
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
        return 38 + (hasOrderAcknowledgmentV2ReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOpenClose() ? 1 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0);
    }

    /**
     * Gets whether {@link #subLiquidityIndicator()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSubLiquidityIndicator() {
        return (numberOfReturnBitfields() >= 7L) && (hasOrderAcknowledgmentV2ReturnBitfield7() && orderAcknowledgmentV2ReturnBitfield7OrderAcknowledgmentV2ReturnBitfield7SubLiquidityIndicator());
    }

    /**
     * Sub Liquidity Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #subLiquidityIndicatorRaw()}
     * @throws IllegalStateException when {@link #hasSubLiquidityIndicator()} says it is not on the wire
     */
    public SubLiquidityIndicator subLiquidityIndicator() {
        return SubLiquidityIndicator.get(subLiquidityIndicatorRaw());
    }

    /**
     * Sub Liquidity Indicator
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasSubLiquidityIndicator()} says it is not on the wire
     */
    public char subLiquidityIndicatorRaw() {
        if (!hasSubLiquidityIndicator()) {
            throw new IllegalStateException("Sub Liquidity Indicator is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfSubLiquidityIndicator()) & 0xFF);
    }

    private int offsetOfSubLiquidityIndicator() {
        return 38 + (hasOrderAcknowledgmentV2ReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOpenClose() ? 1 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasExtExecInst() ? 1 : 0);
    }

    /**
     * Gets whether {@link #stopPx()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasStopPx() {
        return (numberOfReturnBitfields() >= 8L) && (hasOrderAcknowledgmentV2ReturnBitfield8() && orderAcknowledgmentV2ReturnBitfield8OrderAcknowledgmentV2ReturnBitfield8StopPx());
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
        return 38 + (hasOrderAcknowledgmentV2ReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOpenClose() ? 1 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasExtExecInst() ? 1 : 0) + (hasSubLiquidityIndicator() ? 1 : 0);
    }

    /**
     * Gets whether {@link #routingInst()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasRoutingInst() {
        return (numberOfReturnBitfields() >= 8L) && (hasOrderAcknowledgmentV2ReturnBitfield8() && orderAcknowledgmentV2ReturnBitfield8OrderAcknowledgmentV2ReturnBitfield8RoutingInst());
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
        return 38 + (hasOrderAcknowledgmentV2ReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOpenClose() ? 1 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasExtExecInst() ? 1 : 0) + (hasSubLiquidityIndicator() ? 1 : 0) + (hasStopPx() ? 8 : 0);
    }

    /**
     * Gets whether {@link #auctionId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAuctionId() {
        return (numberOfReturnBitfields() >= 9L) && (hasOrderAcknowledgmentV2ReturnBitfield9() && orderAcknowledgmentV2ReturnBitfield9OrderAcknowledgmentV2ReturnBitfield9AuctionId());
    }

    /**
     * Auction Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     * @throws IllegalStateException when {@link #hasAuctionId()} says it is not on the wire
     */
    public long auctionId() {
        if (!hasAuctionId()) {
            throw new IllegalStateException("Auction Id is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfAuctionId());
    }

    private int offsetOfAuctionId() {
        return 38 + (hasOrderAcknowledgmentV2ReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOpenClose() ? 1 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasExtExecInst() ? 1 : 0) + (hasSubLiquidityIndicator() ? 1 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0);
    }

    /**
     * Gets whether {@link #liquidityProvision()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLiquidityProvision() {
        return (numberOfReturnBitfields() >= 9L) && (hasOrderAcknowledgmentV2ReturnBitfield9() && orderAcknowledgmentV2ReturnBitfield9OrderAcknowledgmentV2ReturnBitfield9LiquidityProvision());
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
        return 38 + (hasOrderAcknowledgmentV2ReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOpenClose() ? 1 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasExtExecInst() ? 1 : 0) + (hasSubLiquidityIndicator() ? 1 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAuctionId() ? 8 : 0);
    }

    /**
     * Gets whether {@link #clientQualifiedRole()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClientQualifiedRole() {
        return (numberOfReturnBitfields() >= 10L) && (hasOrderAcknowledgmentV2ReturnBitfield10() && orderAcknowledgmentV2ReturnBitfield10OrderAcknowledgmentV2ReturnBitfield10ClientQualifiedRole());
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
        return 38 + (hasOrderAcknowledgmentV2ReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOpenClose() ? 1 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasExtExecInst() ? 1 : 0) + (hasSubLiquidityIndicator() ? 1 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasLiquidityProvision() ? 1 : 0);
    }

    /**
     * Gets whether {@link #clientId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClientId() {
        return (numberOfReturnBitfields() >= 11L) && (hasOrderAcknowledgmentV2ReturnBitfield11() && orderAcknowledgmentV2ReturnBitfield11OrderAcknowledgmentV2ReturnBitfield11ClientId());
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
        return 38 + (hasOrderAcknowledgmentV2ReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOpenClose() ? 1 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasExtExecInst() ? 1 : 0) + (hasSubLiquidityIndicator() ? 1 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasLiquidityProvision() ? 1 : 0) + (hasClientQualifiedRole() ? 1 : 0);
    }

    /**
     * Gets whether {@link #investorId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasInvestorId() {
        return (numberOfReturnBitfields() >= 11L) && (hasOrderAcknowledgmentV2ReturnBitfield11() && orderAcknowledgmentV2ReturnBitfield11OrderAcknowledgmentV2ReturnBitfield11InvestorId());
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
        return 38 + (hasOrderAcknowledgmentV2ReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOpenClose() ? 1 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasExtExecInst() ? 1 : 0) + (hasSubLiquidityIndicator() ? 1 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasLiquidityProvision() ? 1 : 0) + (hasClientQualifiedRole() ? 1 : 0) + (hasClientId() ? 4 : 0);
    }

    /**
     * Gets whether {@link #executorId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasExecutorId() {
        return (numberOfReturnBitfields() >= 11L) && (hasOrderAcknowledgmentV2ReturnBitfield11() && orderAcknowledgmentV2ReturnBitfield11OrderAcknowledgmentV2ReturnBitfield11ExecutorId());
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
        return 38 + (hasOrderAcknowledgmentV2ReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOpenClose() ? 1 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasExtExecInst() ? 1 : 0) + (hasSubLiquidityIndicator() ? 1 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasLiquidityProvision() ? 1 : 0) + (hasClientQualifiedRole() ? 1 : 0) + (hasClientId() ? 4 : 0) + (hasInvestorId() ? 4 : 0);
    }

    /**
     * Gets whether {@link #orderOrigination()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderOrigination() {
        return (numberOfReturnBitfields() >= 11L) && (hasOrderAcknowledgmentV2ReturnBitfield11() && orderAcknowledgmentV2ReturnBitfield11OrderAcknowledgmentV2ReturnBitfield11OrderOrigination());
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
        return 38 + (hasOrderAcknowledgmentV2ReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOpenClose() ? 1 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasExtExecInst() ? 1 : 0) + (hasSubLiquidityIndicator() ? 1 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasLiquidityProvision() ? 1 : 0) + (hasClientQualifiedRole() ? 1 : 0) + (hasClientId() ? 4 : 0) + (hasInvestorId() ? 4 : 0) + (hasExecutorId() ? 4 : 0);
    }

    /**
     * Gets whether {@link #algorithmicIndicator()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAlgorithmicIndicator() {
        return (numberOfReturnBitfields() >= 11L) && (hasOrderAcknowledgmentV2ReturnBitfield11() && orderAcknowledgmentV2ReturnBitfield11OrderAcknowledgmentV2ReturnBitfield11AlgorithmicIndicator());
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
        return 38 + (hasOrderAcknowledgmentV2ReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOpenClose() ? 1 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasExtExecInst() ? 1 : 0) + (hasSubLiquidityIndicator() ? 1 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasLiquidityProvision() ? 1 : 0) + (hasClientQualifiedRole() ? 1 : 0) + (hasClientId() ? 4 : 0) + (hasInvestorId() ? 4 : 0) + (hasExecutorId() ? 4 : 0) + (hasOrderOrigination() ? 1 : 0);
    }

    /**
     * Gets whether {@link #investorQualifiedRole()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasInvestorQualifiedRole() {
        return (numberOfReturnBitfields() >= 11L) && (hasOrderAcknowledgmentV2ReturnBitfield11() && orderAcknowledgmentV2ReturnBitfield11OrderAcknowledgmentV2ReturnBitfield11InvestorQualifiedRole());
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
        return 38 + (hasOrderAcknowledgmentV2ReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOpenClose() ? 1 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasExtExecInst() ? 1 : 0) + (hasSubLiquidityIndicator() ? 1 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasLiquidityProvision() ? 1 : 0) + (hasClientQualifiedRole() ? 1 : 0) + (hasClientId() ? 4 : 0) + (hasInvestorId() ? 4 : 0) + (hasExecutorId() ? 4 : 0) + (hasOrderOrigination() ? 1 : 0) + (hasAlgorithmicIndicator() ? 1 : 0);
    }

    /**
     * Gets whether {@link #executorQualifiedRole()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasExecutorQualifiedRole() {
        return (numberOfReturnBitfields() >= 11L) && (hasOrderAcknowledgmentV2ReturnBitfield11() && orderAcknowledgmentV2ReturnBitfield11OrderAcknowledgmentV2ReturnBitfield11ExecutorQualifiedRole());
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
        return 38 + (hasOrderAcknowledgmentV2ReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOpenClose() ? 1 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasExtExecInst() ? 1 : 0) + (hasSubLiquidityIndicator() ? 1 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasLiquidityProvision() ? 1 : 0) + (hasClientQualifiedRole() ? 1 : 0) + (hasClientId() ? 4 : 0) + (hasInvestorId() ? 4 : 0) + (hasExecutorId() ? 4 : 0) + (hasOrderOrigination() ? 1 : 0) + (hasAlgorithmicIndicator() ? 1 : 0) + (hasInvestorQualifiedRole() ? 1 : 0);
    }

    /**
     * Gets whether {@link #drillThruProtection()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasDrillThruProtection() {
        return (numberOfReturnBitfields() >= 13L) && (hasOrderAcknowledgmentV2ReturnBitfield13() && orderAcknowledgmentV2ReturnBitfield13OrderAcknowledgmentV2ReturnBitfield13DrillThruProtection());
    }

    /**
     * Drill Thru Protection
     *
     * @return the raw integer, the value times ten to the power of DRILL_THRU_PROTECTION_DECIMALS
     * @throws IllegalStateException when {@link #hasDrillThruProtection()} says it is not on the wire
     */
    public long drillThruProtection() {
        if (!hasDrillThruProtection()) {
            throw new IllegalStateException("Drill Thru Protection is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfDrillThruProtection());
    }

    private int offsetOfDrillThruProtection() {
        return 38 + (hasOrderAcknowledgmentV2ReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOpenClose() ? 1 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasExtExecInst() ? 1 : 0) + (hasSubLiquidityIndicator() ? 1 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasLiquidityProvision() ? 1 : 0) + (hasClientQualifiedRole() ? 1 : 0) + (hasClientId() ? 4 : 0) + (hasInvestorId() ? 4 : 0) + (hasExecutorId() ? 4 : 0) + (hasOrderOrigination() ? 1 : 0) + (hasAlgorithmicIndicator() ? 1 : 0) + (hasInvestorQualifiedRole() ? 1 : 0) + (hasExecutorQualifiedRole() ? 1 : 0);
    }

    /**
     * Gets whether {@link #custOrderHandlingInst()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCustOrderHandlingInst() {
        return (numberOfReturnBitfields() >= 17L) && (hasOrderAcknowledgmentV2ReturnBitfield17() && orderAcknowledgmentV2ReturnBitfield17OrderAcknowledgmentV2ReturnBitfield17CustOrderHandlingInst());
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
        return 38 + (hasOrderAcknowledgmentV2ReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOpenClose() ? 1 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasExtExecInst() ? 1 : 0) + (hasSubLiquidityIndicator() ? 1 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasLiquidityProvision() ? 1 : 0) + (hasClientQualifiedRole() ? 1 : 0) + (hasClientId() ? 4 : 0) + (hasInvestorId() ? 4 : 0) + (hasExecutorId() ? 4 : 0) + (hasOrderOrigination() ? 1 : 0) + (hasAlgorithmicIndicator() ? 1 : 0) + (hasInvestorQualifiedRole() ? 1 : 0) + (hasExecutorQualifiedRole() ? 1 : 0) + (hasDrillThruProtection() ? 8 : 0);
    }

    /**
     * Gets whether {@link #accountType()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAccountType() {
        return (numberOfReturnBitfields() >= 18L) && (hasOrderAcknowledgmentV2ReturnBitfield18() && orderAcknowledgmentV2ReturnBitfield18OrderAcknowledgmentV2ReturnBitfield18AccountType());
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
        return 38 + (hasOrderAcknowledgmentV2ReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentV2ReturnBitfield19() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPrice() ? 8 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasIdSource() ? 1 : 0) + (hasSecurityId() ? 16 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOpenClose() ? 1 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasExtExecInst() ? 1 : 0) + (hasSubLiquidityIndicator() ? 1 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasLiquidityProvision() ? 1 : 0) + (hasClientQualifiedRole() ? 1 : 0) + (hasClientId() ? 4 : 0) + (hasInvestorId() ? 4 : 0) + (hasExecutorId() ? 4 : 0) + (hasOrderOrigination() ? 1 : 0) + (hasAlgorithmicIndicator() ? 1 : 0) + (hasInvestorQualifiedRole() ? 1 : 0) + (hasExecutorQualifiedRole() ? 1 : 0) + (hasDrillThruProtection() ? 8 : 0) + (hasCustOrderHandlingInst() ? 1 : 0);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactionTime=").append(transactionTime());
        builder.append(", clOrdId=").append(clOrdId());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", numberOfReturnBitfields=").append(numberOfReturnBitfields());
        if (hasOrderAcknowledgmentV2ReturnBitfield1()) {
            builder.append(", orderAcknowledgmentV2ReturnBitfield1=").append(orderAcknowledgmentV2ReturnBitfield1());
        }
        if (hasOrderAcknowledgmentV2ReturnBitfield2()) {
            builder.append(", orderAcknowledgmentV2ReturnBitfield2=").append(orderAcknowledgmentV2ReturnBitfield2());
        }
        if (hasOrderAcknowledgmentV2ReturnBitfield3()) {
            builder.append(", orderAcknowledgmentV2ReturnBitfield3=").append(orderAcknowledgmentV2ReturnBitfield3());
        }
        if (hasOrderAcknowledgmentV2ReturnBitfield4()) {
            builder.append(", orderAcknowledgmentV2ReturnBitfield4=").append(orderAcknowledgmentV2ReturnBitfield4());
        }
        if (hasOrderAcknowledgmentV2ReturnBitfield5()) {
            builder.append(", orderAcknowledgmentV2ReturnBitfield5=").append(orderAcknowledgmentV2ReturnBitfield5());
        }
        if (hasOrderAcknowledgmentV2ReturnBitfield6()) {
            builder.append(", orderAcknowledgmentV2ReturnBitfield6=").append(orderAcknowledgmentV2ReturnBitfield6());
        }
        if (hasOrderAcknowledgmentV2ReturnBitfield7()) {
            builder.append(", orderAcknowledgmentV2ReturnBitfield7=").append(orderAcknowledgmentV2ReturnBitfield7());
        }
        if (hasOrderAcknowledgmentV2ReturnBitfield8()) {
            builder.append(", orderAcknowledgmentV2ReturnBitfield8=").append(orderAcknowledgmentV2ReturnBitfield8());
        }
        if (hasOrderAcknowledgmentV2ReturnBitfield9()) {
            builder.append(", orderAcknowledgmentV2ReturnBitfield9=").append(orderAcknowledgmentV2ReturnBitfield9());
        }
        if (hasOrderAcknowledgmentV2ReturnBitfield10()) {
            builder.append(", orderAcknowledgmentV2ReturnBitfield10=").append(orderAcknowledgmentV2ReturnBitfield10());
        }
        if (hasOrderAcknowledgmentV2ReturnBitfield11()) {
            builder.append(", orderAcknowledgmentV2ReturnBitfield11=").append(orderAcknowledgmentV2ReturnBitfield11());
        }
        if (hasOrderAcknowledgmentV2ReturnBitfield12()) {
            builder.append(", orderAcknowledgmentV2ReturnBitfield12=").append(orderAcknowledgmentV2ReturnBitfield12());
        }
        if (hasOrderAcknowledgmentV2ReturnBitfield13()) {
            builder.append(", orderAcknowledgmentV2ReturnBitfield13=").append(orderAcknowledgmentV2ReturnBitfield13());
        }
        if (hasOrderAcknowledgmentV2ReturnBitfield14()) {
            builder.append(", orderAcknowledgmentV2ReturnBitfield14=").append(orderAcknowledgmentV2ReturnBitfield14());
        }
        if (hasOrderAcknowledgmentV2ReturnBitfield15()) {
            builder.append(", orderAcknowledgmentV2ReturnBitfield15=").append(orderAcknowledgmentV2ReturnBitfield15());
        }
        if (hasOrderAcknowledgmentV2ReturnBitfield16()) {
            builder.append(", orderAcknowledgmentV2ReturnBitfield16=").append(orderAcknowledgmentV2ReturnBitfield16());
        }
        if (hasOrderAcknowledgmentV2ReturnBitfield17()) {
            builder.append(", orderAcknowledgmentV2ReturnBitfield17=").append(orderAcknowledgmentV2ReturnBitfield17());
        }
        if (hasOrderAcknowledgmentV2ReturnBitfield18()) {
            builder.append(", orderAcknowledgmentV2ReturnBitfield18=").append(orderAcknowledgmentV2ReturnBitfield18());
        }
        if (hasOrderAcknowledgmentV2ReturnBitfield19()) {
            builder.append(", orderAcknowledgmentV2ReturnBitfield19=").append(orderAcknowledgmentV2ReturnBitfield19());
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
        if (hasSubLiquidityIndicator()) {
            SubLiquidityIndicator subLiquidityIndicator = subLiquidityIndicator();
            if (subLiquidityIndicator == null) {
                builder.append(", subLiquidityIndicator=").append(subLiquidityIndicatorRaw());
            }
            else {
                builder.append(", subLiquidityIndicator=").append(subLiquidityIndicator.name());
            }
        }
        if (hasStopPx()) {
            builder.append(", stopPx=").append(stopPx());
        }
        if (hasRoutingInst()) {
            builder.append(", routingInst=").append(routingInst());
        }
        if (hasAuctionId()) {
            builder.append(", auctionId=").append(Long.toUnsignedString(auctionId()));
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
        if (hasDrillThruProtection()) {
            builder.append(", drillThruProtection=").append(drillThruProtection());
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
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
