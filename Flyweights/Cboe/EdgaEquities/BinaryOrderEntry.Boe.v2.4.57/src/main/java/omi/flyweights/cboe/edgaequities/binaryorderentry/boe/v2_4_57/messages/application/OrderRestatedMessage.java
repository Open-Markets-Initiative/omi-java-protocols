package omi.flyweights.cboe.edgaequities.binaryorderentry.boe.v2_4_57.messages.application;

import omi.flyweights.cboe.edgaequities.binaryorderentry.boe.v2_4_57.enums.AttributedQuote;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe.v2_4_57.enums.BaseLiquidityIndicator;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe.v2_4_57.enums.Capacity;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe.v2_4_57.enums.DisplayIndicator;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe.v2_4_57.enums.ExDestination;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe.v2_4_57.enums.ExecInst;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe.v2_4_57.enums.ExtExecInst;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe.v2_4_57.enums.OrdType;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe.v2_4_57.enums.RestatementReason;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe.v2_4_57.enums.Side;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe.v2_4_57.enums.TimeInForce;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe.v2_4_57.types.Codec;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe.v2_4_57.types.Flyweight;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe.v2_4_57.types.Message;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe.v2_4_57.types.TextView;

/**
 * Represents the OrderRestatedMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Order Restated Message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderRestatedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Restated Message";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 39;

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
     * Where {@link #restatementReason()} starts, from the message's start.
     */
    public static final int RESTATEMENT_REASON_OFFSET = 36;

    /**
     * Where {@link #numberOfReturnBitfields()} starts, from the message's start.
     */
    public static final int NUMBER_OF_RETURN_BITFIELDS_OFFSET = 38;

    /**
     * Where {@link #orderRestatedReturnBitfield1()} starts, from the message's start.
     */
    public static final int ORDER_RESTATED_RETURN_BITFIELD_1_OFFSET = 39;

    /**
     * The decimal places of {@link #pegDifference()}: its raw integer is the value times ten to this power.
     */
    public static final int PEG_DIFFERENCE_DECIMALS = 4;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * The decimal places of {@link #discretionAmount()}: its raw integer is the value times ten to this power.
     */
    public static final int DISCRETION_AMOUNT_DECIMALS = 2;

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
     * The decimal places of {@link #stepUpAmount()}: its raw integer is the value times ten to this power.
     */
    public static final int STEP_UP_AMOUNT_DECIMALS = 4;

    private final TextView clOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView symbolView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView symbolSfxView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView accountView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView clearingFirmView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView clearingAccountView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView preventMatchView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView origClOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView echoTextView = new TextView(64, (byte) '\u0000', false, true);

    private final TextView routingInstView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView routStrategyView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView routeDeliveryMethodView = new TextView(3, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderRestatedMessage() {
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
        if (hasOrderRestatedReturnBitfield1()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRestatedReturnBitfield2()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRestatedReturnBitfield3()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRestatedReturnBitfield4()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRestatedReturnBitfield5()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRestatedReturnBitfield6()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRestatedReturnBitfield7()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRestatedReturnBitfield8()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRestatedReturnBitfield9()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRestatedReturnBitfield10()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRestatedReturnBitfield11()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRestatedReturnBitfield12()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRestatedReturnBitfield13()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRestatedReturnBitfield14()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRestatedReturnBitfield15()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRestatedReturnBitfield16()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRestatedReturnBitfield17()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRestatedReturnBitfield18()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRestatedReturnBitfield19()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRestatedReturnBitfield20()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRestatedReturnBitfield21()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRestatedReturnBitfield22()) {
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
        if (hasSymbolSfx()) {
            length += 8;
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
        if (hasDiscretionAmount()) {
            length += 2;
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
        if (hasAttributedQuote()) {
            length += 1;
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
        if (hasEchoText()) {
            length += 64;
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
        if (hasRoutStrategy()) {
            length += 6;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasRouteDeliveryMethod()) {
            length += 3;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasExDestination()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCmcMatchQty()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasStepUpAmount()) {
            length += 8;
        }
        return (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * The time the event occurred in the Cboe Matching Engine (not the time the message was sent).
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactionTime() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_TIME_OFFSET);
    }

    /**
     * Corresponds to ClOrdID (11) in Cboe FIX. ID chosen by the client. Characters in the ASCII range 33-126 are allowed, except for comma, semicolon, pipe, the ‘at’ symbol and double quotes. If the ClOrdID matches a live order, the order will be rejected as duplicate. Note: Cboe only enforces uniqueness of ClOrdID values among currently live orders. However, we strongly recommend that you keep your ClOrdID values unique.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clOrdId() {
        return clOrdIdView.wrap(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * Corresponds to OrderID (37) in Cboe FIX. Order identifier supplied by Cboe. This identifier corresponds to the identifiers used in Cboe market data products.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * The reason for this Order Restated message. C=Cboe Market Close (CMC) L=Reload P=Peg or Price Sliding Reprice Q=Liquidity Updated R=Reroute S=Reduction of OrderQty due to SWP W=Wash or MTP Decrement Cboe reserves the right to add new values as necessary without prior notice.
     *
     * @return the value, or null when the protocol declares none for {@link #restatementReasonRaw()}
     */
    public RestatementReason restatementReason() {
        return RestatementReason.get(restatementReasonRaw());
    }

    /**
     * The reason for this Order Restated message. C=Cboe Market Close (CMC) L=Reload P=Peg or Price Sliding Reprice Q=Liquidity Updated R=Reroute S=Reduction of OrderQty due to SWP W=Wash or MTP Decrement Cboe reserves the right to add new values as necessary without prior notice.
     *
     * @return the value as it was sent
     */
    public char restatementReasonRaw() {
        return (char) (buffer.getByte(offset + RESTATEMENT_REASON_OFFSET) & 0xFF);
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
     * Gets whether {@link #orderRestatedReturnBitfield1()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRestatedReturnBitfield1() {
        return numberOfReturnBitfields() >= 1L;
    }

    /**
     * BitSet OrderRestated byte 1.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRestatedReturnBitfield1()} says it is not on the wire
     */
    public byte orderRestatedReturnBitfield1() {
        if (!hasOrderRestatedReturnBitfield1()) {
            throw new IllegalStateException("Order Restated Return Bitfield 1 is not on the wire");
        }
        return buffer.getByte(offset + ORDER_RESTATED_RETURN_BITFIELD_1_OFFSET);
    }

    /**
     * Order Restated Return Bitfield 1 Side
     *
     * @return bit 0 of {@link #orderRestatedReturnBitfield1()}
     */
    public boolean orderRestatedReturnBitfield1OrderRestatedReturnBitfield1Side() {
        return (orderRestatedReturnBitfield1() & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 1 Peg Difference
     *
     * @return bit 1 of {@link #orderRestatedReturnBitfield1()}
     */
    public boolean orderRestatedReturnBitfield1OrderRestatedReturnBitfield1PegDifference() {
        return ((orderRestatedReturnBitfield1() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 1 Price
     *
     * @return bit 2 of {@link #orderRestatedReturnBitfield1()}
     */
    public boolean orderRestatedReturnBitfield1OrderRestatedReturnBitfield1Price() {
        return ((orderRestatedReturnBitfield1() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 1 Exec Inst
     *
     * @return bit 3 of {@link #orderRestatedReturnBitfield1()}
     */
    public boolean orderRestatedReturnBitfield1OrderRestatedReturnBitfield1ExecInst() {
        return ((orderRestatedReturnBitfield1() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 1 Ord Type
     *
     * @return bit 4 of {@link #orderRestatedReturnBitfield1()}
     */
    public boolean orderRestatedReturnBitfield1OrderRestatedReturnBitfield1OrdType() {
        return ((orderRestatedReturnBitfield1() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 1 Time In Force
     *
     * @return bit 5 of {@link #orderRestatedReturnBitfield1()}
     */
    public boolean orderRestatedReturnBitfield1OrderRestatedReturnBitfield1TimeInForce() {
        return ((orderRestatedReturnBitfield1() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 1 Min Qty
     *
     * @return bit 6 of {@link #orderRestatedReturnBitfield1()}
     */
    public boolean orderRestatedReturnBitfield1OrderRestatedReturnBitfield1MinQty() {
        return ((orderRestatedReturnBitfield1() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 1 Reserved
     *
     * @return bit 7 of {@link #orderRestatedReturnBitfield1()}
     */
    public boolean orderRestatedReturnBitfield1OrderRestatedReturnBitfield1Reserved() {
        return ((orderRestatedReturnBitfield1() >>> 7) & 1L) != 0L;
    }

    /**
     * Gets whether {@link #orderRestatedReturnBitfield2()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRestatedReturnBitfield2() {
        return numberOfReturnBitfields() >= 2L;
    }

    /**
     * BitSet OrderRestated byte 2.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRestatedReturnBitfield2()} says it is not on the wire
     */
    public byte orderRestatedReturnBitfield2() {
        if (!hasOrderRestatedReturnBitfield2()) {
            throw new IllegalStateException("Order Restated Return Bitfield 2 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRestatedReturnBitfield2());
    }

    /**
     * Order Restated Return Bitfield 2 Symbol
     *
     * @return bit 0 of {@link #orderRestatedReturnBitfield2()}
     */
    public boolean orderRestatedReturnBitfield2OrderRestatedReturnBitfield2Symbol() {
        return (orderRestatedReturnBitfield2() & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 2 Symbol Sfx
     *
     * @return bit 1 of {@link #orderRestatedReturnBitfield2()}
     */
    public boolean orderRestatedReturnBitfield2OrderRestatedReturnBitfield2SymbolSfx() {
        return ((orderRestatedReturnBitfield2() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 2 Currency
     *
     * @return bit 2 of {@link #orderRestatedReturnBitfield2()}
     */
    public boolean orderRestatedReturnBitfield2OrderRestatedReturnBitfield2Currency() {
        return ((orderRestatedReturnBitfield2() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 2 Id Source
     *
     * @return bit 3 of {@link #orderRestatedReturnBitfield2()}
     */
    public boolean orderRestatedReturnBitfield2OrderRestatedReturnBitfield2IdSource() {
        return ((orderRestatedReturnBitfield2() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 2 Security Id
     *
     * @return bit 4 of {@link #orderRestatedReturnBitfield2()}
     */
    public boolean orderRestatedReturnBitfield2OrderRestatedReturnBitfield2SecurityId() {
        return ((orderRestatedReturnBitfield2() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 2 Security Exchange
     *
     * @return bit 5 of {@link #orderRestatedReturnBitfield2()}
     */
    public boolean orderRestatedReturnBitfield2OrderRestatedReturnBitfield2SecurityExchange() {
        return ((orderRestatedReturnBitfield2() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 2 Capacity
     *
     * @return bit 6 of {@link #orderRestatedReturnBitfield2()}
     */
    public boolean orderRestatedReturnBitfield2OrderRestatedReturnBitfield2Capacity() {
        return ((orderRestatedReturnBitfield2() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 2 Contra Trader
     *
     * @return bit 7 of {@link #orderRestatedReturnBitfield2()}
     */
    public boolean orderRestatedReturnBitfield2OrderRestatedReturnBitfield2ContraTrader() {
        return ((orderRestatedReturnBitfield2() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRestatedReturnBitfield2() {
        return 39 + (hasOrderRestatedReturnBitfield1() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRestatedReturnBitfield3()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRestatedReturnBitfield3() {
        return numberOfReturnBitfields() >= 3L;
    }

    /**
     * BitSet OrderRestated byte 3.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRestatedReturnBitfield3()} says it is not on the wire
     */
    public byte orderRestatedReturnBitfield3() {
        if (!hasOrderRestatedReturnBitfield3()) {
            throw new IllegalStateException("Order Restated Return Bitfield 3 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRestatedReturnBitfield3());
    }

    /**
     * Order Restated Return Bitfield 3 Account
     *
     * @return bit 0 of {@link #orderRestatedReturnBitfield3()}
     */
    public boolean orderRestatedReturnBitfield3OrderRestatedReturnBitfield3Account() {
        return (orderRestatedReturnBitfield3() & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 3 Clearing Firm
     *
     * @return bit 1 of {@link #orderRestatedReturnBitfield3()}
     */
    public boolean orderRestatedReturnBitfield3OrderRestatedReturnBitfield3ClearingFirm() {
        return ((orderRestatedReturnBitfield3() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 3 Clearing Account
     *
     * @return bit 2 of {@link #orderRestatedReturnBitfield3()}
     */
    public boolean orderRestatedReturnBitfield3OrderRestatedReturnBitfield3ClearingAccount() {
        return ((orderRestatedReturnBitfield3() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 3 Display Indicator
     *
     * @return bit 3 of {@link #orderRestatedReturnBitfield3()}
     */
    public boolean orderRestatedReturnBitfield3OrderRestatedReturnBitfield3DisplayIndicator() {
        return ((orderRestatedReturnBitfield3() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 3 Max Floor
     *
     * @return bit 4 of {@link #orderRestatedReturnBitfield3()}
     */
    public boolean orderRestatedReturnBitfield3OrderRestatedReturnBitfield3MaxFloor() {
        return ((orderRestatedReturnBitfield3() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 3 Discretion Amount
     *
     * @return bit 5 of {@link #orderRestatedReturnBitfield3()}
     */
    public boolean orderRestatedReturnBitfield3OrderRestatedReturnBitfield3DiscretionAmount() {
        return ((orderRestatedReturnBitfield3() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 3 Order Qty
     *
     * @return bit 6 of {@link #orderRestatedReturnBitfield3()}
     */
    public boolean orderRestatedReturnBitfield3OrderRestatedReturnBitfield3OrderQty() {
        return ((orderRestatedReturnBitfield3() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 3 Prevent Match
     *
     * @return bit 7 of {@link #orderRestatedReturnBitfield3()}
     */
    public boolean orderRestatedReturnBitfield3OrderRestatedReturnBitfield3PreventMatch() {
        return ((orderRestatedReturnBitfield3() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRestatedReturnBitfield3() {
        return 39 + (hasOrderRestatedReturnBitfield1() ? 1 : 0) + (hasOrderRestatedReturnBitfield2() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRestatedReturnBitfield4()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRestatedReturnBitfield4() {
        return numberOfReturnBitfields() >= 4L;
    }

    /**
     * BitSet OrderRestated byte 4.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRestatedReturnBitfield4()} says it is not on the wire
     */
    public byte orderRestatedReturnBitfield4() {
        if (!hasOrderRestatedReturnBitfield4()) {
            throw new IllegalStateException("Order Restated Return Bitfield 4 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRestatedReturnBitfield4());
    }

    /**
     * Order Restated Return Bitfield 4 Maturity Date
     *
     * @return bit 0 of {@link #orderRestatedReturnBitfield4()}
     */
    public boolean orderRestatedReturnBitfield4OrderRestatedReturnBitfield4MaturityDate() {
        return (orderRestatedReturnBitfield4() & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 4 Strike Price
     *
     * @return bit 1 of {@link #orderRestatedReturnBitfield4()}
     */
    public boolean orderRestatedReturnBitfield4OrderRestatedReturnBitfield4StrikePrice() {
        return ((orderRestatedReturnBitfield4() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 4 Put Or Call
     *
     * @return bit 2 of {@link #orderRestatedReturnBitfield4()}
     */
    public boolean orderRestatedReturnBitfield4OrderRestatedReturnBitfield4PutOrCall() {
        return ((orderRestatedReturnBitfield4() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 4 Open Close
     *
     * @return bit 3 of {@link #orderRestatedReturnBitfield4()}
     */
    public boolean orderRestatedReturnBitfield4OrderRestatedReturnBitfield4OpenClose() {
        return ((orderRestatedReturnBitfield4() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 4 Cl Ord Id Batch
     *
     * @return bit 4 of {@link #orderRestatedReturnBitfield4()}
     */
    public boolean orderRestatedReturnBitfield4OrderRestatedReturnBitfield4ClOrdIdBatch() {
        return ((orderRestatedReturnBitfield4() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 4 Corrected Size
     *
     * @return bit 5 of {@link #orderRestatedReturnBitfield4()}
     */
    public boolean orderRestatedReturnBitfield4OrderRestatedReturnBitfield4CorrectedSize() {
        return ((orderRestatedReturnBitfield4() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 4 Party Id
     *
     * @return bit 6 of {@link #orderRestatedReturnBitfield4()}
     */
    public boolean orderRestatedReturnBitfield4OrderRestatedReturnBitfield4PartyId() {
        return ((orderRestatedReturnBitfield4() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 4 Access Fee
     *
     * @return bit 7 of {@link #orderRestatedReturnBitfield4()}
     */
    public boolean orderRestatedReturnBitfield4OrderRestatedReturnBitfield4AccessFee() {
        return ((orderRestatedReturnBitfield4() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRestatedReturnBitfield4() {
        return 39 + (hasOrderRestatedReturnBitfield1() ? 1 : 0) + (hasOrderRestatedReturnBitfield2() ? 1 : 0) + (hasOrderRestatedReturnBitfield3() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRestatedReturnBitfield5()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRestatedReturnBitfield5() {
        return numberOfReturnBitfields() >= 5L;
    }

    /**
     * BitSet OrderRestated byte 5.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRestatedReturnBitfield5()} says it is not on the wire
     */
    public byte orderRestatedReturnBitfield5() {
        if (!hasOrderRestatedReturnBitfield5()) {
            throw new IllegalStateException("Order Restated Return Bitfield 5 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRestatedReturnBitfield5());
    }

    /**
     * Order Restated Return Bitfield 5 Orig Cl Ord Id
     *
     * @return bit 0 of {@link #orderRestatedReturnBitfield5()}
     */
    public boolean orderRestatedReturnBitfield5OrderRestatedReturnBitfield5OrigClOrdId() {
        return (orderRestatedReturnBitfield5() & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 5 Leaves Qty
     *
     * @return bit 1 of {@link #orderRestatedReturnBitfield5()}
     */
    public boolean orderRestatedReturnBitfield5OrderRestatedReturnBitfield5LeavesQty() {
        return ((orderRestatedReturnBitfield5() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 5 Last Shares
     *
     * @return bit 2 of {@link #orderRestatedReturnBitfield5()}
     */
    public boolean orderRestatedReturnBitfield5OrderRestatedReturnBitfield5LastShares() {
        return ((orderRestatedReturnBitfield5() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 5 Last Px
     *
     * @return bit 3 of {@link #orderRestatedReturnBitfield5()}
     */
    public boolean orderRestatedReturnBitfield5OrderRestatedReturnBitfield5LastPx() {
        return ((orderRestatedReturnBitfield5() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 5 Display Price
     *
     * @return bit 4 of {@link #orderRestatedReturnBitfield5()}
     */
    public boolean orderRestatedReturnBitfield5OrderRestatedReturnBitfield5DisplayPrice() {
        return ((orderRestatedReturnBitfield5() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 5 Working Price
     *
     * @return bit 5 of {@link #orderRestatedReturnBitfield5()}
     */
    public boolean orderRestatedReturnBitfield5OrderRestatedReturnBitfield5WorkingPrice() {
        return ((orderRestatedReturnBitfield5() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 5 Base Liquidity Indicator
     *
     * @return bit 6 of {@link #orderRestatedReturnBitfield5()}
     */
    public boolean orderRestatedReturnBitfield5OrderRestatedReturnBitfield5BaseLiquidityIndicator() {
        return ((orderRestatedReturnBitfield5() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 5 Expire Time
     *
     * @return bit 7 of {@link #orderRestatedReturnBitfield5()}
     */
    public boolean orderRestatedReturnBitfield5OrderRestatedReturnBitfield5ExpireTime() {
        return ((orderRestatedReturnBitfield5() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRestatedReturnBitfield5() {
        return 39 + (hasOrderRestatedReturnBitfield1() ? 1 : 0) + (hasOrderRestatedReturnBitfield2() ? 1 : 0) + (hasOrderRestatedReturnBitfield3() ? 1 : 0) + (hasOrderRestatedReturnBitfield4() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRestatedReturnBitfield6()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRestatedReturnBitfield6() {
        return numberOfReturnBitfields() >= 6L;
    }

    /**
     * BitSet OrderRestated byte 6.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRestatedReturnBitfield6()} says it is not on the wire
     */
    public byte orderRestatedReturnBitfield6() {
        if (!hasOrderRestatedReturnBitfield6()) {
            throw new IllegalStateException("Order Restated Return Bitfield 6 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRestatedReturnBitfield6());
    }

    /**
     * Order Restated Return Bitfield 6 Secondary Order Id
     *
     * @return bit 0 of {@link #orderRestatedReturnBitfield6()}
     */
    public boolean orderRestatedReturnBitfield6OrderRestatedReturnBitfield6SecondaryOrderId() {
        return (orderRestatedReturnBitfield6() & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 6 Ccp
     *
     * @return bit 1 of {@link #orderRestatedReturnBitfield6()}
     */
    public boolean orderRestatedReturnBitfield6OrderRestatedReturnBitfield6Ccp() {
        return ((orderRestatedReturnBitfield6() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 6 Contra Capacity
     *
     * @return bit 2 of {@link #orderRestatedReturnBitfield6()}
     */
    public boolean orderRestatedReturnBitfield6OrderRestatedReturnBitfield6ContraCapacity() {
        return ((orderRestatedReturnBitfield6() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 6 Attributed Quote
     *
     * @return bit 3 of {@link #orderRestatedReturnBitfield6()}
     */
    public boolean orderRestatedReturnBitfield6OrderRestatedReturnBitfield6AttributedQuote() {
        return ((orderRestatedReturnBitfield6() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 6 Ext Exec Inst
     *
     * @return bit 4 of {@link #orderRestatedReturnBitfield6()}
     */
    public boolean orderRestatedReturnBitfield6OrderRestatedReturnBitfield6ExtExecInst() {
        return ((orderRestatedReturnBitfield6() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 6 Bulk Order Ids
     *
     * @return bit 5 of {@link #orderRestatedReturnBitfield6()}
     */
    public boolean orderRestatedReturnBitfield6OrderRestatedReturnBitfield6BulkOrderIds() {
        return ((orderRestatedReturnBitfield6() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 6 Bulk Reject Reasons
     *
     * @return bit 6 of {@link #orderRestatedReturnBitfield6()}
     */
    public boolean orderRestatedReturnBitfield6OrderRestatedReturnBitfield6BulkRejectReasons() {
        return ((orderRestatedReturnBitfield6() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 6 Party Role
     *
     * @return bit 7 of {@link #orderRestatedReturnBitfield6()}
     */
    public boolean orderRestatedReturnBitfield6OrderRestatedReturnBitfield6PartyRole() {
        return ((orderRestatedReturnBitfield6() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRestatedReturnBitfield6() {
        return 39 + (hasOrderRestatedReturnBitfield1() ? 1 : 0) + (hasOrderRestatedReturnBitfield2() ? 1 : 0) + (hasOrderRestatedReturnBitfield3() ? 1 : 0) + (hasOrderRestatedReturnBitfield4() ? 1 : 0) + (hasOrderRestatedReturnBitfield5() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRestatedReturnBitfield7()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRestatedReturnBitfield7() {
        return numberOfReturnBitfields() >= 7L;
    }

    /**
     * BitSet OrderRestated byte 7.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRestatedReturnBitfield7()} says it is not on the wire
     */
    public byte orderRestatedReturnBitfield7() {
        if (!hasOrderRestatedReturnBitfield7()) {
            throw new IllegalStateException("Order Restated Return Bitfield 7 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRestatedReturnBitfield7());
    }

    /**
     * Order Restated Return Bitfield 7 Sub Liquidity Indicator
     *
     * @return bit 0 of {@link #orderRestatedReturnBitfield7()}
     */
    public boolean orderRestatedReturnBitfield7OrderRestatedReturnBitfield7SubLiquidityIndicator() {
        return (orderRestatedReturnBitfield7() & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 7 Trade Report Type Return
     *
     * @return bit 1 of {@link #orderRestatedReturnBitfield7()}
     */
    public boolean orderRestatedReturnBitfield7OrderRestatedReturnBitfield7TradeReportTypeReturn() {
        return ((orderRestatedReturnBitfield7() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 7 Trade Publish Ind Return
     *
     * @return bit 2 of {@link #orderRestatedReturnBitfield7()}
     */
    public boolean orderRestatedReturnBitfield7OrderRestatedReturnBitfield7TradePublishIndReturn() {
        return ((orderRestatedReturnBitfield7() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 7 Text
     *
     * @return bit 3 of {@link #orderRestatedReturnBitfield7()}
     */
    public boolean orderRestatedReturnBitfield7OrderRestatedReturnBitfield7Text() {
        return ((orderRestatedReturnBitfield7() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 7 Bid
     *
     * @return bit 4 of {@link #orderRestatedReturnBitfield7()}
     */
    public boolean orderRestatedReturnBitfield7OrderRestatedReturnBitfield7Bid() {
        return ((orderRestatedReturnBitfield7() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 7 Offer
     *
     * @return bit 5 of {@link #orderRestatedReturnBitfield7()}
     */
    public boolean orderRestatedReturnBitfield7OrderRestatedReturnBitfield7Offer() {
        return ((orderRestatedReturnBitfield7() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 7 Large Size
     *
     * @return bit 6 of {@link #orderRestatedReturnBitfield7()}
     */
    public boolean orderRestatedReturnBitfield7OrderRestatedReturnBitfield7LargeSize() {
        return ((orderRestatedReturnBitfield7() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 7 Last Mkt
     *
     * @return bit 7 of {@link #orderRestatedReturnBitfield7()}
     */
    public boolean orderRestatedReturnBitfield7OrderRestatedReturnBitfield7LastMkt() {
        return ((orderRestatedReturnBitfield7() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRestatedReturnBitfield7() {
        return 39 + (hasOrderRestatedReturnBitfield1() ? 1 : 0) + (hasOrderRestatedReturnBitfield2() ? 1 : 0) + (hasOrderRestatedReturnBitfield3() ? 1 : 0) + (hasOrderRestatedReturnBitfield4() ? 1 : 0) + (hasOrderRestatedReturnBitfield5() ? 1 : 0) + (hasOrderRestatedReturnBitfield6() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRestatedReturnBitfield8()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRestatedReturnBitfield8() {
        return numberOfReturnBitfields() >= 8L;
    }

    /**
     * BitSet OrderRestated byte 8.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRestatedReturnBitfield8()} says it is not on the wire
     */
    public byte orderRestatedReturnBitfield8() {
        if (!hasOrderRestatedReturnBitfield8()) {
            throw new IllegalStateException("Order Restated Return Bitfield 8 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRestatedReturnBitfield8());
    }

    /**
     * Order Restated Return Bitfield 8 Fee Code
     *
     * @return bit 0 of {@link #orderRestatedReturnBitfield8()}
     */
    public boolean orderRestatedReturnBitfield8OrderRestatedReturnBitfield8FeeCode() {
        return (orderRestatedReturnBitfield8() & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 8 Echo Text
     *
     * @return bit 1 of {@link #orderRestatedReturnBitfield8()}
     */
    public boolean orderRestatedReturnBitfield8OrderRestatedReturnBitfield8EchoText() {
        return ((orderRestatedReturnBitfield8() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 8 Stop Px
     *
     * @return bit 2 of {@link #orderRestatedReturnBitfield8()}
     */
    public boolean orderRestatedReturnBitfield8OrderRestatedReturnBitfield8StopPx() {
        return ((orderRestatedReturnBitfield8() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 8 Routing Inst
     *
     * @return bit 3 of {@link #orderRestatedReturnBitfield8()}
     */
    public boolean orderRestatedReturnBitfield8OrderRestatedReturnBitfield8RoutingInst() {
        return ((orderRestatedReturnBitfield8() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 8 Rout Strategy
     *
     * @return bit 4 of {@link #orderRestatedReturnBitfield8()}
     */
    public boolean orderRestatedReturnBitfield8OrderRestatedReturnBitfield8RoutStrategy() {
        return ((orderRestatedReturnBitfield8() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 8 Route Delivery Method
     *
     * @return bit 5 of {@link #orderRestatedReturnBitfield8()}
     */
    public boolean orderRestatedReturnBitfield8OrderRestatedReturnBitfield8RouteDeliveryMethod() {
        return ((orderRestatedReturnBitfield8() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 8 Ex Destination
     *
     * @return bit 6 of {@link #orderRestatedReturnBitfield8()}
     */
    public boolean orderRestatedReturnBitfield8OrderRestatedReturnBitfield8ExDestination() {
        return ((orderRestatedReturnBitfield8() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 8 Trade Report Ref Id
     *
     * @return bit 7 of {@link #orderRestatedReturnBitfield8()}
     */
    public boolean orderRestatedReturnBitfield8OrderRestatedReturnBitfield8TradeReportRefId() {
        return ((orderRestatedReturnBitfield8() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRestatedReturnBitfield8() {
        return 39 + (hasOrderRestatedReturnBitfield1() ? 1 : 0) + (hasOrderRestatedReturnBitfield2() ? 1 : 0) + (hasOrderRestatedReturnBitfield3() ? 1 : 0) + (hasOrderRestatedReturnBitfield4() ? 1 : 0) + (hasOrderRestatedReturnBitfield5() ? 1 : 0) + (hasOrderRestatedReturnBitfield6() ? 1 : 0) + (hasOrderRestatedReturnBitfield7() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRestatedReturnBitfield9()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRestatedReturnBitfield9() {
        return numberOfReturnBitfields() >= 9L;
    }

    /**
     * BitSet OrderRestated byte 9.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRestatedReturnBitfield9()} says it is not on the wire
     */
    public byte orderRestatedReturnBitfield9() {
        if (!hasOrderRestatedReturnBitfield9()) {
            throw new IllegalStateException("Order Restated Return Bitfield 9 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRestatedReturnBitfield9());
    }

    /**
     * Order Restated Return Bitfield 9 Marketing Fee Code
     *
     * @return bit 0 of {@link #orderRestatedReturnBitfield9()}
     */
    public boolean orderRestatedReturnBitfield9OrderRestatedReturnBitfield9MarketingFeeCode() {
        return (orderRestatedReturnBitfield9() & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 9 Target Party Id
     *
     * @return bit 1 of {@link #orderRestatedReturnBitfield9()}
     */
    public boolean orderRestatedReturnBitfield9OrderRestatedReturnBitfield9TargetPartyId() {
        return ((orderRestatedReturnBitfield9() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 9 Auction Id
     *
     * @return bit 2 of {@link #orderRestatedReturnBitfield9()}
     */
    public boolean orderRestatedReturnBitfield9OrderRestatedReturnBitfield9AuctionId() {
        return ((orderRestatedReturnBitfield9() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 9 Order Category
     *
     * @return bit 3 of {@link #orderRestatedReturnBitfield9()}
     */
    public boolean orderRestatedReturnBitfield9OrderRestatedReturnBitfield9OrderCategory() {
        return ((orderRestatedReturnBitfield9() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 9 Liquidity Provision
     *
     * @return bit 4 of {@link #orderRestatedReturnBitfield9()}
     */
    public boolean orderRestatedReturnBitfield9OrderRestatedReturnBitfield9LiquidityProvision() {
        return ((orderRestatedReturnBitfield9() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 9 Cmta Number
     *
     * @return bit 5 of {@link #orderRestatedReturnBitfield9()}
     */
    public boolean orderRestatedReturnBitfield9OrderRestatedReturnBitfield9CmtaNumber() {
        return ((orderRestatedReturnBitfield9() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 9 Cross Type
     *
     * @return bit 6 of {@link #orderRestatedReturnBitfield9()}
     */
    public boolean orderRestatedReturnBitfield9OrderRestatedReturnBitfield9CrossType() {
        return ((orderRestatedReturnBitfield9() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 9 Cross Prioritization
     *
     * @return bit 7 of {@link #orderRestatedReturnBitfield9()}
     */
    public boolean orderRestatedReturnBitfield9OrderRestatedReturnBitfield9CrossPrioritization() {
        return ((orderRestatedReturnBitfield9() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRestatedReturnBitfield9() {
        return 39 + (hasOrderRestatedReturnBitfield1() ? 1 : 0) + (hasOrderRestatedReturnBitfield2() ? 1 : 0) + (hasOrderRestatedReturnBitfield3() ? 1 : 0) + (hasOrderRestatedReturnBitfield4() ? 1 : 0) + (hasOrderRestatedReturnBitfield5() ? 1 : 0) + (hasOrderRestatedReturnBitfield6() ? 1 : 0) + (hasOrderRestatedReturnBitfield7() ? 1 : 0) + (hasOrderRestatedReturnBitfield8() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRestatedReturnBitfield10()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRestatedReturnBitfield10() {
        return numberOfReturnBitfields() >= 10L;
    }

    /**
     * BitSet OrderRestated byte 10.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRestatedReturnBitfield10()} says it is not on the wire
     */
    public byte orderRestatedReturnBitfield10() {
        if (!hasOrderRestatedReturnBitfield10()) {
            throw new IllegalStateException("Order Restated Return Bitfield 10 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRestatedReturnBitfield10());
    }

    /**
     * Order Restated Return Bitfield 10 Cross Id
     *
     * @return bit 0 of {@link #orderRestatedReturnBitfield10()}
     */
    public boolean orderRestatedReturnBitfield10OrderRestatedReturnBitfield10CrossId() {
        return (orderRestatedReturnBitfield10() & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 10 Alloc Qty
     *
     * @return bit 1 of {@link #orderRestatedReturnBitfield10()}
     */
    public boolean orderRestatedReturnBitfield10OrderRestatedReturnBitfield10AllocQty() {
        return ((orderRestatedReturnBitfield10() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 10 Give Up Firm Id
     *
     * @return bit 2 of {@link #orderRestatedReturnBitfield10()}
     */
    public boolean orderRestatedReturnBitfield10OrderRestatedReturnBitfield10GiveUpFirmId() {
        return ((orderRestatedReturnBitfield10() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 10 Routing Firm Id
     *
     * @return bit 3 of {@link #orderRestatedReturnBitfield10()}
     */
    public boolean orderRestatedReturnBitfield10OrderRestatedReturnBitfield10RoutingFirmId() {
        return ((orderRestatedReturnBitfield10() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 10 Waiver Type
     *
     * @return bit 4 of {@link #orderRestatedReturnBitfield10()}
     */
    public boolean orderRestatedReturnBitfield10OrderRestatedReturnBitfield10WaiverType() {
        return ((orderRestatedReturnBitfield10() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 10 Cross Exclusion Indicator
     *
     * @return bit 5 of {@link #orderRestatedReturnBitfield10()}
     */
    public boolean orderRestatedReturnBitfield10OrderRestatedReturnBitfield10CrossExclusionIndicator() {
        return ((orderRestatedReturnBitfield10() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 10 Price Formation
     *
     * @return bit 6 of {@link #orderRestatedReturnBitfield10()}
     */
    public boolean orderRestatedReturnBitfield10OrderRestatedReturnBitfield10PriceFormation() {
        return ((orderRestatedReturnBitfield10() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 10 Client Qualified Role
     *
     * @return bit 7 of {@link #orderRestatedReturnBitfield10()}
     */
    public boolean orderRestatedReturnBitfield10OrderRestatedReturnBitfield10ClientQualifiedRole() {
        return ((orderRestatedReturnBitfield10() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRestatedReturnBitfield10() {
        return 39 + (hasOrderRestatedReturnBitfield1() ? 1 : 0) + (hasOrderRestatedReturnBitfield2() ? 1 : 0) + (hasOrderRestatedReturnBitfield3() ? 1 : 0) + (hasOrderRestatedReturnBitfield4() ? 1 : 0) + (hasOrderRestatedReturnBitfield5() ? 1 : 0) + (hasOrderRestatedReturnBitfield6() ? 1 : 0) + (hasOrderRestatedReturnBitfield7() ? 1 : 0) + (hasOrderRestatedReturnBitfield8() ? 1 : 0) + (hasOrderRestatedReturnBitfield9() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRestatedReturnBitfield11()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRestatedReturnBitfield11() {
        return numberOfReturnBitfields() >= 11L;
    }

    /**
     * BitSet OrderRestated byte 11.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRestatedReturnBitfield11()} says it is not on the wire
     */
    public byte orderRestatedReturnBitfield11() {
        if (!hasOrderRestatedReturnBitfield11()) {
            throw new IllegalStateException("Order Restated Return Bitfield 11 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRestatedReturnBitfield11());
    }

    /**
     * Order Restated Return Bitfield 11 Client Id
     *
     * @return bit 0 of {@link #orderRestatedReturnBitfield11()}
     */
    public boolean orderRestatedReturnBitfield11OrderRestatedReturnBitfield11ClientId() {
        return (orderRestatedReturnBitfield11() & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 11 Investor Id
     *
     * @return bit 1 of {@link #orderRestatedReturnBitfield11()}
     */
    public boolean orderRestatedReturnBitfield11OrderRestatedReturnBitfield11InvestorId() {
        return ((orderRestatedReturnBitfield11() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 11 Executor Id
     *
     * @return bit 2 of {@link #orderRestatedReturnBitfield11()}
     */
    public boolean orderRestatedReturnBitfield11OrderRestatedReturnBitfield11ExecutorId() {
        return ((orderRestatedReturnBitfield11() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 11 Order Origination
     *
     * @return bit 3 of {@link #orderRestatedReturnBitfield11()}
     */
    public boolean orderRestatedReturnBitfield11OrderRestatedReturnBitfield11OrderOrigination() {
        return ((orderRestatedReturnBitfield11() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 11 Algo
     *
     * @return bit 4 of {@link #orderRestatedReturnBitfield11()}
     */
    public boolean orderRestatedReturnBitfield11OrderRestatedReturnBitfield11Algo() {
        return ((orderRestatedReturnBitfield11() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 11 Deferral Reason
     *
     * @return bit 5 of {@link #orderRestatedReturnBitfield11()}
     */
    public boolean orderRestatedReturnBitfield11OrderRestatedReturnBitfield11DeferralReason() {
        return ((orderRestatedReturnBitfield11() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 11 Investor Qualified Role
     *
     * @return bit 6 of {@link #orderRestatedReturnBitfield11()}
     */
    public boolean orderRestatedReturnBitfield11OrderRestatedReturnBitfield11InvestorQualifiedRole() {
        return ((orderRestatedReturnBitfield11() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 11 Executor Qualified Role
     *
     * @return bit 7 of {@link #orderRestatedReturnBitfield11()}
     */
    public boolean orderRestatedReturnBitfield11OrderRestatedReturnBitfield11ExecutorQualifiedRole() {
        return ((orderRestatedReturnBitfield11() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRestatedReturnBitfield11() {
        return 39 + (hasOrderRestatedReturnBitfield1() ? 1 : 0) + (hasOrderRestatedReturnBitfield2() ? 1 : 0) + (hasOrderRestatedReturnBitfield3() ? 1 : 0) + (hasOrderRestatedReturnBitfield4() ? 1 : 0) + (hasOrderRestatedReturnBitfield5() ? 1 : 0) + (hasOrderRestatedReturnBitfield6() ? 1 : 0) + (hasOrderRestatedReturnBitfield7() ? 1 : 0) + (hasOrderRestatedReturnBitfield8() ? 1 : 0) + (hasOrderRestatedReturnBitfield9() ? 1 : 0) + (hasOrderRestatedReturnBitfield10() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRestatedReturnBitfield12()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRestatedReturnBitfield12() {
        return numberOfReturnBitfields() >= 12L;
    }

    /**
     * BitSet OrderRestated byte 12.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRestatedReturnBitfield12()} says it is not on the wire
     */
    public byte orderRestatedReturnBitfield12() {
        if (!hasOrderRestatedReturnBitfield12()) {
            throw new IllegalStateException("Order Restated Return Bitfield 12 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRestatedReturnBitfield12());
    }

    /**
     * Order Restated Return Bitfield 12 Cti Code
     *
     * @return bit 0 of {@link #orderRestatedReturnBitfield12()}
     */
    public boolean orderRestatedReturnBitfield12OrderRestatedReturnBitfield12CtiCode() {
        return (orderRestatedReturnBitfield12() & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 12 Manual Order Indicator
     *
     * @return bit 1 of {@link #orderRestatedReturnBitfield12()}
     */
    public boolean orderRestatedReturnBitfield12OrderRestatedReturnBitfield12ManualOrderIndicator() {
        return ((orderRestatedReturnBitfield12() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 12 Operator Id
     *
     * @return bit 2 of {@link #orderRestatedReturnBitfield12()}
     */
    public boolean orderRestatedReturnBitfield12OrderRestatedReturnBitfield12OperatorId() {
        return ((orderRestatedReturnBitfield12() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 12 Trade Date
     *
     * @return bit 3 of {@link #orderRestatedReturnBitfield12()}
     */
    public boolean orderRestatedReturnBitfield12OrderRestatedReturnBitfield12TradeDate() {
        return ((orderRestatedReturnBitfield12() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 12 Clearing Price
     *
     * @return bit 4 of {@link #orderRestatedReturnBitfield12()}
     */
    public boolean orderRestatedReturnBitfield12OrderRestatedReturnBitfield12ClearingPrice() {
        return ((orderRestatedReturnBitfield12() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 12 Clearing Size
     *
     * @return bit 5 of {@link #orderRestatedReturnBitfield12()}
     */
    public boolean orderRestatedReturnBitfield12OrderRestatedReturnBitfield12ClearingSize() {
        return ((orderRestatedReturnBitfield12() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 12 Clearing Symbol
     *
     * @return bit 6 of {@link #orderRestatedReturnBitfield12()}
     */
    public boolean orderRestatedReturnBitfield12OrderRestatedReturnBitfield12ClearingSymbol() {
        return ((orderRestatedReturnBitfield12() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 12 Clearing Optional Data
     *
     * @return bit 7 of {@link #orderRestatedReturnBitfield12()}
     */
    public boolean orderRestatedReturnBitfield12OrderRestatedReturnBitfield12ClearingOptionalData() {
        return ((orderRestatedReturnBitfield12() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRestatedReturnBitfield12() {
        return 39 + (hasOrderRestatedReturnBitfield1() ? 1 : 0) + (hasOrderRestatedReturnBitfield2() ? 1 : 0) + (hasOrderRestatedReturnBitfield3() ? 1 : 0) + (hasOrderRestatedReturnBitfield4() ? 1 : 0) + (hasOrderRestatedReturnBitfield5() ? 1 : 0) + (hasOrderRestatedReturnBitfield6() ? 1 : 0) + (hasOrderRestatedReturnBitfield7() ? 1 : 0) + (hasOrderRestatedReturnBitfield8() ? 1 : 0) + (hasOrderRestatedReturnBitfield9() ? 1 : 0) + (hasOrderRestatedReturnBitfield10() ? 1 : 0) + (hasOrderRestatedReturnBitfield11() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRestatedReturnBitfield13()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRestatedReturnBitfield13() {
        return numberOfReturnBitfields() >= 13L;
    }

    /**
     * BitSet OrderRestated byte 13.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRestatedReturnBitfield13()} says it is not on the wire
     */
    public byte orderRestatedReturnBitfield13() {
        if (!hasOrderRestatedReturnBitfield13()) {
            throw new IllegalStateException("Order Restated Return Bitfield 13 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRestatedReturnBitfield13());
    }

    /**
     * Order Restated Return Bitfield 13 Cum Qty
     *
     * @return bit 0 of {@link #orderRestatedReturnBitfield13()}
     */
    public boolean orderRestatedReturnBitfield13OrderRestatedReturnBitfield13CumQty() {
        return (orderRestatedReturnBitfield13() & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 13 Day Order Qty
     *
     * @return bit 1 of {@link #orderRestatedReturnBitfield13()}
     */
    public boolean orderRestatedReturnBitfield13OrderRestatedReturnBitfield13DayOrderQty() {
        return ((orderRestatedReturnBitfield13() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 13 Day Cum Qty
     *
     * @return bit 2 of {@link #orderRestatedReturnBitfield13()}
     */
    public boolean orderRestatedReturnBitfield13OrderRestatedReturnBitfield13DayCumQty() {
        return ((orderRestatedReturnBitfield13() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 13 Avg Px
     *
     * @return bit 3 of {@link #orderRestatedReturnBitfield13()}
     */
    public boolean orderRestatedReturnBitfield13OrderRestatedReturnBitfield13AvgPx() {
        return ((orderRestatedReturnBitfield13() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 13 Day Avg Px
     *
     * @return bit 4 of {@link #orderRestatedReturnBitfield13()}
     */
    public boolean orderRestatedReturnBitfield13OrderRestatedReturnBitfield13DayAvgPx() {
        return ((orderRestatedReturnBitfield13() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 13 Pending Status
     *
     * @return bit 5 of {@link #orderRestatedReturnBitfield13()}
     */
    public boolean orderRestatedReturnBitfield13OrderRestatedReturnBitfield13PendingStatus() {
        return ((orderRestatedReturnBitfield13() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 13 Drill Thru Protection
     *
     * @return bit 6 of {@link #orderRestatedReturnBitfield13()}
     */
    public boolean orderRestatedReturnBitfield13OrderRestatedReturnBitfield13DrillThruProtection() {
        return ((orderRestatedReturnBitfield13() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 13 Multileg Reporting Type
     *
     * @return bit 7 of {@link #orderRestatedReturnBitfield13()}
     */
    public boolean orderRestatedReturnBitfield13OrderRestatedReturnBitfield13MultilegReportingType() {
        return ((orderRestatedReturnBitfield13() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRestatedReturnBitfield13() {
        return 39 + (hasOrderRestatedReturnBitfield1() ? 1 : 0) + (hasOrderRestatedReturnBitfield2() ? 1 : 0) + (hasOrderRestatedReturnBitfield3() ? 1 : 0) + (hasOrderRestatedReturnBitfield4() ? 1 : 0) + (hasOrderRestatedReturnBitfield5() ? 1 : 0) + (hasOrderRestatedReturnBitfield6() ? 1 : 0) + (hasOrderRestatedReturnBitfield7() ? 1 : 0) + (hasOrderRestatedReturnBitfield8() ? 1 : 0) + (hasOrderRestatedReturnBitfield9() ? 1 : 0) + (hasOrderRestatedReturnBitfield10() ? 1 : 0) + (hasOrderRestatedReturnBitfield11() ? 1 : 0) + (hasOrderRestatedReturnBitfield12() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRestatedReturnBitfield14()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRestatedReturnBitfield14() {
        return numberOfReturnBitfields() >= 14L;
    }

    /**
     * BitSet OrderRestated byte 14.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRestatedReturnBitfield14()} says it is not on the wire
     */
    public byte orderRestatedReturnBitfield14() {
        if (!hasOrderRestatedReturnBitfield14()) {
            throw new IllegalStateException("Order Restated Return Bitfield 14 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRestatedReturnBitfield14());
    }

    /**
     * Order Restated Return Bitfield 14 Leg Cfi Code
     *
     * @return bit 0 of {@link #orderRestatedReturnBitfield14()}
     */
    public boolean orderRestatedReturnBitfield14OrderRestatedReturnBitfield14LegCfiCode() {
        return (orderRestatedReturnBitfield14() & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 14 Leg Maturity Date
     *
     * @return bit 1 of {@link #orderRestatedReturnBitfield14()}
     */
    public boolean orderRestatedReturnBitfield14OrderRestatedReturnBitfield14LegMaturityDate() {
        return ((orderRestatedReturnBitfield14() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 14 Leg Strike Price
     *
     * @return bit 2 of {@link #orderRestatedReturnBitfield14()}
     */
    public boolean orderRestatedReturnBitfield14OrderRestatedReturnBitfield14LegStrikePrice() {
        return ((orderRestatedReturnBitfield14() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 14 Room Id
     *
     * @return bit 3 of {@link #orderRestatedReturnBitfield14()}
     */
    public boolean orderRestatedReturnBitfield14OrderRestatedReturnBitfield14RoomId() {
        return ((orderRestatedReturnBitfield14() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 14 Secondary Exec Id
     *
     * @return bit 4 of {@link #orderRestatedReturnBitfield14()}
     */
    public boolean orderRestatedReturnBitfield14OrderRestatedReturnBitfield14SecondaryExecId() {
        return ((orderRestatedReturnBitfield14() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 14 User Request Id
     *
     * @return bit 5 of {@link #orderRestatedReturnBitfield14()}
     */
    public boolean orderRestatedReturnBitfield14OrderRestatedReturnBitfield14UserRequestId() {
        return ((orderRestatedReturnBitfield14() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 14 Sis Username
     *
     * @return bit 6 of {@link #orderRestatedReturnBitfield14()}
     */
    public boolean orderRestatedReturnBitfield14OrderRestatedReturnBitfield14SisUsername() {
        return ((orderRestatedReturnBitfield14() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 14 User Status
     *
     * @return bit 7 of {@link #orderRestatedReturnBitfield14()}
     */
    public boolean orderRestatedReturnBitfield14OrderRestatedReturnBitfield14UserStatus() {
        return ((orderRestatedReturnBitfield14() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRestatedReturnBitfield14() {
        return 39 + (hasOrderRestatedReturnBitfield1() ? 1 : 0) + (hasOrderRestatedReturnBitfield2() ? 1 : 0) + (hasOrderRestatedReturnBitfield3() ? 1 : 0) + (hasOrderRestatedReturnBitfield4() ? 1 : 0) + (hasOrderRestatedReturnBitfield5() ? 1 : 0) + (hasOrderRestatedReturnBitfield6() ? 1 : 0) + (hasOrderRestatedReturnBitfield7() ? 1 : 0) + (hasOrderRestatedReturnBitfield8() ? 1 : 0) + (hasOrderRestatedReturnBitfield9() ? 1 : 0) + (hasOrderRestatedReturnBitfield10() ? 1 : 0) + (hasOrderRestatedReturnBitfield11() ? 1 : 0) + (hasOrderRestatedReturnBitfield12() ? 1 : 0) + (hasOrderRestatedReturnBitfield13() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRestatedReturnBitfield15()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRestatedReturnBitfield15() {
        return numberOfReturnBitfields() >= 15L;
    }

    /**
     * BitSet OrderRestated byte 15.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRestatedReturnBitfield15()} says it is not on the wire
     */
    public byte orderRestatedReturnBitfield15() {
        if (!hasOrderRestatedReturnBitfield15()) {
            throw new IllegalStateException("Order Restated Return Bitfield 15 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRestatedReturnBitfield15());
    }

    /**
     * Order Restated Return Bitfield 15 Trade Reporting Indicator
     *
     * @return bit 0 of {@link #orderRestatedReturnBitfield15()}
     */
    public boolean orderRestatedReturnBitfield15OrderRestatedReturnBitfield15TradeReportingIndicator() {
        return (orderRestatedReturnBitfield15() & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 15 Equity Party Id
     *
     * @return bit 1 of {@link #orderRestatedReturnBitfield15()}
     */
    public boolean orderRestatedReturnBitfield15OrderRestatedReturnBitfield15EquityPartyId() {
        return ((orderRestatedReturnBitfield15() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 15 Equity Nbbo Protect
     *
     * @return bit 2 of {@link #orderRestatedReturnBitfield15()}
     */
    public boolean orderRestatedReturnBitfield15OrderRestatedReturnBitfield15EquityNbboProtect() {
        return ((orderRestatedReturnBitfield15() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 15 Mass Cancel Id
     *
     * @return bit 3 of {@link #orderRestatedReturnBitfield15()}
     */
    public boolean orderRestatedReturnBitfield15OrderRestatedReturnBitfield15MassCancelId() {
        return ((orderRestatedReturnBitfield15() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 15 Trade Publish Ind
     *
     * @return bit 4 of {@link #orderRestatedReturnBitfield15()}
     */
    public boolean orderRestatedReturnBitfield15OrderRestatedReturnBitfield15TradePublishInd() {
        return ((orderRestatedReturnBitfield15() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 15 Report Time
     *
     * @return bit 5 of {@link #orderRestatedReturnBitfield15()}
     */
    public boolean orderRestatedReturnBitfield15OrderRestatedReturnBitfield15ReportTime() {
        return ((orderRestatedReturnBitfield15() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 15 Leg Symbol Sfx
     *
     * @return bit 6 of {@link #orderRestatedReturnBitfield15()}
     */
    public boolean orderRestatedReturnBitfield15OrderRestatedReturnBitfield15LegSymbolSfx() {
        return ((orderRestatedReturnBitfield15() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 15 Client Id Attr
     *
     * @return bit 7 of {@link #orderRestatedReturnBitfield15()}
     */
    public boolean orderRestatedReturnBitfield15OrderRestatedReturnBitfield15ClientIdAttr() {
        return ((orderRestatedReturnBitfield15() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRestatedReturnBitfield15() {
        return 39 + (hasOrderRestatedReturnBitfield1() ? 1 : 0) + (hasOrderRestatedReturnBitfield2() ? 1 : 0) + (hasOrderRestatedReturnBitfield3() ? 1 : 0) + (hasOrderRestatedReturnBitfield4() ? 1 : 0) + (hasOrderRestatedReturnBitfield5() ? 1 : 0) + (hasOrderRestatedReturnBitfield6() ? 1 : 0) + (hasOrderRestatedReturnBitfield7() ? 1 : 0) + (hasOrderRestatedReturnBitfield8() ? 1 : 0) + (hasOrderRestatedReturnBitfield9() ? 1 : 0) + (hasOrderRestatedReturnBitfield10() ? 1 : 0) + (hasOrderRestatedReturnBitfield11() ? 1 : 0) + (hasOrderRestatedReturnBitfield12() ? 1 : 0) + (hasOrderRestatedReturnBitfield13() ? 1 : 0) + (hasOrderRestatedReturnBitfield14() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRestatedReturnBitfield16()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRestatedReturnBitfield16() {
        return numberOfReturnBitfields() >= 16L;
    }

    /**
     * BitSet OrderRestated byte 16.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRestatedReturnBitfield16()} says it is not on the wire
     */
    public byte orderRestatedReturnBitfield16() {
        if (!hasOrderRestatedReturnBitfield16()) {
            throw new IllegalStateException("Order Restated Return Bitfield 16 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRestatedReturnBitfield16());
    }

    /**
     * Order Restated Return Bitfield 16 Frequent Trader Id
     *
     * @return bit 0 of {@link #orderRestatedReturnBitfield16()}
     */
    public boolean orderRestatedReturnBitfield16OrderRestatedReturnBitfield16FrequentTraderId() {
        return (orderRestatedReturnBitfield16() & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 16 Session Eligibility
     *
     * @return bit 1 of {@link #orderRestatedReturnBitfield16()}
     */
    public boolean orderRestatedReturnBitfield16OrderRestatedReturnBitfield16SessionEligibility() {
        return ((orderRestatedReturnBitfield16() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 16 Combo Order
     *
     * @return bit 2 of {@link #orderRestatedReturnBitfield16()}
     */
    public boolean orderRestatedReturnBitfield16OrderRestatedReturnBitfield16ComboOrder() {
        return ((orderRestatedReturnBitfield16() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 16 Compression
     *
     * @return bit 3 of {@link #orderRestatedReturnBitfield16()}
     */
    public boolean orderRestatedReturnBitfield16OrderRestatedReturnBitfield16Compression() {
        return ((orderRestatedReturnBitfield16() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 16 Floor Destination
     *
     * @return bit 4 of {@link #orderRestatedReturnBitfield16()}
     */
    public boolean orderRestatedReturnBitfield16OrderRestatedReturnBitfield16FloorDestination() {
        return ((orderRestatedReturnBitfield16() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 16 Floor Routing Inst
     *
     * @return bit 5 of {@link #orderRestatedReturnBitfield16()}
     */
    public boolean orderRestatedReturnBitfield16OrderRestatedReturnBitfield16FloorRoutingInst() {
        return ((orderRestatedReturnBitfield16() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 16 Multi Class Sprd
     *
     * @return bit 6 of {@link #orderRestatedReturnBitfield16()}
     */
    public boolean orderRestatedReturnBitfield16OrderRestatedReturnBitfield16MultiClassSprd() {
        return ((orderRestatedReturnBitfield16() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 16 Order Origin
     *
     * @return bit 7 of {@link #orderRestatedReturnBitfield16()}
     */
    public boolean orderRestatedReturnBitfield16OrderRestatedReturnBitfield16OrderOrigin() {
        return ((orderRestatedReturnBitfield16() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRestatedReturnBitfield16() {
        return 39 + (hasOrderRestatedReturnBitfield1() ? 1 : 0) + (hasOrderRestatedReturnBitfield2() ? 1 : 0) + (hasOrderRestatedReturnBitfield3() ? 1 : 0) + (hasOrderRestatedReturnBitfield4() ? 1 : 0) + (hasOrderRestatedReturnBitfield5() ? 1 : 0) + (hasOrderRestatedReturnBitfield6() ? 1 : 0) + (hasOrderRestatedReturnBitfield7() ? 1 : 0) + (hasOrderRestatedReturnBitfield8() ? 1 : 0) + (hasOrderRestatedReturnBitfield9() ? 1 : 0) + (hasOrderRestatedReturnBitfield10() ? 1 : 0) + (hasOrderRestatedReturnBitfield11() ? 1 : 0) + (hasOrderRestatedReturnBitfield12() ? 1 : 0) + (hasOrderRestatedReturnBitfield13() ? 1 : 0) + (hasOrderRestatedReturnBitfield14() ? 1 : 0) + (hasOrderRestatedReturnBitfield15() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRestatedReturnBitfield17()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRestatedReturnBitfield17() {
        return numberOfReturnBitfields() >= 17L;
    }

    /**
     * BitSet OrderRestated byte 17.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRestatedReturnBitfield17()} says it is not on the wire
     */
    public byte orderRestatedReturnBitfield17() {
        if (!hasOrderRestatedReturnBitfield17()) {
            throw new IllegalStateException("Order Restated Return Bitfield 17 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRestatedReturnBitfield17());
    }

    /**
     * Order Restated Return Bitfield 17 Price Type
     *
     * @return bit 0 of {@link #orderRestatedReturnBitfield17()}
     */
    public boolean orderRestatedReturnBitfield17OrderRestatedReturnBitfield17PriceType() {
        return (orderRestatedReturnBitfield17() & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 17 Strategy Id
     *
     * @return bit 1 of {@link #orderRestatedReturnBitfield17()}
     */
    public boolean orderRestatedReturnBitfield17OrderRestatedReturnBitfield17StrategyId() {
        return ((orderRestatedReturnBitfield17() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 17 Trading Session Id
     *
     * @return bit 2 of {@link #orderRestatedReturnBitfield17()}
     */
    public boolean orderRestatedReturnBitfield17OrderRestatedReturnBitfield17TradingSessionId() {
        return ((orderRestatedReturnBitfield17() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 17 Trade Through Alert Type
     *
     * @return bit 3 of {@link #orderRestatedReturnBitfield17()}
     */
    public boolean orderRestatedReturnBitfield17OrderRestatedReturnBitfield17TradeThroughAlertType() {
        return ((orderRestatedReturnBitfield17() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 17 Sender Location Id
     *
     * @return bit 4 of {@link #orderRestatedReturnBitfield17()}
     */
    public boolean orderRestatedReturnBitfield17OrderRestatedReturnBitfield17SenderLocationId() {
        return ((orderRestatedReturnBitfield17() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 17 Floor Trader Acronym
     *
     * @return bit 5 of {@link #orderRestatedReturnBitfield17()}
     */
    public boolean orderRestatedReturnBitfield17OrderRestatedReturnBitfield17FloorTraderAcronym() {
        return ((orderRestatedReturnBitfield17() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 17 Exec Leg Cfi Code
     *
     * @return bit 6 of {@link #orderRestatedReturnBitfield17()}
     */
    public boolean orderRestatedReturnBitfield17OrderRestatedReturnBitfield17ExecLegCfiCode() {
        return ((orderRestatedReturnBitfield17() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 17 Cust Order Handling Inst
     *
     * @return bit 7 of {@link #orderRestatedReturnBitfield17()}
     */
    public boolean orderRestatedReturnBitfield17OrderRestatedReturnBitfield17CustOrderHandlingInst() {
        return ((orderRestatedReturnBitfield17() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRestatedReturnBitfield17() {
        return 39 + (hasOrderRestatedReturnBitfield1() ? 1 : 0) + (hasOrderRestatedReturnBitfield2() ? 1 : 0) + (hasOrderRestatedReturnBitfield3() ? 1 : 0) + (hasOrderRestatedReturnBitfield4() ? 1 : 0) + (hasOrderRestatedReturnBitfield5() ? 1 : 0) + (hasOrderRestatedReturnBitfield6() ? 1 : 0) + (hasOrderRestatedReturnBitfield7() ? 1 : 0) + (hasOrderRestatedReturnBitfield8() ? 1 : 0) + (hasOrderRestatedReturnBitfield9() ? 1 : 0) + (hasOrderRestatedReturnBitfield10() ? 1 : 0) + (hasOrderRestatedReturnBitfield11() ? 1 : 0) + (hasOrderRestatedReturnBitfield12() ? 1 : 0) + (hasOrderRestatedReturnBitfield13() ? 1 : 0) + (hasOrderRestatedReturnBitfield14() ? 1 : 0) + (hasOrderRestatedReturnBitfield15() ? 1 : 0) + (hasOrderRestatedReturnBitfield16() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRestatedReturnBitfield18()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRestatedReturnBitfield18() {
        return numberOfReturnBitfields() >= 18L;
    }

    /**
     * BitSet OrderRestated byte 18.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRestatedReturnBitfield18()} says it is not on the wire
     */
    public byte orderRestatedReturnBitfield18() {
        if (!hasOrderRestatedReturnBitfield18()) {
            throw new IllegalStateException("Order Restated Return Bitfield 18 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRestatedReturnBitfield18());
    }

    /**
     * Order Restated Return Bitfield 18 Reserved 1
     *
     * @return bit 0 of {@link #orderRestatedReturnBitfield18()}
     */
    public boolean orderRestatedReturnBitfield18OrderRestatedReturnBitfield18Reserved1() {
        return (orderRestatedReturnBitfield18() & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 18 Cross Initiator
     *
     * @return bit 1 of {@link #orderRestatedReturnBitfield18()}
     */
    public boolean orderRestatedReturnBitfield18OrderRestatedReturnBitfield18CrossInitiator() {
        return ((orderRestatedReturnBitfield18() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 18 Subreason
     *
     * @return bit 2 of {@link #orderRestatedReturnBitfield18()}
     */
    public boolean orderRestatedReturnBitfield18OrderRestatedReturnBitfield18Subreason() {
        return ((orderRestatedReturnBitfield18() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 18 Cross Trade Flag
     *
     * @return bit 3 of {@link #orderRestatedReturnBitfield18()}
     */
    public boolean orderRestatedReturnBitfield18OrderRestatedReturnBitfield18CrossTradeFlag() {
        return ((orderRestatedReturnBitfield18() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 18 Reserved 16
     *
     * @return bit 4 of {@link #orderRestatedReturnBitfield18()}
     */
    public boolean orderRestatedReturnBitfield18OrderRestatedReturnBitfield18Reserved16() {
        return ((orderRestatedReturnBitfield18() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 18 Held
     *
     * @return bit 5 of {@link #orderRestatedReturnBitfield18()}
     */
    public boolean orderRestatedReturnBitfield18OrderRestatedReturnBitfield18Held() {
        return ((orderRestatedReturnBitfield18() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 18 Locate Broker
     *
     * @return bit 6 of {@link #orderRestatedReturnBitfield18()}
     */
    public boolean orderRestatedReturnBitfield18OrderRestatedReturnBitfield18LocateBroker() {
        return ((orderRestatedReturnBitfield18() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 18 Reserved 128
     *
     * @return bit 7 of {@link #orderRestatedReturnBitfield18()}
     */
    public boolean orderRestatedReturnBitfield18OrderRestatedReturnBitfield18Reserved128() {
        return ((orderRestatedReturnBitfield18() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRestatedReturnBitfield18() {
        return 39 + (hasOrderRestatedReturnBitfield1() ? 1 : 0) + (hasOrderRestatedReturnBitfield2() ? 1 : 0) + (hasOrderRestatedReturnBitfield3() ? 1 : 0) + (hasOrderRestatedReturnBitfield4() ? 1 : 0) + (hasOrderRestatedReturnBitfield5() ? 1 : 0) + (hasOrderRestatedReturnBitfield6() ? 1 : 0) + (hasOrderRestatedReturnBitfield7() ? 1 : 0) + (hasOrderRestatedReturnBitfield8() ? 1 : 0) + (hasOrderRestatedReturnBitfield9() ? 1 : 0) + (hasOrderRestatedReturnBitfield10() ? 1 : 0) + (hasOrderRestatedReturnBitfield11() ? 1 : 0) + (hasOrderRestatedReturnBitfield12() ? 1 : 0) + (hasOrderRestatedReturnBitfield13() ? 1 : 0) + (hasOrderRestatedReturnBitfield14() ? 1 : 0) + (hasOrderRestatedReturnBitfield15() ? 1 : 0) + (hasOrderRestatedReturnBitfield16() ? 1 : 0) + (hasOrderRestatedReturnBitfield17() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRestatedReturnBitfield19()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRestatedReturnBitfield19() {
        return numberOfReturnBitfields() >= 19L;
    }

    /**
     * BitSet OrderRestated byte 19.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRestatedReturnBitfield19()} says it is not on the wire
     */
    public byte orderRestatedReturnBitfield19() {
        if (!hasOrderRestatedReturnBitfield19()) {
            throw new IllegalStateException("Order Restated Return Bitfield 19 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRestatedReturnBitfield19());
    }

    /**
     * Order Restated Return Bitfield 19 Floor Trade Time
     *
     * @return bit 0 of {@link #orderRestatedReturnBitfield19()}
     */
    public boolean orderRestatedReturnBitfield19OrderRestatedReturnBitfield19FloorTradeTime() {
        return (orderRestatedReturnBitfield19() & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 19 Equity Ex Destination
     *
     * @return bit 1 of {@link #orderRestatedReturnBitfield19()}
     */
    public boolean orderRestatedReturnBitfield19OrderRestatedReturnBitfield19EquityExDestination() {
        return ((orderRestatedReturnBitfield19() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 19 Cross On Behalf Of Id
     *
     * @return bit 2 of {@link #orderRestatedReturnBitfield19()}
     */
    public boolean orderRestatedReturnBitfield19OrderRestatedReturnBitfield19CrossOnBehalfOfId() {
        return ((orderRestatedReturnBitfield19() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 19 Cmc Sessions
     *
     * @return bit 3 of {@link #orderRestatedReturnBitfield19()}
     */
    public boolean orderRestatedReturnBitfield19OrderRestatedReturnBitfield19CmcSessions() {
        return ((orderRestatedReturnBitfield19() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 19 Intra Firm Trade Ind
     *
     * @return bit 4 of {@link #orderRestatedReturnBitfield19()}
     */
    public boolean orderRestatedReturnBitfield19OrderRestatedReturnBitfield19IntraFirmTradeInd() {
        return ((orderRestatedReturnBitfield19() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 19 Cmc Match Qty
     *
     * @return bit 5 of {@link #orderRestatedReturnBitfield19()}
     */
    public boolean orderRestatedReturnBitfield19OrderRestatedReturnBitfield19CmcMatchQty() {
        return ((orderRestatedReturnBitfield19() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 19 Step Up Amount
     *
     * @return bit 6 of {@link #orderRestatedReturnBitfield19()}
     */
    public boolean orderRestatedReturnBitfield19OrderRestatedReturnBitfield19StepUpAmount() {
        return ((orderRestatedReturnBitfield19() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 19 Reserved
     *
     * @return bit 7 of {@link #orderRestatedReturnBitfield19()}
     */
    public boolean orderRestatedReturnBitfield19OrderRestatedReturnBitfield19Reserved() {
        return ((orderRestatedReturnBitfield19() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRestatedReturnBitfield19() {
        return 39 + (hasOrderRestatedReturnBitfield1() ? 1 : 0) + (hasOrderRestatedReturnBitfield2() ? 1 : 0) + (hasOrderRestatedReturnBitfield3() ? 1 : 0) + (hasOrderRestatedReturnBitfield4() ? 1 : 0) + (hasOrderRestatedReturnBitfield5() ? 1 : 0) + (hasOrderRestatedReturnBitfield6() ? 1 : 0) + (hasOrderRestatedReturnBitfield7() ? 1 : 0) + (hasOrderRestatedReturnBitfield8() ? 1 : 0) + (hasOrderRestatedReturnBitfield9() ? 1 : 0) + (hasOrderRestatedReturnBitfield10() ? 1 : 0) + (hasOrderRestatedReturnBitfield11() ? 1 : 0) + (hasOrderRestatedReturnBitfield12() ? 1 : 0) + (hasOrderRestatedReturnBitfield13() ? 1 : 0) + (hasOrderRestatedReturnBitfield14() ? 1 : 0) + (hasOrderRestatedReturnBitfield15() ? 1 : 0) + (hasOrderRestatedReturnBitfield16() ? 1 : 0) + (hasOrderRestatedReturnBitfield17() ? 1 : 0) + (hasOrderRestatedReturnBitfield18() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRestatedReturnBitfield20()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRestatedReturnBitfield20() {
        return numberOfReturnBitfields() >= 20L;
    }

    /**
     * BitSet OrderRestated byte 20.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRestatedReturnBitfield20()} says it is not on the wire
     */
    public byte orderRestatedReturnBitfield20() {
        if (!hasOrderRestatedReturnBitfield20()) {
            throw new IllegalStateException("Order Restated Return Bitfield 20 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRestatedReturnBitfield20());
    }

    /**
     * Order Restated Return Bitfield 20 Reserved 1
     *
     * @return bit 0 of {@link #orderRestatedReturnBitfield20()}
     */
    public boolean orderRestatedReturnBitfield20OrderRestatedReturnBitfield20Reserved1() {
        return (orderRestatedReturnBitfield20() & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 20 Reserved 2
     *
     * @return bit 1 of {@link #orderRestatedReturnBitfield20()}
     */
    public boolean orderRestatedReturnBitfield20OrderRestatedReturnBitfield20Reserved2() {
        return ((orderRestatedReturnBitfield20() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 20 Reserved 4
     *
     * @return bit 2 of {@link #orderRestatedReturnBitfield20()}
     */
    public boolean orderRestatedReturnBitfield20OrderRestatedReturnBitfield20Reserved4() {
        return ((orderRestatedReturnBitfield20() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 20 Reserved 8
     *
     * @return bit 3 of {@link #orderRestatedReturnBitfield20()}
     */
    public boolean orderRestatedReturnBitfield20OrderRestatedReturnBitfield20Reserved8() {
        return ((orderRestatedReturnBitfield20() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 20 Reserved 16
     *
     * @return bit 4 of {@link #orderRestatedReturnBitfield20()}
     */
    public boolean orderRestatedReturnBitfield20OrderRestatedReturnBitfield20Reserved16() {
        return ((orderRestatedReturnBitfield20() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 20 Reserved 32
     *
     * @return bit 5 of {@link #orderRestatedReturnBitfield20()}
     */
    public boolean orderRestatedReturnBitfield20OrderRestatedReturnBitfield20Reserved32() {
        return ((orderRestatedReturnBitfield20() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 20 Reserved 64
     *
     * @return bit 6 of {@link #orderRestatedReturnBitfield20()}
     */
    public boolean orderRestatedReturnBitfield20OrderRestatedReturnBitfield20Reserved64() {
        return ((orderRestatedReturnBitfield20() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 20 Reserved 128
     *
     * @return bit 7 of {@link #orderRestatedReturnBitfield20()}
     */
    public boolean orderRestatedReturnBitfield20OrderRestatedReturnBitfield20Reserved128() {
        return ((orderRestatedReturnBitfield20() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRestatedReturnBitfield20() {
        return 39 + (hasOrderRestatedReturnBitfield1() ? 1 : 0) + (hasOrderRestatedReturnBitfield2() ? 1 : 0) + (hasOrderRestatedReturnBitfield3() ? 1 : 0) + (hasOrderRestatedReturnBitfield4() ? 1 : 0) + (hasOrderRestatedReturnBitfield5() ? 1 : 0) + (hasOrderRestatedReturnBitfield6() ? 1 : 0) + (hasOrderRestatedReturnBitfield7() ? 1 : 0) + (hasOrderRestatedReturnBitfield8() ? 1 : 0) + (hasOrderRestatedReturnBitfield9() ? 1 : 0) + (hasOrderRestatedReturnBitfield10() ? 1 : 0) + (hasOrderRestatedReturnBitfield11() ? 1 : 0) + (hasOrderRestatedReturnBitfield12() ? 1 : 0) + (hasOrderRestatedReturnBitfield13() ? 1 : 0) + (hasOrderRestatedReturnBitfield14() ? 1 : 0) + (hasOrderRestatedReturnBitfield15() ? 1 : 0) + (hasOrderRestatedReturnBitfield16() ? 1 : 0) + (hasOrderRestatedReturnBitfield17() ? 1 : 0) + (hasOrderRestatedReturnBitfield18() ? 1 : 0) + (hasOrderRestatedReturnBitfield19() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRestatedReturnBitfield21()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRestatedReturnBitfield21() {
        return numberOfReturnBitfields() >= 21L;
    }

    /**
     * BitSet OrderRestated byte 21.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRestatedReturnBitfield21()} says it is not on the wire
     */
    public byte orderRestatedReturnBitfield21() {
        if (!hasOrderRestatedReturnBitfield21()) {
            throw new IllegalStateException("Order Restated Return Bitfield 21 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRestatedReturnBitfield21());
    }

    /**
     * Order Restated Return Bitfield 21 Reserved 1
     *
     * @return bit 0 of {@link #orderRestatedReturnBitfield21()}
     */
    public boolean orderRestatedReturnBitfield21OrderRestatedReturnBitfield21Reserved1() {
        return (orderRestatedReturnBitfield21() & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 21 Reserved 2
     *
     * @return bit 1 of {@link #orderRestatedReturnBitfield21()}
     */
    public boolean orderRestatedReturnBitfield21OrderRestatedReturnBitfield21Reserved2() {
        return ((orderRestatedReturnBitfield21() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 21 Reserved 4
     *
     * @return bit 2 of {@link #orderRestatedReturnBitfield21()}
     */
    public boolean orderRestatedReturnBitfield21OrderRestatedReturnBitfield21Reserved4() {
        return ((orderRestatedReturnBitfield21() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 21 Reserved 8
     *
     * @return bit 3 of {@link #orderRestatedReturnBitfield21()}
     */
    public boolean orderRestatedReturnBitfield21OrderRestatedReturnBitfield21Reserved8() {
        return ((orderRestatedReturnBitfield21() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 21 Reserved 16
     *
     * @return bit 4 of {@link #orderRestatedReturnBitfield21()}
     */
    public boolean orderRestatedReturnBitfield21OrderRestatedReturnBitfield21Reserved16() {
        return ((orderRestatedReturnBitfield21() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 21 Reserved 32
     *
     * @return bit 5 of {@link #orderRestatedReturnBitfield21()}
     */
    public boolean orderRestatedReturnBitfield21OrderRestatedReturnBitfield21Reserved32() {
        return ((orderRestatedReturnBitfield21() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 21 Reserved 64
     *
     * @return bit 6 of {@link #orderRestatedReturnBitfield21()}
     */
    public boolean orderRestatedReturnBitfield21OrderRestatedReturnBitfield21Reserved64() {
        return ((orderRestatedReturnBitfield21() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 21 Reserved 128
     *
     * @return bit 7 of {@link #orderRestatedReturnBitfield21()}
     */
    public boolean orderRestatedReturnBitfield21OrderRestatedReturnBitfield21Reserved128() {
        return ((orderRestatedReturnBitfield21() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRestatedReturnBitfield21() {
        return 39 + (hasOrderRestatedReturnBitfield1() ? 1 : 0) + (hasOrderRestatedReturnBitfield2() ? 1 : 0) + (hasOrderRestatedReturnBitfield3() ? 1 : 0) + (hasOrderRestatedReturnBitfield4() ? 1 : 0) + (hasOrderRestatedReturnBitfield5() ? 1 : 0) + (hasOrderRestatedReturnBitfield6() ? 1 : 0) + (hasOrderRestatedReturnBitfield7() ? 1 : 0) + (hasOrderRestatedReturnBitfield8() ? 1 : 0) + (hasOrderRestatedReturnBitfield9() ? 1 : 0) + (hasOrderRestatedReturnBitfield10() ? 1 : 0) + (hasOrderRestatedReturnBitfield11() ? 1 : 0) + (hasOrderRestatedReturnBitfield12() ? 1 : 0) + (hasOrderRestatedReturnBitfield13() ? 1 : 0) + (hasOrderRestatedReturnBitfield14() ? 1 : 0) + (hasOrderRestatedReturnBitfield15() ? 1 : 0) + (hasOrderRestatedReturnBitfield16() ? 1 : 0) + (hasOrderRestatedReturnBitfield17() ? 1 : 0) + (hasOrderRestatedReturnBitfield18() ? 1 : 0) + (hasOrderRestatedReturnBitfield19() ? 1 : 0) + (hasOrderRestatedReturnBitfield20() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRestatedReturnBitfield22()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRestatedReturnBitfield22() {
        return numberOfReturnBitfields() >= 22L;
    }

    /**
     * BitSet OrderRestated byte 22.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRestatedReturnBitfield22()} says it is not on the wire
     */
    public byte orderRestatedReturnBitfield22() {
        if (!hasOrderRestatedReturnBitfield22()) {
            throw new IllegalStateException("Order Restated Return Bitfield 22 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRestatedReturnBitfield22());
    }

    /**
     * Order Restated Return Bitfield 22 Reserved 1
     *
     * @return bit 0 of {@link #orderRestatedReturnBitfield22()}
     */
    public boolean orderRestatedReturnBitfield22OrderRestatedReturnBitfield22Reserved1() {
        return (orderRestatedReturnBitfield22() & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 22 Reserved 2
     *
     * @return bit 1 of {@link #orderRestatedReturnBitfield22()}
     */
    public boolean orderRestatedReturnBitfield22OrderRestatedReturnBitfield22Reserved2() {
        return ((orderRestatedReturnBitfield22() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 22 Reserved 4
     *
     * @return bit 2 of {@link #orderRestatedReturnBitfield22()}
     */
    public boolean orderRestatedReturnBitfield22OrderRestatedReturnBitfield22Reserved4() {
        return ((orderRestatedReturnBitfield22() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 22 Reserved 8
     *
     * @return bit 3 of {@link #orderRestatedReturnBitfield22()}
     */
    public boolean orderRestatedReturnBitfield22OrderRestatedReturnBitfield22Reserved8() {
        return ((orderRestatedReturnBitfield22() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 22 Reserved 16
     *
     * @return bit 4 of {@link #orderRestatedReturnBitfield22()}
     */
    public boolean orderRestatedReturnBitfield22OrderRestatedReturnBitfield22Reserved16() {
        return ((orderRestatedReturnBitfield22() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 22 Reserved 32
     *
     * @return bit 5 of {@link #orderRestatedReturnBitfield22()}
     */
    public boolean orderRestatedReturnBitfield22OrderRestatedReturnBitfield22Reserved32() {
        return ((orderRestatedReturnBitfield22() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 22 Reserved 64
     *
     * @return bit 6 of {@link #orderRestatedReturnBitfield22()}
     */
    public boolean orderRestatedReturnBitfield22OrderRestatedReturnBitfield22Reserved64() {
        return ((orderRestatedReturnBitfield22() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Restated Return Bitfield 22 Reserved 128
     *
     * @return bit 7 of {@link #orderRestatedReturnBitfield22()}
     */
    public boolean orderRestatedReturnBitfield22OrderRestatedReturnBitfield22Reserved128() {
        return ((orderRestatedReturnBitfield22() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRestatedReturnBitfield22() {
        return 39 + (hasOrderRestatedReturnBitfield1() ? 1 : 0) + (hasOrderRestatedReturnBitfield2() ? 1 : 0) + (hasOrderRestatedReturnBitfield3() ? 1 : 0) + (hasOrderRestatedReturnBitfield4() ? 1 : 0) + (hasOrderRestatedReturnBitfield5() ? 1 : 0) + (hasOrderRestatedReturnBitfield6() ? 1 : 0) + (hasOrderRestatedReturnBitfield7() ? 1 : 0) + (hasOrderRestatedReturnBitfield8() ? 1 : 0) + (hasOrderRestatedReturnBitfield9() ? 1 : 0) + (hasOrderRestatedReturnBitfield10() ? 1 : 0) + (hasOrderRestatedReturnBitfield11() ? 1 : 0) + (hasOrderRestatedReturnBitfield12() ? 1 : 0) + (hasOrderRestatedReturnBitfield13() ? 1 : 0) + (hasOrderRestatedReturnBitfield14() ? 1 : 0) + (hasOrderRestatedReturnBitfield15() ? 1 : 0) + (hasOrderRestatedReturnBitfield16() ? 1 : 0) + (hasOrderRestatedReturnBitfield17() ? 1 : 0) + (hasOrderRestatedReturnBitfield18() ? 1 : 0) + (hasOrderRestatedReturnBitfield19() ? 1 : 0) + (hasOrderRestatedReturnBitfield20() ? 1 : 0) + (hasOrderRestatedReturnBitfield21() ? 1 : 0);
    }

    /**
     * Gets whether {@link #side()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSide() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderRestatedReturnBitfield1() && orderRestatedReturnBitfield1OrderRestatedReturnBitfield1Side());
    }

    /**
     * Corresponds to Side (54) in Cboe FIX. 1=Buy 2=Sell 5=Sell Short (client affirms ability to borrow) 6=Sell Short Exempt
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     * @throws IllegalStateException when {@link #hasSide()} says it is not on the wire
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Corresponds to Side (54) in Cboe FIX. 1=Buy 2=Sell 5=Sell Short (client affirms ability to borrow) 6=Sell Short Exempt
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
        return 39 + (hasOrderRestatedReturnBitfield1() ? 1 : 0) + (hasOrderRestatedReturnBitfield2() ? 1 : 0) + (hasOrderRestatedReturnBitfield3() ? 1 : 0) + (hasOrderRestatedReturnBitfield4() ? 1 : 0) + (hasOrderRestatedReturnBitfield5() ? 1 : 0) + (hasOrderRestatedReturnBitfield6() ? 1 : 0) + (hasOrderRestatedReturnBitfield7() ? 1 : 0) + (hasOrderRestatedReturnBitfield8() ? 1 : 0) + (hasOrderRestatedReturnBitfield9() ? 1 : 0) + (hasOrderRestatedReturnBitfield10() ? 1 : 0) + (hasOrderRestatedReturnBitfield11() ? 1 : 0) + (hasOrderRestatedReturnBitfield12() ? 1 : 0) + (hasOrderRestatedReturnBitfield13() ? 1 : 0) + (hasOrderRestatedReturnBitfield14() ? 1 : 0) + (hasOrderRestatedReturnBitfield15() ? 1 : 0) + (hasOrderRestatedReturnBitfield16() ? 1 : 0) + (hasOrderRestatedReturnBitfield17() ? 1 : 0) + (hasOrderRestatedReturnBitfield18() ? 1 : 0) + (hasOrderRestatedReturnBitfield19() ? 1 : 0) + (hasOrderRestatedReturnBitfield20() ? 1 : 0) + (hasOrderRestatedReturnBitfield21() ? 1 : 0) + (hasOrderRestatedReturnBitfield22() ? 1 : 0);
    }

    /**
     * Gets whether {@link #pegDifference()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPegDifference() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderRestatedReturnBitfield1() && orderRestatedReturnBitfield1OrderRestatedReturnBitfield1PegDifference());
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
        return 39 + (hasOrderRestatedReturnBitfield1() ? 1 : 0) + (hasOrderRestatedReturnBitfield2() ? 1 : 0) + (hasOrderRestatedReturnBitfield3() ? 1 : 0) + (hasOrderRestatedReturnBitfield4() ? 1 : 0) + (hasOrderRestatedReturnBitfield5() ? 1 : 0) + (hasOrderRestatedReturnBitfield6() ? 1 : 0) + (hasOrderRestatedReturnBitfield7() ? 1 : 0) + (hasOrderRestatedReturnBitfield8() ? 1 : 0) + (hasOrderRestatedReturnBitfield9() ? 1 : 0) + (hasOrderRestatedReturnBitfield10() ? 1 : 0) + (hasOrderRestatedReturnBitfield11() ? 1 : 0) + (hasOrderRestatedReturnBitfield12() ? 1 : 0) + (hasOrderRestatedReturnBitfield13() ? 1 : 0) + (hasOrderRestatedReturnBitfield14() ? 1 : 0) + (hasOrderRestatedReturnBitfield15() ? 1 : 0) + (hasOrderRestatedReturnBitfield16() ? 1 : 0) + (hasOrderRestatedReturnBitfield17() ? 1 : 0) + (hasOrderRestatedReturnBitfield18() ? 1 : 0) + (hasOrderRestatedReturnBitfield19() ? 1 : 0) + (hasOrderRestatedReturnBitfield20() ? 1 : 0) + (hasOrderRestatedReturnBitfield21() ? 1 : 0) + (hasOrderRestatedReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0);
    }

    /**
     * Gets whether {@link #price()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPrice() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderRestatedReturnBitfield1() && orderRestatedReturnBitfield1OrderRestatedReturnBitfield1Price());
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
        return 39 + (hasOrderRestatedReturnBitfield1() ? 1 : 0) + (hasOrderRestatedReturnBitfield2() ? 1 : 0) + (hasOrderRestatedReturnBitfield3() ? 1 : 0) + (hasOrderRestatedReturnBitfield4() ? 1 : 0) + (hasOrderRestatedReturnBitfield5() ? 1 : 0) + (hasOrderRestatedReturnBitfield6() ? 1 : 0) + (hasOrderRestatedReturnBitfield7() ? 1 : 0) + (hasOrderRestatedReturnBitfield8() ? 1 : 0) + (hasOrderRestatedReturnBitfield9() ? 1 : 0) + (hasOrderRestatedReturnBitfield10() ? 1 : 0) + (hasOrderRestatedReturnBitfield11() ? 1 : 0) + (hasOrderRestatedReturnBitfield12() ? 1 : 0) + (hasOrderRestatedReturnBitfield13() ? 1 : 0) + (hasOrderRestatedReturnBitfield14() ? 1 : 0) + (hasOrderRestatedReturnBitfield15() ? 1 : 0) + (hasOrderRestatedReturnBitfield16() ? 1 : 0) + (hasOrderRestatedReturnBitfield17() ? 1 : 0) + (hasOrderRestatedReturnBitfield18() ? 1 : 0) + (hasOrderRestatedReturnBitfield19() ? 1 : 0) + (hasOrderRestatedReturnBitfield20() ? 1 : 0) + (hasOrderRestatedReturnBitfield21() ? 1 : 0) + (hasOrderRestatedReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0);
    }

    /**
     * Gets whether {@link #execInst()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasExecInst() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderRestatedReturnBitfield1() && orderRestatedReturnBitfield1OrderRestatedReturnBitfield1ExecInst());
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
        return 39 + (hasOrderRestatedReturnBitfield1() ? 1 : 0) + (hasOrderRestatedReturnBitfield2() ? 1 : 0) + (hasOrderRestatedReturnBitfield3() ? 1 : 0) + (hasOrderRestatedReturnBitfield4() ? 1 : 0) + (hasOrderRestatedReturnBitfield5() ? 1 : 0) + (hasOrderRestatedReturnBitfield6() ? 1 : 0) + (hasOrderRestatedReturnBitfield7() ? 1 : 0) + (hasOrderRestatedReturnBitfield8() ? 1 : 0) + (hasOrderRestatedReturnBitfield9() ? 1 : 0) + (hasOrderRestatedReturnBitfield10() ? 1 : 0) + (hasOrderRestatedReturnBitfield11() ? 1 : 0) + (hasOrderRestatedReturnBitfield12() ? 1 : 0) + (hasOrderRestatedReturnBitfield13() ? 1 : 0) + (hasOrderRestatedReturnBitfield14() ? 1 : 0) + (hasOrderRestatedReturnBitfield15() ? 1 : 0) + (hasOrderRestatedReturnBitfield16() ? 1 : 0) + (hasOrderRestatedReturnBitfield17() ? 1 : 0) + (hasOrderRestatedReturnBitfield18() ? 1 : 0) + (hasOrderRestatedReturnBitfield19() ? 1 : 0) + (hasOrderRestatedReturnBitfield20() ? 1 : 0) + (hasOrderRestatedReturnBitfield21() ? 1 : 0) + (hasOrderRestatedReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0);
    }

    /**
     * Gets whether {@link #ordType()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrdType() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderRestatedReturnBitfield1() && orderRestatedReturnBitfield1OrderRestatedReturnBitfield1OrdType());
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
        return 39 + (hasOrderRestatedReturnBitfield1() ? 1 : 0) + (hasOrderRestatedReturnBitfield2() ? 1 : 0) + (hasOrderRestatedReturnBitfield3() ? 1 : 0) + (hasOrderRestatedReturnBitfield4() ? 1 : 0) + (hasOrderRestatedReturnBitfield5() ? 1 : 0) + (hasOrderRestatedReturnBitfield6() ? 1 : 0) + (hasOrderRestatedReturnBitfield7() ? 1 : 0) + (hasOrderRestatedReturnBitfield8() ? 1 : 0) + (hasOrderRestatedReturnBitfield9() ? 1 : 0) + (hasOrderRestatedReturnBitfield10() ? 1 : 0) + (hasOrderRestatedReturnBitfield11() ? 1 : 0) + (hasOrderRestatedReturnBitfield12() ? 1 : 0) + (hasOrderRestatedReturnBitfield13() ? 1 : 0) + (hasOrderRestatedReturnBitfield14() ? 1 : 0) + (hasOrderRestatedReturnBitfield15() ? 1 : 0) + (hasOrderRestatedReturnBitfield16() ? 1 : 0) + (hasOrderRestatedReturnBitfield17() ? 1 : 0) + (hasOrderRestatedReturnBitfield18() ? 1 : 0) + (hasOrderRestatedReturnBitfield19() ? 1 : 0) + (hasOrderRestatedReturnBitfield20() ? 1 : 0) + (hasOrderRestatedReturnBitfield21() ? 1 : 0) + (hasOrderRestatedReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0);
    }

    /**
     * Gets whether {@link #timeInForce()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTimeInForce() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderRestatedReturnBitfield1() && orderRestatedReturnBitfield1OrderRestatedReturnBitfield1TimeInForce());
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
        return 39 + (hasOrderRestatedReturnBitfield1() ? 1 : 0) + (hasOrderRestatedReturnBitfield2() ? 1 : 0) + (hasOrderRestatedReturnBitfield3() ? 1 : 0) + (hasOrderRestatedReturnBitfield4() ? 1 : 0) + (hasOrderRestatedReturnBitfield5() ? 1 : 0) + (hasOrderRestatedReturnBitfield6() ? 1 : 0) + (hasOrderRestatedReturnBitfield7() ? 1 : 0) + (hasOrderRestatedReturnBitfield8() ? 1 : 0) + (hasOrderRestatedReturnBitfield9() ? 1 : 0) + (hasOrderRestatedReturnBitfield10() ? 1 : 0) + (hasOrderRestatedReturnBitfield11() ? 1 : 0) + (hasOrderRestatedReturnBitfield12() ? 1 : 0) + (hasOrderRestatedReturnBitfield13() ? 1 : 0) + (hasOrderRestatedReturnBitfield14() ? 1 : 0) + (hasOrderRestatedReturnBitfield15() ? 1 : 0) + (hasOrderRestatedReturnBitfield16() ? 1 : 0) + (hasOrderRestatedReturnBitfield17() ? 1 : 0) + (hasOrderRestatedReturnBitfield18() ? 1 : 0) + (hasOrderRestatedReturnBitfield19() ? 1 : 0) + (hasOrderRestatedReturnBitfield20() ? 1 : 0) + (hasOrderRestatedReturnBitfield21() ? 1 : 0) + (hasOrderRestatedReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0);
    }

    /**
     * Gets whether {@link #minQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMinQty() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderRestatedReturnBitfield1() && orderRestatedReturnBitfield1OrderRestatedReturnBitfield1MinQty());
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
        return 39 + (hasOrderRestatedReturnBitfield1() ? 1 : 0) + (hasOrderRestatedReturnBitfield2() ? 1 : 0) + (hasOrderRestatedReturnBitfield3() ? 1 : 0) + (hasOrderRestatedReturnBitfield4() ? 1 : 0) + (hasOrderRestatedReturnBitfield5() ? 1 : 0) + (hasOrderRestatedReturnBitfield6() ? 1 : 0) + (hasOrderRestatedReturnBitfield7() ? 1 : 0) + (hasOrderRestatedReturnBitfield8() ? 1 : 0) + (hasOrderRestatedReturnBitfield9() ? 1 : 0) + (hasOrderRestatedReturnBitfield10() ? 1 : 0) + (hasOrderRestatedReturnBitfield11() ? 1 : 0) + (hasOrderRestatedReturnBitfield12() ? 1 : 0) + (hasOrderRestatedReturnBitfield13() ? 1 : 0) + (hasOrderRestatedReturnBitfield14() ? 1 : 0) + (hasOrderRestatedReturnBitfield15() ? 1 : 0) + (hasOrderRestatedReturnBitfield16() ? 1 : 0) + (hasOrderRestatedReturnBitfield17() ? 1 : 0) + (hasOrderRestatedReturnBitfield18() ? 1 : 0) + (hasOrderRestatedReturnBitfield19() ? 1 : 0) + (hasOrderRestatedReturnBitfield20() ? 1 : 0) + (hasOrderRestatedReturnBitfield21() ? 1 : 0) + (hasOrderRestatedReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0);
    }

    /**
     * Gets whether {@link #symbol()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSymbol() {
        return (numberOfReturnBitfields() >= 2L) && (hasOrderRestatedReturnBitfield2() && orderRestatedReturnBitfield2OrderRestatedReturnBitfield2Symbol());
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
        return 39 + (hasOrderRestatedReturnBitfield1() ? 1 : 0) + (hasOrderRestatedReturnBitfield2() ? 1 : 0) + (hasOrderRestatedReturnBitfield3() ? 1 : 0) + (hasOrderRestatedReturnBitfield4() ? 1 : 0) + (hasOrderRestatedReturnBitfield5() ? 1 : 0) + (hasOrderRestatedReturnBitfield6() ? 1 : 0) + (hasOrderRestatedReturnBitfield7() ? 1 : 0) + (hasOrderRestatedReturnBitfield8() ? 1 : 0) + (hasOrderRestatedReturnBitfield9() ? 1 : 0) + (hasOrderRestatedReturnBitfield10() ? 1 : 0) + (hasOrderRestatedReturnBitfield11() ? 1 : 0) + (hasOrderRestatedReturnBitfield12() ? 1 : 0) + (hasOrderRestatedReturnBitfield13() ? 1 : 0) + (hasOrderRestatedReturnBitfield14() ? 1 : 0) + (hasOrderRestatedReturnBitfield15() ? 1 : 0) + (hasOrderRestatedReturnBitfield16() ? 1 : 0) + (hasOrderRestatedReturnBitfield17() ? 1 : 0) + (hasOrderRestatedReturnBitfield18() ? 1 : 0) + (hasOrderRestatedReturnBitfield19() ? 1 : 0) + (hasOrderRestatedReturnBitfield20() ? 1 : 0) + (hasOrderRestatedReturnBitfield21() ? 1 : 0) + (hasOrderRestatedReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0);
    }

    /**
     * Gets whether {@link #symbolSfx()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSymbolSfx() {
        return (numberOfReturnBitfields() >= 2L) && (hasOrderRestatedReturnBitfield2() && orderRestatedReturnBitfield2OrderRestatedReturnBitfield2SymbolSfx());
    }

    /**
     * Symbol Sfx
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasSymbolSfx()} says it is not on the wire
     */
    public TextView symbolSfx() {
        if (!hasSymbolSfx()) {
            throw new IllegalStateException("Symbol Sfx is not on the wire");
        }
        return symbolSfxView.wrap(buffer, offset + offsetOfSymbolSfx());
    }

    /**
     * Symbol Sfx
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasSymbolSfx()} says it is not on the wire
     */
    public long symbolSfxRaw() {
        if (!hasSymbolSfx()) {
            throw new IllegalStateException("Symbol Sfx is not on the wire");
        }
        return Codec.getLongBE(buffer, offset + offsetOfSymbolSfx());
    }

    private int offsetOfSymbolSfx() {
        return 39 + (hasOrderRestatedReturnBitfield1() ? 1 : 0) + (hasOrderRestatedReturnBitfield2() ? 1 : 0) + (hasOrderRestatedReturnBitfield3() ? 1 : 0) + (hasOrderRestatedReturnBitfield4() ? 1 : 0) + (hasOrderRestatedReturnBitfield5() ? 1 : 0) + (hasOrderRestatedReturnBitfield6() ? 1 : 0) + (hasOrderRestatedReturnBitfield7() ? 1 : 0) + (hasOrderRestatedReturnBitfield8() ? 1 : 0) + (hasOrderRestatedReturnBitfield9() ? 1 : 0) + (hasOrderRestatedReturnBitfield10() ? 1 : 0) + (hasOrderRestatedReturnBitfield11() ? 1 : 0) + (hasOrderRestatedReturnBitfield12() ? 1 : 0) + (hasOrderRestatedReturnBitfield13() ? 1 : 0) + (hasOrderRestatedReturnBitfield14() ? 1 : 0) + (hasOrderRestatedReturnBitfield15() ? 1 : 0) + (hasOrderRestatedReturnBitfield16() ? 1 : 0) + (hasOrderRestatedReturnBitfield17() ? 1 : 0) + (hasOrderRestatedReturnBitfield18() ? 1 : 0) + (hasOrderRestatedReturnBitfield19() ? 1 : 0) + (hasOrderRestatedReturnBitfield20() ? 1 : 0) + (hasOrderRestatedReturnBitfield21() ? 1 : 0) + (hasOrderRestatedReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0);
    }

    /**
     * Gets whether {@link #capacity()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCapacity() {
        return (numberOfReturnBitfields() >= 2L) && (hasOrderRestatedReturnBitfield2() && orderRestatedReturnBitfield2OrderRestatedReturnBitfield2Capacity());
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
        return 39 + (hasOrderRestatedReturnBitfield1() ? 1 : 0) + (hasOrderRestatedReturnBitfield2() ? 1 : 0) + (hasOrderRestatedReturnBitfield3() ? 1 : 0) + (hasOrderRestatedReturnBitfield4() ? 1 : 0) + (hasOrderRestatedReturnBitfield5() ? 1 : 0) + (hasOrderRestatedReturnBitfield6() ? 1 : 0) + (hasOrderRestatedReturnBitfield7() ? 1 : 0) + (hasOrderRestatedReturnBitfield8() ? 1 : 0) + (hasOrderRestatedReturnBitfield9() ? 1 : 0) + (hasOrderRestatedReturnBitfield10() ? 1 : 0) + (hasOrderRestatedReturnBitfield11() ? 1 : 0) + (hasOrderRestatedReturnBitfield12() ? 1 : 0) + (hasOrderRestatedReturnBitfield13() ? 1 : 0) + (hasOrderRestatedReturnBitfield14() ? 1 : 0) + (hasOrderRestatedReturnBitfield15() ? 1 : 0) + (hasOrderRestatedReturnBitfield16() ? 1 : 0) + (hasOrderRestatedReturnBitfield17() ? 1 : 0) + (hasOrderRestatedReturnBitfield18() ? 1 : 0) + (hasOrderRestatedReturnBitfield19() ? 1 : 0) + (hasOrderRestatedReturnBitfield20() ? 1 : 0) + (hasOrderRestatedReturnBitfield21() ? 1 : 0) + (hasOrderRestatedReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasSymbolSfx() ? 8 : 0);
    }

    /**
     * Gets whether {@link #account()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAccount() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderRestatedReturnBitfield3() && orderRestatedReturnBitfield3OrderRestatedReturnBitfield3Account());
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
        return 39 + (hasOrderRestatedReturnBitfield1() ? 1 : 0) + (hasOrderRestatedReturnBitfield2() ? 1 : 0) + (hasOrderRestatedReturnBitfield3() ? 1 : 0) + (hasOrderRestatedReturnBitfield4() ? 1 : 0) + (hasOrderRestatedReturnBitfield5() ? 1 : 0) + (hasOrderRestatedReturnBitfield6() ? 1 : 0) + (hasOrderRestatedReturnBitfield7() ? 1 : 0) + (hasOrderRestatedReturnBitfield8() ? 1 : 0) + (hasOrderRestatedReturnBitfield9() ? 1 : 0) + (hasOrderRestatedReturnBitfield10() ? 1 : 0) + (hasOrderRestatedReturnBitfield11() ? 1 : 0) + (hasOrderRestatedReturnBitfield12() ? 1 : 0) + (hasOrderRestatedReturnBitfield13() ? 1 : 0) + (hasOrderRestatedReturnBitfield14() ? 1 : 0) + (hasOrderRestatedReturnBitfield15() ? 1 : 0) + (hasOrderRestatedReturnBitfield16() ? 1 : 0) + (hasOrderRestatedReturnBitfield17() ? 1 : 0) + (hasOrderRestatedReturnBitfield18() ? 1 : 0) + (hasOrderRestatedReturnBitfield19() ? 1 : 0) + (hasOrderRestatedReturnBitfield20() ? 1 : 0) + (hasOrderRestatedReturnBitfield21() ? 1 : 0) + (hasOrderRestatedReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasSymbolSfx() ? 8 : 0) + (hasCapacity() ? 1 : 0);
    }

    /**
     * Gets whether {@link #clearingFirm()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClearingFirm() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderRestatedReturnBitfield3() && orderRestatedReturnBitfield3OrderRestatedReturnBitfield3ClearingFirm());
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
        return 39 + (hasOrderRestatedReturnBitfield1() ? 1 : 0) + (hasOrderRestatedReturnBitfield2() ? 1 : 0) + (hasOrderRestatedReturnBitfield3() ? 1 : 0) + (hasOrderRestatedReturnBitfield4() ? 1 : 0) + (hasOrderRestatedReturnBitfield5() ? 1 : 0) + (hasOrderRestatedReturnBitfield6() ? 1 : 0) + (hasOrderRestatedReturnBitfield7() ? 1 : 0) + (hasOrderRestatedReturnBitfield8() ? 1 : 0) + (hasOrderRestatedReturnBitfield9() ? 1 : 0) + (hasOrderRestatedReturnBitfield10() ? 1 : 0) + (hasOrderRestatedReturnBitfield11() ? 1 : 0) + (hasOrderRestatedReturnBitfield12() ? 1 : 0) + (hasOrderRestatedReturnBitfield13() ? 1 : 0) + (hasOrderRestatedReturnBitfield14() ? 1 : 0) + (hasOrderRestatedReturnBitfield15() ? 1 : 0) + (hasOrderRestatedReturnBitfield16() ? 1 : 0) + (hasOrderRestatedReturnBitfield17() ? 1 : 0) + (hasOrderRestatedReturnBitfield18() ? 1 : 0) + (hasOrderRestatedReturnBitfield19() ? 1 : 0) + (hasOrderRestatedReturnBitfield20() ? 1 : 0) + (hasOrderRestatedReturnBitfield21() ? 1 : 0) + (hasOrderRestatedReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasSymbolSfx() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0);
    }

    /**
     * Gets whether {@link #clearingAccount()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClearingAccount() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderRestatedReturnBitfield3() && orderRestatedReturnBitfield3OrderRestatedReturnBitfield3ClearingAccount());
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
        return 39 + (hasOrderRestatedReturnBitfield1() ? 1 : 0) + (hasOrderRestatedReturnBitfield2() ? 1 : 0) + (hasOrderRestatedReturnBitfield3() ? 1 : 0) + (hasOrderRestatedReturnBitfield4() ? 1 : 0) + (hasOrderRestatedReturnBitfield5() ? 1 : 0) + (hasOrderRestatedReturnBitfield6() ? 1 : 0) + (hasOrderRestatedReturnBitfield7() ? 1 : 0) + (hasOrderRestatedReturnBitfield8() ? 1 : 0) + (hasOrderRestatedReturnBitfield9() ? 1 : 0) + (hasOrderRestatedReturnBitfield10() ? 1 : 0) + (hasOrderRestatedReturnBitfield11() ? 1 : 0) + (hasOrderRestatedReturnBitfield12() ? 1 : 0) + (hasOrderRestatedReturnBitfield13() ? 1 : 0) + (hasOrderRestatedReturnBitfield14() ? 1 : 0) + (hasOrderRestatedReturnBitfield15() ? 1 : 0) + (hasOrderRestatedReturnBitfield16() ? 1 : 0) + (hasOrderRestatedReturnBitfield17() ? 1 : 0) + (hasOrderRestatedReturnBitfield18() ? 1 : 0) + (hasOrderRestatedReturnBitfield19() ? 1 : 0) + (hasOrderRestatedReturnBitfield20() ? 1 : 0) + (hasOrderRestatedReturnBitfield21() ? 1 : 0) + (hasOrderRestatedReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasSymbolSfx() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0);
    }

    /**
     * Gets whether {@link #displayIndicator()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasDisplayIndicator() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderRestatedReturnBitfield3() && orderRestatedReturnBitfield3OrderRestatedReturnBitfield3DisplayIndicator());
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
        return 39 + (hasOrderRestatedReturnBitfield1() ? 1 : 0) + (hasOrderRestatedReturnBitfield2() ? 1 : 0) + (hasOrderRestatedReturnBitfield3() ? 1 : 0) + (hasOrderRestatedReturnBitfield4() ? 1 : 0) + (hasOrderRestatedReturnBitfield5() ? 1 : 0) + (hasOrderRestatedReturnBitfield6() ? 1 : 0) + (hasOrderRestatedReturnBitfield7() ? 1 : 0) + (hasOrderRestatedReturnBitfield8() ? 1 : 0) + (hasOrderRestatedReturnBitfield9() ? 1 : 0) + (hasOrderRestatedReturnBitfield10() ? 1 : 0) + (hasOrderRestatedReturnBitfield11() ? 1 : 0) + (hasOrderRestatedReturnBitfield12() ? 1 : 0) + (hasOrderRestatedReturnBitfield13() ? 1 : 0) + (hasOrderRestatedReturnBitfield14() ? 1 : 0) + (hasOrderRestatedReturnBitfield15() ? 1 : 0) + (hasOrderRestatedReturnBitfield16() ? 1 : 0) + (hasOrderRestatedReturnBitfield17() ? 1 : 0) + (hasOrderRestatedReturnBitfield18() ? 1 : 0) + (hasOrderRestatedReturnBitfield19() ? 1 : 0) + (hasOrderRestatedReturnBitfield20() ? 1 : 0) + (hasOrderRestatedReturnBitfield21() ? 1 : 0) + (hasOrderRestatedReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasSymbolSfx() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0);
    }

    /**
     * Gets whether {@link #maxFloor()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMaxFloor() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderRestatedReturnBitfield3() && orderRestatedReturnBitfield3OrderRestatedReturnBitfield3MaxFloor());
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
        return 39 + (hasOrderRestatedReturnBitfield1() ? 1 : 0) + (hasOrderRestatedReturnBitfield2() ? 1 : 0) + (hasOrderRestatedReturnBitfield3() ? 1 : 0) + (hasOrderRestatedReturnBitfield4() ? 1 : 0) + (hasOrderRestatedReturnBitfield5() ? 1 : 0) + (hasOrderRestatedReturnBitfield6() ? 1 : 0) + (hasOrderRestatedReturnBitfield7() ? 1 : 0) + (hasOrderRestatedReturnBitfield8() ? 1 : 0) + (hasOrderRestatedReturnBitfield9() ? 1 : 0) + (hasOrderRestatedReturnBitfield10() ? 1 : 0) + (hasOrderRestatedReturnBitfield11() ? 1 : 0) + (hasOrderRestatedReturnBitfield12() ? 1 : 0) + (hasOrderRestatedReturnBitfield13() ? 1 : 0) + (hasOrderRestatedReturnBitfield14() ? 1 : 0) + (hasOrderRestatedReturnBitfield15() ? 1 : 0) + (hasOrderRestatedReturnBitfield16() ? 1 : 0) + (hasOrderRestatedReturnBitfield17() ? 1 : 0) + (hasOrderRestatedReturnBitfield18() ? 1 : 0) + (hasOrderRestatedReturnBitfield19() ? 1 : 0) + (hasOrderRestatedReturnBitfield20() ? 1 : 0) + (hasOrderRestatedReturnBitfield21() ? 1 : 0) + (hasOrderRestatedReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasSymbolSfx() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0);
    }

    /**
     * Gets whether {@link #discretionAmount()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasDiscretionAmount() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderRestatedReturnBitfield3() && orderRestatedReturnBitfield3OrderRestatedReturnBitfield3DiscretionAmount());
    }

    /**
     * Discretion Amount
     *
     * @return the raw integer, the value times ten to the power of DISCRETION_AMOUNT_DECIMALS
     * @throws IllegalStateException when {@link #hasDiscretionAmount()} says it is not on the wire
     */
    public short discretionAmount() {
        if (!hasDiscretionAmount()) {
            throw new IllegalStateException("Discretion Amount is not on the wire");
        }
        return Codec.getShortLE(buffer, offset + offsetOfDiscretionAmount());
    }

    private int offsetOfDiscretionAmount() {
        return 39 + (hasOrderRestatedReturnBitfield1() ? 1 : 0) + (hasOrderRestatedReturnBitfield2() ? 1 : 0) + (hasOrderRestatedReturnBitfield3() ? 1 : 0) + (hasOrderRestatedReturnBitfield4() ? 1 : 0) + (hasOrderRestatedReturnBitfield5() ? 1 : 0) + (hasOrderRestatedReturnBitfield6() ? 1 : 0) + (hasOrderRestatedReturnBitfield7() ? 1 : 0) + (hasOrderRestatedReturnBitfield8() ? 1 : 0) + (hasOrderRestatedReturnBitfield9() ? 1 : 0) + (hasOrderRestatedReturnBitfield10() ? 1 : 0) + (hasOrderRestatedReturnBitfield11() ? 1 : 0) + (hasOrderRestatedReturnBitfield12() ? 1 : 0) + (hasOrderRestatedReturnBitfield13() ? 1 : 0) + (hasOrderRestatedReturnBitfield14() ? 1 : 0) + (hasOrderRestatedReturnBitfield15() ? 1 : 0) + (hasOrderRestatedReturnBitfield16() ? 1 : 0) + (hasOrderRestatedReturnBitfield17() ? 1 : 0) + (hasOrderRestatedReturnBitfield18() ? 1 : 0) + (hasOrderRestatedReturnBitfield19() ? 1 : 0) + (hasOrderRestatedReturnBitfield20() ? 1 : 0) + (hasOrderRestatedReturnBitfield21() ? 1 : 0) + (hasOrderRestatedReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasSymbolSfx() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0);
    }

    /**
     * Gets whether {@link #orderQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderQty() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderRestatedReturnBitfield3() && orderRestatedReturnBitfield3OrderRestatedReturnBitfield3OrderQty());
    }

    /**
     * Corresponds to OrderQty (38) in Cboe FIX. Order quantity. System limit is 999,999 shares.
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
        return 39 + (hasOrderRestatedReturnBitfield1() ? 1 : 0) + (hasOrderRestatedReturnBitfield2() ? 1 : 0) + (hasOrderRestatedReturnBitfield3() ? 1 : 0) + (hasOrderRestatedReturnBitfield4() ? 1 : 0) + (hasOrderRestatedReturnBitfield5() ? 1 : 0) + (hasOrderRestatedReturnBitfield6() ? 1 : 0) + (hasOrderRestatedReturnBitfield7() ? 1 : 0) + (hasOrderRestatedReturnBitfield8() ? 1 : 0) + (hasOrderRestatedReturnBitfield9() ? 1 : 0) + (hasOrderRestatedReturnBitfield10() ? 1 : 0) + (hasOrderRestatedReturnBitfield11() ? 1 : 0) + (hasOrderRestatedReturnBitfield12() ? 1 : 0) + (hasOrderRestatedReturnBitfield13() ? 1 : 0) + (hasOrderRestatedReturnBitfield14() ? 1 : 0) + (hasOrderRestatedReturnBitfield15() ? 1 : 0) + (hasOrderRestatedReturnBitfield16() ? 1 : 0) + (hasOrderRestatedReturnBitfield17() ? 1 : 0) + (hasOrderRestatedReturnBitfield18() ? 1 : 0) + (hasOrderRestatedReturnBitfield19() ? 1 : 0) + (hasOrderRestatedReturnBitfield20() ? 1 : 0) + (hasOrderRestatedReturnBitfield21() ? 1 : 0) + (hasOrderRestatedReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasSymbolSfx() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasDiscretionAmount() ? 2 : 0);
    }

    /**
     * Gets whether {@link #preventMatch()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPreventMatch() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderRestatedReturnBitfield3() && orderRestatedReturnBitfield3OrderRestatedReturnBitfield3PreventMatch());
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
        return 39 + (hasOrderRestatedReturnBitfield1() ? 1 : 0) + (hasOrderRestatedReturnBitfield2() ? 1 : 0) + (hasOrderRestatedReturnBitfield3() ? 1 : 0) + (hasOrderRestatedReturnBitfield4() ? 1 : 0) + (hasOrderRestatedReturnBitfield5() ? 1 : 0) + (hasOrderRestatedReturnBitfield6() ? 1 : 0) + (hasOrderRestatedReturnBitfield7() ? 1 : 0) + (hasOrderRestatedReturnBitfield8() ? 1 : 0) + (hasOrderRestatedReturnBitfield9() ? 1 : 0) + (hasOrderRestatedReturnBitfield10() ? 1 : 0) + (hasOrderRestatedReturnBitfield11() ? 1 : 0) + (hasOrderRestatedReturnBitfield12() ? 1 : 0) + (hasOrderRestatedReturnBitfield13() ? 1 : 0) + (hasOrderRestatedReturnBitfield14() ? 1 : 0) + (hasOrderRestatedReturnBitfield15() ? 1 : 0) + (hasOrderRestatedReturnBitfield16() ? 1 : 0) + (hasOrderRestatedReturnBitfield17() ? 1 : 0) + (hasOrderRestatedReturnBitfield18() ? 1 : 0) + (hasOrderRestatedReturnBitfield19() ? 1 : 0) + (hasOrderRestatedReturnBitfield20() ? 1 : 0) + (hasOrderRestatedReturnBitfield21() ? 1 : 0) + (hasOrderRestatedReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasSymbolSfx() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasDiscretionAmount() ? 2 : 0) + (hasOrderQty() ? 4 : 0);
    }

    /**
     * Gets whether {@link #origClOrdId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrigClOrdId() {
        return (numberOfReturnBitfields() >= 5L) && (hasOrderRestatedReturnBitfield5() && orderRestatedReturnBitfield5OrderRestatedReturnBitfield5OrigClOrdId());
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
        return 39 + (hasOrderRestatedReturnBitfield1() ? 1 : 0) + (hasOrderRestatedReturnBitfield2() ? 1 : 0) + (hasOrderRestatedReturnBitfield3() ? 1 : 0) + (hasOrderRestatedReturnBitfield4() ? 1 : 0) + (hasOrderRestatedReturnBitfield5() ? 1 : 0) + (hasOrderRestatedReturnBitfield6() ? 1 : 0) + (hasOrderRestatedReturnBitfield7() ? 1 : 0) + (hasOrderRestatedReturnBitfield8() ? 1 : 0) + (hasOrderRestatedReturnBitfield9() ? 1 : 0) + (hasOrderRestatedReturnBitfield10() ? 1 : 0) + (hasOrderRestatedReturnBitfield11() ? 1 : 0) + (hasOrderRestatedReturnBitfield12() ? 1 : 0) + (hasOrderRestatedReturnBitfield13() ? 1 : 0) + (hasOrderRestatedReturnBitfield14() ? 1 : 0) + (hasOrderRestatedReturnBitfield15() ? 1 : 0) + (hasOrderRestatedReturnBitfield16() ? 1 : 0) + (hasOrderRestatedReturnBitfield17() ? 1 : 0) + (hasOrderRestatedReturnBitfield18() ? 1 : 0) + (hasOrderRestatedReturnBitfield19() ? 1 : 0) + (hasOrderRestatedReturnBitfield20() ? 1 : 0) + (hasOrderRestatedReturnBitfield21() ? 1 : 0) + (hasOrderRestatedReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasSymbolSfx() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasDiscretionAmount() ? 2 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0);
    }

    /**
     * Gets whether {@link #leavesQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLeavesQty() {
        return (numberOfReturnBitfields() >= 5L) && (hasOrderRestatedReturnBitfield5() && orderRestatedReturnBitfield5OrderRestatedReturnBitfield5LeavesQty());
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
        return 39 + (hasOrderRestatedReturnBitfield1() ? 1 : 0) + (hasOrderRestatedReturnBitfield2() ? 1 : 0) + (hasOrderRestatedReturnBitfield3() ? 1 : 0) + (hasOrderRestatedReturnBitfield4() ? 1 : 0) + (hasOrderRestatedReturnBitfield5() ? 1 : 0) + (hasOrderRestatedReturnBitfield6() ? 1 : 0) + (hasOrderRestatedReturnBitfield7() ? 1 : 0) + (hasOrderRestatedReturnBitfield8() ? 1 : 0) + (hasOrderRestatedReturnBitfield9() ? 1 : 0) + (hasOrderRestatedReturnBitfield10() ? 1 : 0) + (hasOrderRestatedReturnBitfield11() ? 1 : 0) + (hasOrderRestatedReturnBitfield12() ? 1 : 0) + (hasOrderRestatedReturnBitfield13() ? 1 : 0) + (hasOrderRestatedReturnBitfield14() ? 1 : 0) + (hasOrderRestatedReturnBitfield15() ? 1 : 0) + (hasOrderRestatedReturnBitfield16() ? 1 : 0) + (hasOrderRestatedReturnBitfield17() ? 1 : 0) + (hasOrderRestatedReturnBitfield18() ? 1 : 0) + (hasOrderRestatedReturnBitfield19() ? 1 : 0) + (hasOrderRestatedReturnBitfield20() ? 1 : 0) + (hasOrderRestatedReturnBitfield21() ? 1 : 0) + (hasOrderRestatedReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasSymbolSfx() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasDiscretionAmount() ? 2 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0);
    }

    /**
     * Gets whether {@link #lastShares()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLastShares() {
        return (numberOfReturnBitfields() >= 5L) && (hasOrderRestatedReturnBitfield5() && orderRestatedReturnBitfield5OrderRestatedReturnBitfield5LastShares());
    }

    /**
     * Last Shares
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
        return 39 + (hasOrderRestatedReturnBitfield1() ? 1 : 0) + (hasOrderRestatedReturnBitfield2() ? 1 : 0) + (hasOrderRestatedReturnBitfield3() ? 1 : 0) + (hasOrderRestatedReturnBitfield4() ? 1 : 0) + (hasOrderRestatedReturnBitfield5() ? 1 : 0) + (hasOrderRestatedReturnBitfield6() ? 1 : 0) + (hasOrderRestatedReturnBitfield7() ? 1 : 0) + (hasOrderRestatedReturnBitfield8() ? 1 : 0) + (hasOrderRestatedReturnBitfield9() ? 1 : 0) + (hasOrderRestatedReturnBitfield10() ? 1 : 0) + (hasOrderRestatedReturnBitfield11() ? 1 : 0) + (hasOrderRestatedReturnBitfield12() ? 1 : 0) + (hasOrderRestatedReturnBitfield13() ? 1 : 0) + (hasOrderRestatedReturnBitfield14() ? 1 : 0) + (hasOrderRestatedReturnBitfield15() ? 1 : 0) + (hasOrderRestatedReturnBitfield16() ? 1 : 0) + (hasOrderRestatedReturnBitfield17() ? 1 : 0) + (hasOrderRestatedReturnBitfield18() ? 1 : 0) + (hasOrderRestatedReturnBitfield19() ? 1 : 0) + (hasOrderRestatedReturnBitfield20() ? 1 : 0) + (hasOrderRestatedReturnBitfield21() ? 1 : 0) + (hasOrderRestatedReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasSymbolSfx() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasDiscretionAmount() ? 2 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0);
    }

    /**
     * Gets whether {@link #lastPx()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLastPx() {
        return (numberOfReturnBitfields() >= 5L) && (hasOrderRestatedReturnBitfield5() && orderRestatedReturnBitfield5OrderRestatedReturnBitfield5LastPx());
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
        return 39 + (hasOrderRestatedReturnBitfield1() ? 1 : 0) + (hasOrderRestatedReturnBitfield2() ? 1 : 0) + (hasOrderRestatedReturnBitfield3() ? 1 : 0) + (hasOrderRestatedReturnBitfield4() ? 1 : 0) + (hasOrderRestatedReturnBitfield5() ? 1 : 0) + (hasOrderRestatedReturnBitfield6() ? 1 : 0) + (hasOrderRestatedReturnBitfield7() ? 1 : 0) + (hasOrderRestatedReturnBitfield8() ? 1 : 0) + (hasOrderRestatedReturnBitfield9() ? 1 : 0) + (hasOrderRestatedReturnBitfield10() ? 1 : 0) + (hasOrderRestatedReturnBitfield11() ? 1 : 0) + (hasOrderRestatedReturnBitfield12() ? 1 : 0) + (hasOrderRestatedReturnBitfield13() ? 1 : 0) + (hasOrderRestatedReturnBitfield14() ? 1 : 0) + (hasOrderRestatedReturnBitfield15() ? 1 : 0) + (hasOrderRestatedReturnBitfield16() ? 1 : 0) + (hasOrderRestatedReturnBitfield17() ? 1 : 0) + (hasOrderRestatedReturnBitfield18() ? 1 : 0) + (hasOrderRestatedReturnBitfield19() ? 1 : 0) + (hasOrderRestatedReturnBitfield20() ? 1 : 0) + (hasOrderRestatedReturnBitfield21() ? 1 : 0) + (hasOrderRestatedReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasSymbolSfx() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasDiscretionAmount() ? 2 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0);
    }

    /**
     * Gets whether {@link #displayPrice()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasDisplayPrice() {
        return (numberOfReturnBitfields() >= 5L) && (hasOrderRestatedReturnBitfield5() && orderRestatedReturnBitfield5OrderRestatedReturnBitfield5DisplayPrice());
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
        return 39 + (hasOrderRestatedReturnBitfield1() ? 1 : 0) + (hasOrderRestatedReturnBitfield2() ? 1 : 0) + (hasOrderRestatedReturnBitfield3() ? 1 : 0) + (hasOrderRestatedReturnBitfield4() ? 1 : 0) + (hasOrderRestatedReturnBitfield5() ? 1 : 0) + (hasOrderRestatedReturnBitfield6() ? 1 : 0) + (hasOrderRestatedReturnBitfield7() ? 1 : 0) + (hasOrderRestatedReturnBitfield8() ? 1 : 0) + (hasOrderRestatedReturnBitfield9() ? 1 : 0) + (hasOrderRestatedReturnBitfield10() ? 1 : 0) + (hasOrderRestatedReturnBitfield11() ? 1 : 0) + (hasOrderRestatedReturnBitfield12() ? 1 : 0) + (hasOrderRestatedReturnBitfield13() ? 1 : 0) + (hasOrderRestatedReturnBitfield14() ? 1 : 0) + (hasOrderRestatedReturnBitfield15() ? 1 : 0) + (hasOrderRestatedReturnBitfield16() ? 1 : 0) + (hasOrderRestatedReturnBitfield17() ? 1 : 0) + (hasOrderRestatedReturnBitfield18() ? 1 : 0) + (hasOrderRestatedReturnBitfield19() ? 1 : 0) + (hasOrderRestatedReturnBitfield20() ? 1 : 0) + (hasOrderRestatedReturnBitfield21() ? 1 : 0) + (hasOrderRestatedReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasSymbolSfx() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasDiscretionAmount() ? 2 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0);
    }

    /**
     * Gets whether {@link #workingPrice()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasWorkingPrice() {
        return (numberOfReturnBitfields() >= 5L) && (hasOrderRestatedReturnBitfield5() && orderRestatedReturnBitfield5OrderRestatedReturnBitfield5WorkingPrice());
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
        return 39 + (hasOrderRestatedReturnBitfield1() ? 1 : 0) + (hasOrderRestatedReturnBitfield2() ? 1 : 0) + (hasOrderRestatedReturnBitfield3() ? 1 : 0) + (hasOrderRestatedReturnBitfield4() ? 1 : 0) + (hasOrderRestatedReturnBitfield5() ? 1 : 0) + (hasOrderRestatedReturnBitfield6() ? 1 : 0) + (hasOrderRestatedReturnBitfield7() ? 1 : 0) + (hasOrderRestatedReturnBitfield8() ? 1 : 0) + (hasOrderRestatedReturnBitfield9() ? 1 : 0) + (hasOrderRestatedReturnBitfield10() ? 1 : 0) + (hasOrderRestatedReturnBitfield11() ? 1 : 0) + (hasOrderRestatedReturnBitfield12() ? 1 : 0) + (hasOrderRestatedReturnBitfield13() ? 1 : 0) + (hasOrderRestatedReturnBitfield14() ? 1 : 0) + (hasOrderRestatedReturnBitfield15() ? 1 : 0) + (hasOrderRestatedReturnBitfield16() ? 1 : 0) + (hasOrderRestatedReturnBitfield17() ? 1 : 0) + (hasOrderRestatedReturnBitfield18() ? 1 : 0) + (hasOrderRestatedReturnBitfield19() ? 1 : 0) + (hasOrderRestatedReturnBitfield20() ? 1 : 0) + (hasOrderRestatedReturnBitfield21() ? 1 : 0) + (hasOrderRestatedReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasSymbolSfx() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasDiscretionAmount() ? 2 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0);
    }

    /**
     * Gets whether {@link #baseLiquidityIndicator()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasBaseLiquidityIndicator() {
        return (numberOfReturnBitfields() >= 5L) && (hasOrderRestatedReturnBitfield5() && orderRestatedReturnBitfield5OrderRestatedReturnBitfield5BaseLiquidityIndicator());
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
        return 39 + (hasOrderRestatedReturnBitfield1() ? 1 : 0) + (hasOrderRestatedReturnBitfield2() ? 1 : 0) + (hasOrderRestatedReturnBitfield3() ? 1 : 0) + (hasOrderRestatedReturnBitfield4() ? 1 : 0) + (hasOrderRestatedReturnBitfield5() ? 1 : 0) + (hasOrderRestatedReturnBitfield6() ? 1 : 0) + (hasOrderRestatedReturnBitfield7() ? 1 : 0) + (hasOrderRestatedReturnBitfield8() ? 1 : 0) + (hasOrderRestatedReturnBitfield9() ? 1 : 0) + (hasOrderRestatedReturnBitfield10() ? 1 : 0) + (hasOrderRestatedReturnBitfield11() ? 1 : 0) + (hasOrderRestatedReturnBitfield12() ? 1 : 0) + (hasOrderRestatedReturnBitfield13() ? 1 : 0) + (hasOrderRestatedReturnBitfield14() ? 1 : 0) + (hasOrderRestatedReturnBitfield15() ? 1 : 0) + (hasOrderRestatedReturnBitfield16() ? 1 : 0) + (hasOrderRestatedReturnBitfield17() ? 1 : 0) + (hasOrderRestatedReturnBitfield18() ? 1 : 0) + (hasOrderRestatedReturnBitfield19() ? 1 : 0) + (hasOrderRestatedReturnBitfield20() ? 1 : 0) + (hasOrderRestatedReturnBitfield21() ? 1 : 0) + (hasOrderRestatedReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasSymbolSfx() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasDiscretionAmount() ? 2 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0);
    }

    /**
     * Gets whether {@link #expireTime()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasExpireTime() {
        return (numberOfReturnBitfields() >= 5L) && (hasOrderRestatedReturnBitfield5() && orderRestatedReturnBitfield5OrderRestatedReturnBitfield5ExpireTime());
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
        return 39 + (hasOrderRestatedReturnBitfield1() ? 1 : 0) + (hasOrderRestatedReturnBitfield2() ? 1 : 0) + (hasOrderRestatedReturnBitfield3() ? 1 : 0) + (hasOrderRestatedReturnBitfield4() ? 1 : 0) + (hasOrderRestatedReturnBitfield5() ? 1 : 0) + (hasOrderRestatedReturnBitfield6() ? 1 : 0) + (hasOrderRestatedReturnBitfield7() ? 1 : 0) + (hasOrderRestatedReturnBitfield8() ? 1 : 0) + (hasOrderRestatedReturnBitfield9() ? 1 : 0) + (hasOrderRestatedReturnBitfield10() ? 1 : 0) + (hasOrderRestatedReturnBitfield11() ? 1 : 0) + (hasOrderRestatedReturnBitfield12() ? 1 : 0) + (hasOrderRestatedReturnBitfield13() ? 1 : 0) + (hasOrderRestatedReturnBitfield14() ? 1 : 0) + (hasOrderRestatedReturnBitfield15() ? 1 : 0) + (hasOrderRestatedReturnBitfield16() ? 1 : 0) + (hasOrderRestatedReturnBitfield17() ? 1 : 0) + (hasOrderRestatedReturnBitfield18() ? 1 : 0) + (hasOrderRestatedReturnBitfield19() ? 1 : 0) + (hasOrderRestatedReturnBitfield20() ? 1 : 0) + (hasOrderRestatedReturnBitfield21() ? 1 : 0) + (hasOrderRestatedReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasSymbolSfx() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasDiscretionAmount() ? 2 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0);
    }

    /**
     * Gets whether {@link #secondaryOrderId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSecondaryOrderId() {
        return (numberOfReturnBitfields() >= 6L) && (hasOrderRestatedReturnBitfield6() && orderRestatedReturnBitfield6OrderRestatedReturnBitfield6SecondaryOrderId());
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
        return 39 + (hasOrderRestatedReturnBitfield1() ? 1 : 0) + (hasOrderRestatedReturnBitfield2() ? 1 : 0) + (hasOrderRestatedReturnBitfield3() ? 1 : 0) + (hasOrderRestatedReturnBitfield4() ? 1 : 0) + (hasOrderRestatedReturnBitfield5() ? 1 : 0) + (hasOrderRestatedReturnBitfield6() ? 1 : 0) + (hasOrderRestatedReturnBitfield7() ? 1 : 0) + (hasOrderRestatedReturnBitfield8() ? 1 : 0) + (hasOrderRestatedReturnBitfield9() ? 1 : 0) + (hasOrderRestatedReturnBitfield10() ? 1 : 0) + (hasOrderRestatedReturnBitfield11() ? 1 : 0) + (hasOrderRestatedReturnBitfield12() ? 1 : 0) + (hasOrderRestatedReturnBitfield13() ? 1 : 0) + (hasOrderRestatedReturnBitfield14() ? 1 : 0) + (hasOrderRestatedReturnBitfield15() ? 1 : 0) + (hasOrderRestatedReturnBitfield16() ? 1 : 0) + (hasOrderRestatedReturnBitfield17() ? 1 : 0) + (hasOrderRestatedReturnBitfield18() ? 1 : 0) + (hasOrderRestatedReturnBitfield19() ? 1 : 0) + (hasOrderRestatedReturnBitfield20() ? 1 : 0) + (hasOrderRestatedReturnBitfield21() ? 1 : 0) + (hasOrderRestatedReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasSymbolSfx() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasDiscretionAmount() ? 2 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0);
    }

    /**
     * Gets whether {@link #attributedQuote()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAttributedQuote() {
        return (numberOfReturnBitfields() >= 6L) && (hasOrderRestatedReturnBitfield6() && orderRestatedReturnBitfield6OrderRestatedReturnBitfield6AttributedQuote());
    }

    /**
     * Attributed Quote
     *
     * @return the value, or null when the protocol declares none for {@link #attributedQuoteRaw()}
     * @throws IllegalStateException when {@link #hasAttributedQuote()} says it is not on the wire
     */
    public AttributedQuote attributedQuote() {
        return AttributedQuote.get(attributedQuoteRaw());
    }

    /**
     * Attributed Quote
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasAttributedQuote()} says it is not on the wire
     */
    public char attributedQuoteRaw() {
        if (!hasAttributedQuote()) {
            throw new IllegalStateException("Attributed Quote is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfAttributedQuote()) & 0xFF);
    }

    private int offsetOfAttributedQuote() {
        return 39 + (hasOrderRestatedReturnBitfield1() ? 1 : 0) + (hasOrderRestatedReturnBitfield2() ? 1 : 0) + (hasOrderRestatedReturnBitfield3() ? 1 : 0) + (hasOrderRestatedReturnBitfield4() ? 1 : 0) + (hasOrderRestatedReturnBitfield5() ? 1 : 0) + (hasOrderRestatedReturnBitfield6() ? 1 : 0) + (hasOrderRestatedReturnBitfield7() ? 1 : 0) + (hasOrderRestatedReturnBitfield8() ? 1 : 0) + (hasOrderRestatedReturnBitfield9() ? 1 : 0) + (hasOrderRestatedReturnBitfield10() ? 1 : 0) + (hasOrderRestatedReturnBitfield11() ? 1 : 0) + (hasOrderRestatedReturnBitfield12() ? 1 : 0) + (hasOrderRestatedReturnBitfield13() ? 1 : 0) + (hasOrderRestatedReturnBitfield14() ? 1 : 0) + (hasOrderRestatedReturnBitfield15() ? 1 : 0) + (hasOrderRestatedReturnBitfield16() ? 1 : 0) + (hasOrderRestatedReturnBitfield17() ? 1 : 0) + (hasOrderRestatedReturnBitfield18() ? 1 : 0) + (hasOrderRestatedReturnBitfield19() ? 1 : 0) + (hasOrderRestatedReturnBitfield20() ? 1 : 0) + (hasOrderRestatedReturnBitfield21() ? 1 : 0) + (hasOrderRestatedReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasSymbolSfx() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasDiscretionAmount() ? 2 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0);
    }

    /**
     * Gets whether {@link #extExecInst()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasExtExecInst() {
        return (numberOfReturnBitfields() >= 6L) && (hasOrderRestatedReturnBitfield6() && orderRestatedReturnBitfield6OrderRestatedReturnBitfield6ExtExecInst());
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
        return 39 + (hasOrderRestatedReturnBitfield1() ? 1 : 0) + (hasOrderRestatedReturnBitfield2() ? 1 : 0) + (hasOrderRestatedReturnBitfield3() ? 1 : 0) + (hasOrderRestatedReturnBitfield4() ? 1 : 0) + (hasOrderRestatedReturnBitfield5() ? 1 : 0) + (hasOrderRestatedReturnBitfield6() ? 1 : 0) + (hasOrderRestatedReturnBitfield7() ? 1 : 0) + (hasOrderRestatedReturnBitfield8() ? 1 : 0) + (hasOrderRestatedReturnBitfield9() ? 1 : 0) + (hasOrderRestatedReturnBitfield10() ? 1 : 0) + (hasOrderRestatedReturnBitfield11() ? 1 : 0) + (hasOrderRestatedReturnBitfield12() ? 1 : 0) + (hasOrderRestatedReturnBitfield13() ? 1 : 0) + (hasOrderRestatedReturnBitfield14() ? 1 : 0) + (hasOrderRestatedReturnBitfield15() ? 1 : 0) + (hasOrderRestatedReturnBitfield16() ? 1 : 0) + (hasOrderRestatedReturnBitfield17() ? 1 : 0) + (hasOrderRestatedReturnBitfield18() ? 1 : 0) + (hasOrderRestatedReturnBitfield19() ? 1 : 0) + (hasOrderRestatedReturnBitfield20() ? 1 : 0) + (hasOrderRestatedReturnBitfield21() ? 1 : 0) + (hasOrderRestatedReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasSymbolSfx() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasDiscretionAmount() ? 2 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasAttributedQuote() ? 1 : 0);
    }

    /**
     * Gets whether {@link #echoText()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasEchoText() {
        return (numberOfReturnBitfields() >= 8L) && (hasOrderRestatedReturnBitfield8() && orderRestatedReturnBitfield8OrderRestatedReturnBitfield8EchoText());
    }

    /**
     * Echo Text
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasEchoText()} says it is not on the wire
     */
    public TextView echoText() {
        if (!hasEchoText()) {
            throw new IllegalStateException("Echo Text is not on the wire");
        }
        return echoTextView.wrap(buffer, offset + offsetOfEchoText());
    }

    private int offsetOfEchoText() {
        return 39 + (hasOrderRestatedReturnBitfield1() ? 1 : 0) + (hasOrderRestatedReturnBitfield2() ? 1 : 0) + (hasOrderRestatedReturnBitfield3() ? 1 : 0) + (hasOrderRestatedReturnBitfield4() ? 1 : 0) + (hasOrderRestatedReturnBitfield5() ? 1 : 0) + (hasOrderRestatedReturnBitfield6() ? 1 : 0) + (hasOrderRestatedReturnBitfield7() ? 1 : 0) + (hasOrderRestatedReturnBitfield8() ? 1 : 0) + (hasOrderRestatedReturnBitfield9() ? 1 : 0) + (hasOrderRestatedReturnBitfield10() ? 1 : 0) + (hasOrderRestatedReturnBitfield11() ? 1 : 0) + (hasOrderRestatedReturnBitfield12() ? 1 : 0) + (hasOrderRestatedReturnBitfield13() ? 1 : 0) + (hasOrderRestatedReturnBitfield14() ? 1 : 0) + (hasOrderRestatedReturnBitfield15() ? 1 : 0) + (hasOrderRestatedReturnBitfield16() ? 1 : 0) + (hasOrderRestatedReturnBitfield17() ? 1 : 0) + (hasOrderRestatedReturnBitfield18() ? 1 : 0) + (hasOrderRestatedReturnBitfield19() ? 1 : 0) + (hasOrderRestatedReturnBitfield20() ? 1 : 0) + (hasOrderRestatedReturnBitfield21() ? 1 : 0) + (hasOrderRestatedReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasSymbolSfx() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasDiscretionAmount() ? 2 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasExtExecInst() ? 1 : 0);
    }

    /**
     * Gets whether {@link #stopPx()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasStopPx() {
        return (numberOfReturnBitfields() >= 8L) && (hasOrderRestatedReturnBitfield8() && orderRestatedReturnBitfield8OrderRestatedReturnBitfield8StopPx());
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
        return 39 + (hasOrderRestatedReturnBitfield1() ? 1 : 0) + (hasOrderRestatedReturnBitfield2() ? 1 : 0) + (hasOrderRestatedReturnBitfield3() ? 1 : 0) + (hasOrderRestatedReturnBitfield4() ? 1 : 0) + (hasOrderRestatedReturnBitfield5() ? 1 : 0) + (hasOrderRestatedReturnBitfield6() ? 1 : 0) + (hasOrderRestatedReturnBitfield7() ? 1 : 0) + (hasOrderRestatedReturnBitfield8() ? 1 : 0) + (hasOrderRestatedReturnBitfield9() ? 1 : 0) + (hasOrderRestatedReturnBitfield10() ? 1 : 0) + (hasOrderRestatedReturnBitfield11() ? 1 : 0) + (hasOrderRestatedReturnBitfield12() ? 1 : 0) + (hasOrderRestatedReturnBitfield13() ? 1 : 0) + (hasOrderRestatedReturnBitfield14() ? 1 : 0) + (hasOrderRestatedReturnBitfield15() ? 1 : 0) + (hasOrderRestatedReturnBitfield16() ? 1 : 0) + (hasOrderRestatedReturnBitfield17() ? 1 : 0) + (hasOrderRestatedReturnBitfield18() ? 1 : 0) + (hasOrderRestatedReturnBitfield19() ? 1 : 0) + (hasOrderRestatedReturnBitfield20() ? 1 : 0) + (hasOrderRestatedReturnBitfield21() ? 1 : 0) + (hasOrderRestatedReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasSymbolSfx() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasDiscretionAmount() ? 2 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasExtExecInst() ? 1 : 0) + (hasEchoText() ? 64 : 0);
    }

    /**
     * Gets whether {@link #routingInst()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasRoutingInst() {
        return (numberOfReturnBitfields() >= 8L) && (hasOrderRestatedReturnBitfield8() && orderRestatedReturnBitfield8OrderRestatedReturnBitfield8RoutingInst());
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
        return 39 + (hasOrderRestatedReturnBitfield1() ? 1 : 0) + (hasOrderRestatedReturnBitfield2() ? 1 : 0) + (hasOrderRestatedReturnBitfield3() ? 1 : 0) + (hasOrderRestatedReturnBitfield4() ? 1 : 0) + (hasOrderRestatedReturnBitfield5() ? 1 : 0) + (hasOrderRestatedReturnBitfield6() ? 1 : 0) + (hasOrderRestatedReturnBitfield7() ? 1 : 0) + (hasOrderRestatedReturnBitfield8() ? 1 : 0) + (hasOrderRestatedReturnBitfield9() ? 1 : 0) + (hasOrderRestatedReturnBitfield10() ? 1 : 0) + (hasOrderRestatedReturnBitfield11() ? 1 : 0) + (hasOrderRestatedReturnBitfield12() ? 1 : 0) + (hasOrderRestatedReturnBitfield13() ? 1 : 0) + (hasOrderRestatedReturnBitfield14() ? 1 : 0) + (hasOrderRestatedReturnBitfield15() ? 1 : 0) + (hasOrderRestatedReturnBitfield16() ? 1 : 0) + (hasOrderRestatedReturnBitfield17() ? 1 : 0) + (hasOrderRestatedReturnBitfield18() ? 1 : 0) + (hasOrderRestatedReturnBitfield19() ? 1 : 0) + (hasOrderRestatedReturnBitfield20() ? 1 : 0) + (hasOrderRestatedReturnBitfield21() ? 1 : 0) + (hasOrderRestatedReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasSymbolSfx() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasDiscretionAmount() ? 2 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasExtExecInst() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0);
    }

    /**
     * Gets whether {@link #routStrategy()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasRoutStrategy() {
        return (numberOfReturnBitfields() >= 8L) && (hasOrderRestatedReturnBitfield8() && orderRestatedReturnBitfield8OrderRestatedReturnBitfield8RoutStrategy());
    }

    /**
     * Rout Strategy
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasRoutStrategy()} says it is not on the wire
     */
    public TextView routStrategy() {
        if (!hasRoutStrategy()) {
            throw new IllegalStateException("Rout Strategy is not on the wire");
        }
        return routStrategyView.wrap(buffer, offset + offsetOfRoutStrategy());
    }

    /**
     * Rout Strategy
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasRoutStrategy()} says it is not on the wire
     */
    public long routStrategyRaw() {
        if (!hasRoutStrategy()) {
            throw new IllegalStateException("Rout Strategy is not on the wire");
        }
        return Codec.getUnsigned6BE(buffer, offset + offsetOfRoutStrategy());
    }

    private int offsetOfRoutStrategy() {
        return 39 + (hasOrderRestatedReturnBitfield1() ? 1 : 0) + (hasOrderRestatedReturnBitfield2() ? 1 : 0) + (hasOrderRestatedReturnBitfield3() ? 1 : 0) + (hasOrderRestatedReturnBitfield4() ? 1 : 0) + (hasOrderRestatedReturnBitfield5() ? 1 : 0) + (hasOrderRestatedReturnBitfield6() ? 1 : 0) + (hasOrderRestatedReturnBitfield7() ? 1 : 0) + (hasOrderRestatedReturnBitfield8() ? 1 : 0) + (hasOrderRestatedReturnBitfield9() ? 1 : 0) + (hasOrderRestatedReturnBitfield10() ? 1 : 0) + (hasOrderRestatedReturnBitfield11() ? 1 : 0) + (hasOrderRestatedReturnBitfield12() ? 1 : 0) + (hasOrderRestatedReturnBitfield13() ? 1 : 0) + (hasOrderRestatedReturnBitfield14() ? 1 : 0) + (hasOrderRestatedReturnBitfield15() ? 1 : 0) + (hasOrderRestatedReturnBitfield16() ? 1 : 0) + (hasOrderRestatedReturnBitfield17() ? 1 : 0) + (hasOrderRestatedReturnBitfield18() ? 1 : 0) + (hasOrderRestatedReturnBitfield19() ? 1 : 0) + (hasOrderRestatedReturnBitfield20() ? 1 : 0) + (hasOrderRestatedReturnBitfield21() ? 1 : 0) + (hasOrderRestatedReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasSymbolSfx() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasDiscretionAmount() ? 2 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasExtExecInst() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0);
    }

    /**
     * Gets whether {@link #routeDeliveryMethod()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasRouteDeliveryMethod() {
        return (numberOfReturnBitfields() >= 8L) && (hasOrderRestatedReturnBitfield8() && orderRestatedReturnBitfield8OrderRestatedReturnBitfield8RouteDeliveryMethod());
    }

    /**
     * Route Delivery Method
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasRouteDeliveryMethod()} says it is not on the wire
     */
    public TextView routeDeliveryMethod() {
        if (!hasRouteDeliveryMethod()) {
            throw new IllegalStateException("Route Delivery Method is not on the wire");
        }
        return routeDeliveryMethodView.wrap(buffer, offset + offsetOfRouteDeliveryMethod());
    }

    /**
     * Route Delivery Method
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasRouteDeliveryMethod()} says it is not on the wire
     */
    public long routeDeliveryMethodRaw() {
        if (!hasRouteDeliveryMethod()) {
            throw new IllegalStateException("Route Delivery Method is not on the wire");
        }
        return Codec.getUnsigned3BE(buffer, offset + offsetOfRouteDeliveryMethod());
    }

    private int offsetOfRouteDeliveryMethod() {
        return 39 + (hasOrderRestatedReturnBitfield1() ? 1 : 0) + (hasOrderRestatedReturnBitfield2() ? 1 : 0) + (hasOrderRestatedReturnBitfield3() ? 1 : 0) + (hasOrderRestatedReturnBitfield4() ? 1 : 0) + (hasOrderRestatedReturnBitfield5() ? 1 : 0) + (hasOrderRestatedReturnBitfield6() ? 1 : 0) + (hasOrderRestatedReturnBitfield7() ? 1 : 0) + (hasOrderRestatedReturnBitfield8() ? 1 : 0) + (hasOrderRestatedReturnBitfield9() ? 1 : 0) + (hasOrderRestatedReturnBitfield10() ? 1 : 0) + (hasOrderRestatedReturnBitfield11() ? 1 : 0) + (hasOrderRestatedReturnBitfield12() ? 1 : 0) + (hasOrderRestatedReturnBitfield13() ? 1 : 0) + (hasOrderRestatedReturnBitfield14() ? 1 : 0) + (hasOrderRestatedReturnBitfield15() ? 1 : 0) + (hasOrderRestatedReturnBitfield16() ? 1 : 0) + (hasOrderRestatedReturnBitfield17() ? 1 : 0) + (hasOrderRestatedReturnBitfield18() ? 1 : 0) + (hasOrderRestatedReturnBitfield19() ? 1 : 0) + (hasOrderRestatedReturnBitfield20() ? 1 : 0) + (hasOrderRestatedReturnBitfield21() ? 1 : 0) + (hasOrderRestatedReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasSymbolSfx() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasDiscretionAmount() ? 2 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasExtExecInst() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0);
    }

    /**
     * Gets whether {@link #exDestination()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasExDestination() {
        return (numberOfReturnBitfields() >= 8L) && (hasOrderRestatedReturnBitfield8() && orderRestatedReturnBitfield8OrderRestatedReturnBitfield8ExDestination());
    }

    /**
     * Ex Destination
     *
     * @return the value, or null when the protocol declares none for {@link #exDestinationRaw()}
     * @throws IllegalStateException when {@link #hasExDestination()} says it is not on the wire
     */
    public ExDestination exDestination() {
        return ExDestination.get(exDestinationRaw());
    }

    /**
     * Ex Destination
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasExDestination()} says it is not on the wire
     */
    public char exDestinationRaw() {
        if (!hasExDestination()) {
            throw new IllegalStateException("Ex Destination is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfExDestination()) & 0xFF);
    }

    private int offsetOfExDestination() {
        return 39 + (hasOrderRestatedReturnBitfield1() ? 1 : 0) + (hasOrderRestatedReturnBitfield2() ? 1 : 0) + (hasOrderRestatedReturnBitfield3() ? 1 : 0) + (hasOrderRestatedReturnBitfield4() ? 1 : 0) + (hasOrderRestatedReturnBitfield5() ? 1 : 0) + (hasOrderRestatedReturnBitfield6() ? 1 : 0) + (hasOrderRestatedReturnBitfield7() ? 1 : 0) + (hasOrderRestatedReturnBitfield8() ? 1 : 0) + (hasOrderRestatedReturnBitfield9() ? 1 : 0) + (hasOrderRestatedReturnBitfield10() ? 1 : 0) + (hasOrderRestatedReturnBitfield11() ? 1 : 0) + (hasOrderRestatedReturnBitfield12() ? 1 : 0) + (hasOrderRestatedReturnBitfield13() ? 1 : 0) + (hasOrderRestatedReturnBitfield14() ? 1 : 0) + (hasOrderRestatedReturnBitfield15() ? 1 : 0) + (hasOrderRestatedReturnBitfield16() ? 1 : 0) + (hasOrderRestatedReturnBitfield17() ? 1 : 0) + (hasOrderRestatedReturnBitfield18() ? 1 : 0) + (hasOrderRestatedReturnBitfield19() ? 1 : 0) + (hasOrderRestatedReturnBitfield20() ? 1 : 0) + (hasOrderRestatedReturnBitfield21() ? 1 : 0) + (hasOrderRestatedReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasSymbolSfx() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasDiscretionAmount() ? 2 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasExtExecInst() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0);
    }

    /**
     * Gets whether {@link #cmcMatchQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCmcMatchQty() {
        return (numberOfReturnBitfields() >= 19L) && (hasOrderRestatedReturnBitfield19() && orderRestatedReturnBitfield19OrderRestatedReturnBitfield19CmcMatchQty());
    }

    /**
     * Cmc Match Qty
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasCmcMatchQty()} says it is not on the wire
     */
    public long cmcMatchQty() {
        if (!hasCmcMatchQty()) {
            throw new IllegalStateException("Cmc Match Qty is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfCmcMatchQty()) & 0xFFFFFFFFL;
    }

    private int offsetOfCmcMatchQty() {
        return 39 + (hasOrderRestatedReturnBitfield1() ? 1 : 0) + (hasOrderRestatedReturnBitfield2() ? 1 : 0) + (hasOrderRestatedReturnBitfield3() ? 1 : 0) + (hasOrderRestatedReturnBitfield4() ? 1 : 0) + (hasOrderRestatedReturnBitfield5() ? 1 : 0) + (hasOrderRestatedReturnBitfield6() ? 1 : 0) + (hasOrderRestatedReturnBitfield7() ? 1 : 0) + (hasOrderRestatedReturnBitfield8() ? 1 : 0) + (hasOrderRestatedReturnBitfield9() ? 1 : 0) + (hasOrderRestatedReturnBitfield10() ? 1 : 0) + (hasOrderRestatedReturnBitfield11() ? 1 : 0) + (hasOrderRestatedReturnBitfield12() ? 1 : 0) + (hasOrderRestatedReturnBitfield13() ? 1 : 0) + (hasOrderRestatedReturnBitfield14() ? 1 : 0) + (hasOrderRestatedReturnBitfield15() ? 1 : 0) + (hasOrderRestatedReturnBitfield16() ? 1 : 0) + (hasOrderRestatedReturnBitfield17() ? 1 : 0) + (hasOrderRestatedReturnBitfield18() ? 1 : 0) + (hasOrderRestatedReturnBitfield19() ? 1 : 0) + (hasOrderRestatedReturnBitfield20() ? 1 : 0) + (hasOrderRestatedReturnBitfield21() ? 1 : 0) + (hasOrderRestatedReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasSymbolSfx() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasDiscretionAmount() ? 2 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasExtExecInst() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0);
    }

    /**
     * Gets whether {@link #stepUpAmount()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasStepUpAmount() {
        return (numberOfReturnBitfields() >= 19L) && (hasOrderRestatedReturnBitfield19() && orderRestatedReturnBitfield19OrderRestatedReturnBitfield19StepUpAmount());
    }

    /**
     * Step Up Amount
     *
     * @return the raw integer, the value times ten to the power of STEP_UP_AMOUNT_DECIMALS
     * @throws IllegalStateException when {@link #hasStepUpAmount()} says it is not on the wire
     */
    public long stepUpAmount() {
        if (!hasStepUpAmount()) {
            throw new IllegalStateException("Step Up Amount is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfStepUpAmount());
    }

    private int offsetOfStepUpAmount() {
        return 39 + (hasOrderRestatedReturnBitfield1() ? 1 : 0) + (hasOrderRestatedReturnBitfield2() ? 1 : 0) + (hasOrderRestatedReturnBitfield3() ? 1 : 0) + (hasOrderRestatedReturnBitfield4() ? 1 : 0) + (hasOrderRestatedReturnBitfield5() ? 1 : 0) + (hasOrderRestatedReturnBitfield6() ? 1 : 0) + (hasOrderRestatedReturnBitfield7() ? 1 : 0) + (hasOrderRestatedReturnBitfield8() ? 1 : 0) + (hasOrderRestatedReturnBitfield9() ? 1 : 0) + (hasOrderRestatedReturnBitfield10() ? 1 : 0) + (hasOrderRestatedReturnBitfield11() ? 1 : 0) + (hasOrderRestatedReturnBitfield12() ? 1 : 0) + (hasOrderRestatedReturnBitfield13() ? 1 : 0) + (hasOrderRestatedReturnBitfield14() ? 1 : 0) + (hasOrderRestatedReturnBitfield15() ? 1 : 0) + (hasOrderRestatedReturnBitfield16() ? 1 : 0) + (hasOrderRestatedReturnBitfield17() ? 1 : 0) + (hasOrderRestatedReturnBitfield18() ? 1 : 0) + (hasOrderRestatedReturnBitfield19() ? 1 : 0) + (hasOrderRestatedReturnBitfield20() ? 1 : 0) + (hasOrderRestatedReturnBitfield21() ? 1 : 0) + (hasOrderRestatedReturnBitfield22() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPegDifference() ? 8 : 0) + (hasPrice() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbol() ? 8 : 0) + (hasSymbolSfx() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasDiscretionAmount() ? 2 : 0) + (hasOrderQty() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasExtExecInst() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasCmcMatchQty() ? 4 : 0);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactionTime=").append(transactionTime());
        builder.append(", clOrdId=").append(clOrdId());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        RestatementReason restatementReason = restatementReason();
        if (restatementReason == null) {
            builder.append(", restatementReason=").append(restatementReasonRaw());
        }
        else {
            builder.append(", restatementReason=").append(restatementReason.name());
        }
        builder.append(", numberOfReturnBitfields=").append(numberOfReturnBitfields());
        if (hasOrderRestatedReturnBitfield1()) {
            builder.append(", orderRestatedReturnBitfield1=").append(orderRestatedReturnBitfield1());
        }
        if (hasOrderRestatedReturnBitfield2()) {
            builder.append(", orderRestatedReturnBitfield2=").append(orderRestatedReturnBitfield2());
        }
        if (hasOrderRestatedReturnBitfield3()) {
            builder.append(", orderRestatedReturnBitfield3=").append(orderRestatedReturnBitfield3());
        }
        if (hasOrderRestatedReturnBitfield4()) {
            builder.append(", orderRestatedReturnBitfield4=").append(orderRestatedReturnBitfield4());
        }
        if (hasOrderRestatedReturnBitfield5()) {
            builder.append(", orderRestatedReturnBitfield5=").append(orderRestatedReturnBitfield5());
        }
        if (hasOrderRestatedReturnBitfield6()) {
            builder.append(", orderRestatedReturnBitfield6=").append(orderRestatedReturnBitfield6());
        }
        if (hasOrderRestatedReturnBitfield7()) {
            builder.append(", orderRestatedReturnBitfield7=").append(orderRestatedReturnBitfield7());
        }
        if (hasOrderRestatedReturnBitfield8()) {
            builder.append(", orderRestatedReturnBitfield8=").append(orderRestatedReturnBitfield8());
        }
        if (hasOrderRestatedReturnBitfield9()) {
            builder.append(", orderRestatedReturnBitfield9=").append(orderRestatedReturnBitfield9());
        }
        if (hasOrderRestatedReturnBitfield10()) {
            builder.append(", orderRestatedReturnBitfield10=").append(orderRestatedReturnBitfield10());
        }
        if (hasOrderRestatedReturnBitfield11()) {
            builder.append(", orderRestatedReturnBitfield11=").append(orderRestatedReturnBitfield11());
        }
        if (hasOrderRestatedReturnBitfield12()) {
            builder.append(", orderRestatedReturnBitfield12=").append(orderRestatedReturnBitfield12());
        }
        if (hasOrderRestatedReturnBitfield13()) {
            builder.append(", orderRestatedReturnBitfield13=").append(orderRestatedReturnBitfield13());
        }
        if (hasOrderRestatedReturnBitfield14()) {
            builder.append(", orderRestatedReturnBitfield14=").append(orderRestatedReturnBitfield14());
        }
        if (hasOrderRestatedReturnBitfield15()) {
            builder.append(", orderRestatedReturnBitfield15=").append(orderRestatedReturnBitfield15());
        }
        if (hasOrderRestatedReturnBitfield16()) {
            builder.append(", orderRestatedReturnBitfield16=").append(orderRestatedReturnBitfield16());
        }
        if (hasOrderRestatedReturnBitfield17()) {
            builder.append(", orderRestatedReturnBitfield17=").append(orderRestatedReturnBitfield17());
        }
        if (hasOrderRestatedReturnBitfield18()) {
            builder.append(", orderRestatedReturnBitfield18=").append(orderRestatedReturnBitfield18());
        }
        if (hasOrderRestatedReturnBitfield19()) {
            builder.append(", orderRestatedReturnBitfield19=").append(orderRestatedReturnBitfield19());
        }
        if (hasOrderRestatedReturnBitfield20()) {
            builder.append(", orderRestatedReturnBitfield20=").append(orderRestatedReturnBitfield20());
        }
        if (hasOrderRestatedReturnBitfield21()) {
            builder.append(", orderRestatedReturnBitfield21=").append(orderRestatedReturnBitfield21());
        }
        if (hasOrderRestatedReturnBitfield22()) {
            builder.append(", orderRestatedReturnBitfield22=").append(orderRestatedReturnBitfield22());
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
        if (hasSymbolSfx()) {
            builder.append(", symbolSfx=").append(symbolSfx());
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
        if (hasDiscretionAmount()) {
            builder.append(", discretionAmount=").append(discretionAmount());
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
        if (hasAttributedQuote()) {
            AttributedQuote attributedQuote = attributedQuote();
            if (attributedQuote == null) {
                builder.append(", attributedQuote=").append(attributedQuoteRaw());
            }
            else {
                builder.append(", attributedQuote=").append(attributedQuote.name());
            }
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
        if (hasEchoText()) {
            builder.append(", echoText=").append(echoText());
        }
        if (hasStopPx()) {
            builder.append(", stopPx=").append(stopPx());
        }
        if (hasRoutingInst()) {
            builder.append(", routingInst=").append(routingInst());
        }
        if (hasRoutStrategy()) {
            builder.append(", routStrategy=").append(routStrategy());
        }
        if (hasRouteDeliveryMethod()) {
            builder.append(", routeDeliveryMethod=").append(routeDeliveryMethod());
        }
        if (hasExDestination()) {
            ExDestination exDestination = exDestination();
            if (exDestination == null) {
                builder.append(", exDestination=").append(exDestinationRaw());
            }
            else {
                builder.append(", exDestination=").append(exDestination.name());
            }
        }
        if (hasCmcMatchQty()) {
            builder.append(", cmcMatchQty=").append(cmcMatchQty());
        }
        if (hasStepUpAmount()) {
            builder.append(", stepUpAmount=").append(stepUpAmount());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
