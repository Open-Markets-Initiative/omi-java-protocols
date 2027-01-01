package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.messages.application;

import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.AttributedQuote;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.BaseLiquidityIndicator;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.CancelReason;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.Capacity;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.ComboOrder;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.Compression;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.CrossExclusionIndicator;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.DisplayIndicator;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.ExDestination;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.ExecInst;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.FloorRoutingInst;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.Held;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.MultiClassSprd;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.OpenClose;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.OrdType;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.PriceType;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.PutOrCall;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.Side;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.StrategyId;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.Subreason;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.TimeInForce;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.types.Codec;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.types.Flyweight;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.types.Message;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.types.TextView;

/**
 * Represents the OrderCancelledMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Order Cancelled Message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderCancelledMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Cancelled Message";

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
     * Where {@link #orderCancelledReturnBitfield1()} starts, from the message's start.
     */
    public static final int ORDER_CANCELLED_RETURN_BITFIELD_1_OFFSET = 31;

    /**
     * The decimal places of {@link #priceLong()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_LONG_DECIMALS = 4;

    /**
     * The decimal places of {@link #strikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int STRIKE_PRICE_DECIMALS = 4;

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

    private final TextView clOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView symbolLongView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView accountView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView clearingFirmView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView clearingAccountView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView preventMatchView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView origClOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView echoTextView = new TextView(64, (byte) '\u0000', false, true);

    private final TextView routingInstView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView routStrategyView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView routeDeliveryMethodView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView marketingFeeCodeView = new TextView(2, (byte) '\u0000', false, true);

    private final TextView targetPartyIdView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView crossIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView giveUpFirmIdView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView routingFirmIdView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView clearingOptionalDataView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView equityPartyIdView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView frequentTraderIdView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView floorDestinationView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView orderOriginView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView crossInitiatorView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView crossOnBehalfOfIdView = new TextView(4, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderCancelledMessage() {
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
        if (hasOrderCancelledReturnBitfield1()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderCancelledReturnBitfield2()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderCancelledReturnBitfield3()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderCancelledReturnBitfield4()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderCancelledReturnBitfield5()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderCancelledReturnBitfield6()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderCancelledReturnBitfield7()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderCancelledReturnBitfield8()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderCancelledReturnBitfield9()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderCancelledReturnBitfield10()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderCancelledReturnBitfield11()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderCancelledReturnBitfield12()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderCancelledReturnBitfield13()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderCancelledReturnBitfield14()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderCancelledReturnBitfield15()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderCancelledReturnBitfield16()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderCancelledReturnBitfield17()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderCancelledReturnBitfield18()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderCancelledReturnBitfield19()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderCancelledReturnBitfield20()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderCancelledReturnBitfield21()) {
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
        if (hasPriceLong()) {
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
        if (hasSymbolLong()) {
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
        if (hasOrderQtyLong()) {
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
        if (hasMaturityDate()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasStrikePrice()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasPutOrCall()) {
            length += 1;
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
        if (hasCorrectedSize()) {
            length += 4;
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
        if (hasContraCapacity()) {
            length += 1;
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
        if (hasMarketingFeeCode()) {
            length += 2;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTargetPartyId()) {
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
        if (hasCmtaNumber()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCrossId()) {
            length += 20;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasAllocQty()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasGiveUpFirmId()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasRoutingFirmId()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCrossExclusionIndicator()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasClearingOptionalData()) {
            length += 16;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasEquityPartyId()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasFrequentTraderId()) {
            length += 6;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasComboOrder()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCompression()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasFloorDestination()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasFloorRoutingInst()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasMultiClassSprd()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderOrigin()) {
            length += 3;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasPriceType()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasStrategyId()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCrossInitiator()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasSubreason()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasHeld()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasCrossOnBehalfOfId()) {
            length += 4;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasStopPxType()) {
            length += 1;
        }
        return (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Report send time (for audit).
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactionTime() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_TIME_OFFSET);
    }

    /**
     * Corresponds to ClOrdID (11) in Cboe FIX. ID chosen by the client. Characters in the ASCII range 33-126 are allowed, except for comma, semicolon, pipe, the ‘at’ symbol (@) and double quotes. If the ClOrdID matches a live order, the order will be rejected as duplicate. Note: Cboe only enforces uniqueness of ClOrdID values among currently live orders, which includes long-lived, persisting GTC/GTD orders. However, we strongly recommend that you keep your ClOrdID values unique.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clOrdId() {
        return clOrdIdView.wrap(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * Reason for the order cancellation. See Order Reason Codes for a list of possible reasons.
     *
     * @return the value, or null when the protocol declares none for {@link #cancelReasonRaw()}
     */
    public CancelReason cancelReason() {
        return CancelReason.get(cancelReasonRaw());
    }

    /**
     * Reason for the order cancellation. See Order Reason Codes for a list of possible reasons.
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
     * Gets whether {@link #orderCancelledReturnBitfield1()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderCancelledReturnBitfield1() {
        return numberOfReturnBitfields() >= 1L;
    }

    /**
     * BitSet OrderCancelled byte 1.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderCancelledReturnBitfield1()} says it is not on the wire
     */
    public byte orderCancelledReturnBitfield1() {
        if (!hasOrderCancelledReturnBitfield1()) {
            throw new IllegalStateException("Order Cancelled Return Bitfield 1 is not on the wire");
        }
        return buffer.getByte(offset + ORDER_CANCELLED_RETURN_BITFIELD_1_OFFSET);
    }

    /**
     * Order Cancelled Return Bitfield 1 Side
     *
     * @return bit 0 of {@link #orderCancelledReturnBitfield1()}
     */
    public boolean orderCancelledReturnBitfield1OrderCancelledReturnBitfield1Side() {
        return (orderCancelledReturnBitfield1() & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 1 Peg Difference
     *
     * @return bit 1 of {@link #orderCancelledReturnBitfield1()}
     */
    public boolean orderCancelledReturnBitfield1OrderCancelledReturnBitfield1PegDifference() {
        return ((orderCancelledReturnBitfield1() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 1 Price
     *
     * @return bit 2 of {@link #orderCancelledReturnBitfield1()}
     */
    public boolean orderCancelledReturnBitfield1OrderCancelledReturnBitfield1Price() {
        return ((orderCancelledReturnBitfield1() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 1 Exec Inst
     *
     * @return bit 3 of {@link #orderCancelledReturnBitfield1()}
     */
    public boolean orderCancelledReturnBitfield1OrderCancelledReturnBitfield1ExecInst() {
        return ((orderCancelledReturnBitfield1() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 1 Ord Type
     *
     * @return bit 4 of {@link #orderCancelledReturnBitfield1()}
     */
    public boolean orderCancelledReturnBitfield1OrderCancelledReturnBitfield1OrdType() {
        return ((orderCancelledReturnBitfield1() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 1 Time In Force
     *
     * @return bit 5 of {@link #orderCancelledReturnBitfield1()}
     */
    public boolean orderCancelledReturnBitfield1OrderCancelledReturnBitfield1TimeInForce() {
        return ((orderCancelledReturnBitfield1() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 1 Min Qty
     *
     * @return bit 6 of {@link #orderCancelledReturnBitfield1()}
     */
    public boolean orderCancelledReturnBitfield1OrderCancelledReturnBitfield1MinQty() {
        return ((orderCancelledReturnBitfield1() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 1 Reserved
     *
     * @return bit 7 of {@link #orderCancelledReturnBitfield1()}
     */
    public boolean orderCancelledReturnBitfield1OrderCancelledReturnBitfield1Reserved() {
        return ((orderCancelledReturnBitfield1() >>> 7) & 1L) != 0L;
    }

    /**
     * Gets whether {@link #orderCancelledReturnBitfield2()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderCancelledReturnBitfield2() {
        return numberOfReturnBitfields() >= 2L;
    }

    /**
     * BitSet OrderCancelled byte 2.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderCancelledReturnBitfield2()} says it is not on the wire
     */
    public byte orderCancelledReturnBitfield2() {
        if (!hasOrderCancelledReturnBitfield2()) {
            throw new IllegalStateException("Order Cancelled Return Bitfield 2 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderCancelledReturnBitfield2());
    }

    /**
     * Order Cancelled Return Bitfield 2 Symbol
     *
     * @return bit 0 of {@link #orderCancelledReturnBitfield2()}
     */
    public boolean orderCancelledReturnBitfield2OrderCancelledReturnBitfield2Symbol() {
        return (orderCancelledReturnBitfield2() & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 2 Symbol Sfx
     *
     * @return bit 1 of {@link #orderCancelledReturnBitfield2()}
     */
    public boolean orderCancelledReturnBitfield2OrderCancelledReturnBitfield2SymbolSfx() {
        return ((orderCancelledReturnBitfield2() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 2 Currency
     *
     * @return bit 2 of {@link #orderCancelledReturnBitfield2()}
     */
    public boolean orderCancelledReturnBitfield2OrderCancelledReturnBitfield2Currency() {
        return ((orderCancelledReturnBitfield2() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 2 Id Source
     *
     * @return bit 3 of {@link #orderCancelledReturnBitfield2()}
     */
    public boolean orderCancelledReturnBitfield2OrderCancelledReturnBitfield2IdSource() {
        return ((orderCancelledReturnBitfield2() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 2 Security Id
     *
     * @return bit 4 of {@link #orderCancelledReturnBitfield2()}
     */
    public boolean orderCancelledReturnBitfield2OrderCancelledReturnBitfield2SecurityId() {
        return ((orderCancelledReturnBitfield2() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 2 Security Exchange
     *
     * @return bit 5 of {@link #orderCancelledReturnBitfield2()}
     */
    public boolean orderCancelledReturnBitfield2OrderCancelledReturnBitfield2SecurityExchange() {
        return ((orderCancelledReturnBitfield2() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 2 Capacity
     *
     * @return bit 6 of {@link #orderCancelledReturnBitfield2()}
     */
    public boolean orderCancelledReturnBitfield2OrderCancelledReturnBitfield2Capacity() {
        return ((orderCancelledReturnBitfield2() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 2 Contra Trader
     *
     * @return bit 7 of {@link #orderCancelledReturnBitfield2()}
     */
    public boolean orderCancelledReturnBitfield2OrderCancelledReturnBitfield2ContraTrader() {
        return ((orderCancelledReturnBitfield2() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderCancelledReturnBitfield2() {
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderCancelledReturnBitfield3()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderCancelledReturnBitfield3() {
        return numberOfReturnBitfields() >= 3L;
    }

    /**
     * BitSet OrderCancelled byte 3.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderCancelledReturnBitfield3()} says it is not on the wire
     */
    public byte orderCancelledReturnBitfield3() {
        if (!hasOrderCancelledReturnBitfield3()) {
            throw new IllegalStateException("Order Cancelled Return Bitfield 3 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderCancelledReturnBitfield3());
    }

    /**
     * Order Cancelled Return Bitfield 3 Account
     *
     * @return bit 0 of {@link #orderCancelledReturnBitfield3()}
     */
    public boolean orderCancelledReturnBitfield3OrderCancelledReturnBitfield3Account() {
        return (orderCancelledReturnBitfield3() & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 3 Clearing Firm
     *
     * @return bit 1 of {@link #orderCancelledReturnBitfield3()}
     */
    public boolean orderCancelledReturnBitfield3OrderCancelledReturnBitfield3ClearingFirm() {
        return ((orderCancelledReturnBitfield3() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 3 Clearing Account
     *
     * @return bit 2 of {@link #orderCancelledReturnBitfield3()}
     */
    public boolean orderCancelledReturnBitfield3OrderCancelledReturnBitfield3ClearingAccount() {
        return ((orderCancelledReturnBitfield3() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 3 Display Indicator
     *
     * @return bit 3 of {@link #orderCancelledReturnBitfield3()}
     */
    public boolean orderCancelledReturnBitfield3OrderCancelledReturnBitfield3DisplayIndicator() {
        return ((orderCancelledReturnBitfield3() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 3 Max Floor
     *
     * @return bit 4 of {@link #orderCancelledReturnBitfield3()}
     */
    public boolean orderCancelledReturnBitfield3OrderCancelledReturnBitfield3MaxFloor() {
        return ((orderCancelledReturnBitfield3() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 3 Discretion Amount
     *
     * @return bit 5 of {@link #orderCancelledReturnBitfield3()}
     */
    public boolean orderCancelledReturnBitfield3OrderCancelledReturnBitfield3DiscretionAmount() {
        return ((orderCancelledReturnBitfield3() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 3 Order Qty
     *
     * @return bit 6 of {@link #orderCancelledReturnBitfield3()}
     */
    public boolean orderCancelledReturnBitfield3OrderCancelledReturnBitfield3OrderQty() {
        return ((orderCancelledReturnBitfield3() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 3 Prevent Match
     *
     * @return bit 7 of {@link #orderCancelledReturnBitfield3()}
     */
    public boolean orderCancelledReturnBitfield3OrderCancelledReturnBitfield3PreventMatch() {
        return ((orderCancelledReturnBitfield3() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderCancelledReturnBitfield3() {
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderCancelledReturnBitfield4()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderCancelledReturnBitfield4() {
        return numberOfReturnBitfields() >= 4L;
    }

    /**
     * BitSet OrderCancelled byte 4.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderCancelledReturnBitfield4()} says it is not on the wire
     */
    public byte orderCancelledReturnBitfield4() {
        if (!hasOrderCancelledReturnBitfield4()) {
            throw new IllegalStateException("Order Cancelled Return Bitfield 4 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderCancelledReturnBitfield4());
    }

    /**
     * Order Cancelled Return Bitfield 4 Maturity Date
     *
     * @return bit 0 of {@link #orderCancelledReturnBitfield4()}
     */
    public boolean orderCancelledReturnBitfield4OrderCancelledReturnBitfield4MaturityDate() {
        return (orderCancelledReturnBitfield4() & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 4 Strike Price
     *
     * @return bit 1 of {@link #orderCancelledReturnBitfield4()}
     */
    public boolean orderCancelledReturnBitfield4OrderCancelledReturnBitfield4StrikePrice() {
        return ((orderCancelledReturnBitfield4() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 4 Put Or Call
     *
     * @return bit 2 of {@link #orderCancelledReturnBitfield4()}
     */
    public boolean orderCancelledReturnBitfield4OrderCancelledReturnBitfield4PutOrCall() {
        return ((orderCancelledReturnBitfield4() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 4 Open Close
     *
     * @return bit 3 of {@link #orderCancelledReturnBitfield4()}
     */
    public boolean orderCancelledReturnBitfield4OrderCancelledReturnBitfield4OpenClose() {
        return ((orderCancelledReturnBitfield4() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 4 Cl Ord Id Batch
     *
     * @return bit 4 of {@link #orderCancelledReturnBitfield4()}
     */
    public boolean orderCancelledReturnBitfield4OrderCancelledReturnBitfield4ClOrdIdBatch() {
        return ((orderCancelledReturnBitfield4() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 4 Corrected Size
     *
     * @return bit 5 of {@link #orderCancelledReturnBitfield4()}
     */
    public boolean orderCancelledReturnBitfield4OrderCancelledReturnBitfield4CorrectedSize() {
        return ((orderCancelledReturnBitfield4() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 4 Party Id
     *
     * @return bit 6 of {@link #orderCancelledReturnBitfield4()}
     */
    public boolean orderCancelledReturnBitfield4OrderCancelledReturnBitfield4PartyId() {
        return ((orderCancelledReturnBitfield4() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 4 Access Fee
     *
     * @return bit 7 of {@link #orderCancelledReturnBitfield4()}
     */
    public boolean orderCancelledReturnBitfield4OrderCancelledReturnBitfield4AccessFee() {
        return ((orderCancelledReturnBitfield4() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderCancelledReturnBitfield4() {
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderCancelledReturnBitfield5()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderCancelledReturnBitfield5() {
        return numberOfReturnBitfields() >= 5L;
    }

    /**
     * BitSet OrderCancelled byte 5.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderCancelledReturnBitfield5()} says it is not on the wire
     */
    public byte orderCancelledReturnBitfield5() {
        if (!hasOrderCancelledReturnBitfield5()) {
            throw new IllegalStateException("Order Cancelled Return Bitfield 5 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderCancelledReturnBitfield5());
    }

    /**
     * Order Cancelled Return Bitfield 5 Orig Cl Ord Id
     *
     * @return bit 0 of {@link #orderCancelledReturnBitfield5()}
     */
    public boolean orderCancelledReturnBitfield5OrderCancelledReturnBitfield5OrigClOrdId() {
        return (orderCancelledReturnBitfield5() & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 5 Leaves Qty
     *
     * @return bit 1 of {@link #orderCancelledReturnBitfield5()}
     */
    public boolean orderCancelledReturnBitfield5OrderCancelledReturnBitfield5LeavesQty() {
        return ((orderCancelledReturnBitfield5() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 5 Last Shares
     *
     * @return bit 2 of {@link #orderCancelledReturnBitfield5()}
     */
    public boolean orderCancelledReturnBitfield5OrderCancelledReturnBitfield5LastShares() {
        return ((orderCancelledReturnBitfield5() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 5 Last Px
     *
     * @return bit 3 of {@link #orderCancelledReturnBitfield5()}
     */
    public boolean orderCancelledReturnBitfield5OrderCancelledReturnBitfield5LastPx() {
        return ((orderCancelledReturnBitfield5() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 5 Display Price
     *
     * @return bit 4 of {@link #orderCancelledReturnBitfield5()}
     */
    public boolean orderCancelledReturnBitfield5OrderCancelledReturnBitfield5DisplayPrice() {
        return ((orderCancelledReturnBitfield5() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 5 Working Price
     *
     * @return bit 5 of {@link #orderCancelledReturnBitfield5()}
     */
    public boolean orderCancelledReturnBitfield5OrderCancelledReturnBitfield5WorkingPrice() {
        return ((orderCancelledReturnBitfield5() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 5 Base Liquidity Indicator
     *
     * @return bit 6 of {@link #orderCancelledReturnBitfield5()}
     */
    public boolean orderCancelledReturnBitfield5OrderCancelledReturnBitfield5BaseLiquidityIndicator() {
        return ((orderCancelledReturnBitfield5() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 5 Expire Time
     *
     * @return bit 7 of {@link #orderCancelledReturnBitfield5()}
     */
    public boolean orderCancelledReturnBitfield5OrderCancelledReturnBitfield5ExpireTime() {
        return ((orderCancelledReturnBitfield5() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderCancelledReturnBitfield5() {
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderCancelledReturnBitfield6()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderCancelledReturnBitfield6() {
        return numberOfReturnBitfields() >= 6L;
    }

    /**
     * BitSet OrderCancelled byte 6.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderCancelledReturnBitfield6()} says it is not on the wire
     */
    public byte orderCancelledReturnBitfield6() {
        if (!hasOrderCancelledReturnBitfield6()) {
            throw new IllegalStateException("Order Cancelled Return Bitfield 6 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderCancelledReturnBitfield6());
    }

    /**
     * Order Cancelled Return Bitfield 6 Secondary Order Id
     *
     * @return bit 0 of {@link #orderCancelledReturnBitfield6()}
     */
    public boolean orderCancelledReturnBitfield6OrderCancelledReturnBitfield6SecondaryOrderId() {
        return (orderCancelledReturnBitfield6() & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 6 Ccp
     *
     * @return bit 1 of {@link #orderCancelledReturnBitfield6()}
     */
    public boolean orderCancelledReturnBitfield6OrderCancelledReturnBitfield6Ccp() {
        return ((orderCancelledReturnBitfield6() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 6 Contra Capacity
     *
     * @return bit 2 of {@link #orderCancelledReturnBitfield6()}
     */
    public boolean orderCancelledReturnBitfield6OrderCancelledReturnBitfield6ContraCapacity() {
        return ((orderCancelledReturnBitfield6() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 6 Attributed Quote
     *
     * @return bit 3 of {@link #orderCancelledReturnBitfield6()}
     */
    public boolean orderCancelledReturnBitfield6OrderCancelledReturnBitfield6AttributedQuote() {
        return ((orderCancelledReturnBitfield6() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 6 Ext Exec Inst
     *
     * @return bit 4 of {@link #orderCancelledReturnBitfield6()}
     */
    public boolean orderCancelledReturnBitfield6OrderCancelledReturnBitfield6ExtExecInst() {
        return ((orderCancelledReturnBitfield6() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 6 Bulk Order Ids
     *
     * @return bit 5 of {@link #orderCancelledReturnBitfield6()}
     */
    public boolean orderCancelledReturnBitfield6OrderCancelledReturnBitfield6BulkOrderIds() {
        return ((orderCancelledReturnBitfield6() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 6 Bulk Reject Reasons
     *
     * @return bit 6 of {@link #orderCancelledReturnBitfield6()}
     */
    public boolean orderCancelledReturnBitfield6OrderCancelledReturnBitfield6BulkRejectReasons() {
        return ((orderCancelledReturnBitfield6() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 6 Party Role
     *
     * @return bit 7 of {@link #orderCancelledReturnBitfield6()}
     */
    public boolean orderCancelledReturnBitfield6OrderCancelledReturnBitfield6PartyRole() {
        return ((orderCancelledReturnBitfield6() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderCancelledReturnBitfield6() {
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderCancelledReturnBitfield7()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderCancelledReturnBitfield7() {
        return numberOfReturnBitfields() >= 7L;
    }

    /**
     * BitSet OrderCancelled byte 7.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderCancelledReturnBitfield7()} says it is not on the wire
     */
    public byte orderCancelledReturnBitfield7() {
        if (!hasOrderCancelledReturnBitfield7()) {
            throw new IllegalStateException("Order Cancelled Return Bitfield 7 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderCancelledReturnBitfield7());
    }

    /**
     * Order Cancelled Return Bitfield 7 Sub Liquidity Indicator
     *
     * @return bit 0 of {@link #orderCancelledReturnBitfield7()}
     */
    public boolean orderCancelledReturnBitfield7OrderCancelledReturnBitfield7SubLiquidityIndicator() {
        return (orderCancelledReturnBitfield7() & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 7 Trade Report Type Return
     *
     * @return bit 1 of {@link #orderCancelledReturnBitfield7()}
     */
    public boolean orderCancelledReturnBitfield7OrderCancelledReturnBitfield7TradeReportTypeReturn() {
        return ((orderCancelledReturnBitfield7() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 7 Trade Publish Ind Return
     *
     * @return bit 2 of {@link #orderCancelledReturnBitfield7()}
     */
    public boolean orderCancelledReturnBitfield7OrderCancelledReturnBitfield7TradePublishIndReturn() {
        return ((orderCancelledReturnBitfield7() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 7 Text
     *
     * @return bit 3 of {@link #orderCancelledReturnBitfield7()}
     */
    public boolean orderCancelledReturnBitfield7OrderCancelledReturnBitfield7Text() {
        return ((orderCancelledReturnBitfield7() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 7 Bid
     *
     * @return bit 4 of {@link #orderCancelledReturnBitfield7()}
     */
    public boolean orderCancelledReturnBitfield7OrderCancelledReturnBitfield7Bid() {
        return ((orderCancelledReturnBitfield7() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 7 Offer
     *
     * @return bit 5 of {@link #orderCancelledReturnBitfield7()}
     */
    public boolean orderCancelledReturnBitfield7OrderCancelledReturnBitfield7Offer() {
        return ((orderCancelledReturnBitfield7() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 7 Large Size
     *
     * @return bit 6 of {@link #orderCancelledReturnBitfield7()}
     */
    public boolean orderCancelledReturnBitfield7OrderCancelledReturnBitfield7LargeSize() {
        return ((orderCancelledReturnBitfield7() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 7 Last Mkt
     *
     * @return bit 7 of {@link #orderCancelledReturnBitfield7()}
     */
    public boolean orderCancelledReturnBitfield7OrderCancelledReturnBitfield7LastMkt() {
        return ((orderCancelledReturnBitfield7() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderCancelledReturnBitfield7() {
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderCancelledReturnBitfield8()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderCancelledReturnBitfield8() {
        return numberOfReturnBitfields() >= 8L;
    }

    /**
     * BitSet OrderCancelled byte 8.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderCancelledReturnBitfield8()} says it is not on the wire
     */
    public byte orderCancelledReturnBitfield8() {
        if (!hasOrderCancelledReturnBitfield8()) {
            throw new IllegalStateException("Order Cancelled Return Bitfield 8 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderCancelledReturnBitfield8());
    }

    /**
     * Order Cancelled Return Bitfield 8 Fee Code
     *
     * @return bit 0 of {@link #orderCancelledReturnBitfield8()}
     */
    public boolean orderCancelledReturnBitfield8OrderCancelledReturnBitfield8FeeCode() {
        return (orderCancelledReturnBitfield8() & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 8 Echo Text
     *
     * @return bit 1 of {@link #orderCancelledReturnBitfield8()}
     */
    public boolean orderCancelledReturnBitfield8OrderCancelledReturnBitfield8EchoText() {
        return ((orderCancelledReturnBitfield8() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 8 Stop Px
     *
     * @return bit 2 of {@link #orderCancelledReturnBitfield8()}
     */
    public boolean orderCancelledReturnBitfield8OrderCancelledReturnBitfield8StopPx() {
        return ((orderCancelledReturnBitfield8() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 8 Routing Inst
     *
     * @return bit 3 of {@link #orderCancelledReturnBitfield8()}
     */
    public boolean orderCancelledReturnBitfield8OrderCancelledReturnBitfield8RoutingInst() {
        return ((orderCancelledReturnBitfield8() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 8 Rout Strategy
     *
     * @return bit 4 of {@link #orderCancelledReturnBitfield8()}
     */
    public boolean orderCancelledReturnBitfield8OrderCancelledReturnBitfield8RoutStrategy() {
        return ((orderCancelledReturnBitfield8() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 8 Route Delivery Method
     *
     * @return bit 5 of {@link #orderCancelledReturnBitfield8()}
     */
    public boolean orderCancelledReturnBitfield8OrderCancelledReturnBitfield8RouteDeliveryMethod() {
        return ((orderCancelledReturnBitfield8() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 8 Ex Destination
     *
     * @return bit 6 of {@link #orderCancelledReturnBitfield8()}
     */
    public boolean orderCancelledReturnBitfield8OrderCancelledReturnBitfield8ExDestination() {
        return ((orderCancelledReturnBitfield8() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 8 Trade Report Ref Id
     *
     * @return bit 7 of {@link #orderCancelledReturnBitfield8()}
     */
    public boolean orderCancelledReturnBitfield8OrderCancelledReturnBitfield8TradeReportRefId() {
        return ((orderCancelledReturnBitfield8() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderCancelledReturnBitfield8() {
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderCancelledReturnBitfield9()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderCancelledReturnBitfield9() {
        return numberOfReturnBitfields() >= 9L;
    }

    /**
     * BitSet OrderCancelled byte 9.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderCancelledReturnBitfield9()} says it is not on the wire
     */
    public byte orderCancelledReturnBitfield9() {
        if (!hasOrderCancelledReturnBitfield9()) {
            throw new IllegalStateException("Order Cancelled Return Bitfield 9 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderCancelledReturnBitfield9());
    }

    /**
     * Order Cancelled Return Bitfield 9 Marketing Fee Code
     *
     * @return bit 0 of {@link #orderCancelledReturnBitfield9()}
     */
    public boolean orderCancelledReturnBitfield9OrderCancelledReturnBitfield9MarketingFeeCode() {
        return (orderCancelledReturnBitfield9() & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 9 Target Party Id
     *
     * @return bit 1 of {@link #orderCancelledReturnBitfield9()}
     */
    public boolean orderCancelledReturnBitfield9OrderCancelledReturnBitfield9TargetPartyId() {
        return ((orderCancelledReturnBitfield9() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 9 Auction Id
     *
     * @return bit 2 of {@link #orderCancelledReturnBitfield9()}
     */
    public boolean orderCancelledReturnBitfield9OrderCancelledReturnBitfield9AuctionId() {
        return ((orderCancelledReturnBitfield9() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 9 Order Category
     *
     * @return bit 3 of {@link #orderCancelledReturnBitfield9()}
     */
    public boolean orderCancelledReturnBitfield9OrderCancelledReturnBitfield9OrderCategory() {
        return ((orderCancelledReturnBitfield9() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 9 Liquidity Provision
     *
     * @return bit 4 of {@link #orderCancelledReturnBitfield9()}
     */
    public boolean orderCancelledReturnBitfield9OrderCancelledReturnBitfield9LiquidityProvision() {
        return ((orderCancelledReturnBitfield9() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 9 Cmta Number
     *
     * @return bit 5 of {@link #orderCancelledReturnBitfield9()}
     */
    public boolean orderCancelledReturnBitfield9OrderCancelledReturnBitfield9CmtaNumber() {
        return ((orderCancelledReturnBitfield9() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 9 Cross Type
     *
     * @return bit 6 of {@link #orderCancelledReturnBitfield9()}
     */
    public boolean orderCancelledReturnBitfield9OrderCancelledReturnBitfield9CrossType() {
        return ((orderCancelledReturnBitfield9() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 9 Cross Prioritization
     *
     * @return bit 7 of {@link #orderCancelledReturnBitfield9()}
     */
    public boolean orderCancelledReturnBitfield9OrderCancelledReturnBitfield9CrossPrioritization() {
        return ((orderCancelledReturnBitfield9() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderCancelledReturnBitfield9() {
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderCancelledReturnBitfield10()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderCancelledReturnBitfield10() {
        return numberOfReturnBitfields() >= 10L;
    }

    /**
     * BitSet OrderCancelled byte 10.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderCancelledReturnBitfield10()} says it is not on the wire
     */
    public byte orderCancelledReturnBitfield10() {
        if (!hasOrderCancelledReturnBitfield10()) {
            throw new IllegalStateException("Order Cancelled Return Bitfield 10 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderCancelledReturnBitfield10());
    }

    /**
     * Order Cancelled Return Bitfield 10 Cross Id
     *
     * @return bit 0 of {@link #orderCancelledReturnBitfield10()}
     */
    public boolean orderCancelledReturnBitfield10OrderCancelledReturnBitfield10CrossId() {
        return (orderCancelledReturnBitfield10() & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 10 Alloc Qty
     *
     * @return bit 1 of {@link #orderCancelledReturnBitfield10()}
     */
    public boolean orderCancelledReturnBitfield10OrderCancelledReturnBitfield10AllocQty() {
        return ((orderCancelledReturnBitfield10() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 10 Give Up Firm Id
     *
     * @return bit 2 of {@link #orderCancelledReturnBitfield10()}
     */
    public boolean orderCancelledReturnBitfield10OrderCancelledReturnBitfield10GiveUpFirmId() {
        return ((orderCancelledReturnBitfield10() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 10 Routing Firm Id
     *
     * @return bit 3 of {@link #orderCancelledReturnBitfield10()}
     */
    public boolean orderCancelledReturnBitfield10OrderCancelledReturnBitfield10RoutingFirmId() {
        return ((orderCancelledReturnBitfield10() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 10 Waiver Type
     *
     * @return bit 4 of {@link #orderCancelledReturnBitfield10()}
     */
    public boolean orderCancelledReturnBitfield10OrderCancelledReturnBitfield10WaiverType() {
        return ((orderCancelledReturnBitfield10() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 10 Cross Exclusion Indicator
     *
     * @return bit 5 of {@link #orderCancelledReturnBitfield10()}
     */
    public boolean orderCancelledReturnBitfield10OrderCancelledReturnBitfield10CrossExclusionIndicator() {
        return ((orderCancelledReturnBitfield10() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 10 Price Formation
     *
     * @return bit 6 of {@link #orderCancelledReturnBitfield10()}
     */
    public boolean orderCancelledReturnBitfield10OrderCancelledReturnBitfield10PriceFormation() {
        return ((orderCancelledReturnBitfield10() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 10 Client Qualified Role
     *
     * @return bit 7 of {@link #orderCancelledReturnBitfield10()}
     */
    public boolean orderCancelledReturnBitfield10OrderCancelledReturnBitfield10ClientQualifiedRole() {
        return ((orderCancelledReturnBitfield10() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderCancelledReturnBitfield10() {
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderCancelledReturnBitfield11()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderCancelledReturnBitfield11() {
        return numberOfReturnBitfields() >= 11L;
    }

    /**
     * BitSet OrderCancelled byte 11.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderCancelledReturnBitfield11()} says it is not on the wire
     */
    public byte orderCancelledReturnBitfield11() {
        if (!hasOrderCancelledReturnBitfield11()) {
            throw new IllegalStateException("Order Cancelled Return Bitfield 11 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderCancelledReturnBitfield11());
    }

    /**
     * Order Cancelled Return Bitfield 11 Client Id Attr
     *
     * @return bit 0 of {@link #orderCancelledReturnBitfield11()}
     */
    public boolean orderCancelledReturnBitfield11OrderCancelledReturnBitfield11ClientIdAttr() {
        return (orderCancelledReturnBitfield11() & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 11 Investor Id
     *
     * @return bit 1 of {@link #orderCancelledReturnBitfield11()}
     */
    public boolean orderCancelledReturnBitfield11OrderCancelledReturnBitfield11InvestorId() {
        return ((orderCancelledReturnBitfield11() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 11 Executor Id
     *
     * @return bit 2 of {@link #orderCancelledReturnBitfield11()}
     */
    public boolean orderCancelledReturnBitfield11OrderCancelledReturnBitfield11ExecutorId() {
        return ((orderCancelledReturnBitfield11() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 11 Order Origination
     *
     * @return bit 3 of {@link #orderCancelledReturnBitfield11()}
     */
    public boolean orderCancelledReturnBitfield11OrderCancelledReturnBitfield11OrderOrigination() {
        return ((orderCancelledReturnBitfield11() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 11 Algo
     *
     * @return bit 4 of {@link #orderCancelledReturnBitfield11()}
     */
    public boolean orderCancelledReturnBitfield11OrderCancelledReturnBitfield11Algo() {
        return ((orderCancelledReturnBitfield11() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 11 Deferral Reason
     *
     * @return bit 5 of {@link #orderCancelledReturnBitfield11()}
     */
    public boolean orderCancelledReturnBitfield11OrderCancelledReturnBitfield11DeferralReason() {
        return ((orderCancelledReturnBitfield11() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 11 Investor Qualified Role
     *
     * @return bit 6 of {@link #orderCancelledReturnBitfield11()}
     */
    public boolean orderCancelledReturnBitfield11OrderCancelledReturnBitfield11InvestorQualifiedRole() {
        return ((orderCancelledReturnBitfield11() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 11 Executor Qualified Role
     *
     * @return bit 7 of {@link #orderCancelledReturnBitfield11()}
     */
    public boolean orderCancelledReturnBitfield11OrderCancelledReturnBitfield11ExecutorQualifiedRole() {
        return ((orderCancelledReturnBitfield11() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderCancelledReturnBitfield11() {
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderCancelledReturnBitfield12()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderCancelledReturnBitfield12() {
        return numberOfReturnBitfields() >= 12L;
    }

    /**
     * BitSet OrderCancelled byte 12.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderCancelledReturnBitfield12()} says it is not on the wire
     */
    public byte orderCancelledReturnBitfield12() {
        if (!hasOrderCancelledReturnBitfield12()) {
            throw new IllegalStateException("Order Cancelled Return Bitfield 12 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderCancelledReturnBitfield12());
    }

    /**
     * Order Cancelled Return Bitfield 12 Cti Code
     *
     * @return bit 0 of {@link #orderCancelledReturnBitfield12()}
     */
    public boolean orderCancelledReturnBitfield12OrderCancelledReturnBitfield12CtiCode() {
        return (orderCancelledReturnBitfield12() & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 12 Manual Order Indicator
     *
     * @return bit 1 of {@link #orderCancelledReturnBitfield12()}
     */
    public boolean orderCancelledReturnBitfield12OrderCancelledReturnBitfield12ManualOrderIndicator() {
        return ((orderCancelledReturnBitfield12() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 12 Operator Id
     *
     * @return bit 2 of {@link #orderCancelledReturnBitfield12()}
     */
    public boolean orderCancelledReturnBitfield12OrderCancelledReturnBitfield12OperatorId() {
        return ((orderCancelledReturnBitfield12() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 12 Trade Date
     *
     * @return bit 3 of {@link #orderCancelledReturnBitfield12()}
     */
    public boolean orderCancelledReturnBitfield12OrderCancelledReturnBitfield12TradeDate() {
        return ((orderCancelledReturnBitfield12() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 12 Clearing Price
     *
     * @return bit 4 of {@link #orderCancelledReturnBitfield12()}
     */
    public boolean orderCancelledReturnBitfield12OrderCancelledReturnBitfield12ClearingPrice() {
        return ((orderCancelledReturnBitfield12() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 12 Clearing Size
     *
     * @return bit 5 of {@link #orderCancelledReturnBitfield12()}
     */
    public boolean orderCancelledReturnBitfield12OrderCancelledReturnBitfield12ClearingSize() {
        return ((orderCancelledReturnBitfield12() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 12 Clearing Symbol
     *
     * @return bit 6 of {@link #orderCancelledReturnBitfield12()}
     */
    public boolean orderCancelledReturnBitfield12OrderCancelledReturnBitfield12ClearingSymbol() {
        return ((orderCancelledReturnBitfield12() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 12 Clearing Optional Data
     *
     * @return bit 7 of {@link #orderCancelledReturnBitfield12()}
     */
    public boolean orderCancelledReturnBitfield12OrderCancelledReturnBitfield12ClearingOptionalData() {
        return ((orderCancelledReturnBitfield12() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderCancelledReturnBitfield12() {
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderCancelledReturnBitfield13()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderCancelledReturnBitfield13() {
        return numberOfReturnBitfields() >= 13L;
    }

    /**
     * BitSet OrderCancelled byte 13.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderCancelledReturnBitfield13()} says it is not on the wire
     */
    public byte orderCancelledReturnBitfield13() {
        if (!hasOrderCancelledReturnBitfield13()) {
            throw new IllegalStateException("Order Cancelled Return Bitfield 13 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderCancelledReturnBitfield13());
    }

    /**
     * Order Cancelled Return Bitfield 13 Cum Qty
     *
     * @return bit 0 of {@link #orderCancelledReturnBitfield13()}
     */
    public boolean orderCancelledReturnBitfield13OrderCancelledReturnBitfield13CumQty() {
        return (orderCancelledReturnBitfield13() & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 13 Day Order Qty
     *
     * @return bit 1 of {@link #orderCancelledReturnBitfield13()}
     */
    public boolean orderCancelledReturnBitfield13OrderCancelledReturnBitfield13DayOrderQty() {
        return ((orderCancelledReturnBitfield13() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 13 Day Cum Qty
     *
     * @return bit 2 of {@link #orderCancelledReturnBitfield13()}
     */
    public boolean orderCancelledReturnBitfield13OrderCancelledReturnBitfield13DayCumQty() {
        return ((orderCancelledReturnBitfield13() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 13 Avg Px
     *
     * @return bit 3 of {@link #orderCancelledReturnBitfield13()}
     */
    public boolean orderCancelledReturnBitfield13OrderCancelledReturnBitfield13AvgPx() {
        return ((orderCancelledReturnBitfield13() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 13 Day Avg Px
     *
     * @return bit 4 of {@link #orderCancelledReturnBitfield13()}
     */
    public boolean orderCancelledReturnBitfield13OrderCancelledReturnBitfield13DayAvgPx() {
        return ((orderCancelledReturnBitfield13() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 13 Pending Status
     *
     * @return bit 5 of {@link #orderCancelledReturnBitfield13()}
     */
    public boolean orderCancelledReturnBitfield13OrderCancelledReturnBitfield13PendingStatus() {
        return ((orderCancelledReturnBitfield13() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 13 Drill Thru Protection
     *
     * @return bit 6 of {@link #orderCancelledReturnBitfield13()}
     */
    public boolean orderCancelledReturnBitfield13OrderCancelledReturnBitfield13DrillThruProtection() {
        return ((orderCancelledReturnBitfield13() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 13 Multileg Reporting Type
     *
     * @return bit 7 of {@link #orderCancelledReturnBitfield13()}
     */
    public boolean orderCancelledReturnBitfield13OrderCancelledReturnBitfield13MultilegReportingType() {
        return ((orderCancelledReturnBitfield13() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderCancelledReturnBitfield13() {
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderCancelledReturnBitfield14()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderCancelledReturnBitfield14() {
        return numberOfReturnBitfields() >= 14L;
    }

    /**
     * BitSet OrderCancelled byte 14.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderCancelledReturnBitfield14()} says it is not on the wire
     */
    public byte orderCancelledReturnBitfield14() {
        if (!hasOrderCancelledReturnBitfield14()) {
            throw new IllegalStateException("Order Cancelled Return Bitfield 14 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderCancelledReturnBitfield14());
    }

    /**
     * Order Cancelled Return Bitfield 14 Leg Cfi Code
     *
     * @return bit 0 of {@link #orderCancelledReturnBitfield14()}
     */
    public boolean orderCancelledReturnBitfield14OrderCancelledReturnBitfield14LegCfiCode() {
        return (orderCancelledReturnBitfield14() & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 14 Leg Maturity Date
     *
     * @return bit 1 of {@link #orderCancelledReturnBitfield14()}
     */
    public boolean orderCancelledReturnBitfield14OrderCancelledReturnBitfield14LegMaturityDate() {
        return ((orderCancelledReturnBitfield14() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 14 Leg Strike Price
     *
     * @return bit 2 of {@link #orderCancelledReturnBitfield14()}
     */
    public boolean orderCancelledReturnBitfield14OrderCancelledReturnBitfield14LegStrikePrice() {
        return ((orderCancelledReturnBitfield14() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 14 Room Id
     *
     * @return bit 3 of {@link #orderCancelledReturnBitfield14()}
     */
    public boolean orderCancelledReturnBitfield14OrderCancelledReturnBitfield14RoomId() {
        return ((orderCancelledReturnBitfield14() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 14 Secondary Exec Id
     *
     * @return bit 4 of {@link #orderCancelledReturnBitfield14()}
     */
    public boolean orderCancelledReturnBitfield14OrderCancelledReturnBitfield14SecondaryExecId() {
        return ((orderCancelledReturnBitfield14() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 14 User Request Id
     *
     * @return bit 5 of {@link #orderCancelledReturnBitfield14()}
     */
    public boolean orderCancelledReturnBitfield14OrderCancelledReturnBitfield14UserRequestId() {
        return ((orderCancelledReturnBitfield14() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 14 Sis Username
     *
     * @return bit 6 of {@link #orderCancelledReturnBitfield14()}
     */
    public boolean orderCancelledReturnBitfield14OrderCancelledReturnBitfield14SisUsername() {
        return ((orderCancelledReturnBitfield14() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 14 User Status
     *
     * @return bit 7 of {@link #orderCancelledReturnBitfield14()}
     */
    public boolean orderCancelledReturnBitfield14OrderCancelledReturnBitfield14UserStatus() {
        return ((orderCancelledReturnBitfield14() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderCancelledReturnBitfield14() {
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderCancelledReturnBitfield15()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderCancelledReturnBitfield15() {
        return numberOfReturnBitfields() >= 15L;
    }

    /**
     * BitSet OrderCancelled byte 15.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderCancelledReturnBitfield15()} says it is not on the wire
     */
    public byte orderCancelledReturnBitfield15() {
        if (!hasOrderCancelledReturnBitfield15()) {
            throw new IllegalStateException("Order Cancelled Return Bitfield 15 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderCancelledReturnBitfield15());
    }

    /**
     * Order Cancelled Return Bitfield 15 Trade Reporting Indicato
     *
     * @return bit 0 of {@link #orderCancelledReturnBitfield15()}
     */
    public boolean orderCancelledReturnBitfield15OrderCancelledReturnBitfield15TradeReportingIndicato() {
        return (orderCancelledReturnBitfield15() & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 15 Equity Party Id
     *
     * @return bit 1 of {@link #orderCancelledReturnBitfield15()}
     */
    public boolean orderCancelledReturnBitfield15OrderCancelledReturnBitfield15EquityPartyId() {
        return ((orderCancelledReturnBitfield15() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 15 Equity Nbbo Protect
     *
     * @return bit 2 of {@link #orderCancelledReturnBitfield15()}
     */
    public boolean orderCancelledReturnBitfield15OrderCancelledReturnBitfield15EquityNbboProtect() {
        return ((orderCancelledReturnBitfield15() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 15 Mass Cancel Id
     *
     * @return bit 3 of {@link #orderCancelledReturnBitfield15()}
     */
    public boolean orderCancelledReturnBitfield15OrderCancelledReturnBitfield15MassCancelId() {
        return ((orderCancelledReturnBitfield15() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 15 Trade Publish Ind
     *
     * @return bit 4 of {@link #orderCancelledReturnBitfield15()}
     */
    public boolean orderCancelledReturnBitfield15OrderCancelledReturnBitfield15TradePublishInd() {
        return ((orderCancelledReturnBitfield15() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 15 Report Time
     *
     * @return bit 5 of {@link #orderCancelledReturnBitfield15()}
     */
    public boolean orderCancelledReturnBitfield15OrderCancelledReturnBitfield15ReportTime() {
        return ((orderCancelledReturnBitfield15() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 15 Leg Symbol Sfx
     *
     * @return bit 6 of {@link #orderCancelledReturnBitfield15()}
     */
    public boolean orderCancelledReturnBitfield15OrderCancelledReturnBitfield15LegSymbolSfx() {
        return ((orderCancelledReturnBitfield15() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 15 Client Id Attr
     *
     * @return bit 7 of {@link #orderCancelledReturnBitfield15()}
     */
    public boolean orderCancelledReturnBitfield15OrderCancelledReturnBitfield15ClientIdAttr() {
        return ((orderCancelledReturnBitfield15() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderCancelledReturnBitfield15() {
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderCancelledReturnBitfield16()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderCancelledReturnBitfield16() {
        return numberOfReturnBitfields() >= 16L;
    }

    /**
     * BitSet OrderCancelled byte 16.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderCancelledReturnBitfield16()} says it is not on the wire
     */
    public byte orderCancelledReturnBitfield16() {
        if (!hasOrderCancelledReturnBitfield16()) {
            throw new IllegalStateException("Order Cancelled Return Bitfield 16 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderCancelledReturnBitfield16());
    }

    /**
     * Order Cancelled Return Bitfield 16 Frequent Trader Id
     *
     * @return bit 0 of {@link #orderCancelledReturnBitfield16()}
     */
    public boolean orderCancelledReturnBitfield16OrderCancelledReturnBitfield16FrequentTraderId() {
        return (orderCancelledReturnBitfield16() & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 16 Session Eligibility
     *
     * @return bit 1 of {@link #orderCancelledReturnBitfield16()}
     */
    public boolean orderCancelledReturnBitfield16OrderCancelledReturnBitfield16SessionEligibility() {
        return ((orderCancelledReturnBitfield16() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 16 Combo Order
     *
     * @return bit 2 of {@link #orderCancelledReturnBitfield16()}
     */
    public boolean orderCancelledReturnBitfield16OrderCancelledReturnBitfield16ComboOrder() {
        return ((orderCancelledReturnBitfield16() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 16 Compression
     *
     * @return bit 3 of {@link #orderCancelledReturnBitfield16()}
     */
    public boolean orderCancelledReturnBitfield16OrderCancelledReturnBitfield16Compression() {
        return ((orderCancelledReturnBitfield16() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 16 Floor Destination
     *
     * @return bit 4 of {@link #orderCancelledReturnBitfield16()}
     */
    public boolean orderCancelledReturnBitfield16OrderCancelledReturnBitfield16FloorDestination() {
        return ((orderCancelledReturnBitfield16() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 16 Floor Routing Inst
     *
     * @return bit 5 of {@link #orderCancelledReturnBitfield16()}
     */
    public boolean orderCancelledReturnBitfield16OrderCancelledReturnBitfield16FloorRoutingInst() {
        return ((orderCancelledReturnBitfield16() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 16 Multi Class Sprd
     *
     * @return bit 6 of {@link #orderCancelledReturnBitfield16()}
     */
    public boolean orderCancelledReturnBitfield16OrderCancelledReturnBitfield16MultiClassSprd() {
        return ((orderCancelledReturnBitfield16() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 16 Order Origin
     *
     * @return bit 7 of {@link #orderCancelledReturnBitfield16()}
     */
    public boolean orderCancelledReturnBitfield16OrderCancelledReturnBitfield16OrderOrigin() {
        return ((orderCancelledReturnBitfield16() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderCancelledReturnBitfield16() {
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderCancelledReturnBitfield17()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderCancelledReturnBitfield17() {
        return numberOfReturnBitfields() >= 17L;
    }

    /**
     * BitSet OrderCancelled byte 17.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderCancelledReturnBitfield17()} says it is not on the wire
     */
    public byte orderCancelledReturnBitfield17() {
        if (!hasOrderCancelledReturnBitfield17()) {
            throw new IllegalStateException("Order Cancelled Return Bitfield 17 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderCancelledReturnBitfield17());
    }

    /**
     * Order Cancelled Return Bitfield 17 Price Type
     *
     * @return bit 0 of {@link #orderCancelledReturnBitfield17()}
     */
    public boolean orderCancelledReturnBitfield17OrderCancelledReturnBitfield17PriceType() {
        return (orderCancelledReturnBitfield17() & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 17 Strategy Id
     *
     * @return bit 1 of {@link #orderCancelledReturnBitfield17()}
     */
    public boolean orderCancelledReturnBitfield17OrderCancelledReturnBitfield17StrategyId() {
        return ((orderCancelledReturnBitfield17() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 17 Trading Session Id
     *
     * @return bit 2 of {@link #orderCancelledReturnBitfield17()}
     */
    public boolean orderCancelledReturnBitfield17OrderCancelledReturnBitfield17TradingSessionId() {
        return ((orderCancelledReturnBitfield17() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 17 Trade Through Alert Type
     *
     * @return bit 3 of {@link #orderCancelledReturnBitfield17()}
     */
    public boolean orderCancelledReturnBitfield17OrderCancelledReturnBitfield17TradeThroughAlertType() {
        return ((orderCancelledReturnBitfield17() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 17 Sender Location Id
     *
     * @return bit 4 of {@link #orderCancelledReturnBitfield17()}
     */
    public boolean orderCancelledReturnBitfield17OrderCancelledReturnBitfield17SenderLocationId() {
        return ((orderCancelledReturnBitfield17() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 17 Floor Trader Acronym
     *
     * @return bit 5 of {@link #orderCancelledReturnBitfield17()}
     */
    public boolean orderCancelledReturnBitfield17OrderCancelledReturnBitfield17FloorTraderAcronym() {
        return ((orderCancelledReturnBitfield17() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 17 Exec Leg Cfi Code
     *
     * @return bit 6 of {@link #orderCancelledReturnBitfield17()}
     */
    public boolean orderCancelledReturnBitfield17OrderCancelledReturnBitfield17ExecLegCfiCode() {
        return ((orderCancelledReturnBitfield17() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 17 Cust Order Handling Inst
     *
     * @return bit 7 of {@link #orderCancelledReturnBitfield17()}
     */
    public boolean orderCancelledReturnBitfield17OrderCancelledReturnBitfield17CustOrderHandlingInst() {
        return ((orderCancelledReturnBitfield17() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderCancelledReturnBitfield17() {
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderCancelledReturnBitfield18()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderCancelledReturnBitfield18() {
        return numberOfReturnBitfields() >= 18L;
    }

    /**
     * BitSet OrderCancelled byte 18.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderCancelledReturnBitfield18()} says it is not on the wire
     */
    public byte orderCancelledReturnBitfield18() {
        if (!hasOrderCancelledReturnBitfield18()) {
            throw new IllegalStateException("Order Cancelled Return Bitfield 18 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderCancelledReturnBitfield18());
    }

    /**
     * Order Cancelled Return Bitfield 18 Reserved 1
     *
     * @return bit 0 of {@link #orderCancelledReturnBitfield18()}
     */
    public boolean orderCancelledReturnBitfield18OrderCancelledReturnBitfield18Reserved1() {
        return (orderCancelledReturnBitfield18() & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 18 Cross Initiator
     *
     * @return bit 1 of {@link #orderCancelledReturnBitfield18()}
     */
    public boolean orderCancelledReturnBitfield18OrderCancelledReturnBitfield18CrossInitiator() {
        return ((orderCancelledReturnBitfield18() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 18 Subreason
     *
     * @return bit 2 of {@link #orderCancelledReturnBitfield18()}
     */
    public boolean orderCancelledReturnBitfield18OrderCancelledReturnBitfield18Subreason() {
        return ((orderCancelledReturnBitfield18() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 18 Cross Trade Flag
     *
     * @return bit 3 of {@link #orderCancelledReturnBitfield18()}
     */
    public boolean orderCancelledReturnBitfield18OrderCancelledReturnBitfield18CrossTradeFlag() {
        return ((orderCancelledReturnBitfield18() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 18 Reserved 16
     *
     * @return bit 4 of {@link #orderCancelledReturnBitfield18()}
     */
    public boolean orderCancelledReturnBitfield18OrderCancelledReturnBitfield18Reserved16() {
        return ((orderCancelledReturnBitfield18() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 18 Held
     *
     * @return bit 5 of {@link #orderCancelledReturnBitfield18()}
     */
    public boolean orderCancelledReturnBitfield18OrderCancelledReturnBitfield18Held() {
        return ((orderCancelledReturnBitfield18() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 18 Locate Broker
     *
     * @return bit 6 of {@link #orderCancelledReturnBitfield18()}
     */
    public boolean orderCancelledReturnBitfield18OrderCancelledReturnBitfield18LocateBroker() {
        return ((orderCancelledReturnBitfield18() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 18 Reserved 128
     *
     * @return bit 7 of {@link #orderCancelledReturnBitfield18()}
     */
    public boolean orderCancelledReturnBitfield18OrderCancelledReturnBitfield18Reserved128() {
        return ((orderCancelledReturnBitfield18() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderCancelledReturnBitfield18() {
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderCancelledReturnBitfield19()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderCancelledReturnBitfield19() {
        return numberOfReturnBitfields() >= 19L;
    }

    /**
     * BitSet OrderCancelled byte 19.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderCancelledReturnBitfield19()} says it is not on the wire
     */
    public byte orderCancelledReturnBitfield19() {
        if (!hasOrderCancelledReturnBitfield19()) {
            throw new IllegalStateException("Order Cancelled Return Bitfield 19 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderCancelledReturnBitfield19());
    }

    /**
     * Order Cancelled Return Bitfield 19 Floor Trade Time
     *
     * @return bit 0 of {@link #orderCancelledReturnBitfield19()}
     */
    public boolean orderCancelledReturnBitfield19OrderCancelledReturnBitfield19FloorTradeTime() {
        return (orderCancelledReturnBitfield19() & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 19 Equity Ex Destination
     *
     * @return bit 1 of {@link #orderCancelledReturnBitfield19()}
     */
    public boolean orderCancelledReturnBitfield19OrderCancelledReturnBitfield19EquityExDestination() {
        return ((orderCancelledReturnBitfield19() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 19 Cross On Behalf Of Id
     *
     * @return bit 2 of {@link #orderCancelledReturnBitfield19()}
     */
    public boolean orderCancelledReturnBitfield19OrderCancelledReturnBitfield19CrossOnBehalfOfId() {
        return ((orderCancelledReturnBitfield19() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 19 Cmc Sessions
     *
     * @return bit 3 of {@link #orderCancelledReturnBitfield19()}
     */
    public boolean orderCancelledReturnBitfield19OrderCancelledReturnBitfield19CmcSessions() {
        return ((orderCancelledReturnBitfield19() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 19 Intra Firm Trade Ind
     *
     * @return bit 4 of {@link #orderCancelledReturnBitfield19()}
     */
    public boolean orderCancelledReturnBitfield19OrderCancelledReturnBitfield19IntraFirmTradeInd() {
        return ((orderCancelledReturnBitfield19() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 19 Cmc Match Qty
     *
     * @return bit 5 of {@link #orderCancelledReturnBitfield19()}
     */
    public boolean orderCancelledReturnBitfield19OrderCancelledReturnBitfield19CmcMatchQty() {
        return ((orderCancelledReturnBitfield19() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 19 Stop Px Type
     *
     * @return bit 6 of {@link #orderCancelledReturnBitfield19()}
     */
    public boolean orderCancelledReturnBitfield19OrderCancelledReturnBitfield19StopPxType() {
        return ((orderCancelledReturnBitfield19() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 19 Reserved
     *
     * @return bit 7 of {@link #orderCancelledReturnBitfield19()}
     */
    public boolean orderCancelledReturnBitfield19OrderCancelledReturnBitfield19Reserved() {
        return ((orderCancelledReturnBitfield19() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderCancelledReturnBitfield19() {
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderCancelledReturnBitfield20()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderCancelledReturnBitfield20() {
        return numberOfReturnBitfields() >= 20L;
    }

    /**
     * BitSet OrderCancelled byte 20.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderCancelledReturnBitfield20()} says it is not on the wire
     */
    public byte orderCancelledReturnBitfield20() {
        if (!hasOrderCancelledReturnBitfield20()) {
            throw new IllegalStateException("Order Cancelled Return Bitfield 20 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderCancelledReturnBitfield20());
    }

    /**
     * Order Cancelled Return Bitfield 20 Reserved 1
     *
     * @return bit 0 of {@link #orderCancelledReturnBitfield20()}
     */
    public boolean orderCancelledReturnBitfield20OrderCancelledReturnBitfield20Reserved1() {
        return (orderCancelledReturnBitfield20() & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 20 Reserved 2
     *
     * @return bit 1 of {@link #orderCancelledReturnBitfield20()}
     */
    public boolean orderCancelledReturnBitfield20OrderCancelledReturnBitfield20Reserved2() {
        return ((orderCancelledReturnBitfield20() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 20 Reserved 4
     *
     * @return bit 2 of {@link #orderCancelledReturnBitfield20()}
     */
    public boolean orderCancelledReturnBitfield20OrderCancelledReturnBitfield20Reserved4() {
        return ((orderCancelledReturnBitfield20() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 20 Reserved 8
     *
     * @return bit 3 of {@link #orderCancelledReturnBitfield20()}
     */
    public boolean orderCancelledReturnBitfield20OrderCancelledReturnBitfield20Reserved8() {
        return ((orderCancelledReturnBitfield20() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 20 Reserved 16
     *
     * @return bit 4 of {@link #orderCancelledReturnBitfield20()}
     */
    public boolean orderCancelledReturnBitfield20OrderCancelledReturnBitfield20Reserved16() {
        return ((orderCancelledReturnBitfield20() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 20 Reserved 32
     *
     * @return bit 5 of {@link #orderCancelledReturnBitfield20()}
     */
    public boolean orderCancelledReturnBitfield20OrderCancelledReturnBitfield20Reserved32() {
        return ((orderCancelledReturnBitfield20() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 20 Reserved 64
     *
     * @return bit 6 of {@link #orderCancelledReturnBitfield20()}
     */
    public boolean orderCancelledReturnBitfield20OrderCancelledReturnBitfield20Reserved64() {
        return ((orderCancelledReturnBitfield20() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 20 Reserved 128
     *
     * @return bit 7 of {@link #orderCancelledReturnBitfield20()}
     */
    public boolean orderCancelledReturnBitfield20OrderCancelledReturnBitfield20Reserved128() {
        return ((orderCancelledReturnBitfield20() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderCancelledReturnBitfield20() {
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderCancelledReturnBitfield21()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderCancelledReturnBitfield21() {
        return numberOfReturnBitfields() >= 21L;
    }

    /**
     * BitSet OrderCancelled byte 21.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderCancelledReturnBitfield21()} says it is not on the wire
     */
    public byte orderCancelledReturnBitfield21() {
        if (!hasOrderCancelledReturnBitfield21()) {
            throw new IllegalStateException("Order Cancelled Return Bitfield 21 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderCancelledReturnBitfield21());
    }

    /**
     * Order Cancelled Return Bitfield 21 Reserved 1
     *
     * @return bit 0 of {@link #orderCancelledReturnBitfield21()}
     */
    public boolean orderCancelledReturnBitfield21OrderCancelledReturnBitfield21Reserved1() {
        return (orderCancelledReturnBitfield21() & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 21 Reserved 2
     *
     * @return bit 1 of {@link #orderCancelledReturnBitfield21()}
     */
    public boolean orderCancelledReturnBitfield21OrderCancelledReturnBitfield21Reserved2() {
        return ((orderCancelledReturnBitfield21() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 21 Reserved 4
     *
     * @return bit 2 of {@link #orderCancelledReturnBitfield21()}
     */
    public boolean orderCancelledReturnBitfield21OrderCancelledReturnBitfield21Reserved4() {
        return ((orderCancelledReturnBitfield21() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 21 Reserved 8
     *
     * @return bit 3 of {@link #orderCancelledReturnBitfield21()}
     */
    public boolean orderCancelledReturnBitfield21OrderCancelledReturnBitfield21Reserved8() {
        return ((orderCancelledReturnBitfield21() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 21 Reserved 16
     *
     * @return bit 4 of {@link #orderCancelledReturnBitfield21()}
     */
    public boolean orderCancelledReturnBitfield21OrderCancelledReturnBitfield21Reserved16() {
        return ((orderCancelledReturnBitfield21() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 21 Reserved 32
     *
     * @return bit 5 of {@link #orderCancelledReturnBitfield21()}
     */
    public boolean orderCancelledReturnBitfield21OrderCancelledReturnBitfield21Reserved32() {
        return ((orderCancelledReturnBitfield21() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 21 Reserved 64
     *
     * @return bit 6 of {@link #orderCancelledReturnBitfield21()}
     */
    public boolean orderCancelledReturnBitfield21OrderCancelledReturnBitfield21Reserved64() {
        return ((orderCancelledReturnBitfield21() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Cancelled Return Bitfield 21 Reserved 128
     *
     * @return bit 7 of {@link #orderCancelledReturnBitfield21()}
     */
    public boolean orderCancelledReturnBitfield21OrderCancelledReturnBitfield21Reserved128() {
        return ((orderCancelledReturnBitfield21() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderCancelledReturnBitfield21() {
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0) + (hasOrderCancelledReturnBitfield20() ? 1 : 0);
    }

    /**
     * Gets whether {@link #side()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSide() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderCancelledReturnBitfield1() && orderCancelledReturnBitfield1OrderCancelledReturnBitfield1Side());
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
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0) + (hasOrderCancelledReturnBitfield20() ? 1 : 0) + (hasOrderCancelledReturnBitfield21() ? 1 : 0);
    }

    /**
     * Gets whether {@link #priceLong()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPriceLong() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderCancelledReturnBitfield1() && orderCancelledReturnBitfield1OrderCancelledReturnBitfield1Price());
    }

    /**
     * Price Long
     *
     * @return the raw integer, the value times ten to the power of PRICE_LONG_DECIMALS
     * @throws IllegalStateException when {@link #hasPriceLong()} says it is not on the wire
     */
    public long priceLong() {
        if (!hasPriceLong()) {
            throw new IllegalStateException("Price Long is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfPriceLong());
    }

    private int offsetOfPriceLong() {
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0) + (hasOrderCancelledReturnBitfield20() ? 1 : 0) + (hasOrderCancelledReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0);
    }

    /**
     * Gets whether {@link #execInst()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasExecInst() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderCancelledReturnBitfield1() && orderCancelledReturnBitfield1OrderCancelledReturnBitfield1ExecInst());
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
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0) + (hasOrderCancelledReturnBitfield20() ? 1 : 0) + (hasOrderCancelledReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0);
    }

    /**
     * Gets whether {@link #ordType()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrdType() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderCancelledReturnBitfield1() && orderCancelledReturnBitfield1OrderCancelledReturnBitfield1OrdType());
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
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0) + (hasOrderCancelledReturnBitfield20() ? 1 : 0) + (hasOrderCancelledReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0);
    }

    /**
     * Gets whether {@link #timeInForce()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTimeInForce() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderCancelledReturnBitfield1() && orderCancelledReturnBitfield1OrderCancelledReturnBitfield1TimeInForce());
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
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0) + (hasOrderCancelledReturnBitfield20() ? 1 : 0) + (hasOrderCancelledReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0);
    }

    /**
     * Gets whether {@link #minQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMinQty() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderCancelledReturnBitfield1() && orderCancelledReturnBitfield1OrderCancelledReturnBitfield1MinQty());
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
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0) + (hasOrderCancelledReturnBitfield20() ? 1 : 0) + (hasOrderCancelledReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0);
    }

    /**
     * Gets whether {@link #symbolLong()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSymbolLong() {
        return (numberOfReturnBitfields() >= 2L) && (hasOrderCancelledReturnBitfield2() && orderCancelledReturnBitfield2OrderCancelledReturnBitfield2Symbol());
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
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0) + (hasOrderCancelledReturnBitfield20() ? 1 : 0) + (hasOrderCancelledReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0);
    }

    /**
     * Gets whether {@link #capacity()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCapacity() {
        return (numberOfReturnBitfields() >= 2L) && (hasOrderCancelledReturnBitfield2() && orderCancelledReturnBitfield2OrderCancelledReturnBitfield2Capacity());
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
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0) + (hasOrderCancelledReturnBitfield20() ? 1 : 0) + (hasOrderCancelledReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0);
    }

    /**
     * Gets whether {@link #account()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAccount() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderCancelledReturnBitfield3() && orderCancelledReturnBitfield3OrderCancelledReturnBitfield3Account());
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
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0) + (hasOrderCancelledReturnBitfield20() ? 1 : 0) + (hasOrderCancelledReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0);
    }

    /**
     * Gets whether {@link #clearingFirm()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClearingFirm() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderCancelledReturnBitfield3() && orderCancelledReturnBitfield3OrderCancelledReturnBitfield3ClearingFirm());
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
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0) + (hasOrderCancelledReturnBitfield20() ? 1 : 0) + (hasOrderCancelledReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0);
    }

    /**
     * Gets whether {@link #clearingAccount()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClearingAccount() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderCancelledReturnBitfield3() && orderCancelledReturnBitfield3OrderCancelledReturnBitfield3ClearingAccount());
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
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0) + (hasOrderCancelledReturnBitfield20() ? 1 : 0) + (hasOrderCancelledReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0);
    }

    /**
     * Gets whether {@link #displayIndicator()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasDisplayIndicator() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderCancelledReturnBitfield3() && orderCancelledReturnBitfield3OrderCancelledReturnBitfield3DisplayIndicator());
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
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0) + (hasOrderCancelledReturnBitfield20() ? 1 : 0) + (hasOrderCancelledReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0);
    }

    /**
     * Gets whether {@link #maxFloor()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMaxFloor() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderCancelledReturnBitfield3() && orderCancelledReturnBitfield3OrderCancelledReturnBitfield3MaxFloor());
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
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0) + (hasOrderCancelledReturnBitfield20() ? 1 : 0) + (hasOrderCancelledReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderQtyLong()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderQtyLong() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderCancelledReturnBitfield3() && orderCancelledReturnBitfield3OrderCancelledReturnBitfield3OrderQty());
    }

    /**
     * Corresponds to OrderQty (38) in Cboe FIX. Order quantity. System limit is 999,999 contracts.
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasOrderQtyLong()} says it is not on the wire
     */
    public long orderQtyLong() {
        if (!hasOrderQtyLong()) {
            throw new IllegalStateException("Order Qty Long is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfOrderQtyLong()) & 0xFFFFFFFFL;
    }

    private int offsetOfOrderQtyLong() {
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0) + (hasOrderCancelledReturnBitfield20() ? 1 : 0) + (hasOrderCancelledReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0);
    }

    /**
     * Gets whether {@link #preventMatch()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPreventMatch() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderCancelledReturnBitfield3() && orderCancelledReturnBitfield3OrderCancelledReturnBitfield3PreventMatch());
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
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0) + (hasOrderCancelledReturnBitfield20() ? 1 : 0) + (hasOrderCancelledReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0);
    }

    /**
     * Gets whether {@link #maturityDate()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMaturityDate() {
        return (numberOfReturnBitfields() >= 4L) && (hasOrderCancelledReturnBitfield4() && orderCancelledReturnBitfield4OrderCancelledReturnBitfield4MaturityDate());
    }

    /**
     * Maturity Date
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasMaturityDate()} says it is not on the wire
     */
    public long maturityDate() {
        if (!hasMaturityDate()) {
            throw new IllegalStateException("Maturity Date is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfMaturityDate()) & 0xFFFFFFFFL;
    }

    private int offsetOfMaturityDate() {
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0) + (hasOrderCancelledReturnBitfield20() ? 1 : 0) + (hasOrderCancelledReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0);
    }

    /**
     * Gets whether {@link #strikePrice()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasStrikePrice() {
        return (numberOfReturnBitfields() >= 4L) && (hasOrderCancelledReturnBitfield4() && orderCancelledReturnBitfield4OrderCancelledReturnBitfield4StrikePrice());
    }

    /**
     * Strike Price
     *
     * @return the raw integer, the value times ten to the power of STRIKE_PRICE_DECIMALS
     * @throws IllegalStateException when {@link #hasStrikePrice()} says it is not on the wire
     */
    public long strikePrice() {
        if (!hasStrikePrice()) {
            throw new IllegalStateException("Strike Price is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfStrikePrice());
    }

    private int offsetOfStrikePrice() {
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0) + (hasOrderCancelledReturnBitfield20() ? 1 : 0) + (hasOrderCancelledReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0);
    }

    /**
     * Gets whether {@link #putOrCall()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPutOrCall() {
        return (numberOfReturnBitfields() >= 4L) && (hasOrderCancelledReturnBitfield4() && orderCancelledReturnBitfield4OrderCancelledReturnBitfield4PutOrCall());
    }

    /**
     * Put Or Call
     *
     * @return the value, or null when the protocol declares none for {@link #putOrCallRaw()}
     * @throws IllegalStateException when {@link #hasPutOrCall()} says it is not on the wire
     */
    public PutOrCall putOrCall() {
        return PutOrCall.get(putOrCallRaw());
    }

    /**
     * Put Or Call
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasPutOrCall()} says it is not on the wire
     */
    public char putOrCallRaw() {
        if (!hasPutOrCall()) {
            throw new IllegalStateException("Put Or Call is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfPutOrCall()) & 0xFF);
    }

    private int offsetOfPutOrCall() {
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0) + (hasOrderCancelledReturnBitfield20() ? 1 : 0) + (hasOrderCancelledReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0);
    }

    /**
     * Gets whether {@link #openClose()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOpenClose() {
        return (numberOfReturnBitfields() >= 4L) && (hasOrderCancelledReturnBitfield4() && orderCancelledReturnBitfield4OrderCancelledReturnBitfield4OpenClose());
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
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0) + (hasOrderCancelledReturnBitfield20() ? 1 : 0) + (hasOrderCancelledReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0);
    }

    /**
     * Gets whether {@link #correctedSize()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCorrectedSize() {
        return (numberOfReturnBitfields() >= 4L) && (hasOrderCancelledReturnBitfield4() && orderCancelledReturnBitfield4OrderCancelledReturnBitfield4CorrectedSize());
    }

    /**
     * Corrected Size
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasCorrectedSize()} says it is not on the wire
     */
    public long correctedSize() {
        if (!hasCorrectedSize()) {
            throw new IllegalStateException("Corrected Size is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfCorrectedSize()) & 0xFFFFFFFFL;
    }

    private int offsetOfCorrectedSize() {
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0) + (hasOrderCancelledReturnBitfield20() ? 1 : 0) + (hasOrderCancelledReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0);
    }

    /**
     * Gets whether {@link #origClOrdId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrigClOrdId() {
        return (numberOfReturnBitfields() >= 5L) && (hasOrderCancelledReturnBitfield5() && orderCancelledReturnBitfield5OrderCancelledReturnBitfield5OrigClOrdId());
    }

    /**
     * Corresponds to OrigClOrdID (41) in Cboe FIX. ClOrdID of the order to cancel. For mass cancel requests, must be empty (all zeroes).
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
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0) + (hasOrderCancelledReturnBitfield20() ? 1 : 0) + (hasOrderCancelledReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0);
    }

    /**
     * Gets whether {@link #leavesQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLeavesQty() {
        return (numberOfReturnBitfields() >= 5L) && (hasOrderCancelledReturnBitfield5() && orderCancelledReturnBitfield5OrderCancelledReturnBitfield5LeavesQty());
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
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0) + (hasOrderCancelledReturnBitfield20() ? 1 : 0) + (hasOrderCancelledReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0);
    }

    /**
     * Gets whether {@link #lastShares()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLastShares() {
        return (numberOfReturnBitfields() >= 5L) && (hasOrderCancelledReturnBitfield5() && orderCancelledReturnBitfield5OrderCancelledReturnBitfield5LastShares());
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
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0) + (hasOrderCancelledReturnBitfield20() ? 1 : 0) + (hasOrderCancelledReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0);
    }

    /**
     * Gets whether {@link #lastPx()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLastPx() {
        return (numberOfReturnBitfields() >= 5L) && (hasOrderCancelledReturnBitfield5() && orderCancelledReturnBitfield5OrderCancelledReturnBitfield5LastPx());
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
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0) + (hasOrderCancelledReturnBitfield20() ? 1 : 0) + (hasOrderCancelledReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0);
    }

    /**
     * Gets whether {@link #displayPrice()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasDisplayPrice() {
        return (numberOfReturnBitfields() >= 5L) && (hasOrderCancelledReturnBitfield5() && orderCancelledReturnBitfield5OrderCancelledReturnBitfield5DisplayPrice());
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
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0) + (hasOrderCancelledReturnBitfield20() ? 1 : 0) + (hasOrderCancelledReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0);
    }

    /**
     * Gets whether {@link #workingPrice()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasWorkingPrice() {
        return (numberOfReturnBitfields() >= 5L) && (hasOrderCancelledReturnBitfield5() && orderCancelledReturnBitfield5OrderCancelledReturnBitfield5WorkingPrice());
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
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0) + (hasOrderCancelledReturnBitfield20() ? 1 : 0) + (hasOrderCancelledReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0);
    }

    /**
     * Gets whether {@link #baseLiquidityIndicator()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasBaseLiquidityIndicator() {
        return (numberOfReturnBitfields() >= 5L) && (hasOrderCancelledReturnBitfield5() && orderCancelledReturnBitfield5OrderCancelledReturnBitfield5BaseLiquidityIndicator());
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
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0) + (hasOrderCancelledReturnBitfield20() ? 1 : 0) + (hasOrderCancelledReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0);
    }

    /**
     * Gets whether {@link #expireTime()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasExpireTime() {
        return (numberOfReturnBitfields() >= 5L) && (hasOrderCancelledReturnBitfield5() && orderCancelledReturnBitfield5OrderCancelledReturnBitfield5ExpireTime());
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
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0) + (hasOrderCancelledReturnBitfield20() ? 1 : 0) + (hasOrderCancelledReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0);
    }

    /**
     * Gets whether {@link #secondaryOrderId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSecondaryOrderId() {
        return (numberOfReturnBitfields() >= 6L) && (hasOrderCancelledReturnBitfield6() && orderCancelledReturnBitfield6OrderCancelledReturnBitfield6SecondaryOrderId());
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
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0) + (hasOrderCancelledReturnBitfield20() ? 1 : 0) + (hasOrderCancelledReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0);
    }

    /**
     * Gets whether {@link #contraCapacity()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasContraCapacity() {
        return (numberOfReturnBitfields() >= 6L) && (hasOrderCancelledReturnBitfield6() && orderCancelledReturnBitfield6OrderCancelledReturnBitfield6ContraCapacity());
    }

    /**
     * Contra Capacity
     *
     * @return the character
     * @throws IllegalStateException when {@link #hasContraCapacity()} says it is not on the wire
     */
    public char contraCapacity() {
        if (!hasContraCapacity()) {
            throw new IllegalStateException("Contra Capacity is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfContraCapacity()) & 0xFF);
    }

    private int offsetOfContraCapacity() {
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0) + (hasOrderCancelledReturnBitfield20() ? 1 : 0) + (hasOrderCancelledReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0);
    }

    /**
     * Gets whether {@link #attributedQuote()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAttributedQuote() {
        return (numberOfReturnBitfields() >= 6L) && (hasOrderCancelledReturnBitfield6() && orderCancelledReturnBitfield6OrderCancelledReturnBitfield6AttributedQuote());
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
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0) + (hasOrderCancelledReturnBitfield20() ? 1 : 0) + (hasOrderCancelledReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0);
    }

    /**
     * Gets whether {@link #echoText()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasEchoText() {
        return (numberOfReturnBitfields() >= 8L) && (hasOrderCancelledReturnBitfield8() && orderCancelledReturnBitfield8OrderCancelledReturnBitfield8EchoText());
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
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0) + (hasOrderCancelledReturnBitfield20() ? 1 : 0) + (hasOrderCancelledReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0);
    }

    /**
     * Gets whether {@link #stopPx()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasStopPx() {
        return (numberOfReturnBitfields() >= 8L) && (hasOrderCancelledReturnBitfield8() && orderCancelledReturnBitfield8OrderCancelledReturnBitfield8StopPx());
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
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0) + (hasOrderCancelledReturnBitfield20() ? 1 : 0) + (hasOrderCancelledReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0);
    }

    /**
     * Gets whether {@link #routingInst()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasRoutingInst() {
        return (numberOfReturnBitfields() >= 8L) && (hasOrderCancelledReturnBitfield8() && orderCancelledReturnBitfield8OrderCancelledReturnBitfield8RoutingInst());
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
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0) + (hasOrderCancelledReturnBitfield20() ? 1 : 0) + (hasOrderCancelledReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0);
    }

    /**
     * Gets whether {@link #routStrategy()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasRoutStrategy() {
        return (numberOfReturnBitfields() >= 8L) && (hasOrderCancelledReturnBitfield8() && orderCancelledReturnBitfield8OrderCancelledReturnBitfield8RoutStrategy());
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
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0) + (hasOrderCancelledReturnBitfield20() ? 1 : 0) + (hasOrderCancelledReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0);
    }

    /**
     * Gets whether {@link #routeDeliveryMethod()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasRouteDeliveryMethod() {
        return (numberOfReturnBitfields() >= 8L) && (hasOrderCancelledReturnBitfield8() && orderCancelledReturnBitfield8OrderCancelledReturnBitfield8RouteDeliveryMethod());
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
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0) + (hasOrderCancelledReturnBitfield20() ? 1 : 0) + (hasOrderCancelledReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0);
    }

    /**
     * Gets whether {@link #exDestination()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasExDestination() {
        return (numberOfReturnBitfields() >= 8L) && (hasOrderCancelledReturnBitfield8() && orderCancelledReturnBitfield8OrderCancelledReturnBitfield8ExDestination());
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
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0) + (hasOrderCancelledReturnBitfield20() ? 1 : 0) + (hasOrderCancelledReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0);
    }

    /**
     * Gets whether {@link #marketingFeeCode()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMarketingFeeCode() {
        return (numberOfReturnBitfields() >= 9L) && (hasOrderCancelledReturnBitfield9() && orderCancelledReturnBitfield9OrderCancelledReturnBitfield9MarketingFeeCode());
    }

    /**
     * Marketing Fee Code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasMarketingFeeCode()} says it is not on the wire
     */
    public TextView marketingFeeCode() {
        if (!hasMarketingFeeCode()) {
            throw new IllegalStateException("Marketing Fee Code is not on the wire");
        }
        return marketingFeeCodeView.wrap(buffer, offset + offsetOfMarketingFeeCode());
    }

    /**
     * Marketing Fee Code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasMarketingFeeCode()} says it is not on the wire
     */
    public long marketingFeeCodeRaw() {
        if (!hasMarketingFeeCode()) {
            throw new IllegalStateException("Marketing Fee Code is not on the wire");
        }
        return (Codec.getShortBE(buffer, offset + offsetOfMarketingFeeCode()) & 0xFFFFL);
    }

    private int offsetOfMarketingFeeCode() {
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0) + (hasOrderCancelledReturnBitfield20() ? 1 : 0) + (hasOrderCancelledReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0);
    }

    /**
     * Gets whether {@link #targetPartyId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTargetPartyId() {
        return (numberOfReturnBitfields() >= 9L) && (hasOrderCancelledReturnBitfield9() && orderCancelledReturnBitfield9OrderCancelledReturnBitfield9TargetPartyId());
    }

    /**
     * Target Party Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasTargetPartyId()} says it is not on the wire
     */
    public TextView targetPartyId() {
        if (!hasTargetPartyId()) {
            throw new IllegalStateException("Target Party Id is not on the wire");
        }
        return targetPartyIdView.wrap(buffer, offset + offsetOfTargetPartyId());
    }

    /**
     * Target Party Id
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasTargetPartyId()} says it is not on the wire
     */
    public long targetPartyIdRaw() {
        if (!hasTargetPartyId()) {
            throw new IllegalStateException("Target Party Id is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfTargetPartyId()) & 0xFFFFFFFFL);
    }

    private int offsetOfTargetPartyId() {
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0) + (hasOrderCancelledReturnBitfield20() ? 1 : 0) + (hasOrderCancelledReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0);
    }

    /**
     * Gets whether {@link #auctionId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAuctionId() {
        return (numberOfReturnBitfields() >= 9L) && (hasOrderCancelledReturnBitfield9() && orderCancelledReturnBitfield9OrderCancelledReturnBitfield9AuctionId());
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
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0) + (hasOrderCancelledReturnBitfield20() ? 1 : 0) + (hasOrderCancelledReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0);
    }

    /**
     * Gets whether {@link #cmtaNumber()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCmtaNumber() {
        return (numberOfReturnBitfields() >= 9L) && (hasOrderCancelledReturnBitfield9() && orderCancelledReturnBitfield9OrderCancelledReturnBitfield9CmtaNumber());
    }

    /**
     * Cmta Number
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasCmtaNumber()} says it is not on the wire
     */
    public long cmtaNumber() {
        if (!hasCmtaNumber()) {
            throw new IllegalStateException("Cmta Number is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfCmtaNumber()) & 0xFFFFFFFFL;
    }

    private int offsetOfCmtaNumber() {
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0) + (hasOrderCancelledReturnBitfield20() ? 1 : 0) + (hasOrderCancelledReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0);
    }

    /**
     * Gets whether {@link #crossId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCrossId() {
        return (numberOfReturnBitfields() >= 10L) && (hasOrderCancelledReturnBitfield10() && orderCancelledReturnBitfield10OrderCancelledReturnBitfield10CrossId());
    }

    /**
     * Corresponds to CrossID (548) in Cboe FIX. Day-unique identifier for the cross order chosen by the client. Characters in the ASCII range 33- 126 are allowed, except for comma, semicolon, pipe, the ‘at’ symbol and double quotes.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasCrossId()} says it is not on the wire
     */
    public TextView crossId() {
        if (!hasCrossId()) {
            throw new IllegalStateException("Cross Id is not on the wire");
        }
        return crossIdView.wrap(buffer, offset + offsetOfCrossId());
    }

    private int offsetOfCrossId() {
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0) + (hasOrderCancelledReturnBitfield20() ? 1 : 0) + (hasOrderCancelledReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0);
    }

    /**
     * Gets whether {@link #allocQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAllocQty() {
        return (numberOfReturnBitfields() >= 10L) && (hasOrderCancelledReturnBitfield10() && orderCancelledReturnBitfield10OrderCancelledReturnBitfield10AllocQty());
    }

    /**
     * Alloc Qty
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasAllocQty()} says it is not on the wire
     */
    public long allocQty() {
        if (!hasAllocQty()) {
            throw new IllegalStateException("Alloc Qty is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfAllocQty()) & 0xFFFFFFFFL;
    }

    private int offsetOfAllocQty() {
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0) + (hasOrderCancelledReturnBitfield20() ? 1 : 0) + (hasOrderCancelledReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0);
    }

    /**
     * Gets whether {@link #giveUpFirmId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasGiveUpFirmId() {
        return (numberOfReturnBitfields() >= 10L) && (hasOrderCancelledReturnBitfield10() && orderCancelledReturnBitfield10OrderCancelledReturnBitfield10GiveUpFirmId());
    }

    /**
     * Give Up Firm Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasGiveUpFirmId()} says it is not on the wire
     */
    public TextView giveUpFirmId() {
        if (!hasGiveUpFirmId()) {
            throw new IllegalStateException("Give Up Firm Id is not on the wire");
        }
        return giveUpFirmIdView.wrap(buffer, offset + offsetOfGiveUpFirmId());
    }

    /**
     * Give Up Firm Id
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasGiveUpFirmId()} says it is not on the wire
     */
    public long giveUpFirmIdRaw() {
        if (!hasGiveUpFirmId()) {
            throw new IllegalStateException("Give Up Firm Id is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfGiveUpFirmId()) & 0xFFFFFFFFL);
    }

    private int offsetOfGiveUpFirmId() {
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0) + (hasOrderCancelledReturnBitfield20() ? 1 : 0) + (hasOrderCancelledReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0);
    }

    /**
     * Gets whether {@link #routingFirmId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasRoutingFirmId() {
        return (numberOfReturnBitfields() >= 10L) && (hasOrderCancelledReturnBitfield10() && orderCancelledReturnBitfield10OrderCancelledReturnBitfield10RoutingFirmId());
    }

    /**
     * Routing Firm Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasRoutingFirmId()} says it is not on the wire
     */
    public TextView routingFirmId() {
        if (!hasRoutingFirmId()) {
            throw new IllegalStateException("Routing Firm Id is not on the wire");
        }
        return routingFirmIdView.wrap(buffer, offset + offsetOfRoutingFirmId());
    }

    /**
     * Routing Firm Id
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasRoutingFirmId()} says it is not on the wire
     */
    public long routingFirmIdRaw() {
        if (!hasRoutingFirmId()) {
            throw new IllegalStateException("Routing Firm Id is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfRoutingFirmId()) & 0xFFFFFFFFL);
    }

    private int offsetOfRoutingFirmId() {
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0) + (hasOrderCancelledReturnBitfield20() ? 1 : 0) + (hasOrderCancelledReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0);
    }

    /**
     * Gets whether {@link #crossExclusionIndicator()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCrossExclusionIndicator() {
        return (numberOfReturnBitfields() >= 10L) && (hasOrderCancelledReturnBitfield10() && orderCancelledReturnBitfield10OrderCancelledReturnBitfield10CrossExclusionIndicator());
    }

    /**
     * Cross Exclusion Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #crossExclusionIndicatorRaw()}
     * @throws IllegalStateException when {@link #hasCrossExclusionIndicator()} says it is not on the wire
     */
    public CrossExclusionIndicator crossExclusionIndicator() {
        return CrossExclusionIndicator.get(crossExclusionIndicatorRaw());
    }

    /**
     * Cross Exclusion Indicator
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasCrossExclusionIndicator()} says it is not on the wire
     */
    public char crossExclusionIndicatorRaw() {
        if (!hasCrossExclusionIndicator()) {
            throw new IllegalStateException("Cross Exclusion Indicator is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfCrossExclusionIndicator()) & 0xFF);
    }

    private int offsetOfCrossExclusionIndicator() {
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0) + (hasOrderCancelledReturnBitfield20() ? 1 : 0) + (hasOrderCancelledReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0);
    }

    /**
     * Gets whether {@link #clearingOptionalData()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClearingOptionalData() {
        return (numberOfReturnBitfields() >= 12L) && (hasOrderCancelledReturnBitfield12() && orderCancelledReturnBitfield12OrderCancelledReturnBitfield12ClearingOptionalData());
    }

    /**
     * Clearing Optional Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasClearingOptionalData()} says it is not on the wire
     */
    public TextView clearingOptionalData() {
        if (!hasClearingOptionalData()) {
            throw new IllegalStateException("Clearing Optional Data is not on the wire");
        }
        return clearingOptionalDataView.wrap(buffer, offset + offsetOfClearingOptionalData());
    }

    private int offsetOfClearingOptionalData() {
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0) + (hasOrderCancelledReturnBitfield20() ? 1 : 0) + (hasOrderCancelledReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0);
    }

    /**
     * Gets whether {@link #equityPartyId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasEquityPartyId() {
        return (numberOfReturnBitfields() >= 15L) && (hasOrderCancelledReturnBitfield15() && orderCancelledReturnBitfield15OrderCancelledReturnBitfield15EquityPartyId());
    }

    /**
     * Equity Party Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasEquityPartyId()} says it is not on the wire
     */
    public TextView equityPartyId() {
        if (!hasEquityPartyId()) {
            throw new IllegalStateException("Equity Party Id is not on the wire");
        }
        return equityPartyIdView.wrap(buffer, offset + offsetOfEquityPartyId());
    }

    /**
     * Equity Party Id
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasEquityPartyId()} says it is not on the wire
     */
    public long equityPartyIdRaw() {
        if (!hasEquityPartyId()) {
            throw new IllegalStateException("Equity Party Id is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfEquityPartyId()) & 0xFFFFFFFFL);
    }

    private int offsetOfEquityPartyId() {
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0) + (hasOrderCancelledReturnBitfield20() ? 1 : 0) + (hasOrderCancelledReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasClearingOptionalData() ? 16 : 0);
    }

    /**
     * Gets whether {@link #frequentTraderId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasFrequentTraderId() {
        return (numberOfReturnBitfields() >= 16L) && (hasOrderCancelledReturnBitfield16() && orderCancelledReturnBitfield16OrderCancelledReturnBitfield16FrequentTraderId());
    }

    /**
     * Frequent Trader Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasFrequentTraderId()} says it is not on the wire
     */
    public TextView frequentTraderId() {
        if (!hasFrequentTraderId()) {
            throw new IllegalStateException("Frequent Trader Id is not on the wire");
        }
        return frequentTraderIdView.wrap(buffer, offset + offsetOfFrequentTraderId());
    }

    /**
     * Frequent Trader Id
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasFrequentTraderId()} says it is not on the wire
     */
    public long frequentTraderIdRaw() {
        if (!hasFrequentTraderId()) {
            throw new IllegalStateException("Frequent Trader Id is not on the wire");
        }
        return Codec.getUnsigned6BE(buffer, offset + offsetOfFrequentTraderId());
    }

    private int offsetOfFrequentTraderId() {
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0) + (hasOrderCancelledReturnBitfield20() ? 1 : 0) + (hasOrderCancelledReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasEquityPartyId() ? 4 : 0);
    }

    /**
     * Gets whether {@link #comboOrder()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasComboOrder() {
        return (numberOfReturnBitfields() >= 16L) && (hasOrderCancelledReturnBitfield16() && orderCancelledReturnBitfield16OrderCancelledReturnBitfield16ComboOrder());
    }

    /**
     * Combo Order
     *
     * @return the value, or null when the protocol declares none for {@link #comboOrderRaw()}
     * @throws IllegalStateException when {@link #hasComboOrder()} says it is not on the wire
     */
    public ComboOrder comboOrder() {
        return ComboOrder.get(comboOrderRaw());
    }

    /**
     * Combo Order
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasComboOrder()} says it is not on the wire
     */
    public char comboOrderRaw() {
        if (!hasComboOrder()) {
            throw new IllegalStateException("Combo Order is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfComboOrder()) & 0xFF);
    }

    private int offsetOfComboOrder() {
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0) + (hasOrderCancelledReturnBitfield20() ? 1 : 0) + (hasOrderCancelledReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0);
    }

    /**
     * Gets whether {@link #compression()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCompression() {
        return (numberOfReturnBitfields() >= 16L) && (hasOrderCancelledReturnBitfield16() && orderCancelledReturnBitfield16OrderCancelledReturnBitfield16Compression());
    }

    /**
     * Compression
     *
     * @return the value, or null when the protocol declares none for {@link #compressionRaw()}
     * @throws IllegalStateException when {@link #hasCompression()} says it is not on the wire
     */
    public Compression compression() {
        return Compression.get(compressionRaw());
    }

    /**
     * Compression
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasCompression()} says it is not on the wire
     */
    public char compressionRaw() {
        if (!hasCompression()) {
            throw new IllegalStateException("Compression is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfCompression()) & 0xFF);
    }

    private int offsetOfCompression() {
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0) + (hasOrderCancelledReturnBitfield20() ? 1 : 0) + (hasOrderCancelledReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasComboOrder() ? 1 : 0);
    }

    /**
     * Gets whether {@link #floorDestination()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasFloorDestination() {
        return (numberOfReturnBitfields() >= 16L) && (hasOrderCancelledReturnBitfield16() && orderCancelledReturnBitfield16OrderCancelledReturnBitfield16FloorDestination());
    }

    /**
     * Floor Destination
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasFloorDestination()} says it is not on the wire
     */
    public TextView floorDestination() {
        if (!hasFloorDestination()) {
            throw new IllegalStateException("Floor Destination is not on the wire");
        }
        return floorDestinationView.wrap(buffer, offset + offsetOfFloorDestination());
    }

    /**
     * Floor Destination
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasFloorDestination()} says it is not on the wire
     */
    public long floorDestinationRaw() {
        if (!hasFloorDestination()) {
            throw new IllegalStateException("Floor Destination is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfFloorDestination()) & 0xFFFFFFFFL);
    }

    private int offsetOfFloorDestination() {
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0) + (hasOrderCancelledReturnBitfield20() ? 1 : 0) + (hasOrderCancelledReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0);
    }

    /**
     * Gets whether {@link #floorRoutingInst()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasFloorRoutingInst() {
        return (numberOfReturnBitfields() >= 16L) && (hasOrderCancelledReturnBitfield16() && orderCancelledReturnBitfield16OrderCancelledReturnBitfield16FloorRoutingInst());
    }

    /**
     * Floor Routing Inst
     *
     * @return the value, or null when the protocol declares none for {@link #floorRoutingInstRaw()}
     * @throws IllegalStateException when {@link #hasFloorRoutingInst()} says it is not on the wire
     */
    public FloorRoutingInst floorRoutingInst() {
        return FloorRoutingInst.get(floorRoutingInstRaw());
    }

    /**
     * Floor Routing Inst
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasFloorRoutingInst()} says it is not on the wire
     */
    public char floorRoutingInstRaw() {
        if (!hasFloorRoutingInst()) {
            throw new IllegalStateException("Floor Routing Inst is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfFloorRoutingInst()) & 0xFF);
    }

    private int offsetOfFloorRoutingInst() {
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0) + (hasOrderCancelledReturnBitfield20() ? 1 : 0) + (hasOrderCancelledReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0) + (hasFloorDestination() ? 4 : 0);
    }

    /**
     * Gets whether {@link #multiClassSprd()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMultiClassSprd() {
        return (numberOfReturnBitfields() >= 16L) && (hasOrderCancelledReturnBitfield16() && orderCancelledReturnBitfield16OrderCancelledReturnBitfield16MultiClassSprd());
    }

    /**
     * Multi Class Sprd
     *
     * @return the value, or null when the protocol declares none for {@link #multiClassSprdRaw()}
     * @throws IllegalStateException when {@link #hasMultiClassSprd()} says it is not on the wire
     */
    public MultiClassSprd multiClassSprd() {
        return MultiClassSprd.get(multiClassSprdRaw());
    }

    /**
     * Multi Class Sprd
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasMultiClassSprd()} says it is not on the wire
     */
    public char multiClassSprdRaw() {
        if (!hasMultiClassSprd()) {
            throw new IllegalStateException("Multi Class Sprd is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfMultiClassSprd()) & 0xFF);
    }

    private int offsetOfMultiClassSprd() {
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0) + (hasOrderCancelledReturnBitfield20() ? 1 : 0) + (hasOrderCancelledReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0) + (hasFloorDestination() ? 4 : 0) + (hasFloorRoutingInst() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderOrigin()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderOrigin() {
        return (numberOfReturnBitfields() >= 16L) && (hasOrderCancelledReturnBitfield16() && orderCancelledReturnBitfield16OrderCancelledReturnBitfield16OrderOrigin());
    }

    /**
     * Order Origin
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasOrderOrigin()} says it is not on the wire
     */
    public TextView orderOrigin() {
        if (!hasOrderOrigin()) {
            throw new IllegalStateException("Order Origin is not on the wire");
        }
        return orderOriginView.wrap(buffer, offset + offsetOfOrderOrigin());
    }

    /**
     * Order Origin
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasOrderOrigin()} says it is not on the wire
     */
    public long orderOriginRaw() {
        if (!hasOrderOrigin()) {
            throw new IllegalStateException("Order Origin is not on the wire");
        }
        return Codec.getUnsigned3BE(buffer, offset + offsetOfOrderOrigin());
    }

    private int offsetOfOrderOrigin() {
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0) + (hasOrderCancelledReturnBitfield20() ? 1 : 0) + (hasOrderCancelledReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0) + (hasFloorDestination() ? 4 : 0) + (hasFloorRoutingInst() ? 1 : 0) + (hasMultiClassSprd() ? 1 : 0);
    }

    /**
     * Gets whether {@link #priceType()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPriceType() {
        return (numberOfReturnBitfields() >= 17L) && (hasOrderCancelledReturnBitfield17() && orderCancelledReturnBitfield17OrderCancelledReturnBitfield17PriceType());
    }

    /**
     * Price Type
     *
     * @return the value, or null when the protocol declares none for {@link #priceTypeRaw()}
     * @throws IllegalStateException when {@link #hasPriceType()} says it is not on the wire
     */
    public PriceType priceType() {
        return PriceType.get(priceTypeRaw());
    }

    /**
     * Price Type
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasPriceType()} says it is not on the wire
     */
    public char priceTypeRaw() {
        if (!hasPriceType()) {
            throw new IllegalStateException("Price Type is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfPriceType()) & 0xFF);
    }

    private int offsetOfPriceType() {
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0) + (hasOrderCancelledReturnBitfield20() ? 1 : 0) + (hasOrderCancelledReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0) + (hasFloorDestination() ? 4 : 0) + (hasFloorRoutingInst() ? 1 : 0) + (hasMultiClassSprd() ? 1 : 0) + (hasOrderOrigin() ? 3 : 0);
    }

    /**
     * Gets whether {@link #strategyId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasStrategyId() {
        return (numberOfReturnBitfields() >= 17L) && (hasOrderCancelledReturnBitfield17() && orderCancelledReturnBitfield17OrderCancelledReturnBitfield17StrategyId());
    }

    /**
     * Strategy Id
     *
     * @return the value, or null when the protocol declares none for {@link #strategyIdRaw()}
     * @throws IllegalStateException when {@link #hasStrategyId()} says it is not on the wire
     */
    public StrategyId strategyId() {
        return StrategyId.get(strategyIdRaw());
    }

    /**
     * Strategy Id
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasStrategyId()} says it is not on the wire
     */
    public char strategyIdRaw() {
        if (!hasStrategyId()) {
            throw new IllegalStateException("Strategy Id is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfStrategyId()) & 0xFF);
    }

    private int offsetOfStrategyId() {
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0) + (hasOrderCancelledReturnBitfield20() ? 1 : 0) + (hasOrderCancelledReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0) + (hasFloorDestination() ? 4 : 0) + (hasFloorRoutingInst() ? 1 : 0) + (hasMultiClassSprd() ? 1 : 0) + (hasOrderOrigin() ? 3 : 0) + (hasPriceType() ? 1 : 0);
    }

    /**
     * Gets whether {@link #crossInitiator()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCrossInitiator() {
        return (numberOfReturnBitfields() >= 18L) && (hasOrderCancelledReturnBitfield18() && orderCancelledReturnBitfield18OrderCancelledReturnBitfield18CrossInitiator());
    }

    /**
     * Cross Initiator
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasCrossInitiator()} says it is not on the wire
     */
    public TextView crossInitiator() {
        if (!hasCrossInitiator()) {
            throw new IllegalStateException("Cross Initiator is not on the wire");
        }
        return crossInitiatorView.wrap(buffer, offset + offsetOfCrossInitiator());
    }

    /**
     * Cross Initiator
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasCrossInitiator()} says it is not on the wire
     */
    public long crossInitiatorRaw() {
        if (!hasCrossInitiator()) {
            throw new IllegalStateException("Cross Initiator is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfCrossInitiator()) & 0xFFFFFFFFL);
    }

    private int offsetOfCrossInitiator() {
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0) + (hasOrderCancelledReturnBitfield20() ? 1 : 0) + (hasOrderCancelledReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0) + (hasFloorDestination() ? 4 : 0) + (hasFloorRoutingInst() ? 1 : 0) + (hasMultiClassSprd() ? 1 : 0) + (hasOrderOrigin() ? 3 : 0) + (hasPriceType() ? 1 : 0) + (hasStrategyId() ? 1 : 0);
    }

    /**
     * Gets whether {@link #subreason()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSubreason() {
        return (numberOfReturnBitfields() >= 18L) && (hasOrderCancelledReturnBitfield18() && orderCancelledReturnBitfield18OrderCancelledReturnBitfield18Subreason());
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
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0) + (hasOrderCancelledReturnBitfield20() ? 1 : 0) + (hasOrderCancelledReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0) + (hasFloorDestination() ? 4 : 0) + (hasFloorRoutingInst() ? 1 : 0) + (hasMultiClassSprd() ? 1 : 0) + (hasOrderOrigin() ? 3 : 0) + (hasPriceType() ? 1 : 0) + (hasStrategyId() ? 1 : 0) + (hasCrossInitiator() ? 4 : 0);
    }

    /**
     * Gets whether {@link #held()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasHeld() {
        return (numberOfReturnBitfields() >= 18L) && (hasOrderCancelledReturnBitfield18() && orderCancelledReturnBitfield18OrderCancelledReturnBitfield18Held());
    }

    /**
     * Held
     *
     * @return the value, or null when the protocol declares none for {@link #heldRaw()}
     * @throws IllegalStateException when {@link #hasHeld()} says it is not on the wire
     */
    public Held held() {
        return Held.get(heldRaw());
    }

    /**
     * Held
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasHeld()} says it is not on the wire
     */
    public char heldRaw() {
        if (!hasHeld()) {
            throw new IllegalStateException("Held is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfHeld()) & 0xFF);
    }

    private int offsetOfHeld() {
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0) + (hasOrderCancelledReturnBitfield20() ? 1 : 0) + (hasOrderCancelledReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0) + (hasFloorDestination() ? 4 : 0) + (hasFloorRoutingInst() ? 1 : 0) + (hasMultiClassSprd() ? 1 : 0) + (hasOrderOrigin() ? 3 : 0) + (hasPriceType() ? 1 : 0) + (hasStrategyId() ? 1 : 0) + (hasCrossInitiator() ? 4 : 0) + (hasSubreason() ? 1 : 0);
    }

    /**
     * Gets whether {@link #crossOnBehalfOfId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCrossOnBehalfOfId() {
        return (numberOfReturnBitfields() >= 19L) && (hasOrderCancelledReturnBitfield19() && orderCancelledReturnBitfield19OrderCancelledReturnBitfield19CrossOnBehalfOfId());
    }

    /**
     * Cross On Behalf Of Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasCrossOnBehalfOfId()} says it is not on the wire
     */
    public TextView crossOnBehalfOfId() {
        if (!hasCrossOnBehalfOfId()) {
            throw new IllegalStateException("Cross On Behalf Of Id is not on the wire");
        }
        return crossOnBehalfOfIdView.wrap(buffer, offset + offsetOfCrossOnBehalfOfId());
    }

    /**
     * Cross On Behalf Of Id
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasCrossOnBehalfOfId()} says it is not on the wire
     */
    public long crossOnBehalfOfIdRaw() {
        if (!hasCrossOnBehalfOfId()) {
            throw new IllegalStateException("Cross On Behalf Of Id is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfCrossOnBehalfOfId()) & 0xFFFFFFFFL);
    }

    private int offsetOfCrossOnBehalfOfId() {
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0) + (hasOrderCancelledReturnBitfield20() ? 1 : 0) + (hasOrderCancelledReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0) + (hasFloorDestination() ? 4 : 0) + (hasFloorRoutingInst() ? 1 : 0) + (hasMultiClassSprd() ? 1 : 0) + (hasOrderOrigin() ? 3 : 0) + (hasPriceType() ? 1 : 0) + (hasStrategyId() ? 1 : 0) + (hasCrossInitiator() ? 4 : 0) + (hasSubreason() ? 1 : 0) + (hasHeld() ? 1 : 0);
    }

    /**
     * Gets whether {@link #stopPxType()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasStopPxType() {
        return (numberOfReturnBitfields() >= 19L) && (hasOrderCancelledReturnBitfield19() && orderCancelledReturnBitfield19OrderCancelledReturnBitfield19StopPxType());
    }

    /**
     * Stop Px Type
     *
     * @return the character
     * @throws IllegalStateException when {@link #hasStopPxType()} says it is not on the wire
     */
    public char stopPxType() {
        if (!hasStopPxType()) {
            throw new IllegalStateException("Stop Px Type is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfStopPxType()) & 0xFF);
    }

    private int offsetOfStopPxType() {
        return 31 + (hasOrderCancelledReturnBitfield1() ? 1 : 0) + (hasOrderCancelledReturnBitfield2() ? 1 : 0) + (hasOrderCancelledReturnBitfield3() ? 1 : 0) + (hasOrderCancelledReturnBitfield4() ? 1 : 0) + (hasOrderCancelledReturnBitfield5() ? 1 : 0) + (hasOrderCancelledReturnBitfield6() ? 1 : 0) + (hasOrderCancelledReturnBitfield7() ? 1 : 0) + (hasOrderCancelledReturnBitfield8() ? 1 : 0) + (hasOrderCancelledReturnBitfield9() ? 1 : 0) + (hasOrderCancelledReturnBitfield10() ? 1 : 0) + (hasOrderCancelledReturnBitfield11() ? 1 : 0) + (hasOrderCancelledReturnBitfield12() ? 1 : 0) + (hasOrderCancelledReturnBitfield13() ? 1 : 0) + (hasOrderCancelledReturnBitfield14() ? 1 : 0) + (hasOrderCancelledReturnBitfield15() ? 1 : 0) + (hasOrderCancelledReturnBitfield16() ? 1 : 0) + (hasOrderCancelledReturnBitfield17() ? 1 : 0) + (hasOrderCancelledReturnBitfield18() ? 1 : 0) + (hasOrderCancelledReturnBitfield19() ? 1 : 0) + (hasOrderCancelledReturnBitfield20() ? 1 : 0) + (hasOrderCancelledReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0) + (hasFloorDestination() ? 4 : 0) + (hasFloorRoutingInst() ? 1 : 0) + (hasMultiClassSprd() ? 1 : 0) + (hasOrderOrigin() ? 3 : 0) + (hasPriceType() ? 1 : 0) + (hasStrategyId() ? 1 : 0) + (hasCrossInitiator() ? 4 : 0) + (hasSubreason() ? 1 : 0) + (hasHeld() ? 1 : 0) + (hasCrossOnBehalfOfId() ? 4 : 0);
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
        if (hasOrderCancelledReturnBitfield1()) {
            builder.append(", orderCancelledReturnBitfield1=").append(orderCancelledReturnBitfield1());
        }
        if (hasOrderCancelledReturnBitfield2()) {
            builder.append(", orderCancelledReturnBitfield2=").append(orderCancelledReturnBitfield2());
        }
        if (hasOrderCancelledReturnBitfield3()) {
            builder.append(", orderCancelledReturnBitfield3=").append(orderCancelledReturnBitfield3());
        }
        if (hasOrderCancelledReturnBitfield4()) {
            builder.append(", orderCancelledReturnBitfield4=").append(orderCancelledReturnBitfield4());
        }
        if (hasOrderCancelledReturnBitfield5()) {
            builder.append(", orderCancelledReturnBitfield5=").append(orderCancelledReturnBitfield5());
        }
        if (hasOrderCancelledReturnBitfield6()) {
            builder.append(", orderCancelledReturnBitfield6=").append(orderCancelledReturnBitfield6());
        }
        if (hasOrderCancelledReturnBitfield7()) {
            builder.append(", orderCancelledReturnBitfield7=").append(orderCancelledReturnBitfield7());
        }
        if (hasOrderCancelledReturnBitfield8()) {
            builder.append(", orderCancelledReturnBitfield8=").append(orderCancelledReturnBitfield8());
        }
        if (hasOrderCancelledReturnBitfield9()) {
            builder.append(", orderCancelledReturnBitfield9=").append(orderCancelledReturnBitfield9());
        }
        if (hasOrderCancelledReturnBitfield10()) {
            builder.append(", orderCancelledReturnBitfield10=").append(orderCancelledReturnBitfield10());
        }
        if (hasOrderCancelledReturnBitfield11()) {
            builder.append(", orderCancelledReturnBitfield11=").append(orderCancelledReturnBitfield11());
        }
        if (hasOrderCancelledReturnBitfield12()) {
            builder.append(", orderCancelledReturnBitfield12=").append(orderCancelledReturnBitfield12());
        }
        if (hasOrderCancelledReturnBitfield13()) {
            builder.append(", orderCancelledReturnBitfield13=").append(orderCancelledReturnBitfield13());
        }
        if (hasOrderCancelledReturnBitfield14()) {
            builder.append(", orderCancelledReturnBitfield14=").append(orderCancelledReturnBitfield14());
        }
        if (hasOrderCancelledReturnBitfield15()) {
            builder.append(", orderCancelledReturnBitfield15=").append(orderCancelledReturnBitfield15());
        }
        if (hasOrderCancelledReturnBitfield16()) {
            builder.append(", orderCancelledReturnBitfield16=").append(orderCancelledReturnBitfield16());
        }
        if (hasOrderCancelledReturnBitfield17()) {
            builder.append(", orderCancelledReturnBitfield17=").append(orderCancelledReturnBitfield17());
        }
        if (hasOrderCancelledReturnBitfield18()) {
            builder.append(", orderCancelledReturnBitfield18=").append(orderCancelledReturnBitfield18());
        }
        if (hasOrderCancelledReturnBitfield19()) {
            builder.append(", orderCancelledReturnBitfield19=").append(orderCancelledReturnBitfield19());
        }
        if (hasOrderCancelledReturnBitfield20()) {
            builder.append(", orderCancelledReturnBitfield20=").append(orderCancelledReturnBitfield20());
        }
        if (hasOrderCancelledReturnBitfield21()) {
            builder.append(", orderCancelledReturnBitfield21=").append(orderCancelledReturnBitfield21());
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
        if (hasPriceLong()) {
            builder.append(", priceLong=").append(priceLong());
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
        if (hasSymbolLong()) {
            builder.append(", symbolLong=").append(symbolLong());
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
        if (hasOrderQtyLong()) {
            builder.append(", orderQtyLong=").append(orderQtyLong());
        }
        if (hasPreventMatch()) {
            builder.append(", preventMatch=").append(preventMatch());
        }
        if (hasMaturityDate()) {
            builder.append(", maturityDate=").append(maturityDate());
        }
        if (hasStrikePrice()) {
            builder.append(", strikePrice=").append(strikePrice());
        }
        if (hasPutOrCall()) {
            PutOrCall putOrCall = putOrCall();
            if (putOrCall == null) {
                builder.append(", putOrCall=").append(putOrCallRaw());
            }
            else {
                builder.append(", putOrCall=").append(putOrCall.name());
            }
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
        if (hasCorrectedSize()) {
            builder.append(", correctedSize=").append(correctedSize());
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
        if (hasContraCapacity()) {
            builder.append(", contraCapacity=").append(contraCapacity());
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
        if (hasMarketingFeeCode()) {
            builder.append(", marketingFeeCode=").append(marketingFeeCode());
        }
        if (hasTargetPartyId()) {
            builder.append(", targetPartyId=").append(targetPartyId());
        }
        if (hasAuctionId()) {
            builder.append(", auctionId=").append(Long.toUnsignedString(auctionId()));
        }
        if (hasCmtaNumber()) {
            builder.append(", cmtaNumber=").append(cmtaNumber());
        }
        if (hasCrossId()) {
            builder.append(", crossId=").append(crossId());
        }
        if (hasAllocQty()) {
            builder.append(", allocQty=").append(allocQty());
        }
        if (hasGiveUpFirmId()) {
            builder.append(", giveUpFirmId=").append(giveUpFirmId());
        }
        if (hasRoutingFirmId()) {
            builder.append(", routingFirmId=").append(routingFirmId());
        }
        if (hasCrossExclusionIndicator()) {
            CrossExclusionIndicator crossExclusionIndicator = crossExclusionIndicator();
            if (crossExclusionIndicator == null) {
                builder.append(", crossExclusionIndicator=").append(crossExclusionIndicatorRaw());
            }
            else {
                builder.append(", crossExclusionIndicator=").append(crossExclusionIndicator.name());
            }
        }
        if (hasClearingOptionalData()) {
            builder.append(", clearingOptionalData=").append(clearingOptionalData());
        }
        if (hasEquityPartyId()) {
            builder.append(", equityPartyId=").append(equityPartyId());
        }
        if (hasFrequentTraderId()) {
            builder.append(", frequentTraderId=").append(frequentTraderId());
        }
        if (hasComboOrder()) {
            ComboOrder comboOrder = comboOrder();
            if (comboOrder == null) {
                builder.append(", comboOrder=").append(comboOrderRaw());
            }
            else {
                builder.append(", comboOrder=").append(comboOrder.name());
            }
        }
        if (hasCompression()) {
            Compression compression = compression();
            if (compression == null) {
                builder.append(", compression=").append(compressionRaw());
            }
            else {
                builder.append(", compression=").append(compression.name());
            }
        }
        if (hasFloorDestination()) {
            builder.append(", floorDestination=").append(floorDestination());
        }
        if (hasFloorRoutingInst()) {
            FloorRoutingInst floorRoutingInst = floorRoutingInst();
            if (floorRoutingInst == null) {
                builder.append(", floorRoutingInst=").append(floorRoutingInstRaw());
            }
            else {
                builder.append(", floorRoutingInst=").append(floorRoutingInst.name());
            }
        }
        if (hasMultiClassSprd()) {
            MultiClassSprd multiClassSprd = multiClassSprd();
            if (multiClassSprd == null) {
                builder.append(", multiClassSprd=").append(multiClassSprdRaw());
            }
            else {
                builder.append(", multiClassSprd=").append(multiClassSprd.name());
            }
        }
        if (hasOrderOrigin()) {
            builder.append(", orderOrigin=").append(orderOrigin());
        }
        if (hasPriceType()) {
            PriceType priceType = priceType();
            if (priceType == null) {
                builder.append(", priceType=").append(priceTypeRaw());
            }
            else {
                builder.append(", priceType=").append(priceType.name());
            }
        }
        if (hasStrategyId()) {
            StrategyId strategyId = strategyId();
            if (strategyId == null) {
                builder.append(", strategyId=").append(strategyIdRaw());
            }
            else {
                builder.append(", strategyId=").append(strategyId.name());
            }
        }
        if (hasCrossInitiator()) {
            builder.append(", crossInitiator=").append(crossInitiator());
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
        if (hasHeld()) {
            Held held = held();
            if (held == null) {
                builder.append(", held=").append(heldRaw());
            }
            else {
                builder.append(", held=").append(held.name());
            }
        }
        if (hasCrossOnBehalfOfId()) {
            builder.append(", crossOnBehalfOfId=").append(crossOnBehalfOfId());
        }
        if (hasStopPxType()) {
            builder.append(", stopPxType=").append(stopPxType());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
