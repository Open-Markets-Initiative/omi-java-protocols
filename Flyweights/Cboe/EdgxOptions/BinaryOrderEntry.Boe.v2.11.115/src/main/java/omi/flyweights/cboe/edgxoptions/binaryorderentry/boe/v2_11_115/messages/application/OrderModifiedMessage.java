package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.messages.application;

import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.AttributedQuote;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.BaseLiquidityIndicator;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.ComboOrder;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.Compression;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.CrossExclusionIndicator;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.DisplayIndicator;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.ExDestination;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.ExecInst;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.FloorRoutingInst;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.Held;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.MultiClassSprd;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.OrdType;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.PriceType;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.Side;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.StrategyId;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums.TimeInForce;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.types.Codec;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.types.Flyweight;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.types.Message;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.types.TextView;

/**
 * Represents the OrderModifiedMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Order Modified Message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderModifiedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Modified Message";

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
     * Where {@link #orderModifiedReturnBitfield1()} starts, from the message's start.
     */
    public static final int ORDER_MODIFIED_RETURN_BITFIELD_1_OFFSET = 38;

    /**
     * The decimal places of {@link #priceLong()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_LONG_DECIMALS = 4;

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

    private final TextView frequentTraderIdView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView floorDestinationView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView orderOriginView = new TextView(3, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderModifiedMessage() {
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
        if (hasOrderModifiedReturnBitfield1()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderModifiedReturnBitfield2()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderModifiedReturnBitfield3()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderModifiedReturnBitfield4()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderModifiedReturnBitfield5()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderModifiedReturnBitfield6()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderModifiedReturnBitfield7()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderModifiedReturnBitfield8()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderModifiedReturnBitfield9()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderModifiedReturnBitfield10()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderModifiedReturnBitfield11()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderModifiedReturnBitfield12()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderModifiedReturnBitfield13()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderModifiedReturnBitfield14()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderModifiedReturnBitfield15()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderModifiedReturnBitfield16()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderModifiedReturnBitfield17()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderModifiedReturnBitfield18()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderModifiedReturnBitfield19()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderModifiedReturnBitfield20()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderModifiedReturnBitfield21()) {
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
        if (hasHeld()) {
            length += 1;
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
     * Number of bitfields that follow; the fields they gate are appended.
     *
     * @return the value
     */
    public short numberOfReturnBitfields() {
        return (short) (buffer.getByte(offset + NUMBER_OF_RETURN_BITFIELDS_OFFSET) & 0xFF);
    }

    /**
     * Gets whether {@link #orderModifiedReturnBitfield1()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderModifiedReturnBitfield1() {
        return numberOfReturnBitfields() >= 1L;
    }

    /**
     * BitSet OrderModified byte 1.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderModifiedReturnBitfield1()} says it is not on the wire
     */
    public byte orderModifiedReturnBitfield1() {
        if (!hasOrderModifiedReturnBitfield1()) {
            throw new IllegalStateException("Order Modified Return Bitfield 1 is not on the wire");
        }
        return buffer.getByte(offset + ORDER_MODIFIED_RETURN_BITFIELD_1_OFFSET);
    }

    /**
     * Order Modified Return Bitfield 1 Side
     *
     * @return bit 0 of {@link #orderModifiedReturnBitfield1()}
     */
    public boolean orderModifiedReturnBitfield1OrderModifiedReturnBitfield1Side() {
        return (orderModifiedReturnBitfield1() & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 1 Peg Difference
     *
     * @return bit 1 of {@link #orderModifiedReturnBitfield1()}
     */
    public boolean orderModifiedReturnBitfield1OrderModifiedReturnBitfield1PegDifference() {
        return ((orderModifiedReturnBitfield1() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 1 Price
     *
     * @return bit 2 of {@link #orderModifiedReturnBitfield1()}
     */
    public boolean orderModifiedReturnBitfield1OrderModifiedReturnBitfield1Price() {
        return ((orderModifiedReturnBitfield1() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 1 Exec Inst
     *
     * @return bit 3 of {@link #orderModifiedReturnBitfield1()}
     */
    public boolean orderModifiedReturnBitfield1OrderModifiedReturnBitfield1ExecInst() {
        return ((orderModifiedReturnBitfield1() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 1 Ord Type
     *
     * @return bit 4 of {@link #orderModifiedReturnBitfield1()}
     */
    public boolean orderModifiedReturnBitfield1OrderModifiedReturnBitfield1OrdType() {
        return ((orderModifiedReturnBitfield1() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 1 Time In Force
     *
     * @return bit 5 of {@link #orderModifiedReturnBitfield1()}
     */
    public boolean orderModifiedReturnBitfield1OrderModifiedReturnBitfield1TimeInForce() {
        return ((orderModifiedReturnBitfield1() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 1 Min Qty
     *
     * @return bit 6 of {@link #orderModifiedReturnBitfield1()}
     */
    public boolean orderModifiedReturnBitfield1OrderModifiedReturnBitfield1MinQty() {
        return ((orderModifiedReturnBitfield1() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 1 Reserved
     *
     * @return bit 7 of {@link #orderModifiedReturnBitfield1()}
     */
    public boolean orderModifiedReturnBitfield1OrderModifiedReturnBitfield1Reserved() {
        return ((orderModifiedReturnBitfield1() >>> 7) & 1L) != 0L;
    }

    /**
     * Gets whether {@link #orderModifiedReturnBitfield2()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderModifiedReturnBitfield2() {
        return numberOfReturnBitfields() >= 2L;
    }

    /**
     * BitSet OrderModified byte 2.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderModifiedReturnBitfield2()} says it is not on the wire
     */
    public byte orderModifiedReturnBitfield2() {
        if (!hasOrderModifiedReturnBitfield2()) {
            throw new IllegalStateException("Order Modified Return Bitfield 2 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderModifiedReturnBitfield2());
    }

    /**
     * Order Modified Return Bitfield 2 Symbol
     *
     * @return bit 0 of {@link #orderModifiedReturnBitfield2()}
     */
    public boolean orderModifiedReturnBitfield2OrderModifiedReturnBitfield2Symbol() {
        return (orderModifiedReturnBitfield2() & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 2 Symbol Sfx
     *
     * @return bit 1 of {@link #orderModifiedReturnBitfield2()}
     */
    public boolean orderModifiedReturnBitfield2OrderModifiedReturnBitfield2SymbolSfx() {
        return ((orderModifiedReturnBitfield2() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 2 Currency
     *
     * @return bit 2 of {@link #orderModifiedReturnBitfield2()}
     */
    public boolean orderModifiedReturnBitfield2OrderModifiedReturnBitfield2Currency() {
        return ((orderModifiedReturnBitfield2() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 2 Id Source
     *
     * @return bit 3 of {@link #orderModifiedReturnBitfield2()}
     */
    public boolean orderModifiedReturnBitfield2OrderModifiedReturnBitfield2IdSource() {
        return ((orderModifiedReturnBitfield2() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 2 Security Id
     *
     * @return bit 4 of {@link #orderModifiedReturnBitfield2()}
     */
    public boolean orderModifiedReturnBitfield2OrderModifiedReturnBitfield2SecurityId() {
        return ((orderModifiedReturnBitfield2() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 2 Security Exchange
     *
     * @return bit 5 of {@link #orderModifiedReturnBitfield2()}
     */
    public boolean orderModifiedReturnBitfield2OrderModifiedReturnBitfield2SecurityExchange() {
        return ((orderModifiedReturnBitfield2() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 2 Capacity
     *
     * @return bit 6 of {@link #orderModifiedReturnBitfield2()}
     */
    public boolean orderModifiedReturnBitfield2OrderModifiedReturnBitfield2Capacity() {
        return ((orderModifiedReturnBitfield2() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 2 Contra Trader
     *
     * @return bit 7 of {@link #orderModifiedReturnBitfield2()}
     */
    public boolean orderModifiedReturnBitfield2OrderModifiedReturnBitfield2ContraTrader() {
        return ((orderModifiedReturnBitfield2() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderModifiedReturnBitfield2() {
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderModifiedReturnBitfield3()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderModifiedReturnBitfield3() {
        return numberOfReturnBitfields() >= 3L;
    }

    /**
     * BitSet OrderModified byte 3.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderModifiedReturnBitfield3()} says it is not on the wire
     */
    public byte orderModifiedReturnBitfield3() {
        if (!hasOrderModifiedReturnBitfield3()) {
            throw new IllegalStateException("Order Modified Return Bitfield 3 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderModifiedReturnBitfield3());
    }

    /**
     * Order Modified Return Bitfield 3 Account
     *
     * @return bit 0 of {@link #orderModifiedReturnBitfield3()}
     */
    public boolean orderModifiedReturnBitfield3OrderModifiedReturnBitfield3Account() {
        return (orderModifiedReturnBitfield3() & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 3 Clearing Firm
     *
     * @return bit 1 of {@link #orderModifiedReturnBitfield3()}
     */
    public boolean orderModifiedReturnBitfield3OrderModifiedReturnBitfield3ClearingFirm() {
        return ((orderModifiedReturnBitfield3() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 3 Clearing Account
     *
     * @return bit 2 of {@link #orderModifiedReturnBitfield3()}
     */
    public boolean orderModifiedReturnBitfield3OrderModifiedReturnBitfield3ClearingAccount() {
        return ((orderModifiedReturnBitfield3() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 3 Display Indicator
     *
     * @return bit 3 of {@link #orderModifiedReturnBitfield3()}
     */
    public boolean orderModifiedReturnBitfield3OrderModifiedReturnBitfield3DisplayIndicator() {
        return ((orderModifiedReturnBitfield3() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 3 Max Floor
     *
     * @return bit 4 of {@link #orderModifiedReturnBitfield3()}
     */
    public boolean orderModifiedReturnBitfield3OrderModifiedReturnBitfield3MaxFloor() {
        return ((orderModifiedReturnBitfield3() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 3 Discretion Amount
     *
     * @return bit 5 of {@link #orderModifiedReturnBitfield3()}
     */
    public boolean orderModifiedReturnBitfield3OrderModifiedReturnBitfield3DiscretionAmount() {
        return ((orderModifiedReturnBitfield3() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 3 Order Qty
     *
     * @return bit 6 of {@link #orderModifiedReturnBitfield3()}
     */
    public boolean orderModifiedReturnBitfield3OrderModifiedReturnBitfield3OrderQty() {
        return ((orderModifiedReturnBitfield3() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 3 Prevent Match
     *
     * @return bit 7 of {@link #orderModifiedReturnBitfield3()}
     */
    public boolean orderModifiedReturnBitfield3OrderModifiedReturnBitfield3PreventMatch() {
        return ((orderModifiedReturnBitfield3() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderModifiedReturnBitfield3() {
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderModifiedReturnBitfield4()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderModifiedReturnBitfield4() {
        return numberOfReturnBitfields() >= 4L;
    }

    /**
     * BitSet OrderModified byte 4.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderModifiedReturnBitfield4()} says it is not on the wire
     */
    public byte orderModifiedReturnBitfield4() {
        if (!hasOrderModifiedReturnBitfield4()) {
            throw new IllegalStateException("Order Modified Return Bitfield 4 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderModifiedReturnBitfield4());
    }

    /**
     * Order Modified Return Bitfield 4 Maturity Date
     *
     * @return bit 0 of {@link #orderModifiedReturnBitfield4()}
     */
    public boolean orderModifiedReturnBitfield4OrderModifiedReturnBitfield4MaturityDate() {
        return (orderModifiedReturnBitfield4() & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 4 Strike Price
     *
     * @return bit 1 of {@link #orderModifiedReturnBitfield4()}
     */
    public boolean orderModifiedReturnBitfield4OrderModifiedReturnBitfield4StrikePrice() {
        return ((orderModifiedReturnBitfield4() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 4 Put Or Call
     *
     * @return bit 2 of {@link #orderModifiedReturnBitfield4()}
     */
    public boolean orderModifiedReturnBitfield4OrderModifiedReturnBitfield4PutOrCall() {
        return ((orderModifiedReturnBitfield4() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 4 Open Close
     *
     * @return bit 3 of {@link #orderModifiedReturnBitfield4()}
     */
    public boolean orderModifiedReturnBitfield4OrderModifiedReturnBitfield4OpenClose() {
        return ((orderModifiedReturnBitfield4() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 4 Cl Ord Id Batch
     *
     * @return bit 4 of {@link #orderModifiedReturnBitfield4()}
     */
    public boolean orderModifiedReturnBitfield4OrderModifiedReturnBitfield4ClOrdIdBatch() {
        return ((orderModifiedReturnBitfield4() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 4 Corrected Size
     *
     * @return bit 5 of {@link #orderModifiedReturnBitfield4()}
     */
    public boolean orderModifiedReturnBitfield4OrderModifiedReturnBitfield4CorrectedSize() {
        return ((orderModifiedReturnBitfield4() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 4 Party Id
     *
     * @return bit 6 of {@link #orderModifiedReturnBitfield4()}
     */
    public boolean orderModifiedReturnBitfield4OrderModifiedReturnBitfield4PartyId() {
        return ((orderModifiedReturnBitfield4() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 4 Access Fee
     *
     * @return bit 7 of {@link #orderModifiedReturnBitfield4()}
     */
    public boolean orderModifiedReturnBitfield4OrderModifiedReturnBitfield4AccessFee() {
        return ((orderModifiedReturnBitfield4() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderModifiedReturnBitfield4() {
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderModifiedReturnBitfield5()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderModifiedReturnBitfield5() {
        return numberOfReturnBitfields() >= 5L;
    }

    /**
     * BitSet OrderModified byte 5.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderModifiedReturnBitfield5()} says it is not on the wire
     */
    public byte orderModifiedReturnBitfield5() {
        if (!hasOrderModifiedReturnBitfield5()) {
            throw new IllegalStateException("Order Modified Return Bitfield 5 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderModifiedReturnBitfield5());
    }

    /**
     * Order Modified Return Bitfield 5 Orig Cl Ord Id
     *
     * @return bit 0 of {@link #orderModifiedReturnBitfield5()}
     */
    public boolean orderModifiedReturnBitfield5OrderModifiedReturnBitfield5OrigClOrdId() {
        return (orderModifiedReturnBitfield5() & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 5 Leaves Qty
     *
     * @return bit 1 of {@link #orderModifiedReturnBitfield5()}
     */
    public boolean orderModifiedReturnBitfield5OrderModifiedReturnBitfield5LeavesQty() {
        return ((orderModifiedReturnBitfield5() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 5 Last Shares
     *
     * @return bit 2 of {@link #orderModifiedReturnBitfield5()}
     */
    public boolean orderModifiedReturnBitfield5OrderModifiedReturnBitfield5LastShares() {
        return ((orderModifiedReturnBitfield5() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 5 Last Px
     *
     * @return bit 3 of {@link #orderModifiedReturnBitfield5()}
     */
    public boolean orderModifiedReturnBitfield5OrderModifiedReturnBitfield5LastPx() {
        return ((orderModifiedReturnBitfield5() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 5 Display Price
     *
     * @return bit 4 of {@link #orderModifiedReturnBitfield5()}
     */
    public boolean orderModifiedReturnBitfield5OrderModifiedReturnBitfield5DisplayPrice() {
        return ((orderModifiedReturnBitfield5() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 5 Working Price
     *
     * @return bit 5 of {@link #orderModifiedReturnBitfield5()}
     */
    public boolean orderModifiedReturnBitfield5OrderModifiedReturnBitfield5WorkingPrice() {
        return ((orderModifiedReturnBitfield5() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 5 Base Liquidity Indicator
     *
     * @return bit 6 of {@link #orderModifiedReturnBitfield5()}
     */
    public boolean orderModifiedReturnBitfield5OrderModifiedReturnBitfield5BaseLiquidityIndicator() {
        return ((orderModifiedReturnBitfield5() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 5 Expire Time
     *
     * @return bit 7 of {@link #orderModifiedReturnBitfield5()}
     */
    public boolean orderModifiedReturnBitfield5OrderModifiedReturnBitfield5ExpireTime() {
        return ((orderModifiedReturnBitfield5() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderModifiedReturnBitfield5() {
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderModifiedReturnBitfield6()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderModifiedReturnBitfield6() {
        return numberOfReturnBitfields() >= 6L;
    }

    /**
     * BitSet OrderModified byte 6.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderModifiedReturnBitfield6()} says it is not on the wire
     */
    public byte orderModifiedReturnBitfield6() {
        if (!hasOrderModifiedReturnBitfield6()) {
            throw new IllegalStateException("Order Modified Return Bitfield 6 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderModifiedReturnBitfield6());
    }

    /**
     * Order Modified Return Bitfield 6 Secondary Order Id
     *
     * @return bit 0 of {@link #orderModifiedReturnBitfield6()}
     */
    public boolean orderModifiedReturnBitfield6OrderModifiedReturnBitfield6SecondaryOrderId() {
        return (orderModifiedReturnBitfield6() & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 6 Ccp
     *
     * @return bit 1 of {@link #orderModifiedReturnBitfield6()}
     */
    public boolean orderModifiedReturnBitfield6OrderModifiedReturnBitfield6Ccp() {
        return ((orderModifiedReturnBitfield6() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 6 Contra Capacity
     *
     * @return bit 2 of {@link #orderModifiedReturnBitfield6()}
     */
    public boolean orderModifiedReturnBitfield6OrderModifiedReturnBitfield6ContraCapacity() {
        return ((orderModifiedReturnBitfield6() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 6 Attributed Quote
     *
     * @return bit 3 of {@link #orderModifiedReturnBitfield6()}
     */
    public boolean orderModifiedReturnBitfield6OrderModifiedReturnBitfield6AttributedQuote() {
        return ((orderModifiedReturnBitfield6() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 6 Ext Exec Inst
     *
     * @return bit 4 of {@link #orderModifiedReturnBitfield6()}
     */
    public boolean orderModifiedReturnBitfield6OrderModifiedReturnBitfield6ExtExecInst() {
        return ((orderModifiedReturnBitfield6() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 6 Bulk Order Ids
     *
     * @return bit 5 of {@link #orderModifiedReturnBitfield6()}
     */
    public boolean orderModifiedReturnBitfield6OrderModifiedReturnBitfield6BulkOrderIds() {
        return ((orderModifiedReturnBitfield6() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 6 Bulk Reject Reasons
     *
     * @return bit 6 of {@link #orderModifiedReturnBitfield6()}
     */
    public boolean orderModifiedReturnBitfield6OrderModifiedReturnBitfield6BulkRejectReasons() {
        return ((orderModifiedReturnBitfield6() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 6 Party Role
     *
     * @return bit 7 of {@link #orderModifiedReturnBitfield6()}
     */
    public boolean orderModifiedReturnBitfield6OrderModifiedReturnBitfield6PartyRole() {
        return ((orderModifiedReturnBitfield6() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderModifiedReturnBitfield6() {
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderModifiedReturnBitfield7()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderModifiedReturnBitfield7() {
        return numberOfReturnBitfields() >= 7L;
    }

    /**
     * BitSet OrderModified byte 7.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderModifiedReturnBitfield7()} says it is not on the wire
     */
    public byte orderModifiedReturnBitfield7() {
        if (!hasOrderModifiedReturnBitfield7()) {
            throw new IllegalStateException("Order Modified Return Bitfield 7 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderModifiedReturnBitfield7());
    }

    /**
     * Order Modified Return Bitfield 7 Sub Liquidity Indicator
     *
     * @return bit 0 of {@link #orderModifiedReturnBitfield7()}
     */
    public boolean orderModifiedReturnBitfield7OrderModifiedReturnBitfield7SubLiquidityIndicator() {
        return (orderModifiedReturnBitfield7() & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 7 Trade Report Type Return
     *
     * @return bit 1 of {@link #orderModifiedReturnBitfield7()}
     */
    public boolean orderModifiedReturnBitfield7OrderModifiedReturnBitfield7TradeReportTypeReturn() {
        return ((orderModifiedReturnBitfield7() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 7 Trade Publish Ind Return
     *
     * @return bit 2 of {@link #orderModifiedReturnBitfield7()}
     */
    public boolean orderModifiedReturnBitfield7OrderModifiedReturnBitfield7TradePublishIndReturn() {
        return ((orderModifiedReturnBitfield7() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 7 Text
     *
     * @return bit 3 of {@link #orderModifiedReturnBitfield7()}
     */
    public boolean orderModifiedReturnBitfield7OrderModifiedReturnBitfield7Text() {
        return ((orderModifiedReturnBitfield7() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 7 Bid
     *
     * @return bit 4 of {@link #orderModifiedReturnBitfield7()}
     */
    public boolean orderModifiedReturnBitfield7OrderModifiedReturnBitfield7Bid() {
        return ((orderModifiedReturnBitfield7() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 7 Offer
     *
     * @return bit 5 of {@link #orderModifiedReturnBitfield7()}
     */
    public boolean orderModifiedReturnBitfield7OrderModifiedReturnBitfield7Offer() {
        return ((orderModifiedReturnBitfield7() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 7 Large Size
     *
     * @return bit 6 of {@link #orderModifiedReturnBitfield7()}
     */
    public boolean orderModifiedReturnBitfield7OrderModifiedReturnBitfield7LargeSize() {
        return ((orderModifiedReturnBitfield7() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 7 Last Mkt
     *
     * @return bit 7 of {@link #orderModifiedReturnBitfield7()}
     */
    public boolean orderModifiedReturnBitfield7OrderModifiedReturnBitfield7LastMkt() {
        return ((orderModifiedReturnBitfield7() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderModifiedReturnBitfield7() {
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderModifiedReturnBitfield8()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderModifiedReturnBitfield8() {
        return numberOfReturnBitfields() >= 8L;
    }

    /**
     * BitSet OrderModified byte 8.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderModifiedReturnBitfield8()} says it is not on the wire
     */
    public byte orderModifiedReturnBitfield8() {
        if (!hasOrderModifiedReturnBitfield8()) {
            throw new IllegalStateException("Order Modified Return Bitfield 8 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderModifiedReturnBitfield8());
    }

    /**
     * Order Modified Return Bitfield 8 Fee Code
     *
     * @return bit 0 of {@link #orderModifiedReturnBitfield8()}
     */
    public boolean orderModifiedReturnBitfield8OrderModifiedReturnBitfield8FeeCode() {
        return (orderModifiedReturnBitfield8() & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 8 Echo Text
     *
     * @return bit 1 of {@link #orderModifiedReturnBitfield8()}
     */
    public boolean orderModifiedReturnBitfield8OrderModifiedReturnBitfield8EchoText() {
        return ((orderModifiedReturnBitfield8() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 8 Stop Px
     *
     * @return bit 2 of {@link #orderModifiedReturnBitfield8()}
     */
    public boolean orderModifiedReturnBitfield8OrderModifiedReturnBitfield8StopPx() {
        return ((orderModifiedReturnBitfield8() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 8 Routing Inst
     *
     * @return bit 3 of {@link #orderModifiedReturnBitfield8()}
     */
    public boolean orderModifiedReturnBitfield8OrderModifiedReturnBitfield8RoutingInst() {
        return ((orderModifiedReturnBitfield8() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 8 Rout Strategy
     *
     * @return bit 4 of {@link #orderModifiedReturnBitfield8()}
     */
    public boolean orderModifiedReturnBitfield8OrderModifiedReturnBitfield8RoutStrategy() {
        return ((orderModifiedReturnBitfield8() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 8 Route Delivery Method
     *
     * @return bit 5 of {@link #orderModifiedReturnBitfield8()}
     */
    public boolean orderModifiedReturnBitfield8OrderModifiedReturnBitfield8RouteDeliveryMethod() {
        return ((orderModifiedReturnBitfield8() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 8 Ex Destination
     *
     * @return bit 6 of {@link #orderModifiedReturnBitfield8()}
     */
    public boolean orderModifiedReturnBitfield8OrderModifiedReturnBitfield8ExDestination() {
        return ((orderModifiedReturnBitfield8() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 8 Trade Report Ref Id
     *
     * @return bit 7 of {@link #orderModifiedReturnBitfield8()}
     */
    public boolean orderModifiedReturnBitfield8OrderModifiedReturnBitfield8TradeReportRefId() {
        return ((orderModifiedReturnBitfield8() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderModifiedReturnBitfield8() {
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderModifiedReturnBitfield9()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderModifiedReturnBitfield9() {
        return numberOfReturnBitfields() >= 9L;
    }

    /**
     * BitSet OrderModified byte 9.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderModifiedReturnBitfield9()} says it is not on the wire
     */
    public byte orderModifiedReturnBitfield9() {
        if (!hasOrderModifiedReturnBitfield9()) {
            throw new IllegalStateException("Order Modified Return Bitfield 9 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderModifiedReturnBitfield9());
    }

    /**
     * Order Modified Return Bitfield 9 Marketing Fee Code
     *
     * @return bit 0 of {@link #orderModifiedReturnBitfield9()}
     */
    public boolean orderModifiedReturnBitfield9OrderModifiedReturnBitfield9MarketingFeeCode() {
        return (orderModifiedReturnBitfield9() & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 9 Target Party Id
     *
     * @return bit 1 of {@link #orderModifiedReturnBitfield9()}
     */
    public boolean orderModifiedReturnBitfield9OrderModifiedReturnBitfield9TargetPartyId() {
        return ((orderModifiedReturnBitfield9() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 9 Auction Id
     *
     * @return bit 2 of {@link #orderModifiedReturnBitfield9()}
     */
    public boolean orderModifiedReturnBitfield9OrderModifiedReturnBitfield9AuctionId() {
        return ((orderModifiedReturnBitfield9() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 9 Order Category
     *
     * @return bit 3 of {@link #orderModifiedReturnBitfield9()}
     */
    public boolean orderModifiedReturnBitfield9OrderModifiedReturnBitfield9OrderCategory() {
        return ((orderModifiedReturnBitfield9() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 9 Liquidity Provision
     *
     * @return bit 4 of {@link #orderModifiedReturnBitfield9()}
     */
    public boolean orderModifiedReturnBitfield9OrderModifiedReturnBitfield9LiquidityProvision() {
        return ((orderModifiedReturnBitfield9() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 9 Cmta Number
     *
     * @return bit 5 of {@link #orderModifiedReturnBitfield9()}
     */
    public boolean orderModifiedReturnBitfield9OrderModifiedReturnBitfield9CmtaNumber() {
        return ((orderModifiedReturnBitfield9() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 9 Cross Type
     *
     * @return bit 6 of {@link #orderModifiedReturnBitfield9()}
     */
    public boolean orderModifiedReturnBitfield9OrderModifiedReturnBitfield9CrossType() {
        return ((orderModifiedReturnBitfield9() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 9 Cross Prioritization
     *
     * @return bit 7 of {@link #orderModifiedReturnBitfield9()}
     */
    public boolean orderModifiedReturnBitfield9OrderModifiedReturnBitfield9CrossPrioritization() {
        return ((orderModifiedReturnBitfield9() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderModifiedReturnBitfield9() {
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderModifiedReturnBitfield10()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderModifiedReturnBitfield10() {
        return numberOfReturnBitfields() >= 10L;
    }

    /**
     * BitSet OrderModified byte 10.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderModifiedReturnBitfield10()} says it is not on the wire
     */
    public byte orderModifiedReturnBitfield10() {
        if (!hasOrderModifiedReturnBitfield10()) {
            throw new IllegalStateException("Order Modified Return Bitfield 10 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderModifiedReturnBitfield10());
    }

    /**
     * Order Modified Return Bitfield 10 Cross Id
     *
     * @return bit 0 of {@link #orderModifiedReturnBitfield10()}
     */
    public boolean orderModifiedReturnBitfield10OrderModifiedReturnBitfield10CrossId() {
        return (orderModifiedReturnBitfield10() & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 10 Alloc Qty
     *
     * @return bit 1 of {@link #orderModifiedReturnBitfield10()}
     */
    public boolean orderModifiedReturnBitfield10OrderModifiedReturnBitfield10AllocQty() {
        return ((orderModifiedReturnBitfield10() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 10 Give Up Firm Id
     *
     * @return bit 2 of {@link #orderModifiedReturnBitfield10()}
     */
    public boolean orderModifiedReturnBitfield10OrderModifiedReturnBitfield10GiveUpFirmId() {
        return ((orderModifiedReturnBitfield10() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 10 Routing Firm Id
     *
     * @return bit 3 of {@link #orderModifiedReturnBitfield10()}
     */
    public boolean orderModifiedReturnBitfield10OrderModifiedReturnBitfield10RoutingFirmId() {
        return ((orderModifiedReturnBitfield10() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 10 Waiver Type
     *
     * @return bit 4 of {@link #orderModifiedReturnBitfield10()}
     */
    public boolean orderModifiedReturnBitfield10OrderModifiedReturnBitfield10WaiverType() {
        return ((orderModifiedReturnBitfield10() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 10 Cross Exclusion Indicator
     *
     * @return bit 5 of {@link #orderModifiedReturnBitfield10()}
     */
    public boolean orderModifiedReturnBitfield10OrderModifiedReturnBitfield10CrossExclusionIndicator() {
        return ((orderModifiedReturnBitfield10() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 10 Price Formation
     *
     * @return bit 6 of {@link #orderModifiedReturnBitfield10()}
     */
    public boolean orderModifiedReturnBitfield10OrderModifiedReturnBitfield10PriceFormation() {
        return ((orderModifiedReturnBitfield10() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 10 Client Qualified Role
     *
     * @return bit 7 of {@link #orderModifiedReturnBitfield10()}
     */
    public boolean orderModifiedReturnBitfield10OrderModifiedReturnBitfield10ClientQualifiedRole() {
        return ((orderModifiedReturnBitfield10() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderModifiedReturnBitfield10() {
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0) + (hasOrderModifiedReturnBitfield9() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderModifiedReturnBitfield11()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderModifiedReturnBitfield11() {
        return numberOfReturnBitfields() >= 11L;
    }

    /**
     * BitSet OrderModified byte 11.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderModifiedReturnBitfield11()} says it is not on the wire
     */
    public byte orderModifiedReturnBitfield11() {
        if (!hasOrderModifiedReturnBitfield11()) {
            throw new IllegalStateException("Order Modified Return Bitfield 11 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderModifiedReturnBitfield11());
    }

    /**
     * Order Modified Return Bitfield 11 Client Id Attr
     *
     * @return bit 0 of {@link #orderModifiedReturnBitfield11()}
     */
    public boolean orderModifiedReturnBitfield11OrderModifiedReturnBitfield11ClientIdAttr() {
        return (orderModifiedReturnBitfield11() & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 11 Investor Id
     *
     * @return bit 1 of {@link #orderModifiedReturnBitfield11()}
     */
    public boolean orderModifiedReturnBitfield11OrderModifiedReturnBitfield11InvestorId() {
        return ((orderModifiedReturnBitfield11() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 11 Executor Id
     *
     * @return bit 2 of {@link #orderModifiedReturnBitfield11()}
     */
    public boolean orderModifiedReturnBitfield11OrderModifiedReturnBitfield11ExecutorId() {
        return ((orderModifiedReturnBitfield11() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 11 Order Origination
     *
     * @return bit 3 of {@link #orderModifiedReturnBitfield11()}
     */
    public boolean orderModifiedReturnBitfield11OrderModifiedReturnBitfield11OrderOrigination() {
        return ((orderModifiedReturnBitfield11() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 11 Algo
     *
     * @return bit 4 of {@link #orderModifiedReturnBitfield11()}
     */
    public boolean orderModifiedReturnBitfield11OrderModifiedReturnBitfield11Algo() {
        return ((orderModifiedReturnBitfield11() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 11 Deferral Reason
     *
     * @return bit 5 of {@link #orderModifiedReturnBitfield11()}
     */
    public boolean orderModifiedReturnBitfield11OrderModifiedReturnBitfield11DeferralReason() {
        return ((orderModifiedReturnBitfield11() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 11 Investor Qualified Role
     *
     * @return bit 6 of {@link #orderModifiedReturnBitfield11()}
     */
    public boolean orderModifiedReturnBitfield11OrderModifiedReturnBitfield11InvestorQualifiedRole() {
        return ((orderModifiedReturnBitfield11() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 11 Executor Qualified Role
     *
     * @return bit 7 of {@link #orderModifiedReturnBitfield11()}
     */
    public boolean orderModifiedReturnBitfield11OrderModifiedReturnBitfield11ExecutorQualifiedRole() {
        return ((orderModifiedReturnBitfield11() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderModifiedReturnBitfield11() {
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0) + (hasOrderModifiedReturnBitfield9() ? 1 : 0) + (hasOrderModifiedReturnBitfield10() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderModifiedReturnBitfield12()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderModifiedReturnBitfield12() {
        return numberOfReturnBitfields() >= 12L;
    }

    /**
     * BitSet OrderModified byte 12.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderModifiedReturnBitfield12()} says it is not on the wire
     */
    public byte orderModifiedReturnBitfield12() {
        if (!hasOrderModifiedReturnBitfield12()) {
            throw new IllegalStateException("Order Modified Return Bitfield 12 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderModifiedReturnBitfield12());
    }

    /**
     * Order Modified Return Bitfield 12 Cti Code
     *
     * @return bit 0 of {@link #orderModifiedReturnBitfield12()}
     */
    public boolean orderModifiedReturnBitfield12OrderModifiedReturnBitfield12CtiCode() {
        return (orderModifiedReturnBitfield12() & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 12 Manual Order Indicator
     *
     * @return bit 1 of {@link #orderModifiedReturnBitfield12()}
     */
    public boolean orderModifiedReturnBitfield12OrderModifiedReturnBitfield12ManualOrderIndicator() {
        return ((orderModifiedReturnBitfield12() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 12 Operator Id
     *
     * @return bit 2 of {@link #orderModifiedReturnBitfield12()}
     */
    public boolean orderModifiedReturnBitfield12OrderModifiedReturnBitfield12OperatorId() {
        return ((orderModifiedReturnBitfield12() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 12 Trade Date
     *
     * @return bit 3 of {@link #orderModifiedReturnBitfield12()}
     */
    public boolean orderModifiedReturnBitfield12OrderModifiedReturnBitfield12TradeDate() {
        return ((orderModifiedReturnBitfield12() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 12 Clearing Price
     *
     * @return bit 4 of {@link #orderModifiedReturnBitfield12()}
     */
    public boolean orderModifiedReturnBitfield12OrderModifiedReturnBitfield12ClearingPrice() {
        return ((orderModifiedReturnBitfield12() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 12 Clearing Size
     *
     * @return bit 5 of {@link #orderModifiedReturnBitfield12()}
     */
    public boolean orderModifiedReturnBitfield12OrderModifiedReturnBitfield12ClearingSize() {
        return ((orderModifiedReturnBitfield12() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 12 Clearing Symbol
     *
     * @return bit 6 of {@link #orderModifiedReturnBitfield12()}
     */
    public boolean orderModifiedReturnBitfield12OrderModifiedReturnBitfield12ClearingSymbol() {
        return ((orderModifiedReturnBitfield12() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 12 Clearing Optional Data
     *
     * @return bit 7 of {@link #orderModifiedReturnBitfield12()}
     */
    public boolean orderModifiedReturnBitfield12OrderModifiedReturnBitfield12ClearingOptionalData() {
        return ((orderModifiedReturnBitfield12() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderModifiedReturnBitfield12() {
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0) + (hasOrderModifiedReturnBitfield9() ? 1 : 0) + (hasOrderModifiedReturnBitfield10() ? 1 : 0) + (hasOrderModifiedReturnBitfield11() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderModifiedReturnBitfield13()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderModifiedReturnBitfield13() {
        return numberOfReturnBitfields() >= 13L;
    }

    /**
     * BitSet OrderModified byte 13.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderModifiedReturnBitfield13()} says it is not on the wire
     */
    public byte orderModifiedReturnBitfield13() {
        if (!hasOrderModifiedReturnBitfield13()) {
            throw new IllegalStateException("Order Modified Return Bitfield 13 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderModifiedReturnBitfield13());
    }

    /**
     * Order Modified Return Bitfield 13 Cum Qty
     *
     * @return bit 0 of {@link #orderModifiedReturnBitfield13()}
     */
    public boolean orderModifiedReturnBitfield13OrderModifiedReturnBitfield13CumQty() {
        return (orderModifiedReturnBitfield13() & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 13 Day Order Qty
     *
     * @return bit 1 of {@link #orderModifiedReturnBitfield13()}
     */
    public boolean orderModifiedReturnBitfield13OrderModifiedReturnBitfield13DayOrderQty() {
        return ((orderModifiedReturnBitfield13() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 13 Day Cum Qty
     *
     * @return bit 2 of {@link #orderModifiedReturnBitfield13()}
     */
    public boolean orderModifiedReturnBitfield13OrderModifiedReturnBitfield13DayCumQty() {
        return ((orderModifiedReturnBitfield13() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 13 Avg Px
     *
     * @return bit 3 of {@link #orderModifiedReturnBitfield13()}
     */
    public boolean orderModifiedReturnBitfield13OrderModifiedReturnBitfield13AvgPx() {
        return ((orderModifiedReturnBitfield13() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 13 Day Avg Px
     *
     * @return bit 4 of {@link #orderModifiedReturnBitfield13()}
     */
    public boolean orderModifiedReturnBitfield13OrderModifiedReturnBitfield13DayAvgPx() {
        return ((orderModifiedReturnBitfield13() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 13 Pending Status
     *
     * @return bit 5 of {@link #orderModifiedReturnBitfield13()}
     */
    public boolean orderModifiedReturnBitfield13OrderModifiedReturnBitfield13PendingStatus() {
        return ((orderModifiedReturnBitfield13() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 13 Drill Thru Protection
     *
     * @return bit 6 of {@link #orderModifiedReturnBitfield13()}
     */
    public boolean orderModifiedReturnBitfield13OrderModifiedReturnBitfield13DrillThruProtection() {
        return ((orderModifiedReturnBitfield13() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 13 Multileg Reporting Type
     *
     * @return bit 7 of {@link #orderModifiedReturnBitfield13()}
     */
    public boolean orderModifiedReturnBitfield13OrderModifiedReturnBitfield13MultilegReportingType() {
        return ((orderModifiedReturnBitfield13() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderModifiedReturnBitfield13() {
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0) + (hasOrderModifiedReturnBitfield9() ? 1 : 0) + (hasOrderModifiedReturnBitfield10() ? 1 : 0) + (hasOrderModifiedReturnBitfield11() ? 1 : 0) + (hasOrderModifiedReturnBitfield12() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderModifiedReturnBitfield14()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderModifiedReturnBitfield14() {
        return numberOfReturnBitfields() >= 14L;
    }

    /**
     * BitSet OrderModified byte 14.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderModifiedReturnBitfield14()} says it is not on the wire
     */
    public byte orderModifiedReturnBitfield14() {
        if (!hasOrderModifiedReturnBitfield14()) {
            throw new IllegalStateException("Order Modified Return Bitfield 14 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderModifiedReturnBitfield14());
    }

    /**
     * Order Modified Return Bitfield 14 Leg Cfi Code
     *
     * @return bit 0 of {@link #orderModifiedReturnBitfield14()}
     */
    public boolean orderModifiedReturnBitfield14OrderModifiedReturnBitfield14LegCfiCode() {
        return (orderModifiedReturnBitfield14() & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 14 Leg Maturity Date
     *
     * @return bit 1 of {@link #orderModifiedReturnBitfield14()}
     */
    public boolean orderModifiedReturnBitfield14OrderModifiedReturnBitfield14LegMaturityDate() {
        return ((orderModifiedReturnBitfield14() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 14 Leg Strike Price
     *
     * @return bit 2 of {@link #orderModifiedReturnBitfield14()}
     */
    public boolean orderModifiedReturnBitfield14OrderModifiedReturnBitfield14LegStrikePrice() {
        return ((orderModifiedReturnBitfield14() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 14 Room Id
     *
     * @return bit 3 of {@link #orderModifiedReturnBitfield14()}
     */
    public boolean orderModifiedReturnBitfield14OrderModifiedReturnBitfield14RoomId() {
        return ((orderModifiedReturnBitfield14() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 14 Secondary Exec Id
     *
     * @return bit 4 of {@link #orderModifiedReturnBitfield14()}
     */
    public boolean orderModifiedReturnBitfield14OrderModifiedReturnBitfield14SecondaryExecId() {
        return ((orderModifiedReturnBitfield14() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 14 User Request Id
     *
     * @return bit 5 of {@link #orderModifiedReturnBitfield14()}
     */
    public boolean orderModifiedReturnBitfield14OrderModifiedReturnBitfield14UserRequestId() {
        return ((orderModifiedReturnBitfield14() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 14 Sis Username
     *
     * @return bit 6 of {@link #orderModifiedReturnBitfield14()}
     */
    public boolean orderModifiedReturnBitfield14OrderModifiedReturnBitfield14SisUsername() {
        return ((orderModifiedReturnBitfield14() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 14 User Status
     *
     * @return bit 7 of {@link #orderModifiedReturnBitfield14()}
     */
    public boolean orderModifiedReturnBitfield14OrderModifiedReturnBitfield14UserStatus() {
        return ((orderModifiedReturnBitfield14() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderModifiedReturnBitfield14() {
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0) + (hasOrderModifiedReturnBitfield9() ? 1 : 0) + (hasOrderModifiedReturnBitfield10() ? 1 : 0) + (hasOrderModifiedReturnBitfield11() ? 1 : 0) + (hasOrderModifiedReturnBitfield12() ? 1 : 0) + (hasOrderModifiedReturnBitfield13() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderModifiedReturnBitfield15()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderModifiedReturnBitfield15() {
        return numberOfReturnBitfields() >= 15L;
    }

    /**
     * BitSet OrderModified byte 15.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderModifiedReturnBitfield15()} says it is not on the wire
     */
    public byte orderModifiedReturnBitfield15() {
        if (!hasOrderModifiedReturnBitfield15()) {
            throw new IllegalStateException("Order Modified Return Bitfield 15 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderModifiedReturnBitfield15());
    }

    /**
     * Order Modified Return Bitfield 15 Trade Reporting Indicato
     *
     * @return bit 0 of {@link #orderModifiedReturnBitfield15()}
     */
    public boolean orderModifiedReturnBitfield15OrderModifiedReturnBitfield15TradeReportingIndicato() {
        return (orderModifiedReturnBitfield15() & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 15 Equity Party Id
     *
     * @return bit 1 of {@link #orderModifiedReturnBitfield15()}
     */
    public boolean orderModifiedReturnBitfield15OrderModifiedReturnBitfield15EquityPartyId() {
        return ((orderModifiedReturnBitfield15() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 15 Equity Nbbo Protect
     *
     * @return bit 2 of {@link #orderModifiedReturnBitfield15()}
     */
    public boolean orderModifiedReturnBitfield15OrderModifiedReturnBitfield15EquityNbboProtect() {
        return ((orderModifiedReturnBitfield15() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 15 Mass Cancel Id
     *
     * @return bit 3 of {@link #orderModifiedReturnBitfield15()}
     */
    public boolean orderModifiedReturnBitfield15OrderModifiedReturnBitfield15MassCancelId() {
        return ((orderModifiedReturnBitfield15() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 15 Trade Publish Ind
     *
     * @return bit 4 of {@link #orderModifiedReturnBitfield15()}
     */
    public boolean orderModifiedReturnBitfield15OrderModifiedReturnBitfield15TradePublishInd() {
        return ((orderModifiedReturnBitfield15() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 15 Report Time
     *
     * @return bit 5 of {@link #orderModifiedReturnBitfield15()}
     */
    public boolean orderModifiedReturnBitfield15OrderModifiedReturnBitfield15ReportTime() {
        return ((orderModifiedReturnBitfield15() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 15 Leg Symbol Sfx
     *
     * @return bit 6 of {@link #orderModifiedReturnBitfield15()}
     */
    public boolean orderModifiedReturnBitfield15OrderModifiedReturnBitfield15LegSymbolSfx() {
        return ((orderModifiedReturnBitfield15() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 15 Client Id Attr
     *
     * @return bit 7 of {@link #orderModifiedReturnBitfield15()}
     */
    public boolean orderModifiedReturnBitfield15OrderModifiedReturnBitfield15ClientIdAttr() {
        return ((orderModifiedReturnBitfield15() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderModifiedReturnBitfield15() {
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0) + (hasOrderModifiedReturnBitfield9() ? 1 : 0) + (hasOrderModifiedReturnBitfield10() ? 1 : 0) + (hasOrderModifiedReturnBitfield11() ? 1 : 0) + (hasOrderModifiedReturnBitfield12() ? 1 : 0) + (hasOrderModifiedReturnBitfield13() ? 1 : 0) + (hasOrderModifiedReturnBitfield14() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderModifiedReturnBitfield16()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderModifiedReturnBitfield16() {
        return numberOfReturnBitfields() >= 16L;
    }

    /**
     * BitSet OrderModified byte 16.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderModifiedReturnBitfield16()} says it is not on the wire
     */
    public byte orderModifiedReturnBitfield16() {
        if (!hasOrderModifiedReturnBitfield16()) {
            throw new IllegalStateException("Order Modified Return Bitfield 16 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderModifiedReturnBitfield16());
    }

    /**
     * Order Modified Return Bitfield 16 Frequent Trader Id
     *
     * @return bit 0 of {@link #orderModifiedReturnBitfield16()}
     */
    public boolean orderModifiedReturnBitfield16OrderModifiedReturnBitfield16FrequentTraderId() {
        return (orderModifiedReturnBitfield16() & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 16 Session Eligibility
     *
     * @return bit 1 of {@link #orderModifiedReturnBitfield16()}
     */
    public boolean orderModifiedReturnBitfield16OrderModifiedReturnBitfield16SessionEligibility() {
        return ((orderModifiedReturnBitfield16() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 16 Combo Order
     *
     * @return bit 2 of {@link #orderModifiedReturnBitfield16()}
     */
    public boolean orderModifiedReturnBitfield16OrderModifiedReturnBitfield16ComboOrder() {
        return ((orderModifiedReturnBitfield16() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 16 Compression
     *
     * @return bit 3 of {@link #orderModifiedReturnBitfield16()}
     */
    public boolean orderModifiedReturnBitfield16OrderModifiedReturnBitfield16Compression() {
        return ((orderModifiedReturnBitfield16() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 16 Floor Destination
     *
     * @return bit 4 of {@link #orderModifiedReturnBitfield16()}
     */
    public boolean orderModifiedReturnBitfield16OrderModifiedReturnBitfield16FloorDestination() {
        return ((orderModifiedReturnBitfield16() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 16 Floor Routing Inst
     *
     * @return bit 5 of {@link #orderModifiedReturnBitfield16()}
     */
    public boolean orderModifiedReturnBitfield16OrderModifiedReturnBitfield16FloorRoutingInst() {
        return ((orderModifiedReturnBitfield16() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 16 Multi Class Sprd
     *
     * @return bit 6 of {@link #orderModifiedReturnBitfield16()}
     */
    public boolean orderModifiedReturnBitfield16OrderModifiedReturnBitfield16MultiClassSprd() {
        return ((orderModifiedReturnBitfield16() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 16 Order Origin
     *
     * @return bit 7 of {@link #orderModifiedReturnBitfield16()}
     */
    public boolean orderModifiedReturnBitfield16OrderModifiedReturnBitfield16OrderOrigin() {
        return ((orderModifiedReturnBitfield16() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderModifiedReturnBitfield16() {
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0) + (hasOrderModifiedReturnBitfield9() ? 1 : 0) + (hasOrderModifiedReturnBitfield10() ? 1 : 0) + (hasOrderModifiedReturnBitfield11() ? 1 : 0) + (hasOrderModifiedReturnBitfield12() ? 1 : 0) + (hasOrderModifiedReturnBitfield13() ? 1 : 0) + (hasOrderModifiedReturnBitfield14() ? 1 : 0) + (hasOrderModifiedReturnBitfield15() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderModifiedReturnBitfield17()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderModifiedReturnBitfield17() {
        return numberOfReturnBitfields() >= 17L;
    }

    /**
     * BitSet OrderModified byte 17.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderModifiedReturnBitfield17()} says it is not on the wire
     */
    public byte orderModifiedReturnBitfield17() {
        if (!hasOrderModifiedReturnBitfield17()) {
            throw new IllegalStateException("Order Modified Return Bitfield 17 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderModifiedReturnBitfield17());
    }

    /**
     * Order Modified Return Bitfield 17 Price Type
     *
     * @return bit 0 of {@link #orderModifiedReturnBitfield17()}
     */
    public boolean orderModifiedReturnBitfield17OrderModifiedReturnBitfield17PriceType() {
        return (orderModifiedReturnBitfield17() & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 17 Strategy Id
     *
     * @return bit 1 of {@link #orderModifiedReturnBitfield17()}
     */
    public boolean orderModifiedReturnBitfield17OrderModifiedReturnBitfield17StrategyId() {
        return ((orderModifiedReturnBitfield17() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 17 Trading Session Id
     *
     * @return bit 2 of {@link #orderModifiedReturnBitfield17()}
     */
    public boolean orderModifiedReturnBitfield17OrderModifiedReturnBitfield17TradingSessionId() {
        return ((orderModifiedReturnBitfield17() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 17 Trade Through Alert Type
     *
     * @return bit 3 of {@link #orderModifiedReturnBitfield17()}
     */
    public boolean orderModifiedReturnBitfield17OrderModifiedReturnBitfield17TradeThroughAlertType() {
        return ((orderModifiedReturnBitfield17() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 17 Sender Location Id
     *
     * @return bit 4 of {@link #orderModifiedReturnBitfield17()}
     */
    public boolean orderModifiedReturnBitfield17OrderModifiedReturnBitfield17SenderLocationId() {
        return ((orderModifiedReturnBitfield17() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 17 Floor Trader Acronym
     *
     * @return bit 5 of {@link #orderModifiedReturnBitfield17()}
     */
    public boolean orderModifiedReturnBitfield17OrderModifiedReturnBitfield17FloorTraderAcronym() {
        return ((orderModifiedReturnBitfield17() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 17 Exec Leg Cfi Code
     *
     * @return bit 6 of {@link #orderModifiedReturnBitfield17()}
     */
    public boolean orderModifiedReturnBitfield17OrderModifiedReturnBitfield17ExecLegCfiCode() {
        return ((orderModifiedReturnBitfield17() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 17 Cust Order Handling Inst
     *
     * @return bit 7 of {@link #orderModifiedReturnBitfield17()}
     */
    public boolean orderModifiedReturnBitfield17OrderModifiedReturnBitfield17CustOrderHandlingInst() {
        return ((orderModifiedReturnBitfield17() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderModifiedReturnBitfield17() {
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0) + (hasOrderModifiedReturnBitfield9() ? 1 : 0) + (hasOrderModifiedReturnBitfield10() ? 1 : 0) + (hasOrderModifiedReturnBitfield11() ? 1 : 0) + (hasOrderModifiedReturnBitfield12() ? 1 : 0) + (hasOrderModifiedReturnBitfield13() ? 1 : 0) + (hasOrderModifiedReturnBitfield14() ? 1 : 0) + (hasOrderModifiedReturnBitfield15() ? 1 : 0) + (hasOrderModifiedReturnBitfield16() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderModifiedReturnBitfield18()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderModifiedReturnBitfield18() {
        return numberOfReturnBitfields() >= 18L;
    }

    /**
     * BitSet OrderModified byte 18.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderModifiedReturnBitfield18()} says it is not on the wire
     */
    public byte orderModifiedReturnBitfield18() {
        if (!hasOrderModifiedReturnBitfield18()) {
            throw new IllegalStateException("Order Modified Return Bitfield 18 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderModifiedReturnBitfield18());
    }

    /**
     * Order Modified Return Bitfield 18 Reserved 1
     *
     * @return bit 0 of {@link #orderModifiedReturnBitfield18()}
     */
    public boolean orderModifiedReturnBitfield18OrderModifiedReturnBitfield18Reserved1() {
        return (orderModifiedReturnBitfield18() & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 18 Cross Initiator
     *
     * @return bit 1 of {@link #orderModifiedReturnBitfield18()}
     */
    public boolean orderModifiedReturnBitfield18OrderModifiedReturnBitfield18CrossInitiator() {
        return ((orderModifiedReturnBitfield18() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 18 Subreason
     *
     * @return bit 2 of {@link #orderModifiedReturnBitfield18()}
     */
    public boolean orderModifiedReturnBitfield18OrderModifiedReturnBitfield18Subreason() {
        return ((orderModifiedReturnBitfield18() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 18 Cross Trade Flag
     *
     * @return bit 3 of {@link #orderModifiedReturnBitfield18()}
     */
    public boolean orderModifiedReturnBitfield18OrderModifiedReturnBitfield18CrossTradeFlag() {
        return ((orderModifiedReturnBitfield18() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 18 Reserved 16
     *
     * @return bit 4 of {@link #orderModifiedReturnBitfield18()}
     */
    public boolean orderModifiedReturnBitfield18OrderModifiedReturnBitfield18Reserved16() {
        return ((orderModifiedReturnBitfield18() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 18 Held
     *
     * @return bit 5 of {@link #orderModifiedReturnBitfield18()}
     */
    public boolean orderModifiedReturnBitfield18OrderModifiedReturnBitfield18Held() {
        return ((orderModifiedReturnBitfield18() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 18 Locate Broker
     *
     * @return bit 6 of {@link #orderModifiedReturnBitfield18()}
     */
    public boolean orderModifiedReturnBitfield18OrderModifiedReturnBitfield18LocateBroker() {
        return ((orderModifiedReturnBitfield18() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 18 Reserved 128
     *
     * @return bit 7 of {@link #orderModifiedReturnBitfield18()}
     */
    public boolean orderModifiedReturnBitfield18OrderModifiedReturnBitfield18Reserved128() {
        return ((orderModifiedReturnBitfield18() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderModifiedReturnBitfield18() {
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0) + (hasOrderModifiedReturnBitfield9() ? 1 : 0) + (hasOrderModifiedReturnBitfield10() ? 1 : 0) + (hasOrderModifiedReturnBitfield11() ? 1 : 0) + (hasOrderModifiedReturnBitfield12() ? 1 : 0) + (hasOrderModifiedReturnBitfield13() ? 1 : 0) + (hasOrderModifiedReturnBitfield14() ? 1 : 0) + (hasOrderModifiedReturnBitfield15() ? 1 : 0) + (hasOrderModifiedReturnBitfield16() ? 1 : 0) + (hasOrderModifiedReturnBitfield17() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderModifiedReturnBitfield19()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderModifiedReturnBitfield19() {
        return numberOfReturnBitfields() >= 19L;
    }

    /**
     * BitSet OrderModified byte 19.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderModifiedReturnBitfield19()} says it is not on the wire
     */
    public byte orderModifiedReturnBitfield19() {
        if (!hasOrderModifiedReturnBitfield19()) {
            throw new IllegalStateException("Order Modified Return Bitfield 19 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderModifiedReturnBitfield19());
    }

    /**
     * Order Modified Return Bitfield 19 Floor Trade Time
     *
     * @return bit 0 of {@link #orderModifiedReturnBitfield19()}
     */
    public boolean orderModifiedReturnBitfield19OrderModifiedReturnBitfield19FloorTradeTime() {
        return (orderModifiedReturnBitfield19() & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 19 Equity Ex Destination
     *
     * @return bit 1 of {@link #orderModifiedReturnBitfield19()}
     */
    public boolean orderModifiedReturnBitfield19OrderModifiedReturnBitfield19EquityExDestination() {
        return ((orderModifiedReturnBitfield19() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 19 Cross On Behalf Of Id
     *
     * @return bit 2 of {@link #orderModifiedReturnBitfield19()}
     */
    public boolean orderModifiedReturnBitfield19OrderModifiedReturnBitfield19CrossOnBehalfOfId() {
        return ((orderModifiedReturnBitfield19() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 19 Cmc Sessions
     *
     * @return bit 3 of {@link #orderModifiedReturnBitfield19()}
     */
    public boolean orderModifiedReturnBitfield19OrderModifiedReturnBitfield19CmcSessions() {
        return ((orderModifiedReturnBitfield19() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 19 Intra Firm Trade Ind
     *
     * @return bit 4 of {@link #orderModifiedReturnBitfield19()}
     */
    public boolean orderModifiedReturnBitfield19OrderModifiedReturnBitfield19IntraFirmTradeInd() {
        return ((orderModifiedReturnBitfield19() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 19 Cmc Match Qty
     *
     * @return bit 5 of {@link #orderModifiedReturnBitfield19()}
     */
    public boolean orderModifiedReturnBitfield19OrderModifiedReturnBitfield19CmcMatchQty() {
        return ((orderModifiedReturnBitfield19() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 19 Stop Px Type
     *
     * @return bit 6 of {@link #orderModifiedReturnBitfield19()}
     */
    public boolean orderModifiedReturnBitfield19OrderModifiedReturnBitfield19StopPxType() {
        return ((orderModifiedReturnBitfield19() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 19 Reserved
     *
     * @return bit 7 of {@link #orderModifiedReturnBitfield19()}
     */
    public boolean orderModifiedReturnBitfield19OrderModifiedReturnBitfield19Reserved() {
        return ((orderModifiedReturnBitfield19() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderModifiedReturnBitfield19() {
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0) + (hasOrderModifiedReturnBitfield9() ? 1 : 0) + (hasOrderModifiedReturnBitfield10() ? 1 : 0) + (hasOrderModifiedReturnBitfield11() ? 1 : 0) + (hasOrderModifiedReturnBitfield12() ? 1 : 0) + (hasOrderModifiedReturnBitfield13() ? 1 : 0) + (hasOrderModifiedReturnBitfield14() ? 1 : 0) + (hasOrderModifiedReturnBitfield15() ? 1 : 0) + (hasOrderModifiedReturnBitfield16() ? 1 : 0) + (hasOrderModifiedReturnBitfield17() ? 1 : 0) + (hasOrderModifiedReturnBitfield18() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderModifiedReturnBitfield20()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderModifiedReturnBitfield20() {
        return numberOfReturnBitfields() >= 20L;
    }

    /**
     * BitSet OrderModified byte 20.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderModifiedReturnBitfield20()} says it is not on the wire
     */
    public byte orderModifiedReturnBitfield20() {
        if (!hasOrderModifiedReturnBitfield20()) {
            throw new IllegalStateException("Order Modified Return Bitfield 20 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderModifiedReturnBitfield20());
    }

    /**
     * Order Modified Return Bitfield 20 Reserved 1
     *
     * @return bit 0 of {@link #orderModifiedReturnBitfield20()}
     */
    public boolean orderModifiedReturnBitfield20OrderModifiedReturnBitfield20Reserved1() {
        return (orderModifiedReturnBitfield20() & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 20 Reserved 2
     *
     * @return bit 1 of {@link #orderModifiedReturnBitfield20()}
     */
    public boolean orderModifiedReturnBitfield20OrderModifiedReturnBitfield20Reserved2() {
        return ((orderModifiedReturnBitfield20() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 20 Reserved 4
     *
     * @return bit 2 of {@link #orderModifiedReturnBitfield20()}
     */
    public boolean orderModifiedReturnBitfield20OrderModifiedReturnBitfield20Reserved4() {
        return ((orderModifiedReturnBitfield20() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 20 Reserved 8
     *
     * @return bit 3 of {@link #orderModifiedReturnBitfield20()}
     */
    public boolean orderModifiedReturnBitfield20OrderModifiedReturnBitfield20Reserved8() {
        return ((orderModifiedReturnBitfield20() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 20 Reserved 16
     *
     * @return bit 4 of {@link #orderModifiedReturnBitfield20()}
     */
    public boolean orderModifiedReturnBitfield20OrderModifiedReturnBitfield20Reserved16() {
        return ((orderModifiedReturnBitfield20() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 20 Reserved 32
     *
     * @return bit 5 of {@link #orderModifiedReturnBitfield20()}
     */
    public boolean orderModifiedReturnBitfield20OrderModifiedReturnBitfield20Reserved32() {
        return ((orderModifiedReturnBitfield20() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 20 Reserved 64
     *
     * @return bit 6 of {@link #orderModifiedReturnBitfield20()}
     */
    public boolean orderModifiedReturnBitfield20OrderModifiedReturnBitfield20Reserved64() {
        return ((orderModifiedReturnBitfield20() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 20 Reserved 128
     *
     * @return bit 7 of {@link #orderModifiedReturnBitfield20()}
     */
    public boolean orderModifiedReturnBitfield20OrderModifiedReturnBitfield20Reserved128() {
        return ((orderModifiedReturnBitfield20() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderModifiedReturnBitfield20() {
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0) + (hasOrderModifiedReturnBitfield9() ? 1 : 0) + (hasOrderModifiedReturnBitfield10() ? 1 : 0) + (hasOrderModifiedReturnBitfield11() ? 1 : 0) + (hasOrderModifiedReturnBitfield12() ? 1 : 0) + (hasOrderModifiedReturnBitfield13() ? 1 : 0) + (hasOrderModifiedReturnBitfield14() ? 1 : 0) + (hasOrderModifiedReturnBitfield15() ? 1 : 0) + (hasOrderModifiedReturnBitfield16() ? 1 : 0) + (hasOrderModifiedReturnBitfield17() ? 1 : 0) + (hasOrderModifiedReturnBitfield18() ? 1 : 0) + (hasOrderModifiedReturnBitfield19() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderModifiedReturnBitfield21()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderModifiedReturnBitfield21() {
        return numberOfReturnBitfields() >= 21L;
    }

    /**
     * BitSet OrderModified byte 21.
     *
     * @return the whole container; prefer the named bit accessors
     * @throws IllegalStateException when {@link #hasOrderModifiedReturnBitfield21()} says it is not on the wire
     */
    public byte orderModifiedReturnBitfield21() {
        if (!hasOrderModifiedReturnBitfield21()) {
            throw new IllegalStateException("Order Modified Return Bitfield 21 is not on the wire");
        }
        return buffer.getByte(offset + offsetOfOrderModifiedReturnBitfield21());
    }

    /**
     * Order Modified Return Bitfield 21 Reserved 1
     *
     * @return bit 0 of {@link #orderModifiedReturnBitfield21()}
     */
    public boolean orderModifiedReturnBitfield21OrderModifiedReturnBitfield21Reserved1() {
        return (orderModifiedReturnBitfield21() & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 21 Reserved 2
     *
     * @return bit 1 of {@link #orderModifiedReturnBitfield21()}
     */
    public boolean orderModifiedReturnBitfield21OrderModifiedReturnBitfield21Reserved2() {
        return ((orderModifiedReturnBitfield21() >>> 1) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 21 Reserved 4
     *
     * @return bit 2 of {@link #orderModifiedReturnBitfield21()}
     */
    public boolean orderModifiedReturnBitfield21OrderModifiedReturnBitfield21Reserved4() {
        return ((orderModifiedReturnBitfield21() >>> 2) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 21 Reserved 8
     *
     * @return bit 3 of {@link #orderModifiedReturnBitfield21()}
     */
    public boolean orderModifiedReturnBitfield21OrderModifiedReturnBitfield21Reserved8() {
        return ((orderModifiedReturnBitfield21() >>> 3) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 21 Reserved 16
     *
     * @return bit 4 of {@link #orderModifiedReturnBitfield21()}
     */
    public boolean orderModifiedReturnBitfield21OrderModifiedReturnBitfield21Reserved16() {
        return ((orderModifiedReturnBitfield21() >>> 4) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 21 Reserved 32
     *
     * @return bit 5 of {@link #orderModifiedReturnBitfield21()}
     */
    public boolean orderModifiedReturnBitfield21OrderModifiedReturnBitfield21Reserved32() {
        return ((orderModifiedReturnBitfield21() >>> 5) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 21 Reserved 64
     *
     * @return bit 6 of {@link #orderModifiedReturnBitfield21()}
     */
    public boolean orderModifiedReturnBitfield21OrderModifiedReturnBitfield21Reserved64() {
        return ((orderModifiedReturnBitfield21() >>> 6) & 1L) != 0L;
    }

    /**
     * Order Modified Return Bitfield 21 Reserved 128
     *
     * @return bit 7 of {@link #orderModifiedReturnBitfield21()}
     */
    public boolean orderModifiedReturnBitfield21OrderModifiedReturnBitfield21Reserved128() {
        return ((orderModifiedReturnBitfield21() >>> 7) & 1L) != 0L;
    }

    private int offsetOfOrderModifiedReturnBitfield21() {
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0) + (hasOrderModifiedReturnBitfield9() ? 1 : 0) + (hasOrderModifiedReturnBitfield10() ? 1 : 0) + (hasOrderModifiedReturnBitfield11() ? 1 : 0) + (hasOrderModifiedReturnBitfield12() ? 1 : 0) + (hasOrderModifiedReturnBitfield13() ? 1 : 0) + (hasOrderModifiedReturnBitfield14() ? 1 : 0) + (hasOrderModifiedReturnBitfield15() ? 1 : 0) + (hasOrderModifiedReturnBitfield16() ? 1 : 0) + (hasOrderModifiedReturnBitfield17() ? 1 : 0) + (hasOrderModifiedReturnBitfield18() ? 1 : 0) + (hasOrderModifiedReturnBitfield19() ? 1 : 0) + (hasOrderModifiedReturnBitfield20() ? 1 : 0);
    }

    /**
     * Gets whether {@link #side()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSide() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderModifiedReturnBitfield1() && orderModifiedReturnBitfield1OrderModifiedReturnBitfield1Side());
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
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0) + (hasOrderModifiedReturnBitfield9() ? 1 : 0) + (hasOrderModifiedReturnBitfield10() ? 1 : 0) + (hasOrderModifiedReturnBitfield11() ? 1 : 0) + (hasOrderModifiedReturnBitfield12() ? 1 : 0) + (hasOrderModifiedReturnBitfield13() ? 1 : 0) + (hasOrderModifiedReturnBitfield14() ? 1 : 0) + (hasOrderModifiedReturnBitfield15() ? 1 : 0) + (hasOrderModifiedReturnBitfield16() ? 1 : 0) + (hasOrderModifiedReturnBitfield17() ? 1 : 0) + (hasOrderModifiedReturnBitfield18() ? 1 : 0) + (hasOrderModifiedReturnBitfield19() ? 1 : 0) + (hasOrderModifiedReturnBitfield20() ? 1 : 0) + (hasOrderModifiedReturnBitfield21() ? 1 : 0);
    }

    /**
     * Gets whether {@link #priceLong()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPriceLong() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderModifiedReturnBitfield1() && orderModifiedReturnBitfield1OrderModifiedReturnBitfield1Price());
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
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0) + (hasOrderModifiedReturnBitfield9() ? 1 : 0) + (hasOrderModifiedReturnBitfield10() ? 1 : 0) + (hasOrderModifiedReturnBitfield11() ? 1 : 0) + (hasOrderModifiedReturnBitfield12() ? 1 : 0) + (hasOrderModifiedReturnBitfield13() ? 1 : 0) + (hasOrderModifiedReturnBitfield14() ? 1 : 0) + (hasOrderModifiedReturnBitfield15() ? 1 : 0) + (hasOrderModifiedReturnBitfield16() ? 1 : 0) + (hasOrderModifiedReturnBitfield17() ? 1 : 0) + (hasOrderModifiedReturnBitfield18() ? 1 : 0) + (hasOrderModifiedReturnBitfield19() ? 1 : 0) + (hasOrderModifiedReturnBitfield20() ? 1 : 0) + (hasOrderModifiedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0);
    }

    /**
     * Gets whether {@link #execInst()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasExecInst() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderModifiedReturnBitfield1() && orderModifiedReturnBitfield1OrderModifiedReturnBitfield1ExecInst());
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
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0) + (hasOrderModifiedReturnBitfield9() ? 1 : 0) + (hasOrderModifiedReturnBitfield10() ? 1 : 0) + (hasOrderModifiedReturnBitfield11() ? 1 : 0) + (hasOrderModifiedReturnBitfield12() ? 1 : 0) + (hasOrderModifiedReturnBitfield13() ? 1 : 0) + (hasOrderModifiedReturnBitfield14() ? 1 : 0) + (hasOrderModifiedReturnBitfield15() ? 1 : 0) + (hasOrderModifiedReturnBitfield16() ? 1 : 0) + (hasOrderModifiedReturnBitfield17() ? 1 : 0) + (hasOrderModifiedReturnBitfield18() ? 1 : 0) + (hasOrderModifiedReturnBitfield19() ? 1 : 0) + (hasOrderModifiedReturnBitfield20() ? 1 : 0) + (hasOrderModifiedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0);
    }

    /**
     * Gets whether {@link #ordType()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrdType() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderModifiedReturnBitfield1() && orderModifiedReturnBitfield1OrderModifiedReturnBitfield1OrdType());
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
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0) + (hasOrderModifiedReturnBitfield9() ? 1 : 0) + (hasOrderModifiedReturnBitfield10() ? 1 : 0) + (hasOrderModifiedReturnBitfield11() ? 1 : 0) + (hasOrderModifiedReturnBitfield12() ? 1 : 0) + (hasOrderModifiedReturnBitfield13() ? 1 : 0) + (hasOrderModifiedReturnBitfield14() ? 1 : 0) + (hasOrderModifiedReturnBitfield15() ? 1 : 0) + (hasOrderModifiedReturnBitfield16() ? 1 : 0) + (hasOrderModifiedReturnBitfield17() ? 1 : 0) + (hasOrderModifiedReturnBitfield18() ? 1 : 0) + (hasOrderModifiedReturnBitfield19() ? 1 : 0) + (hasOrderModifiedReturnBitfield20() ? 1 : 0) + (hasOrderModifiedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0);
    }

    /**
     * Gets whether {@link #timeInForce()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTimeInForce() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderModifiedReturnBitfield1() && orderModifiedReturnBitfield1OrderModifiedReturnBitfield1TimeInForce());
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
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0) + (hasOrderModifiedReturnBitfield9() ? 1 : 0) + (hasOrderModifiedReturnBitfield10() ? 1 : 0) + (hasOrderModifiedReturnBitfield11() ? 1 : 0) + (hasOrderModifiedReturnBitfield12() ? 1 : 0) + (hasOrderModifiedReturnBitfield13() ? 1 : 0) + (hasOrderModifiedReturnBitfield14() ? 1 : 0) + (hasOrderModifiedReturnBitfield15() ? 1 : 0) + (hasOrderModifiedReturnBitfield16() ? 1 : 0) + (hasOrderModifiedReturnBitfield17() ? 1 : 0) + (hasOrderModifiedReturnBitfield18() ? 1 : 0) + (hasOrderModifiedReturnBitfield19() ? 1 : 0) + (hasOrderModifiedReturnBitfield20() ? 1 : 0) + (hasOrderModifiedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0);
    }

    /**
     * Gets whether {@link #minQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMinQty() {
        return (numberOfReturnBitfields() >= 1L) && (hasOrderModifiedReturnBitfield1() && orderModifiedReturnBitfield1OrderModifiedReturnBitfield1MinQty());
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
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0) + (hasOrderModifiedReturnBitfield9() ? 1 : 0) + (hasOrderModifiedReturnBitfield10() ? 1 : 0) + (hasOrderModifiedReturnBitfield11() ? 1 : 0) + (hasOrderModifiedReturnBitfield12() ? 1 : 0) + (hasOrderModifiedReturnBitfield13() ? 1 : 0) + (hasOrderModifiedReturnBitfield14() ? 1 : 0) + (hasOrderModifiedReturnBitfield15() ? 1 : 0) + (hasOrderModifiedReturnBitfield16() ? 1 : 0) + (hasOrderModifiedReturnBitfield17() ? 1 : 0) + (hasOrderModifiedReturnBitfield18() ? 1 : 0) + (hasOrderModifiedReturnBitfield19() ? 1 : 0) + (hasOrderModifiedReturnBitfield20() ? 1 : 0) + (hasOrderModifiedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0);
    }

    /**
     * Gets whether {@link #symbolLong()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSymbolLong() {
        return (numberOfReturnBitfields() >= 2L) && (hasOrderModifiedReturnBitfield2() && orderModifiedReturnBitfield2OrderModifiedReturnBitfield2Symbol());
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
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0) + (hasOrderModifiedReturnBitfield9() ? 1 : 0) + (hasOrderModifiedReturnBitfield10() ? 1 : 0) + (hasOrderModifiedReturnBitfield11() ? 1 : 0) + (hasOrderModifiedReturnBitfield12() ? 1 : 0) + (hasOrderModifiedReturnBitfield13() ? 1 : 0) + (hasOrderModifiedReturnBitfield14() ? 1 : 0) + (hasOrderModifiedReturnBitfield15() ? 1 : 0) + (hasOrderModifiedReturnBitfield16() ? 1 : 0) + (hasOrderModifiedReturnBitfield17() ? 1 : 0) + (hasOrderModifiedReturnBitfield18() ? 1 : 0) + (hasOrderModifiedReturnBitfield19() ? 1 : 0) + (hasOrderModifiedReturnBitfield20() ? 1 : 0) + (hasOrderModifiedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0);
    }

    /**
     * Gets whether {@link #account()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAccount() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderModifiedReturnBitfield3() && orderModifiedReturnBitfield3OrderModifiedReturnBitfield3Account());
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
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0) + (hasOrderModifiedReturnBitfield9() ? 1 : 0) + (hasOrderModifiedReturnBitfield10() ? 1 : 0) + (hasOrderModifiedReturnBitfield11() ? 1 : 0) + (hasOrderModifiedReturnBitfield12() ? 1 : 0) + (hasOrderModifiedReturnBitfield13() ? 1 : 0) + (hasOrderModifiedReturnBitfield14() ? 1 : 0) + (hasOrderModifiedReturnBitfield15() ? 1 : 0) + (hasOrderModifiedReturnBitfield16() ? 1 : 0) + (hasOrderModifiedReturnBitfield17() ? 1 : 0) + (hasOrderModifiedReturnBitfield18() ? 1 : 0) + (hasOrderModifiedReturnBitfield19() ? 1 : 0) + (hasOrderModifiedReturnBitfield20() ? 1 : 0) + (hasOrderModifiedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0);
    }

    /**
     * Gets whether {@link #clearingFirm()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClearingFirm() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderModifiedReturnBitfield3() && orderModifiedReturnBitfield3OrderModifiedReturnBitfield3ClearingFirm());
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
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0) + (hasOrderModifiedReturnBitfield9() ? 1 : 0) + (hasOrderModifiedReturnBitfield10() ? 1 : 0) + (hasOrderModifiedReturnBitfield11() ? 1 : 0) + (hasOrderModifiedReturnBitfield12() ? 1 : 0) + (hasOrderModifiedReturnBitfield13() ? 1 : 0) + (hasOrderModifiedReturnBitfield14() ? 1 : 0) + (hasOrderModifiedReturnBitfield15() ? 1 : 0) + (hasOrderModifiedReturnBitfield16() ? 1 : 0) + (hasOrderModifiedReturnBitfield17() ? 1 : 0) + (hasOrderModifiedReturnBitfield18() ? 1 : 0) + (hasOrderModifiedReturnBitfield19() ? 1 : 0) + (hasOrderModifiedReturnBitfield20() ? 1 : 0) + (hasOrderModifiedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasAccount() ? 16 : 0);
    }

    /**
     * Gets whether {@link #clearingAccount()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasClearingAccount() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderModifiedReturnBitfield3() && orderModifiedReturnBitfield3OrderModifiedReturnBitfield3ClearingAccount());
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
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0) + (hasOrderModifiedReturnBitfield9() ? 1 : 0) + (hasOrderModifiedReturnBitfield10() ? 1 : 0) + (hasOrderModifiedReturnBitfield11() ? 1 : 0) + (hasOrderModifiedReturnBitfield12() ? 1 : 0) + (hasOrderModifiedReturnBitfield13() ? 1 : 0) + (hasOrderModifiedReturnBitfield14() ? 1 : 0) + (hasOrderModifiedReturnBitfield15() ? 1 : 0) + (hasOrderModifiedReturnBitfield16() ? 1 : 0) + (hasOrderModifiedReturnBitfield17() ? 1 : 0) + (hasOrderModifiedReturnBitfield18() ? 1 : 0) + (hasOrderModifiedReturnBitfield19() ? 1 : 0) + (hasOrderModifiedReturnBitfield20() ? 1 : 0) + (hasOrderModifiedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0);
    }

    /**
     * Gets whether {@link #displayIndicator()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasDisplayIndicator() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderModifiedReturnBitfield3() && orderModifiedReturnBitfield3OrderModifiedReturnBitfield3DisplayIndicator());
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
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0) + (hasOrderModifiedReturnBitfield9() ? 1 : 0) + (hasOrderModifiedReturnBitfield10() ? 1 : 0) + (hasOrderModifiedReturnBitfield11() ? 1 : 0) + (hasOrderModifiedReturnBitfield12() ? 1 : 0) + (hasOrderModifiedReturnBitfield13() ? 1 : 0) + (hasOrderModifiedReturnBitfield14() ? 1 : 0) + (hasOrderModifiedReturnBitfield15() ? 1 : 0) + (hasOrderModifiedReturnBitfield16() ? 1 : 0) + (hasOrderModifiedReturnBitfield17() ? 1 : 0) + (hasOrderModifiedReturnBitfield18() ? 1 : 0) + (hasOrderModifiedReturnBitfield19() ? 1 : 0) + (hasOrderModifiedReturnBitfield20() ? 1 : 0) + (hasOrderModifiedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0);
    }

    /**
     * Gets whether {@link #maxFloor()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMaxFloor() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderModifiedReturnBitfield3() && orderModifiedReturnBitfield3OrderModifiedReturnBitfield3MaxFloor());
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
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0) + (hasOrderModifiedReturnBitfield9() ? 1 : 0) + (hasOrderModifiedReturnBitfield10() ? 1 : 0) + (hasOrderModifiedReturnBitfield11() ? 1 : 0) + (hasOrderModifiedReturnBitfield12() ? 1 : 0) + (hasOrderModifiedReturnBitfield13() ? 1 : 0) + (hasOrderModifiedReturnBitfield14() ? 1 : 0) + (hasOrderModifiedReturnBitfield15() ? 1 : 0) + (hasOrderModifiedReturnBitfield16() ? 1 : 0) + (hasOrderModifiedReturnBitfield17() ? 1 : 0) + (hasOrderModifiedReturnBitfield18() ? 1 : 0) + (hasOrderModifiedReturnBitfield19() ? 1 : 0) + (hasOrderModifiedReturnBitfield20() ? 1 : 0) + (hasOrderModifiedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderQtyLong()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderQtyLong() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderModifiedReturnBitfield3() && orderModifiedReturnBitfield3OrderModifiedReturnBitfield3OrderQty());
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
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0) + (hasOrderModifiedReturnBitfield9() ? 1 : 0) + (hasOrderModifiedReturnBitfield10() ? 1 : 0) + (hasOrderModifiedReturnBitfield11() ? 1 : 0) + (hasOrderModifiedReturnBitfield12() ? 1 : 0) + (hasOrderModifiedReturnBitfield13() ? 1 : 0) + (hasOrderModifiedReturnBitfield14() ? 1 : 0) + (hasOrderModifiedReturnBitfield15() ? 1 : 0) + (hasOrderModifiedReturnBitfield16() ? 1 : 0) + (hasOrderModifiedReturnBitfield17() ? 1 : 0) + (hasOrderModifiedReturnBitfield18() ? 1 : 0) + (hasOrderModifiedReturnBitfield19() ? 1 : 0) + (hasOrderModifiedReturnBitfield20() ? 1 : 0) + (hasOrderModifiedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0);
    }

    /**
     * Gets whether {@link #preventMatch()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPreventMatch() {
        return (numberOfReturnBitfields() >= 3L) && (hasOrderModifiedReturnBitfield3() && orderModifiedReturnBitfield3OrderModifiedReturnBitfield3PreventMatch());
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
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0) + (hasOrderModifiedReturnBitfield9() ? 1 : 0) + (hasOrderModifiedReturnBitfield10() ? 1 : 0) + (hasOrderModifiedReturnBitfield11() ? 1 : 0) + (hasOrderModifiedReturnBitfield12() ? 1 : 0) + (hasOrderModifiedReturnBitfield13() ? 1 : 0) + (hasOrderModifiedReturnBitfield14() ? 1 : 0) + (hasOrderModifiedReturnBitfield15() ? 1 : 0) + (hasOrderModifiedReturnBitfield16() ? 1 : 0) + (hasOrderModifiedReturnBitfield17() ? 1 : 0) + (hasOrderModifiedReturnBitfield18() ? 1 : 0) + (hasOrderModifiedReturnBitfield19() ? 1 : 0) + (hasOrderModifiedReturnBitfield20() ? 1 : 0) + (hasOrderModifiedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0);
    }

    /**
     * Gets whether {@link #origClOrdId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrigClOrdId() {
        return (numberOfReturnBitfields() >= 5L) && (hasOrderModifiedReturnBitfield5() && orderModifiedReturnBitfield5OrderModifiedReturnBitfield5OrigClOrdId());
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
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0) + (hasOrderModifiedReturnBitfield9() ? 1 : 0) + (hasOrderModifiedReturnBitfield10() ? 1 : 0) + (hasOrderModifiedReturnBitfield11() ? 1 : 0) + (hasOrderModifiedReturnBitfield12() ? 1 : 0) + (hasOrderModifiedReturnBitfield13() ? 1 : 0) + (hasOrderModifiedReturnBitfield14() ? 1 : 0) + (hasOrderModifiedReturnBitfield15() ? 1 : 0) + (hasOrderModifiedReturnBitfield16() ? 1 : 0) + (hasOrderModifiedReturnBitfield17() ? 1 : 0) + (hasOrderModifiedReturnBitfield18() ? 1 : 0) + (hasOrderModifiedReturnBitfield19() ? 1 : 0) + (hasOrderModifiedReturnBitfield20() ? 1 : 0) + (hasOrderModifiedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0);
    }

    /**
     * Gets whether {@link #leavesQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLeavesQty() {
        return (numberOfReturnBitfields() >= 5L) && (hasOrderModifiedReturnBitfield5() && orderModifiedReturnBitfield5OrderModifiedReturnBitfield5LeavesQty());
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
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0) + (hasOrderModifiedReturnBitfield9() ? 1 : 0) + (hasOrderModifiedReturnBitfield10() ? 1 : 0) + (hasOrderModifiedReturnBitfield11() ? 1 : 0) + (hasOrderModifiedReturnBitfield12() ? 1 : 0) + (hasOrderModifiedReturnBitfield13() ? 1 : 0) + (hasOrderModifiedReturnBitfield14() ? 1 : 0) + (hasOrderModifiedReturnBitfield15() ? 1 : 0) + (hasOrderModifiedReturnBitfield16() ? 1 : 0) + (hasOrderModifiedReturnBitfield17() ? 1 : 0) + (hasOrderModifiedReturnBitfield18() ? 1 : 0) + (hasOrderModifiedReturnBitfield19() ? 1 : 0) + (hasOrderModifiedReturnBitfield20() ? 1 : 0) + (hasOrderModifiedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0);
    }

    /**
     * Gets whether {@link #lastShares()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLastShares() {
        return (numberOfReturnBitfields() >= 5L) && (hasOrderModifiedReturnBitfield5() && orderModifiedReturnBitfield5OrderModifiedReturnBitfield5LastShares());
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
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0) + (hasOrderModifiedReturnBitfield9() ? 1 : 0) + (hasOrderModifiedReturnBitfield10() ? 1 : 0) + (hasOrderModifiedReturnBitfield11() ? 1 : 0) + (hasOrderModifiedReturnBitfield12() ? 1 : 0) + (hasOrderModifiedReturnBitfield13() ? 1 : 0) + (hasOrderModifiedReturnBitfield14() ? 1 : 0) + (hasOrderModifiedReturnBitfield15() ? 1 : 0) + (hasOrderModifiedReturnBitfield16() ? 1 : 0) + (hasOrderModifiedReturnBitfield17() ? 1 : 0) + (hasOrderModifiedReturnBitfield18() ? 1 : 0) + (hasOrderModifiedReturnBitfield19() ? 1 : 0) + (hasOrderModifiedReturnBitfield20() ? 1 : 0) + (hasOrderModifiedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0);
    }

    /**
     * Gets whether {@link #lastPx()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasLastPx() {
        return (numberOfReturnBitfields() >= 5L) && (hasOrderModifiedReturnBitfield5() && orderModifiedReturnBitfield5OrderModifiedReturnBitfield5LastPx());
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
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0) + (hasOrderModifiedReturnBitfield9() ? 1 : 0) + (hasOrderModifiedReturnBitfield10() ? 1 : 0) + (hasOrderModifiedReturnBitfield11() ? 1 : 0) + (hasOrderModifiedReturnBitfield12() ? 1 : 0) + (hasOrderModifiedReturnBitfield13() ? 1 : 0) + (hasOrderModifiedReturnBitfield14() ? 1 : 0) + (hasOrderModifiedReturnBitfield15() ? 1 : 0) + (hasOrderModifiedReturnBitfield16() ? 1 : 0) + (hasOrderModifiedReturnBitfield17() ? 1 : 0) + (hasOrderModifiedReturnBitfield18() ? 1 : 0) + (hasOrderModifiedReturnBitfield19() ? 1 : 0) + (hasOrderModifiedReturnBitfield20() ? 1 : 0) + (hasOrderModifiedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0);
    }

    /**
     * Gets whether {@link #displayPrice()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasDisplayPrice() {
        return (numberOfReturnBitfields() >= 5L) && (hasOrderModifiedReturnBitfield5() && orderModifiedReturnBitfield5OrderModifiedReturnBitfield5DisplayPrice());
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
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0) + (hasOrderModifiedReturnBitfield9() ? 1 : 0) + (hasOrderModifiedReturnBitfield10() ? 1 : 0) + (hasOrderModifiedReturnBitfield11() ? 1 : 0) + (hasOrderModifiedReturnBitfield12() ? 1 : 0) + (hasOrderModifiedReturnBitfield13() ? 1 : 0) + (hasOrderModifiedReturnBitfield14() ? 1 : 0) + (hasOrderModifiedReturnBitfield15() ? 1 : 0) + (hasOrderModifiedReturnBitfield16() ? 1 : 0) + (hasOrderModifiedReturnBitfield17() ? 1 : 0) + (hasOrderModifiedReturnBitfield18() ? 1 : 0) + (hasOrderModifiedReturnBitfield19() ? 1 : 0) + (hasOrderModifiedReturnBitfield20() ? 1 : 0) + (hasOrderModifiedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0);
    }

    /**
     * Gets whether {@link #workingPrice()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasWorkingPrice() {
        return (numberOfReturnBitfields() >= 5L) && (hasOrderModifiedReturnBitfield5() && orderModifiedReturnBitfield5OrderModifiedReturnBitfield5WorkingPrice());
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
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0) + (hasOrderModifiedReturnBitfield9() ? 1 : 0) + (hasOrderModifiedReturnBitfield10() ? 1 : 0) + (hasOrderModifiedReturnBitfield11() ? 1 : 0) + (hasOrderModifiedReturnBitfield12() ? 1 : 0) + (hasOrderModifiedReturnBitfield13() ? 1 : 0) + (hasOrderModifiedReturnBitfield14() ? 1 : 0) + (hasOrderModifiedReturnBitfield15() ? 1 : 0) + (hasOrderModifiedReturnBitfield16() ? 1 : 0) + (hasOrderModifiedReturnBitfield17() ? 1 : 0) + (hasOrderModifiedReturnBitfield18() ? 1 : 0) + (hasOrderModifiedReturnBitfield19() ? 1 : 0) + (hasOrderModifiedReturnBitfield20() ? 1 : 0) + (hasOrderModifiedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0);
    }

    /**
     * Gets whether {@link #baseLiquidityIndicator()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasBaseLiquidityIndicator() {
        return (numberOfReturnBitfields() >= 5L) && (hasOrderModifiedReturnBitfield5() && orderModifiedReturnBitfield5OrderModifiedReturnBitfield5BaseLiquidityIndicator());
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
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0) + (hasOrderModifiedReturnBitfield9() ? 1 : 0) + (hasOrderModifiedReturnBitfield10() ? 1 : 0) + (hasOrderModifiedReturnBitfield11() ? 1 : 0) + (hasOrderModifiedReturnBitfield12() ? 1 : 0) + (hasOrderModifiedReturnBitfield13() ? 1 : 0) + (hasOrderModifiedReturnBitfield14() ? 1 : 0) + (hasOrderModifiedReturnBitfield15() ? 1 : 0) + (hasOrderModifiedReturnBitfield16() ? 1 : 0) + (hasOrderModifiedReturnBitfield17() ? 1 : 0) + (hasOrderModifiedReturnBitfield18() ? 1 : 0) + (hasOrderModifiedReturnBitfield19() ? 1 : 0) + (hasOrderModifiedReturnBitfield20() ? 1 : 0) + (hasOrderModifiedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0);
    }

    /**
     * Gets whether {@link #expireTime()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasExpireTime() {
        return (numberOfReturnBitfields() >= 5L) && (hasOrderModifiedReturnBitfield5() && orderModifiedReturnBitfield5OrderModifiedReturnBitfield5ExpireTime());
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
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0) + (hasOrderModifiedReturnBitfield9() ? 1 : 0) + (hasOrderModifiedReturnBitfield10() ? 1 : 0) + (hasOrderModifiedReturnBitfield11() ? 1 : 0) + (hasOrderModifiedReturnBitfield12() ? 1 : 0) + (hasOrderModifiedReturnBitfield13() ? 1 : 0) + (hasOrderModifiedReturnBitfield14() ? 1 : 0) + (hasOrderModifiedReturnBitfield15() ? 1 : 0) + (hasOrderModifiedReturnBitfield16() ? 1 : 0) + (hasOrderModifiedReturnBitfield17() ? 1 : 0) + (hasOrderModifiedReturnBitfield18() ? 1 : 0) + (hasOrderModifiedReturnBitfield19() ? 1 : 0) + (hasOrderModifiedReturnBitfield20() ? 1 : 0) + (hasOrderModifiedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0);
    }

    /**
     * Gets whether {@link #secondaryOrderId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasSecondaryOrderId() {
        return (numberOfReturnBitfields() >= 6L) && (hasOrderModifiedReturnBitfield6() && orderModifiedReturnBitfield6OrderModifiedReturnBitfield6SecondaryOrderId());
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
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0) + (hasOrderModifiedReturnBitfield9() ? 1 : 0) + (hasOrderModifiedReturnBitfield10() ? 1 : 0) + (hasOrderModifiedReturnBitfield11() ? 1 : 0) + (hasOrderModifiedReturnBitfield12() ? 1 : 0) + (hasOrderModifiedReturnBitfield13() ? 1 : 0) + (hasOrderModifiedReturnBitfield14() ? 1 : 0) + (hasOrderModifiedReturnBitfield15() ? 1 : 0) + (hasOrderModifiedReturnBitfield16() ? 1 : 0) + (hasOrderModifiedReturnBitfield17() ? 1 : 0) + (hasOrderModifiedReturnBitfield18() ? 1 : 0) + (hasOrderModifiedReturnBitfield19() ? 1 : 0) + (hasOrderModifiedReturnBitfield20() ? 1 : 0) + (hasOrderModifiedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0);
    }

    /**
     * Gets whether {@link #contraCapacity()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasContraCapacity() {
        return (numberOfReturnBitfields() >= 6L) && (hasOrderModifiedReturnBitfield6() && orderModifiedReturnBitfield6OrderModifiedReturnBitfield6ContraCapacity());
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
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0) + (hasOrderModifiedReturnBitfield9() ? 1 : 0) + (hasOrderModifiedReturnBitfield10() ? 1 : 0) + (hasOrderModifiedReturnBitfield11() ? 1 : 0) + (hasOrderModifiedReturnBitfield12() ? 1 : 0) + (hasOrderModifiedReturnBitfield13() ? 1 : 0) + (hasOrderModifiedReturnBitfield14() ? 1 : 0) + (hasOrderModifiedReturnBitfield15() ? 1 : 0) + (hasOrderModifiedReturnBitfield16() ? 1 : 0) + (hasOrderModifiedReturnBitfield17() ? 1 : 0) + (hasOrderModifiedReturnBitfield18() ? 1 : 0) + (hasOrderModifiedReturnBitfield19() ? 1 : 0) + (hasOrderModifiedReturnBitfield20() ? 1 : 0) + (hasOrderModifiedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0);
    }

    /**
     * Gets whether {@link #attributedQuote()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAttributedQuote() {
        return (numberOfReturnBitfields() >= 6L) && (hasOrderModifiedReturnBitfield6() && orderModifiedReturnBitfield6OrderModifiedReturnBitfield6AttributedQuote());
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
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0) + (hasOrderModifiedReturnBitfield9() ? 1 : 0) + (hasOrderModifiedReturnBitfield10() ? 1 : 0) + (hasOrderModifiedReturnBitfield11() ? 1 : 0) + (hasOrderModifiedReturnBitfield12() ? 1 : 0) + (hasOrderModifiedReturnBitfield13() ? 1 : 0) + (hasOrderModifiedReturnBitfield14() ? 1 : 0) + (hasOrderModifiedReturnBitfield15() ? 1 : 0) + (hasOrderModifiedReturnBitfield16() ? 1 : 0) + (hasOrderModifiedReturnBitfield17() ? 1 : 0) + (hasOrderModifiedReturnBitfield18() ? 1 : 0) + (hasOrderModifiedReturnBitfield19() ? 1 : 0) + (hasOrderModifiedReturnBitfield20() ? 1 : 0) + (hasOrderModifiedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0);
    }

    /**
     * Gets whether {@link #echoText()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasEchoText() {
        return (numberOfReturnBitfields() >= 8L) && (hasOrderModifiedReturnBitfield8() && orderModifiedReturnBitfield8OrderModifiedReturnBitfield8EchoText());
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
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0) + (hasOrderModifiedReturnBitfield9() ? 1 : 0) + (hasOrderModifiedReturnBitfield10() ? 1 : 0) + (hasOrderModifiedReturnBitfield11() ? 1 : 0) + (hasOrderModifiedReturnBitfield12() ? 1 : 0) + (hasOrderModifiedReturnBitfield13() ? 1 : 0) + (hasOrderModifiedReturnBitfield14() ? 1 : 0) + (hasOrderModifiedReturnBitfield15() ? 1 : 0) + (hasOrderModifiedReturnBitfield16() ? 1 : 0) + (hasOrderModifiedReturnBitfield17() ? 1 : 0) + (hasOrderModifiedReturnBitfield18() ? 1 : 0) + (hasOrderModifiedReturnBitfield19() ? 1 : 0) + (hasOrderModifiedReturnBitfield20() ? 1 : 0) + (hasOrderModifiedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0);
    }

    /**
     * Gets whether {@link #stopPx()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasStopPx() {
        return (numberOfReturnBitfields() >= 8L) && (hasOrderModifiedReturnBitfield8() && orderModifiedReturnBitfield8OrderModifiedReturnBitfield8StopPx());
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
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0) + (hasOrderModifiedReturnBitfield9() ? 1 : 0) + (hasOrderModifiedReturnBitfield10() ? 1 : 0) + (hasOrderModifiedReturnBitfield11() ? 1 : 0) + (hasOrderModifiedReturnBitfield12() ? 1 : 0) + (hasOrderModifiedReturnBitfield13() ? 1 : 0) + (hasOrderModifiedReturnBitfield14() ? 1 : 0) + (hasOrderModifiedReturnBitfield15() ? 1 : 0) + (hasOrderModifiedReturnBitfield16() ? 1 : 0) + (hasOrderModifiedReturnBitfield17() ? 1 : 0) + (hasOrderModifiedReturnBitfield18() ? 1 : 0) + (hasOrderModifiedReturnBitfield19() ? 1 : 0) + (hasOrderModifiedReturnBitfield20() ? 1 : 0) + (hasOrderModifiedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0);
    }

    /**
     * Gets whether {@link #routingInst()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasRoutingInst() {
        return (numberOfReturnBitfields() >= 8L) && (hasOrderModifiedReturnBitfield8() && orderModifiedReturnBitfield8OrderModifiedReturnBitfield8RoutingInst());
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
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0) + (hasOrderModifiedReturnBitfield9() ? 1 : 0) + (hasOrderModifiedReturnBitfield10() ? 1 : 0) + (hasOrderModifiedReturnBitfield11() ? 1 : 0) + (hasOrderModifiedReturnBitfield12() ? 1 : 0) + (hasOrderModifiedReturnBitfield13() ? 1 : 0) + (hasOrderModifiedReturnBitfield14() ? 1 : 0) + (hasOrderModifiedReturnBitfield15() ? 1 : 0) + (hasOrderModifiedReturnBitfield16() ? 1 : 0) + (hasOrderModifiedReturnBitfield17() ? 1 : 0) + (hasOrderModifiedReturnBitfield18() ? 1 : 0) + (hasOrderModifiedReturnBitfield19() ? 1 : 0) + (hasOrderModifiedReturnBitfield20() ? 1 : 0) + (hasOrderModifiedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0);
    }

    /**
     * Gets whether {@link #routStrategy()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasRoutStrategy() {
        return (numberOfReturnBitfields() >= 8L) && (hasOrderModifiedReturnBitfield8() && orderModifiedReturnBitfield8OrderModifiedReturnBitfield8RoutStrategy());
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
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0) + (hasOrderModifiedReturnBitfield9() ? 1 : 0) + (hasOrderModifiedReturnBitfield10() ? 1 : 0) + (hasOrderModifiedReturnBitfield11() ? 1 : 0) + (hasOrderModifiedReturnBitfield12() ? 1 : 0) + (hasOrderModifiedReturnBitfield13() ? 1 : 0) + (hasOrderModifiedReturnBitfield14() ? 1 : 0) + (hasOrderModifiedReturnBitfield15() ? 1 : 0) + (hasOrderModifiedReturnBitfield16() ? 1 : 0) + (hasOrderModifiedReturnBitfield17() ? 1 : 0) + (hasOrderModifiedReturnBitfield18() ? 1 : 0) + (hasOrderModifiedReturnBitfield19() ? 1 : 0) + (hasOrderModifiedReturnBitfield20() ? 1 : 0) + (hasOrderModifiedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0);
    }

    /**
     * Gets whether {@link #routeDeliveryMethod()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasRouteDeliveryMethod() {
        return (numberOfReturnBitfields() >= 8L) && (hasOrderModifiedReturnBitfield8() && orderModifiedReturnBitfield8OrderModifiedReturnBitfield8RouteDeliveryMethod());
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
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0) + (hasOrderModifiedReturnBitfield9() ? 1 : 0) + (hasOrderModifiedReturnBitfield10() ? 1 : 0) + (hasOrderModifiedReturnBitfield11() ? 1 : 0) + (hasOrderModifiedReturnBitfield12() ? 1 : 0) + (hasOrderModifiedReturnBitfield13() ? 1 : 0) + (hasOrderModifiedReturnBitfield14() ? 1 : 0) + (hasOrderModifiedReturnBitfield15() ? 1 : 0) + (hasOrderModifiedReturnBitfield16() ? 1 : 0) + (hasOrderModifiedReturnBitfield17() ? 1 : 0) + (hasOrderModifiedReturnBitfield18() ? 1 : 0) + (hasOrderModifiedReturnBitfield19() ? 1 : 0) + (hasOrderModifiedReturnBitfield20() ? 1 : 0) + (hasOrderModifiedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0);
    }

    /**
     * Gets whether {@link #exDestination()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasExDestination() {
        return (numberOfReturnBitfields() >= 8L) && (hasOrderModifiedReturnBitfield8() && orderModifiedReturnBitfield8OrderModifiedReturnBitfield8ExDestination());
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
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0) + (hasOrderModifiedReturnBitfield9() ? 1 : 0) + (hasOrderModifiedReturnBitfield10() ? 1 : 0) + (hasOrderModifiedReturnBitfield11() ? 1 : 0) + (hasOrderModifiedReturnBitfield12() ? 1 : 0) + (hasOrderModifiedReturnBitfield13() ? 1 : 0) + (hasOrderModifiedReturnBitfield14() ? 1 : 0) + (hasOrderModifiedReturnBitfield15() ? 1 : 0) + (hasOrderModifiedReturnBitfield16() ? 1 : 0) + (hasOrderModifiedReturnBitfield17() ? 1 : 0) + (hasOrderModifiedReturnBitfield18() ? 1 : 0) + (hasOrderModifiedReturnBitfield19() ? 1 : 0) + (hasOrderModifiedReturnBitfield20() ? 1 : 0) + (hasOrderModifiedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0);
    }

    /**
     * Gets whether {@link #marketingFeeCode()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMarketingFeeCode() {
        return (numberOfReturnBitfields() >= 9L) && (hasOrderModifiedReturnBitfield9() && orderModifiedReturnBitfield9OrderModifiedReturnBitfield9MarketingFeeCode());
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
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0) + (hasOrderModifiedReturnBitfield9() ? 1 : 0) + (hasOrderModifiedReturnBitfield10() ? 1 : 0) + (hasOrderModifiedReturnBitfield11() ? 1 : 0) + (hasOrderModifiedReturnBitfield12() ? 1 : 0) + (hasOrderModifiedReturnBitfield13() ? 1 : 0) + (hasOrderModifiedReturnBitfield14() ? 1 : 0) + (hasOrderModifiedReturnBitfield15() ? 1 : 0) + (hasOrderModifiedReturnBitfield16() ? 1 : 0) + (hasOrderModifiedReturnBitfield17() ? 1 : 0) + (hasOrderModifiedReturnBitfield18() ? 1 : 0) + (hasOrderModifiedReturnBitfield19() ? 1 : 0) + (hasOrderModifiedReturnBitfield20() ? 1 : 0) + (hasOrderModifiedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0);
    }

    /**
     * Gets whether {@link #targetPartyId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTargetPartyId() {
        return (numberOfReturnBitfields() >= 9L) && (hasOrderModifiedReturnBitfield9() && orderModifiedReturnBitfield9OrderModifiedReturnBitfield9TargetPartyId());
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
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0) + (hasOrderModifiedReturnBitfield9() ? 1 : 0) + (hasOrderModifiedReturnBitfield10() ? 1 : 0) + (hasOrderModifiedReturnBitfield11() ? 1 : 0) + (hasOrderModifiedReturnBitfield12() ? 1 : 0) + (hasOrderModifiedReturnBitfield13() ? 1 : 0) + (hasOrderModifiedReturnBitfield14() ? 1 : 0) + (hasOrderModifiedReturnBitfield15() ? 1 : 0) + (hasOrderModifiedReturnBitfield16() ? 1 : 0) + (hasOrderModifiedReturnBitfield17() ? 1 : 0) + (hasOrderModifiedReturnBitfield18() ? 1 : 0) + (hasOrderModifiedReturnBitfield19() ? 1 : 0) + (hasOrderModifiedReturnBitfield20() ? 1 : 0) + (hasOrderModifiedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0);
    }

    /**
     * Gets whether {@link #auctionId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAuctionId() {
        return (numberOfReturnBitfields() >= 9L) && (hasOrderModifiedReturnBitfield9() && orderModifiedReturnBitfield9OrderModifiedReturnBitfield9AuctionId());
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
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0) + (hasOrderModifiedReturnBitfield9() ? 1 : 0) + (hasOrderModifiedReturnBitfield10() ? 1 : 0) + (hasOrderModifiedReturnBitfield11() ? 1 : 0) + (hasOrderModifiedReturnBitfield12() ? 1 : 0) + (hasOrderModifiedReturnBitfield13() ? 1 : 0) + (hasOrderModifiedReturnBitfield14() ? 1 : 0) + (hasOrderModifiedReturnBitfield15() ? 1 : 0) + (hasOrderModifiedReturnBitfield16() ? 1 : 0) + (hasOrderModifiedReturnBitfield17() ? 1 : 0) + (hasOrderModifiedReturnBitfield18() ? 1 : 0) + (hasOrderModifiedReturnBitfield19() ? 1 : 0) + (hasOrderModifiedReturnBitfield20() ? 1 : 0) + (hasOrderModifiedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0);
    }

    /**
     * Gets whether {@link #cmtaNumber()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCmtaNumber() {
        return (numberOfReturnBitfields() >= 9L) && (hasOrderModifiedReturnBitfield9() && orderModifiedReturnBitfield9OrderModifiedReturnBitfield9CmtaNumber());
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
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0) + (hasOrderModifiedReturnBitfield9() ? 1 : 0) + (hasOrderModifiedReturnBitfield10() ? 1 : 0) + (hasOrderModifiedReturnBitfield11() ? 1 : 0) + (hasOrderModifiedReturnBitfield12() ? 1 : 0) + (hasOrderModifiedReturnBitfield13() ? 1 : 0) + (hasOrderModifiedReturnBitfield14() ? 1 : 0) + (hasOrderModifiedReturnBitfield15() ? 1 : 0) + (hasOrderModifiedReturnBitfield16() ? 1 : 0) + (hasOrderModifiedReturnBitfield17() ? 1 : 0) + (hasOrderModifiedReturnBitfield18() ? 1 : 0) + (hasOrderModifiedReturnBitfield19() ? 1 : 0) + (hasOrderModifiedReturnBitfield20() ? 1 : 0) + (hasOrderModifiedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0);
    }

    /**
     * Gets whether {@link #crossId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCrossId() {
        return (numberOfReturnBitfields() >= 10L) && (hasOrderModifiedReturnBitfield10() && orderModifiedReturnBitfield10OrderModifiedReturnBitfield10CrossId());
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
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0) + (hasOrderModifiedReturnBitfield9() ? 1 : 0) + (hasOrderModifiedReturnBitfield10() ? 1 : 0) + (hasOrderModifiedReturnBitfield11() ? 1 : 0) + (hasOrderModifiedReturnBitfield12() ? 1 : 0) + (hasOrderModifiedReturnBitfield13() ? 1 : 0) + (hasOrderModifiedReturnBitfield14() ? 1 : 0) + (hasOrderModifiedReturnBitfield15() ? 1 : 0) + (hasOrderModifiedReturnBitfield16() ? 1 : 0) + (hasOrderModifiedReturnBitfield17() ? 1 : 0) + (hasOrderModifiedReturnBitfield18() ? 1 : 0) + (hasOrderModifiedReturnBitfield19() ? 1 : 0) + (hasOrderModifiedReturnBitfield20() ? 1 : 0) + (hasOrderModifiedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0);
    }

    /**
     * Gets whether {@link #allocQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasAllocQty() {
        return (numberOfReturnBitfields() >= 10L) && (hasOrderModifiedReturnBitfield10() && orderModifiedReturnBitfield10OrderModifiedReturnBitfield10AllocQty());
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
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0) + (hasOrderModifiedReturnBitfield9() ? 1 : 0) + (hasOrderModifiedReturnBitfield10() ? 1 : 0) + (hasOrderModifiedReturnBitfield11() ? 1 : 0) + (hasOrderModifiedReturnBitfield12() ? 1 : 0) + (hasOrderModifiedReturnBitfield13() ? 1 : 0) + (hasOrderModifiedReturnBitfield14() ? 1 : 0) + (hasOrderModifiedReturnBitfield15() ? 1 : 0) + (hasOrderModifiedReturnBitfield16() ? 1 : 0) + (hasOrderModifiedReturnBitfield17() ? 1 : 0) + (hasOrderModifiedReturnBitfield18() ? 1 : 0) + (hasOrderModifiedReturnBitfield19() ? 1 : 0) + (hasOrderModifiedReturnBitfield20() ? 1 : 0) + (hasOrderModifiedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0);
    }

    /**
     * Gets whether {@link #giveUpFirmId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasGiveUpFirmId() {
        return (numberOfReturnBitfields() >= 10L) && (hasOrderModifiedReturnBitfield10() && orderModifiedReturnBitfield10OrderModifiedReturnBitfield10GiveUpFirmId());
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
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0) + (hasOrderModifiedReturnBitfield9() ? 1 : 0) + (hasOrderModifiedReturnBitfield10() ? 1 : 0) + (hasOrderModifiedReturnBitfield11() ? 1 : 0) + (hasOrderModifiedReturnBitfield12() ? 1 : 0) + (hasOrderModifiedReturnBitfield13() ? 1 : 0) + (hasOrderModifiedReturnBitfield14() ? 1 : 0) + (hasOrderModifiedReturnBitfield15() ? 1 : 0) + (hasOrderModifiedReturnBitfield16() ? 1 : 0) + (hasOrderModifiedReturnBitfield17() ? 1 : 0) + (hasOrderModifiedReturnBitfield18() ? 1 : 0) + (hasOrderModifiedReturnBitfield19() ? 1 : 0) + (hasOrderModifiedReturnBitfield20() ? 1 : 0) + (hasOrderModifiedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0);
    }

    /**
     * Gets whether {@link #routingFirmId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasRoutingFirmId() {
        return (numberOfReturnBitfields() >= 10L) && (hasOrderModifiedReturnBitfield10() && orderModifiedReturnBitfield10OrderModifiedReturnBitfield10RoutingFirmId());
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
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0) + (hasOrderModifiedReturnBitfield9() ? 1 : 0) + (hasOrderModifiedReturnBitfield10() ? 1 : 0) + (hasOrderModifiedReturnBitfield11() ? 1 : 0) + (hasOrderModifiedReturnBitfield12() ? 1 : 0) + (hasOrderModifiedReturnBitfield13() ? 1 : 0) + (hasOrderModifiedReturnBitfield14() ? 1 : 0) + (hasOrderModifiedReturnBitfield15() ? 1 : 0) + (hasOrderModifiedReturnBitfield16() ? 1 : 0) + (hasOrderModifiedReturnBitfield17() ? 1 : 0) + (hasOrderModifiedReturnBitfield18() ? 1 : 0) + (hasOrderModifiedReturnBitfield19() ? 1 : 0) + (hasOrderModifiedReturnBitfield20() ? 1 : 0) + (hasOrderModifiedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0);
    }

    /**
     * Gets whether {@link #crossExclusionIndicator()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCrossExclusionIndicator() {
        return (numberOfReturnBitfields() >= 10L) && (hasOrderModifiedReturnBitfield10() && orderModifiedReturnBitfield10OrderModifiedReturnBitfield10CrossExclusionIndicator());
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
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0) + (hasOrderModifiedReturnBitfield9() ? 1 : 0) + (hasOrderModifiedReturnBitfield10() ? 1 : 0) + (hasOrderModifiedReturnBitfield11() ? 1 : 0) + (hasOrderModifiedReturnBitfield12() ? 1 : 0) + (hasOrderModifiedReturnBitfield13() ? 1 : 0) + (hasOrderModifiedReturnBitfield14() ? 1 : 0) + (hasOrderModifiedReturnBitfield15() ? 1 : 0) + (hasOrderModifiedReturnBitfield16() ? 1 : 0) + (hasOrderModifiedReturnBitfield17() ? 1 : 0) + (hasOrderModifiedReturnBitfield18() ? 1 : 0) + (hasOrderModifiedReturnBitfield19() ? 1 : 0) + (hasOrderModifiedReturnBitfield20() ? 1 : 0) + (hasOrderModifiedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0);
    }

    /**
     * Gets whether {@link #frequentTraderId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasFrequentTraderId() {
        return (numberOfReturnBitfields() >= 16L) && (hasOrderModifiedReturnBitfield16() && orderModifiedReturnBitfield16OrderModifiedReturnBitfield16FrequentTraderId());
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
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0) + (hasOrderModifiedReturnBitfield9() ? 1 : 0) + (hasOrderModifiedReturnBitfield10() ? 1 : 0) + (hasOrderModifiedReturnBitfield11() ? 1 : 0) + (hasOrderModifiedReturnBitfield12() ? 1 : 0) + (hasOrderModifiedReturnBitfield13() ? 1 : 0) + (hasOrderModifiedReturnBitfield14() ? 1 : 0) + (hasOrderModifiedReturnBitfield15() ? 1 : 0) + (hasOrderModifiedReturnBitfield16() ? 1 : 0) + (hasOrderModifiedReturnBitfield17() ? 1 : 0) + (hasOrderModifiedReturnBitfield18() ? 1 : 0) + (hasOrderModifiedReturnBitfield19() ? 1 : 0) + (hasOrderModifiedReturnBitfield20() ? 1 : 0) + (hasOrderModifiedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0);
    }

    /**
     * Gets whether {@link #comboOrder()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasComboOrder() {
        return (numberOfReturnBitfields() >= 16L) && (hasOrderModifiedReturnBitfield16() && orderModifiedReturnBitfield16OrderModifiedReturnBitfield16ComboOrder());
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
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0) + (hasOrderModifiedReturnBitfield9() ? 1 : 0) + (hasOrderModifiedReturnBitfield10() ? 1 : 0) + (hasOrderModifiedReturnBitfield11() ? 1 : 0) + (hasOrderModifiedReturnBitfield12() ? 1 : 0) + (hasOrderModifiedReturnBitfield13() ? 1 : 0) + (hasOrderModifiedReturnBitfield14() ? 1 : 0) + (hasOrderModifiedReturnBitfield15() ? 1 : 0) + (hasOrderModifiedReturnBitfield16() ? 1 : 0) + (hasOrderModifiedReturnBitfield17() ? 1 : 0) + (hasOrderModifiedReturnBitfield18() ? 1 : 0) + (hasOrderModifiedReturnBitfield19() ? 1 : 0) + (hasOrderModifiedReturnBitfield20() ? 1 : 0) + (hasOrderModifiedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasFrequentTraderId() ? 6 : 0);
    }

    /**
     * Gets whether {@link #compression()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasCompression() {
        return (numberOfReturnBitfields() >= 16L) && (hasOrderModifiedReturnBitfield16() && orderModifiedReturnBitfield16OrderModifiedReturnBitfield16Compression());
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
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0) + (hasOrderModifiedReturnBitfield9() ? 1 : 0) + (hasOrderModifiedReturnBitfield10() ? 1 : 0) + (hasOrderModifiedReturnBitfield11() ? 1 : 0) + (hasOrderModifiedReturnBitfield12() ? 1 : 0) + (hasOrderModifiedReturnBitfield13() ? 1 : 0) + (hasOrderModifiedReturnBitfield14() ? 1 : 0) + (hasOrderModifiedReturnBitfield15() ? 1 : 0) + (hasOrderModifiedReturnBitfield16() ? 1 : 0) + (hasOrderModifiedReturnBitfield17() ? 1 : 0) + (hasOrderModifiedReturnBitfield18() ? 1 : 0) + (hasOrderModifiedReturnBitfield19() ? 1 : 0) + (hasOrderModifiedReturnBitfield20() ? 1 : 0) + (hasOrderModifiedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasComboOrder() ? 1 : 0);
    }

    /**
     * Gets whether {@link #floorDestination()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasFloorDestination() {
        return (numberOfReturnBitfields() >= 16L) && (hasOrderModifiedReturnBitfield16() && orderModifiedReturnBitfield16OrderModifiedReturnBitfield16FloorDestination());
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
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0) + (hasOrderModifiedReturnBitfield9() ? 1 : 0) + (hasOrderModifiedReturnBitfield10() ? 1 : 0) + (hasOrderModifiedReturnBitfield11() ? 1 : 0) + (hasOrderModifiedReturnBitfield12() ? 1 : 0) + (hasOrderModifiedReturnBitfield13() ? 1 : 0) + (hasOrderModifiedReturnBitfield14() ? 1 : 0) + (hasOrderModifiedReturnBitfield15() ? 1 : 0) + (hasOrderModifiedReturnBitfield16() ? 1 : 0) + (hasOrderModifiedReturnBitfield17() ? 1 : 0) + (hasOrderModifiedReturnBitfield18() ? 1 : 0) + (hasOrderModifiedReturnBitfield19() ? 1 : 0) + (hasOrderModifiedReturnBitfield20() ? 1 : 0) + (hasOrderModifiedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0);
    }

    /**
     * Gets whether {@link #floorRoutingInst()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasFloorRoutingInst() {
        return (numberOfReturnBitfields() >= 16L) && (hasOrderModifiedReturnBitfield16() && orderModifiedReturnBitfield16OrderModifiedReturnBitfield16FloorRoutingInst());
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
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0) + (hasOrderModifiedReturnBitfield9() ? 1 : 0) + (hasOrderModifiedReturnBitfield10() ? 1 : 0) + (hasOrderModifiedReturnBitfield11() ? 1 : 0) + (hasOrderModifiedReturnBitfield12() ? 1 : 0) + (hasOrderModifiedReturnBitfield13() ? 1 : 0) + (hasOrderModifiedReturnBitfield14() ? 1 : 0) + (hasOrderModifiedReturnBitfield15() ? 1 : 0) + (hasOrderModifiedReturnBitfield16() ? 1 : 0) + (hasOrderModifiedReturnBitfield17() ? 1 : 0) + (hasOrderModifiedReturnBitfield18() ? 1 : 0) + (hasOrderModifiedReturnBitfield19() ? 1 : 0) + (hasOrderModifiedReturnBitfield20() ? 1 : 0) + (hasOrderModifiedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0) + (hasFloorDestination() ? 4 : 0);
    }

    /**
     * Gets whether {@link #multiClassSprd()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasMultiClassSprd() {
        return (numberOfReturnBitfields() >= 16L) && (hasOrderModifiedReturnBitfield16() && orderModifiedReturnBitfield16OrderModifiedReturnBitfield16MultiClassSprd());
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
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0) + (hasOrderModifiedReturnBitfield9() ? 1 : 0) + (hasOrderModifiedReturnBitfield10() ? 1 : 0) + (hasOrderModifiedReturnBitfield11() ? 1 : 0) + (hasOrderModifiedReturnBitfield12() ? 1 : 0) + (hasOrderModifiedReturnBitfield13() ? 1 : 0) + (hasOrderModifiedReturnBitfield14() ? 1 : 0) + (hasOrderModifiedReturnBitfield15() ? 1 : 0) + (hasOrderModifiedReturnBitfield16() ? 1 : 0) + (hasOrderModifiedReturnBitfield17() ? 1 : 0) + (hasOrderModifiedReturnBitfield18() ? 1 : 0) + (hasOrderModifiedReturnBitfield19() ? 1 : 0) + (hasOrderModifiedReturnBitfield20() ? 1 : 0) + (hasOrderModifiedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0) + (hasFloorDestination() ? 4 : 0) + (hasFloorRoutingInst() ? 1 : 0);
    }

    /**
     * Gets whether {@link #orderOrigin()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderOrigin() {
        return (numberOfReturnBitfields() >= 16L) && (hasOrderModifiedReturnBitfield16() && orderModifiedReturnBitfield16OrderModifiedReturnBitfield16OrderOrigin());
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
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0) + (hasOrderModifiedReturnBitfield9() ? 1 : 0) + (hasOrderModifiedReturnBitfield10() ? 1 : 0) + (hasOrderModifiedReturnBitfield11() ? 1 : 0) + (hasOrderModifiedReturnBitfield12() ? 1 : 0) + (hasOrderModifiedReturnBitfield13() ? 1 : 0) + (hasOrderModifiedReturnBitfield14() ? 1 : 0) + (hasOrderModifiedReturnBitfield15() ? 1 : 0) + (hasOrderModifiedReturnBitfield16() ? 1 : 0) + (hasOrderModifiedReturnBitfield17() ? 1 : 0) + (hasOrderModifiedReturnBitfield18() ? 1 : 0) + (hasOrderModifiedReturnBitfield19() ? 1 : 0) + (hasOrderModifiedReturnBitfield20() ? 1 : 0) + (hasOrderModifiedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0) + (hasFloorDestination() ? 4 : 0) + (hasFloorRoutingInst() ? 1 : 0) + (hasMultiClassSprd() ? 1 : 0);
    }

    /**
     * Gets whether {@link #priceType()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasPriceType() {
        return (numberOfReturnBitfields() >= 17L) && (hasOrderModifiedReturnBitfield17() && orderModifiedReturnBitfield17OrderModifiedReturnBitfield17PriceType());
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
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0) + (hasOrderModifiedReturnBitfield9() ? 1 : 0) + (hasOrderModifiedReturnBitfield10() ? 1 : 0) + (hasOrderModifiedReturnBitfield11() ? 1 : 0) + (hasOrderModifiedReturnBitfield12() ? 1 : 0) + (hasOrderModifiedReturnBitfield13() ? 1 : 0) + (hasOrderModifiedReturnBitfield14() ? 1 : 0) + (hasOrderModifiedReturnBitfield15() ? 1 : 0) + (hasOrderModifiedReturnBitfield16() ? 1 : 0) + (hasOrderModifiedReturnBitfield17() ? 1 : 0) + (hasOrderModifiedReturnBitfield18() ? 1 : 0) + (hasOrderModifiedReturnBitfield19() ? 1 : 0) + (hasOrderModifiedReturnBitfield20() ? 1 : 0) + (hasOrderModifiedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0) + (hasFloorDestination() ? 4 : 0) + (hasFloorRoutingInst() ? 1 : 0) + (hasMultiClassSprd() ? 1 : 0) + (hasOrderOrigin() ? 3 : 0);
    }

    /**
     * Gets whether {@link #strategyId()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasStrategyId() {
        return (numberOfReturnBitfields() >= 17L) && (hasOrderModifiedReturnBitfield17() && orderModifiedReturnBitfield17OrderModifiedReturnBitfield17StrategyId());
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
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0) + (hasOrderModifiedReturnBitfield9() ? 1 : 0) + (hasOrderModifiedReturnBitfield10() ? 1 : 0) + (hasOrderModifiedReturnBitfield11() ? 1 : 0) + (hasOrderModifiedReturnBitfield12() ? 1 : 0) + (hasOrderModifiedReturnBitfield13() ? 1 : 0) + (hasOrderModifiedReturnBitfield14() ? 1 : 0) + (hasOrderModifiedReturnBitfield15() ? 1 : 0) + (hasOrderModifiedReturnBitfield16() ? 1 : 0) + (hasOrderModifiedReturnBitfield17() ? 1 : 0) + (hasOrderModifiedReturnBitfield18() ? 1 : 0) + (hasOrderModifiedReturnBitfield19() ? 1 : 0) + (hasOrderModifiedReturnBitfield20() ? 1 : 0) + (hasOrderModifiedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0) + (hasFloorDestination() ? 4 : 0) + (hasFloorRoutingInst() ? 1 : 0) + (hasMultiClassSprd() ? 1 : 0) + (hasOrderOrigin() ? 3 : 0) + (hasPriceType() ? 1 : 0);
    }

    /**
     * Gets whether {@link #held()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasHeld() {
        return (numberOfReturnBitfields() >= 18L) && (hasOrderModifiedReturnBitfield18() && orderModifiedReturnBitfield18OrderModifiedReturnBitfield18Held());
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
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0) + (hasOrderModifiedReturnBitfield9() ? 1 : 0) + (hasOrderModifiedReturnBitfield10() ? 1 : 0) + (hasOrderModifiedReturnBitfield11() ? 1 : 0) + (hasOrderModifiedReturnBitfield12() ? 1 : 0) + (hasOrderModifiedReturnBitfield13() ? 1 : 0) + (hasOrderModifiedReturnBitfield14() ? 1 : 0) + (hasOrderModifiedReturnBitfield15() ? 1 : 0) + (hasOrderModifiedReturnBitfield16() ? 1 : 0) + (hasOrderModifiedReturnBitfield17() ? 1 : 0) + (hasOrderModifiedReturnBitfield18() ? 1 : 0) + (hasOrderModifiedReturnBitfield19() ? 1 : 0) + (hasOrderModifiedReturnBitfield20() ? 1 : 0) + (hasOrderModifiedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0) + (hasFloorDestination() ? 4 : 0) + (hasFloorRoutingInst() ? 1 : 0) + (hasMultiClassSprd() ? 1 : 0) + (hasOrderOrigin() ? 3 : 0) + (hasPriceType() ? 1 : 0) + (hasStrategyId() ? 1 : 0);
    }

    /**
     * Gets whether {@link #stopPxType()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasStopPxType() {
        return (numberOfReturnBitfields() >= 19L) && (hasOrderModifiedReturnBitfield19() && orderModifiedReturnBitfield19OrderModifiedReturnBitfield19StopPxType());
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
        return 38 + (hasOrderModifiedReturnBitfield1() ? 1 : 0) + (hasOrderModifiedReturnBitfield2() ? 1 : 0) + (hasOrderModifiedReturnBitfield3() ? 1 : 0) + (hasOrderModifiedReturnBitfield4() ? 1 : 0) + (hasOrderModifiedReturnBitfield5() ? 1 : 0) + (hasOrderModifiedReturnBitfield6() ? 1 : 0) + (hasOrderModifiedReturnBitfield7() ? 1 : 0) + (hasOrderModifiedReturnBitfield8() ? 1 : 0) + (hasOrderModifiedReturnBitfield9() ? 1 : 0) + (hasOrderModifiedReturnBitfield10() ? 1 : 0) + (hasOrderModifiedReturnBitfield11() ? 1 : 0) + (hasOrderModifiedReturnBitfield12() ? 1 : 0) + (hasOrderModifiedReturnBitfield13() ? 1 : 0) + (hasOrderModifiedReturnBitfield14() ? 1 : 0) + (hasOrderModifiedReturnBitfield15() ? 1 : 0) + (hasOrderModifiedReturnBitfield16() ? 1 : 0) + (hasOrderModifiedReturnBitfield17() ? 1 : 0) + (hasOrderModifiedReturnBitfield18() ? 1 : 0) + (hasOrderModifiedReturnBitfield19() ? 1 : 0) + (hasOrderModifiedReturnBitfield20() ? 1 : 0) + (hasOrderModifiedReturnBitfield21() ? 1 : 0) + (hasSide() ? 1 : 0) + (hasPriceLong() ? 8 : 0) + (hasExecInst() ? 1 : 0) + (hasOrdType() ? 1 : 0) + (hasTimeInForce() ? 1 : 0) + (hasMinQty() ? 4 : 0) + (hasSymbolLong() ? 8 : 0) + (hasAccount() ? 16 : 0) + (hasClearingFirm() ? 4 : 0) + (hasClearingAccount() ? 4 : 0) + (hasDisplayIndicator() ? 1 : 0) + (hasMaxFloor() ? 4 : 0) + (hasOrderQtyLong() ? 4 : 0) + (hasPreventMatch() ? 3 : 0) + (hasOrigClOrdId() ? 20 : 0) + (hasLeavesQty() ? 4 : 0) + (hasLastShares() ? 4 : 0) + (hasLastPx() ? 8 : 0) + (hasDisplayPrice() ? 8 : 0) + (hasWorkingPrice() ? 8 : 0) + (hasBaseLiquidityIndicator() ? 1 : 0) + (hasExpireTime() ? 8 : 0) + (hasSecondaryOrderId() ? 8 : 0) + (hasContraCapacity() ? 1 : 0) + (hasAttributedQuote() ? 1 : 0) + (hasEchoText() ? 64 : 0) + (hasStopPx() ? 8 : 0) + (hasRoutingInst() ? 4 : 0) + (hasRoutStrategy() ? 6 : 0) + (hasRouteDeliveryMethod() ? 3 : 0) + (hasExDestination() ? 1 : 0) + (hasMarketingFeeCode() ? 2 : 0) + (hasTargetPartyId() ? 4 : 0) + (hasAuctionId() ? 8 : 0) + (hasCmtaNumber() ? 4 : 0) + (hasCrossId() ? 20 : 0) + (hasAllocQty() ? 4 : 0) + (hasGiveUpFirmId() ? 4 : 0) + (hasRoutingFirmId() ? 4 : 0) + (hasCrossExclusionIndicator() ? 1 : 0) + (hasFrequentTraderId() ? 6 : 0) + (hasComboOrder() ? 1 : 0) + (hasCompression() ? 1 : 0) + (hasFloorDestination() ? 4 : 0) + (hasFloorRoutingInst() ? 1 : 0) + (hasMultiClassSprd() ? 1 : 0) + (hasOrderOrigin() ? 3 : 0) + (hasPriceType() ? 1 : 0) + (hasStrategyId() ? 1 : 0) + (hasHeld() ? 1 : 0);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactionTime=").append(transactionTime());
        builder.append(", clOrdId=").append(clOrdId());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", numberOfReturnBitfields=").append(numberOfReturnBitfields());
        if (hasOrderModifiedReturnBitfield1()) {
            builder.append(", orderModifiedReturnBitfield1=").append(orderModifiedReturnBitfield1());
        }
        if (hasOrderModifiedReturnBitfield2()) {
            builder.append(", orderModifiedReturnBitfield2=").append(orderModifiedReturnBitfield2());
        }
        if (hasOrderModifiedReturnBitfield3()) {
            builder.append(", orderModifiedReturnBitfield3=").append(orderModifiedReturnBitfield3());
        }
        if (hasOrderModifiedReturnBitfield4()) {
            builder.append(", orderModifiedReturnBitfield4=").append(orderModifiedReturnBitfield4());
        }
        if (hasOrderModifiedReturnBitfield5()) {
            builder.append(", orderModifiedReturnBitfield5=").append(orderModifiedReturnBitfield5());
        }
        if (hasOrderModifiedReturnBitfield6()) {
            builder.append(", orderModifiedReturnBitfield6=").append(orderModifiedReturnBitfield6());
        }
        if (hasOrderModifiedReturnBitfield7()) {
            builder.append(", orderModifiedReturnBitfield7=").append(orderModifiedReturnBitfield7());
        }
        if (hasOrderModifiedReturnBitfield8()) {
            builder.append(", orderModifiedReturnBitfield8=").append(orderModifiedReturnBitfield8());
        }
        if (hasOrderModifiedReturnBitfield9()) {
            builder.append(", orderModifiedReturnBitfield9=").append(orderModifiedReturnBitfield9());
        }
        if (hasOrderModifiedReturnBitfield10()) {
            builder.append(", orderModifiedReturnBitfield10=").append(orderModifiedReturnBitfield10());
        }
        if (hasOrderModifiedReturnBitfield11()) {
            builder.append(", orderModifiedReturnBitfield11=").append(orderModifiedReturnBitfield11());
        }
        if (hasOrderModifiedReturnBitfield12()) {
            builder.append(", orderModifiedReturnBitfield12=").append(orderModifiedReturnBitfield12());
        }
        if (hasOrderModifiedReturnBitfield13()) {
            builder.append(", orderModifiedReturnBitfield13=").append(orderModifiedReturnBitfield13());
        }
        if (hasOrderModifiedReturnBitfield14()) {
            builder.append(", orderModifiedReturnBitfield14=").append(orderModifiedReturnBitfield14());
        }
        if (hasOrderModifiedReturnBitfield15()) {
            builder.append(", orderModifiedReturnBitfield15=").append(orderModifiedReturnBitfield15());
        }
        if (hasOrderModifiedReturnBitfield16()) {
            builder.append(", orderModifiedReturnBitfield16=").append(orderModifiedReturnBitfield16());
        }
        if (hasOrderModifiedReturnBitfield17()) {
            builder.append(", orderModifiedReturnBitfield17=").append(orderModifiedReturnBitfield17());
        }
        if (hasOrderModifiedReturnBitfield18()) {
            builder.append(", orderModifiedReturnBitfield18=").append(orderModifiedReturnBitfield18());
        }
        if (hasOrderModifiedReturnBitfield19()) {
            builder.append(", orderModifiedReturnBitfield19=").append(orderModifiedReturnBitfield19());
        }
        if (hasOrderModifiedReturnBitfield20()) {
            builder.append(", orderModifiedReturnBitfield20=").append(orderModifiedReturnBitfield20());
        }
        if (hasOrderModifiedReturnBitfield21()) {
            builder.append(", orderModifiedReturnBitfield21=").append(orderModifiedReturnBitfield21());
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
        if (hasHeld()) {
            Held held = held();
            if (held == null) {
                builder.append(", held=").append(heldRaw());
            }
            else {
                builder.append(", held=").append(held.name());
            }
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
