package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.messages.application;

import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.AttributedQuote;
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
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.OrderRejectReason;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.PriceType;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.PutOrCall;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.SessionEligibility;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.Side;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.StrategyId;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.Subreason;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.TimeInForce;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.types.Codec;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.types.Flyweight;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.types.Message;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.types.TextView;

/**
 * Represents the OrderRejectedMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Order Rejected Message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderRejectedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Rejected Message";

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
     * Where {@link #orderRejectedReturnBitfield1()} starts, from the message's start.
     */
    public static final int ORDER_REJECTED_RETURN_BITFIELD_1_OFFSET = 91;

    /**
     * The decimal places of {@link #priceLong()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_LONG_DECIMALS = 4;

    /**
     * The decimal places of {@link #strikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int STRIKE_PRICE_DECIMALS = 4;

    /**
     * The decimal places of {@link #stopPx()}: its raw integer is the value times ten to this power.
     */
    public static final int STOP_PX_DECIMALS = 4;

    private final TextView clOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView textView = new TextView(60, (byte) '\u0000', false, true);

    private final TextView symbolLongView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView accountView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView clearingFirmView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView clearingAccountView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView preventMatchView = new TextView(3, (byte) '\u0000', false, true);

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

    private final TextView clientIdAttrView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView frequentTraderIdView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView floorDestinationView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView orderOriginView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView crossInitiatorView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView crossOnBehalfOfIdView = new TextView(4, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderRejectedMessage() {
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
        if (hasOrderRejectedReturnBitfield1()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRejectedReturnBitfield2()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRejectedReturnBitfield3()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRejectedReturnBitfield4()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRejectedReturnBitfield5()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRejectedReturnBitfield6()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRejectedReturnBitfield7()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRejectedReturnBitfield8()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRejectedReturnBitfield9()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRejectedReturnBitfield10()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRejectedReturnBitfield11()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRejectedReturnBitfield12()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRejectedReturnBitfield13()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRejectedReturnBitfield14()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRejectedReturnBitfield15()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRejectedReturnBitfield16()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRejectedReturnBitfield17()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRejectedReturnBitfield18()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRejectedReturnBitfield19()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRejectedReturnBitfield20()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRejectedReturnBitfield21()) {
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
        if (hasClientIdAttr()) {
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
        if (hasSessionEligibility()) {
            length += 1;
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
     * Reason for an order rejection. See Order Reason Codes for a list of possible reasons.
     *
     * @return the value, or null when the protocol declares none for {@link #orderRejectReasonRaw()}
     */
    public OrderRejectReason orderRejectReason() {
        return OrderRejectReason.get(orderRejectReasonRaw());
    }

    /**
     * Reason for an order rejection. See Order Reason Codes for a list of possible reasons.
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
     * Gets whether {@link #orderRejectedReturnBitfield1()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRejectedReturnBitfield1() {
        return numberOfReturnBitfields() >= 1L;
    }

    /**
     * BitSet OrderRejected byte 1.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRejectedReturnBitfield1()} says it is not on the wire
     */
    public byte orderRejectedReturnBitfield1() {
        if (!hasOrderRejectedReturnBitfield1()) {
            throw new IllegalStateException("Order Rejected Return Bitfield 1 is not on the wire");
        }
        return buffer.getByte(offset + ORDER_REJECTED_RETURN_BITFIELD_1_OFFSET);
    }

    /**
     * Order Rejected Return Bitfield 1 Side
     *
     * @return bit 0 of {@link #orderRejectedReturnBitfield1()}
     */
    public boolean orderRejectedReturnBitfield1OrderRejectedReturnBitfield1Side() {
        return (orderRejectedReturnBitfield1() & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 1 Peg Difference
     *
     * @return bit 1 of {@link #orderRejectedReturnBitfield1()}
     */
    public boolean orderRejectedReturnBitfield1OrderRejectedReturnBitfield1PegDifference() {
        return ((orderRejectedReturnBitfield1() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 1 Price
     *
     * @return bit 2 of {@link #orderRejectedReturnBitfield1()}
     */
    public boolean orderRejectedReturnBitfield1OrderRejectedReturnBitfield1Price() {
        return ((orderRejectedReturnBitfield1() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 1 Exec Inst
     *
     * @return bit 3 of {@link #orderRejectedReturnBitfield1()}
     */
    public boolean orderRejectedReturnBitfield1OrderRejectedReturnBitfield1ExecInst() {
        return ((orderRejectedReturnBitfield1() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 1 Ord Type
     *
     * @return bit 4 of {@link #orderRejectedReturnBitfield1()}
     */
    public boolean orderRejectedReturnBitfield1OrderRejectedReturnBitfield1OrdType() {
        return ((orderRejectedReturnBitfield1() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 1 Time In Force
     *
     * @return bit 5 of {@link #orderRejectedReturnBitfield1()}
     */
    public boolean orderRejectedReturnBitfield1OrderRejectedReturnBitfield1TimeInForce() {
        return ((orderRejectedReturnBitfield1() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 1 Min Qty
     *
     * @return bit 6 of {@link #orderRejectedReturnBitfield1()}
     */
    public boolean orderRejectedReturnBitfield1OrderRejectedReturnBitfield1MinQty() {
        return ((orderRejectedReturnBitfield1() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 1 Reserved
     *
     * @return bit 7 of {@link #orderRejectedReturnBitfield1()}
     */
    public boolean orderRejectedReturnBitfield1OrderRejectedReturnBitfield1Reserved() {
        return ((orderRejectedReturnBitfield1() >>> 7) & 1L) != 0L;
    }

    /**
     * Gets whether {@link #orderRejectedReturnBitfield2()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRejectedReturnBitfield2() {
        return numberOfReturnBitfields() >= 2L;
    }

    /**
     * BitSet OrderRejected byte 2.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRejectedReturnBitfield2()} says it is not on the wire
     */
    public byte orderRejectedReturnBitfield2() {
        if (!hasOrderRejectedReturnBitfield2()) {
            throw new IllegalStateException("Order Rejected Return Bitfield 2 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRejectedReturnBitfield2());
    }

    /**
     * Order Rejected Return Bitfield 2 Symbol
     *
     * @return bit 0 of {@link #orderRejectedReturnBitfield2()}
     */
    public boolean orderRejectedReturnBitfield2OrderRejectedReturnBitfield2Symbol() {
        return (orderRejectedReturnBitfield2() & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 2 Symbol Sfx
     *
     * @return bit 1 of {@link #orderRejectedReturnBitfield2()}
     */
    public boolean orderRejectedReturnBitfield2OrderRejectedReturnBitfield2SymbolSfx() {
        return ((orderRejectedReturnBitfield2() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 2 Currency
     *
     * @return bit 2 of {@link #orderRejectedReturnBitfield2()}
     */
    public boolean orderRejectedReturnBitfield2OrderRejectedReturnBitfield2Currency() {
        return ((orderRejectedReturnBitfield2() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 2 Id Source
     *
     * @return bit 3 of {@link #orderRejectedReturnBitfield2()}
     */
    public boolean orderRejectedReturnBitfield2OrderRejectedReturnBitfield2IdSource() {
        return ((orderRejectedReturnBitfield2() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 2 Security Id
     *
     * @return bit 4 of {@link #orderRejectedReturnBitfield2()}
     */
    public boolean orderRejectedReturnBitfield2OrderRejectedReturnBitfield2SecurityId() {
        return ((orderRejectedReturnBitfield2() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 2 Security Exchange
     *
     * @return bit 5 of {@link #orderRejectedReturnBitfield2()}
     */
    public boolean orderRejectedReturnBitfield2OrderRejectedReturnBitfield2SecurityExchange() {
        return ((orderRejectedReturnBitfield2() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 2 Capacity
     *
     * @return bit 6 of {@link #orderRejectedReturnBitfield2()}
     */
    public boolean orderRejectedReturnBitfield2OrderRejectedReturnBitfield2Capacity() {
        return ((orderRejectedReturnBitfield2() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 2 Contra Trader
     *
     * @return bit 7 of {@link #orderRejectedReturnBitfield2()}
     */
    public boolean orderRejectedReturnBitfield2OrderRejectedReturnBitfield2ContraTrader() {
        return ((orderRejectedReturnBitfield2() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRejectedReturnBitfield2() {
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRejectedReturnBitfield3()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRejectedReturnBitfield3() {
        return numberOfReturnBitfields() >= 3L;
    }

    /**
     * BitSet OrderRejected byte 3.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRejectedReturnBitfield3()} says it is not on the wire
     */
    public byte orderRejectedReturnBitfield3() {
        if (!hasOrderRejectedReturnBitfield3()) {
            throw new IllegalStateException("Order Rejected Return Bitfield 3 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRejectedReturnBitfield3());
    }

    /**
     * Order Rejected Return Bitfield 3 Account
     *
     * @return bit 0 of {@link #orderRejectedReturnBitfield3()}
     */
    public boolean orderRejectedReturnBitfield3OrderRejectedReturnBitfield3Account() {
        return (orderRejectedReturnBitfield3() & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 3 Clearing Firm
     *
     * @return bit 1 of {@link #orderRejectedReturnBitfield3()}
     */
    public boolean orderRejectedReturnBitfield3OrderRejectedReturnBitfield3ClearingFirm() {
        return ((orderRejectedReturnBitfield3() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 3 Clearing Account
     *
     * @return bit 2 of {@link #orderRejectedReturnBitfield3()}
     */
    public boolean orderRejectedReturnBitfield3OrderRejectedReturnBitfield3ClearingAccount() {
        return ((orderRejectedReturnBitfield3() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 3 Display Indicator
     *
     * @return bit 3 of {@link #orderRejectedReturnBitfield3()}
     */
    public boolean orderRejectedReturnBitfield3OrderRejectedReturnBitfield3DisplayIndicator() {
        return ((orderRejectedReturnBitfield3() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 3 Max Floor
     *
     * @return bit 4 of {@link #orderRejectedReturnBitfield3()}
     */
    public boolean orderRejectedReturnBitfield3OrderRejectedReturnBitfield3MaxFloor() {
        return ((orderRejectedReturnBitfield3() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 3 Discretion Amount
     *
     * @return bit 5 of {@link #orderRejectedReturnBitfield3()}
     */
    public boolean orderRejectedReturnBitfield3OrderRejectedReturnBitfield3DiscretionAmount() {
        return ((orderRejectedReturnBitfield3() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 3 Order Qty
     *
     * @return bit 6 of {@link #orderRejectedReturnBitfield3()}
     */
    public boolean orderRejectedReturnBitfield3OrderRejectedReturnBitfield3OrderQty() {
        return ((orderRejectedReturnBitfield3() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 3 Prevent Match
     *
     * @return bit 7 of {@link #orderRejectedReturnBitfield3()}
     */
    public boolean orderRejectedReturnBitfield3OrderRejectedReturnBitfield3PreventMatch() {
        return ((orderRejectedReturnBitfield3() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRejectedReturnBitfield3() {
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRejectedReturnBitfield4()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRejectedReturnBitfield4() {
        return numberOfReturnBitfields() >= 4L;
    }

    /**
     * BitSet OrderRejected byte 4.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRejectedReturnBitfield4()} says it is not on the wire
     */
    public byte orderRejectedReturnBitfield4() {
        if (!hasOrderRejectedReturnBitfield4()) {
            throw new IllegalStateException("Order Rejected Return Bitfield 4 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRejectedReturnBitfield4());
    }

    /**
     * Order Rejected Return Bitfield 4 Maturity Date
     *
     * @return bit 0 of {@link #orderRejectedReturnBitfield4()}
     */
    public boolean orderRejectedReturnBitfield4OrderRejectedReturnBitfield4MaturityDate() {
        return (orderRejectedReturnBitfield4() & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 4 Strike Price
     *
     * @return bit 1 of {@link #orderRejectedReturnBitfield4()}
     */
    public boolean orderRejectedReturnBitfield4OrderRejectedReturnBitfield4StrikePrice() {
        return ((orderRejectedReturnBitfield4() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 4 Put Or Call
     *
     * @return bit 2 of {@link #orderRejectedReturnBitfield4()}
     */
    public boolean orderRejectedReturnBitfield4OrderRejectedReturnBitfield4PutOrCall() {
        return ((orderRejectedReturnBitfield4() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 4 Open Close
     *
     * @return bit 3 of {@link #orderRejectedReturnBitfield4()}
     */
    public boolean orderRejectedReturnBitfield4OrderRejectedReturnBitfield4OpenClose() {
        return ((orderRejectedReturnBitfield4() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 4 Cl Ord Id Batch
     *
     * @return bit 4 of {@link #orderRejectedReturnBitfield4()}
     */
    public boolean orderRejectedReturnBitfield4OrderRejectedReturnBitfield4ClOrdIdBatch() {
        return ((orderRejectedReturnBitfield4() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 4 Corrected Size
     *
     * @return bit 5 of {@link #orderRejectedReturnBitfield4()}
     */
    public boolean orderRejectedReturnBitfield4OrderRejectedReturnBitfield4CorrectedSize() {
        return ((orderRejectedReturnBitfield4() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 4 Party Id
     *
     * @return bit 6 of {@link #orderRejectedReturnBitfield4()}
     */
    public boolean orderRejectedReturnBitfield4OrderRejectedReturnBitfield4PartyId() {
        return ((orderRejectedReturnBitfield4() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 4 Access Fee
     *
     * @return bit 7 of {@link #orderRejectedReturnBitfield4()}
     */
    public boolean orderRejectedReturnBitfield4OrderRejectedReturnBitfield4AccessFee() {
        return ((orderRejectedReturnBitfield4() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRejectedReturnBitfield4() {
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRejectedReturnBitfield5()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRejectedReturnBitfield5() {
        return numberOfReturnBitfields() >= 5L;
    }

    /**
     * BitSet OrderRejected byte 5.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRejectedReturnBitfield5()} says it is not on the wire
     */
    public byte orderRejectedReturnBitfield5() {
        if (!hasOrderRejectedReturnBitfield5()) {
            throw new IllegalStateException("Order Rejected Return Bitfield 5 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRejectedReturnBitfield5());
    }

    /**
     * Order Rejected Return Bitfield 5 Orig Cl Ord Id
     *
     * @return bit 0 of {@link #orderRejectedReturnBitfield5()}
     */
    public boolean orderRejectedReturnBitfield5OrderRejectedReturnBitfield5OrigClOrdId() {
        return (orderRejectedReturnBitfield5() & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 5 Leaves Qty
     *
     * @return bit 1 of {@link #orderRejectedReturnBitfield5()}
     */
    public boolean orderRejectedReturnBitfield5OrderRejectedReturnBitfield5LeavesQty() {
        return ((orderRejectedReturnBitfield5() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 5 Last Shares
     *
     * @return bit 2 of {@link #orderRejectedReturnBitfield5()}
     */
    public boolean orderRejectedReturnBitfield5OrderRejectedReturnBitfield5LastShares() {
        return ((orderRejectedReturnBitfield5() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 5 Last Px
     *
     * @return bit 3 of {@link #orderRejectedReturnBitfield5()}
     */
    public boolean orderRejectedReturnBitfield5OrderRejectedReturnBitfield5LastPx() {
        return ((orderRejectedReturnBitfield5() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 5 Display Price
     *
     * @return bit 4 of {@link #orderRejectedReturnBitfield5()}
     */
    public boolean orderRejectedReturnBitfield5OrderRejectedReturnBitfield5DisplayPrice() {
        return ((orderRejectedReturnBitfield5() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 5 Working Price
     *
     * @return bit 5 of {@link #orderRejectedReturnBitfield5()}
     */
    public boolean orderRejectedReturnBitfield5OrderRejectedReturnBitfield5WorkingPrice() {
        return ((orderRejectedReturnBitfield5() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 5 Base Liquidity Indicator
     *
     * @return bit 6 of {@link #orderRejectedReturnBitfield5()}
     */
    public boolean orderRejectedReturnBitfield5OrderRejectedReturnBitfield5BaseLiquidityIndicator() {
        return ((orderRejectedReturnBitfield5() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 5 Expire Time
     *
     * @return bit 7 of {@link #orderRejectedReturnBitfield5()}
     */
    public boolean orderRejectedReturnBitfield5OrderRejectedReturnBitfield5ExpireTime() {
        return ((orderRejectedReturnBitfield5() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRejectedReturnBitfield5() {
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRejectedReturnBitfield6()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRejectedReturnBitfield6() {
        return numberOfReturnBitfields() >= 6L;
    }

    /**
     * BitSet OrderRejected byte 6.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRejectedReturnBitfield6()} says it is not on the wire
     */
    public byte orderRejectedReturnBitfield6() {
        if (!hasOrderRejectedReturnBitfield6()) {
            throw new IllegalStateException("Order Rejected Return Bitfield 6 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRejectedReturnBitfield6());
    }

    /**
     * Order Rejected Return Bitfield 6 Secondary Order Id
     *
     * @return bit 0 of {@link #orderRejectedReturnBitfield6()}
     */
    public boolean orderRejectedReturnBitfield6OrderRejectedReturnBitfield6SecondaryOrderId() {
        return (orderRejectedReturnBitfield6() & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 6 Ccp
     *
     * @return bit 1 of {@link #orderRejectedReturnBitfield6()}
     */
    public boolean orderRejectedReturnBitfield6OrderRejectedReturnBitfield6Ccp() {
        return ((orderRejectedReturnBitfield6() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 6 Contra Capacity
     *
     * @return bit 2 of {@link #orderRejectedReturnBitfield6()}
     */
    public boolean orderRejectedReturnBitfield6OrderRejectedReturnBitfield6ContraCapacity() {
        return ((orderRejectedReturnBitfield6() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 6 Attributed Quote
     *
     * @return bit 3 of {@link #orderRejectedReturnBitfield6()}
     */
    public boolean orderRejectedReturnBitfield6OrderRejectedReturnBitfield6AttributedQuote() {
        return ((orderRejectedReturnBitfield6() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 6 Ext Exec Inst
     *
     * @return bit 4 of {@link #orderRejectedReturnBitfield6()}
     */
    public boolean orderRejectedReturnBitfield6OrderRejectedReturnBitfield6ExtExecInst() {
        return ((orderRejectedReturnBitfield6() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 6 Bulk Order Ids
     *
     * @return bit 5 of {@link #orderRejectedReturnBitfield6()}
     */
    public boolean orderRejectedReturnBitfield6OrderRejectedReturnBitfield6BulkOrderIds() {
        return ((orderRejectedReturnBitfield6() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 6 Bulk Reject Reasons
     *
     * @return bit 6 of {@link #orderRejectedReturnBitfield6()}
     */
    public boolean orderRejectedReturnBitfield6OrderRejectedReturnBitfield6BulkRejectReasons() {
        return ((orderRejectedReturnBitfield6() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 6 Party Role
     *
     * @return bit 7 of {@link #orderRejectedReturnBitfield6()}
     */
    public boolean orderRejectedReturnBitfield6OrderRejectedReturnBitfield6PartyRole() {
        return ((orderRejectedReturnBitfield6() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRejectedReturnBitfield6() {
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRejectedReturnBitfield7()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRejectedReturnBitfield7() {
        return numberOfReturnBitfields() >= 7L;
    }

    /**
     * BitSet OrderRejected byte 7.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRejectedReturnBitfield7()} says it is not on the wire
     */
    public byte orderRejectedReturnBitfield7() {
        if (!hasOrderRejectedReturnBitfield7()) {
            throw new IllegalStateException("Order Rejected Return Bitfield 7 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRejectedReturnBitfield7());
    }

    /**
     * Order Rejected Return Bitfield 7 Sub Liquidity Indicator
     *
     * @return bit 0 of {@link #orderRejectedReturnBitfield7()}
     */
    public boolean orderRejectedReturnBitfield7OrderRejectedReturnBitfield7SubLiquidityIndicator() {
        return (orderRejectedReturnBitfield7() & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 7 Trade Report Type Return
     *
     * @return bit 1 of {@link #orderRejectedReturnBitfield7()}
     */
    public boolean orderRejectedReturnBitfield7OrderRejectedReturnBitfield7TradeReportTypeReturn() {
        return ((orderRejectedReturnBitfield7() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 7 Trade Publish Ind Return
     *
     * @return bit 2 of {@link #orderRejectedReturnBitfield7()}
     */
    public boolean orderRejectedReturnBitfield7OrderRejectedReturnBitfield7TradePublishIndReturn() {
        return ((orderRejectedReturnBitfield7() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 7 Text
     *
     * @return bit 3 of {@link #orderRejectedReturnBitfield7()}
     */
    public boolean orderRejectedReturnBitfield7OrderRejectedReturnBitfield7Text() {
        return ((orderRejectedReturnBitfield7() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 7 Bid
     *
     * @return bit 4 of {@link #orderRejectedReturnBitfield7()}
     */
    public boolean orderRejectedReturnBitfield7OrderRejectedReturnBitfield7Bid() {
        return ((orderRejectedReturnBitfield7() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 7 Offer
     *
     * @return bit 5 of {@link #orderRejectedReturnBitfield7()}
     */
    public boolean orderRejectedReturnBitfield7OrderRejectedReturnBitfield7Offer() {
        return ((orderRejectedReturnBitfield7() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 7 Large Size
     *
     * @return bit 6 of {@link #orderRejectedReturnBitfield7()}
     */
    public boolean orderRejectedReturnBitfield7OrderRejectedReturnBitfield7LargeSize() {
        return ((orderRejectedReturnBitfield7() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 7 Last Mkt
     *
     * @return bit 7 of {@link #orderRejectedReturnBitfield7()}
     */
    public boolean orderRejectedReturnBitfield7OrderRejectedReturnBitfield7LastMkt() {
        return ((orderRejectedReturnBitfield7() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRejectedReturnBitfield7() {
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRejectedReturnBitfield8()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRejectedReturnBitfield8() {
        return numberOfReturnBitfields() >= 8L;
    }

    /**
     * BitSet OrderRejected byte 8.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRejectedReturnBitfield8()} says it is not on the wire
     */
    public byte orderRejectedReturnBitfield8() {
        if (!hasOrderRejectedReturnBitfield8()) {
            throw new IllegalStateException("Order Rejected Return Bitfield 8 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRejectedReturnBitfield8());
    }

    /**
     * Order Rejected Return Bitfield 8 Fee Code
     *
     * @return bit 0 of {@link #orderRejectedReturnBitfield8()}
     */
    public boolean orderRejectedReturnBitfield8OrderRejectedReturnBitfield8FeeCode() {
        return (orderRejectedReturnBitfield8() & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 8 Echo Text
     *
     * @return bit 1 of {@link #orderRejectedReturnBitfield8()}
     */
    public boolean orderRejectedReturnBitfield8OrderRejectedReturnBitfield8EchoText() {
        return ((orderRejectedReturnBitfield8() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 8 Stop Px
     *
     * @return bit 2 of {@link #orderRejectedReturnBitfield8()}
     */
    public boolean orderRejectedReturnBitfield8OrderRejectedReturnBitfield8StopPx() {
        return ((orderRejectedReturnBitfield8() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 8 Routing Inst
     *
     * @return bit 3 of {@link #orderRejectedReturnBitfield8()}
     */
    public boolean orderRejectedReturnBitfield8OrderRejectedReturnBitfield8RoutingInst() {
        return ((orderRejectedReturnBitfield8() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 8 Rout Strategy
     *
     * @return bit 4 of {@link #orderRejectedReturnBitfield8()}
     */
    public boolean orderRejectedReturnBitfield8OrderRejectedReturnBitfield8RoutStrategy() {
        return ((orderRejectedReturnBitfield8() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 8 Route Delivery Method
     *
     * @return bit 5 of {@link #orderRejectedReturnBitfield8()}
     */
    public boolean orderRejectedReturnBitfield8OrderRejectedReturnBitfield8RouteDeliveryMethod() {
        return ((orderRejectedReturnBitfield8() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 8 Ex Destination
     *
     * @return bit 6 of {@link #orderRejectedReturnBitfield8()}
     */
    public boolean orderRejectedReturnBitfield8OrderRejectedReturnBitfield8ExDestination() {
        return ((orderRejectedReturnBitfield8() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 8 Trade Report Ref Id
     *
     * @return bit 7 of {@link #orderRejectedReturnBitfield8()}
     */
    public boolean orderRejectedReturnBitfield8OrderRejectedReturnBitfield8TradeReportRefId() {
        return ((orderRejectedReturnBitfield8() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRejectedReturnBitfield8() {
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRejectedReturnBitfield9()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRejectedReturnBitfield9() {
        return numberOfReturnBitfields() >= 9L;
    }

    /**
     * BitSet OrderRejected byte 9.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRejectedReturnBitfield9()} says it is not on the wire
     */
    public byte orderRejectedReturnBitfield9() {
        if (!hasOrderRejectedReturnBitfield9()) {
            throw new IllegalStateException("Order Rejected Return Bitfield 9 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRejectedReturnBitfield9());
    }

    /**
     * Order Rejected Return Bitfield 9 Marketing Fee Code
     *
     * @return bit 0 of {@link #orderRejectedReturnBitfield9()}
     */
    public boolean orderRejectedReturnBitfield9OrderRejectedReturnBitfield9MarketingFeeCode() {
        return (orderRejectedReturnBitfield9() & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 9 Target Party Id
     *
     * @return bit 1 of {@link #orderRejectedReturnBitfield9()}
     */
    public boolean orderRejectedReturnBitfield9OrderRejectedReturnBitfield9TargetPartyId() {
        return ((orderRejectedReturnBitfield9() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 9 Auction Id
     *
     * @return bit 2 of {@link #orderRejectedReturnBitfield9()}
     */
    public boolean orderRejectedReturnBitfield9OrderRejectedReturnBitfield9AuctionId() {
        return ((orderRejectedReturnBitfield9() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 9 Order Category
     *
     * @return bit 3 of {@link #orderRejectedReturnBitfield9()}
     */
    public boolean orderRejectedReturnBitfield9OrderRejectedReturnBitfield9OrderCategory() {
        return ((orderRejectedReturnBitfield9() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 9 Liquidity Provision
     *
     * @return bit 4 of {@link #orderRejectedReturnBitfield9()}
     */
    public boolean orderRejectedReturnBitfield9OrderRejectedReturnBitfield9LiquidityProvision() {
        return ((orderRejectedReturnBitfield9() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 9 Cmta Number
     *
     * @return bit 5 of {@link #orderRejectedReturnBitfield9()}
     */
    public boolean orderRejectedReturnBitfield9OrderRejectedReturnBitfield9CmtaNumber() {
        return ((orderRejectedReturnBitfield9() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 9 Cross Type
     *
     * @return bit 6 of {@link #orderRejectedReturnBitfield9()}
     */
    public boolean orderRejectedReturnBitfield9OrderRejectedReturnBitfield9CrossType() {
        return ((orderRejectedReturnBitfield9() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 9 Cross Prioritization
     *
     * @return bit 7 of {@link #orderRejectedReturnBitfield9()}
     */
    public boolean orderRejectedReturnBitfield9OrderRejectedReturnBitfield9CrossPrioritization() {
        return ((orderRejectedReturnBitfield9() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRejectedReturnBitfield9() {
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRejectedReturnBitfield10()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRejectedReturnBitfield10() {
        return numberOfReturnBitfields() >= 10L;
    }

    /**
     * BitSet OrderRejected byte 10.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRejectedReturnBitfield10()} says it is not on the wire
     */
    public byte orderRejectedReturnBitfield10() {
        if (!hasOrderRejectedReturnBitfield10()) {
            throw new IllegalStateException("Order Rejected Return Bitfield 10 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRejectedReturnBitfield10());
    }

    /**
     * Order Rejected Return Bitfield 10 Cross Id
     *
     * @return bit 0 of {@link #orderRejectedReturnBitfield10()}
     */
    public boolean orderRejectedReturnBitfield10OrderRejectedReturnBitfield10CrossId() {
        return (orderRejectedReturnBitfield10() & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 10 Alloc Qty
     *
     * @return bit 1 of {@link #orderRejectedReturnBitfield10()}
     */
    public boolean orderRejectedReturnBitfield10OrderRejectedReturnBitfield10AllocQty() {
        return ((orderRejectedReturnBitfield10() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 10 Give Up Firm Id
     *
     * @return bit 2 of {@link #orderRejectedReturnBitfield10()}
     */
    public boolean orderRejectedReturnBitfield10OrderRejectedReturnBitfield10GiveUpFirmId() {
        return ((orderRejectedReturnBitfield10() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 10 Routing Firm Id
     *
     * @return bit 3 of {@link #orderRejectedReturnBitfield10()}
     */
    public boolean orderRejectedReturnBitfield10OrderRejectedReturnBitfield10RoutingFirmId() {
        return ((orderRejectedReturnBitfield10() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 10 Waiver Type
     *
     * @return bit 4 of {@link #orderRejectedReturnBitfield10()}
     */
    public boolean orderRejectedReturnBitfield10OrderRejectedReturnBitfield10WaiverType() {
        return ((orderRejectedReturnBitfield10() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 10 Cross Exclusion Indicator
     *
     * @return bit 5 of {@link #orderRejectedReturnBitfield10()}
     */
    public boolean orderRejectedReturnBitfield10OrderRejectedReturnBitfield10CrossExclusionIndicator() {
        return ((orderRejectedReturnBitfield10() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 10 Price Formation
     *
     * @return bit 6 of {@link #orderRejectedReturnBitfield10()}
     */
    public boolean orderRejectedReturnBitfield10OrderRejectedReturnBitfield10PriceFormation() {
        return ((orderRejectedReturnBitfield10() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 10 Client Qualified Role
     *
     * @return bit 7 of {@link #orderRejectedReturnBitfield10()}
     */
    public boolean orderRejectedReturnBitfield10OrderRejectedReturnBitfield10ClientQualifiedRole() {
        return ((orderRejectedReturnBitfield10() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRejectedReturnBitfield10() {
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRejectedReturnBitfield11()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRejectedReturnBitfield11() {
        return numberOfReturnBitfields() >= 11L;
    }

    /**
     * BitSet OrderRejected byte 11.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRejectedReturnBitfield11()} says it is not on the wire
     */
    public byte orderRejectedReturnBitfield11() {
        if (!hasOrderRejectedReturnBitfield11()) {
            throw new IllegalStateException("Order Rejected Return Bitfield 11 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRejectedReturnBitfield11());
    }

    /**
     * Order Rejected Return Bitfield 11 Client Id Attr
     *
     * @return bit 0 of {@link #orderRejectedReturnBitfield11()}
     */
    public boolean orderRejectedReturnBitfield11OrderRejectedReturnBitfield11ClientIdAttr() {
        return (orderRejectedReturnBitfield11() & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 11 Investor Id
     *
     * @return bit 1 of {@link #orderRejectedReturnBitfield11()}
     */
    public boolean orderRejectedReturnBitfield11OrderRejectedReturnBitfield11InvestorId() {
        return ((orderRejectedReturnBitfield11() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 11 Executor Id
     *
     * @return bit 2 of {@link #orderRejectedReturnBitfield11()}
     */
    public boolean orderRejectedReturnBitfield11OrderRejectedReturnBitfield11ExecutorId() {
        return ((orderRejectedReturnBitfield11() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 11 Order Origination
     *
     * @return bit 3 of {@link #orderRejectedReturnBitfield11()}
     */
    public boolean orderRejectedReturnBitfield11OrderRejectedReturnBitfield11OrderOrigination() {
        return ((orderRejectedReturnBitfield11() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 11 Algo
     *
     * @return bit 4 of {@link #orderRejectedReturnBitfield11()}
     */
    public boolean orderRejectedReturnBitfield11OrderRejectedReturnBitfield11Algo() {
        return ((orderRejectedReturnBitfield11() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 11 Deferral Reason
     *
     * @return bit 5 of {@link #orderRejectedReturnBitfield11()}
     */
    public boolean orderRejectedReturnBitfield11OrderRejectedReturnBitfield11DeferralReason() {
        return ((orderRejectedReturnBitfield11() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 11 Investor Qualified Role
     *
     * @return bit 6 of {@link #orderRejectedReturnBitfield11()}
     */
    public boolean orderRejectedReturnBitfield11OrderRejectedReturnBitfield11InvestorQualifiedRole() {
        return ((orderRejectedReturnBitfield11() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 11 Executor Qualified Role
     *
     * @return bit 7 of {@link #orderRejectedReturnBitfield11()}
     */
    public boolean orderRejectedReturnBitfield11OrderRejectedReturnBitfield11ExecutorQualifiedRole() {
        return ((orderRejectedReturnBitfield11() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRejectedReturnBitfield11() {
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRejectedReturnBitfield12()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRejectedReturnBitfield12() {
        return numberOfReturnBitfields() >= 12L;
    }

    /**
     * BitSet OrderRejected byte 12.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRejectedReturnBitfield12()} says it is not on the wire
     */
    public byte orderRejectedReturnBitfield12() {
        if (!hasOrderRejectedReturnBitfield12()) {
            throw new IllegalStateException("Order Rejected Return Bitfield 12 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRejectedReturnBitfield12());
    }

    /**
     * Order Rejected Return Bitfield 12 Cti Code
     *
     * @return bit 0 of {@link #orderRejectedReturnBitfield12()}
     */
    public boolean orderRejectedReturnBitfield12OrderRejectedReturnBitfield12CtiCode() {
        return (orderRejectedReturnBitfield12() & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 12 Manual Order Indicator
     *
     * @return bit 1 of {@link #orderRejectedReturnBitfield12()}
     */
    public boolean orderRejectedReturnBitfield12OrderRejectedReturnBitfield12ManualOrderIndicator() {
        return ((orderRejectedReturnBitfield12() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 12 Operator Id
     *
     * @return bit 2 of {@link #orderRejectedReturnBitfield12()}
     */
    public boolean orderRejectedReturnBitfield12OrderRejectedReturnBitfield12OperatorId() {
        return ((orderRejectedReturnBitfield12() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 12 Trade Date
     *
     * @return bit 3 of {@link #orderRejectedReturnBitfield12()}
     */
    public boolean orderRejectedReturnBitfield12OrderRejectedReturnBitfield12TradeDate() {
        return ((orderRejectedReturnBitfield12() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 12 Clearing Price
     *
     * @return bit 4 of {@link #orderRejectedReturnBitfield12()}
     */
    public boolean orderRejectedReturnBitfield12OrderRejectedReturnBitfield12ClearingPrice() {
        return ((orderRejectedReturnBitfield12() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 12 Clearing Size
     *
     * @return bit 5 of {@link #orderRejectedReturnBitfield12()}
     */
    public boolean orderRejectedReturnBitfield12OrderRejectedReturnBitfield12ClearingSize() {
        return ((orderRejectedReturnBitfield12() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 12 Clearing Symbol
     *
     * @return bit 6 of {@link #orderRejectedReturnBitfield12()}
     */
    public boolean orderRejectedReturnBitfield12OrderRejectedReturnBitfield12ClearingSymbol() {
        return ((orderRejectedReturnBitfield12() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 12 Clearing Optional Data
     *
     * @return bit 7 of {@link #orderRejectedReturnBitfield12()}
     */
    public boolean orderRejectedReturnBitfield12OrderRejectedReturnBitfield12ClearingOptionalData() {
        return ((orderRejectedReturnBitfield12() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRejectedReturnBitfield12() {
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRejectedReturnBitfield13()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRejectedReturnBitfield13() {
        return numberOfReturnBitfields() >= 13L;
    }

    /**
     * BitSet OrderRejected byte 13.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRejectedReturnBitfield13()} says it is not on the wire
     */
    public byte orderRejectedReturnBitfield13() {
        if (!hasOrderRejectedReturnBitfield13()) {
            throw new IllegalStateException("Order Rejected Return Bitfield 13 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRejectedReturnBitfield13());
    }

    /**
     * Order Rejected Return Bitfield 13 Cum Qty
     *
     * @return bit 0 of {@link #orderRejectedReturnBitfield13()}
     */
    public boolean orderRejectedReturnBitfield13OrderRejectedReturnBitfield13CumQty() {
        return (orderRejectedReturnBitfield13() & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 13 Day Order Qty
     *
     * @return bit 1 of {@link #orderRejectedReturnBitfield13()}
     */
    public boolean orderRejectedReturnBitfield13OrderRejectedReturnBitfield13DayOrderQty() {
        return ((orderRejectedReturnBitfield13() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 13 Day Cum Qty
     *
     * @return bit 2 of {@link #orderRejectedReturnBitfield13()}
     */
    public boolean orderRejectedReturnBitfield13OrderRejectedReturnBitfield13DayCumQty() {
        return ((orderRejectedReturnBitfield13() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 13 Avg Px
     *
     * @return bit 3 of {@link #orderRejectedReturnBitfield13()}
     */
    public boolean orderRejectedReturnBitfield13OrderRejectedReturnBitfield13AvgPx() {
        return ((orderRejectedReturnBitfield13() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 13 Day Avg Px
     *
     * @return bit 4 of {@link #orderRejectedReturnBitfield13()}
     */
    public boolean orderRejectedReturnBitfield13OrderRejectedReturnBitfield13DayAvgPx() {
        return ((orderRejectedReturnBitfield13() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 13 Pending Status
     *
     * @return bit 5 of {@link #orderRejectedReturnBitfield13()}
     */
    public boolean orderRejectedReturnBitfield13OrderRejectedReturnBitfield13PendingStatus() {
        return ((orderRejectedReturnBitfield13() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 13 Drill Thru Protection
     *
     * @return bit 6 of {@link #orderRejectedReturnBitfield13()}
     */
    public boolean orderRejectedReturnBitfield13OrderRejectedReturnBitfield13DrillThruProtection() {
        return ((orderRejectedReturnBitfield13() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 13 Multileg Reporting Type
     *
     * @return bit 7 of {@link #orderRejectedReturnBitfield13()}
     */
    public boolean orderRejectedReturnBitfield13OrderRejectedReturnBitfield13MultilegReportingType() {
        return ((orderRejectedReturnBitfield13() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRejectedReturnBitfield13() {
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRejectedReturnBitfield14()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRejectedReturnBitfield14() {
        return numberOfReturnBitfields() >= 14L;
    }

    /**
     * BitSet OrderRejected byte 14.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRejectedReturnBitfield14()} says it is not on the wire
     */
    public byte orderRejectedReturnBitfield14() {
        if (!hasOrderRejectedReturnBitfield14()) {
            throw new IllegalStateException("Order Rejected Return Bitfield 14 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRejectedReturnBitfield14());
    }

    /**
     * Order Rejected Return Bitfield 14 Leg Cfi Code
     *
     * @return bit 0 of {@link #orderRejectedReturnBitfield14()}
     */
    public boolean orderRejectedReturnBitfield14OrderRejectedReturnBitfield14LegCfiCode() {
        return (orderRejectedReturnBitfield14() & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 14 Leg Maturity Date
     *
     * @return bit 1 of {@link #orderRejectedReturnBitfield14()}
     */
    public boolean orderRejectedReturnBitfield14OrderRejectedReturnBitfield14LegMaturityDate() {
        return ((orderRejectedReturnBitfield14() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 14 Leg Strike Price
     *
     * @return bit 2 of {@link #orderRejectedReturnBitfield14()}
     */
    public boolean orderRejectedReturnBitfield14OrderRejectedReturnBitfield14LegStrikePrice() {
        return ((orderRejectedReturnBitfield14() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 14 Room Id
     *
     * @return bit 3 of {@link #orderRejectedReturnBitfield14()}
     */
    public boolean orderRejectedReturnBitfield14OrderRejectedReturnBitfield14RoomId() {
        return ((orderRejectedReturnBitfield14() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 14 Secondary Exec Id
     *
     * @return bit 4 of {@link #orderRejectedReturnBitfield14()}
     */
    public boolean orderRejectedReturnBitfield14OrderRejectedReturnBitfield14SecondaryExecId() {
        return ((orderRejectedReturnBitfield14() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 14 User Request Id
     *
     * @return bit 5 of {@link #orderRejectedReturnBitfield14()}
     */
    public boolean orderRejectedReturnBitfield14OrderRejectedReturnBitfield14UserRequestId() {
        return ((orderRejectedReturnBitfield14() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 14 Sis Username
     *
     * @return bit 6 of {@link #orderRejectedReturnBitfield14()}
     */
    public boolean orderRejectedReturnBitfield14OrderRejectedReturnBitfield14SisUsername() {
        return ((orderRejectedReturnBitfield14() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 14 User Status
     *
     * @return bit 7 of {@link #orderRejectedReturnBitfield14()}
     */
    public boolean orderRejectedReturnBitfield14OrderRejectedReturnBitfield14UserStatus() {
        return ((orderRejectedReturnBitfield14() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRejectedReturnBitfield14() {
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRejectedReturnBitfield15()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRejectedReturnBitfield15() {
        return numberOfReturnBitfields() >= 15L;
    }

    /**
     * BitSet OrderRejected byte 15.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRejectedReturnBitfield15()} says it is not on the wire
     */
    public byte orderRejectedReturnBitfield15() {
        if (!hasOrderRejectedReturnBitfield15()) {
            throw new IllegalStateException("Order Rejected Return Bitfield 15 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRejectedReturnBitfield15());
    }

    /**
     * Order Rejected Return Bitfield 15 Trade Reporting Indicato
     *
     * @return bit 0 of {@link #orderRejectedReturnBitfield15()}
     */
    public boolean orderRejectedReturnBitfield15OrderRejectedReturnBitfield15TradeReportingIndicato() {
        return (orderRejectedReturnBitfield15() & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 15 Equity Party Id
     *
     * @return bit 1 of {@link #orderRejectedReturnBitfield15()}
     */
    public boolean orderRejectedReturnBitfield15OrderRejectedReturnBitfield15EquityPartyId() {
        return ((orderRejectedReturnBitfield15() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 15 Equity Nbbo Protect
     *
     * @return bit 2 of {@link #orderRejectedReturnBitfield15()}
     */
    public boolean orderRejectedReturnBitfield15OrderRejectedReturnBitfield15EquityNbboProtect() {
        return ((orderRejectedReturnBitfield15() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 15 Mass Cancel Id
     *
     * @return bit 3 of {@link #orderRejectedReturnBitfield15()}
     */
    public boolean orderRejectedReturnBitfield15OrderRejectedReturnBitfield15MassCancelId() {
        return ((orderRejectedReturnBitfield15() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 15 Trade Publish Ind
     *
     * @return bit 4 of {@link #orderRejectedReturnBitfield15()}
     */
    public boolean orderRejectedReturnBitfield15OrderRejectedReturnBitfield15TradePublishInd() {
        return ((orderRejectedReturnBitfield15() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 15 Report Time
     *
     * @return bit 5 of {@link #orderRejectedReturnBitfield15()}
     */
    public boolean orderRejectedReturnBitfield15OrderRejectedReturnBitfield15ReportTime() {
        return ((orderRejectedReturnBitfield15() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 15 Leg Symbol Sfx
     *
     * @return bit 6 of {@link #orderRejectedReturnBitfield15()}
     */
    public boolean orderRejectedReturnBitfield15OrderRejectedReturnBitfield15LegSymbolSfx() {
        return ((orderRejectedReturnBitfield15() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 15 Client Id Attr
     *
     * @return bit 7 of {@link #orderRejectedReturnBitfield15()}
     */
    public boolean orderRejectedReturnBitfield15OrderRejectedReturnBitfield15ClientIdAttr() {
        return ((orderRejectedReturnBitfield15() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRejectedReturnBitfield15() {
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRejectedReturnBitfield16()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRejectedReturnBitfield16() {
        return numberOfReturnBitfields() >= 16L;
    }

    /**
     * BitSet OrderRejected byte 16.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRejectedReturnBitfield16()} says it is not on the wire
     */
    public byte orderRejectedReturnBitfield16() {
        if (!hasOrderRejectedReturnBitfield16()) {
            throw new IllegalStateException("Order Rejected Return Bitfield 16 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRejectedReturnBitfield16());
    }

    /**
     * Order Rejected Return Bitfield 16 Frequent Trader Id
     *
     * @return bit 0 of {@link #orderRejectedReturnBitfield16()}
     */
    public boolean orderRejectedReturnBitfield16OrderRejectedReturnBitfield16FrequentTraderId() {
        return (orderRejectedReturnBitfield16() & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 16 Session Eligibility
     *
     * @return bit 1 of {@link #orderRejectedReturnBitfield16()}
     */
    public boolean orderRejectedReturnBitfield16OrderRejectedReturnBitfield16SessionEligibility() {
        return ((orderRejectedReturnBitfield16() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 16 Combo Order
     *
     * @return bit 2 of {@link #orderRejectedReturnBitfield16()}
     */
    public boolean orderRejectedReturnBitfield16OrderRejectedReturnBitfield16ComboOrder() {
        return ((orderRejectedReturnBitfield16() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 16 Compression
     *
     * @return bit 3 of {@link #orderRejectedReturnBitfield16()}
     */
    public boolean orderRejectedReturnBitfield16OrderRejectedReturnBitfield16Compression() {
        return ((orderRejectedReturnBitfield16() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 16 Floor Destination
     *
     * @return bit 4 of {@link #orderRejectedReturnBitfield16()}
     */
    public boolean orderRejectedReturnBitfield16OrderRejectedReturnBitfield16FloorDestination() {
        return ((orderRejectedReturnBitfield16() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 16 Floor Routing Inst
     *
     * @return bit 5 of {@link #orderRejectedReturnBitfield16()}
     */
    public boolean orderRejectedReturnBitfield16OrderRejectedReturnBitfield16FloorRoutingInst() {
        return ((orderRejectedReturnBitfield16() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 16 Multi Class Sprd
     *
     * @return bit 6 of {@link #orderRejectedReturnBitfield16()}
     */
    public boolean orderRejectedReturnBitfield16OrderRejectedReturnBitfield16MultiClassSprd() {
        return ((orderRejectedReturnBitfield16() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 16 Order Origin
     *
     * @return bit 7 of {@link #orderRejectedReturnBitfield16()}
     */
    public boolean orderRejectedReturnBitfield16OrderRejectedReturnBitfield16OrderOrigin() {
        return ((orderRejectedReturnBitfield16() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRejectedReturnBitfield16() {
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRejectedReturnBitfield17()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRejectedReturnBitfield17() {
        return numberOfReturnBitfields() >= 17L;
    }

    /**
     * BitSet OrderRejected byte 17.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRejectedReturnBitfield17()} says it is not on the wire
     */
    public byte orderRejectedReturnBitfield17() {
        if (!hasOrderRejectedReturnBitfield17()) {
            throw new IllegalStateException("Order Rejected Return Bitfield 17 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRejectedReturnBitfield17());
    }

    /**
     * Order Rejected Return Bitfield 17 Price Type
     *
     * @return bit 0 of {@link #orderRejectedReturnBitfield17()}
     */
    public boolean orderRejectedReturnBitfield17OrderRejectedReturnBitfield17PriceType() {
        return (orderRejectedReturnBitfield17() & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 17 Strategy Id
     *
     * @return bit 1 of {@link #orderRejectedReturnBitfield17()}
     */
    public boolean orderRejectedReturnBitfield17OrderRejectedReturnBitfield17StrategyId() {
        return ((orderRejectedReturnBitfield17() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 17 Trading Session Id
     *
     * @return bit 2 of {@link #orderRejectedReturnBitfield17()}
     */
    public boolean orderRejectedReturnBitfield17OrderRejectedReturnBitfield17TradingSessionId() {
        return ((orderRejectedReturnBitfield17() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 17 Trade Through Alert Type
     *
     * @return bit 3 of {@link #orderRejectedReturnBitfield17()}
     */
    public boolean orderRejectedReturnBitfield17OrderRejectedReturnBitfield17TradeThroughAlertType() {
        return ((orderRejectedReturnBitfield17() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 17 Sender Location Id
     *
     * @return bit 4 of {@link #orderRejectedReturnBitfield17()}
     */
    public boolean orderRejectedReturnBitfield17OrderRejectedReturnBitfield17SenderLocationId() {
        return ((orderRejectedReturnBitfield17() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 17 Floor Trader Acronym
     *
     * @return bit 5 of {@link #orderRejectedReturnBitfield17()}
     */
    public boolean orderRejectedReturnBitfield17OrderRejectedReturnBitfield17FloorTraderAcronym() {
        return ((orderRejectedReturnBitfield17() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 17 Exec Leg Cfi Code
     *
     * @return bit 6 of {@link #orderRejectedReturnBitfield17()}
     */
    public boolean orderRejectedReturnBitfield17OrderRejectedReturnBitfield17ExecLegCfiCode() {
        return ((orderRejectedReturnBitfield17() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 17 Cust Order Handling Inst
     *
     * @return bit 7 of {@link #orderRejectedReturnBitfield17()}
     */
    public boolean orderRejectedReturnBitfield17OrderRejectedReturnBitfield17CustOrderHandlingInst() {
        return ((orderRejectedReturnBitfield17() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRejectedReturnBitfield17() {
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRejectedReturnBitfield18()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRejectedReturnBitfield18() {
        return numberOfReturnBitfields() >= 18L;
    }

    /**
     * BitSet OrderRejected byte 18.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRejectedReturnBitfield18()} says it is not on the wire
     */
    public byte orderRejectedReturnBitfield18() {
        if (!hasOrderRejectedReturnBitfield18()) {
            throw new IllegalStateException("Order Rejected Return Bitfield 18 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRejectedReturnBitfield18());
    }

    /**
     * Order Rejected Return Bitfield 18 Reserved 1
     *
     * @return bit 0 of {@link #orderRejectedReturnBitfield18()}
     */
    public boolean orderRejectedReturnBitfield18OrderRejectedReturnBitfield18Reserved1() {
        return (orderRejectedReturnBitfield18() & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 18 Cross Initiator
     *
     * @return bit 1 of {@link #orderRejectedReturnBitfield18()}
     */
    public boolean orderRejectedReturnBitfield18OrderRejectedReturnBitfield18CrossInitiator() {
        return ((orderRejectedReturnBitfield18() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 18 Subreason
     *
     * @return bit 2 of {@link #orderRejectedReturnBitfield18()}
     */
    public boolean orderRejectedReturnBitfield18OrderRejectedReturnBitfield18Subreason() {
        return ((orderRejectedReturnBitfield18() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 18 Cross Trade Flag
     *
     * @return bit 3 of {@link #orderRejectedReturnBitfield18()}
     */
    public boolean orderRejectedReturnBitfield18OrderRejectedReturnBitfield18CrossTradeFlag() {
        return ((orderRejectedReturnBitfield18() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 18 Reserved 16
     *
     * @return bit 4 of {@link #orderRejectedReturnBitfield18()}
     */
    public boolean orderRejectedReturnBitfield18OrderRejectedReturnBitfield18Reserved16() {
        return ((orderRejectedReturnBitfield18() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 18 Held
     *
     * @return bit 5 of {@link #orderRejectedReturnBitfield18()}
     */
    public boolean orderRejectedReturnBitfield18OrderRejectedReturnBitfield18Held() {
        return ((orderRejectedReturnBitfield18() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 18 Locate Broker
     *
     * @return bit 6 of {@link #orderRejectedReturnBitfield18()}
     */
    public boolean orderRejectedReturnBitfield18OrderRejectedReturnBitfield18LocateBroker() {
        return ((orderRejectedReturnBitfield18() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 18 Reserved 128
     *
     * @return bit 7 of {@link #orderRejectedReturnBitfield18()}
     */
    public boolean orderRejectedReturnBitfield18OrderRejectedReturnBitfield18Reserved128() {
        return ((orderRejectedReturnBitfield18() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRejectedReturnBitfield18() {
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRejectedReturnBitfield19()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRejectedReturnBitfield19() {
        return numberOfReturnBitfields() >= 19L;
    }

    /**
     * BitSet OrderRejected byte 19.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRejectedReturnBitfield19()} says it is not on the wire
     */
    public byte orderRejectedReturnBitfield19() {
        if (!hasOrderRejectedReturnBitfield19()) {
            throw new IllegalStateException("Order Rejected Return Bitfield 19 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRejectedReturnBitfield19());
    }

    /**
     * Order Rejected Return Bitfield 19 Floor Trade Time
     *
     * @return bit 0 of {@link #orderRejectedReturnBitfield19()}
     */
    public boolean orderRejectedReturnBitfield19OrderRejectedReturnBitfield19FloorTradeTime() {
        return (orderRejectedReturnBitfield19() & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 19 Equity Ex Destination
     *
     * @return bit 1 of {@link #orderRejectedReturnBitfield19()}
     */
    public boolean orderRejectedReturnBitfield19OrderRejectedReturnBitfield19EquityExDestination() {
        return ((orderRejectedReturnBitfield19() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 19 Cross On Behalf Of Id
     *
     * @return bit 2 of {@link #orderRejectedReturnBitfield19()}
     */
    public boolean orderRejectedReturnBitfield19OrderRejectedReturnBitfield19CrossOnBehalfOfId() {
        return ((orderRejectedReturnBitfield19() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 19 Cmc Sessions
     *
     * @return bit 3 of {@link #orderRejectedReturnBitfield19()}
     */
    public boolean orderRejectedReturnBitfield19OrderRejectedReturnBitfield19CmcSessions() {
        return ((orderRejectedReturnBitfield19() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 19 Intra Firm Trade Ind
     *
     * @return bit 4 of {@link #orderRejectedReturnBitfield19()}
     */
    public boolean orderRejectedReturnBitfield19OrderRejectedReturnBitfield19IntraFirmTradeInd() {
        return ((orderRejectedReturnBitfield19() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 19 Cmc Match Qty
     *
     * @return bit 5 of {@link #orderRejectedReturnBitfield19()}
     */
    public boolean orderRejectedReturnBitfield19OrderRejectedReturnBitfield19CmcMatchQty() {
        return ((orderRejectedReturnBitfield19() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 19 Stop Px Type
     *
     * @return bit 6 of {@link #orderRejectedReturnBitfield19()}
     */
    public boolean orderRejectedReturnBitfield19OrderRejectedReturnBitfield19StopPxType() {
        return ((orderRejectedReturnBitfield19() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 19 Reserved
     *
     * @return bit 7 of {@link #orderRejectedReturnBitfield19()}
     */
    public boolean orderRejectedReturnBitfield19OrderRejectedReturnBitfield19Reserved() {
        return ((orderRejectedReturnBitfield19() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRejectedReturnBitfield19() {
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRejectedReturnBitfield20()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRejectedReturnBitfield20() {
        return numberOfReturnBitfields() >= 20L;
    }

    /**
     * BitSet OrderRejected byte 20.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRejectedReturnBitfield20()} says it is not on the wire
     */
    public byte orderRejectedReturnBitfield20() {
        if (!hasOrderRejectedReturnBitfield20()) {
            throw new IllegalStateException("Order Rejected Return Bitfield 20 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRejectedReturnBitfield20());
    }

    /**
     * Order Rejected Return Bitfield 20 Reserved 1
     *
     * @return bit 0 of {@link #orderRejectedReturnBitfield20()}
     */
    public boolean orderRejectedReturnBitfield20OrderRejectedReturnBitfield20Reserved1() {
        return (orderRejectedReturnBitfield20() & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 20 Reserved 2
     *
     * @return bit 1 of {@link #orderRejectedReturnBitfield20()}
     */
    public boolean orderRejectedReturnBitfield20OrderRejectedReturnBitfield20Reserved2() {
        return ((orderRejectedReturnBitfield20() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 20 Reserved 4
     *
     * @return bit 2 of {@link #orderRejectedReturnBitfield20()}
     */
    public boolean orderRejectedReturnBitfield20OrderRejectedReturnBitfield20Reserved4() {
        return ((orderRejectedReturnBitfield20() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 20 Reserved 8
     *
     * @return bit 3 of {@link #orderRejectedReturnBitfield20()}
     */
    public boolean orderRejectedReturnBitfield20OrderRejectedReturnBitfield20Reserved8() {
        return ((orderRejectedReturnBitfield20() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 20 Reserved 16
     *
     * @return bit 4 of {@link #orderRejectedReturnBitfield20()}
     */
    public boolean orderRejectedReturnBitfield20OrderRejectedReturnBitfield20Reserved16() {
        return ((orderRejectedReturnBitfield20() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 20 Reserved 32
     *
     * @return bit 5 of {@link #orderRejectedReturnBitfield20()}
     */
    public boolean orderRejectedReturnBitfield20OrderRejectedReturnBitfield20Reserved32() {
        return ((orderRejectedReturnBitfield20() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 20 Reserved 64
     *
     * @return bit 6 of {@link #orderRejectedReturnBitfield20()}
     */
    public boolean orderRejectedReturnBitfield20OrderRejectedReturnBitfield20Reserved64() {
        return ((orderRejectedReturnBitfield20() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 20 Reserved 128
     *
     * @return bit 7 of {@link #orderRejectedReturnBitfield20()}
     */
    public boolean orderRejectedReturnBitfield20OrderRejectedReturnBitfield20Reserved128() {
        return ((orderRejectedReturnBitfield20() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRejectedReturnBitfield20() {
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasOrderRejectedReturnBitfield19() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderRejectedReturnBitfield21()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRejectedReturnBitfield21() {
        return numberOfReturnBitfields() >= 21L;
    }

    /**
     * BitSet OrderRejected byte 21.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderRejectedReturnBitfield21()} says it is not on the wire
     */
    public byte orderRejectedReturnBitfield21() {
        if (!hasOrderRejectedReturnBitfield21()) {
            throw new IllegalStateException("Order Rejected Return Bitfield 21 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderRejectedReturnBitfield21());
    }

    /**
     * Order Rejected Return Bitfield 21 Reserved 1
     *
     * @return bit 0 of {@link #orderRejectedReturnBitfield21()}
     */
    public boolean orderRejectedReturnBitfield21OrderRejectedReturnBitfield21Reserved1() {
        return (orderRejectedReturnBitfield21() & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 21 Reserved 2
     *
     * @return bit 1 of {@link #orderRejectedReturnBitfield21()}
     */
    public boolean orderRejectedReturnBitfield21OrderRejectedReturnBitfield21Reserved2() {
        return ((orderRejectedReturnBitfield21() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 21 Reserved 4
     *
     * @return bit 2 of {@link #orderRejectedReturnBitfield21()}
     */
    public boolean orderRejectedReturnBitfield21OrderRejectedReturnBitfield21Reserved4() {
        return ((orderRejectedReturnBitfield21() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 21 Reserved 8
     *
     * @return bit 3 of {@link #orderRejectedReturnBitfield21()}
     */
    public boolean orderRejectedReturnBitfield21OrderRejectedReturnBitfield21Reserved8() {
        return ((orderRejectedReturnBitfield21() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 21 Reserved 16
     *
     * @return bit 4 of {@link #orderRejectedReturnBitfield21()}
     */
    public boolean orderRejectedReturnBitfield21OrderRejectedReturnBitfield21Reserved16() {
        return ((orderRejectedReturnBitfield21() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 21 Reserved 32
     *
     * @return bit 5 of {@link #orderRejectedReturnBitfield21()}
     */
    public boolean orderRejectedReturnBitfield21OrderRejectedReturnBitfield21Reserved32() {
        return ((orderRejectedReturnBitfield21() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 21 Reserved 64
     *
     * @return bit 6 of {@link #orderRejectedReturnBitfield21()}
     */
    public boolean orderRejectedReturnBitfield21OrderRejectedReturnBitfield21Reserved64() {
        return ((orderRejectedReturnBitfield21() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Rejected Return Bitfield 21 Reserved 128
     *
     * @return bit 7 of {@link #orderRejectedReturnBitfield21()}
     */
    public boolean orderRejectedReturnBitfield21OrderRejectedReturnBitfield21Reserved128() {
        return ((orderRejectedReturnBitfield21() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderRejectedReturnBitfield21() {
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasOrderRejectedReturnBitfield19() ? 1 : 0) + (hasOrderRejectedReturnBitfield20() ? 1 : 0);
    }

    /**
     * Gets whether {@link #side()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSide() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderRejectedReturnBitfield1() && orderRejectedReturnBitfield1OrderRejectedReturnBitfield1Side());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasOrderRejectedReturnBitfield19() ? 1 : 0) + (hasOrderRejectedReturnBitfield20() ? 1 : 0) + (hasOrderRejectedReturnBitfield21() ? 1 : 0);
    }

    /**
     * Gets whether {@link #priceLong()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPriceLong() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderRejectedReturnBitfield1() && orderRejectedReturnBitfield1OrderRejectedReturnBitfield1Price());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasOrderRejectedReturnBitfield19() ? 1 : 0) + (hasOrderRejectedReturnBitfield20() ? 1 : 0) + (hasOrderRejectedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0);
    }

    /**
     * Gets whether {@link #execInst()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasExecInst() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderRejectedReturnBitfield1() && orderRejectedReturnBitfield1OrderRejectedReturnBitfield1ExecInst());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasOrderRejectedReturnBitfield19() ? 1 : 0) + (hasOrderRejectedReturnBitfield20() ? 1 : 0) + (hasOrderRejectedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0);
    }

    /**
     * Gets whether {@link #ordType()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrdType() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderRejectedReturnBitfield1() && orderRejectedReturnBitfield1OrderRejectedReturnBitfield1OrdType());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasOrderRejectedReturnBitfield19() ? 1 : 0) + (hasOrderRejectedReturnBitfield20() ? 1 : 0) + (hasOrderRejectedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0);
    }

    /**
     * Gets whether {@link #timeInForce()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTimeInForce() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderRejectedReturnBitfield1() && orderRejectedReturnBitfield1OrderRejectedReturnBitfield1TimeInForce());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasOrderRejectedReturnBitfield19() ? 1 : 0) + (hasOrderRejectedReturnBitfield20() ? 1 : 0) + (hasOrderRejectedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0);
    }

    /**
     * Gets whether {@link #minQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMinQty() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderRejectedReturnBitfield1() && orderRejectedReturnBitfield1OrderRejectedReturnBitfield1MinQty());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasOrderRejectedReturnBitfield19() ? 1 : 0) + (hasOrderRejectedReturnBitfield20() ? 1 : 0) + (hasOrderRejectedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0);
    }

    /**
     * Gets whether {@link #symbolLong()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSymbolLong() {
        return (numberOfReturnBitfields() >= 2L) && (hasOrderRejectedReturnBitfield2() && orderRejectedReturnBitfield2OrderRejectedReturnBitfield2Symbol());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasOrderRejectedReturnBitfield19() ? 1 : 0) + (hasOrderRejectedReturnBitfield20() ? 1 : 0) + (hasOrderRejectedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0);
    }

    /**
     * Gets whether {@link #capacity()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCapacity() {
        return (numberOfReturnBitfields() >= 2L) && (hasOrderRejectedReturnBitfield2() && orderRejectedReturnBitfield2OrderRejectedReturnBitfield2Capacity());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasOrderRejectedReturnBitfield19() ? 1 : 0) + (hasOrderRejectedReturnBitfield20() ? 1 : 0) + (hasOrderRejectedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0);
    }

    /**
     * Gets whether {@link #account()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAccount() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderRejectedReturnBitfield3() && orderRejectedReturnBitfield3OrderRejectedReturnBitfield3Account());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasOrderRejectedReturnBitfield19() ? 1 : 0) + (hasOrderRejectedReturnBitfield20() ? 1 : 0) + (hasOrderRejectedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0);
    }

    /**
     * Gets whether {@link #clearingFirm()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClearingFirm() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderRejectedReturnBitfield3() && orderRejectedReturnBitfield3OrderRejectedReturnBitfield3ClearingFirm());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasOrderRejectedReturnBitfield19() ? 1 : 0) + (hasOrderRejectedReturnBitfield20() ? 1 : 0) + (hasOrderRejectedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0);
    }

    /**
     * Gets whether {@link #clearingAccount()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClearingAccount() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderRejectedReturnBitfield3() && orderRejectedReturnBitfield3OrderRejectedReturnBitfield3ClearingAccount());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasOrderRejectedReturnBitfield19() ? 1 : 0) + (hasOrderRejectedReturnBitfield20() ? 1 : 0) + (hasOrderRejectedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0);
    }

    /**
     * Gets whether {@link #displayIndicator()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasDisplayIndicator() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderRejectedReturnBitfield3() && orderRejectedReturnBitfield3OrderRejectedReturnBitfield3DisplayIndicator());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasOrderRejectedReturnBitfield19() ? 1 : 0) + (hasOrderRejectedReturnBitfield20() ? 1 : 0) + (hasOrderRejectedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0);
    }

    /**
     * Gets whether {@link #maxFloor()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMaxFloor() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderRejectedReturnBitfield3() && orderRejectedReturnBitfield3OrderRejectedReturnBitfield3MaxFloor());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasOrderRejectedReturnBitfield19() ? 1 : 0) + (hasOrderRejectedReturnBitfield20() ? 1 : 0) + (hasOrderRejectedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderQtyLong()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderQtyLong() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderRejectedReturnBitfield3() && orderRejectedReturnBitfield3OrderRejectedReturnBitfield3OrderQty());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasOrderRejectedReturnBitfield19() ? 1 : 0) + (hasOrderRejectedReturnBitfield20() ? 1 : 0) + (hasOrderRejectedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0);
    }

    /**
     * Gets whether {@link #preventMatch()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPreventMatch() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderRejectedReturnBitfield3() && orderRejectedReturnBitfield3OrderRejectedReturnBitfield3PreventMatch());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasOrderRejectedReturnBitfield19() ? 1 : 0) + (hasOrderRejectedReturnBitfield20() ? 1 : 0) + (hasOrderRejectedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0);
    }

    /**
     * Gets whether {@link #maturityDate()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMaturityDate() {
        return (numberOfReturnBitfields() >= 4L) && (hasOrderRejectedReturnBitfield4() && orderRejectedReturnBitfield4OrderRejectedReturnBitfield4MaturityDate());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasOrderRejectedReturnBitfield19() ? 1 : 0) + (hasOrderRejectedReturnBitfield20() ? 1 : 0) + (hasOrderRejectedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0);
    }

    /**
     * Gets whether {@link #strikePrice()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasStrikePrice() {
        return (numberOfReturnBitfields() >= 4L) && (hasOrderRejectedReturnBitfield4() && orderRejectedReturnBitfield4OrderRejectedReturnBitfield4StrikePrice());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasOrderRejectedReturnBitfield19() ? 1 : 0) + (hasOrderRejectedReturnBitfield20() ? 1 : 0) + (hasOrderRejectedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0);
    }

    /**
     * Gets whether {@link #putOrCall()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPutOrCall() {
        return (numberOfReturnBitfields() >= 4L) && (hasOrderRejectedReturnBitfield4() && orderRejectedReturnBitfield4OrderRejectedReturnBitfield4PutOrCall());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasOrderRejectedReturnBitfield19() ? 1 : 0) + (hasOrderRejectedReturnBitfield20() ? 1 : 0) + (hasOrderRejectedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0);
    }

    /**
     * Gets whether {@link #openClose()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOpenClose() {
        return (numberOfReturnBitfields() >= 4L) && (hasOrderRejectedReturnBitfield4() && orderRejectedReturnBitfield4OrderRejectedReturnBitfield4OpenClose());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasOrderRejectedReturnBitfield19() ? 1 : 0) + (hasOrderRejectedReturnBitfield20() ? 1 : 0) + (hasOrderRejectedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0);
    }

    /**
     * Gets whether {@link #correctedSize()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCorrectedSize() {
        return (numberOfReturnBitfields() >= 4L) && (hasOrderRejectedReturnBitfield4() && orderRejectedReturnBitfield4OrderRejectedReturnBitfield4CorrectedSize());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasOrderRejectedReturnBitfield19() ? 1 : 0) + (hasOrderRejectedReturnBitfield20() ? 1 : 0) + (hasOrderRejectedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0);
    }

    /**
     * Gets whether {@link #secondaryOrderId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSecondaryOrderId() {
        return (numberOfReturnBitfields() >= 6L) && (hasOrderRejectedReturnBitfield6() && orderRejectedReturnBitfield6OrderRejectedReturnBitfield6SecondaryOrderId());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasOrderRejectedReturnBitfield19() ? 1 : 0) + (hasOrderRejectedReturnBitfield20() ? 1 : 0) + (hasOrderRejectedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0);
    }

    /**
     * Gets whether {@link #contraCapacity()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasContraCapacity() {
        return (numberOfReturnBitfields() >= 6L) && (hasOrderRejectedReturnBitfield6() && orderRejectedReturnBitfield6OrderRejectedReturnBitfield6ContraCapacity());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasOrderRejectedReturnBitfield19() ? 1 : 0) + (hasOrderRejectedReturnBitfield20() ? 1 : 0) + (hasOrderRejectedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasSecondaryOrderId() ? 8 : 0);
    }

    /**
     * Gets whether {@link #attributedQuote()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAttributedQuote() {
        return (numberOfReturnBitfields() >= 6L) && (hasOrderRejectedReturnBitfield6() && orderRejectedReturnBitfield6OrderRejectedReturnBitfield6AttributedQuote());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasOrderRejectedReturnBitfield19() ? 1 : 0) + (hasOrderRejectedReturnBitfield20() ? 1 : 0) + (hasOrderRejectedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0);
    }

    /**
     * Gets whether {@link #echoText()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasEchoText() {
        return (numberOfReturnBitfields() >= 8L) && (hasOrderRejectedReturnBitfield8() && orderRejectedReturnBitfield8OrderRejectedReturnBitfield8EchoText());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasOrderRejectedReturnBitfield19() ? 1 : 0) + (hasOrderRejectedReturnBitfield20() ? 1 : 0) + (hasOrderRejectedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0);
    }

    /**
     * Gets whether {@link #stopPx()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasStopPx() {
        return (numberOfReturnBitfields() >= 8L) && (hasOrderRejectedReturnBitfield8() && orderRejectedReturnBitfield8OrderRejectedReturnBitfield8StopPx());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasOrderRejectedReturnBitfield19() ? 1 : 0) + (hasOrderRejectedReturnBitfield20() ? 1 : 0) + (hasOrderRejectedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0);
    }

    /**
     * Gets whether {@link #routingInst()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasRoutingInst() {
        return (numberOfReturnBitfields() >= 8L) && (hasOrderRejectedReturnBitfield8() && orderRejectedReturnBitfield8OrderRejectedReturnBitfield8RoutingInst());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasOrderRejectedReturnBitfield19() ? 1 : 0) + (hasOrderRejectedReturnBitfield20() ? 1 : 0) + (hasOrderRejectedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0);
    }

    /**
     * Gets whether {@link #routStrategy()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasRoutStrategy() {
        return (numberOfReturnBitfields() >= 8L) && (hasOrderRejectedReturnBitfield8() && orderRejectedReturnBitfield8OrderRejectedReturnBitfield8RoutStrategy());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasOrderRejectedReturnBitfield19() ? 1 : 0) + (hasOrderRejectedReturnBitfield20() ? 1 : 0) + (hasOrderRejectedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0);
    }

    /**
     * Gets whether {@link #routeDeliveryMethod()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasRouteDeliveryMethod() {
        return (numberOfReturnBitfields() >= 8L) && (hasOrderRejectedReturnBitfield8() && orderRejectedReturnBitfield8OrderRejectedReturnBitfield8RouteDeliveryMethod());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasOrderRejectedReturnBitfield19() ? 1 : 0) + (hasOrderRejectedReturnBitfield20() ? 1 : 0) + (hasOrderRejectedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0);
    }

    /**
     * Gets whether {@link #exDestination()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasExDestination() {
        return (numberOfReturnBitfields() >= 8L) && (hasOrderRejectedReturnBitfield8() && orderRejectedReturnBitfield8OrderRejectedReturnBitfield8ExDestination());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasOrderRejectedReturnBitfield19() ? 1 : 0) + (hasOrderRejectedReturnBitfield20() ? 1 : 0) + (hasOrderRejectedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0);
    }

    /**
     * Gets whether {@link #marketingFeeCode()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMarketingFeeCode() {
        return (numberOfReturnBitfields() >= 9L) && (hasOrderRejectedReturnBitfield9() && orderRejectedReturnBitfield9OrderRejectedReturnBitfield9MarketingFeeCode());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasOrderRejectedReturnBitfield19() ? 1 : 0) + (hasOrderRejectedReturnBitfield20() ? 1 : 0) + (hasOrderRejectedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0);
    }

    /**
     * Gets whether {@link #targetPartyId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTargetPartyId() {
        return (numberOfReturnBitfields() >= 9L) && (hasOrderRejectedReturnBitfield9() && orderRejectedReturnBitfield9OrderRejectedReturnBitfield9TargetPartyId());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasOrderRejectedReturnBitfield19() ? 1 : 0) + (hasOrderRejectedReturnBitfield20() ? 1 : 0) + (hasOrderRejectedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0);
    }

    /**
     * Gets whether {@link #auctionId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAuctionId() {
        return (numberOfReturnBitfields() >= 9L) && (hasOrderRejectedReturnBitfield9() && orderRejectedReturnBitfield9OrderRejectedReturnBitfield9AuctionId());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasOrderRejectedReturnBitfield19() ? 1 : 0) + (hasOrderRejectedReturnBitfield20() ? 1 : 0) + (hasOrderRejectedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0);
    }

    /**
     * Gets whether {@link #cmtaNumber()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCmtaNumber() {
        return (numberOfReturnBitfields() >= 9L) && (hasOrderRejectedReturnBitfield9() && orderRejectedReturnBitfield9OrderRejectedReturnBitfield9CmtaNumber());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasOrderRejectedReturnBitfield19() ? 1 : 0) + (hasOrderRejectedReturnBitfield20() ? 1 : 0) + (hasOrderRejectedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0);
    }

    /**
     * Gets whether {@link #crossId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCrossId() {
        return (numberOfReturnBitfields() >= 10L) && (hasOrderRejectedReturnBitfield10() && orderRejectedReturnBitfield10OrderRejectedReturnBitfield10CrossId());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasOrderRejectedReturnBitfield19() ? 1 : 0) + (hasOrderRejectedReturnBitfield20() ? 1 : 0) + (hasOrderRejectedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0);
    }

    /**
     * Gets whether {@link #allocQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAllocQty() {
        return (numberOfReturnBitfields() >= 10L) && (hasOrderRejectedReturnBitfield10() && orderRejectedReturnBitfield10OrderRejectedReturnBitfield10AllocQty());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasOrderRejectedReturnBitfield19() ? 1 : 0) + (hasOrderRejectedReturnBitfield20() ? 1 : 0) + (hasOrderRejectedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0);
    }

    /**
     * Gets whether {@link #giveUpFirmId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasGiveUpFirmId() {
        return (numberOfReturnBitfields() >= 10L) && (hasOrderRejectedReturnBitfield10() && orderRejectedReturnBitfield10OrderRejectedReturnBitfield10GiveUpFirmId());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasOrderRejectedReturnBitfield19() ? 1 : 0) + (hasOrderRejectedReturnBitfield20() ? 1 : 0) + (hasOrderRejectedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0);
    }

    /**
     * Gets whether {@link #routingFirmId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasRoutingFirmId() {
        return (numberOfReturnBitfields() >= 10L) && (hasOrderRejectedReturnBitfield10() && orderRejectedReturnBitfield10OrderRejectedReturnBitfield10RoutingFirmId());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasOrderRejectedReturnBitfield19() ? 1 : 0) + (hasOrderRejectedReturnBitfield20() ? 1 : 0) + (hasOrderRejectedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0);
    }

    /**
     * Gets whether {@link #crossExclusionIndicator()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCrossExclusionIndicator() {
        return (numberOfReturnBitfields() >= 10L) && (hasOrderRejectedReturnBitfield10() && orderRejectedReturnBitfield10OrderRejectedReturnBitfield10CrossExclusionIndicator());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasOrderRejectedReturnBitfield19() ? 1 : 0) + (hasOrderRejectedReturnBitfield20() ? 1 : 0) + (hasOrderRejectedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0);
    }

    /**
     * Gets whether {@link #clearingOptionalData()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClearingOptionalData() {
        return (numberOfReturnBitfields() >= 12L) && (hasOrderRejectedReturnBitfield12() && orderRejectedReturnBitfield12OrderRejectedReturnBitfield12ClearingOptionalData());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasOrderRejectedReturnBitfield19() ? 1 : 0) + (hasOrderRejectedReturnBitfield20() ? 1 : 0) + (hasOrderRejectedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0);
    }

    /**
     * Gets whether {@link #equityPartyId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasEquityPartyId() {
        return (numberOfReturnBitfields() >= 15L) && (hasOrderRejectedReturnBitfield15() && orderRejectedReturnBitfield15OrderRejectedReturnBitfield15EquityPartyId());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasOrderRejectedReturnBitfield19() ? 1 : 0) + (hasOrderRejectedReturnBitfield20() ? 1 : 0) + (hasOrderRejectedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasClearingOptionalData() ? 16 : 0);
    }

    /**
     * Gets whether {@link #clientIdAttr()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClientIdAttr() {
        return (numberOfReturnBitfields() >= 15L) && (hasOrderRejectedReturnBitfield15() && orderRejectedReturnBitfield15OrderRejectedReturnBitfield15ClientIdAttr());
    }

    /**
     * Client Id Attr
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     * @throws IllegalStateException when {@link #hasClientIdAttr()} says it is not on the wire
     */
    public TextView clientIdAttr() {
        if (!hasClientIdAttr()) {
            throw new IllegalStateException("Client Id Attr is not on the wire");
        }
        return clientIdAttrView.wrap(buffer, offset + offsetOfClientIdAttr());
    }

    /**
     * Client Id Attr
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     * @throws IllegalStateException when {@link #hasClientIdAttr()} says it is not on the wire
     */
    public long clientIdAttrRaw() {
        if (!hasClientIdAttr()) {
            throw new IllegalStateException("Client Id Attr is not on the wire");
        }
        return (Codec.getIntBE(buffer, offset + offsetOfClientIdAttr()) & 0xFFFFFFFFL);
    }

    private int offsetOfClientIdAttr() {
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasOrderRejectedReturnBitfield19() ? 1 : 0) + (hasOrderRejectedReturnBitfield20() ? 1 : 0) + (hasOrderRejectedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasEquityPartyId() ? 4 : 0);
    }

    /**
     * Gets whether {@link #frequentTraderId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasFrequentTraderId() {
        return (numberOfReturnBitfields() >= 16L) && (hasOrderRejectedReturnBitfield16() && orderRejectedReturnBitfield16OrderRejectedReturnBitfield16FrequentTraderId());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasOrderRejectedReturnBitfield19() ? 1 : 0) + (hasOrderRejectedReturnBitfield20() ? 1 : 0) + (hasOrderRejectedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClientIdAttr() ? 4 : 0);
    }

    /**
     * Gets whether {@link #sessionEligibility()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSessionEligibility() {
        return (numberOfReturnBitfields() >= 16L) && (hasOrderRejectedReturnBitfield16() && orderRejectedReturnBitfield16OrderRejectedReturnBitfield16SessionEligibility());
    }

    /**
     * Session Eligibility
     *
     * @return the value, or null when the protocol declares none for {@link #sessionEligibilityRaw()}
     * @throws IllegalStateException when {@link #hasSessionEligibility()} says it is not on the wire
     */
    public SessionEligibility sessionEligibility() {
        return SessionEligibility.get(sessionEligibilityRaw());
    }

    /**
     * Session Eligibility
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasSessionEligibility()} says it is not on the wire
     */
    public char sessionEligibilityRaw() {
        if (!hasSessionEligibility()) {
            throw new IllegalStateException("Session Eligibility is not on the wire");
        }
        return (char) (buffer.getByte(offset + offsetOfSessionEligibility()) & 0xFF);
    }

    private int offsetOfSessionEligibility() {
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasOrderRejectedReturnBitfield19() ? 1 : 0) + (hasOrderRejectedReturnBitfield20() ? 1 : 0) + (hasOrderRejectedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0);
    }

    /**
     * Gets whether {@link #comboOrder()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasComboOrder() {
        return (numberOfReturnBitfields() >= 16L) && (hasOrderRejectedReturnBitfield16() && orderRejectedReturnBitfield16OrderRejectedReturnBitfield16ComboOrder());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasOrderRejectedReturnBitfield19() ? 1 : 0) + (hasOrderRejectedReturnBitfield20() ? 1 : 0) + (hasOrderRejectedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasSessionEligibility() ? 1 : 0);
    }

    /**
     * Gets whether {@link #compression()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCompression() {
        return (numberOfReturnBitfields() >= 16L) && (hasOrderRejectedReturnBitfield16() && orderRejectedReturnBitfield16OrderRejectedReturnBitfield16Compression());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasOrderRejectedReturnBitfield19() ? 1 : 0) + (hasOrderRejectedReturnBitfield20() ? 1 : 0) + (hasOrderRejectedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasComboOrder() ? 1 : 0);
    }

    /**
     * Gets whether {@link #floorDestination()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasFloorDestination() {
        return (numberOfReturnBitfields() >= 16L) && (hasOrderRejectedReturnBitfield16() && orderRejectedReturnBitfield16OrderRejectedReturnBitfield16FloorDestination());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasOrderRejectedReturnBitfield19() ? 1 : 0) + (hasOrderRejectedReturnBitfield20() ? 1 : 0) + (hasOrderRejectedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0);
    }

    /**
     * Gets whether {@link #floorRoutingInst()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasFloorRoutingInst() {
        return (numberOfReturnBitfields() >= 16L) && (hasOrderRejectedReturnBitfield16() && orderRejectedReturnBitfield16OrderRejectedReturnBitfield16FloorRoutingInst());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasOrderRejectedReturnBitfield19() ? 1 : 0) + (hasOrderRejectedReturnBitfield20() ? 1 : 0) + (hasOrderRejectedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0) + (hasFloorDestination() ? 4 : 0);
    }

    /**
     * Gets whether {@link #multiClassSprd()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMultiClassSprd() {
        return (numberOfReturnBitfields() >= 16L) && (hasOrderRejectedReturnBitfield16() && orderRejectedReturnBitfield16OrderRejectedReturnBitfield16MultiClassSprd());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasOrderRejectedReturnBitfield19() ? 1 : 0) + (hasOrderRejectedReturnBitfield20() ? 1 : 0) + (hasOrderRejectedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0) + (hasFloorDestination() ? 4 : 0) + (hasFloorRoutingInst() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderOrigin()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderOrigin() {
        return (numberOfReturnBitfields() >= 16L) && (hasOrderRejectedReturnBitfield16() && orderRejectedReturnBitfield16OrderRejectedReturnBitfield16OrderOrigin());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasOrderRejectedReturnBitfield19() ? 1 : 0) + (hasOrderRejectedReturnBitfield20() ? 1 : 0) + (hasOrderRejectedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0) + (hasFloorDestination() ? 4 : 0) + (hasFloorRoutingInst() ? 1 : 0) + (hasMultiClassSprd() ? 1 : 0);
    }

    /**
     * Gets whether {@link #priceType()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPriceType() {
        return (numberOfReturnBitfields() >= 17L) && (hasOrderRejectedReturnBitfield17() && orderRejectedReturnBitfield17OrderRejectedReturnBitfield17PriceType());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasOrderRejectedReturnBitfield19() ? 1 : 0) + (hasOrderRejectedReturnBitfield20() ? 1 : 0) + (hasOrderRejectedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0) + (hasFloorDestination() ? 4 : 0) + (hasFloorRoutingInst() ? 1 : 0) + (hasMultiClassSprd() ? 1 : 0) + (hasOrderOrigin() ? 3 : 0);
    }

    /**
     * Gets whether {@link #strategyId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasStrategyId() {
        return (numberOfReturnBitfields() >= 17L) && (hasOrderRejectedReturnBitfield17() && orderRejectedReturnBitfield17OrderRejectedReturnBitfield17StrategyId());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasOrderRejectedReturnBitfield19() ? 1 : 0) + (hasOrderRejectedReturnBitfield20() ? 1 : 0) + (hasOrderRejectedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0) + (hasFloorDestination() ? 4 : 0) + (hasFloorRoutingInst() ? 1 : 0) + (hasMultiClassSprd() ? 1 : 0) + (hasOrderOrigin() ? 3 : 0) + (hasPriceType() ? 1 : 0);
    }

    /**
     * Gets whether {@link #crossInitiator()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCrossInitiator() {
        return (numberOfReturnBitfields() >= 18L) && (hasOrderRejectedReturnBitfield18() && orderRejectedReturnBitfield18OrderRejectedReturnBitfield18CrossInitiator());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasOrderRejectedReturnBitfield19() ? 1 : 0) + (hasOrderRejectedReturnBitfield20() ? 1 : 0) + (hasOrderRejectedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0) + (hasFloorDestination() ? 4 : 0) + (hasFloorRoutingInst() ? 1 : 0) + (hasMultiClassSprd() ? 1 : 0) + (hasOrderOrigin() ? 3 : 0) + (hasPriceType() ? 1 : 0) + (hasStrategyId() ? 1 : 0);
    }

    /**
     * Gets whether {@link #subreason()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSubreason() {
        return (numberOfReturnBitfields() >= 18L) && (hasOrderRejectedReturnBitfield18() && orderRejectedReturnBitfield18OrderRejectedReturnBitfield18Subreason());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasOrderRejectedReturnBitfield19() ? 1 : 0) + (hasOrderRejectedReturnBitfield20() ? 1 : 0) + (hasOrderRejectedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0) + (hasFloorDestination() ? 4 : 0) + (hasFloorRoutingInst() ? 1 : 0) + (hasMultiClassSprd() ? 1 : 0) + (hasOrderOrigin() ? 3 : 0) + (hasPriceType() ? 1 : 0) + (hasStrategyId() ? 1 : 0) + (hasCrossInitiator() ? 4 : 0);
    }

    /**
     * Gets whether {@link #held()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasHeld() {
        return (numberOfReturnBitfields() >= 18L) && (hasOrderRejectedReturnBitfield18() && orderRejectedReturnBitfield18OrderRejectedReturnBitfield18Held());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasOrderRejectedReturnBitfield19() ? 1 : 0) + (hasOrderRejectedReturnBitfield20() ? 1 : 0) + (hasOrderRejectedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0) + (hasFloorDestination() ? 4 : 0) + (hasFloorRoutingInst() ? 1 : 0) + (hasMultiClassSprd() ? 1 : 0) + (hasOrderOrigin() ? 3 : 0) + (hasPriceType() ? 1 : 0) + (hasStrategyId() ? 1 : 0) + (hasCrossInitiator() ? 4 : 0) + (hasSubreason() ? 1 : 0);
    }

    /**
     * Gets whether {@link #crossOnBehalfOfId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCrossOnBehalfOfId() {
        return (numberOfReturnBitfields() >= 19L) && (hasOrderRejectedReturnBitfield19() && orderRejectedReturnBitfield19OrderRejectedReturnBitfield19CrossOnBehalfOfId());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasOrderRejectedReturnBitfield19() ? 1 : 0) + (hasOrderRejectedReturnBitfield20() ? 1 : 0) + (hasOrderRejectedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0) + (hasFloorDestination() ? 4 : 0) + (hasFloorRoutingInst() ? 1 : 0) + (hasMultiClassSprd() ? 1 : 0) + (hasOrderOrigin() ? 3 : 0) + (hasPriceType() ? 1 : 0) + (hasStrategyId() ? 1 : 0) + (hasCrossInitiator() ? 4 : 0) + (hasSubreason() ? 1 : 0) + (hasHeld() ? 1 : 0);
    }

    /**
     * Gets whether {@link #stopPxType()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasStopPxType() {
        return (numberOfReturnBitfields() >= 19L) && (hasOrderRejectedReturnBitfield19() && orderRejectedReturnBitfield19OrderRejectedReturnBitfield19StopPxType());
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
        return 91 + (hasOrderRejectedReturnBitfield1() ? 1 : 0) + (hasOrderRejectedReturnBitfield2() ? 1 : 0) + (hasOrderRejectedReturnBitfield3() ? 1 : 0) + (hasOrderRejectedReturnBitfield4() ? 1 : 0) + (hasOrderRejectedReturnBitfield5() ? 1 : 0) + (hasOrderRejectedReturnBitfield6() ? 1 : 0) + (hasOrderRejectedReturnBitfield7() ? 1 : 0) + (hasOrderRejectedReturnBitfield8() ? 1 : 0) + (hasOrderRejectedReturnBitfield9() ? 1 : 0) + (hasOrderRejectedReturnBitfield10() ? 1 : 0) + (hasOrderRejectedReturnBitfield11() ? 1 : 0) + (hasOrderRejectedReturnBitfield12() ? 1 : 0) + (hasOrderRejectedReturnBitfield13() ? 1 : 0) + (hasOrderRejectedReturnBitfield14() ? 1 : 0) + (hasOrderRejectedReturnBitfield15() ? 1 : 0) + (hasOrderRejectedReturnBitfield16() ? 1 : 0) + (hasOrderRejectedReturnBitfield17() ? 1 : 0) + (hasOrderRejectedReturnBitfield18() ? 1 : 0) + (hasOrderRejectedReturnBitfield19() ? 1 : 0) + (hasOrderRejectedReturnBitfield20() ? 1 : 0) + (hasOrderRejectedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0) + (hasFloorDestination() ? 4 : 0) + (hasFloorRoutingInst() ? 1 : 0) + (hasMultiClassSprd() ? 1 : 0) + (hasOrderOrigin() ? 3 : 0) + (hasPriceType() ? 1 : 0) + (hasStrategyId() ? 1 : 0) + (hasCrossInitiator() ? 4 : 0) + (hasSubreason() ? 1 : 0) + (hasHeld() ? 1 : 0) + (hasCrossOnBehalfOfId() ? 4 : 0);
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
        if (hasOrderRejectedReturnBitfield1()) {
            builder.append(", orderRejectedReturnBitfield1=").append(orderRejectedReturnBitfield1());
        }
        if (hasOrderRejectedReturnBitfield2()) {
            builder.append(", orderRejectedReturnBitfield2=").append(orderRejectedReturnBitfield2());
        }
        if (hasOrderRejectedReturnBitfield3()) {
            builder.append(", orderRejectedReturnBitfield3=").append(orderRejectedReturnBitfield3());
        }
        if (hasOrderRejectedReturnBitfield4()) {
            builder.append(", orderRejectedReturnBitfield4=").append(orderRejectedReturnBitfield4());
        }
        if (hasOrderRejectedReturnBitfield5()) {
            builder.append(", orderRejectedReturnBitfield5=").append(orderRejectedReturnBitfield5());
        }
        if (hasOrderRejectedReturnBitfield6()) {
            builder.append(", orderRejectedReturnBitfield6=").append(orderRejectedReturnBitfield6());
        }
        if (hasOrderRejectedReturnBitfield7()) {
            builder.append(", orderRejectedReturnBitfield7=").append(orderRejectedReturnBitfield7());
        }
        if (hasOrderRejectedReturnBitfield8()) {
            builder.append(", orderRejectedReturnBitfield8=").append(orderRejectedReturnBitfield8());
        }
        if (hasOrderRejectedReturnBitfield9()) {
            builder.append(", orderRejectedReturnBitfield9=").append(orderRejectedReturnBitfield9());
        }
        if (hasOrderRejectedReturnBitfield10()) {
            builder.append(", orderRejectedReturnBitfield10=").append(orderRejectedReturnBitfield10());
        }
        if (hasOrderRejectedReturnBitfield11()) {
            builder.append(", orderRejectedReturnBitfield11=").append(orderRejectedReturnBitfield11());
        }
        if (hasOrderRejectedReturnBitfield12()) {
            builder.append(", orderRejectedReturnBitfield12=").append(orderRejectedReturnBitfield12());
        }
        if (hasOrderRejectedReturnBitfield13()) {
            builder.append(", orderRejectedReturnBitfield13=").append(orderRejectedReturnBitfield13());
        }
        if (hasOrderRejectedReturnBitfield14()) {
            builder.append(", orderRejectedReturnBitfield14=").append(orderRejectedReturnBitfield14());
        }
        if (hasOrderRejectedReturnBitfield15()) {
            builder.append(", orderRejectedReturnBitfield15=").append(orderRejectedReturnBitfield15());
        }
        if (hasOrderRejectedReturnBitfield16()) {
            builder.append(", orderRejectedReturnBitfield16=").append(orderRejectedReturnBitfield16());
        }
        if (hasOrderRejectedReturnBitfield17()) {
            builder.append(", orderRejectedReturnBitfield17=").append(orderRejectedReturnBitfield17());
        }
        if (hasOrderRejectedReturnBitfield18()) {
            builder.append(", orderRejectedReturnBitfield18=").append(orderRejectedReturnBitfield18());
        }
        if (hasOrderRejectedReturnBitfield19()) {
            builder.append(", orderRejectedReturnBitfield19=").append(orderRejectedReturnBitfield19());
        }
        if (hasOrderRejectedReturnBitfield20()) {
            builder.append(", orderRejectedReturnBitfield20=").append(orderRejectedReturnBitfield20());
        }
        if (hasOrderRejectedReturnBitfield21()) {
            builder.append(", orderRejectedReturnBitfield21=").append(orderRejectedReturnBitfield21());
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
        if (hasClientIdAttr()) {
            builder.append(", clientIdAttr=").append(clientIdAttr());
        }
        if (hasFrequentTraderId()) {
            builder.append(", frequentTraderId=").append(frequentTraderId());
        }
        if (hasSessionEligibility()) {
            SessionEligibility sessionEligibility = sessionEligibility();
            if (sessionEligibility == null) {
                builder.append(", sessionEligibility=").append(sessionEligibilityRaw());
            }
            else {
                builder.append(", sessionEligibility=").append(sessionEligibility.name());
            }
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
