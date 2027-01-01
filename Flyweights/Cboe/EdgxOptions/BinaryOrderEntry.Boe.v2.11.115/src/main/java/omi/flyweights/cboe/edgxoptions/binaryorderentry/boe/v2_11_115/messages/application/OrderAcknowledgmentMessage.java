package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.messages.application;

import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.AttributedQuote;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.BaseLiquidityIndicator;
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
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.SessionEligibility;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.Side;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.StrategyId;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.SubLiquidityIndicator;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.TimeInForce;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.types.Codec;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.types.Flyweight;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.types.Message;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.types.TextView;

/**
 * Represents the OrderAcknowledgmentMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Order Acknowledgment Message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderAcknowledgmentMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Acknowledgment Message";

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
     * Where {@link #numberOfReturnBitf()} starts, from the message's start.
     */
    public static final int NUMBER_OF_RETURN_BITF_OFFSET = 37;

    /**
     * Where {@link #numberOfReturnBitfields()} starts, from the message's start.
     */
    public static final int NUMBER_OF_RETURN_BITFIELDS_OFFSET = 38;

    /**
     * Where {@link #orderAcknowledgmentReturnBitfield1()} starts, from the message's start.
     */
    public static final int ORDER_ACKNOWLEDGMENT_RETURN_BITFIELD_1_OFFSET = 39;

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

    /**
     * The decimal places of {@link #drillThruProtection()}: its raw integer is the value times ten to this power.
     */
    public static final int DRILL_THRU_PROTECTION_DECIMALS = 4;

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

    private final TextView clientIdAttrView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView frequentTraderIdView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView floorDestinationView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView orderOriginView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView crossInitiatorView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView crossOnBehalfOfIdView = new TextView(4, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderAcknowledgmentMessage() {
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
        if (hasOrderAcknowledgmentReturnBitfield1()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderAcknowledgmentReturnBitfield2()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderAcknowledgmentReturnBitfield3()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderAcknowledgmentReturnBitfield4()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderAcknowledgmentReturnBitfield5()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderAcknowledgmentReturnBitfield6()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderAcknowledgmentReturnBitfield7()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderAcknowledgmentReturnBitfield8()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderAcknowledgmentReturnBitfield9()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderAcknowledgmentReturnBitfield10()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderAcknowledgmentReturnBitfield11()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderAcknowledgmentReturnBitfield12()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderAcknowledgmentReturnBitfield13()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderAcknowledgmentReturnBitfield14()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderAcknowledgmentReturnBitfield15()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderAcknowledgmentReturnBitfield16()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderAcknowledgmentReturnBitfield17()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderAcknowledgmentReturnBitfield18()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderAcknowledgmentReturnBitfield19()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderAcknowledgmentReturnBitfield20()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderAcknowledgmentReturnBitfield21()) {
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
        if (hasSubLiquidityIndicator()) {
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
        if (hasDrillThruProtection()) {
            length += 8;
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
     * Corresponds to OrderID (37) in Cboe FIX. Order identifier supplied by Cboe. This identifier corresponds to the identifiers used in Cboe market data products.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Number of bitfields to follow.
     *
     * @return the value
     */
    public short numberOfReturnBitf() {
        return (short) (buffer.getByte(offset + NUMBER_OF_RETURN_BITF_OFFSET) & 0xFF);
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
     * Gets whether {@link #orderAcknowledgmentReturnBitfield1()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderAcknowledgmentReturnBitfield1() {
        return numberOfReturnBitfields() >= 1L;
    }

    /**
     * BitSet OrderAcknowledgment byte 1.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderAcknowledgmentReturnBitfield1()} says it is not on the wire
     */
    public byte orderAcknowledgmentReturnBitfield1() {
        if (!hasOrderAcknowledgmentReturnBitfield1()) {
            throw new IllegalStateException("Order Acknowledgment Return Bitfield 1 is not on the wire");
        }
        return buffer.getByte(offset + ORDER_ACKNOWLEDGMENT_RETURN_BITFIELD_1_OFFSET);
    }

    /**
     * Order Acknowledgment Return Bitfield 1 Side
     *
     * @return bit 0 of {@link #orderAcknowledgmentReturnBitfield1()}
     */
    public boolean orderAcknowledgmentReturnBitfield1OrderAcknowledgmentReturnBitfield1Side() {
        return (orderAcknowledgmentReturnBitfield1() & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 1 Peg Difference
     *
     * @return bit 1 of {@link #orderAcknowledgmentReturnBitfield1()}
     */
    public boolean orderAcknowledgmentReturnBitfield1OrderAcknowledgmentReturnBitfield1PegDifference() {
        return ((orderAcknowledgmentReturnBitfield1() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 1 Price
     *
     * @return bit 2 of {@link #orderAcknowledgmentReturnBitfield1()}
     */
    public boolean orderAcknowledgmentReturnBitfield1OrderAcknowledgmentReturnBitfield1Price() {
        return ((orderAcknowledgmentReturnBitfield1() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 1 Exec Inst
     *
     * @return bit 3 of {@link #orderAcknowledgmentReturnBitfield1()}
     */
    public boolean orderAcknowledgmentReturnBitfield1OrderAcknowledgmentReturnBitfield1ExecInst() {
        return ((orderAcknowledgmentReturnBitfield1() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 1 Ord Type
     *
     * @return bit 4 of {@link #orderAcknowledgmentReturnBitfield1()}
     */
    public boolean orderAcknowledgmentReturnBitfield1OrderAcknowledgmentReturnBitfield1OrdType() {
        return ((orderAcknowledgmentReturnBitfield1() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 1 Time In Force
     *
     * @return bit 5 of {@link #orderAcknowledgmentReturnBitfield1()}
     */
    public boolean orderAcknowledgmentReturnBitfield1OrderAcknowledgmentReturnBitfield1TimeInForce() {
        return ((orderAcknowledgmentReturnBitfield1() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 1 Min Qty
     *
     * @return bit 6 of {@link #orderAcknowledgmentReturnBitfield1()}
     */
    public boolean orderAcknowledgmentReturnBitfield1OrderAcknowledgmentReturnBitfield1MinQty() {
        return ((orderAcknowledgmentReturnBitfield1() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 1 Reserved
     *
     * @return bit 7 of {@link #orderAcknowledgmentReturnBitfield1()}
     */
    public boolean orderAcknowledgmentReturnBitfield1OrderAcknowledgmentReturnBitfield1Reserved() {
        return ((orderAcknowledgmentReturnBitfield1() >>> 7) & 1L) != 0L;
    }

    /**
     * Gets whether {@link #orderAcknowledgmentReturnBitfield2()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderAcknowledgmentReturnBitfield2() {
        return numberOfReturnBitfields() >= 2L;
    }

    /**
     * BitSet OrderAcknowledgment byte 2.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderAcknowledgmentReturnBitfield2()} says it is not on the wire
     */
    public byte orderAcknowledgmentReturnBitfield2() {
        if (!hasOrderAcknowledgmentReturnBitfield2()) {
            throw new IllegalStateException("Order Acknowledgment Return Bitfield 2 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderAcknowledgmentReturnBitfield2());
    }

    /**
     * Order Acknowledgment Return Bitfield 2 Symbol
     *
     * @return bit 0 of {@link #orderAcknowledgmentReturnBitfield2()}
     */
    public boolean orderAcknowledgmentReturnBitfield2OrderAcknowledgmentReturnBitfield2Symbol() {
        return (orderAcknowledgmentReturnBitfield2() & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 2 Symbol Sfx
     *
     * @return bit 1 of {@link #orderAcknowledgmentReturnBitfield2()}
     */
    public boolean orderAcknowledgmentReturnBitfield2OrderAcknowledgmentReturnBitfield2SymbolSfx() {
        return ((orderAcknowledgmentReturnBitfield2() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 2 Currency
     *
     * @return bit 2 of {@link #orderAcknowledgmentReturnBitfield2()}
     */
    public boolean orderAcknowledgmentReturnBitfield2OrderAcknowledgmentReturnBitfield2Currency() {
        return ((orderAcknowledgmentReturnBitfield2() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 2 Id Source
     *
     * @return bit 3 of {@link #orderAcknowledgmentReturnBitfield2()}
     */
    public boolean orderAcknowledgmentReturnBitfield2OrderAcknowledgmentReturnBitfield2IdSource() {
        return ((orderAcknowledgmentReturnBitfield2() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 2 Security Id
     *
     * @return bit 4 of {@link #orderAcknowledgmentReturnBitfield2()}
     */
    public boolean orderAcknowledgmentReturnBitfield2OrderAcknowledgmentReturnBitfield2SecurityId() {
        return ((orderAcknowledgmentReturnBitfield2() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 2 Security Exchange
     *
     * @return bit 5 of {@link #orderAcknowledgmentReturnBitfield2()}
     */
    public boolean orderAcknowledgmentReturnBitfield2OrderAcknowledgmentReturnBitfield2SecurityExchange() {
        return ((orderAcknowledgmentReturnBitfield2() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 2 Capacity
     *
     * @return bit 6 of {@link #orderAcknowledgmentReturnBitfield2()}
     */
    public boolean orderAcknowledgmentReturnBitfield2OrderAcknowledgmentReturnBitfield2Capacity() {
        return ((orderAcknowledgmentReturnBitfield2() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 2 Contra Trader
     *
     * @return bit 7 of {@link #orderAcknowledgmentReturnBitfield2()}
     */
    public boolean orderAcknowledgmentReturnBitfield2OrderAcknowledgmentReturnBitfield2ContraTrader() {
        return ((orderAcknowledgmentReturnBitfield2() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderAcknowledgmentReturnBitfield2() {
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderAcknowledgmentReturnBitfield3()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderAcknowledgmentReturnBitfield3() {
        return numberOfReturnBitfields() >= 3L;
    }

    /**
     * BitSet OrderAcknowledgment byte 3.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderAcknowledgmentReturnBitfield3()} says it is not on the wire
     */
    public byte orderAcknowledgmentReturnBitfield3() {
        if (!hasOrderAcknowledgmentReturnBitfield3()) {
            throw new IllegalStateException("Order Acknowledgment Return Bitfield 3 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderAcknowledgmentReturnBitfield3());
    }

    /**
     * Order Acknowledgment Return Bitfield 3 Account
     *
     * @return bit 0 of {@link #orderAcknowledgmentReturnBitfield3()}
     */
    public boolean orderAcknowledgmentReturnBitfield3OrderAcknowledgmentReturnBitfield3Account() {
        return (orderAcknowledgmentReturnBitfield3() & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 3 Clearing Firm
     *
     * @return bit 1 of {@link #orderAcknowledgmentReturnBitfield3()}
     */
    public boolean orderAcknowledgmentReturnBitfield3OrderAcknowledgmentReturnBitfield3ClearingFirm() {
        return ((orderAcknowledgmentReturnBitfield3() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 3 Clearing Account
     *
     * @return bit 2 of {@link #orderAcknowledgmentReturnBitfield3()}
     */
    public boolean orderAcknowledgmentReturnBitfield3OrderAcknowledgmentReturnBitfield3ClearingAccount() {
        return ((orderAcknowledgmentReturnBitfield3() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 3 Display Indicator
     *
     * @return bit 3 of {@link #orderAcknowledgmentReturnBitfield3()}
     */
    public boolean orderAcknowledgmentReturnBitfield3OrderAcknowledgmentReturnBitfield3DisplayIndicator() {
        return ((orderAcknowledgmentReturnBitfield3() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 3 Max Floor
     *
     * @return bit 4 of {@link #orderAcknowledgmentReturnBitfield3()}
     */
    public boolean orderAcknowledgmentReturnBitfield3OrderAcknowledgmentReturnBitfield3MaxFloor() {
        return ((orderAcknowledgmentReturnBitfield3() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 3 Discretion Amount
     *
     * @return bit 5 of {@link #orderAcknowledgmentReturnBitfield3()}
     */
    public boolean orderAcknowledgmentReturnBitfield3OrderAcknowledgmentReturnBitfield3DiscretionAmount() {
        return ((orderAcknowledgmentReturnBitfield3() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 3 Order Qty
     *
     * @return bit 6 of {@link #orderAcknowledgmentReturnBitfield3()}
     */
    public boolean orderAcknowledgmentReturnBitfield3OrderAcknowledgmentReturnBitfield3OrderQty() {
        return ((orderAcknowledgmentReturnBitfield3() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 3 Prevent Match
     *
     * @return bit 7 of {@link #orderAcknowledgmentReturnBitfield3()}
     */
    public boolean orderAcknowledgmentReturnBitfield3OrderAcknowledgmentReturnBitfield3PreventMatch() {
        return ((orderAcknowledgmentReturnBitfield3() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderAcknowledgmentReturnBitfield3() {
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderAcknowledgmentReturnBitfield4()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderAcknowledgmentReturnBitfield4() {
        return numberOfReturnBitfields() >= 4L;
    }

    /**
     * BitSet OrderAcknowledgment byte 4.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderAcknowledgmentReturnBitfield4()} says it is not on the wire
     */
    public byte orderAcknowledgmentReturnBitfield4() {
        if (!hasOrderAcknowledgmentReturnBitfield4()) {
            throw new IllegalStateException("Order Acknowledgment Return Bitfield 4 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderAcknowledgmentReturnBitfield4());
    }

    /**
     * Order Acknowledgment Return Bitfield 4 Maturity Date
     *
     * @return bit 0 of {@link #orderAcknowledgmentReturnBitfield4()}
     */
    public boolean orderAcknowledgmentReturnBitfield4OrderAcknowledgmentReturnBitfield4MaturityDate() {
        return (orderAcknowledgmentReturnBitfield4() & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 4 Strike Price
     *
     * @return bit 1 of {@link #orderAcknowledgmentReturnBitfield4()}
     */
    public boolean orderAcknowledgmentReturnBitfield4OrderAcknowledgmentReturnBitfield4StrikePrice() {
        return ((orderAcknowledgmentReturnBitfield4() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 4 Put Or Call
     *
     * @return bit 2 of {@link #orderAcknowledgmentReturnBitfield4()}
     */
    public boolean orderAcknowledgmentReturnBitfield4OrderAcknowledgmentReturnBitfield4PutOrCall() {
        return ((orderAcknowledgmentReturnBitfield4() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 4 Open Close
     *
     * @return bit 3 of {@link #orderAcknowledgmentReturnBitfield4()}
     */
    public boolean orderAcknowledgmentReturnBitfield4OrderAcknowledgmentReturnBitfield4OpenClose() {
        return ((orderAcknowledgmentReturnBitfield4() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 4 Cl Ord Id Batch
     *
     * @return bit 4 of {@link #orderAcknowledgmentReturnBitfield4()}
     */
    public boolean orderAcknowledgmentReturnBitfield4OrderAcknowledgmentReturnBitfield4ClOrdIdBatch() {
        return ((orderAcknowledgmentReturnBitfield4() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 4 Corrected Size
     *
     * @return bit 5 of {@link #orderAcknowledgmentReturnBitfield4()}
     */
    public boolean orderAcknowledgmentReturnBitfield4OrderAcknowledgmentReturnBitfield4CorrectedSize() {
        return ((orderAcknowledgmentReturnBitfield4() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 4 Party Id
     *
     * @return bit 6 of {@link #orderAcknowledgmentReturnBitfield4()}
     */
    public boolean orderAcknowledgmentReturnBitfield4OrderAcknowledgmentReturnBitfield4PartyId() {
        return ((orderAcknowledgmentReturnBitfield4() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 4 Access Fee
     *
     * @return bit 7 of {@link #orderAcknowledgmentReturnBitfield4()}
     */
    public boolean orderAcknowledgmentReturnBitfield4OrderAcknowledgmentReturnBitfield4AccessFee() {
        return ((orderAcknowledgmentReturnBitfield4() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderAcknowledgmentReturnBitfield4() {
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderAcknowledgmentReturnBitfield5()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderAcknowledgmentReturnBitfield5() {
        return numberOfReturnBitfields() >= 5L;
    }

    /**
     * BitSet OrderAcknowledgment byte 5.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderAcknowledgmentReturnBitfield5()} says it is not on the wire
     */
    public byte orderAcknowledgmentReturnBitfield5() {
        if (!hasOrderAcknowledgmentReturnBitfield5()) {
            throw new IllegalStateException("Order Acknowledgment Return Bitfield 5 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderAcknowledgmentReturnBitfield5());
    }

    /**
     * Order Acknowledgment Return Bitfield 5 Orig Cl Ord Id
     *
     * @return bit 0 of {@link #orderAcknowledgmentReturnBitfield5()}
     */
    public boolean orderAcknowledgmentReturnBitfield5OrderAcknowledgmentReturnBitfield5OrigClOrdId() {
        return (orderAcknowledgmentReturnBitfield5() & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 5 Leaves Qty
     *
     * @return bit 1 of {@link #orderAcknowledgmentReturnBitfield5()}
     */
    public boolean orderAcknowledgmentReturnBitfield5OrderAcknowledgmentReturnBitfield5LeavesQty() {
        return ((orderAcknowledgmentReturnBitfield5() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 5 Last Shares
     *
     * @return bit 2 of {@link #orderAcknowledgmentReturnBitfield5()}
     */
    public boolean orderAcknowledgmentReturnBitfield5OrderAcknowledgmentReturnBitfield5LastShares() {
        return ((orderAcknowledgmentReturnBitfield5() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 5 Last Px
     *
     * @return bit 3 of {@link #orderAcknowledgmentReturnBitfield5()}
     */
    public boolean orderAcknowledgmentReturnBitfield5OrderAcknowledgmentReturnBitfield5LastPx() {
        return ((orderAcknowledgmentReturnBitfield5() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 5 Display Price
     *
     * @return bit 4 of {@link #orderAcknowledgmentReturnBitfield5()}
     */
    public boolean orderAcknowledgmentReturnBitfield5OrderAcknowledgmentReturnBitfield5DisplayPrice() {
        return ((orderAcknowledgmentReturnBitfield5() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 5 Working Price
     *
     * @return bit 5 of {@link #orderAcknowledgmentReturnBitfield5()}
     */
    public boolean orderAcknowledgmentReturnBitfield5OrderAcknowledgmentReturnBitfield5WorkingPrice() {
        return ((orderAcknowledgmentReturnBitfield5() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 5 Base Liquidity Indicator
     *
     * @return bit 6 of {@link #orderAcknowledgmentReturnBitfield5()}
     */
    public boolean orderAcknowledgmentReturnBitfield5OrderAcknowledgmentReturnBitfield5BaseLiquidityIndicator() {
        return ((orderAcknowledgmentReturnBitfield5() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 5 Expire Time
     *
     * @return bit 7 of {@link #orderAcknowledgmentReturnBitfield5()}
     */
    public boolean orderAcknowledgmentReturnBitfield5OrderAcknowledgmentReturnBitfield5ExpireTime() {
        return ((orderAcknowledgmentReturnBitfield5() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderAcknowledgmentReturnBitfield5() {
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderAcknowledgmentReturnBitfield6()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderAcknowledgmentReturnBitfield6() {
        return numberOfReturnBitfields() >= 6L;
    }

    /**
     * BitSet OrderAcknowledgment byte 6.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderAcknowledgmentReturnBitfield6()} says it is not on the wire
     */
    public byte orderAcknowledgmentReturnBitfield6() {
        if (!hasOrderAcknowledgmentReturnBitfield6()) {
            throw new IllegalStateException("Order Acknowledgment Return Bitfield 6 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderAcknowledgmentReturnBitfield6());
    }

    /**
     * Order Acknowledgment Return Bitfield 6 Secondary Order Id
     *
     * @return bit 0 of {@link #orderAcknowledgmentReturnBitfield6()}
     */
    public boolean orderAcknowledgmentReturnBitfield6OrderAcknowledgmentReturnBitfield6SecondaryOrderId() {
        return (orderAcknowledgmentReturnBitfield6() & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 6 Ccp
     *
     * @return bit 1 of {@link #orderAcknowledgmentReturnBitfield6()}
     */
    public boolean orderAcknowledgmentReturnBitfield6OrderAcknowledgmentReturnBitfield6Ccp() {
        return ((orderAcknowledgmentReturnBitfield6() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 6 Contra Capacity
     *
     * @return bit 2 of {@link #orderAcknowledgmentReturnBitfield6()}
     */
    public boolean orderAcknowledgmentReturnBitfield6OrderAcknowledgmentReturnBitfield6ContraCapacity() {
        return ((orderAcknowledgmentReturnBitfield6() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 6 Attributed Quote
     *
     * @return bit 3 of {@link #orderAcknowledgmentReturnBitfield6()}
     */
    public boolean orderAcknowledgmentReturnBitfield6OrderAcknowledgmentReturnBitfield6AttributedQuote() {
        return ((orderAcknowledgmentReturnBitfield6() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 6 Ext Exec Inst
     *
     * @return bit 4 of {@link #orderAcknowledgmentReturnBitfield6()}
     */
    public boolean orderAcknowledgmentReturnBitfield6OrderAcknowledgmentReturnBitfield6ExtExecInst() {
        return ((orderAcknowledgmentReturnBitfield6() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 6 Bulk Order Ids
     *
     * @return bit 5 of {@link #orderAcknowledgmentReturnBitfield6()}
     */
    public boolean orderAcknowledgmentReturnBitfield6OrderAcknowledgmentReturnBitfield6BulkOrderIds() {
        return ((orderAcknowledgmentReturnBitfield6() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 6 Bulk Reject Reasons
     *
     * @return bit 6 of {@link #orderAcknowledgmentReturnBitfield6()}
     */
    public boolean orderAcknowledgmentReturnBitfield6OrderAcknowledgmentReturnBitfield6BulkRejectReasons() {
        return ((orderAcknowledgmentReturnBitfield6() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 6 Party Role
     *
     * @return bit 7 of {@link #orderAcknowledgmentReturnBitfield6()}
     */
    public boolean orderAcknowledgmentReturnBitfield6OrderAcknowledgmentReturnBitfield6PartyRole() {
        return ((orderAcknowledgmentReturnBitfield6() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderAcknowledgmentReturnBitfield6() {
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderAcknowledgmentReturnBitfield7()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderAcknowledgmentReturnBitfield7() {
        return numberOfReturnBitfields() >= 7L;
    }

    /**
     * BitSet OrderAcknowledgment byte 7.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderAcknowledgmentReturnBitfield7()} says it is not on the wire
     */
    public byte orderAcknowledgmentReturnBitfield7() {
        if (!hasOrderAcknowledgmentReturnBitfield7()) {
            throw new IllegalStateException("Order Acknowledgment Return Bitfield 7 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderAcknowledgmentReturnBitfield7());
    }

    /**
     * Order Acknowledgment Return Bitfield 7 Sub Liquidity Indicator
     *
     * @return bit 0 of {@link #orderAcknowledgmentReturnBitfield7()}
     */
    public boolean orderAcknowledgmentReturnBitfield7OrderAcknowledgmentReturnBitfield7SubLiquidityIndicator() {
        return (orderAcknowledgmentReturnBitfield7() & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 7 Trade Report Type Return
     *
     * @return bit 1 of {@link #orderAcknowledgmentReturnBitfield7()}
     */
    public boolean orderAcknowledgmentReturnBitfield7OrderAcknowledgmentReturnBitfield7TradeReportTypeReturn() {
        return ((orderAcknowledgmentReturnBitfield7() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 7 Trade Publish Ind Return
     *
     * @return bit 2 of {@link #orderAcknowledgmentReturnBitfield7()}
     */
    public boolean orderAcknowledgmentReturnBitfield7OrderAcknowledgmentReturnBitfield7TradePublishIndReturn() {
        return ((orderAcknowledgmentReturnBitfield7() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 7 Text
     *
     * @return bit 3 of {@link #orderAcknowledgmentReturnBitfield7()}
     */
    public boolean orderAcknowledgmentReturnBitfield7OrderAcknowledgmentReturnBitfield7Text() {
        return ((orderAcknowledgmentReturnBitfield7() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 7 Bid
     *
     * @return bit 4 of {@link #orderAcknowledgmentReturnBitfield7()}
     */
    public boolean orderAcknowledgmentReturnBitfield7OrderAcknowledgmentReturnBitfield7Bid() {
        return ((orderAcknowledgmentReturnBitfield7() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 7 Offer
     *
     * @return bit 5 of {@link #orderAcknowledgmentReturnBitfield7()}
     */
    public boolean orderAcknowledgmentReturnBitfield7OrderAcknowledgmentReturnBitfield7Offer() {
        return ((orderAcknowledgmentReturnBitfield7() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 7 Large Size
     *
     * @return bit 6 of {@link #orderAcknowledgmentReturnBitfield7()}
     */
    public boolean orderAcknowledgmentReturnBitfield7OrderAcknowledgmentReturnBitfield7LargeSize() {
        return ((orderAcknowledgmentReturnBitfield7() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 7 Last Mkt
     *
     * @return bit 7 of {@link #orderAcknowledgmentReturnBitfield7()}
     */
    public boolean orderAcknowledgmentReturnBitfield7OrderAcknowledgmentReturnBitfield7LastMkt() {
        return ((orderAcknowledgmentReturnBitfield7() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderAcknowledgmentReturnBitfield7() {
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderAcknowledgmentReturnBitfield8()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderAcknowledgmentReturnBitfield8() {
        return numberOfReturnBitfields() >= 8L;
    }

    /**
     * BitSet OrderAcknowledgment byte 8.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderAcknowledgmentReturnBitfield8()} says it is not on the wire
     */
    public byte orderAcknowledgmentReturnBitfield8() {
        if (!hasOrderAcknowledgmentReturnBitfield8()) {
            throw new IllegalStateException("Order Acknowledgment Return Bitfield 8 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderAcknowledgmentReturnBitfield8());
    }

    /**
     * Order Acknowledgment Return Bitfield 8 Fee Code
     *
     * @return bit 0 of {@link #orderAcknowledgmentReturnBitfield8()}
     */
    public boolean orderAcknowledgmentReturnBitfield8OrderAcknowledgmentReturnBitfield8FeeCode() {
        return (orderAcknowledgmentReturnBitfield8() & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 8 Echo Text
     *
     * @return bit 1 of {@link #orderAcknowledgmentReturnBitfield8()}
     */
    public boolean orderAcknowledgmentReturnBitfield8OrderAcknowledgmentReturnBitfield8EchoText() {
        return ((orderAcknowledgmentReturnBitfield8() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 8 Stop Px
     *
     * @return bit 2 of {@link #orderAcknowledgmentReturnBitfield8()}
     */
    public boolean orderAcknowledgmentReturnBitfield8OrderAcknowledgmentReturnBitfield8StopPx() {
        return ((orderAcknowledgmentReturnBitfield8() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 8 Routing Inst
     *
     * @return bit 3 of {@link #orderAcknowledgmentReturnBitfield8()}
     */
    public boolean orderAcknowledgmentReturnBitfield8OrderAcknowledgmentReturnBitfield8RoutingInst() {
        return ((orderAcknowledgmentReturnBitfield8() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 8 Rout Strategy
     *
     * @return bit 4 of {@link #orderAcknowledgmentReturnBitfield8()}
     */
    public boolean orderAcknowledgmentReturnBitfield8OrderAcknowledgmentReturnBitfield8RoutStrategy() {
        return ((orderAcknowledgmentReturnBitfield8() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 8 Route Delivery Method
     *
     * @return bit 5 of {@link #orderAcknowledgmentReturnBitfield8()}
     */
    public boolean orderAcknowledgmentReturnBitfield8OrderAcknowledgmentReturnBitfield8RouteDeliveryMethod() {
        return ((orderAcknowledgmentReturnBitfield8() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 8 Ex Destination
     *
     * @return bit 6 of {@link #orderAcknowledgmentReturnBitfield8()}
     */
    public boolean orderAcknowledgmentReturnBitfield8OrderAcknowledgmentReturnBitfield8ExDestination() {
        return ((orderAcknowledgmentReturnBitfield8() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 8 Trade Report Ref Id
     *
     * @return bit 7 of {@link #orderAcknowledgmentReturnBitfield8()}
     */
    public boolean orderAcknowledgmentReturnBitfield8OrderAcknowledgmentReturnBitfield8TradeReportRefId() {
        return ((orderAcknowledgmentReturnBitfield8() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderAcknowledgmentReturnBitfield8() {
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderAcknowledgmentReturnBitfield9()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderAcknowledgmentReturnBitfield9() {
        return numberOfReturnBitfields() >= 9L;
    }

    /**
     * BitSet OrderAcknowledgment byte 9.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderAcknowledgmentReturnBitfield9()} says it is not on the wire
     */
    public byte orderAcknowledgmentReturnBitfield9() {
        if (!hasOrderAcknowledgmentReturnBitfield9()) {
            throw new IllegalStateException("Order Acknowledgment Return Bitfield 9 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderAcknowledgmentReturnBitfield9());
    }

    /**
     * Order Acknowledgment Return Bitfield 9 Marketing Fee Code
     *
     * @return bit 0 of {@link #orderAcknowledgmentReturnBitfield9()}
     */
    public boolean orderAcknowledgmentReturnBitfield9OrderAcknowledgmentReturnBitfield9MarketingFeeCode() {
        return (orderAcknowledgmentReturnBitfield9() & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 9 Target Party Id
     *
     * @return bit 1 of {@link #orderAcknowledgmentReturnBitfield9()}
     */
    public boolean orderAcknowledgmentReturnBitfield9OrderAcknowledgmentReturnBitfield9TargetPartyId() {
        return ((orderAcknowledgmentReturnBitfield9() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 9 Auction Id
     *
     * @return bit 2 of {@link #orderAcknowledgmentReturnBitfield9()}
     */
    public boolean orderAcknowledgmentReturnBitfield9OrderAcknowledgmentReturnBitfield9AuctionId() {
        return ((orderAcknowledgmentReturnBitfield9() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 9 Order Category
     *
     * @return bit 3 of {@link #orderAcknowledgmentReturnBitfield9()}
     */
    public boolean orderAcknowledgmentReturnBitfield9OrderAcknowledgmentReturnBitfield9OrderCategory() {
        return ((orderAcknowledgmentReturnBitfield9() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 9 Liquidity Provision
     *
     * @return bit 4 of {@link #orderAcknowledgmentReturnBitfield9()}
     */
    public boolean orderAcknowledgmentReturnBitfield9OrderAcknowledgmentReturnBitfield9LiquidityProvision() {
        return ((orderAcknowledgmentReturnBitfield9() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 9 Cmta Number
     *
     * @return bit 5 of {@link #orderAcknowledgmentReturnBitfield9()}
     */
    public boolean orderAcknowledgmentReturnBitfield9OrderAcknowledgmentReturnBitfield9CmtaNumber() {
        return ((orderAcknowledgmentReturnBitfield9() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 9 Cross Type
     *
     * @return bit 6 of {@link #orderAcknowledgmentReturnBitfield9()}
     */
    public boolean orderAcknowledgmentReturnBitfield9OrderAcknowledgmentReturnBitfield9CrossType() {
        return ((orderAcknowledgmentReturnBitfield9() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 9 Cross Prioritization
     *
     * @return bit 7 of {@link #orderAcknowledgmentReturnBitfield9()}
     */
    public boolean orderAcknowledgmentReturnBitfield9OrderAcknowledgmentReturnBitfield9CrossPrioritization() {
        return ((orderAcknowledgmentReturnBitfield9() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderAcknowledgmentReturnBitfield9() {
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderAcknowledgmentReturnBitfield10()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderAcknowledgmentReturnBitfield10() {
        return numberOfReturnBitfields() >= 10L;
    }

    /**
     * BitSet OrderAcknowledgment byte 10.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderAcknowledgmentReturnBitfield10()} says it is not on the wire
     */
    public byte orderAcknowledgmentReturnBitfield10() {
        if (!hasOrderAcknowledgmentReturnBitfield10()) {
            throw new IllegalStateException("Order Acknowledgment Return Bitfield 10 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderAcknowledgmentReturnBitfield10());
    }

    /**
     * Order Acknowledgment Return Bitfield 10 Cross Id
     *
     * @return bit 0 of {@link #orderAcknowledgmentReturnBitfield10()}
     */
    public boolean orderAcknowledgmentReturnBitfield10OrderAcknowledgmentReturnBitfield10CrossId() {
        return (orderAcknowledgmentReturnBitfield10() & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 10 Alloc Qty
     *
     * @return bit 1 of {@link #orderAcknowledgmentReturnBitfield10()}
     */
    public boolean orderAcknowledgmentReturnBitfield10OrderAcknowledgmentReturnBitfield10AllocQty() {
        return ((orderAcknowledgmentReturnBitfield10() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 10 Give Up Firm Id
     *
     * @return bit 2 of {@link #orderAcknowledgmentReturnBitfield10()}
     */
    public boolean orderAcknowledgmentReturnBitfield10OrderAcknowledgmentReturnBitfield10GiveUpFirmId() {
        return ((orderAcknowledgmentReturnBitfield10() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 10 Routing Firm Id
     *
     * @return bit 3 of {@link #orderAcknowledgmentReturnBitfield10()}
     */
    public boolean orderAcknowledgmentReturnBitfield10OrderAcknowledgmentReturnBitfield10RoutingFirmId() {
        return ((orderAcknowledgmentReturnBitfield10() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 10 Waiver Type
     *
     * @return bit 4 of {@link #orderAcknowledgmentReturnBitfield10()}
     */
    public boolean orderAcknowledgmentReturnBitfield10OrderAcknowledgmentReturnBitfield10WaiverType() {
        return ((orderAcknowledgmentReturnBitfield10() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 10 Cross Exclusion Indicator
     *
     * @return bit 5 of {@link #orderAcknowledgmentReturnBitfield10()}
     */
    public boolean orderAcknowledgmentReturnBitfield10OrderAcknowledgmentReturnBitfield10CrossExclusionIndicator() {
        return ((orderAcknowledgmentReturnBitfield10() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 10 Price Formation
     *
     * @return bit 6 of {@link #orderAcknowledgmentReturnBitfield10()}
     */
    public boolean orderAcknowledgmentReturnBitfield10OrderAcknowledgmentReturnBitfield10PriceFormation() {
        return ((orderAcknowledgmentReturnBitfield10() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 10 Client Qualified Role
     *
     * @return bit 7 of {@link #orderAcknowledgmentReturnBitfield10()}
     */
    public boolean orderAcknowledgmentReturnBitfield10OrderAcknowledgmentReturnBitfield10ClientQualifiedRole() {
        return ((orderAcknowledgmentReturnBitfield10() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderAcknowledgmentReturnBitfield10() {
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderAcknowledgmentReturnBitfield11()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderAcknowledgmentReturnBitfield11() {
        return numberOfReturnBitfields() >= 11L;
    }

    /**
     * BitSet OrderAcknowledgment byte 11.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderAcknowledgmentReturnBitfield11()} says it is not on the wire
     */
    public byte orderAcknowledgmentReturnBitfield11() {
        if (!hasOrderAcknowledgmentReturnBitfield11()) {
            throw new IllegalStateException("Order Acknowledgment Return Bitfield 11 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderAcknowledgmentReturnBitfield11());
    }

    /**
     * Order Acknowledgment Return Bitfield 11 Client Id Attr
     *
     * @return bit 0 of {@link #orderAcknowledgmentReturnBitfield11()}
     */
    public boolean orderAcknowledgmentReturnBitfield11OrderAcknowledgmentReturnBitfield11ClientIdAttr() {
        return (orderAcknowledgmentReturnBitfield11() & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 11 Investor Id
     *
     * @return bit 1 of {@link #orderAcknowledgmentReturnBitfield11()}
     */
    public boolean orderAcknowledgmentReturnBitfield11OrderAcknowledgmentReturnBitfield11InvestorId() {
        return ((orderAcknowledgmentReturnBitfield11() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 11 Executor Id
     *
     * @return bit 2 of {@link #orderAcknowledgmentReturnBitfield11()}
     */
    public boolean orderAcknowledgmentReturnBitfield11OrderAcknowledgmentReturnBitfield11ExecutorId() {
        return ((orderAcknowledgmentReturnBitfield11() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 11 Order Origination
     *
     * @return bit 3 of {@link #orderAcknowledgmentReturnBitfield11()}
     */
    public boolean orderAcknowledgmentReturnBitfield11OrderAcknowledgmentReturnBitfield11OrderOrigination() {
        return ((orderAcknowledgmentReturnBitfield11() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 11 Algo
     *
     * @return bit 4 of {@link #orderAcknowledgmentReturnBitfield11()}
     */
    public boolean orderAcknowledgmentReturnBitfield11OrderAcknowledgmentReturnBitfield11Algo() {
        return ((orderAcknowledgmentReturnBitfield11() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 11 Deferral Reason
     *
     * @return bit 5 of {@link #orderAcknowledgmentReturnBitfield11()}
     */
    public boolean orderAcknowledgmentReturnBitfield11OrderAcknowledgmentReturnBitfield11DeferralReason() {
        return ((orderAcknowledgmentReturnBitfield11() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 11 Investor Qualified Role
     *
     * @return bit 6 of {@link #orderAcknowledgmentReturnBitfield11()}
     */
    public boolean orderAcknowledgmentReturnBitfield11OrderAcknowledgmentReturnBitfield11InvestorQualifiedRole() {
        return ((orderAcknowledgmentReturnBitfield11() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 11 Executor Qualified Role
     *
     * @return bit 7 of {@link #orderAcknowledgmentReturnBitfield11()}
     */
    public boolean orderAcknowledgmentReturnBitfield11OrderAcknowledgmentReturnBitfield11ExecutorQualifiedRole() {
        return ((orderAcknowledgmentReturnBitfield11() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderAcknowledgmentReturnBitfield11() {
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderAcknowledgmentReturnBitfield12()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderAcknowledgmentReturnBitfield12() {
        return numberOfReturnBitfields() >= 12L;
    }

    /**
     * BitSet OrderAcknowledgment byte 12.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderAcknowledgmentReturnBitfield12()} says it is not on the wire
     */
    public byte orderAcknowledgmentReturnBitfield12() {
        if (!hasOrderAcknowledgmentReturnBitfield12()) {
            throw new IllegalStateException("Order Acknowledgment Return Bitfield 12 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderAcknowledgmentReturnBitfield12());
    }

    /**
     * Order Acknowledgment Return Bitfield 12 Cti Code
     *
     * @return bit 0 of {@link #orderAcknowledgmentReturnBitfield12()}
     */
    public boolean orderAcknowledgmentReturnBitfield12OrderAcknowledgmentReturnBitfield12CtiCode() {
        return (orderAcknowledgmentReturnBitfield12() & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 12 Manual Order Indicator
     *
     * @return bit 1 of {@link #orderAcknowledgmentReturnBitfield12()}
     */
    public boolean orderAcknowledgmentReturnBitfield12OrderAcknowledgmentReturnBitfield12ManualOrderIndicator() {
        return ((orderAcknowledgmentReturnBitfield12() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 12 Operator Id
     *
     * @return bit 2 of {@link #orderAcknowledgmentReturnBitfield12()}
     */
    public boolean orderAcknowledgmentReturnBitfield12OrderAcknowledgmentReturnBitfield12OperatorId() {
        return ((orderAcknowledgmentReturnBitfield12() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 12 Trade Date
     *
     * @return bit 3 of {@link #orderAcknowledgmentReturnBitfield12()}
     */
    public boolean orderAcknowledgmentReturnBitfield12OrderAcknowledgmentReturnBitfield12TradeDate() {
        return ((orderAcknowledgmentReturnBitfield12() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 12 Clearing Price
     *
     * @return bit 4 of {@link #orderAcknowledgmentReturnBitfield12()}
     */
    public boolean orderAcknowledgmentReturnBitfield12OrderAcknowledgmentReturnBitfield12ClearingPrice() {
        return ((orderAcknowledgmentReturnBitfield12() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 12 Clearing Size
     *
     * @return bit 5 of {@link #orderAcknowledgmentReturnBitfield12()}
     */
    public boolean orderAcknowledgmentReturnBitfield12OrderAcknowledgmentReturnBitfield12ClearingSize() {
        return ((orderAcknowledgmentReturnBitfield12() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 12 Clearing Symbol
     *
     * @return bit 6 of {@link #orderAcknowledgmentReturnBitfield12()}
     */
    public boolean orderAcknowledgmentReturnBitfield12OrderAcknowledgmentReturnBitfield12ClearingSymbol() {
        return ((orderAcknowledgmentReturnBitfield12() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 12 Clearing Optional Data
     *
     * @return bit 7 of {@link #orderAcknowledgmentReturnBitfield12()}
     */
    public boolean orderAcknowledgmentReturnBitfield12OrderAcknowledgmentReturnBitfield12ClearingOptionalData() {
        return ((orderAcknowledgmentReturnBitfield12() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderAcknowledgmentReturnBitfield12() {
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderAcknowledgmentReturnBitfield13()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderAcknowledgmentReturnBitfield13() {
        return numberOfReturnBitfields() >= 13L;
    }

    /**
     * BitSet OrderAcknowledgment byte 13.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderAcknowledgmentReturnBitfield13()} says it is not on the wire
     */
    public byte orderAcknowledgmentReturnBitfield13() {
        if (!hasOrderAcknowledgmentReturnBitfield13()) {
            throw new IllegalStateException("Order Acknowledgment Return Bitfield 13 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderAcknowledgmentReturnBitfield13());
    }

    /**
     * Order Acknowledgment Return Bitfield 13 Cum Qty
     *
     * @return bit 0 of {@link #orderAcknowledgmentReturnBitfield13()}
     */
    public boolean orderAcknowledgmentReturnBitfield13OrderAcknowledgmentReturnBitfield13CumQty() {
        return (orderAcknowledgmentReturnBitfield13() & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 13 Day Order Qty
     *
     * @return bit 1 of {@link #orderAcknowledgmentReturnBitfield13()}
     */
    public boolean orderAcknowledgmentReturnBitfield13OrderAcknowledgmentReturnBitfield13DayOrderQty() {
        return ((orderAcknowledgmentReturnBitfield13() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 13 Day Cum Qty
     *
     * @return bit 2 of {@link #orderAcknowledgmentReturnBitfield13()}
     */
    public boolean orderAcknowledgmentReturnBitfield13OrderAcknowledgmentReturnBitfield13DayCumQty() {
        return ((orderAcknowledgmentReturnBitfield13() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 13 Avg Px
     *
     * @return bit 3 of {@link #orderAcknowledgmentReturnBitfield13()}
     */
    public boolean orderAcknowledgmentReturnBitfield13OrderAcknowledgmentReturnBitfield13AvgPx() {
        return ((orderAcknowledgmentReturnBitfield13() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 13 Day Avg Px
     *
     * @return bit 4 of {@link #orderAcknowledgmentReturnBitfield13()}
     */
    public boolean orderAcknowledgmentReturnBitfield13OrderAcknowledgmentReturnBitfield13DayAvgPx() {
        return ((orderAcknowledgmentReturnBitfield13() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 13 Pending Status
     *
     * @return bit 5 of {@link #orderAcknowledgmentReturnBitfield13()}
     */
    public boolean orderAcknowledgmentReturnBitfield13OrderAcknowledgmentReturnBitfield13PendingStatus() {
        return ((orderAcknowledgmentReturnBitfield13() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 13 Drill Thru Protection
     *
     * @return bit 6 of {@link #orderAcknowledgmentReturnBitfield13()}
     */
    public boolean orderAcknowledgmentReturnBitfield13OrderAcknowledgmentReturnBitfield13DrillThruProtection() {
        return ((orderAcknowledgmentReturnBitfield13() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 13 Multileg Reporting Type
     *
     * @return bit 7 of {@link #orderAcknowledgmentReturnBitfield13()}
     */
    public boolean orderAcknowledgmentReturnBitfield13OrderAcknowledgmentReturnBitfield13MultilegReportingType() {
        return ((orderAcknowledgmentReturnBitfield13() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderAcknowledgmentReturnBitfield13() {
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderAcknowledgmentReturnBitfield14()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderAcknowledgmentReturnBitfield14() {
        return numberOfReturnBitfields() >= 14L;
    }

    /**
     * BitSet OrderAcknowledgment byte 14.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderAcknowledgmentReturnBitfield14()} says it is not on the wire
     */
    public byte orderAcknowledgmentReturnBitfield14() {
        if (!hasOrderAcknowledgmentReturnBitfield14()) {
            throw new IllegalStateException("Order Acknowledgment Return Bitfield 14 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderAcknowledgmentReturnBitfield14());
    }

    /**
     * Order Acknowledgment Return Bitfield 14 Leg Cfi Code
     *
     * @return bit 0 of {@link #orderAcknowledgmentReturnBitfield14()}
     */
    public boolean orderAcknowledgmentReturnBitfield14OrderAcknowledgmentReturnBitfield14LegCfiCode() {
        return (orderAcknowledgmentReturnBitfield14() & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 14 Leg Maturity Date
     *
     * @return bit 1 of {@link #orderAcknowledgmentReturnBitfield14()}
     */
    public boolean orderAcknowledgmentReturnBitfield14OrderAcknowledgmentReturnBitfield14LegMaturityDate() {
        return ((orderAcknowledgmentReturnBitfield14() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 14 Leg Strike Price
     *
     * @return bit 2 of {@link #orderAcknowledgmentReturnBitfield14()}
     */
    public boolean orderAcknowledgmentReturnBitfield14OrderAcknowledgmentReturnBitfield14LegStrikePrice() {
        return ((orderAcknowledgmentReturnBitfield14() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 14 Room Id
     *
     * @return bit 3 of {@link #orderAcknowledgmentReturnBitfield14()}
     */
    public boolean orderAcknowledgmentReturnBitfield14OrderAcknowledgmentReturnBitfield14RoomId() {
        return ((orderAcknowledgmentReturnBitfield14() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 14 Secondary Exec Id
     *
     * @return bit 4 of {@link #orderAcknowledgmentReturnBitfield14()}
     */
    public boolean orderAcknowledgmentReturnBitfield14OrderAcknowledgmentReturnBitfield14SecondaryExecId() {
        return ((orderAcknowledgmentReturnBitfield14() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 14 User Request Id
     *
     * @return bit 5 of {@link #orderAcknowledgmentReturnBitfield14()}
     */
    public boolean orderAcknowledgmentReturnBitfield14OrderAcknowledgmentReturnBitfield14UserRequestId() {
        return ((orderAcknowledgmentReturnBitfield14() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 14 Sis Username
     *
     * @return bit 6 of {@link #orderAcknowledgmentReturnBitfield14()}
     */
    public boolean orderAcknowledgmentReturnBitfield14OrderAcknowledgmentReturnBitfield14SisUsername() {
        return ((orderAcknowledgmentReturnBitfield14() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 14 User Status
     *
     * @return bit 7 of {@link #orderAcknowledgmentReturnBitfield14()}
     */
    public boolean orderAcknowledgmentReturnBitfield14OrderAcknowledgmentReturnBitfield14UserStatus() {
        return ((orderAcknowledgmentReturnBitfield14() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderAcknowledgmentReturnBitfield14() {
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderAcknowledgmentReturnBitfield15()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderAcknowledgmentReturnBitfield15() {
        return numberOfReturnBitfields() >= 15L;
    }

    /**
     * BitSet OrderAcknowledgment byte 15.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderAcknowledgmentReturnBitfield15()} says it is not on the wire
     */
    public byte orderAcknowledgmentReturnBitfield15() {
        if (!hasOrderAcknowledgmentReturnBitfield15()) {
            throw new IllegalStateException("Order Acknowledgment Return Bitfield 15 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderAcknowledgmentReturnBitfield15());
    }

    /**
     * Order Acknowledgment Return Bitfield 15 Trade Reporting Indicato
     *
     * @return bit 0 of {@link #orderAcknowledgmentReturnBitfield15()}
     */
    public boolean orderAcknowledgmentReturnBitfield15OrderAcknowledgmentReturnBitfield15TradeReportingIndicato() {
        return (orderAcknowledgmentReturnBitfield15() & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 15 Equity Party Id
     *
     * @return bit 1 of {@link #orderAcknowledgmentReturnBitfield15()}
     */
    public boolean orderAcknowledgmentReturnBitfield15OrderAcknowledgmentReturnBitfield15EquityPartyId() {
        return ((orderAcknowledgmentReturnBitfield15() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 15 Equity Nbbo Protect
     *
     * @return bit 2 of {@link #orderAcknowledgmentReturnBitfield15()}
     */
    public boolean orderAcknowledgmentReturnBitfield15OrderAcknowledgmentReturnBitfield15EquityNbboProtect() {
        return ((orderAcknowledgmentReturnBitfield15() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 15 Mass Cancel Id
     *
     * @return bit 3 of {@link #orderAcknowledgmentReturnBitfield15()}
     */
    public boolean orderAcknowledgmentReturnBitfield15OrderAcknowledgmentReturnBitfield15MassCancelId() {
        return ((orderAcknowledgmentReturnBitfield15() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 15 Trade Publish Ind
     *
     * @return bit 4 of {@link #orderAcknowledgmentReturnBitfield15()}
     */
    public boolean orderAcknowledgmentReturnBitfield15OrderAcknowledgmentReturnBitfield15TradePublishInd() {
        return ((orderAcknowledgmentReturnBitfield15() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 15 Report Time
     *
     * @return bit 5 of {@link #orderAcknowledgmentReturnBitfield15()}
     */
    public boolean orderAcknowledgmentReturnBitfield15OrderAcknowledgmentReturnBitfield15ReportTime() {
        return ((orderAcknowledgmentReturnBitfield15() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 15 Leg Symbol Sfx
     *
     * @return bit 6 of {@link #orderAcknowledgmentReturnBitfield15()}
     */
    public boolean orderAcknowledgmentReturnBitfield15OrderAcknowledgmentReturnBitfield15LegSymbolSfx() {
        return ((orderAcknowledgmentReturnBitfield15() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 15 Client Id Attr
     *
     * @return bit 7 of {@link #orderAcknowledgmentReturnBitfield15()}
     */
    public boolean orderAcknowledgmentReturnBitfield15OrderAcknowledgmentReturnBitfield15ClientIdAttr() {
        return ((orderAcknowledgmentReturnBitfield15() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderAcknowledgmentReturnBitfield15() {
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderAcknowledgmentReturnBitfield16()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderAcknowledgmentReturnBitfield16() {
        return numberOfReturnBitfields() >= 16L;
    }

    /**
     * BitSet OrderAcknowledgment byte 16.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderAcknowledgmentReturnBitfield16()} says it is not on the wire
     */
    public byte orderAcknowledgmentReturnBitfield16() {
        if (!hasOrderAcknowledgmentReturnBitfield16()) {
            throw new IllegalStateException("Order Acknowledgment Return Bitfield 16 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderAcknowledgmentReturnBitfield16());
    }

    /**
     * Order Acknowledgment Return Bitfield 16 Frequent Trader Id
     *
     * @return bit 0 of {@link #orderAcknowledgmentReturnBitfield16()}
     */
    public boolean orderAcknowledgmentReturnBitfield16OrderAcknowledgmentReturnBitfield16FrequentTraderId() {
        return (orderAcknowledgmentReturnBitfield16() & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 16 Session Eligibility
     *
     * @return bit 1 of {@link #orderAcknowledgmentReturnBitfield16()}
     */
    public boolean orderAcknowledgmentReturnBitfield16OrderAcknowledgmentReturnBitfield16SessionEligibility() {
        return ((orderAcknowledgmentReturnBitfield16() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 16 Combo Order
     *
     * @return bit 2 of {@link #orderAcknowledgmentReturnBitfield16()}
     */
    public boolean orderAcknowledgmentReturnBitfield16OrderAcknowledgmentReturnBitfield16ComboOrder() {
        return ((orderAcknowledgmentReturnBitfield16() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 16 Compression
     *
     * @return bit 3 of {@link #orderAcknowledgmentReturnBitfield16()}
     */
    public boolean orderAcknowledgmentReturnBitfield16OrderAcknowledgmentReturnBitfield16Compression() {
        return ((orderAcknowledgmentReturnBitfield16() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 16 Floor Destination
     *
     * @return bit 4 of {@link #orderAcknowledgmentReturnBitfield16()}
     */
    public boolean orderAcknowledgmentReturnBitfield16OrderAcknowledgmentReturnBitfield16FloorDestination() {
        return ((orderAcknowledgmentReturnBitfield16() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 16 Floor Routing Inst
     *
     * @return bit 5 of {@link #orderAcknowledgmentReturnBitfield16()}
     */
    public boolean orderAcknowledgmentReturnBitfield16OrderAcknowledgmentReturnBitfield16FloorRoutingInst() {
        return ((orderAcknowledgmentReturnBitfield16() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 16 Multi Class Sprd
     *
     * @return bit 6 of {@link #orderAcknowledgmentReturnBitfield16()}
     */
    public boolean orderAcknowledgmentReturnBitfield16OrderAcknowledgmentReturnBitfield16MultiClassSprd() {
        return ((orderAcknowledgmentReturnBitfield16() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 16 Order Origin
     *
     * @return bit 7 of {@link #orderAcknowledgmentReturnBitfield16()}
     */
    public boolean orderAcknowledgmentReturnBitfield16OrderAcknowledgmentReturnBitfield16OrderOrigin() {
        return ((orderAcknowledgmentReturnBitfield16() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderAcknowledgmentReturnBitfield16() {
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderAcknowledgmentReturnBitfield17()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderAcknowledgmentReturnBitfield17() {
        return numberOfReturnBitfields() >= 17L;
    }

    /**
     * BitSet OrderAcknowledgment byte 17.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderAcknowledgmentReturnBitfield17()} says it is not on the wire
     */
    public byte orderAcknowledgmentReturnBitfield17() {
        if (!hasOrderAcknowledgmentReturnBitfield17()) {
            throw new IllegalStateException("Order Acknowledgment Return Bitfield 17 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderAcknowledgmentReturnBitfield17());
    }

    /**
     * Order Acknowledgment Return Bitfield 17 Price Type
     *
     * @return bit 0 of {@link #orderAcknowledgmentReturnBitfield17()}
     */
    public boolean orderAcknowledgmentReturnBitfield17OrderAcknowledgmentReturnBitfield17PriceType() {
        return (orderAcknowledgmentReturnBitfield17() & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 17 Strategy Id
     *
     * @return bit 1 of {@link #orderAcknowledgmentReturnBitfield17()}
     */
    public boolean orderAcknowledgmentReturnBitfield17OrderAcknowledgmentReturnBitfield17StrategyId() {
        return ((orderAcknowledgmentReturnBitfield17() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 17 Trading Session Id
     *
     * @return bit 2 of {@link #orderAcknowledgmentReturnBitfield17()}
     */
    public boolean orderAcknowledgmentReturnBitfield17OrderAcknowledgmentReturnBitfield17TradingSessionId() {
        return ((orderAcknowledgmentReturnBitfield17() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 17 Trade Through Alert Type
     *
     * @return bit 3 of {@link #orderAcknowledgmentReturnBitfield17()}
     */
    public boolean orderAcknowledgmentReturnBitfield17OrderAcknowledgmentReturnBitfield17TradeThroughAlertType() {
        return ((orderAcknowledgmentReturnBitfield17() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 17 Sender Location Id
     *
     * @return bit 4 of {@link #orderAcknowledgmentReturnBitfield17()}
     */
    public boolean orderAcknowledgmentReturnBitfield17OrderAcknowledgmentReturnBitfield17SenderLocationId() {
        return ((orderAcknowledgmentReturnBitfield17() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 17 Floor Trader Acronym
     *
     * @return bit 5 of {@link #orderAcknowledgmentReturnBitfield17()}
     */
    public boolean orderAcknowledgmentReturnBitfield17OrderAcknowledgmentReturnBitfield17FloorTraderAcronym() {
        return ((orderAcknowledgmentReturnBitfield17() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 17 Exec Leg Cfi Code
     *
     * @return bit 6 of {@link #orderAcknowledgmentReturnBitfield17()}
     */
    public boolean orderAcknowledgmentReturnBitfield17OrderAcknowledgmentReturnBitfield17ExecLegCfiCode() {
        return ((orderAcknowledgmentReturnBitfield17() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 17 Cust Order Handling Inst
     *
     * @return bit 7 of {@link #orderAcknowledgmentReturnBitfield17()}
     */
    public boolean orderAcknowledgmentReturnBitfield17OrderAcknowledgmentReturnBitfield17CustOrderHandlingInst() {
        return ((orderAcknowledgmentReturnBitfield17() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderAcknowledgmentReturnBitfield17() {
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderAcknowledgmentReturnBitfield18()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderAcknowledgmentReturnBitfield18() {
        return numberOfReturnBitfields() >= 18L;
    }

    /**
     * BitSet OrderAcknowledgment byte 18.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderAcknowledgmentReturnBitfield18()} says it is not on the wire
     */
    public byte orderAcknowledgmentReturnBitfield18() {
        if (!hasOrderAcknowledgmentReturnBitfield18()) {
            throw new IllegalStateException("Order Acknowledgment Return Bitfield 18 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderAcknowledgmentReturnBitfield18());
    }

    /**
     * Order Acknowledgment Return Bitfield 18 Reserved 1
     *
     * @return bit 0 of {@link #orderAcknowledgmentReturnBitfield18()}
     */
    public boolean orderAcknowledgmentReturnBitfield18OrderAcknowledgmentReturnBitfield18Reserved1() {
        return (orderAcknowledgmentReturnBitfield18() & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 18 Cross Initiator
     *
     * @return bit 1 of {@link #orderAcknowledgmentReturnBitfield18()}
     */
    public boolean orderAcknowledgmentReturnBitfield18OrderAcknowledgmentReturnBitfield18CrossInitiator() {
        return ((orderAcknowledgmentReturnBitfield18() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 18 Subreason
     *
     * @return bit 2 of {@link #orderAcknowledgmentReturnBitfield18()}
     */
    public boolean orderAcknowledgmentReturnBitfield18OrderAcknowledgmentReturnBitfield18Subreason() {
        return ((orderAcknowledgmentReturnBitfield18() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 18 Cross Trade Flag
     *
     * @return bit 3 of {@link #orderAcknowledgmentReturnBitfield18()}
     */
    public boolean orderAcknowledgmentReturnBitfield18OrderAcknowledgmentReturnBitfield18CrossTradeFlag() {
        return ((orderAcknowledgmentReturnBitfield18() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 18 Reserved 16
     *
     * @return bit 4 of {@link #orderAcknowledgmentReturnBitfield18()}
     */
    public boolean orderAcknowledgmentReturnBitfield18OrderAcknowledgmentReturnBitfield18Reserved16() {
        return ((orderAcknowledgmentReturnBitfield18() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 18 Held
     *
     * @return bit 5 of {@link #orderAcknowledgmentReturnBitfield18()}
     */
    public boolean orderAcknowledgmentReturnBitfield18OrderAcknowledgmentReturnBitfield18Held() {
        return ((orderAcknowledgmentReturnBitfield18() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 18 Locate Broker
     *
     * @return bit 6 of {@link #orderAcknowledgmentReturnBitfield18()}
     */
    public boolean orderAcknowledgmentReturnBitfield18OrderAcknowledgmentReturnBitfield18LocateBroker() {
        return ((orderAcknowledgmentReturnBitfield18() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 18 Reserved 128
     *
     * @return bit 7 of {@link #orderAcknowledgmentReturnBitfield18()}
     */
    public boolean orderAcknowledgmentReturnBitfield18OrderAcknowledgmentReturnBitfield18Reserved128() {
        return ((orderAcknowledgmentReturnBitfield18() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderAcknowledgmentReturnBitfield18() {
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderAcknowledgmentReturnBitfield19()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderAcknowledgmentReturnBitfield19() {
        return numberOfReturnBitfields() >= 19L;
    }

    /**
     * BitSet OrderAcknowledgment byte 19.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderAcknowledgmentReturnBitfield19()} says it is not on the wire
     */
    public byte orderAcknowledgmentReturnBitfield19() {
        if (!hasOrderAcknowledgmentReturnBitfield19()) {
            throw new IllegalStateException("Order Acknowledgment Return Bitfield 19 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderAcknowledgmentReturnBitfield19());
    }

    /**
     * Order Acknowledgment Return Bitfield 19 Floor Trade Time
     *
     * @return bit 0 of {@link #orderAcknowledgmentReturnBitfield19()}
     */
    public boolean orderAcknowledgmentReturnBitfield19OrderAcknowledgmentReturnBitfield19FloorTradeTime() {
        return (orderAcknowledgmentReturnBitfield19() & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 19 Equity Ex Destination
     *
     * @return bit 1 of {@link #orderAcknowledgmentReturnBitfield19()}
     */
    public boolean orderAcknowledgmentReturnBitfield19OrderAcknowledgmentReturnBitfield19EquityExDestination() {
        return ((orderAcknowledgmentReturnBitfield19() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 19 Cross On Behalf Of Id
     *
     * @return bit 2 of {@link #orderAcknowledgmentReturnBitfield19()}
     */
    public boolean orderAcknowledgmentReturnBitfield19OrderAcknowledgmentReturnBitfield19CrossOnBehalfOfId() {
        return ((orderAcknowledgmentReturnBitfield19() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 19 Cmc Sessions
     *
     * @return bit 3 of {@link #orderAcknowledgmentReturnBitfield19()}
     */
    public boolean orderAcknowledgmentReturnBitfield19OrderAcknowledgmentReturnBitfield19CmcSessions() {
        return ((orderAcknowledgmentReturnBitfield19() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 19 Intra Firm Trade Ind
     *
     * @return bit 4 of {@link #orderAcknowledgmentReturnBitfield19()}
     */
    public boolean orderAcknowledgmentReturnBitfield19OrderAcknowledgmentReturnBitfield19IntraFirmTradeInd() {
        return ((orderAcknowledgmentReturnBitfield19() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 19 Cmc Match Qty
     *
     * @return bit 5 of {@link #orderAcknowledgmentReturnBitfield19()}
     */
    public boolean orderAcknowledgmentReturnBitfield19OrderAcknowledgmentReturnBitfield19CmcMatchQty() {
        return ((orderAcknowledgmentReturnBitfield19() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 19 Stop Px Type
     *
     * @return bit 6 of {@link #orderAcknowledgmentReturnBitfield19()}
     */
    public boolean orderAcknowledgmentReturnBitfield19OrderAcknowledgmentReturnBitfield19StopPxType() {
        return ((orderAcknowledgmentReturnBitfield19() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 19 Reserved
     *
     * @return bit 7 of {@link #orderAcknowledgmentReturnBitfield19()}
     */
    public boolean orderAcknowledgmentReturnBitfield19OrderAcknowledgmentReturnBitfield19Reserved() {
        return ((orderAcknowledgmentReturnBitfield19() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderAcknowledgmentReturnBitfield19() {
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderAcknowledgmentReturnBitfield20()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderAcknowledgmentReturnBitfield20() {
        return numberOfReturnBitfields() >= 20L;
    }

    /**
     * BitSet OrderAcknowledgment byte 20.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderAcknowledgmentReturnBitfield20()} says it is not on the wire
     */
    public byte orderAcknowledgmentReturnBitfield20() {
        if (!hasOrderAcknowledgmentReturnBitfield20()) {
            throw new IllegalStateException("Order Acknowledgment Return Bitfield 20 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderAcknowledgmentReturnBitfield20());
    }

    /**
     * Order Acknowledgment Return Bitfield 20 Reserved 1
     *
     * @return bit 0 of {@link #orderAcknowledgmentReturnBitfield20()}
     */
    public boolean orderAcknowledgmentReturnBitfield20OrderAcknowledgmentReturnBitfield20Reserved1() {
        return (orderAcknowledgmentReturnBitfield20() & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 20 Reserved 2
     *
     * @return bit 1 of {@link #orderAcknowledgmentReturnBitfield20()}
     */
    public boolean orderAcknowledgmentReturnBitfield20OrderAcknowledgmentReturnBitfield20Reserved2() {
        return ((orderAcknowledgmentReturnBitfield20() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 20 Reserved 4
     *
     * @return bit 2 of {@link #orderAcknowledgmentReturnBitfield20()}
     */
    public boolean orderAcknowledgmentReturnBitfield20OrderAcknowledgmentReturnBitfield20Reserved4() {
        return ((orderAcknowledgmentReturnBitfield20() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 20 Reserved 8
     *
     * @return bit 3 of {@link #orderAcknowledgmentReturnBitfield20()}
     */
    public boolean orderAcknowledgmentReturnBitfield20OrderAcknowledgmentReturnBitfield20Reserved8() {
        return ((orderAcknowledgmentReturnBitfield20() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 20 Reserved 16
     *
     * @return bit 4 of {@link #orderAcknowledgmentReturnBitfield20()}
     */
    public boolean orderAcknowledgmentReturnBitfield20OrderAcknowledgmentReturnBitfield20Reserved16() {
        return ((orderAcknowledgmentReturnBitfield20() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 20 Reserved 32
     *
     * @return bit 5 of {@link #orderAcknowledgmentReturnBitfield20()}
     */
    public boolean orderAcknowledgmentReturnBitfield20OrderAcknowledgmentReturnBitfield20Reserved32() {
        return ((orderAcknowledgmentReturnBitfield20() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 20 Reserved 64
     *
     * @return bit 6 of {@link #orderAcknowledgmentReturnBitfield20()}
     */
    public boolean orderAcknowledgmentReturnBitfield20OrderAcknowledgmentReturnBitfield20Reserved64() {
        return ((orderAcknowledgmentReturnBitfield20() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 20 Reserved 128
     *
     * @return bit 7 of {@link #orderAcknowledgmentReturnBitfield20()}
     */
    public boolean orderAcknowledgmentReturnBitfield20OrderAcknowledgmentReturnBitfield20Reserved128() {
        return ((orderAcknowledgmentReturnBitfield20() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderAcknowledgmentReturnBitfield20() {
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderAcknowledgmentReturnBitfield21()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderAcknowledgmentReturnBitfield21() {
        return numberOfReturnBitfields() >= 21L;
    }

    /**
     * BitSet OrderAcknowledgment byte 21.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderAcknowledgmentReturnBitfield21()} says it is not on the wire
     */
    public byte orderAcknowledgmentReturnBitfield21() {
        if (!hasOrderAcknowledgmentReturnBitfield21()) {
            throw new IllegalStateException("Order Acknowledgment Return Bitfield 21 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderAcknowledgmentReturnBitfield21());
    }

    /**
     * Order Acknowledgment Return Bitfield 21 Reserved 1
     *
     * @return bit 0 of {@link #orderAcknowledgmentReturnBitfield21()}
     */
    public boolean orderAcknowledgmentReturnBitfield21OrderAcknowledgmentReturnBitfield21Reserved1() {
        return (orderAcknowledgmentReturnBitfield21() & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 21 Reserved 2
     *
     * @return bit 1 of {@link #orderAcknowledgmentReturnBitfield21()}
     */
    public boolean orderAcknowledgmentReturnBitfield21OrderAcknowledgmentReturnBitfield21Reserved2() {
        return ((orderAcknowledgmentReturnBitfield21() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 21 Reserved 4
     *
     * @return bit 2 of {@link #orderAcknowledgmentReturnBitfield21()}
     */
    public boolean orderAcknowledgmentReturnBitfield21OrderAcknowledgmentReturnBitfield21Reserved4() {
        return ((orderAcknowledgmentReturnBitfield21() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 21 Reserved 8
     *
     * @return bit 3 of {@link #orderAcknowledgmentReturnBitfield21()}
     */
    public boolean orderAcknowledgmentReturnBitfield21OrderAcknowledgmentReturnBitfield21Reserved8() {
        return ((orderAcknowledgmentReturnBitfield21() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 21 Reserved 16
     *
     * @return bit 4 of {@link #orderAcknowledgmentReturnBitfield21()}
     */
    public boolean orderAcknowledgmentReturnBitfield21OrderAcknowledgmentReturnBitfield21Reserved16() {
        return ((orderAcknowledgmentReturnBitfield21() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 21 Reserved 32
     *
     * @return bit 5 of {@link #orderAcknowledgmentReturnBitfield21()}
     */
    public boolean orderAcknowledgmentReturnBitfield21OrderAcknowledgmentReturnBitfield21Reserved32() {
        return ((orderAcknowledgmentReturnBitfield21() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 21 Reserved 64
     *
     * @return bit 6 of {@link #orderAcknowledgmentReturnBitfield21()}
     */
    public boolean orderAcknowledgmentReturnBitfield21OrderAcknowledgmentReturnBitfield21Reserved64() {
        return ((orderAcknowledgmentReturnBitfield21() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Acknowledgment Return Bitfield 21 Reserved 128
     *
     * @return bit 7 of {@link #orderAcknowledgmentReturnBitfield21()}
     */
    public boolean orderAcknowledgmentReturnBitfield21OrderAcknowledgmentReturnBitfield21Reserved128() {
        return ((orderAcknowledgmentReturnBitfield21() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderAcknowledgmentReturnBitfield21() {
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0);
    }

    /**
     * Gets whether {@link #side()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSide() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderAcknowledgmentReturnBitfield1() && orderAcknowledgmentReturnBitfield1OrderAcknowledgmentReturnBitfield1Side());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0);
    }

    /**
     * Gets whether {@link #priceLong()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPriceLong() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderAcknowledgmentReturnBitfield1() && orderAcknowledgmentReturnBitfield1OrderAcknowledgmentReturnBitfield1Price());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0);
    }

    /**
     * Gets whether {@link #execInst()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasExecInst() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderAcknowledgmentReturnBitfield1() && orderAcknowledgmentReturnBitfield1OrderAcknowledgmentReturnBitfield1ExecInst());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0);
    }

    /**
     * Gets whether {@link #ordType()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrdType() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderAcknowledgmentReturnBitfield1() && orderAcknowledgmentReturnBitfield1OrderAcknowledgmentReturnBitfield1OrdType());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0);
    }

    /**
     * Gets whether {@link #timeInForce()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTimeInForce() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderAcknowledgmentReturnBitfield1() && orderAcknowledgmentReturnBitfield1OrderAcknowledgmentReturnBitfield1TimeInForce());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0);
    }

    /**
     * Gets whether {@link #minQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMinQty() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderAcknowledgmentReturnBitfield1() && orderAcknowledgmentReturnBitfield1OrderAcknowledgmentReturnBitfield1MinQty());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0);
    }

    /**
     * Gets whether {@link #symbolLong()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSymbolLong() {
        return (numberOfReturnBitfields() >= 2L) && (hasOrderAcknowledgmentReturnBitfield2() && orderAcknowledgmentReturnBitfield2OrderAcknowledgmentReturnBitfield2Symbol());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0);
    }

    /**
     * Gets whether {@link #capacity()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCapacity() {
        return (numberOfReturnBitfields() >= 2L) && (hasOrderAcknowledgmentReturnBitfield2() && orderAcknowledgmentReturnBitfield2OrderAcknowledgmentReturnBitfield2Capacity());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0);
    }

    /**
     * Gets whether {@link #account()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAccount() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderAcknowledgmentReturnBitfield3() && orderAcknowledgmentReturnBitfield3OrderAcknowledgmentReturnBitfield3Account());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0);
    }

    /**
     * Gets whether {@link #clearingFirm()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClearingFirm() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderAcknowledgmentReturnBitfield3() && orderAcknowledgmentReturnBitfield3OrderAcknowledgmentReturnBitfield3ClearingFirm());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0);
    }

    /**
     * Gets whether {@link #clearingAccount()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClearingAccount() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderAcknowledgmentReturnBitfield3() && orderAcknowledgmentReturnBitfield3OrderAcknowledgmentReturnBitfield3ClearingAccount());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0);
    }

    /**
     * Gets whether {@link #displayIndicator()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasDisplayIndicator() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderAcknowledgmentReturnBitfield3() && orderAcknowledgmentReturnBitfield3OrderAcknowledgmentReturnBitfield3DisplayIndicator());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0);
    }

    /**
     * Gets whether {@link #maxFloor()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMaxFloor() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderAcknowledgmentReturnBitfield3() && orderAcknowledgmentReturnBitfield3OrderAcknowledgmentReturnBitfield3MaxFloor());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderQtyLong()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderQtyLong() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderAcknowledgmentReturnBitfield3() && orderAcknowledgmentReturnBitfield3OrderAcknowledgmentReturnBitfield3OrderQty());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0);
    }

    /**
     * Gets whether {@link #preventMatch()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPreventMatch() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderAcknowledgmentReturnBitfield3() && orderAcknowledgmentReturnBitfield3OrderAcknowledgmentReturnBitfield3PreventMatch());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0);
    }

    /**
     * Gets whether {@link #maturityDate()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMaturityDate() {
        return (numberOfReturnBitfields() >= 4L) && (hasOrderAcknowledgmentReturnBitfield4() && orderAcknowledgmentReturnBitfield4OrderAcknowledgmentReturnBitfield4MaturityDate());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0);
    }

    /**
     * Gets whether {@link #strikePrice()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasStrikePrice() {
        return (numberOfReturnBitfields() >= 4L) && (hasOrderAcknowledgmentReturnBitfield4() && orderAcknowledgmentReturnBitfield4OrderAcknowledgmentReturnBitfield4StrikePrice());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0);
    }

    /**
     * Gets whether {@link #putOrCall()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPutOrCall() {
        return (numberOfReturnBitfields() >= 4L) && (hasOrderAcknowledgmentReturnBitfield4() && orderAcknowledgmentReturnBitfield4OrderAcknowledgmentReturnBitfield4PutOrCall());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0);
    }

    /**
     * Gets whether {@link #openClose()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOpenClose() {
        return (numberOfReturnBitfields() >= 4L) && (hasOrderAcknowledgmentReturnBitfield4() && orderAcknowledgmentReturnBitfield4OrderAcknowledgmentReturnBitfield4OpenClose());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0);
    }

    /**
     * Gets whether {@link #correctedSize()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCorrectedSize() {
        return (numberOfReturnBitfields() >= 4L) && (hasOrderAcknowledgmentReturnBitfield4() && orderAcknowledgmentReturnBitfield4OrderAcknowledgmentReturnBitfield4CorrectedSize());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0);
    }

    /**
     * Gets whether {@link #origClOrdId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrigClOrdId() {
        return (numberOfReturnBitfields() >= 5L) && (hasOrderAcknowledgmentReturnBitfield5() && orderAcknowledgmentReturnBitfield5OrderAcknowledgmentReturnBitfield5OrigClOrdId());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0);
    }

    /**
     * Gets whether {@link #leavesQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLeavesQty() {
        return (numberOfReturnBitfields() >= 5L) && (hasOrderAcknowledgmentReturnBitfield5() && orderAcknowledgmentReturnBitfield5OrderAcknowledgmentReturnBitfield5LeavesQty());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0);
    }

    /**
     * Gets whether {@link #lastShares()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLastShares() {
        return (numberOfReturnBitfields() >= 5L) && (hasOrderAcknowledgmentReturnBitfield5() && orderAcknowledgmentReturnBitfield5OrderAcknowledgmentReturnBitfield5LastShares());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0);
    }

    /**
     * Gets whether {@link #lastPx()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLastPx() {
        return (numberOfReturnBitfields() >= 5L) && (hasOrderAcknowledgmentReturnBitfield5() && orderAcknowledgmentReturnBitfield5OrderAcknowledgmentReturnBitfield5LastPx());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0);
    }

    /**
     * Gets whether {@link #displayPrice()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasDisplayPrice() {
        return (numberOfReturnBitfields() >= 5L) && (hasOrderAcknowledgmentReturnBitfield5() && orderAcknowledgmentReturnBitfield5OrderAcknowledgmentReturnBitfield5DisplayPrice());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0);
    }

    /**
     * Gets whether {@link #workingPrice()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasWorkingPrice() {
        return (numberOfReturnBitfields() >= 5L) && (hasOrderAcknowledgmentReturnBitfield5() && orderAcknowledgmentReturnBitfield5OrderAcknowledgmentReturnBitfield5WorkingPrice());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0);
    }

    /**
     * Gets whether {@link #baseLiquidityIndicator()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasBaseLiquidityIndicator() {
        return (numberOfReturnBitfields() >= 5L) && (hasOrderAcknowledgmentReturnBitfield5() && orderAcknowledgmentReturnBitfield5OrderAcknowledgmentReturnBitfield5BaseLiquidityIndicator());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0);
    }

    /**
     * Gets whether {@link #expireTime()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasExpireTime() {
        return (numberOfReturnBitfields() >= 5L) && (hasOrderAcknowledgmentReturnBitfield5() && orderAcknowledgmentReturnBitfield5OrderAcknowledgmentReturnBitfield5ExpireTime());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0);
    }

    /**
     * Gets whether {@link #secondaryOrderId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSecondaryOrderId() {
        return (numberOfReturnBitfields() >= 6L) && (hasOrderAcknowledgmentReturnBitfield6() && orderAcknowledgmentReturnBitfield6OrderAcknowledgmentReturnBitfield6SecondaryOrderId());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0);
    }

    /**
     * Gets whether {@link #contraCapacity()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasContraCapacity() {
        return (numberOfReturnBitfields() >= 6L) && (hasOrderAcknowledgmentReturnBitfield6() && orderAcknowledgmentReturnBitfield6OrderAcknowledgmentReturnBitfield6ContraCapacity());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0);
    }

    /**
     * Gets whether {@link #attributedQuote()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAttributedQuote() {
        return (numberOfReturnBitfields() >= 6L) && (hasOrderAcknowledgmentReturnBitfield6() && orderAcknowledgmentReturnBitfield6OrderAcknowledgmentReturnBitfield6AttributedQuote());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0);
    }

    /**
     * Gets whether {@link #subLiquidityIndicator()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSubLiquidityIndicator() {
        return (numberOfReturnBitfields() >= 7L) && (hasOrderAcknowledgmentReturnBitfield7() && orderAcknowledgmentReturnBitfield7OrderAcknowledgmentReturnBitfield7SubLiquidityIndicator());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0);
    }

    /**
     * Gets whether {@link #echoText()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasEchoText() {
        return (numberOfReturnBitfields() >= 8L) && (hasOrderAcknowledgmentReturnBitfield8() && orderAcknowledgmentReturnBitfield8OrderAcknowledgmentReturnBitfield8EchoText());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasSubLiquidityIndicator() ? 1 : 0);
    }

    /**
     * Gets whether {@link #stopPx()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasStopPx() {
        return (numberOfReturnBitfields() >= 8L) && (hasOrderAcknowledgmentReturnBitfield8() && orderAcknowledgmentReturnBitfield8OrderAcknowledgmentReturnBitfield8StopPx());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasSubLiquidityIndicator() ? 1 : 0) + (hasEchoText() ? 64 : 0);
    }

    /**
     * Gets whether {@link #routingInst()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasRoutingInst() {
        return (numberOfReturnBitfields() >= 8L) && (hasOrderAcknowledgmentReturnBitfield8() && orderAcknowledgmentReturnBitfield8OrderAcknowledgmentReturnBitfield8RoutingInst());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasSubLiquidityIndicator() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0);
    }

    /**
     * Gets whether {@link #routStrategy()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasRoutStrategy() {
        return (numberOfReturnBitfields() >= 8L) && (hasOrderAcknowledgmentReturnBitfield8() && orderAcknowledgmentReturnBitfield8OrderAcknowledgmentReturnBitfield8RoutStrategy());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasSubLiquidityIndicator() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0);
    }

    /**
     * Gets whether {@link #routeDeliveryMethod()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasRouteDeliveryMethod() {
        return (numberOfReturnBitfields() >= 8L) && (hasOrderAcknowledgmentReturnBitfield8() && orderAcknowledgmentReturnBitfield8OrderAcknowledgmentReturnBitfield8RouteDeliveryMethod());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasSubLiquidityIndicator() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0);
    }

    /**
     * Gets whether {@link #exDestination()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasExDestination() {
        return (numberOfReturnBitfields() >= 8L) && (hasOrderAcknowledgmentReturnBitfield8() && orderAcknowledgmentReturnBitfield8OrderAcknowledgmentReturnBitfield8ExDestination());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasSubLiquidityIndicator() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0);
    }

    /**
     * Gets whether {@link #marketingFeeCode()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMarketingFeeCode() {
        return (numberOfReturnBitfields() >= 9L) && (hasOrderAcknowledgmentReturnBitfield9() && orderAcknowledgmentReturnBitfield9OrderAcknowledgmentReturnBitfield9MarketingFeeCode());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasSubLiquidityIndicator() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0);
    }

    /**
     * Gets whether {@link #targetPartyId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTargetPartyId() {
        return (numberOfReturnBitfields() >= 9L) && (hasOrderAcknowledgmentReturnBitfield9() && orderAcknowledgmentReturnBitfield9OrderAcknowledgmentReturnBitfield9TargetPartyId());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasSubLiquidityIndicator() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0);
    }

    /**
     * Gets whether {@link #auctionId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAuctionId() {
        return (numberOfReturnBitfields() >= 9L) && (hasOrderAcknowledgmentReturnBitfield9() && orderAcknowledgmentReturnBitfield9OrderAcknowledgmentReturnBitfield9AuctionId());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasSubLiquidityIndicator() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0);
    }

    /**
     * Gets whether {@link #cmtaNumber()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCmtaNumber() {
        return (numberOfReturnBitfields() >= 9L) && (hasOrderAcknowledgmentReturnBitfield9() && orderAcknowledgmentReturnBitfield9OrderAcknowledgmentReturnBitfield9CmtaNumber());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasSubLiquidityIndicator() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0);
    }

    /**
     * Gets whether {@link #crossId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCrossId() {
        return (numberOfReturnBitfields() >= 10L) && (hasOrderAcknowledgmentReturnBitfield10() && orderAcknowledgmentReturnBitfield10OrderAcknowledgmentReturnBitfield10CrossId());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasSubLiquidityIndicator() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0);
    }

    /**
     * Gets whether {@link #allocQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAllocQty() {
        return (numberOfReturnBitfields() >= 10L) && (hasOrderAcknowledgmentReturnBitfield10() && orderAcknowledgmentReturnBitfield10OrderAcknowledgmentReturnBitfield10AllocQty());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasSubLiquidityIndicator() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0);
    }

    /**
     * Gets whether {@link #giveUpFirmId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasGiveUpFirmId() {
        return (numberOfReturnBitfields() >= 10L) && (hasOrderAcknowledgmentReturnBitfield10() && orderAcknowledgmentReturnBitfield10OrderAcknowledgmentReturnBitfield10GiveUpFirmId());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasSubLiquidityIndicator() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0);
    }

    /**
     * Gets whether {@link #routingFirmId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasRoutingFirmId() {
        return (numberOfReturnBitfields() >= 10L) && (hasOrderAcknowledgmentReturnBitfield10() && orderAcknowledgmentReturnBitfield10OrderAcknowledgmentReturnBitfield10RoutingFirmId());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasSubLiquidityIndicator() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0);
    }

    /**
     * Gets whether {@link #crossExclusionIndicator()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCrossExclusionIndicator() {
        return (numberOfReturnBitfields() >= 10L) && (hasOrderAcknowledgmentReturnBitfield10() && orderAcknowledgmentReturnBitfield10OrderAcknowledgmentReturnBitfield10CrossExclusionIndicator());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasSubLiquidityIndicator() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0);
    }

    /**
     * Gets whether {@link #clearingOptionalData()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClearingOptionalData() {
        return (numberOfReturnBitfields() >= 12L) && (hasOrderAcknowledgmentReturnBitfield12() && orderAcknowledgmentReturnBitfield12OrderAcknowledgmentReturnBitfield12ClearingOptionalData());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasSubLiquidityIndicator() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0);
    }

    /**
     * Gets whether {@link #drillThruProtection()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasDrillThruProtection() {
        return (numberOfReturnBitfields() >= 13L) && (hasOrderAcknowledgmentReturnBitfield13() && orderAcknowledgmentReturnBitfield13OrderAcknowledgmentReturnBitfield13DrillThruProtection());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasSubLiquidityIndicator() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasClearingOptionalData() ? 16 : 0);
    }

    /**
     * Gets whether {@link #equityPartyId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasEquityPartyId() {
        return (numberOfReturnBitfields() >= 15L) && (hasOrderAcknowledgmentReturnBitfield15() && orderAcknowledgmentReturnBitfield15OrderAcknowledgmentReturnBitfield15EquityPartyId());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasSubLiquidityIndicator() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasDrillThruProtection() ? 8 : 0);
    }

    /**
     * Gets whether {@link #clientIdAttr()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClientIdAttr() {
        return (numberOfReturnBitfields() >= 15L) && (hasOrderAcknowledgmentReturnBitfield15() && orderAcknowledgmentReturnBitfield15OrderAcknowledgmentReturnBitfield15ClientIdAttr());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasSubLiquidityIndicator() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasDrillThruProtection() ? 8 : 0) + (hasEquityPartyId() ? 4 : 0);
    }

    /**
     * Gets whether {@link #frequentTraderId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasFrequentTraderId() {
        return (numberOfReturnBitfields() >= 16L) && (hasOrderAcknowledgmentReturnBitfield16() && orderAcknowledgmentReturnBitfield16OrderAcknowledgmentReturnBitfield16FrequentTraderId());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasSubLiquidityIndicator() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasDrillThruProtection() ? 8 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClientIdAttr() ? 4 : 0);
    }

    /**
     * Gets whether {@link #sessionEligibility()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSessionEligibility() {
        return (numberOfReturnBitfields() >= 16L) && (hasOrderAcknowledgmentReturnBitfield16() && orderAcknowledgmentReturnBitfield16OrderAcknowledgmentReturnBitfield16SessionEligibility());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasSubLiquidityIndicator() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasDrillThruProtection() ? 8 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0);
    }

    /**
     * Gets whether {@link #comboOrder()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasComboOrder() {
        return (numberOfReturnBitfields() >= 16L) && (hasOrderAcknowledgmentReturnBitfield16() && orderAcknowledgmentReturnBitfield16OrderAcknowledgmentReturnBitfield16ComboOrder());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasSubLiquidityIndicator() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasDrillThruProtection() ? 8 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasSessionEligibility() ? 1 : 0);
    }

    /**
     * Gets whether {@link #compression()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCompression() {
        return (numberOfReturnBitfields() >= 16L) && (hasOrderAcknowledgmentReturnBitfield16() && orderAcknowledgmentReturnBitfield16OrderAcknowledgmentReturnBitfield16Compression());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasSubLiquidityIndicator() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasDrillThruProtection() ? 8 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasComboOrder() ? 1 : 0);
    }

    /**
     * Gets whether {@link #floorDestination()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasFloorDestination() {
        return (numberOfReturnBitfields() >= 16L) && (hasOrderAcknowledgmentReturnBitfield16() && orderAcknowledgmentReturnBitfield16OrderAcknowledgmentReturnBitfield16FloorDestination());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasSubLiquidityIndicator() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasDrillThruProtection() ? 8 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0);
    }

    /**
     * Gets whether {@link #floorRoutingInst()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasFloorRoutingInst() {
        return (numberOfReturnBitfields() >= 16L) && (hasOrderAcknowledgmentReturnBitfield16() && orderAcknowledgmentReturnBitfield16OrderAcknowledgmentReturnBitfield16FloorRoutingInst());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasSubLiquidityIndicator() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasDrillThruProtection() ? 8 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0) + (hasFloorDestination() ? 4 : 0);
    }

    /**
     * Gets whether {@link #multiClassSprd()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMultiClassSprd() {
        return (numberOfReturnBitfields() >= 16L) && (hasOrderAcknowledgmentReturnBitfield16() && orderAcknowledgmentReturnBitfield16OrderAcknowledgmentReturnBitfield16MultiClassSprd());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasSubLiquidityIndicator() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasDrillThruProtection() ? 8 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0) + (hasFloorDestination() ? 4 : 0) + (hasFloorRoutingInst() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderOrigin()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderOrigin() {
        return (numberOfReturnBitfields() >= 16L) && (hasOrderAcknowledgmentReturnBitfield16() && orderAcknowledgmentReturnBitfield16OrderAcknowledgmentReturnBitfield16OrderOrigin());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasSubLiquidityIndicator() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasDrillThruProtection() ? 8 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0) + (hasFloorDestination() ? 4 : 0) + (hasFloorRoutingInst() ? 1 : 0) + (hasMultiClassSprd() ? 1 : 0);
    }

    /**
     * Gets whether {@link #priceType()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPriceType() {
        return (numberOfReturnBitfields() >= 17L) && (hasOrderAcknowledgmentReturnBitfield17() && orderAcknowledgmentReturnBitfield17OrderAcknowledgmentReturnBitfield17PriceType());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasSubLiquidityIndicator() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasDrillThruProtection() ? 8 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0) + (hasFloorDestination() ? 4 : 0) + (hasFloorRoutingInst() ? 1 : 0) + (hasMultiClassSprd() ? 1 : 0) + (hasOrderOrigin() ? 3 : 0);
    }

    /**
     * Gets whether {@link #strategyId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasStrategyId() {
        return (numberOfReturnBitfields() >= 17L) && (hasOrderAcknowledgmentReturnBitfield17() && orderAcknowledgmentReturnBitfield17OrderAcknowledgmentReturnBitfield17StrategyId());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasSubLiquidityIndicator() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasDrillThruProtection() ? 8 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0) + (hasFloorDestination() ? 4 : 0) + (hasFloorRoutingInst() ? 1 : 0) + (hasMultiClassSprd() ? 1 : 0) + (hasOrderOrigin() ? 3 : 0) + (hasPriceType() ? 1 : 0);
    }

    /**
     * Gets whether {@link #crossInitiator()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCrossInitiator() {
        return (numberOfReturnBitfields() >= 18L) && (hasOrderAcknowledgmentReturnBitfield18() && orderAcknowledgmentReturnBitfield18OrderAcknowledgmentReturnBitfield18CrossInitiator());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasSubLiquidityIndicator() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasDrillThruProtection() ? 8 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0) + (hasFloorDestination() ? 4 : 0) + (hasFloorRoutingInst() ? 1 : 0) + (hasMultiClassSprd() ? 1 : 0) + (hasOrderOrigin() ? 3 : 0) + (hasPriceType() ? 1 : 0) + (hasStrategyId() ? 1 : 0);
    }

    /**
     * Gets whether {@link #held()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasHeld() {
        return (numberOfReturnBitfields() >= 18L) && (hasOrderAcknowledgmentReturnBitfield18() && orderAcknowledgmentReturnBitfield18OrderAcknowledgmentReturnBitfield18Held());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasSubLiquidityIndicator() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasDrillThruProtection() ? 8 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0) + (hasFloorDestination() ? 4 : 0) + (hasFloorRoutingInst() ? 1 : 0) + (hasMultiClassSprd() ? 1 : 0) + (hasOrderOrigin() ? 3 : 0) + (hasPriceType() ? 1 : 0) + (hasStrategyId() ? 1 : 0) + (hasCrossInitiator() ? 4 : 0);
    }

    /**
     * Gets whether {@link #crossOnBehalfOfId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCrossOnBehalfOfId() {
        return (numberOfReturnBitfields() >= 19L) && (hasOrderAcknowledgmentReturnBitfield19() && orderAcknowledgmentReturnBitfield19OrderAcknowledgmentReturnBitfield19CrossOnBehalfOfId());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasSubLiquidityIndicator() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasDrillThruProtection() ? 8 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0) + (hasFloorDestination() ? 4 : 0) + (hasFloorRoutingInst() ? 1 : 0) + (hasMultiClassSprd() ? 1 : 0) + (hasOrderOrigin() ? 3 : 0) + (hasPriceType() ? 1 : 0) + (hasStrategyId() ? 1 : 0) + (hasCrossInitiator() ? 4 : 0) + (hasHeld() ? 1 : 0);
    }

    /**
     * Gets whether {@link #stopPxType()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasStopPxType() {
        return (numberOfReturnBitfields() >= 19L) && (hasOrderAcknowledgmentReturnBitfield19() && orderAcknowledgmentReturnBitfield19OrderAcknowledgmentReturnBitfield19StopPxType());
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
        return 39 + (hasOrderAcknowledgmentReturnBitfield1() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield2() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield3() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield4() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield5() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield6() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield7() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield8() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield9() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield10() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield11() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield12() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield13() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield14() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield15() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield16() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield17() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield18() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield19() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield20() ? 1 : 0) + (hasOrderAcknowledgmentReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasCapacity() ? 1 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasMaturityDate() ? 4 : 0) + (hasStrikePrice() ? 8 : 0) + (hasPutOrCall() ? 1 : 0) + (hasOpenClose() ? 1 : 0) + (hasCorrectedSize() ? 4 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasSubLiquidityIndicator() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasClearingOptionalData() ? 16 : 0) + (hasDrillThruProtection() ? 8 : 0) + (hasEquityPartyId() ? 4 : 0) + (hasClientIdAttr() ? 4 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasSessionEligibility() ? 1 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0) + (hasFloorDestination() ? 4 : 0) + (hasFloorRoutingInst() ? 1 : 0) + (hasMultiClassSprd() ? 1 : 0) + (hasOrderOrigin() ? 3 : 0) + (hasPriceType() ? 1 : 0) + (hasStrategyId() ? 1 : 0) + (hasCrossInitiator() ? 4 : 0) + (hasHeld() ? 1 : 0) + (hasCrossOnBehalfOfId() ? 4 : 0);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactionTime=").append(transactionTime());
        builder.append(", clOrdId=").append(clOrdId());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", numberOfReturnBitf=").append(numberOfReturnBitf());
        builder.append(", numberOfReturnBitfields=").append(numberOfReturnBitfields());
        if (hasOrderAcknowledgmentReturnBitfield1()) {
            builder.append(", orderAcknowledgmentReturnBitfield1=").append(orderAcknowledgmentReturnBitfield1());
        }
        if (hasOrderAcknowledgmentReturnBitfield2()) {
            builder.append(", orderAcknowledgmentReturnBitfield2=").append(orderAcknowledgmentReturnBitfield2());
        }
        if (hasOrderAcknowledgmentReturnBitfield3()) {
            builder.append(", orderAcknowledgmentReturnBitfield3=").append(orderAcknowledgmentReturnBitfield3());
        }
        if (hasOrderAcknowledgmentReturnBitfield4()) {
            builder.append(", orderAcknowledgmentReturnBitfield4=").append(orderAcknowledgmentReturnBitfield4());
        }
        if (hasOrderAcknowledgmentReturnBitfield5()) {
            builder.append(", orderAcknowledgmentReturnBitfield5=").append(orderAcknowledgmentReturnBitfield5());
        }
        if (hasOrderAcknowledgmentReturnBitfield6()) {
            builder.append(", orderAcknowledgmentReturnBitfield6=").append(orderAcknowledgmentReturnBitfield6());
        }
        if (hasOrderAcknowledgmentReturnBitfield7()) {
            builder.append(", orderAcknowledgmentReturnBitfield7=").append(orderAcknowledgmentReturnBitfield7());
        }
        if (hasOrderAcknowledgmentReturnBitfield8()) {
            builder.append(", orderAcknowledgmentReturnBitfield8=").append(orderAcknowledgmentReturnBitfield8());
        }
        if (hasOrderAcknowledgmentReturnBitfield9()) {
            builder.append(", orderAcknowledgmentReturnBitfield9=").append(orderAcknowledgmentReturnBitfield9());
        }
        if (hasOrderAcknowledgmentReturnBitfield10()) {
            builder.append(", orderAcknowledgmentReturnBitfield10=").append(orderAcknowledgmentReturnBitfield10());
        }
        if (hasOrderAcknowledgmentReturnBitfield11()) {
            builder.append(", orderAcknowledgmentReturnBitfield11=").append(orderAcknowledgmentReturnBitfield11());
        }
        if (hasOrderAcknowledgmentReturnBitfield12()) {
            builder.append(", orderAcknowledgmentReturnBitfield12=").append(orderAcknowledgmentReturnBitfield12());
        }
        if (hasOrderAcknowledgmentReturnBitfield13()) {
            builder.append(", orderAcknowledgmentReturnBitfield13=").append(orderAcknowledgmentReturnBitfield13());
        }
        if (hasOrderAcknowledgmentReturnBitfield14()) {
            builder.append(", orderAcknowledgmentReturnBitfield14=").append(orderAcknowledgmentReturnBitfield14());
        }
        if (hasOrderAcknowledgmentReturnBitfield15()) {
            builder.append(", orderAcknowledgmentReturnBitfield15=").append(orderAcknowledgmentReturnBitfield15());
        }
        if (hasOrderAcknowledgmentReturnBitfield16()) {
            builder.append(", orderAcknowledgmentReturnBitfield16=").append(orderAcknowledgmentReturnBitfield16());
        }
        if (hasOrderAcknowledgmentReturnBitfield17()) {
            builder.append(", orderAcknowledgmentReturnBitfield17=").append(orderAcknowledgmentReturnBitfield17());
        }
        if (hasOrderAcknowledgmentReturnBitfield18()) {
            builder.append(", orderAcknowledgmentReturnBitfield18=").append(orderAcknowledgmentReturnBitfield18());
        }
        if (hasOrderAcknowledgmentReturnBitfield19()) {
            builder.append(", orderAcknowledgmentReturnBitfield19=").append(orderAcknowledgmentReturnBitfield19());
        }
        if (hasOrderAcknowledgmentReturnBitfield20()) {
            builder.append(", orderAcknowledgmentReturnBitfield20=").append(orderAcknowledgmentReturnBitfield20());
        }
        if (hasOrderAcknowledgmentReturnBitfield21()) {
            builder.append(", orderAcknowledgmentReturnBitfield21=").append(orderAcknowledgmentReturnBitfield21());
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
        if (hasSubLiquidityIndicator()) {
            SubLiquidityIndicator subLiquidityIndicator = subLiquidityIndicator();
            if (subLiquidityIndicator == null) {
                builder.append(", subLiquidityIndicator=").append(subLiquidityIndicatorRaw());
            }
            else {
                builder.append(", subLiquidityIndicator=").append(subLiquidityIndicator.name());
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
        if (hasDrillThruProtection()) {
            builder.append(", drillThruProtection=").append(drillThruProtection());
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
